package com.sinthoras.hydroenergy.blocks;

import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

import com.google.common.collect.ImmutableMap;
import com.sinthoras.hydroenergy.HE;
import com.sinthoras.hydroenergy.config.HEConfig;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Textures;
import gregtech.api.interfaces.IIconContainer;
import gregtech.api.interfaces.ITexture;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.structure.error.StructureError;
import gregtech.api.util.MultiblockTooltipBuilder;
import tectech.thing.metaTileEntity.multi.base.render.TTRenderedExtendedFacingTexture;

public abstract class HEHydroTurbineTileEntity extends HETieredTileEntity {

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class LV extends HEHydroTurbineTileEntity {

        private static final int tierId = 1;

        public LV() {
            super(tierId);
        }

        public LV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new LV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class MV extends HEHydroTurbineTileEntity {

        private static final int tierId = 2;

        public MV() {
            super(tierId);
        }

        public MV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new MV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class HV extends HEHydroTurbineTileEntity {

        private static final int tierId = 3;

        public HV() {
            super(tierId);
        }

        public HV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new HV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class EV extends HEHydroTurbineTileEntity {

        private static final int tierId = 4;

        public EV() {
            super(tierId);
        }

        public EV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new EV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class IV extends HEHydroTurbineTileEntity {

        private static final int tierId = 5;

        public IV() {
            super(tierId);
        }

        public IV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new IV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class LuV extends HEHydroTurbineTileEntity {

        private static final int tierId = 6;

        public LuV() {
            super(tierId);
        }

        public LuV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new LuV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class ZPM extends HEHydroTurbineTileEntity {

        private static final int tierId = 7;

        public ZPM() {
            super(tierId);
        }

        public ZPM(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new ZPM();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UV extends HEHydroTurbineTileEntity {

        private static final int tierId = 8;

        public UV() {
            super(tierId);
        }

        public UV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UHV extends HEHydroTurbineTileEntity {

        private static final int tierId = 9;

        public UHV() {
            super(tierId);
        }

        public UHV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UHV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UEV extends HEHydroTurbineTileEntity {

        private static final int tierId = 10;

        public UEV() {
            super(tierId);
        }

        public UEV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UEV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UIV extends HEHydroTurbineTileEntity {

        private static final int tierId = 11;

        public UIV() {
            super(tierId);
        }

        public UIV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UIV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UMV extends HEHydroTurbineTileEntity {

        private static final int tierId = 12;

        public UMV() {
            super(tierId);
        }

        public UMV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UMV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class UXV extends HEHydroTurbineTileEntity {

        private static final int tierId = 13;

        public UXV() {
            super(tierId);
        }

        public UXV(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new UXV();
        }
    }

    @IMetaTileEntity.SkipGenerateName
    @IMetaTileEntity.SkipGenerateDescription
    public static class MAX extends HEHydroTurbineTileEntity {

        private static final int tierId = 14;

        public MAX() {
            super(tierId);
        }

        public MAX(int id) {
            super(id, tierId);
        }

        @Override
        protected int getTier() {
            return tierId;
        }

        @Override
        public IMetaTileEntity newMetaEntity(IGregTechTileEntity tileEntity) {
            return new MAX();
        }
    }

    private static IIconContainer textureScreenTurbineON;
    private static IIconContainer textureScreenTurbineOFF;
    private static IIconContainer textureScreenArrowDownAnimated;

    private final int blockTextureIndex = getCasingTextureId();

    public HEHydroTurbineTileEntity(int tierId) {
        super("he_turbine_" + GTValues.VN[tierId].toLowerCase());
    }

    public HEHydroTurbineTileEntity(int blockId, int tierId) {
        super(blockId + tierId, "he_turbine_" + GTValues.VN[tierId].toLowerCase(), null);
    }

    @Override
    public String getLocalName() {
        return getLocalizedTurbineName(getTier());
    }

    private static String getLocalizedTurbineName(int tier) {
        return StatCollector.translateToLocalFormatted(
                "gt.blockmachines.he_turbine.name",
                GTValues.getLocalizedLongVoltageName(tier));
    }

    @Override
    public void onTick() {
        final int consumableWaterPerTick = (int) (getVoltage() * HEConfig.milliBucketPerEU);
        int consumedWater = 0;
        for (FluidStack fluidStack : getStoredFluids()) {
            if (fluidStack.getFluidID() == HE.pressurizedWater.getID()) {
                final int consumableWater = Math.max(0, consumableWaterPerTick - consumedWater);
                final int processedWater = Math.min(fluidStack.amount, consumableWater);
                fluidStack.amount -= processedWater;
                consumedWater += processedWater;
            }
        }
        float producedEU = consumedWater * HEConfig.euPerMilliBucket;
        producedEU *= getEfficiencyModifier();
        producedEU *= (float) getCurrentEfficiency(null) / 100_00.0f;
        addEnergyOutput_EM((int) producedEU, 1);

        addOutput(new FluidStack(FluidRegistry.WATER, consumedWater));
    }

    @SideOnly(Side.CLIENT)
    public void registerIcons(IIconRegister blockIconRegister) {
        textureScreenTurbineOFF = Textures.BlockIcons.custom("iconsets/he_turbine");
        textureScreenTurbineON = Textures.BlockIcons.custom("iconsets/he_turbine_active");
        textureScreenArrowDownAnimated = Textures.BlockIcons.custom("iconsets/he_arrow_down_animated");
        super.registerIcons(blockIconRegister);
    }

    @Override
    public ITexture[] getTexture(IGregTechTileEntity baseMetaTileEntity, ForgeDirection side, ForgeDirection facing,
            int colorIndex, boolean isActive, boolean hasRedstoneSignal) {
        if (side == facing) {
            if (isActive) {
                return new ITexture[] {
                        Textures.BlockIcons.casingTexturePages[blockTextureIndex >> 6][blockTextureIndex & 0x3f],
                        new TTRenderedExtendedFacingTexture(textureScreenTurbineON),
                        new TTRenderedExtendedFacingTexture(textureScreenArrowDownAnimated) };
            } else {
                return new ITexture[] {
                        Textures.BlockIcons.casingTexturePages[blockTextureIndex >> 6][blockTextureIndex & 0x3f],
                        new TTRenderedExtendedFacingTexture(textureScreenTurbineOFF) };
            }
        } else {
            return new ITexture[] {
                    Textures.BlockIcons.casingTexturePages[blockTextureIndex >> 6][blockTextureIndex & 0x3f] };
        }
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        final MultiblockTooltipBuilder tt = new MultiblockTooltipBuilder();
        tt.addMachineType(StatCollector.translateToLocal("gt.blockmachines.he_turbine.tooltip.type"));
        tt.addMarkdown(
                new ResourceLocation("hydroenergy", "hydro-turbine"),
                ImmutableMap.of("rate", getMilliBucketsPerTick(), "efficiency", getEfficiencyModifierInPercent()));
        tt.beginStructureBlock(3, 3, 3, false);
        tt.addController(StatCollector.translateToLocal("gt.mbtt.structure.front_center"));
        String anyCasing = StatCollector.translateToLocal("gt.mbtt.structure.any_casing");
        tt.addDynamoHatch(anyCasing, 1);
        tt.addInputHatch(anyCasing, 1);
        tt.addOutputHatch(anyCasing, 1);
        tt.addMaintenanceHatch(anyCasing, 1);
        tt.addStructureInfo(
                StatCollector.translateToLocalFormatted("gt.blockmachines.he_tooltip.casing", getCasingName()));
        tt.toolTipFinisher();
        return tt;
    }

    @Override
    public void checkMachine(IGregTechTileEntity aBaseMetaTileEntity, ItemStack aStack, List<StructureError> errors) {
        super.checkMachine(aBaseMetaTileEntity, aStack, errors);
        checkHasOne(errors, gregtech.api.enums.HatchElement.Dynamo);
    }

    @Override
    protected long getEnergyConsumption() {
        return getVoltage();
    }

    @Override
    public boolean isPowerPassButtonEnabled() {
        return false;
    }

    @Override
    public boolean isSafeVoidButtonEnabled() {
        return false;
    }

    @Override
    public boolean isAllowedToWorkButtonEnabled() {
        return true;
    }
}
