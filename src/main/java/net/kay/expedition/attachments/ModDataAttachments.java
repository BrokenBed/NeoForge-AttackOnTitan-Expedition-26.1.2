package net.kay.expedition.attachments;

import com.mojang.serialization.Codec;
import net.kay.expedition.AttackOnTitanExpedition;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentSyncHandler;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.transfer.item.ItemStackResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

import java.util.function.Supplier;

public class ModDataAttachments {

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, AttackOnTitanExpedition.MOD_ID);

    public static final Supplier<AttachmentType<Integer>> BLOODLINE = ATTACHMENT_TYPES.register(
            "bloodline", () -> AttachmentType.builder(holder -> {

                if (holder instanceof Entity entity) {

                    return entity.getRandom().nextInt(3);

                }
                return 0;

            }).serialize(Codec.INT.fieldOf("bloodline")).copyOnDeath().sync(ByteBufCodecs.VAR_INT).build()

    );

    public static final Supplier<AttachmentType<ItemStacksResourceHandler>> EXPEDITION_GEAR = ATTACHMENT_TYPES.register(
            "expedition_gear", () ->
                    AttachmentType.serializable(() -> new ItemStacksResourceHandler(3))
                            .build()
                    );

    public static void register(IEventBus eventBus) {

        ATTACHMENT_TYPES.register(eventBus);

    }

}
