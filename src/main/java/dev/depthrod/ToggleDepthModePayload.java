package dev.depthrod;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ToggleDepthModePayload() implements CustomPayload {
    public static final ToggleDepthModePayload INSTANCE = new ToggleDepthModePayload();

    public static final Id<ToggleDepthModePayload> ID =
            new Id<>(Identifier.of(DepthRodMod.MOD_ID, "toggle_depth_mode"));

    public static final PacketCodec<RegistryByteBuf, ToggleDepthModePayload> CODEC =
            PacketCodec.unit(INSTANCE);

    @Override
    public Id<ToggleDepthModePayload> getId() {
        return ID;
    }
}