/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.gui.screens;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class BindScreen
extends Screen
implements MinecraftAccessor {
    private final Module a;
    private static final long c = 50626628854284L;
    private static final Map f;
    private static final long g;

    public BindScreen(Module module, long l) {
        super((Component)Component.literal((String)"Bind Selector"));
        this.a = module;
    }

    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
        block5: {
            long l;
            long l2 = l = c ^ 0x3821B0B43241L;
            long l3 = l2 ^ 0x1C9E8602596CL;
            long l4 = l2 ^ 0x4A3D5F96F754L;
            long l5 = l2 ^ 0x8E41AA00B54L;
            long l6 = l2 ^ 0x4CED942DD6EBL;
            long l7 = l2 ^ 0x3E355BF237AL;
            long l8 = l2 ^ 0x752D3BDA0080L;
            CallSite callSite = ZkmStringPool.a("r", (long)-7543241416873314585L, (long)l);
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l8;
            objectArray2[0] = 1.5;
            ClientAccessor23.a(objectArray).k(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l6;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l6;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "Please press a key or mouse button to bind";
            objectArray5[0] = l4;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l6;
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l3;
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = l7;
            objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7733311520135782300L, (long)l);
            objectArray8[2] = (double)BindScreen.l.getWindow().getGuiScaledHeight() * 0.5 - ClientAccessor23.a(objectArray6).h(objectArray7) * 0.5;
            objectArray8[1] = (double)BindScreen.l.getWindow().getGuiScaledWidth() * 0.5 - ClientAccessor23.a(objectArray4).f(objectArray5) * 0.5;
            objectArray8[0] = "Please press a key or mouse button to bind";
            ClientAccessor23.a(objectArray3).j(objectArray8);
            CallSite callSite2 = callSite;
            
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l6;
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = l5;
            objectArray10[0] = guiGraphicsExtractor;
            ClientAccessor23.a(objectArray9).o(objectArray10);
            if (callSite2 == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-7760164911543595066L, (long)l) == false ? 1 : 0) != 0, (long)-7741152735442528752L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean keyPressed(KeyEvent var1_1) {
        block11: {
            block10: {
                var2_2 = BindScreen.c ^ 7715758847017L;
                var4_3 = ZkmStringPool.a("r", (long)1241087770435580047L, (long)var2_2);
                
                if (var4_3 != null) break block10;
            
                {
                    if (var1_1.input() != (int)BindScreen.g) ** GOTO lbl17
                }
                this.a.i.c(new Object[]{ClientComponent113.a(new Object[0])});
            }
            
            if (var4_3 == null) break block11;
lbl17:
            // 2 sources

            v2 = new Object[2];
            v2[1] = var1_1.input();
            v2[0] = true;
            this.a.i.b(v2);
        
        }
        
        this.onClose();
        if (ZkmStringPool.a("r", (long)1307842714692929966L, (long)var2_2) == false) return v4;
        ZkmStringPool.a("r", (Object)new String[4], (long)1365857176541880044L, (long)var2_2);
        return true;
    
    }

    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean bl) {
        Object[] objectArray = new Object[2];
        objectArray[1] = mouseButtonEvent.button();
        objectArray[0] = false;
        this.a.i.b(objectArray);
        this.onClose();
        return true;
    }

    public boolean shouldCloseOnEsc() {
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x5E98825474DAL;
        f = new HashMap(13);
        ZkmStringPool.a("r", null, (long)-3312636938263552481L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -972238913272771802L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

