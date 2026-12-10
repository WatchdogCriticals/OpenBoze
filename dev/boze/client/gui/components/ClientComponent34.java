/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent34
implements MinecraftAccessor {
    public static final ClientComponent34 a;
    private boolean b;
    private float c;
    private float d;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block9: {
            block8: {
                var2_2 = (Long)var1_1[0];
                var2_2 = ClientComponent34.f ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)2279953039980870893L, (long)var2_2);
                
                v0 = ClientComponent34.l;
                if (var4_3 == null) break block8;
            
                {
                    if (v0.player == null) ** GOTO lbl19
                }
                v0 = ClientComponent34.l;
            }
            
            if (v0.gameMode != null) break block9;
lbl19:
            // 2 sources

            return;
        
        }
        v4 = new Object[3];
        v4[2] = Float.valueOf(ClientComponent34.d(new Object[0]));
        v4[1] = Float.valueOf(ClientComponent34.c(new Object[0]));
        v4[0] = NCPGrimMode4.Grim;
        var5_4 = ClientComponent5.a(v4);
        Bootstrap.d.post(var5_4);
        this.b = var5_4.a(new Object[0]);
        this.c = var5_4.e;
        this.d = var5_4.f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block9: {
            block8: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = ClientComponent34.f ^ var2_2;
                var4_3 = v0 ^ 102328650394517L;
                var6_4 = v0 ^ 82418772886748L;
                var8_5 = ZkmStringPool.a("r", (long)-912149661175033826L, (long)var2_2);
                
                v1 = ClientComponent34.l;
                if (var8_5 == null) break block8;
            
                {
                    if (v1.player == null) ** GOTO lbl22
                }
                v1 = ClientComponent34.l;
            }
            
            if (v1.gameMode != null) break block9;
lbl22:
            // 2 sources

            return;
        
        }
        v5 = new Object[1];
        v5[0] = var6_4;
        v6 = new Object[1];
        v6[0] = var4_3;
        v7 = new Object[5];
        v7[4] = ClientComponent34.a.a(new Object[0]);
        v7[3] = ClientComponent34.a(v6);
        v7[2] = Float.valueOf(this.b(v5));
        v7[1] = Float.valueOf(ClientComponent34.c(new Object[0]));
        v7[0] = SequentialVanillaMode.Vanilla;
        var9_6 = ClientComponent8.a(v7);
        Bootstrap.d.post(var9_6);
    }

    public boolean a(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(Object[] objectArray) {
        float f;
        block6: {
            ClientComponent34 clientComponent34;
            block5: {
                long l = (Long)objectArray[0];
                l = ClientComponent34.f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1136311486592953486L, (long)l);
                
                clientComponent34 = this;
                if (callSite == null) break block5;
            
                {
                    if (!clientComponent34.a(new Object[0])) break block6;
                }
                clientComponent34 = this;
            }
            f = clientComponent34.c;
            return f;
        }
        f = ClientComponent34.l.player.getYRot();
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float b(Object[] objectArray) {
        float f;
        block6: {
            ClientComponent34 clientComponent34;
            block5: {
                long l = (Long)objectArray[0];
                l = ClientComponent34.f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-493688997556430225L, (long)l);
                
                clientComponent34 = this;
                if (callSite == null) break block5;
            
                {
                    if (!clientComponent34.a(new Object[0])) break block6;
                }
                clientComponent34 = this;
            }
            f = clientComponent34.d;
            return f;
        }
        f = ClientComponent34.l.player.getXRot();
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Vec3 a(Object[] objectArray) {
        Vec3 vec3;
        block5: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            float f = ClientComponent34.d(new Object[0]) * ((float)Math.PI / 180);
            float f2 = -ClientComponent34.c(new Object[0]) * ((float)Math.PI / 180);
            CallSite callSite = ZkmStringPool.a("r", (long)-2995166859301194458L, (long)l);
            float f3 = Mth.cos((double)f2);
            float f4 = Mth.sin((double)f2);
            float f5 = Mth.cos((double)f);
            float f6 = Mth.sin((double)f);
            
            vec3 = new Vec3((double)(f4 * f5), (double)(-f6), (double)(f3 * f5));
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-3090522714988474732L, (long)l) == false ? 1 : 0) != 0, (long)-3043311510264752318L, (long)l);
            }
        }
        return vec3;
    }

    public static float c(Object[] objectArray) {
        return ((ClientPlayerEntityAccessor)ClientComponent34.l.player).getLastYawClient();
    }

    public static float d(Object[] objectArray) {
        return ((ClientPlayerEntityAccessor)ClientComponent34.l.player).getLastPitchClient();
    }

    static {
        f = 68419720597165L;
        long l = f ^ 0x2FC7E048635AL;
        a = new ClientComponent34();
        ZkmStringPool.a("r", (Object)new Module[1], (long)2966857404791803682L, (long)l);
    }
}

