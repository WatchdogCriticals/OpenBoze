/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.KeyInputMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;

public class AutoWalk
extends Module {
    public static final AutoWalk x;
    public final ToggleOption y;
    public final ModeOption z;
    private LongState16 A;
    private Float B;
    private static final long C;
    private static final Map F;
    private static final long G;

    public AutoWalk() {
        long l = C ^ 0x19436C7DF1DEL;
        long l2 = l ^ 0x2FED1389BFBAL;
        super("AutoWalk", "Makes you walk automatically", HudGraphMode.Movement, l2);
        this.y = new ToggleOption("Backwards", false, "Walk backwards");
        this.z = new ModeOption("Mode", KeyInputMode.Key, "Mode");
        this.A = new LongState16();
        this.B = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        block11: {
            long l2 = l = C ^ 0x35E8083F8E28L;
            long l3 = l2 ^ 0x28CC25FECD98L;
            long l4 = l2 ^ 0x5D4B1C4D65DCL;
            this.B = null;
            CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (!ClientComponent80.a(objectArray)) return;
        
            
            
            if (!BaritoneBlockHelper.a()) break block11;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            BaritoneBlockHelper.c(objectArray);
        
        }
        
        if (this.y.a().booleanValue()) {
            AutoWalk.l.options.keyDown.setDown(false);
            return;
        }
    
        AutoWalk.l.options.keyUp.setDown(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        long l;
        block20: {
            long l2 = l = C ^ 0x7864FEB1942AL;
            long l3 = l2 ^ 0x10C7EAC37FDEL;
            long l4 = l2 ^ 0x21C7710C3E66L;
            CallSite callSite = ZkmStringPool.a("r", (long)2156302268354294300L, (long)l);
            
            if (this.z.a() != KeyInputMode.Key) return;
        
            {
                boolean bl = BaritoneBlockHelper.a();
                if (!bl) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            boolean bl = BaritoneBlockHelper.c(objectArray);
            if (bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                BaritoneBlockHelper.c(objectArray2);
            }
        }
        
        if (this.y.a().booleanValue()) {
            AutoWalk.l.options.keyDown.setDown(true);
            return;
        }
    
        AutoWalk.l.options.keyUp.setDown(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=800)
    public void a(BooleanState booleanState) {
        long l;
        block20: {
            long l2 = l = C ^ 0x706A6E255B7DL;
            long l3 = l2 ^ 0x18C97A57B089L;
            long l4 = l2 ^ 0x29C9E198F131L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3261818394982957749L, (long)l);
            
            if (this.z.a() != KeyInputMode.Input) return;
        
            {
                boolean bl = BaritoneBlockHelper.a();
                if (!bl) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            boolean bl = BaritoneBlockHelper.c(objectArray);
            if (bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                BaritoneBlockHelper.c(objectArray2);
            }
        }
        
        if (this.y.a().booleanValue()) {
            booleanState.b = false;
            booleanState.c = true;
            return;
        }
    
        booleanState.b = true;
        booleanState.c = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 playerHelper2) {
        block18: {
            int n;
            float f;
            long l;
            block22: {
                block23: {
                    Float f2;
                    CallSite callSite;
                    long l2;
                    block20: {
                        block21: {
                            boolean bl;
                            block19: {
                                long l3 = l2 = C ^ 0x2479A0C30F6EL;
                                l = l3 ^ 0x9B197B326B1L;
                                long l4 = l3 ^ 0x7DDA2F7EA522L;
                                callSite = ZkmStringPool.a("r", (long)-8743486474653865640L, (long)l2);
                                
                                if (this.z.a() != KeyInputMode.Baritone) break block18;
                            
                                {
                                    bl = BaritoneBlockHelper.a();
                                    if (callSite == null) break block19;
                                    if (!bl) break block18;
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                bl = BaritoneBlockHelper.c(objectArray);
                            }
                            
                            if (bl) break block18;
                        
                            {
                                f2 = this.B;
                                if (callSite == null) break block20;
                                if (f2 != null) break block21;
                            }
                            this.B = Float.valueOf(AutoWalk.l.player.getYRot());
                        }
                        f2 = this.B;
                    }
                    
                    f = f2.floatValue();
                    n = this.y.a().booleanValue();
                    if (callSite == null) break block22;
                    if (n == false) break block23;
                
                    n = (int)G;
                    break block22;
                }
                n = false;
            }
            float f3 = (float)Math.toRadians(Mth.wrapDegrees((float)(f - (float)n)));
            int n2 = (int)Math.floor(AutoWalk.l.player.position().x - (double)Mth.sin((double)f3) * 30.0);
            int n3 = (int)Math.floor(AutoWalk.l.player.position().z + (double)Mth.cos((double)f3) * 30.0);
            Object[] objectArray = new Object[3];
            objectArray[2] = n3;
            objectArray[1] = n2;
            objectArray[0] = l;
            BaritoneBlockHelper.e(objectArray);
            this.A.a(new Object[0]);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        C = 71919987560360L;
        F = new HashMap(13);
        long l = C ^ 0x20C6950ABB1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6366663532404058028L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                G = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AutoWalk();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

