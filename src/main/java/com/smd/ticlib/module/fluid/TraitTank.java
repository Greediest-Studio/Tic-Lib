package com.smd.ticlib.module.fluid;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;

import java.util.HashMap;
import java.util.Map;

public final class TraitTank implements TicFluidTankProvider {
    private static final Map<String, TraitTank> REGISTRY = new HashMap<>();
    private final String key;
    private final int capacity;

    private TraitTank(String id, int capacity) {
        this.key = "ticlib:trait_tank/" + id;
        this.capacity = capacity;
    }

    public static boolean register(String id, int capacity) {
        if (id == null || id.trim().isEmpty() || capacity <= 0) {
            return false;
        }
        TraitTank existing = lookup(id);
        if (existing != null) {
            return existing.capacity == capacity;
        }
        REGISTRY.put(id, new TraitTank(id, capacity));
        return true;
    }

    static TraitTank lookup(String id) {
        return REGISTRY.get(id);
    }

    private FluidTank read(ItemStack stack) {
        FluidTank tank = new FluidTank(capacity);
        NBTTagCompound data = stack.getSubCompound(key);
        if (data != null) {
            tank.readFromNBT(data);
            if (tank.getFluidAmount() > capacity) {
                tank.getFluid().amount = capacity;
            }
        }
        return tank;
    }

    private void store(ItemStack stack, FluidTank tank) {
        if (tank.getFluidAmount() == 0) {
            stack.removeSubCompound(key);
        } else {
            stack.setTagInfo(key, tank.writeToNBT(new NBTTagCompound()));
        }
    }

    @Override
    public int getTankCapacity(ItemStack stack, NBTTagCompound tag, int index) {
        return capacity;
    }

    @Override
    public FluidStack getFluidInTank(ItemStack stack, NBTTagCompound tag, int index) {
        return read(stack).getFluid();
    }

    @Override
    public int fill(ItemStack stack, NBTTagCompound tag, FluidStack resource, boolean commit) {
        FluidTank tank = read(stack);
        int filled = tank.fill(resource, commit);
        if (commit && filled > 0) {
            store(stack, tank);
        }
        return filled;
    }

    @Override
    public FluidStack drain(ItemStack stack, NBTTagCompound tag, FluidStack resource, boolean commit) {
        FluidStack fluid = getFluidInTank(stack, tag, 0);
        return fluid != null && fluid.isFluidEqual(resource) ? drain(stack, tag, resource.amount, commit) : null;
    }

    @Override
    public FluidStack drain(ItemStack stack, NBTTagCompound tag, int amount, boolean commit) {
        FluidTank tank = read(stack);
        FluidStack drained = tank.drain(amount, commit);
        if (commit && drained != null && drained.amount > 0) {
            store(stack, tank);
        }
        return drained;
    }
}
