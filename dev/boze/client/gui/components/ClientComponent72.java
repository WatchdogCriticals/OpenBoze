/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.DoubleState7;
import java.lang.invoke.CallSite;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent72
implements MinecraftAccessor {
    private static float a;
    private static float b;
    private boolean c = false;
    private float d = 0.0f;
    private float e = 0.0f;
    private float f = 0.0f;
    private float g = 0.0f;
    public static final ClientComponent72 h;
    private static final long i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        float f;
        float f2;
        float f3;
        block26: {
            float f4;
            float f5;
            float f6;
            long l;
            block25: {
                float f7;
                float f8;
                float f9;
                block24: {
                    ClientComponent72 clientComponent72;
                    block23: {
                        l = (Long)objectArray[0];
                        l = i ^ l;
                        CallSite callSite = ZkmStringPool.a("r", (long)1739298438515320594L, (long)l);
                        
                        if (callSite != null) return;
                    
                        {
                            if (ClientComponent72.l.player != null) break block23;
                        }
                        this.b(new Object[0]);
                        return;
                    }
                    
                    if (!HUD.x.ak.a().booleanValue()) {
                        this.d = 0.0f;
                        this.e = 0.0f;
                        this.f = 0.0f;
                        this.g = 0.0f;
                        this.c = false;
                        return;
                    }
                
                    f9 = ClientComponent72.l.player.getYRot();
                    f8 = ClientComponent72.l.player.getXRot();
                    
                    clientComponent72 = this;
                
                    {
                        if (clientComponent72.c) break block24;
                    }
                    a = f9;
                    b = f8;
                    this.c = true;
                    return;
                }
                f6 = Mth.wrapDegrees((float)(f9 - a));
                f5 = f8 - b;
                a = f9;
                b = f8;
                f3 = (float)(DoubleState7.a / 1000.0);
                f3 = Math.min(f3, 0.05f);
                
                f7 = f3;
            
                {
                    if (!(f7 <= 0.0f)) break block25;
                    return;
                }
            }
            float f10 = HUD.x.al.a(new Object[0]).floatValue();
            f2 = HUD.x.am.a(new Object[0]).floatValue();
            f = HUD.x.an.a(new Object[0]).floatValue();
            
            ClientComponent72 clientComponent72 = this;
            ClientComponent72 clientComponent722 = clientComponent72;
            f4 = clientComponent72.f + -f6 * f10 * 2.0f;
        
            {
                clientComponent722.f = f4;
                if (!HUD.x.ao.a().booleanValue()) break block26;
            }
            ClientComponent72 clientComponent72 = this;
            clientComponent72.g = clientComponent72.g + -f5 * f10 * 2.0f;
        }
        float f11 = 150.0f * f;
        float f12 = f2 * 2.0f * (float)Math.sqrt(f11);
        float f13 = -f11 * this.d - f12 * this.f;
        float f14 = -f11 * this.e - f12 * this.g;
        this.f += f13 * f3;
        this.g += f14 * f3;
        this.d += this.f * f3;
        this.e += this.g * f3;
        float f15 = 50.0f;
        this.d = Mth.clamp((float)this.d, (float)(-f15), (float)f15);
        this.e = Mth.clamp((float)this.e, (float)(-f15), (float)f15);
    }

    public float a(Object[] objectArray) {
        return this.d;
    }

    public float b(Object[] objectArray) {
        return this.e;
    }

    public void b(Object[] objectArray) {
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = 0.0f;
        this.c = false;
    }

    static {
        i = 26869531568646L;
        a = 0.0f;
        b = 0.0f;
        h = new ClientComponent72();
    }
}

