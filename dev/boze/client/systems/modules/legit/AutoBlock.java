/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.ModuleState6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class AutoBlock
extends Module {
    public static final AutoBlock x;
    private final Value0Setting y;
    private final SliderOption z;
    private final Value0Setting A;
    private int B;
    private long C;
    private static final long D;
    private static final Map G;

    public AutoBlock() {
        long l = D ^ 0x58CF460320DDL;
        long l2 = l ^ 0x6450EB11D77BL;
        super("AutoBlock", "Automatically right clicks after attacking an entity\nFor 1.8 sword blocking (via ViaVersion/etc.) - NOT 1.9+ shield blocking\n", HudGraphMode.Legit, l2);
        this.y = new Value0Setting("Delay", new int[]{0, 2}, 0, 20, 1, "Tick delay between attacking an entity and the right click");
        this.z = new SliderOption("Chance", 1.0, 0.0, 1.0, 0.01, "Probability to right click after attacking");
        this.A = new Value0Setting("MaxCPS", new int[]{6, 10}, 1, 20, 1, "Max right clicks per second, caps the rate even if Chance is 1.0");
        this.B = -1;
        this.C = 0L;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.B = -1;
        this.C = 0L;
    }

    @Override
    public void l() {
        this.B = -1;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void a(ModuleState6 var1_1) {
        block16: {
            block15: {
                block14: {
                    block13: {
                        v0 = var2_2 = AutoBlock.D ^ 57690506206412L;
                        v1 = v0 ^ 83541884008978L;
                        var4_3 = (int)(v1 >>> 48);
                        var5_4 = (int)(v1 << 16 >>> 48);
                        var6_5 = (int)(v1 << 32 >>> 32);
                        var7_6 = v0 ^ 38954833733310L;
                        var9_7 = ZkmStringPool.a("r", (long)3453270397628046844L, (long)var2_2);
                        
                        v2 = new Object[1];
                        v2[0] = var7_6;
                        if (ClientComponent80.a(v2)) break block13;
                    
                        return;
                    }
                    
                    if (!var1_1.a(new Object[0])) break block14;
                
                    return;
                }
                
                if (!(Math.random() > this.z.a(new Object[0]))) break block15;
            
                return;
            }
            var10_8 = this.y.g(new Object[0]);
            
            
            if (var10_8 <= 0) {
            }
            ** GOTO lbl52
        
            v7 = new Object[3];
            v7[2] = var6_5;
            v7[1] = (int)((char)var5_4);
            v7[0] = (int)((char)var4_3);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)3202746976218811097L, (long)var2_2);
        
            
            break block16;
lbl52:
            // 1 sources

            this.B = var10_8;
        
        }
    }

    @EventHandler
    public void a(SingletonHolder2 singletonHolder2) {
        int n;
        int n2;
        int n3;
        int n4;
        long l;
        block9: {
            block10: {
                CallSite callSite;
                block7: {
                    block8: {
                        long l2 = l = D ^ 0x7AD718C2AD51L;
                        long l3 = l2 ^ 0x5541AB24B8FL;
                        n4 = (int)(l3 >>> 48);
                        n3 = (int)(l3 << 16 >>> 48);
                        n2 = (int)(l3 << 32 >>> 32);
                        long l4 = l2 ^ 0x6DC2E7E55723L;
                        callSite = ZkmStringPool.a("r", (long)-7127431607306722116L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        n = ClientComponent80.a(objectArray);
                        if (callSite != false) break block7;
                        if (n != 0) break block8;
                    
                        return;
                    }
                    n = this.B;
                }
                
                if (callSite != false) break block9;
                if (n >= 0) break block10;
            
                return;
            }
            
            n = --this.B;
        
        }
        if (n < 0) {
            Object[] objectArray = new Object[3];
            objectArray[2] = n2;
            objectArray[1] = (int)((char)n3);
            objectArray[0] = (int)((char)n4);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7066359158201042108L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block5: {
            double d;
            long l;
            block6: {
                int n = (Integer)objectArray[0];
                int n2 = (Integer)objectArray[1];
                int n3 = (Integer)objectArray[2];
                long l2 = ((long)n << 48 | (long)n2 << 48 >>> 16 | (long)n3 << 32 >>> 32) ^ D;
                l = System.currentTimeMillis();
                double d2 = Math.max(1.0, (double)this.A.f(new Object[0]));
                double d3 = 1000.0 / d2;
                CallSite callSite = ZkmStringPool.a("r", (long)-2237434987927561895L, (long)l2);
                
                double d4 = (double)(l - this.C) - d3;
                d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                if (callSite != false) break block5;
            
                {
                    if (d >= 0) break block6;
                }
                this.B = -1;
                return;
            }
            ((KeyBindingAccessor)AutoBlock.l.options.keyUse).setClickCount(1);
            this.C = l;
            d = this.A.g(new Object[0]);
        }
        this.B = -1;
    }

    static {
        D = 82845618484842L;
        G = new HashMap(13);
        x = new AutoBlock();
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

