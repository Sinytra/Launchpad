/*
 * Copyright (c) 2026 Sinytra
 * SPDX-License-Identifier: GPL-3.0-only WITH Classpath-exception-2.0
 */

package org.sinytra.launchpad.game.mixin.registries;

import net.minecraft.core.Registry;
import net.neoforged.neoforge.registries.RegistryManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RegistryManager.class)
public interface RegistryManagerAccessor {
    @Invoker
    static void invokeUnfreezeRegistries(Registry<? extends Registry<?>> rootRegistry) {
        throw new UnsupportedOperationException();
    }

    @Invoker
    static void invokeFreezeRegistries(Registry<? extends Registry<?>> rootRegistry) {
        throw new UnsupportedOperationException();
    }

    @Invoker
    static void invokeSnapshotSyncedRegistries() {
        throw new UnsupportedOperationException();
    }
}
