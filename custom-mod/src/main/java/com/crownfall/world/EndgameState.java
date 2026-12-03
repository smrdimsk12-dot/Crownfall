package com.crownfall.world;

import com.crownfall.network.CrownfallNetwork;
import com.crownfall.network.EndgameStatePacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.network.PacketDistributor;

/**
 * World-wide story state of the endgame, saved with the world (the overworld's data storage, so it is the same
 * in every dimension). {@code emperorDefeated}: the Hollow Emperor has been beaten in this world, so the Throne
 * Realm's eclipse sun is healed (dimension-portals.md §4: the sky renderer swaps eclipse_sun.png for
 * eclipse_sun_healed.png when {@link #isEmperorDefeated(Level)} is true).
 *
 * <p>The client learns the flag from {@link EndgameStatePacket}: sent to each player on login and to everyone
 * when it changes. {@link #isEmperorDefeated(Level)} works on both sides.
 */
public final class EndgameState extends SavedData {
    private static final String NAME = "crownfall_endgame";

    /** The client's copy, set by EndgameStatePacket. */
    private static volatile boolean clientEmperorDefeated;

    private boolean emperorDefeated;
    private boolean sovereignDefeated;

    private EndgameState() {}

    private static EndgameState load(CompoundTag tag) {
        EndgameState s = new EndgameState();
        s.emperorDefeated = tag.getBoolean("emperorDefeated");
        s.sovereignDefeated = tag.getBoolean("sovereignDefeated");
        return s;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putBoolean("emperorDefeated", emperorDefeated);
        tag.putBoolean("sovereignDefeated", sovereignDefeated);
        return tag;
    }

    public static EndgameState get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(EndgameState::load, EndgameState::new, NAME);
    }

    /** True once the Hollow Emperor has been beaten in this world. Client and server. */
    public static boolean isEmperorDefeated(Level level) {
        if (level.isClientSide) return clientEmperorDefeated;
        return level instanceof ServerLevel sl && get(sl.getServer()).emperorDefeated;
    }

    /** True once anyone has beaten the Void Sovereign in this world (server only). */
    public static boolean isSovereignDefeated(Level level) {
        return level instanceof ServerLevel sl && get(sl.getServer()).sovereignDefeated;
    }

    /** Marks the Emperor beaten and tells every client (the eclipse sun heals). */
    public static void setEmperorDefeated(MinecraftServer server, boolean defeated) {
        EndgameState s = get(server);
        if (s.emperorDefeated == defeated) return;
        s.emperorDefeated = defeated;
        s.setDirty();
        CrownfallNetwork.CHANNEL.send(PacketDistributor.ALL.noArg(), new EndgameStatePacket(defeated));
    }

    public static void setSovereignDefeated(MinecraftServer server) {
        EndgameState s = get(server);
        if (s.sovereignDefeated) return;
        s.sovereignDefeated = true;
        s.setDirty();
    }

    /** Called by EndgameStatePacket on the client. */
    public static void setClient(boolean emperorDefeated) {
        clientEmperorDefeated = emperorDefeated;
    }

    /** Forge event (registered in Crownfall): a joining player learns the flag. */
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp) {
            CrownfallNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> sp),
                    new EndgameStatePacket(get(sp.server).emperorDefeated));
        }
    }
}
