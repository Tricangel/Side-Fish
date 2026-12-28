package bee.sidefish.packet;

import bee.sidefish.SideFish;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record StartFishingS2CPacket(double difficulty) implements CustomPacketPayload {
    public static final Identifier ID = SideFish.id("start_fishing");
    public static final Type<StartFishingS2CPacket> TYPE = new Type<>(ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, StartFishingS2CPacket> CODEC = StreamCodec.composite(ByteBufCodecs.DOUBLE, StartFishingS2CPacket::difficulty, StartFishingS2CPacket::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

}
