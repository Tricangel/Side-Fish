package bee.sidefish.packet;

import bee.sidefish.SideFish;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.UUID;

public record StopFishingC2SPacket(UUID uuid) implements CustomPacketPayload {
    public static final Identifier ID = SideFish.id("stop_fishing");
    public static final Type<StopFishingC2SPacket> TYPE = new Type<>(ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, StopFishingC2SPacket> CODEC = StreamCodec.composite(UUIDUtil.STREAM_CODEC, StopFishingC2SPacket::uuid, StopFishingC2SPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
