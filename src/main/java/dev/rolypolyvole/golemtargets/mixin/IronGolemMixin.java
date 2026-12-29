package dev.rolypolyvole.golemtargets.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.rolypolyvole.golemtargets.util.GolemTargetAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(IronGolem.class)
public abstract class IronGolemMixin {

    @ModifyExpressionValue(
            method = "canAttack",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/golem/IronGolem;isPlayerCreated()Z")
    )
    private boolean golemTargets$allowPlayerTargets(boolean isPlayerCreated, @Local(argsOnly = true, name = "target") LivingEntity target) {
        if (!isPlayerCreated || !(target instanceof Player player)) return isPlayerCreated;

        return !((GolemTargetAccessor) this).golemTargets$getContainer().isTarget(player);
    }
}
