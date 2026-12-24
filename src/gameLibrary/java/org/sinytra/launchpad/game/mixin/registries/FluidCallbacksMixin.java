/*
 * Copyright (c) 2026 Sinytra
 * SPDX-License-Identifier: GPL-3.0-only WITH Classpath-exception-2.0
 */

package org.sinytra.launchpad.game.mixin.registries;

import net.minecraft.core.Registry;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.callback.ClearCallback;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.neoforged.neoforge.registries.NeoForgeRegistryCallbacks$FluidCallbacks")
public class FluidCallbacksMixin {
    // Clear FLUIDSTATE_TO_ID_MAP to reset the incremental ID counter
    // See BlockCallbacksMixin for details
    @Inject(method = "onBake", at = @At("HEAD"))
    private void clearIdMapBeforeBake(Registry<Fluid> registry, CallbackInfo ci) {
        // Clear FLUIDSTATE_TO_ID_MAP
        ((ClearCallback<Fluid>) this).onClear(registry);
    }
}
