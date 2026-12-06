package com.smd.ticlib.module.fluid;

import com.smd.ticlib.api.TicFluids;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class FluidTooltipEvents {

    public static final FluidTooltipEvents INSTANCE = new FluidTooltipEvents();

    private FluidTooltipEvents() {
    }

    @SubscribeEvent
    public void addTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.getCount() != 1) {
            return;
        }
        for (TicFluidTankView tank : TicFluids.getTanks(stack)) {
            FluidStack fluid = tank.fluid();
            String label = fluid == null ? "Tank" : fluid.getLocalizedName();
            if (tank.kind() == TicFluidTankKind.MODIFIER) {
                label = tank.id() + " (" + label + ")";
            }
            event.getToolTip().add(label + ": " + (fluid == null ? 0 : fluid.amount) + " / " + tank.capacity() + " mB");
        }
    }
}
