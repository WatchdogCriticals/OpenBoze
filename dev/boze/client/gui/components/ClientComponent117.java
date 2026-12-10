/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ServerboundContainerClickPacket
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BudgetStrictMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord3;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent117
implements MinecraftAccessor {
    public static final ClientComponent117 a;
    public static boolean b;
    private final float[] c = new float[5];
    private long d = 0L;
    private long e = 0L;
    private int f = 0;
    private final Queue g = new ConcurrentLinkedQueue();
    private static final long h;
    private static final Map k;

    private ClientComponent117() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l;
        block23: {
            int n;
            long l2;
            long l3;
            block22: {
                block21: {
                    long l4;
                    block20: {
                        long l5;
                        l = (Long)objectArray[0];
                        l3 = (Long)objectArray[1];
                        l4 = (l3 = h ^ l3) ^ 0x6D0AD77083A9L;
                        l2 = l - this.d;
                        CallSite callSite = ZkmStringPool.a("r", (long)-3648241219015490370L, (long)l3);
                        
                        long l6 = l - this.e;
                        l5 = l6 == 0L ? 0 : (l6 < 0L ? -1 : 1);
                    
                        {
                            if (l5 >= 0) break block20;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = l;
                        this.b(objectArray2);
                        return;
                    }
                    
                    
                    if (l2 < 1000L) break block21;
                
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = l;
                    this.b(objectArray3);
                    return;
                
                }
                
                if (l2 >= 200L) break block22;
                break block23;
            
            }
            int n2 = (int)((float)l2 / 200.0f);
            for (n = 0; n < 5 - n2; ++n) {
                
                this.c[5 - (n + 1)] = this.c[5 - (n + 1 + n2)];
                continue;
            
            }
            n = 0;
            while (true) {
                
                if (n >= n2) break;
            
                {
                    this.c[n] = 0.0f;
                    ++n;
                    continue;
                }
                break;
            }
            this.d += 200L * (long)n2;
        }
        this.e = l;
    }

    private void b(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            long l2 = (Long)objectArray[1];
            l2 = h ^ l2;
            CallSite callSite = ZkmStringPool.a("r", (long)-7549174083426738469L, (long)l2);
            for (int i = 0; i < 5; ++i) {
                
                this.c[i] = 0.0f;
                if (callSite != null) {
                    continue;
                }
                break block4;
            
            }
            this.d = this.e = l;
        }
    }

    private float a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return this.c[n];
    }

    private float b(Object[] objectArray) {
        float f;
        block2: {
            long l = (Long)objectArray[0];
            l = h ^ l;
            float f2 = 0.0f;
            CallSite callSite = ZkmStringPool.a("r", (long)-2042494273704433081L, (long)l);
            for (int i = 0; i < 5; ++i) {
                f = f2 + this.c[i];
                if (callSite != null) {
                    f2 = f;
                    continue;
                }
                break block2;
            }
            f = f2;
        }
        return f;
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l2 = (l = h ^ l) ^ 0x7BB91D245D9DL;
        CallSite callSite = ZkmStringPool.a("r", (long)5264677834455466223L, (long)l);
        long l3 = System.currentTimeMillis();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = l3;
        this.a(objectArray2);
        this.c[0] = this.c[0] + f;
        CallSite callSite2 = callSite;
        
        this.f += (int)Math.ceil(f);
        if (ZkmStringPool.a("r", (long)5365593351104532990L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new int[1], (long)5190680867459086758L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        float f;
        block24: {
            CallSite callSite;
            long l;
            block23: {
                long l2;
                long l3;
                float f2;
                block22: {
                    BudgetStrictMode budgetStrictMode;
                    BudgetStrictMode budgetStrictMode2;
                    block20: {
                        BudgetStrictMode budgetStrictMode3;
                        block21: {
                            l = (Long)objectArray[0];
                            f2 = ((Float)objectArray[1]).floatValue();
                            long l4 = l = h ^ l;
                            l3 = l4 ^ 0x2D155CFEF21FL;
                            l2 = l4 ^ 0x60A20149DCE6L;
                            budgetStrictMode3 = (BudgetStrictMode)AntiCheat.x.N.a();
                            callSite = ZkmStringPool.a("r", (long)-1833613534407299219L, (long)l);
                            
                            budgetStrictMode2 = budgetStrictMode3;
                            budgetStrictMode = BudgetStrictMode.Off;
                            if (callSite == null) break block20;
                        
                            {
                                if (budgetStrictMode2 != budgetStrictMode) break block21;
                                return true;
                            }
                        }
                        budgetStrictMode2 = budgetStrictMode3;
                        budgetStrictMode = BudgetStrictMode.Strict;
                    }
                    
                    if (budgetStrictMode2 != budgetStrictMode) break block22;
                
                    {
                        boolean bl = this.f + (int)Math.ceil(f2);
                        if (callSite == null) return bl;
                        if (bl > true) return false;
                    }
                    return true;
                }
                long l5 = System.currentTimeMillis();
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = l5;
                this.a(objectArray2);
                float f3 = this.a(new Object[]{0}) + f2;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                float f4 = this.b(objectArray3) + f2;
                
                float f5 = f3 - 3.5f;
                f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                if (callSite == null) break block23;
            
                {
                    if (f > 0) break block24;
                }
                float f6 = f4 - 13.0f;
                f = f6 == 0.0f ? 0 : (f6 < 0.0f ? -1 : 1);
            }
            
            if (callSite == null) return (boolean)f;
            if (f > 0) break block24;
        
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=-200)
    public void a(ModuleState11 moduleState11) {
        boolean bl;
        long l;
        long l2;
        long l3;
        block16: {
            CallSite callSite;
            long l4;
            block15: {
                long l5 = l3 = h ^ 0x7052A709BF34L;
                l2 = l5 ^ 0x3BAA77E284ACL;
                l4 = l5 ^ 0x57E134B1F141L;
                l = l5 ^ 0x293E7F355BE9L;
                callSite = ZkmStringPool.a("r", (long)7026455071587133538L, (long)l3);
                
                bl = moduleState11.c instanceof ServerboundContainerClickPacket;
                if (callSite == null) break block15;
            
                {
                    if (!bl) return;
                }
                bl = moduleState11.a(new Object[0]);
            }
            
            if (callSite == null) break block16;
        
            {
                if (bl) return;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(1.0f);
            objectArray[0] = l4;
            this.c(objectArray);
            bl = b;
        }
        
        if (!bl) return;
    
        {
            if (ClientComponent117.l.player == null) return;
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = ClientComponent117.l.player.tickCount;
        objectArray[1] = Float.valueOf(this.a(new Object[]{0}));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        objectArray[2] = Float.valueOf(this.b(objectArray2));
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l2;
        objectArray3[1] = new Object[0];
        objectArray3[0] = "[FastClickBudget @%d] click recorded | bucket[0]=%.1f | total=%.1f".formatted(objectArray);
        ChatImpl.c(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(PlayerHelper3 var1_1) {
        v0 = var2_2 = ClientComponent117.h ^ 4062438411962L;
        var4_3 = v0 ^ 25485659331438L;
        var6_4 = v0 ^ 25745539269790L;
        var8_5 = v0 ^ 79478585423138L;
        var10_6 = v0 ^ 126091890011981L;
        var12_7 = ZkmStringPool.a("r", (long)1156449062565321196L, (long)var2_2);
        
        
        v1 = new Object[1];
        v1[0] = var4_3;
        if (!ClientComponent80.a(v1)) {
            return;
        }
    
    
        this.f = 0;
        var13_8 = System.currentTimeMillis();
        v4 = new Object[2];
        v4[1] = var6_4;
        v4[0] = var13_8;
        this.a(v4);
        while (this.g.isEmpty() == false) {
            block34: {
                block35: {
                    block33: {
                        var15_11 = (DataRecord3)this.g.peek();
                        
                        if (var15_11 == null) {
                            return;
                        }
                    
                        
                        if (var13_8 - var15_11.b < 1000L) break block33;
                    
                        v7 = true;
                        break block35;
                    }
                    v7 = false;
                }
                var16_9 = v7;
                
                v8 = var16_9;
            
                {
                    if (v8) ** GOTO lbl67
                    v12 = this;
                }
                v13 = new Object[2];
                v13[1] = Float.valueOf(1.0f);
                v13[0] = var10_6;
                
                if (v12.a(v13) == false) return;
lbl67:
                // 2 sources

                v14 = this.g.poll();
            
                var17_10 = (DataRecord3)v14;
                
                if (var17_10 == null) continue;
            
                {
                    if (!ClientComponent117.b || ClientComponent117.l.player == null) break block34;
                }
                v20 = new Object[3];
                v20[2] = var8_5;
                v20[1] = new Object[0];
                v20[0] = "[FastClickBudget @%d] executing deferred click%s".formatted(new Object[]{ClientComponent117.l.player.tickCount, var16_9 != false ? " (TIMEOUT)" : ""});
                ChatImpl.c(v20);
            }
            var17_10.a.run();
        }
    }

    static {
        h = 80062671477196L;
        k = new HashMap(13);
        a = new ClientComponent117();
        b = false;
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

