package dev.rolypolyvole.golemtargets.util;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.stream.IntStream;

public class GolemMenu extends HopperMenu {

    private final GolemContainer container;

    public GolemMenu(int containerId, Inventory inventory, GolemContainer container) {
        super(containerId, inventory, container);
        this.container = container;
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

    @Override
    public void clicked(int slotIndex, int button, @NonNull ContainerInput input, @NonNull Player player) {
        List<ItemStack> before = container.getItems().stream().map(ItemStack::copy).toList();

        super.clicked(slotIndex, button, input, player);

        if (matches(before, container.getItems())) return;

        boolean removed = countItems(container.getItems()) < countItems(before);
        container.playBundleSound(removed ? SoundEvents.BUNDLE_REMOVE_ONE : SoundEvents.BUNDLE_INSERT);
    }

    private static boolean matches(List<ItemStack> first, List<ItemStack> second) {
        return IntStream.range(0, first.size()).allMatch(i -> ItemStack.matches(first.get(i), second.get(i)));
    }

    private static int countItems(List<ItemStack> stacks) {
        return stacks.stream().mapToInt(ItemStack::getCount).sum();
    }
}
