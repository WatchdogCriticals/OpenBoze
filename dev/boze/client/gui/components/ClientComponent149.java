/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.movement.AutoPilot;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent149
implements MinecraftAccessor {
    public static float a;
    public static double b;
    public static double c;
    public static double d;
    public static double e;
    public static double f;
    public static double g;
    public static double h;
    public static boolean i;
    public static boolean j;
    private static int k;
    private static boolean m;
    public static double n;
    public static Vec3 o;
    public static double p;
    public static double q;
    public static boolean r;
    public static boolean s;
    public static boolean t;
    private static double u;
    private static double v;
    public static int w;
    public static int x;
    public static boolean y;
    public static boolean z;
    public static boolean A;
    public static boolean B;
    public static boolean C;
    public static double D;
    public static double E;
    private static String F;
    private static final long G;
    private static final Map J;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            i = false;
            j = false;
            k = 0;
            m = false;
            n = 1.0;
            o = null;
            p = 0.0;
            q = 0.0;
            r = false;
            s = false;
            t = false;
            u = 0.0;
            v = 0.0;
            w = 0;
            x = 0;
            y = false;
            z = false;
            A = false;
            B = false;
            C = false;
            CallSite callSite = ZkmStringPool.a("r", (long)-457492012643372822L, (long)l);
            
            D = 0.0;
            E = 0.0;
            C = false;
            D = 0.0;
            E = 0.0;
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-337745703199104808L, (long)l) == false ? 1 : 0) != 0, (long)-319848294446597874L, (long)l);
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
    public static void b(Object[] var0) {
        block72: {
            block71: {
                block70: {
                    block69: {
                        block65: {
                            block67: {
                                block66: {
                                    var1_1 = (Long)var0[0];
                                    v0 = var1_1 = ClientComponent149.G ^ var1_1;
                                    var3_2 = v0 ^ 1780083816716L;
                                    var5_3 = v0 ^ 42554649873922L;
                                    var7_4 = v0 ^ 50085601189567L;
                                    var9_5 = ZkmStringPool.a("r", (long)-3246293504203154498L, (long)var1_1);
                                    
                                    if (ClientComponent149.m) break block65;
                                
                                    {
                                        if (ClientComponent149.l.player == null) return;
                                    }
                                    var10_6 = ClientHelper10.a(new Object[]{ClientComponent149.l.player}).getItem();
                                    
                                    
                                    if (var10_6 == Items.ELYTRA) break block66;
                                
                                    v5 = new Object[4];
                                    v5[3] = new Object[0];
                                    v5[2] = "You need to equip an elytra to take off";
                                    v5[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-3239145694164549268L, (long)var1_1);
                                    v5[0] = var7_4;
                                    ChatImpl.g(v5);
                                    return;
                                
                                }
                                
                                v7 = ClientHelper10.a(new Object[]{ClientComponent149.l.player}).nextDamageWillBreak();
                            
                                {
                                    if (!v7) break block67;
                                }
                                v10 = new Object[4];
                                v10[3] = new Object[0];
                                v10[2] = "Your elytra is broken";
                                v10[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-3239145694164549268L, (long)var1_1);
                                v10[0] = var7_4;
                                ChatImpl.g(v10);
                                return;
                            }
                            v11 = new Object[1];
                            v11[0] = var5_3;
                            
                            if (!ClientComponent149.a(v11)) {
                                v12 = new Object[4];
                                v12[3] = new Object[0];
                                v12[2] = "You need to hold fireworks in your main or off hand to take off";
                                v12[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-3239145694164549268L, (long)var1_1);
                                v12[0] = var7_4;
                                ChatImpl.g(v12);
                                return;
                            }
                        
                            var11_7 = ClientComponent149.l.player.position();
                            var12_8 = ClientComponent149.l.level.getMaxY();
                            var13_9 = 2;
                            var16_11 = var14_10 = var11_7.y();
                            while (true) {
                                block68: {
                                    if (!(var16_11 < (double)var12_8)) {
                                        ClientComponent149.k = 5;
                                        ClientComponent149.l.options.keyJump.setDown(true);
                                        return;
                                    }
                                    var18_12 = BlockPos.containing((double)var11_7.x(), (double)(var11_7.y() + (double)var13_9), (double)var11_7.z());
                                    
                                    
                                    v14 = ClientComponent149.l.level.getBlockState(var18_12).isAir();
                                
                                
                                    {
                                        if (v14) break block68;
                                    }
                                    v18 = new Object[4];
                                    v18[3] = new Object[0];
                                    v18[2] = "You need to be in a clear area to take off";
                                    v18[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-3239145694164549268L, (long)var1_1);
                                    v18[0] = var7_4;
                                    ChatImpl.g(v18);
                                    return;
                                }
                                ++var13_9;
                                var16_11 += 1.0;
                            }
                        }
                        
                        if (ClientComponent149.l.player == null) return;
                    
                        {
                            v24 = new Object[1];
                            v24[0] = var3_2;
                            if (!(ClientComponent149.E > (double)AutoPilot.x.B.a(v24))) break block69;
                        }
                        ClientComponent149.m = false;
                        ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)new Object[]{false}, (long)-3291841938923546770L, (long)var1_1);
                        ClientComponent149.l.options.keyJump.setDown(false);
                        ClientComponent149.j = true;
                        ClientComponent149.n = 3.0;
                        if (ClientComponent149.y == false) return;
                        ClientComponent149.y = false;
                        ClientComponent149.j = true;
                        ClientComponent149.z = true;
                        ClientComponent149.n = 3.0;
                        return;
                    }
                    
                    
                    if (ClientComponent149.l.player.isFallFlying()) break block70;
                
                
                    {
                        ClientComponent149.l.options.keyJump.setDown(ClientComponent149.l.options.keyJump.isDown() == false);
                    }
                }
                v28 = new Object[1];
                v28[0] = var5_3;
                
                
                if (!ClientComponent149.a(v28)) {
                }
                ** GOTO lbl-1000
            
                ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (Object)new Object[]{false}, (long)-3291841938923546770L, (long)var1_1);
                ClientComponent149.l.options.keyJump.setDown(false);
                ClientComponent149.m = false;
                v30 = new Object[4];
                v30[3] = new Object[0];
                v30[2] = "You need to have fireworks in your hotbar to take off";
                v30[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-3239145694164549268L, (long)var1_1);
                v30[0] = var7_4;
                ChatImpl.g(v30);
                v31 = true;
            
                
                ClientComponent149.C = v31;
                return;
            
lbl-1000:
                // 1 sources

                {
                    v36 = AutoPilot.x;
                    if (!(ClientComponent149.p < 0.75)) break block71;
                }
                
                if (ClientComponent149.l.player.getXRot() != -90.0f) break block71;
            
                v38 = true;
                break block72;
            }
            v38 = false;
        }
        ZkmStringPool.a("\u00fd", (Object)v36, (Object)new Object[]{v38}, (long)-3291841938923546770L, (long)var1_1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        block179: {
            block177: {
                block176: {
                    block172: {
                        block178: {
                            block175: {
                                block174: {
                                    block168: {
                                        block171: {
                                            block170: {
                                                block169: {
                                                    block166: {
                                                        block167: {
                                                            block165: {
                                                                block164: {
                                                                    block162: {
                                                                        block163: {
                                                                            block160: {
                                                                                block161: {
                                                                                    block159: {
                                                                                        var1_1 = (Long)var0[0];
                                                                                        v0 = var1_1 = ClientComponent149.G ^ var1_1;
                                                                                        var3_2 = v0 ^ 118199484118663L;
                                                                                        var5_3 = v0 ^ 114498268583716L;
                                                                                        var7_4 = v0 ^ 122231704743553L;
                                                                                        var9_5 = v0 ^ 97956895871046L;
                                                                                        var11_6 = ZkmStringPool.a("r", (long)-5588526376701560003L, (long)var1_1);
                                                                                        
                                                                                        v1 = ClientComponent149.l;
                                                                                    
                                                                                        {
                                                                                            if (v1.player != null) break block159;
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    var12_7 = ClientComponent149.l.getDeltaTracker().getGameTimeDeltaTicks();
                                                                                    var13_8 = 20.0f / var12_7;
                                                                                    var14_9 = 60.0f / var13_8;
                                                                                    var16_10 = ClientComponent149.l.player.getXRot();
                                                                                    
                                                                                    v4 = ClientComponent149.C;
                                                                                
                                                                                    {
                                                                                        if (!v4) break block160;
                                                                                        if (!(var16_10 < ClientComponent149.a)) break block161;
                                                                                    }
                                                                                    ClientComponent149.l.player.setXRot((float)((double)var16_10 + ClientComponent149.c * var14_9 * 3.0));
                                                                                    var16_10 = ClientComponent149.l.player.getXRot();
                                                                                    
                                                                                    cfr_temp_0 = var16_10 - ClientComponent149.a;
                                                                                    v8 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                
                                                                                    {
                                                                                        ** if (v8 < 0) goto lbl-1000
                                                                                    }
lbl-1000:
                                                                                    // 1 sources

                                                                                    {
                                                                                        ClientComponent149.l.player.setXRot(ClientComponent149.a);
                                                                                        ClientComponent149.C = false;
                                                                                    }
lbl-1000:
                                                                                    // 2 sources

                                                                                    {
                                                                                        break block162;
                                                                                    }
                                                                                }
                                                                                
                                                                                if (!(var16_10 > ClientComponent149.a)) break block162;
                                                                            
                                                                                ClientComponent149.l.player.setXRot((float)((double)var16_10 - ClientComponent149.c * var14_9) * 3.0f);
                                                                                var16_10 = ClientComponent149.l.player.getXRot();
                                                                                
                                                                                cfr_temp_1 = var16_10 - ClientComponent149.a;
                                                                                v13 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                                                                            
                                                                                {
                                                                                    ** if (v13 > 0) goto lbl-1000
                                                                                }
lbl-1000:
                                                                                // 1 sources

                                                                                {
                                                                                    ClientComponent149.l.player.setXRot(ClientComponent149.a);
                                                                                    ClientComponent149.C = false;
                                                                                }
lbl-1000:
                                                                                // 2 sources

                                                                                {
                                                                                    break block162;
                                                                                }
                                                                            }
                                                                            
                                                                            
                                                                            if (!ClientComponent149.m) break block162;
                                                                        
                                                                        
                                                                            {
                                                                                if (!(var16_10 > -90.0f)) break block163;
                                                                            }
                                                                            ClientComponent149.l.player.setXRot((float)((double)var16_10 - ClientComponent149.d * var14_9));
                                                                            var16_10 = ClientComponent149.l.player.getXRot();
                                                                        }
                                                                        
                                                                        
                                                                        if (!(var16_10 <= -90.0f)) break block162;
                                                                    
                                                                        ClientComponent149.l.player.setXRot(-90.0f);
                                                                    
                                                                    }
                                                                    
                                                                    
                                                                    if (ClientComponent149.j) {
                                                                        break block164;
                                                                    }
                                                                    ** GOTO lbl396
                                                                
                                                                
                                                                }
                                                                if (!ClientComponent149.z && !ClientComponent149.A) break block168;
                                                                
                                                                
                                                                if (ClientComponent149.B) break block165;
                                                            
                                                            
                                                                {
                                                                    if (!ClientComponent149.A) break block166;
                                                                }
                                                            }
                                                            ClientComponent149.r = true;
                                                            
                                                            if (ClientComponent149.E > 100.0) {
                                                            }
                                                            ** GOTO lbl189
                                                        
                                                            {
                                                                if (ClientComponent149.q > 0.30000001192092896) break block167;
                                                            }
                                                            v37 = ClientComponent149.p;
                                                            if (!(v37 > 1.0)) ** GOTO lbl177
                                                        }
                                                        
                                                        v38 = new Object[2];
                                                        v38[1] = var3_2;
                                                        v38[0] = var14_9;
                                                        ClientComponent149.f(v38);
                                                        break block168;
lbl177:
                                                        // 1 sources

                                                        v39 = var14_9;
                                                    
                                                        
                                                        v41 = new Object[2];
                                                        v41[1] = var5_3;
                                                        v41[0] = v39;
                                                        ClientComponent149.g(v41);
                                                        break block168;
lbl189:
                                                        // 1 sources

                                                        v42 = var14_9;
                                                    
                                                        v44 = new Object[2];
                                                        v44[1] = var3_2;
                                                        v44[0] = v42;
                                                        ClientComponent149.f(v44);
                                                        break block168;
                                                    }
                                                    var17_11 = ClientComponent149.l.player.position();
                                                    var18_12 = (double)ClientComponent149.w - var17_11.x;
                                                    var20_13 = (double)ClientComponent149.x - var17_11.z;
                                                    var22_14 = Mth.wrapDegrees((float)((float)(Mth.atan2((double)var20_13, (double)var18_12) * 57.2957763671875) - 90.0f));
                                                    var23_15 = Mth.wrapDegrees((float)ClientComponent149.l.player.getYRot());
                                                    
                                                    cfr_temp_2 = (double)Math.abs(var23_15 - var22_14) - 6.0 * var14_9;
                                                    v45 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                
                                                    {
                                                        if (v45 >= 0) break block169;
                                                    }
                                                    ClientComponent149.l.player.setYRot(var22_14);
                                                    break block171;
                                                }
                                                
                                                
                                                if (!(var23_15 < var22_14)) break block170;
                                            
                                                ClientComponent149.l.player.setYRot((float)((double)var23_15 + 3.0 * var14_9));
                                            
                                            }
                                            
                                            
                                            if (!(var23_15 > var22_14)) break block171;
                                        
                                            ClientComponent149.l.player.setYRot((float)((double)var23_15 - 3.0 * var14_9));
                                        
                                        }
                                        ClientComponent149.D = Math.sqrt(var18_12 * var18_12 + var20_13 * var20_13);
                                        
                                        
                                        if (!(ClientComponent149.D < 20.0)) break block168;
                                    
                                        v54 = new Object[4];
                                        v54[3] = new Object[0];
                                        v54[2] = "Arrived at destination";
                                        v54[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-5508052185280454161L, (long)var1_1);
                                        v54[0] = var9_5;
                                        ChatImpl.d(v54);
                                        ClientComponent149.B = true;
                                    
                                    }
                                    
                                    
                                    if (!ClientComponent149.s) break block172;
                                
                                
                                    if (ClientComponent149.B || ClientComponent149.A) break block172;
                                    ClientComponent149.l.player.setXRot((float)((double)var16_10 - ClientComponent149.b * var14_9));
                                    var16_10 = ClientComponent149.l.player.getXRot();
                                    
                                    if (!((double)var16_10 <= ClientComponent149.e)) break block174;
                                    v62 = ClientComponent149.l.player;
                                
                                    v62.setXRot((float)ClientComponent149.e);
                                }
                                
                                v64 = AutoPilot.x;
                                v65 = AutoPilot.x.z.a();
                            
                                {
                                    if (v65) break block175;
                                }
                                
                                
                                if (!(ClientComponent149.p < 1.25)) break block175;
                            
                                v69 = new Object[1];
                                v69[0] = var7_4;
                                v70 = ClientComponent149.a(v69);
                            
                                
                                if (!v70) break block175;
                            
                                v73 = true;
                                break block178;
                            }
                            v73 = false;
                        }
                        ZkmStringPool.a("\u00fd", (Object)v64, (Object)new Object[]{v73}, (long)-5561296081655433235L, (long)var1_1);
                    }
                    
                    if (ClientComponent149.t == false) return;
                
                    
                    if (ClientComponent149.B != false) return;
                
                    
                    
                    if (ClientComponent149.A != false) return;
                
                    ClientComponent149.l.player.setXRot((float)((double)var16_10 + ClientComponent149.c * ClientComponent149.n * var14_9));
                    v77 = ClientComponent149.l.player;
                
                    var16_10 = v77.getXRot();
                    
                    if (!((double)var16_10 >= ClientComponent149.f)) break block176;
                    v79 = ClientComponent149.l.player;
                
                    v79.setXRot((float)ClientComponent149.f);
                }
                
                v81 = AutoPilot.x;
                v82 = AutoPilot.x.z.a();
            
                {
                    if (v82) break block177;
                }
                
                
                if (!(ClientComponent149.p < 1.25)) break block177;
            
                v86 = new Object[1];
                v86[0] = var7_4;
                v87 = ClientComponent149.a(v86);
            
                
                if (!v87) break block177;
            
                v90 = true;
                break block179;
            }
            v90 = false;
        }
        
        ZkmStringPool.a("\u00fd", (Object)v81, (Object)new Object[]{v90}, (long)-5561296081655433235L, (long)var1_1);
        return;
lbl396:
        // 1 sources

        ClientComponent149.u = 0.0;
        ClientComponent149.v = 0.0;
        ClientComponent149.B = false;
        ClientComponent149.A = false;
        ClientComponent149.z = false;
        ClientComponent149.s = false;
        ClientComponent149.n = 1.0;
        v91 = false;
    
        ClientComponent149.t = v91;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] var0) {
        block109: {
            block107: {
                block106: {
                    block99: {
                        block105: {
                            block104: {
                                block111: {
                                    block103: {
                                        block102: {
                                            block101: {
                                                block100: {
                                                    block110: {
                                                        block98: {
                                                            block97: {
                                                                var1_1 = (Long)var0[0];
                                                                v0 = var1_1 = ClientComponent149.G ^ var1_1;
                                                                var3_2 = v0 ^ 5239022055734L;
                                                                var5_3 = v0 ^ 138835394473752L;
                                                                var7_4 = v0 ^ 68016936308895L;
                                                                var9_5 = v0 ^ 132110578859185L;
                                                                var11_6 = ZkmStringPool.a("r", (long)-2065592529952626151L, (long)var1_1);
                                                                
                                                                v1 = ClientComponent149.l.player;
                                                            
                                                                {
                                                                    if (v1 != null) break block97;
                                                                }
                                                                ClientComponent149.j = false;
                                                                ClientComponent149.m = false;
                                                                return;
                                                            }
                                                            
                                                            v4 = ClientComponent149.l.player.isFallFlying();
                                                        
                                                            {
                                                                if (!v4) break block98;
                                                            }
                                                            ClientComponent149.i = true;
                                                            break block110;
                                                        }
                                                        ClientComponent149.i = false;
                                                        ClientComponent149.j = false;
                                                        ClientComponent149.E = -1.0;
                                                    }
                                                    var14_7 = ClientComponent149.l.player.position().y;
                                                    
                                                    if (!ClientComponent149.j) break block99;
                                                
                                                    var16_8 = ClientHelper10.a(new Object[]{ClientComponent149.l.player}).getItem();
                                                    
                                                    
                                                    if (var16_8 == Items.ELYTRA) break block100;
                                                
                                                    v10 = new Object[4];
                                                    v10[3] = new Object[0];
                                                    v10[2] = "You need to equip an elytra to fly";
                                                    v10[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-2113474724846686005L, (long)var1_1);
                                                    v10[0] = var5_3;
                                                    ChatImpl.g(v10);
                                                    ClientComponent149.i = false;
                                                    ClientComponent149.j = false;
                                                    return;
                                                
                                                }
                                                
                                                v12 = ClientHelper10.a(new Object[]{ClientComponent149.l.player}).nextDamageWillBreak();
                                            
                                                {
                                                    if (!v12) break block101;
                                                }
                                                v15 = new Object[4];
                                                v15[3] = new Object[0];
                                                v15[2] = "Disabling, your elytra is about to break";
                                                v15[1] = ZkmStringPool.a("\u00fd", (Object)AutoPilot.x, (long)-2113474724846686005L, (long)var1_1);
                                                v15[0] = var5_3;
                                                ChatImpl.g(v15);
                                                ClientComponent149.i = false;
                                                ClientComponent149.j = false;
                                                return;
                                            }
                                            
                                            
                                            if (ClientComponent149.l.player.isInWater()) break block102;
                                        
                                        
                                            {
                                                if (!ClientComponent149.l.player.isInLava()) break block103;
                                            }
                                        }
                                        ClientComponent149.z = false;
                                        ClientComponent149.B = false;
                                        ClientComponent149.j = false;
                                        return;
                                    }
                                    
                                    
                                    if (!ClientComponent149.r) break block104;
                                
                                
                                    {
                                        ClientComponent149.s = false;
                                        ClientComponent149.t = true;
                                        v26 = new Object[1];
                                        v26[0] = var9_5;
                                        if (!(var14_7 > (double)AutoPilot.x.B.b(v26))) ** GOTO lbl-1000
                                    }
                                    ClientComponent149.u = 0.30000001192092896;
                                    break block111;
lbl-1000:
                                    // 1 sources

                                    {
                                        v27 = new Object[1];
                                        v27[0] = var9_5;
                                        cfr_temp_0 = var14_7 - (double)(AutoPilot.x.B.b(v27) - 10);
                                        v28 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                    }
                                    
                                    if (v28 > 0) {
                                        ClientComponent149.v = 0.2847500145435333;
                                    }
                                
                                }
                                var12_10 = Math.max(ClientComponent149.u, ClientComponent149.v);
                                
                                cfr_temp_1 = ClientComponent149.p - (ClientComponent149.h + var12_10);
                                v30 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                            
                                {
                                    ** if (v30 < 0) goto lbl-1000
                                }
lbl-1000:
                                // 1 sources

                                {
                                    ClientComponent149.r = false;
                                    ClientComponent149.t = false;
                                    ClientComponent149.s = true;
                                    ClientComponent149.n = 1.0;
                                }
lbl-1000:
                                // 2 sources

                                {
                                    break block99;
                                }
                            }
                            ClientComponent149.u = 0.0;
                            ClientComponent149.v = 0.0;
                            ClientComponent149.s = true;
                            ClientComponent149.t = false;
                            
                            
                            if (ClientComponent149.p <= ClientComponent149.g) break block105;
                        
                        
                            {
                                v38 = new Object[1];
                                v38[0] = var9_5;
                                if (!(var14_7 > (double)(AutoPilot.x.B.b(v38) - 10))) break block99;
                            }
                        }
                        ClientComponent149.r = true;
                        ClientComponent149.t = true;
                        ClientComponent149.s = false;
                    }
                    
                    
                    if (ClientComponent149.k <= 0) break block106;
                
                
                    {
                        if ((ClientComponent149.k = ClientComponent149.k - 1) != 0) break block106;
                    }
                    ClientComponent149.m = true;
                }
                
                
                if (!ClientComponent149.m) break block107;
            
                v44 = new Object[1];
                v44[0] = var3_2;
                ClientComponent149.b(v44);
            
            }
            
            
            if (ClientComponent149.i) {
            }
            ** GOTO lbl262
        
            v47 = new Object[1];
            v47[0] = var7_4;
            ClientComponent149.e(v47);
            v48 = ClientComponent149.l.level.getMinY();
        
            var16_9 = v48;
            var17_11 = ClientComponent149.l.player.position();
            for (var18_12 = var17_11.y(); var18_12 > (double)var16_9; var18_12 -= 1.0) {
                block108: {
                    var20_13 = BlockPos.containing((double)var17_11.x(), (double)var18_12, (double)var17_11.z());
                    
                    
                    if (ClientComponent149.l.level.getBlockState(var20_13).isAir()) break block108;
                
                    ClientComponent149.E = var17_11.y() - var18_12;
                    break;
                
                }
                ClientComponent149.E = var17_11.y();
            }
            
            break block109;
lbl262:
            // 1 sources

            ClientComponent149.o = null;
        
        }
        
        if (ZkmStringPool.a("r", (long)-2261772250882764248L, (long)var1_1) != false) return;
        ZkmStringPool.a("r", (Object)"K3Whg", (long)-2143854280245189314L, (long)var1_1);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        block11: {
            Vec3 vec3;
            Vec3 vec32;
            block12: {
                block13: {
                    LocalPlayer localPlayer;
                    CallSite callSite;
                    long l;
                    block10: {
                        l = (Long)objectArray[0];
                        l = G ^ l;
                        callSite = ZkmStringPool.a("r", (long)8312484232883583511L, (long)l);
                        
                        localPlayer = ClientComponent149.l.player;
                        if (callSite == null) break block10;
                    
                        {
                            if (localPlayer == null) break block11;
                        }
                        localPlayer = ClientComponent149.l.player;
                    }
                    vec32 = localPlayer.position();
                    
                    vec3 = o;
                    if (callSite == null) break block12;
                
                    {
                        if (vec3 != null) break block13;
                    }
                    o = vec32;
                }
                vec3 = new Vec3(vec32.x - ClientComponent149.o.x, vec32.y - ClientComponent149.o.y, vec32.z - ClientComponent149.o.z);
            }
            Vec3 vec33 = vec3;
            Vec3 vec34 = new Vec3(vec32.x - ClientComponent149.o.x, 0.0, vec32.z - ClientComponent149.o.z);
            o = vec32;
            p = vec33.length();
            q = vec34.length();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l2 = (l = G ^ l) ^ 0x64E7CF0C7E27L;
        int n2 = (int)(l2 >>> 32);
        int n3 = (int)(l2 << 32 >>> 48);
        int n4 = (int)(l2 << 48 >>> 48);
        CallSite callSite = ZkmStringPool.a("r", (long)-7178270520268335827L, (long)l);
        
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n4);
        objectArray2[2] = n3;
        objectArray2[1] = n2;
        objectArray2[0] = itemStack -> {
            boolean bl;
            long l = G ^ 0x2AE03D6C63E7L;
            
            bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
        
            return bl;
        };
        n = ClientComponent118.c(objectArray2);
        if (callSite == null) return n != 0;
    
        if (n == -1) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void f(Object[] var0) {
        block13: {
            block12: {
                var1_1 = (Double)var0[0];
                var3_2 = (Long)var0[1];
                var3_2 = ClientComponent149.G ^ var3_2;
                var6_3 = Mth.wrapDegrees((float)ClientComponent149.l.player.getYRot());
                var7_4 = Mth.wrapDegrees((float)ClientComponent149.l.player.getXRot());
                var8_5 = 50.0f;
                var5_6 = ZkmStringPool.a("r", (long)-8905960255709819605L, (long)var3_2);
                var9_7 = 30.0f;
                
                if (ClientComponent149.E > 50.0) {
                }
                ** GOTO lbl-1000
            
                var10_8 = var8_5;
                
                break block12;
            
lbl-1000:
                // 1 sources

                {
                    cfr_temp_0 = ClientComponent149.E - 20.0;
                    if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1)) >= 0) ** GOTO lbl29
                }
                var10_8 = var9_7;
                
                break block12;
lbl29:
                // 1 sources

                v3 = ClientComponent149.E - 20.0;
                v4 = 30.0;
            
                var10_8 = (float)(v3 / v4) * 20.0f + var9_7;
            }
            ClientComponent149.n = 3.0;
            ClientComponent149.l.player.setYRot((float)((double)var6_3 + 3.0 * var1_1));
            ClientComponent149.l.player.setXRot((float)((double)var7_4 + ClientComponent149.c * ClientComponent149.n * var1_1));
            var7_4 = ClientComponent149.l.player.getXRot();
            
            if (!(var7_4 >= var10_8)) break block13;
            v6 = ClientComponent149.l.player;
        
            v6.setXRot(var10_8);
        }
    }

    private static void g(Object[] objectArray) {
        block3: {
            double d = (Double)objectArray[0];
            long l = (Long)objectArray[1];
            l = G ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6501878484270814072L, (long)l);
            float f = ClientComponent149.l.player.getXRot();
            ClientComponent149.l.player.setXRot((float)((double)f + ClientComponent149.d * d));
            CallSite callSite2 = callSite;
            LocalPlayer localPlayer = ClientComponent149.l.player;
            if (callSite2 != null) {
                f = localPlayer.getXRot();
                
                if (!(f > 90.0f)) break block3;
                localPlayer = ClientComponent149.l.player;
            
            }
            localPlayer.setXRot(90.0f);
        }
    }

    static {
        G = 95707342389393L;
        long l = G ^ 0x7C16FE5399EBL;
        J = new HashMap(13);
        ZkmStringPool.a("r", (Object)"u5TSWb", (long)-2385451943917987356L, (long)l);
        a = 0.0f;
        b = 2.1605124;
        c = 0.20545267;
        d = 10.0;
        e = -46.633514;
        f = 37.19872;
        g = 1.9102669;
        h = 2.3250866;
        k = 0;
        n = 1.0;
        u = 0.0;
        v = 0.0;
        y = false;
        z = false;
        A = false;
        B = false;
        C = false;
        D = 0.0;
    }

    public static void b(String string) {
        F = string;
    }

    public static String b() {
        return F;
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

