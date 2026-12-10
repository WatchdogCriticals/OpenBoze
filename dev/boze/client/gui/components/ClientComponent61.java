/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.TickSpawnMode;
import dev.boze.client.gui.components.ClientComponent58;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent61
implements MinecraftAccessor {
    private final AutoCrystal a;
    public boolean b = false;
    public boolean c = false;
    public float d = Float.MAX_VALUE;
    public boolean e = false;
    private static final long f = 101150811685261L;
    private static final Map i = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = f ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent61.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oy.a>" + ClientComponent61.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oy.a>" + string);
    }

    public ClientComponent61(AutoCrystal autoCrystal) {
        this.a = autoCrystal;
    }

    /*
     * Loose catch block
     */
    public void b(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        boolean bl;
        block7: {
            block6: {
                bl = (Boolean)objectArray[0];
                l4 = (Long)objectArray[1];
                long l5 = l4 = f ^ l4;
                l3 = l5 ^ 0xC39E9039C68L;
                l2 = l5 ^ 0x45BD0EDB19DBL;
                l = l5 ^ 0x75FA89D80BCCL;
                CallSite callSite = ZkmStringPool.a("r", (long)6512130129470828822L, (long)l4);
                ClientComponent61 clientComponent61 = this;
                if (callSite != false) break block6;
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)6421015771992937269L, (long)l4);
                    }
                }
                try {
                    if (clientComponent61.a.ah.k != null) break block7;
                    clientComponent61 = this;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)6421015771992937269L, (long)l4);
                }
            }
            clientComponent61.b = false;
            return;
        }
        Vec3 vec3 = new Vec3((double)ZkmStringPool.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l4).getX() + 0.5, (double)ZkmStringPool.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l4).getY() + 1.0, (double)ZkmStringPool.a("\u00fd", (Object)this.a.ah.k, (long)6465141376676042874L, (long)l4).getZ() + 0.5);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = vec3;
            this.c = ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)objectArray2, (long)6576033605642678601L, (long)l4);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l2;
            objectArray3[1] = PlaceFullMode.Break;
            objectArray3[0] = ClientComponent61.l.player;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = ClientComponent91.b;
            objectArray4[3] = l3;
            objectArray4[2] = vec3;
            objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)this.a.af, (Object)objectArray3, (long)6542545327680801352L, (long)l4);
            objectArray4[0] = ClientComponent61.l.player;
            this.d = ClientComponent91.a(objectArray4);
        }
        catch (Exception exception) {
            this.c = false;
            this.d = Float.MAX_VALUE;
        }
        this.e = bl;
        this.b = true;
    }

    public void c(Object[] objectArray) {
        this.b = false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        int n;
        Vec3 vec3;
        block71: {
            long l6;
            BlockPos blockPos;
            block69: {
                block70: {
                    long l7;
                    long l8;
                    long l9;
                    long l10;
                    long l11;
                    block65: {
                        boolean bl;
                        long l12;
                        block68: {
                            long l13;
                            block67: {
                                blockPos = (BlockPos)objectArray[0];
                                vec3 = (Vec3)objectArray[1];
                                n = (Integer)objectArray[2];
                                l5 = (Long)objectArray[3];
                                long l14 = l5 = f ^ l5;
                                l11 = l14 ^ 0x266A06528D7EL;
                                l4 = l14 ^ 0x18B35FD1D05L;
                                l10 = l14 ^ 0x1259E73A0E92L;
                                l13 = l14 ^ 0x2E63FE6539E1L;
                                l3 = l14 ^ 0x44E10720A05CL;
                                l2 = l14 ^ 0x2E0504EDC1E2L;
                                l12 = l14 ^ 0x4F5201ECC9E4L;
                                long l15 = l14 ^ 0x642151A35E3CL;
                                l6 = l14 ^ 0x7D04B01F77E5L;
                                l = l14 ^ 0x46AB7C6B36BFL;
                                l9 = l14 ^ 0x238647EED68CL;
                                l8 = l14 ^ 0x27C3AEFC9A7CL;
                                long l16 = l14 ^ 0x6783AFB2171L;
                                l7 = l14 ^ 0x4A05C65884A8L;
                                long l17 = l14 ^ 0x1D104F7C71C1L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-5474975392453758382L, (long)l5);
                                boolean bl2 = SlotComponent2.a;
                                {
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                                    }
                                }
                                try {
                                    if (bl2) {
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = "AC.handleSpawn(react=" + String.valueOf(this.a.C.i.a()) + ")";
                                        objectArray2[0] = l15;
                                        SlotComponent2.b(objectArray2);
                                    }
                                }
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = "handleSpawn called for " + blockPos.toShortString() + " thread=" + Thread.currentThread().getName();
                                objectArray3[0] = l11;
                                ZkmStringPool.a("r", (Object)objectArray3, (long)-5444423720663054474L, (long)l5);
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l16;
                                try {
                                    if (ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)objectArray4, (long)-5318538392109809608L, (long)l5) != false) {
                                        return;
                                    }
                                }
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                                }
                                if (ZkmStringPool.a("\u00fd", (Object)AutoMine.x, (Object)new Object[0], (long)-5423224368241205983L, (long)l5) == false) break block65;
                                {
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                                    }
                                }
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l17;
                                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)objectArray5, (long)-5236577566749056084L, (long)l5);
                                if (callSite2 == false) break block65;
                                break block67;
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                                }
                            }
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l13;
                            bl = blockPos.equals((Object)ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)objectArray6, (long)-5230663794885873541L, (long)l5));
                            break block68;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                            }
                        }
                        try {
                            if (bl) {
                                Object[] objectArray7 = new Object[2];
                                objectArray7[1] = n;
                                objectArray7[0] = l12;
                                ZkmStringPool.a("\u00fd", (Object)AutoMine.x.C, (Object)objectArray7, (long)-5306505779266769070L, (long)l5);
                                Object[] objectArray8 = new Object[2];
                                objectArray8[1] = "Crystal spawned at preplace position, notifying CrystalHandler";
                                objectArray8[0] = l11;
                                ZkmStringPool.a("r", (Object)objectArray8, (long)-5444423720663054474L, (long)l5);
                                return;
                            }
                            break block65;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                            }
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                        }
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = l8;
                    objectArray9[0] = blockPos;
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-5377889792285546964L, (long)l5) == false) {
                            Object[] objectArray10 = new Object[2];
                            objectArray10[1] = "shouldHandle returned false, skipping";
                            objectArray10[0] = l11;
                            ZkmStringPool.a("r", (Object)objectArray10, (long)-5444423720663054474L, (long)l5);
                            return;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l9;
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)objectArray11, (long)-5460403640802123247L, (long)l5) != false) {
                            return;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l7;
                    objectArray12[0] = blockPos;
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-5327100500583807196L, (long)l5) != false) {
                            return;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                    Object[] objectArray13 = new Object[1];
                    objectArray13[0] = l10;
                    try {
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)-5234667494438501916L, (long)l5) != false) {
                            return;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                    if (!this.b) break block69;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                        }
                    }
                    try {
                        if (this.c) break block70;
                        return;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                }
                try {
                    if (this.d + 2.0f >= ClientComponent61.l.player.getHealth() + ClientComponent61.l.player.getAbsorptionAmount()) {
                        return;
                    }
                    break block71;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                }
            }
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l6;
            objectArray14[1] = blockPos;
            objectArray14[0] = vec3;
            try {
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-5260294432295197089L, (long)l5) == false) {
                    return;
                }
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
            }
        }
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)objectArray15, (long)-5189111430445989128L, (long)l5);
        try {
            block73: {
                block76: {
                    boolean bl;
                    block75: {
                        Object[] objectArray16 = new Object[4];
                        objectArray16[3] = null;
                        objectArray16[2] = n;
                        objectArray16[1] = vec3;
                        objectArray16[0] = l3;
                        if (ZkmStringPool.a("\u00fd", (Object)this.a.F, (Object)objectArray16, (long)-5274825751837772506L, (long)l5) == false) return;
                        {
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                            }
                        }
                        try {
                            this.a.F.i.a(new Object[0]);
                            this.a.ah.h = true;
                            ZkmStringPool.a("\u00fd", (Object)this.a.ae, (Object)new Object[]{vec3}, (long)-5381190747069371089L, (long)l5);
                            if (this.a.C.i.a() != TickSpawnMode.Packet) return;
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                        }
                        boolean bl3 = this.b;
                        {
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                            }
                        }
                        if (!bl3) break block73;
                        bl = this.e;
                        break block75;
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                        }
                    }
                    if (!bl) break block73;
                    break block76;
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                }
                Object[] objectArray17 = new Object[1];
                objectArray17[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this.a.G, (Object)objectArray17, (long)-5410581789193202211L, (long)l5);
                return;
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                }
            }
            try {
                ClientComponent58 clientComponent58;
                CallSite callSite;
                block77: {
                    try {
                        Object[] objectArray18 = new Object[1];
                        objectArray18[0] = l;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this.a.G, (Object)objectArray18, (long)-5466959485386231744L, (long)l5);
                        break block77;
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                    }
                }
                try {
                    if (callSite == false) return;
                    clientComponent58 = this.a.G;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-5237582206876369543L, (long)l5);
                }
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)clientComponent58, (Object)objectArray19, (long)-5410581789193202211L, (long)l5);
                return;
            }
            catch (Exception exception) {
                // empty catch block
                return;
            }
        }
        finally {
            ZkmStringPool.a("\u00fd", (Object)this.a.C, (Object)new Object[0], (long)-5424372082502611576L, (long)l5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block27: {
            block26: {
                block25: {
                    block23: {
                        block24: {
                            var2_2 = (BlockPos)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            var5_4 = (var3_3 = ClientComponent61.f ^ var3_3) ^ 88935225196471L;
                            var7_5 = ZkmStringPool.a("r", (long)3450494596052567211L, (long)var3_3);
                            
                            v0 = this.a;
                            if (var7_5 != false) break block23;
                        
                            {
                                if (!v0.N.a().booleanValue()) break block24;
                                return false;
                            }
                        }
                        v0 = this.a;
                    }
                    
                    if (var3_3 <= 0L || var7_5 != false) break block25;
                
                    {
                        if (v0.C.i.a() == TickSpawnMode.Tick) return false;
                    }
                    v0 = this.a;
                }
                
                v5 = v0.ah.k;
                if (var3_3 < 0L || var7_5 != false) break block26;
            
                {
                    if (v5 == null) return false;
                }
                v5 = this.a.ah.k;
            }
            
            v8 = ZkmStringPool.a("\u00fd", (Object)v5, (long)3172203746751999431L, (long)var3_3).equals(var2_2);
            v9 = var7_5;
            if (var3_3 >= 0L) {
                if (v9 != false) break block27;
            }
            ** GOTO lbl67
        
            {
                if (v8 == false) return false;
            }
            v12 = new Object[2];
            v12[1] = (double)(this.a.F.d.a(new Object[0]).floatValue() * 50.0f);
            v12[0] = var5_4;
            v8 = this.a.F.i.a(v12);
        }
        
        v9 = var7_5;
lbl67:
        // 2 sources

        if (v9 != false) return v8;
        if (v8 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block20: {
            block19: {
                block18: {
                    var4_2 = (BlockPos)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var2_3 = ClientComponent61.f ^ var2_3;
                    var5_4 = ZkmStringPool.a("r", (long)3540369277492295543L, (long)var2_3);
                    
                    v0 = this.a;
                    if (var5_4 == false) break block18;
                
                    {
                        if (v0.D.j.a() == false) return (boolean)0;
                    }
                    v0 = this.a;
                }
                
                v3 = v0.ah.k;
                if (var2_3 < 0L || var5_4 == false) break block19;
            
                {
                    if (v3 == null) return (boolean)0;
                }
                v3 = this.a.ah.k;
            }
            
            v6 = ZkmStringPool.a("\u00fd", (Object)v3, (long)3661852309789668115L, (long)var2_3).equals(var4_2);
            v7 = var5_4;
            if (var2_3 > 0L) {
                if (v7 == false) break block20;
            }
            ** GOTO lbl48
        
            {
                if (v6 == 0) return (boolean)0;
            }
            cfr_temp_0 = this.a.ah.n - this.a.ah.o;
            v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        }
        
        v7 = var5_4;
lbl48:
        // 2 sources

        if (v7 == false) return (boolean)v6;
        if (v6 >= 0) return (boolean)0;
        return (boolean)1;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        float f;
        block17: {
            block16: {
                long l = (Long)objectArray[0];
                long l2 = (l = ClientComponent61.f ^ l) ^ 0x79C7362A7BAEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4968408169583161275L, (long)l);
                
                float f2 = this.a.S.a(new Object[0]).floatValue() - 0.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite != false) return (boolean)f;
            
                {
                    if (f > 0) break block16;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    if (ZkmStringPool.a("\u00fd", (Object)this.a.F, (Object)objectArray2, (long)-4954171128099396575L, (long)l) != false) break block16;
                }
                boolean bl = ClientComponent61.l.player.hasEffect(MobEffects.WEAKNESS);
                if (!bl) break block17;
            }
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * Exception decompiling
     */
    private boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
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

