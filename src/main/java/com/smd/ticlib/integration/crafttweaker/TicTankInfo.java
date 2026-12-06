package com.smd.ticlib.integration.crafttweaker;

import com.smd.ticlib.module.fluid.TicFluidTankView;
import crafttweaker.annotations.ZenRegister;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenGetter;

@ZenRegister
@ZenClass("mods.ticlib.TicTankInfo")
public final class TicTankInfo {
    private final TicFluidTankView tank;

    TicTankInfo(TicFluidTankView tank) {
        this.tank = tank;
    }

    @ZenGetter("id")
    public String getId() {
        return tank.id();
    }

    @ZenGetter("capacity")
    public int getCapacity() {
        return tank.capacity();
    }

    @ZenGetter("amount")
    public int getAmount() {
        FluidStack fluid = tank.fluid();
        return fluid == null ? 0 : fluid.amount;
    }

    @ZenGetter("fluidName")
    public String getFluidName() {
        FluidStack fluid = tank.fluid();
        return fluid == null ? "" : fluid.getFluid().getName();
    }
}
