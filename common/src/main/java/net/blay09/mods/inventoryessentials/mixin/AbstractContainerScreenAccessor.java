package net.blay09.mods.inventoryessentials.mixin;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    @Invoker
    @Nullable SlotWidget callGetHoveredSlot();

    @Invoker
    boolean callHasClickedOutside(double x, double y);

    @Accessor
    void setIsQuickCrafting(boolean isQuickCrafting);
}
