package com.sinthoras.hydroenergy.network.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraftforge.common.ForgeHooks;

import com.sinthoras.hydroenergy.server.HEServer;

import gregtech.api.interfaces.tileentity.IGregTechTileEntity;

public class HEHydroDamConfigContainer extends Container {

    private final IGregTechTileEntity controller;
    private final int waterId;

    public HEHydroDamConfigContainer(IGregTechTileEntity controller, int waterId) {
        this.controller = controller;
        this.waterId = waterId;
    }

    @Override
    public boolean canInteractWith(EntityPlayer entityPlayer) {
        return entityPlayer.worldObj == controller.getWorld() && controller.isUseableByPlayer(entityPlayer);
    }

    public boolean canConfigure(EntityPlayer entityPlayer) {
        // Forge has a hook for this that other mods use
        return !controller.isInvalidTileEntity() && HEServer.instance.isControllerOf(waterId, controller)
                && ForgeHooks.canInteractWith(entityPlayer, this);
    }

    public int getWaterId() {
        return waterId;
    }
}
