package com.sinthoras.hydroenergy.network.packet;

import java.nio.ByteBuffer;

import net.minecraft.client.Minecraft;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

import com.falsepattern.endlessids.managers.BlockIDManager;
import com.falsepattern.endlessids.managers.BlockMetaManager;
import com.sinthoras.hydroenergy.HE;
import com.sinthoras.hydroenergy.HEUtil;
import com.sinthoras.hydroenergy.client.light.HELightSMPHooks;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

public class HEPacketChunkUpdate implements IMessage {

    private ByteBuf transmissionBuffer;
    private short flagsChunkY;
    private int chunkX;
    private int chunkZ;
    private ExtendedBlockStorage[] receivedChunk = null;

    public HEPacketChunkUpdate() {}

    public HEPacketChunkUpdate(Chunk chunk, short flagsChunkY) {
        transmissionBuffer = Unpooled.buffer();
        transmissionBuffer.writeShort(flagsChunkY);
        transmissionBuffer.writeInt(chunk.xPosition);
        transmissionBuffer.writeInt(chunk.zPosition);
        ExtendedBlockStorage[] blockStorages = chunk.getBlockStorageArray();
        for (int chunkY = 0; chunkY < HE.numChunksY; chunkY++) {
            if ((flagsChunkY & HEUtil.chunkYToFlag(chunkY)) != 0) {
                ExtendedBlockStorage subChunk = blockStorages[chunkY];

                transmissionBuffer.writeInt(subChunk.blockRefCount);
                transmissionBuffer.writeInt(subChunk.tickRefCount);

                if (HE.EID_LOADED) {
                    BlockIDManager block = new BlockIDManager();
                    BlockMetaManager meta = new BlockMetaManager();
                    ByteBuffer byteBuffer = ByteBuffer.allocate(block.maxPacketSizeCubic() + meta.maxPacketSizeCubic());
                    block.writeToBuffer(chunk, subChunk, byteBuffer);
                    meta.writeToBuffer(chunk, subChunk, byteBuffer);
                    transmissionBuffer.writeInt(byteBuffer.position());
                    transmissionBuffer.writeBytes(byteBuffer.array(), 0, byteBuffer.position());
                } else {
                    byte[] lsb = subChunk.getBlockLSBArray();
                    transmissionBuffer.writeBytes(lsb);

                    NibbleArray msbArray = subChunk.getBlockMSBArray();
                    transmissionBuffer.writeBoolean(msbArray == null);
                    if (msbArray != null) {
                        transmissionBuffer.writeBytes(msbArray.data);
                    }

                    byte[] metadata = subChunk.getMetadataArray().data;
                    transmissionBuffer.writeBytes(metadata);
                }
                NibbleArray skyLightArray = subChunk.getSkylightArray();
                byte[] skylight = skyLightArray != null ? skyLightArray.data : new byte[2048];
                // Send dummy skylight data if skylight array does not exist
                transmissionBuffer.writeBytes(skylight);
            }
        }
    }

    @Override
    public void toBytes(ByteBuf buf) {
        // The same message is encoded once per receiving player, so the buffer must stay readable
        buf.writeBytes(transmissionBuffer.duplicate());
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        try {
            // Minimum packet size: 2 (short flagsChunkY) + 4 (int chunkX) + 4 (int chunkZ) = 10 bytes
            if (buf.readableBytes() < 10) {
                return;
            }
            flagsChunkY = buf.readShort();
            chunkX = buf.readInt();
            chunkZ = buf.readInt();
            receivedChunk = new ExtendedBlockStorage[HE.numChunksY];
            for (int chunkY = 0; chunkY < HE.numChunksY; chunkY++) {
                if ((flagsChunkY & HEUtil.chunkYToFlag(chunkY)) != 0) {
                    ExtendedBlockStorage subChunk = new ExtendedBlockStorage(chunkY << 4, false);

                    subChunk.blockRefCount = buf.readInt();
                    subChunk.tickRefCount = buf.readInt();
                    if (HE.EID_LOADED) {
                        byte[] data = new byte[HEUtil.readLength(buf, 1)];
                        buf.readBytes(data);
                        ByteBuffer byteBuffer = ByteBuffer.wrap(data);
                        new BlockIDManager().readFromBuffer(null, subChunk, byteBuffer);
                        new BlockMetaManager().readFromBuffer(null, subChunk, byteBuffer);
                    } else {
                        byte[] lsb = buf.readBytes(HE.blockPerSubChunk).array();
                        subChunk.setBlockLSBArray(lsb);

                        if (!buf.readBoolean()) {
                            byte[] msb = buf.readBytes(HE.blockPerSubChunk / 2).array();
                            subChunk.setBlockMSBArray(new NibbleArray(msb, 4));
                        }

                        byte[] metadata = buf.readBytes(HE.blockPerSubChunk / 2).array();
                        subChunk.setBlockMetadataArray(new NibbleArray(metadata, 4));
                    }

                    byte[] skylight = buf.readBytes(HE.blockPerSubChunk / 2).array();
                    subChunk.setSkylightArray(new NibbleArray(skylight, 4));

                    receivedChunk[chunkY] = subChunk;
                }
            }
        } catch (IndexOutOfBoundsException e) {
            // Packet was malformed or truncated - ignore to prevent crash
            receivedChunk = null;
        }
    }

    public boolean hasDataForSubChunk(int chunkY) {
        return (flagsChunkY & HEUtil.chunkYToFlag(chunkY)) != 0;
    }

    public static class Handler implements IMessageHandler<HEPacketChunkUpdate, IMessage> {

        @Override
        public IMessage onMessage(HEPacketChunkUpdate message, MessageContext ctx) {
            // Guard against malformed packets
            if (message.receivedChunk == null) {
                return null;
            }
            Chunk chunk = Minecraft.getMinecraft().theWorld.getChunkFromChunkCoords(message.chunkX, message.chunkZ);
            ExtendedBlockStorage[] chunkStorage = chunk.getBlockStorageArray();
            for (int chunkY = 0; chunkY < HE.numChunksY; chunkY++) {
                if (message.hasDataForSubChunk(chunkY)) {
                    if (chunkStorage[chunkY] == null) {
                        chunkStorage[chunkY] = new ExtendedBlockStorage(chunkY << 4, !chunk.worldObj.provider.hasNoSky);
                    }
                    ExtendedBlockStorage writeChunk = chunkStorage[chunkY];
                    ExtendedBlockStorage readChunk = message.receivedChunk[chunkY];
                    writeChunk.blockRefCount = readChunk.blockRefCount;
                    writeChunk.tickRefCount = readChunk.tickRefCount;

                    if (HE.EID_LOADED) {
                        new BlockIDManager().cloneSubChunk(chunk, readChunk, writeChunk);
                        new BlockMetaManager().cloneSubChunk(chunk, readChunk, writeChunk);
                    } else {
                        writeChunk.setBlockLSBArray(readChunk.getBlockLSBArray());
                        writeChunk.setBlockMSBArray(readChunk.getBlockMSBArray());
                        writeChunk.setBlockMetadataArray(readChunk.getMetadataArray());
                    }
                    writeChunk.setSkylightArray(readChunk.getSkylightArray());

                    // Redraw this section, even without water left, and the six sections sharing a side with it.
                    // Each call reaches one block past its range, so the other axes are inset to skip diagonals.
                    int x = HEUtil.coordChunkToBlock(message.chunkX);
                    int y = HEUtil.coordChunkToBlock(chunkY);
                    int z = HEUtil.coordChunkToBlock(message.chunkZ);
                    chunk.worldObj.markBlockRangeForRenderUpdate(x, y + 1, z + 1, x + 15, y + 14, z + 14);
                    chunk.worldObj.markBlockRangeForRenderUpdate(x + 1, y, z + 1, x + 14, y + 15, z + 14);
                    chunk.worldObj.markBlockRangeForRenderUpdate(x + 1, y + 1, z, x + 14, y + 14, z + 15);
                }
            }
            HELightSMPHooks.onChunkDataLoad(chunk);
            return null;
        }
    }
}
