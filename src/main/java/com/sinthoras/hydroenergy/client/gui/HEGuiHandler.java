package com.sinthoras.hydroenergy.client.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

import com.sinthoras.hydroenergy.blocks.HEHydroDamTileEntity;
import com.sinthoras.hydroenergy.network.container.HEHydroDamConfigContainer;
import com.sinthoras.hydroenergy.server.HEServer;

import cpw.mods.fml.common.network.IGuiHandler;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

public class HEGuiHandler implements IGuiHandler {

    // The gui id is the water id of the dam
    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int blockX, int blockY, int blockZ) {
        if (world.getTileEntity(blockX, blockY, blockZ) instanceof IGregTechTileEntity controller
                && controller.getMetaTileEntity() instanceof HEHydroDamTileEntity
                && HEServer.instance.isControllerOf(id, controller)) {
            return new HEHydroDamConfigContainer(controller, id);
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int blockX, int blockY, int blockZ) {
        if (world.isRemote) {
            if (world.getTileEntity(blockX, blockY, blockZ) instanceof IGregTechTileEntity controller
                    && controller.getMetaTileEntity() instanceof HEHydroDamTileEntity) {
                return new HEHydroDamConfigGuiContainer(new HEHydroDamConfigContainer(controller, id));
            }
        } else {
            return getServerGuiElement(id, player, world, blockX, blockY, blockZ);
        }
        return null;
    }
}
