/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.util.StringUtil
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.util.StringUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={EditBox.class})
public abstract class EditBoxMixin {
    @Shadow
    private String value;
    @Shadow
    private int cursorPos;
    @Shadow
    private int highlightPos;
    private static final long a = 130742583160577L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Redirect(method={"insertText"}, at=@At(value="INVOKE", target="Lnet/minecraft/util/StringUtil;filterText(Ljava/lang/String;)Ljava/lang/String;"))
    private String allowFormattingCodesInBozeCommands(String string) {
        long l;
        block11: {
            l = a ^ 0x6F54197B38CEL;
            String string2 = StringUtil.filterText((String)string);
            
            if (!(Minecraft.getInstance().gui.screen() instanceof ChatScreen)) return string2;
        
            {
                if (this.isBozeCommandAfterInsert(string2)) break block11;
                return string2;
            }
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        int n = 0;
        while (n < string.length()) {
            block13: {
                char c;
                block12: {
                    c = string.charAt(n);
                    
                    if (c == (int)b) break block12;
                
                    {
                        if (!StringUtil.isAllowedChatCharacter((int)c)) break block13;
                    }
                }
                stringBuilder.append(c);
            }
            ++n;
        }
        return stringBuilder.toString();
    }

    private boolean isBozeCommandAfterInsert(String string) {
        long l = a ^ 0x21991B4178C8L;
        int n = Math.min(this.cursorPos, this.highlightPos);
        int n2 = Math.max(this.cursorPos, this.highlightPos);
        String string2 = this.value.substring(0, n) + string + this.value.substring(n2);
        return string2.startsWith((String)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7987491991422968559L, (long)l)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0xAEF68B9DF00L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7274096613896883513L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

