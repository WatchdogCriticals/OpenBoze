/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.SemiFullMode;
import dev.boze.client.enums.TwoBuildersPitMode;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent59
implements MinecraftAccessor {
    private final AutoCrystal a;
    private static double b;
    private static final long c;
    private static final Map f;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = c ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent59.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ow.a>" + ClientComponent59.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ow.a>" + string);
    }

    public ClientComponent59(AutoCrystal autoCrystal) {
        this.a = autoCrystal;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (RenderHelper)var1_1[1];
        v0 = var3_2 = ClientComponent59.c ^ var3_2;
        var5_4 = v0 ^ 20776797692480L;
        var7_5 = v0 ^ 111390241007253L;
        var9_6 = ZkmStringPool.a("r", (long)7282772684027334232L, (long)var3_2);
        
        if (!AutoCrystal.z) {
            return;
        }
    
        var10_7 = ZkmStringPool.a("\u00fd", (Object)this.a.D, (Object)new Object[0], (long)7254455075657283329L, (long)var3_2).iterator();
        block9: while (true) {
            v2 /* !! */  = var10_7.hasNext();
            while (v2 /* !! */ ) {
                block17: {
                    block18: {
                        var11_8 = (LivingEntity)var10_7.next();
                        
                        v3 /* !! */  = var9_6;
                        if (var3_2 >= 0L) {
                            if (var3_2 < 0L) break block17;
                            if (v3 /* !! */  != false) break block18;
                        }
                        ** GOTO lbl64
                    
                        {
                            v6 = var11_8;
                            if (var9_6 != false) ** GOTO lbl66
                        }
                        if (v6 == null && var3_2 >= 0L) continue block9;
                        v7 = new Object[3];
                        v7[2] = var7_5;
                        v7[1] = PlaceFullMode.Full;
                        v7[0] = var11_8;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)7315511270527628550L, (long)var3_2);
                    }
                    v2 /* !! */  = var9_6;
                }
                if (var3_2 <= 0L) continue;
                if (v2 /* !! */ ) break block9;
                continue block9;
            }
            break;
        }
        
        if (var3_2 >= 0L && ClientComponent59.l.player != null) {
            v8 = new Object[3];
            v8[2] = var7_5;
            v8[1] = PlaceFullMode.Full;
            v8[0] = ClientComponent59.l.player;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)7315511270527628550L, (long)var3_2);
        }
    
        var10_7 = PlaceFullMode.Full.b.entrySet().iterator();
        do {
            v3 /* !! */  = (CallSite)var10_7.hasNext();
lbl64:
            // 2 sources

            if (v3 /* !! */  == false) break;
            v6 = var10_7.next();
lbl66:
            // 2 sources

            var11_8 = (Map.Entry)v6;
            v10 = new Object[4];
            v10[3] = ISO88591CryptoHelper3.g;
            v10[2] = var5_4;
            v10[1] = (Vec3)var11_8.getValue();
            v10[0] = ((LivingEntity)var11_8.getKey()).position();
            var2_3.d.o(v10);
        } while (var9_6 == false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] objectArray) {
        long l;
        long l2;
        PlaceFullMode placeFullMode;
        LivingEntity livingEntity;
        block14: {
            LivingEntity livingEntity2;
            block13: {
                LivingEntity livingEntity3;
                PlaceFullMode placeFullMode2;
                livingEntity = (LivingEntity)objectArray[0];
                placeFullMode = (PlaceFullMode)((Object)objectArray[1]);
                l2 = (Long)objectArray[2];
                long l3 = l2 = c ^ l2;
                long l4 = l3 ^ 0x3A5EFCE61945L;
                l = l3 ^ 0x77610F46C58BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8417348466783362970L, (long)l2);
                
                livingEntity2 = livingEntity;
                if (callSite != false) return livingEntity2.position();
            
                {
                    if (!(livingEntity2 instanceof Player)) break block13;
                    placeFullMode2 = placeFullMode;
                    livingEntity3 = livingEntity;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = livingEntity3;
                if (ZkmStringPool.a("\u00fd", (Object)((Object)placeFullMode2), (Object)objectArray2, (long)-8483416897138071405L, (long)l2) != false) break block14;
            }
            livingEntity2 = livingEntity;
            return livingEntity2.position();
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = (Player)livingEntity;
        return ZkmStringPool.a("\u00fd", (Object)((Object)placeFullMode), (Object)objectArray3, (long)-8507791510633248581L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public AABB a(Object[] objectArray) {
        long l;
        PlaceFullMode placeFullMode;
        long l2;
        LivingEntity livingEntity;
        block14: {
            LivingEntity livingEntity2;
            block13: {
                LivingEntity livingEntity3;
                PlaceFullMode placeFullMode2;
                livingEntity = (LivingEntity)objectArray[0];
                l2 = (Long)objectArray[1];
                placeFullMode = (PlaceFullMode)((Object)objectArray[2]);
                long l3 = l2 = c ^ l2;
                l = l3 ^ 0x1E7E8228968BL;
                long l4 = l3 ^ 0x1C703AA2A42DL;
                CallSite callSite = ZkmStringPool.a("r", (long)3913817562356281350L, (long)l2);
                
                livingEntity2 = livingEntity;
                if (callSite == false) return livingEntity2.getLocalBoundsForPose(livingEntity.getPose()).move(livingEntity.position());
            
                {
                    if (!(livingEntity2 instanceof Player)) break block13;
                    placeFullMode2 = placeFullMode;
                    livingEntity3 = livingEntity;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = livingEntity3;
                if (ZkmStringPool.a("\u00fd", (Object)((Object)placeFullMode2), (Object)objectArray2, (long)3975833400497755643L, (long)l2) != false) break block14;
            }
            livingEntity2 = livingEntity;
            return livingEntity2.getLocalBoundsForPose(livingEntity.getPose()).move(livingEntity.position());
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = (Player)livingEntity;
        objectArray3[0] = l;
        return ZkmStringPool.a("\u00fd", (Object)((Object)placeFullMode), (Object)objectArray3, (long)3836422102521545564L, (long)l2);
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7898566435319308737L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("r", (long)7971629734221121001L, (long)l);
        for (CallSite callSite3 : callSite) {
            ((PlaceFullMode)((Object)callSite3)).b.clear();
            ((PlaceFullMode)((Object)callSite3)).c.clear();
            if (callSite2 == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        block16: {
            int n;
            long l;
            long l2;
            block15: {
                CallSite callSite;
                long l3;
                long l4;
                block13: {
                    block14: {
                        l2 = (Long)objectArray[0];
                        long l5 = l2 = c ^ l2;
                        l = l5 ^ 0x6BF22B89DC73L;
                        l4 = l5 ^ 0xDEF2DD13033L;
                        l3 = l5 ^ 0x7108EC6E56CL;
                        long l6 = l5 ^ 0x239F3AE452C9L;
                        callSite = ZkmStringPool.a("r", (long)-5849095494502726246L, (long)l2);
                        
                        if (AutoCrystal.z) break block13;
                    
                        {
                            if (this.a.D.c.a() == SemiFullMode.Off) break block14;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l6;
                            if (TwoBuildersPitMode.a(objectArray2) != TwoBuildersPitMode.TwoBuilders) break block13;
                        }
                    }
                    PlaceFullMode.Place.ticks = 0;
                    PlaceFullMode.Place.a = 0;
                    PlaceFullMode.Full.ticks = 0;
                    PlaceFullMode.Full.a = 0;
                    PlaceFullMode.Break.ticks = 0;
                    PlaceFullMode.Break.a = 0;
                    return;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                Object object = ZkmStringPool.a("\u00fd", (Object)this.a.ah, (Object)objectArray3, (long)-5972674009808350240L, (long)l2);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                Object object2 = ZkmStringPool.a("\u00fd", (Object)this.a.ah, (Object)objectArray4, (long)-6022257204320743551L, (long)l2);
                object = Math.min((float)object, 250.0f);
                object2 = Math.min((float)object2, 300.0f);
                reference var15_10 = object + object2;
                int n2 = Math.round((float)(object / 50.0f));
                int n3 = Math.round((float)(object2 / 50.0f));
                int n4 = Math.round((float)(var15_10 / 50.0f));
                
                PlaceFullMode.Place.ticks = n3;
                PlaceFullMode.Place.a = n3;
                PlaceFullMode.Full.ticks = n4;
                PlaceFullMode.Full.a = n3;
                PlaceFullMode.Break.ticks = n2;
                PlaceFullMode.Break.a = 0;
                n = AutoCrystal.z;
                if (callSite != false) break block15;
            
                {
                    if (n == 0) break block16;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Expected Break Time: " + (float)object;
                objectArray5[0] = l;
                ZkmStringPool.a("r", (Object)objectArray5, (long)-5947333798999911239L, (long)l2);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "Expected Place Time: " + (float)object2;
                objectArray6[0] = l;
                ZkmStringPool.a("r", (Object)objectArray6, (long)-5947333798999911239L, (long)l2);
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "Break Extrapolation: " + n2;
                objectArray7[0] = l;
                ZkmStringPool.a("r", (Object)objectArray7, (long)-5947333798999911239L, (long)l2);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = "Place Extrapolation: " + n3;
                objectArray8[0] = l;
                ZkmStringPool.a("r", (Object)objectArray8, (long)-5947333798999911239L, (long)l2);
                n = n4;
            }
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = "Cycle Extrapolation: " + n;
            objectArray9[0] = l;
            ZkmStringPool.a("r", (Object)objectArray9, (long)-5947333798999911239L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Vec3 b(Object[] var0) {
        block32: {
            block30: {
                block31: {
                    block29: {
                        var1_1 = (Player)var0[0];
                        var2_2 = (Long)var0[1];
                        var4_3 = (Integer)var0[2];
                        var5_4 = (var2_2 = ClientComponent59.c ^ var2_2) ^ 43141601980234L;
                        var7_5 = ZkmStringPool.a("r", (long)3811142171580527285L, (long)var2_2);
                        cfr_temp_0 = var1_1.xo - var1_1.getX();
                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                        if (var7_5 == false) break block29;
                        {
                            catch (Exception v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)3895373721687539575L, (long)var2_2);
                            }
                            ** try [egrp 1[TRYBLOCK] [3 : 70->98)] { 
lbl16:
                            // 1 sources

                            if (v0 != false) break block30;
                            cfr_temp_1 = var1_1.yo - var1_1.getY();
                            v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                        }
lbl20:
                        // 1 sources

                        catch (Exception v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)3895373721687539575L, (long)var2_2);
                        }
                    }
                    if (var2_2 < 0L || var7_5 == false) break block31;
                    {
                        catch (Exception v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)3895373721687539575L, (long)var2_2);
                        }
                        ** try [egrp 3[TRYBLOCK] [7 : 119->147)] { 
lbl29:
                        // 1 sources

                        if (v0 != false) break block30;
                        cfr_temp_2 = var1_1.zo - var1_1.getZ();
                        v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                    }
lbl33:
                    // 1 sources

                    catch (Exception v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)3895373721687539575L, (long)var2_2);
                    }
                }
                try {
                    if (v0 == false) {
                        return new Vec3(var1_1.getX(), var1_1.getY(), var1_1.getZ());
                    }
                }
                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)3895373721687539575L, (long)var2_2);
                }
            }
            var8_6 = null;
            try {
                v6 = new Object[3];
                v6[2] = var5_4;
                v6[1] = var1_1;
                v6[0] = var4_3;
                var8_6 = ClientComponent100.a(v6);
            }
            catch (Exception var9_7) {
                // empty catch block
            }
            try {
                v7 = var8_6;
                if (var7_5 == false) return ((LocalPlayer)v7).position();
            }
            catch (Exception v8) {
                try {
                    throw ZkmStringPool.a("r", (Object)v8, (long)3895373721687539575L, (long)var2_2);
                }
                catch (Exception v9) {
                    throw ZkmStringPool.a("r", (Object)v9, (long)3895373721687539575L, (long)var2_2);
                }
            }
            {
                if (v7 == null) break block32;
            }
            v7 = var8_6.getFirst();
            return ((LocalPlayer)v7).position();
        }
        var9_8 = var1_1.getX() - var1_1.xo;
        var11_9 = var1_1.getY() - var1_1.yo;
        var13_10 = var1_1.getZ() - var1_1.zo;
        var15_11 = 0.0;
        var17_12 = 0.0;
        var19_13 = 0.0;
        var21_14 = 0;
        do {
            block33: {
                block35: {
                    block34: {
                        block36: {
                            if (var21_14 >= var4_3) return new Vec3(var1_1.getX() + var15_11, var1_1.getY() + var17_12, var1_1.getZ() + var19_13);
                            var22_15 = var15_11 + var9_8;
                            var24_16 = var17_12 + var11_9;
                            var26_17 = var19_13 + var13_10;
                            try {
                                v10 = var7_5;
                                if (var2_2 <= 0L) continue;
                                if (v10 == false) break block33;
                            }
                            catch (Exception v11) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)3895373721687539575L, (long)var2_2);
                                }
                                catch (Exception v12) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v12, (long)3895373721687539575L, (long)var2_2);
                                    }
                                    catch (Exception v13) {
                                        throw ZkmStringPool.a("r", (Object)v13, (long)3895373721687539575L, (long)var2_2);
                                    }
                                }
                            }
                            {
                                if (ClientComponent59.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(var22_15, var24_16, var26_17))) break block34;
                                if (!ClientComponent59.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(0.0, var24_16, 0.0))) ** GOTO lbl99
                            }
                            var22_15 = var15_11;
                            var26_17 = var19_13;
                            try {
                                if (var2_2 <= 0L) break block35;
                                break block34;
lbl99:
                                // 1 sources

                                v14 = ClientComponent59.l.level.noCollision((Entity)var1_1, var1_1.getBoundingBox().move(var22_15, 0.0, var26_17));
                            }
                            catch (Exception v15) {
                                throw ZkmStringPool.a("r", (Object)v15, (long)3895373721687539575L, (long)var2_2);
                            }
                            if (!v14) break block36;
                            var24_16 = var17_12;
                            if (var2_2 < 0L) break block35;
                            break block34;
                        }
                        var22_15 = var15_11;
                        var24_16 = var17_12;
                        var26_17 = var19_13;
                    }
                    var15_11 = var22_15;
                    var17_12 = var24_16;
                    var19_13 = var26_17;
                    var11_9 -= ClientComponent59.b;
                }
                ++var21_14;
            }
            v10 = var7_5;
        } while (v10 != false);
        return new Vec3(var1_1.getX() + var15_11, var1_1.getY() + var17_12, var1_1.getZ() + var19_13);
    }

    static {
        c = 119082436511915L;
        f = new HashMap(13);
        b = 0.0784;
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

