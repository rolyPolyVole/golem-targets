package dev.rolypolyvole.golemtargets.util;

import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface GolemTargetAccessor {
    GolemContainer golemTargets$getContainer();

    @Nullable UUID golemTargets$getOwnerUUID();
    void golemTargets$setOwnerUUID(@Nullable UUID uuid);
}
