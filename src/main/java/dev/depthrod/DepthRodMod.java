package dev.depthrod;

import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class DepthRodMod implements ModInitializer {
    public static final String MOD_ID = "depth_rod";
    public static final ComponentType<Boolean> BOTTOM_MODE = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Identifier.of(MOD_ID, "bottom_mode"),
            ComponentType.<Boolean>builder()
                    .codec(Codec.BOOL)
                    .packetCodec(PacketCodecs.BOOL)
                    .build()
    );

    @Override
    public void onInitialize() {
        Identifier id = Identifier.of(MOD_ID, "depth_rod");
        DepthRodItem rod = new DepthRodItem(new Item.Settings().component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true));
        Registry.register(Registries.ITEM, id, rod);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> {
                    entries.add(rod);
                });

        PayloadTypeRegistry.playC2S().register(
                ToggleDepthModePayload.ID, ToggleDepthModePayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(ToggleDepthModePayload.ID, (payload, context) -> {
            var player = context.player();
            ItemStack stack = player.getMainHandStack();

            if (!(stack.getItem() instanceof DepthRodItem)) {
                return;
            }

            boolean bottomMode = !stack.getOrDefault(BOTTOM_MODE, false);
            stack.set(BOTTOM_MODE, bottomMode);

            Text mode = bottomMode
                    ? Text.translatable("message.depth_rod.selecting_bottom")
                    : Text.translatable("message.depth_rod.selecting_surface");
            player.sendMessage(Text.translatable("message.depth_rod.rod_mode", mode), false);
        });
    }
}
