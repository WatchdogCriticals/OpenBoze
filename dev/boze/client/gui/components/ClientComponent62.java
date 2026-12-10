/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CombinedMaxSelfDmgMode;
import dev.boze.client.enums.OptimalExposureMode;
import dev.boze.client.enums.SemiFullMode;
import dev.boze.client.enums.TwoBuildersPitMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.ClientHelper10;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent62
implements MinecraftAccessor,
ClientAccessor2 {
    public static boolean a;
    private final ModeOption b;
    public final ModeOption c;
    public final ValueSetting9 d;
    public final ValueSetting9 e;
    public final ValueSetting9 f;
    public final ValueSetting9 g;
    public final KeybindSetting h;
    public final ValueSetting9 i;
    public final ToggleOption j;
    public final ToggleOption k;
    public final ModeOption m;
    public final ValueSetting9 n;
    public final ValueSetting9 o;
    public final ToggleOption p;
    private final OptionBase[] q;
    private final AutoCrystal r;
    private List s;
    private static final long u;
    private static final Map x;
    private static final long B;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = u ^ l;
            
            if (!AutoCrystal.z) return;
        
            if (ClientComponent62.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oz.a>" + ClientComponent62.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oz.a>" + string);
    }

    public ClientComponent62(AutoCrystal autoCrystal, long l) {
        long l2 = l = u ^ l;
        long l3 = l2 ^ 0x5078D42D57B2L;
        long l4 = l2 ^ 0x65ADA69E0C75L;
        long l5 = l2 ^ 0x9ED9F60DECDL;
        long l6 = l2 ^ 0x246F02CC5C6L;
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 48);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x208CD924198DL;
        this.b = new ModeOption("Targeting", OptimalExposureMode.Optimal, "Algorithm for selecting targets\nOptimal is the best, but uses more CPU, proportional to the number of targets\n - Optimal: Selects the best target based on damage\n - Exposure: Selects the target most in the open (least cover)\n - Distance: Selects the closest target\n - Health: Selects the lowest health target");
        this.c = new ModeOption("Prediction", SemiFullMode.Semi, "Prediction (extrapolation) mode\n - Off: No prediction\n - Semi: Predict for damage calculations\n - Full: Predict for damage and entity collision", l3, (OptionBase)this.b);
        this.d = new ValueSetting9("MinDamage", 6.0f, 0.0f, 20.0f, n, 0.1f, "Minimum amount of damage for placing crystals", (short)n2, this.b, n3);
        this.e = new ValueSetting9("LethalHP", 4.0f, 0.0f, 20.0f, n, 0.1f, "Health at which to ignore min damage (face-place)", (short)n2, this.b, n3);
        this.f = new ValueSetting9("ArmorPct", 0.05f, 0.0f, 1.0f, n, 0.01f, "Armor piece percentage at which to ignore min damage\nA.k.a. ArmorBreaker\nSet to 0 to disable\n", (short)n2, this.b, n3);
        this.g = new ValueSetting9("TradeOff", 0.0f, 0.0f, 10.0f, n, 0.1f, "Max amount of damage to sacrifice to maintain max speed\nAt 0, higher damage is always prioritized\n0 is recommended if you don't care about CPS, but only DPS\nhttps://minecraft.wiki/w/Damage#Invulnerability_timer\n", (short)n2, this.b, n3);
        this.h = new KeybindSetting(l4, "Override", ClientComponent113.a(new Object[0]), "Bind to override ignore min damage", (OptionBase)this.b);
        this.i = new ValueSetting9("OverrideMinDmg", 0.1f, 0.0f, 4.0f, n, 0.1f, "Minimum amount of damage for ignore mode, when:\n - Health below LethalHP\n - Armor below ArmorPct\n - Override bind pressed\n", (short)n2, this.b, n3);
        this.j = new ToggleOption("Economize", false, l7, "Economize on crystals when face-placing", (OptionBase)this.b);
        this.k = new ToggleOption("NoNakeds", false, l7, "Don't place crystals on naked targets\nWon't apply to those holding crystals\n", (OptionBase)this.b);
        this.m = new ModeOption("Safety", CombinedMaxSelfDmgMode.Combined, "Safety mode for placing and breaking crystals\n - MaxSelfDmg: Don't place/break if self damage is above max self damage\n - Balance: Don't place/break if self damage is above target damage * balance\n - Combined: Use both\n");
        this.n = new ValueSetting9("MaxSelfDmg", 12.0f, 0.0f, 20.0f, 0.1f, "Maximum amount of self damage for placing/breaking crystals", () -> {
            boolean bl;
            long l = u ^ 0x6A1DA5A94752L;
            
            bl = this.m.a() != CombinedMaxSelfDmgMode.Balance;
        
            return bl;
        }, l5, this.m);
        this.o = new ValueSetting9("Balance", 0.5f, 0.0f, 1.0f, 0.05f, "Balance between self and target damage", () -> {
            boolean bl;
            long l = u ^ 0x26757FC654D0L;
            
            bl = this.m.a() != CombinedMaxSelfDmgMode.MaxSelfDmg;
        
            return bl;
        }, l5, this.m);
        this.p = new ToggleOption("Sacrifice", false, l7, "Ignore safety and self-popping to pop/kill target\nSo if damage to target is above their health, it will place regardless of self damage", (OptionBase)this.m);
        this.q = new OptionBase[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p};
        this.s = new ArrayList();
        this.r = autoCrystal;
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.q;
    }

    public List a(Object[] objectArray) {
        return this.s;
    }

    /*
     * Exception decompiling
     */
    public void b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [44[CATCHBLOCK], 43[CATCHBLOCK]], but top level block is 14[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] var1_1) {
        block11: {
            block10: {
                block12: {
                    var4_2 = (LivingEntity)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    v0 = var2_3 = ClientComponent62.u ^ var2_3;
                    var5_4 = v0 ^ 44910283574808L;
                    var7_5 = v0 ^ 81141925431628L;
                    var10_6 = this.d.a(new Object[0]).floatValue();
                    var9_7 = ZkmStringPool.a("r", (long)7111410246787992057L, (long)var2_3);
                    
                    v1 = this.r.V.a();
                
                    {
                        if (!v1) break block10;
                    }
                    v4 = new Object[3];
                    v4[2] = var4_2;
                    v4[1] = true;
                    v4[0] = var5_4;
                    v5 = ClientComponent94.b(v4);
                    
                    if (v5) {
                    }
                    ** GOTO lbl36
                
                    v7 = this.r.W.a(new Object[0]).floatValue();
                    if (var2_3 <= 0L) break block11;
                    var10_6 = v7;
                    
                    break block10;
lbl36:
                    // 1 sources

                    v8 = new Object[2];
                    v8[1] = var4_2;
                    v8[0] = var7_5;
                    v9 = ClientComponent94.h(v8);
                
                    if (!v9) break block12;
                    v7 = this.r.X.a(new Object[0]).floatValue();
                    if (var2_3 < 0L) break block11;
                    var10_6 = v7;
                    break block10;
                }
                var10_6 = this.r.Y.a(new Object[0]).floatValue();
            }
            v7 = var10_6;
        }
        return v7;
    }

    public double b(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        double d = (Double)objectArray[2];
        long l2 = l = u ^ l;
        long l3 = l2 ^ 0x4AA4A25F863BL;
        long l4 = l2 ^ 0x371D239F7AB7L;
        CallSite callSite = ZkmStringPool.a("r", (long)-9165971601338602622L, (long)l);
        ClientComponent62 clientComponent62 = this;
        LivingEntity livingEntity2 = livingEntity;
        if (callSite == false) {
            block4: {
                double d2 = d;
                LivingEntity livingEntity3 = livingEntity2;
                
                if (l < 0L) break block4;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = d2;
                objectArray2[1] = livingEntity3;
                objectArray2[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)clientComponent62, (Object)objectArray2, (long)-9203963636087641659L, (long)l) != false) {
                    return this.i.a(new Object[0]).floatValue();
                }
            
                clientComponent62 = this;
            }
            livingEntity2 = livingEntity;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = livingEntity2;
        return (double)ZkmStringPool.a("\u00fd", (Object)clientComponent62, (Object)objectArray3, (long)-8983133143380018125L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        double d;
        long l;
        double d2;
        block7: {
            d2 = (Double)objectArray[0];
            l = (Long)objectArray[1];
            d = (Double)objectArray[2];
            l = u ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1362049565926259119L, (long)l);
            
            boolean bl = a;
            if (callSite != false) return bl;
            if (!bl) break block7;
            return true;
        
        }
        
        if (this.m.a() == CombinedMaxSelfDmgMode.MaxSelfDmg) return true;
    
        {
            double d3 = d2 - d * (double)this.o.a(new Object[0]).floatValue();
            if ((d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1)) > 0) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block50: {
            block48: {
                block49: {
                    block46: {
                        block47: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (LivingEntity)var1_1[1];
                            var5_4 = (Double)var1_1[2];
                            v0 = var3_2 = ClientComponent62.u ^ var3_2;
                            var7_5 = v0 ^ 44576812318834L;
                            var9_6 = v0 ^ 83778269538485L;
                            var11_7 = v0 ^ 49733478433330L;
                            var13_8 = ZkmStringPool.a("r", (long)-7044561891512814219L, (long)var3_2);
                            
                            if (var2_3 == null) {
                                return false;
                            }
                        
                            
                            v2 = ClientComponent62.a;
                            v3 = var13_8;
                            if (var3_2 >= 0L) {
                                if (v3 != false) break block46;
                            }
                            ** GOTO lbl40
                        
                            {
                                if (v2 == 0 || var2_3 != ClientComponent62.l.player) break block47;
                                return true;
                            }
                        }
                        cfr_temp_0 = var5_4 - 0.5;
                        v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    }
                    
                    v3 = var13_8;
lbl40:
                    // 2 sources

                    if (v3 != false) break block48;
                
                    {
                        if (v2 < 0) break block49;
                        v14 = new Object[1];
                        v14[0] = var11_7;
                        v2 = TwoBuildersPitMode.a(v14);
                        if (var13_8 != false) break block48;
                    }
                    if (v2 != 0) break block49;
                    if ((double)(var2_3.getHealth() + var2_3.getAbsorptionAmount()) - var5_4 <= 0.0) return true;
                    cfr_temp_1 = var2_3.getHealth() + var2_3.getAbsorptionAmount() - this.r.D.e.a(new Object[0]).floatValue();
                    v2 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
                    v15 = var13_8;
                    if (var3_2 > 0L) {
                        if (v15 == false) {
                            if (v2 < 0) {
                                return true;
                            } else {
                                ** GOTO lbl79
                            }
                        } else {
                            ** GOTO lbl78
                        }
                    }
                    ** GOTO lbl84
lbl78:
                    // 2 sources

                    break block48;
                }
                v2 = (cfr_temp_2 = this.f.a(new Object[0]).floatValue() - 0.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
            }
            
            v15 = var13_8;
lbl84:
            // 2 sources

            if (v15 != false) return (boolean)v2;
            if (v2 <= 0) break block50;
        
            v17 = new Object[2];
            v17[1] = var7_5;
            v17[0] = var2_3;
            var14_9 = ClientHelper10.a(v17);
            var15_10 = var14_9.length;
            var16_11 = 0;
            while (var16_11 < var15_10) {
                block51: {
                    block52: {
                        block53: {
                            var17_12 = var14_9[var16_11];
                            var18_13 = var17_12.getMaxDamage();
                            var19_14 = var18_13 - var17_12.getDamageValue();
                            var20_15 = (float)var19_14 / (float)var18_13;
                            
                            v18 = var13_8;
                            if (var3_2 < 0L) break block51;
                            if (v18 != false) break block52;
                        
                            {
                                cfr_temp_3 = var20_15 - this.f.a(new Object[0]).floatValue();
                                v2 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                if (var13_8 != false) return (boolean)v2;
                                if (v2 > 0) break block53;
                                return true;
                            }
                        }
                        ++var16_11;
                    }
                    v18 = var13_8;
                }
                if (v18 == false) continue;
            }
        }
        v22 = new Object[1];
        v22[0] = var9_6;
        v2 = this.r.D.h.a(new Object[0]).d(v22);
        return (boolean)v2;
    }

    private double b(LivingEntity livingEntity) {
        long l = u ^ 0x7B33322B8C5FL;
        long l2 = l ^ 0x582DC62FBE0BL;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = livingEntity;
        objectArray[1] = true;
        objectArray[0] = l2;
        if (ClientComponent94.b(objectArray)) {
            return 0.0;
        }
    
        return this.r.T.a(new Object[0]).floatValue() - livingEntity.distanceTo((Entity)ClientComponent62.l.player);
    }

    private static /* synthetic */ Float lambda$updateTargets$2(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)ClientComponent62.l.player));
    }

    private static /* synthetic */ double lambda$updateTargets$1(LivingEntity livingEntity) {
        return livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
    }

    private static /* synthetic */ Float lambda$updateTargets$0(LivingEntity livingEntity) {
        return Float.valueOf(livingEntity.distanceTo((Entity)ClientComponent62.l.player));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        u = 25874772826316L;
        long l = u ^ 0x25EC87A09685L;
        x = new HashMap(13);
        ZkmStringPool.a("r", (int)0, (long)590345791961514343L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3110007079338143192L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                B = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

