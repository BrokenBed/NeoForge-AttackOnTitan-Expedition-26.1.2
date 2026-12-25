package net.kay.expedition.payload.payloads;

import io.netty.buffer.ByteBuf;
import net.kay.expedition.AttackOnTitanExpedition;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ReloadPayload() implements CustomPacketPayload {

    public static final Type<ReloadPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AttackOnTitanExpedition.MOD_ID, "reloadpayload"));

    public static final StreamCodec<ByteBuf, ReloadPayload> STREAM_CODEC =
            StreamCodec.unit(new ReloadPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

}
