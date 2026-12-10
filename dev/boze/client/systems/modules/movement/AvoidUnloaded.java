/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.SectionPos
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.VelocityTimerMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.SectionPos;
import net.minecraft.world.phys.Vec3;

public class AvoidUnloaded
extends Module {
    public static final AvoidUnloaded x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private static final long A;
    private static final Map D;

    private AvoidUnloaded() {
        long l = A ^ 0x551FE6BDA8A8L;
        long l2 = l ^ 0x95509424FE9L;
        super("AvoidUnloaded", "Prevents you from moving into unloaded chunks\nElytraFly's own AvoidUnloaded will over-ride this\n", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", VelocityTimerMode.Velocity, "How to avoid unloaded chunks\n - Velocity: Zero out horizontal movement\n - Timer: Slow down game tick speed\n");
        this.z = new ValueSetting2("TicksAhead", 5, 1, 20, 1, "How many ticks ahead to check for unloaded chunks");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    var2_2 = AvoidUnloaded.A ^ var2_2;
                    var4_3 = ZkmStringPool.a("r", (long)-6449789875006551667L, (long)var2_2);
                    
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)-6445536094566969583L, (long)var2_2);
                    if (var4_3 == null) break block13;
                
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v0 /* !! */  = (CallSite)ElytraFly.x.z.a();
                }
                
                v3 = var4_3;
                if (var2_2 > 0L) {
                    if (v3 == null) break block15;
                }
                ** GOTO lbl33
            
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v0 /* !! */  = (CallSite)AvoidUnloaded.l.player.isFallFlying();
            }
            
            v3 = var4_3;
lbl33:
            // 2 sources

            if (v3 == null) return (boolean)v0 /* !! */ ;
            if (v0 /* !! */  == false) break block14;
        
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    private boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                double d = (Double)objectArray[1];
                double d2 = (Double)objectArray[2];
                l = A ^ l;
                int n = SectionPos.posToSectionCoord((double)(AvoidUnloaded.l.player.getX() + d * (double)this.z.a(new Object[0]).intValue()));
                int n2 = SectionPos.posToSectionCoord((double)(AvoidUnloaded.l.player.getZ() + d2 * (double)this.z.a(new Object[0]).intValue()));
                CallSite callSite = ZkmStringPool.a("r", (long)-5364359083132790147L, (long)l);
                
                bl = AvoidUnloaded.l.level.getChunkSource().hasChunk(n, n2);
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        AvoidUnloaded avoidUnloaded;
        long l;
        long l2;
        long l3;
        block22: {
            AvoidUnloaded avoidUnloaded2;
            boolean bl;
            long l4 = l3 = A ^ 0xFC4EEEE329EL;
            long l5 = l4 ^ 0x4FE981D6CC17L;
            l2 = l4 ^ 0x7861D28A817DL;
            l = l4 ^ 0x3BDADC65E079L;
            long l6 = l4 ^ 0x31F3C8E2928DL;
            CallSite callSite = ZkmStringPool.a("r", (long)1332401631873236365L, (long)l3);
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l5;
            ModuleHelper5.b(objectArray);
            CallSite callSite2 = callSite;
            
            bl = moduleState17.f;
        
            {
                if (bl) return;
                avoidUnloaded2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l6;
            if (ZkmStringPool.a("\u00fd", (Object)avoidUnloaded2, (Object)objectArray2, (long)1226449618284516878L, (long)l3) != false) {
                return;
            }
            
            
            if (this.y.a() != VelocityTimerMode.Velocity) break block22;
        
        
            {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = moduleState17.e.z;
                objectArray3[1] = moduleState17.e.x;
                objectArray3[0] = l2;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1242337664029778994L, (long)l3) == false) return;
            }
            moduleState17.e = new Vec3(0.0, moduleState17.e.y, 0.0);
            moduleState17.f = true;
            AvoidUnloaded.l.player.setDeltaMovement(0.0, AvoidUnloaded.l.player.getDeltaMovement().y, 0.0);
            return;
        }
        
        
        Object[] objectArray = new Object[3];
        objectArray[2] = AvoidUnloaded.l.player.getDeltaMovement().z;
        objectArray[1] = AvoidUnloaded.l.player.getDeltaMovement().x;
        objectArray[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1242337664029778994L, (long)l3) == false) return;
    
        avoidUnloaded = this;
    
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = (double)0.1f;
        objectArray[1] = 49;
        objectArray[0] = avoidUnloaded;
        ModuleHelper5.a(objectArray);
    }

    @Override
    public void l() {
        long l = A ^ 0x5F0C9834270DL;
        long l2 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l2;
        ModuleHelper5.b(objectArray);
    }

    static {
        A = 47887765743245L;
        D = new HashMap(13);
        x = new AvoidUnloaded();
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

