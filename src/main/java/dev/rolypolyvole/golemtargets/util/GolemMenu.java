package dev.rolypolyvole.golemtargets.util;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class GolemMenu extends HopperMenu {

    public GolemMenu(int containerId, Inventory inventory, GolemContainer container) {
        super(containerId, inventory, container);
    }

    @Override
    protected @NonNull Slot addSlot(@NonNull Slot slot) {
        if (!(slot.container instanceof GolemContainer)) return super.addSlot(slot);

        return super.addSlot(new Slot(slot.container, slot.getContainerSlot(), slot.x, slot.y, slot.getSection()) {
            @Override
            public boolean mayPlace(@NonNull ItemStack stack) {
                return container.canPlaceItem(getContainerSlot(), stack);
            }
        });
    }
}
