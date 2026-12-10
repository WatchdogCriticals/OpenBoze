/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AngleCardinalMode;
import dev.boze.client.enums.CreativeControlMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.systems.modules.movement.GrimDisabler;
import dev.boze.client.systems.modules.render.Waypoints;
import dev.boze.client.utils.PlayerHelper2;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;

public class RotationLock
extends Module {
    public static final RotationLock x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ValueSetting9 A;
    private final ValueSetting9 B;
    public final ValueSetting6 C;
    private final Random D;
    private static final long E;
    private static final Map H;

    public RotationLock() {
        long l = E ^ 0x7D28499805D9L;
        long l2 = l ^ 0x418DFD9DB6F0L;
        super("RotationLock", "Locks your rotation", HudGraphMode.Misc, l2);
        this.y = new ModeOption("LockYaw", AngleCardinalMode.Angle, "Yaw lock mode\n - Off: No yaw lock\n - Angle: Locks yaw to specified angle\n - Cardinal: Locks yaw to nearest cardinal (90) direction on activation\n - InterCardinal: Locks yaw to nearest inter-cardinal (45) direction on activation\n - Waypoint: Locks yaw to face the waypoint selected using the command\n.rotationlock <waypoint name>\n");
        this.z = new ToggleOption("LockPitch", false, "Lock pitch");
        this.A = new ValueSetting9("Yaw", 0.0f, -180.0f, 180.0f, 0.1f, "Yaw", () -> {
            boolean bl;
            long l = E ^ 0x5B3DEC89F8F2L;
            
            bl = this.y.a() == AngleCardinalMode.Angle;
        
            return bl;
        });
        this.B = new ValueSetting9("Pitch", 0.0f, -90.0f, 90.0f, 0.1f, "Pitch", () -> this.z.a());
        this.C = new ValueSetting6("WaypointName", "", "Waypoint to face", () -> {
            boolean bl;
            long l = E ^ 0x4F7587B48615L;
            
            bl = this.y.a() == AngleCardinalMode.Waypoint;
        
            return bl;
        });
        this.D = new Random();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block61: {
            block67: {
                block65: {
                    block66: {
                        block64: {
                            block62: {
                                block63: {
                                    block60: {
                                        block58: {
                                            block59: {
                                                block57: {
                                                    v0 = var2_2 = RotationLock.E ^ 125639402280502L;
                                                    var4_3 = v0 ^ 97653859458024L;
                                                    var6_4 = v0 ^ 22428575861070L;
                                                    var8_5 = ZkmStringPool.a("r", (long)2585846556082921933L, (long)var2_2);
                                                    
                                                    v1 = this.y.a();
                                                    v2 = AngleCardinalMode.Angle;
                                                
                                                    {
                                                        if (v1 != v2) break block57;
                                                    }
                                                    RotationLock.l.player.setYRot(this.A.a(new Object[0]).floatValue());
                                                    break block61;
                                                }
                                                
                                                
                                                if (this.y.a() != AngleCardinalMode.Cardinal) ** GOTO lbl55
                                            
                                            
                                                {
                                                    v10 = RotationLock.l.player;
                                                    v11 = Math.round(RotationLock.l.player.getYRot() / 90.0f) * 90;
                                                    if (ZkmStringPool.a("\u00fd", (Object)GrimDisabler.x, (Object)new Object[0], (long)2471592201417853905L, (long)var2_2) == false) break block58;
                                                }
                                                v12 = this.D.nextBoolean();
                                                
                                                if (!v12) break block59;
                                                v13 = 0.1f;
                                                break block60;
                                            
                                            }
                                            v13 = -0.1f;
                                            break block60;
                                        }
                                        v13 = 0.0f;
                                    }
                                    
                                    v10.setYRot(v11 + v13);
                                    break block61;
lbl55:
                                    // 1 sources

                                    v15 = this.y.a();
                                    v16 = AngleCardinalMode.InterCardinal;
                                
                                    
                                    
                                    if (v15 != v16) ** GOTO lbl-1000
                                
                                
                                    {
                                        v22 = RotationLock.l.player;
                                        v23 = Math.round(RotationLock.l.player.getYRot() / 45.0f) * 45;
                                        if (ZkmStringPool.a("\u00fd", (Object)GrimDisabler.x, (Object)new Object[0], (long)2471592201417853905L, (long)var2_2) == false) break block62;
                                    }
                                    v24 = this.D.nextBoolean();
                                    
                                    if (!v24) break block63;
                                    v25 = 0.1f;
                                    break block64;
                                
                                }
                                v25 = -0.1f;
                                break block64;
                            }
                            v25 = 0.0f;
                        }
                        
                        v22.setYRot(v23 + v25);
                    
lbl-1000:
                        // 1 sources

                        {
                            v29 = this.y.a();
                        }
                        
                        if (v29 != AngleCardinalMode.Waypoint) break block61;
                        v30 = this;
                    
                        v32 = new Object[1];
                        v32[0] = var4_3;
                        var9_6 = ZkmStringPool.a("\u00fd", (Object)v30, (Object)v32, (long)2428770688604267230L, (long)var2_2);
                        if (var9_6 == null) break block61;
                        var10_7 = (double)var9_6.b + 0.5 - RotationLock.l.player.getX();
                        var12_8 = (double)var9_6.d + 0.5 - RotationLock.l.player.getZ();
                        var14_9 = (float)Mth.wrapDegrees((double)(Math.toDegrees(Math.atan2(var12_8, var10_7)) - 90.0));
                        
                        v33 = RotationLock.l.player;
                        v34 = var14_9;
                        v35 = ZkmStringPool.a("\u00fd", (Object)GrimDisabler.x, (Object)new Object[0], (long)2471592201417853905L, (long)var2_2);
                    
                        {
                            if (v35 == false) break block65;
                        }
                        v38 = this.D.nextBoolean();
                        
                        if (!v38) break block66;
                        v39 = 0.1f;
                        break block67;
                    
                    }
                    v39 = -0.1f;
                    break block67;
                }
                v39 = 0.0f;
            }
            v33.setYRot(v34 + v39);
        }
        
        v41 = this.z.a();
    
        {
            if (v41 == false) return;
            if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)new Object[0], (long)2471592201417853905L, (long)var2_2) == false) ** GOTO lbl157
        }
        
        v45 = new Object[1];
        v45[0] = var6_4;
        if (ZkmStringPool.a("\u00fd", (Object)ElytraFly.x, (Object)v45, (long)2322151250562152050L, (long)var2_2) == CreativeControlMode.Recast) return;
lbl157:
        // 2 sources

        RotationLock.l.player.setXRot(this.B.a(new Object[0]).floatValue());
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientComponent152 a(Object[] var1_1) {
        block36: {
            block35: {
                block34: {
                    block33: {
                        var2_2 = (Long)var1_1[0];
                        var2_2 = RotationLock.E ^ var2_2;
                        var4_3 = ZkmStringPool.a("r", (long)-3823602210984851264L, (long)var2_2);
                        
                        if (this.C.b(new Object[0]).isEmpty()) {
                            return null;
                        }
                    
                        
                        v1 = RotationLock.l.getCurrentServer();
                        if (var2_2 < 0L) break block33;
                    
                        {
                            if (v1 == null) ** GOTO lbl50
                        }
                        v1 = RotationLock.l.getCurrentServer();
                    }
                    
                    v4 = v1.ip;
                    if (var2_2 <= 0L) break block34;
                
                    {
                        if (v4 == null) ** GOTO lbl50
                        v8 = RotationLock.l;
                        if (var2_2 < 0L) break block35;
                    }
                    v4 = v8.getCurrentServer().ip;
                }
                
                if (!v4.isEmpty()) {
                    v8 = RotationLock.l;
                }
                ** GOTO lbl50
            
            }
            
            if (v8.level != null) break block36;
lbl50:
            // 4 sources

            return null;
        
        }
        var5_4 = this.C.b(new Object[0]);
        var6_5 = RotationLock.l.getCurrentServer().ip;
        var7_6 = Waypoints.x.y.a(new Object[0]).iterator();
        while (true) {
            if (!var7_6.hasNext()) {
                return null;
            }
            var8_7 = (ClientComponent152)var7_6.next();
            
            v11 = var8_7.a.equalsIgnoreCase(var5_4);
        
            {
                if (!v11) continue;
                if (var8_7.f.equalsIgnoreCase(var6_5)) break;
            }
        }
        return var8_7;
    }

    static {
        E = 82888150119141L;
        H = new HashMap(13);
        x = new RotationLock();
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

