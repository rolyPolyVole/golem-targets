package dev.rolypolyvole.golemtargets.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.ContainerUser;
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

    @Override
    public void startOpen(@NonNull ContainerUser user) {
        playChestSound(SoundEvents.COPPER_CHEST_OPEN);
    }

    @Override
    public void stopOpen(@NonNull ContainerUser user) {
        playChestSound(SoundEvents.COPPER_CHEST_CLOSE);
    }

    public boolean isTarget(Player player) {
        String playerName = player.getName().getString();

        for (ItemStack stack : getItems()) {
            if (!stack.is(Items.PAPER)) continue;

            Component name = stack.get(DataComponents.CUSTOM_NAME);
            if (name != null && name.getString().equalsIgnoreCase(playerName)) return true;
        }

        return false;
    }

    public void playBundleSound(SoundEvent sound) {
        golem.playSound(sound, 0.8F, 0.8F + golem.getRandom().nextFloat() * 0.4F);
    }

    public void playLockedSound() {
        golem.playSound(SoundEvents.CHEST_LOCKED, 1.0F, 1.0F);
    }

    private void playChestSound(SoundEvent sound) {
        golem.playSound(sound, 0.5F, 0.9F + golem.getRandom().nextFloat() * 0.1F);
    }
}
