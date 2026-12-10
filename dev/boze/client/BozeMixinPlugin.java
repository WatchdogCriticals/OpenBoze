/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 *  org.objectweb.asm.tree.ClassNode
 *  org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin
 *  org.spongepowered.asm.mixin.extensibility.IMixinInfo
 */
package dev.boze.client;

import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class BozeMixinPlugin
implements IMixinConfigPlugin {
    private static final String MIXIN_PACKAGE = "dev.boze.client.mixin";
    private static final String SODIUM_PACKAGE = "dev.boze.client.mixin.sodium";
    private static final String INDIGO_PACKAGE = "dev.boze.client.mixin.indigo";
    private boolean sodiumPresent;
    private boolean indigoPresent;

    public void onLoad(String string) {
        this.sodiumPresent = FabricLoader.getInstance().isModLoaded("sodium");
        this.indigoPresent = FabricLoader.getInstance().isModLoaded("fabric-renderer-indigo");
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String string, String string2) {
        if (!string2.startsWith(MIXIN_PACKAGE)) {
            throw new IllegalArgumentException("Mixin " + string2 + " is not in the mixin package");
        }
        if (string2.startsWith(SODIUM_PACKAGE)) {
            return this.sodiumPresent;
        }
        if (string2.startsWith(INDIGO_PACKAGE)) {
            return this.indigoPresent;
        }
        return true;
    }

    public void acceptTargets(Set set, Set set2) {
    }

    public List getMixins() {
        return null;
    }

    public void preApply(String string, ClassNode classNode, String string2, IMixinInfo iMixinInfo) {
    }

    public void postApply(String string, ClassNode classNode, String string2, IMixinInfo iMixinInfo) {
    }
}

