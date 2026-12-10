/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.font.FontManager
 *  net.minecraft.client.gui.font.FontSet
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.FontSetAccessor;
import dev.boze.client.utils.TrueTypeGuiHelper;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.FontSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={FontManager.class})
public class FontManagerMixin {
    @Shadow
    private Map fontSets;
    private static final long a = 28469515406220L;

    @Inject(method={"apply"}, at={@At(value="TAIL")})
    private void boze$onApply(CallbackInfo callbackInfo) {
        long l = a ^ 0x6BF3177DC379L;
        long l2 = l ^ 0xCF354EBFE97L;
        FontSet fontSet = (FontSet)this.fontSets.get(Minecraft.DEFAULT_FONT);
        
        if (fontSet != null) {
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = ((FontSetAccessor)fontSet).boze$getAllProviders();
            objectArray[0] = fontSet;
            TrueTypeGuiHelper.b(objectArray);
        }
    
    }
}

