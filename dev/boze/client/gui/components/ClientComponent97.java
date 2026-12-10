/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent93;
import dev.boze.client.utils.EntityHelper10;
import dev.boze.client.utils.VectorHelper7;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData45;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.function.Consumer;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ClientComponent97
implements MinecraftAccessor {
    private final Consumer a;
    private Vec3 b = Vec3.ZERO;
    private Vec3 c = null;
    private Vec3 d = null;
    private int e = -1;
    private int f = Integer.MIN_VALUE;
    private Vec3 g = Vec3.ZERO;
    private static final long h = 65976500362113L;

    public ClientComponent97(Consumer consumer, long l) {
        this.a = consumer;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = Vec3.ZERO;
        this.c = null;
        this.d = null;
        this.e = -1;
        this.f = Integer.MIN_VALUE;
        this.g = Vec3.ZERO;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block35: {
            block34: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (Integer)var1_1[1];
                var5_4 = (var2_2 << 32 | (long)var4_3 << 32 >>> 32) ^ ClientComponent97.h;
                var8_5 = ClientComponent97.l.player.position();
                var7_6 = ZkmStringPool.a("r", (long)7258314582820862557L, (long)var5_4);
                
                v0 = this;
            
                {
                    if (v0.f != ClientComponent97.l.player.tickCount - 1) break block34;
                }
                this.b = this.g;
                this.d = this.g;
                this.c = var8_5;
                ClientComponent97.l.player.setDeltaMovement(this.g);
                return;
            }
            
            v3 = this.c;
        
            {
                var9_7 = v3 == null ? null : var8_5.subtract(this.c);
            }
            
            this.c = var8_5;
            v6 = this.d;
        
            {
                if (v6 == null) break block35;
                if (var9_7 == null) ** GOTO lbl51
            }
            
            
            if (!(var9_7.distanceTo(this.d) < 1.0)) break block35;
        
lbl51:
            // 2 sources

            this.b = this.d;
            return;
        
        }
        
        
        if (var9_7 == null) return;
    
    
        {
            v16 = this.d;
        }
        
        if (v16 != null) {
            this.a.accept(String.format("DESYNC (wind-up reset): delta=%.2f b/t asked=%.2f b/t dist=%.2f", new Object[]{var9_7.length(), this.d.length(), var9_7.distanceTo(this.d)}));
        }
    
        this.b = var9_7;
        this.d = null;
    }

    public Vec3 a(Object[] objectArray) {
        return this.b;
    }

    public void c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        this.b = vec3;
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = h ^ l;
        
        bl = this.d != null;
    
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block25: {
            block24: {
                block23: {
                    block22: {
                        l = (Long)objectArray[0];
                        long l2 = l = h ^ l;
                        long l3 = l2 ^ 0x7ABCC0852C55L;
                        long l4 = l2 ^ 0x654107954088L;
                        callSite = ZkmStringPool.a("r", (long)-6840223885554679819L, (long)l);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        bl = ClientComponent107.b(objectArray2);
                        if (callSite != false) break block22;
                    
                        {
                            if (!bl) return false;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        bl = ClientComponent93.c(objectArray3);
                    }
                    
                    if (callSite != false) break block23;
                
                    {
                        if (bl) return false;
                    }
                    bl = ClientComponent97.l.player.isInWater();
                }
                
                if (callSite != false) break block24;
            
                {
                    if (bl) return false;
                }
                bl = ClientComponent97.l.player.isUnderWater();
            }
            
            if (callSite != false) break block25;
        
            {
                if (bl) return false;
            }
            bl = ClientComponent97.l.player.isInLava();
        }
        
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        block5: {
            int n;
            long l = (Long)objectArray[0];
            l = h ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)9055479561217516364L, (long)l);
            
            n = this.e;
            if (callSite != false) return n != 0;
        
            if (n != ClientComponent97.l.player.tickCount) break block5;
            return false;
        }
        this.e = ClientComponent97.l.player.tickCount;
        return 1 != 0;
    }

    public ClientData45 a(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        float f2 = ((Float)objectArray[2]).floatValue();
        float f3 = ((Float)objectArray[3]).floatValue();
        float f4 = ((Float)objectArray[4]).floatValue();
        double d = (Double)objectArray[5];
        long l2 = l = h ^ l;
        long l3 = l2 ^ 0x78D4D7BCC0DL;
        long l4 = l2 ^ 0x230D8DE59680L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = Float.valueOf(f2);
        objectArray2[0] = Float.valueOf(f);
        Vec3 vec3 = VectorHelper7.a(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = Float.valueOf(f4);
        objectArray3[0] = Float.valueOf(f3);
        Vec3 vec32 = VectorHelper7.a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = this.b;
        objectArray4[1] = ClientComponent97.l.player;
        objectArray4[0] = l4;
        double d2 = EntityHelper10.a(objectArray4);
        Object[] objectArray5 = new Object[8];
        objectArray5[7] = d;
        objectArray5[6] = 1.7;
        objectArray5[5] = d2;
        objectArray5[4] = Float.valueOf(f);
        objectArray5[3] = l3;
        objectArray5[2] = vec32;
        objectArray5[1] = vec3;
        objectArray5[0] = this.b;
        return EntityHelper10.a(objectArray5);
    }

    public void d(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        ClientComponent97.l.player.setDeltaMovement(vec3);
        moduleState17.f = true;
        moduleState17.e = vec3;
        this.d = vec3;
    }

    public boolean d(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = h ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5894951829763723049L, (long)l);
                
                double d2 = this.b.length() - 0.05;
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != false) break block2;
                if (d <= 0) break block3;
            
                d = 1.0;
                break block2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public Vec3 b(Object[] objectArray) {
        Vec3 vec3;
        block2: {
            Vec3 vec32;
            block3: {
                ClientData45 clientData45 = (ClientData45)objectArray[0];
                long l = (Long)objectArray[1];
                l = h ^ l;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = new Vec3(0.0, -0.01, 0.0);
                objectArray2[0] = clientData45;
                vec32 = EntityHelper10.b(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)-4143148526675766204L, (long)l);
                
                vec3 = vec32;
                if (callSite == false) break block2;
                if (!(vec3.length() < 0.001)) break block3;
            
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = new Vec3(0.0, 0.01, 0.0);
                objectArray3[0] = clientData45;
                vec32 = EntityHelper10.b(objectArray3);
            }
            vec3 = vec32;
        }
        return vec3;
    }

    public void e(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        this.f = ClientComponent97.l.player.tickCount;
        this.g = this.b;
        ClientComponent97.l.player.setDeltaMovement(this.b);
        moduleState17.f = true;
        moduleState17.e = Vec3.ZERO;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = h ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)678586247642961805L, (long)l);
        
        if (ClientComponent97.l.player == null) return 0 != 0;
    
        {
            int n = this.f;
            if (callSite != false) return n != 0;
            if (n != ClientComponent97.l.player.tickCount) return 0 != 0;
        }
        return 1 != 0;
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

