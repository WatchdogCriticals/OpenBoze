/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.OptionInstance
 *  net.minecraft.client.OptionInstance$ValueUpdateListener
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.ISimpleOption;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={OptionInstance.class})
public class SimpleOptionMixin
implements ISimpleOption {
    @Shadow
    public Object value;
    @Shadow
    @Final
    private OptionInstance.ValueUpdateListener onValueUpdate;

    @Override
    public void boze$setOptionValue(Object object) {
        if (!Minecraft.getInstance().isRunning()) {
            this.value = object;
        } else if (!Objects.equals(this.value, object)) {
            this.value = object;
            this.onValueUpdate.valueChanged(this.value);
        }
    }
}

