package com.sinthoras.hydroenergy.network.packet;

import net.minecraft.entity.player.EntityPlayerMP;

import com.sinthoras.hydroenergy.HE;
import com.sinthoras.hydroenergy.network.container.HEHydroDamConfigContainer;
import com.sinthoras.hydroenergy.server.HEServer;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class HEPacketConfigRequest implements IMessage {

    public HE.DamMode mode;
    public int limitWest;
    public int limitDown;
    public int limitNorth;
    public int limitEast;
    public int limitUp;
    public int limitSouth;

    public HEPacketConfigRequest(HE.DamMode mode, int limitWest, int limitDown, int limitNorth, int limitEast,
            int limitUp, int limitSouth) {
        this.mode = mode;
        this.limitWest = limitWest;
        this.limitDown = limitDown;
        this.limitNorth = limitNorth;
        this.limitEast = limitEast;
        this.limitUp = limitUp;
        this.limitSouth = limitSouth;
    }

    public HEPacketConfigRequest() {}

    @Override
    public void fromBytes(ByteBuf buf) {
        mode = HE.DamMode.getMode(buf.readInt());
        limitWest = buf.readInt();
        limitDown = buf.readInt();
        limitNorth = buf.readInt();
        limitEast = buf.readInt();
        limitUp = buf.readInt();
        limitSouth = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(mode.getValue());
        buf.writeInt(limitWest);
        buf.writeInt(limitDown);
        buf.writeInt(limitNorth);
        buf.writeInt(limitEast);
        buf.writeInt(limitUp);
        buf.writeInt(limitSouth);
    }

    public static class Handler implements IMessageHandler<HEPacketConfigRequest, IMessage> {

        @Override
        public IMessage onMessage(HEPacketConfigRequest message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            if (player.openContainer instanceof HEHydroDamConfigContainer container
                    && container.canConfigure(player)) {
                HEServer.instance.onConfigRequest(
                        container.getWaterId(),
                        message.mode,
                        message.limitWest,
                        message.limitDown,
                        message.limitNorth,
                        message.limitEast,
                        message.limitUp,
                        message.limitSouth);
            }
            return null;
        }
    }
}
