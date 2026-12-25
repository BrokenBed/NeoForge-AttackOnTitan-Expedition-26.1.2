package net.kay.expedition.payload.payloads;

import io.netty.buffer.ByteBuf;
import net.kay.expedition.AttackOnTitanExpedition;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record InventoryPayload() implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<InventoryPayload> TYPE =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "inventorypayload"));

    public static final StreamCodec<ByteBuf, InventoryPayload> STREAM_CODEC =
            StreamCodec.unit(new InventoryPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

}
