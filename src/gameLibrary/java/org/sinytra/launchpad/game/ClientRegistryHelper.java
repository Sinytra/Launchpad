/*
 * Copyright (c) 2026 Sinytra
 * SPDX-License-Identifier: GPL-3.0-only WITH Classpath-exception-2.0
 */

package org.sinytra.launchpad.game;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import org.sinytra.launchpad.game.mixin.registries.RegistryManagerAccessor;

class ClientRegistryHelper {
    static void unfreezeRegistries() {
        RegistryManagerAccessor.invokeUnfreezeRegistries(BuiltInClientRegistries.REGISTRY);
    }

    static void freezeRegistries() {
        RegistryManagerAccessor.invokeFreezeRegistries(BuiltInClientRegistries.REGISTRY);
    }

    private ClientRegistryHelper() {}
}
