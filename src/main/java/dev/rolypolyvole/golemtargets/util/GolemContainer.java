package dev.rolypolyvole.golemtargets.util;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.NonNull;

public class GolemContainer extends SimpleContainer {

    private final Entity golem;

    public GolemContainer(Entity golem, int size) {
        super(size);
        this.golem = golem;
    }

    @Override
    public boolean stillValid(@NonNull Player player) {
        return golem.isAlive() && player.distanceToSqr(golem) <= 64.0;
    }

    @Override
    public boolean canPlaceItem(int slot, @NonNull ItemStack stack) {
        return stack.is(Items.PAPER);
    }

    public void playSound(SoundEvent sound) {
        golem.playSound(sound, 0.8F, 0.8F + golem.getRandom().nextFloat() * 0.4F);
    }
}
