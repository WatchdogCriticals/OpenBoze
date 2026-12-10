/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent75;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Totems
extends Scale
implements ClientAccessor18 {
    private final ToggleOption K;
    public final ToggleOption L;
    public final ClientColorBindingImpl M;
    public final ClientColorBindingImpl N;
    public final ToggleOption O;
    public final ToggleOption P;
    private final ToggleOption Q;
    public static final Totems R;
    private static final long S;
    private static final Map V;
    private static final long W;

    public Totems() {
        long l;
        long l2 = l = S ^ 0x11C3F7202D3AL;
        long l3 = l2 ^ 0x4E41FA6259A9L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x76C154F8CEEBL;
        long l5 = l2 ^ 0x360BE4D54DC8L;
        super((short)n, n2, n3, "Totems", "Shows your totem count", 40.0, 40.0);
        this.K = new ToggleOption("Item", false, "Show as item stack");
        this.L = new ToggleOption("Custom", false, "Use custom theme settings", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x3CD718D1B284L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3661867914424395989L, (long)l);
                    
                    bl = this.K.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.M = new ClientColorBindingImpl(l4, "Accent", ISO88591CryptoHelper3.j, "Accent text color", (OptionBase)this.L);
        this.N = new ClientColorBindingImpl(l4, "Primary", ISO88591CryptoHelper3.a, "Primary text color", (OptionBase)this.L);
        this.O = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.L);
        this.P = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.L);
        this.Q = new ToggleOption("DrawBackground", false, "Draw background, like on other HUD modules", HUD.x.aa::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block83: {
            block82: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (GuiGraphicsExtractor)var1_1[1];
                v0 = var3_2;
                var5_4 = v0 ^ 116194821987560L;
                var7_5 = v0 ^ 26411641879116L;
                var9_6 = v0 ^ 91697474739804L;
                var11_7 = v0 ^ 53876145232865L;
                var13_8 = v0 ^ 22747422839635L;
                var15_9 = v0 ^ 133229040789722L;
                var17_10 = v0 ^ 17150374821820L;
                var22_11 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var3_2);
                
                if (this.K.a().booleanValue()) {
                }
                ** GOTO lbl-1000
            
                var23_12 = this.x.a(new Object[0]) * HUD.x.A.a(new Object[0]);
                
                v2 = new Object[1];
                v2[0] = 24.0 * var23_12;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v2, (long)-9086459215521021660L, (long)var3_2);
                v3 = new Object[1];
                v3[0] = 24.0 * var23_12;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-8998889138698315926L, (long)var3_2);
                v4 = HUD.x.ac.a();
            
                {
                    if (!v4) break block82;
                    v13 = this.y.a();
                }
                if (v13 && this.Q.a().booleanValue() && HUD.x.aa.a().booleanValue()) {
                    v14 = new Object[1];
                    v14[0] = var13_8;
                    v15 = new Object[1];
                    v15[0] = var11_7;
                    v16 = new Object[1];
                    v16[0] = var7_5;
                    v17 = new Object[7];
                    v17[6] = var17_10;
                    v17[5] = Float.valueOf(1.0f);
                    v17[4] = ISO88591CryptoHelper3.a.b.a(v16);
                    v17[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var3_2);
                    v17[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2);
                    v17[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-9061550572622596681L, (long)var3_2);
                    v17[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-9129062782000685416L, (long)var3_2);
                    ClientComponent73.a.r(v17);
                }
            }
            
            
            if (!this.y.a().booleanValue()) break block83;
        
            v19 = this.Q.a();
        
            
            
            if (!v19) break block83;
        
            v22 = HUD.x.aa.a();
        
            
            if (v22) {
                v24 = new Object[1];
                v24[0] = var13_8;
                v25 = new Object[1];
                v25[0] = var11_7;
                v26 = new Object[6];
                v26[5] = HUD.x.ab.a(new Object[0]);
                v26[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var3_2);
                v26[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var3_2);
                v26[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)-9061550572622596681L, (long)var3_2);
                v26[1] = var9_6;
                v26[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-9129062782000685416L, (long)var3_2);
                FloatState5.g(v26);
            }
        
        }
        
        return;
    
lbl-1000:
        // 1 sources

        {
            v30 = this.L.a();
        }
        
        v31 = v30 != false ? this.P.a() : HUD.x.N.a();
    
        var23_13 = v31;
        
        if (var23_13) {
        }
        ** GOTO lbl-1000
    
        {
            v36 = this;
            v37 = new Object[1];
            v37[0] = var15_9;
            v38 = Integer.toString((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-8949974781697927113L, (long)var3_2));
            v39 = "Totems:";
            v40 = this.L.a() != false ? this.N.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v41 = this;
    
        {
            v44 = v41.L.a() != false ? this.M.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v45 = this.L;
    
        {
            var19_14 = v45.a() != false ? this.O.a() : HUD.x.M.a();
        }
        var20_16 = v44;
        var21_18 = v40;
        
        v48 = new Object[6];
        v48[5] = var19_14;
        v48[4] = var20_16;
        v48[3] = var21_18;
        v48[2] = var5_4;
        v48[1] = v39;
        v48[0] = v38;
        ZkmStringPool.a("\u00fd", (Object)v36, (Object)v48, (long)-9025084835472661686L, (long)var3_2);
        return;
    
lbl-1000:
        // 1 sources

        {
            v52 = this;
            v53 = "Totems:";
            v54 = new Object[1];
            v54[0] = var15_9;
            v55 = Integer.toString((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)-8949974781697927113L, (long)var3_2));
            v56 = this.L.a() != false ? this.M.a(new Object[0]) : HUD.x.J.a(new Object[0]);
        }
        
        v57 = this;
    
        {
            v60 = v57.L.a() != false ? this.N.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        v61 = this.L;
    
        {
            var19_15 = v61.a() != false ? this.O.a() : HUD.x.M.a();
        }
        var20_17 = v60;
        var21_19 = v56;
        v64 = new Object[6];
        v64[5] = var19_15;
        v64[4] = var20_17;
        v64[3] = var21_19;
        v64[2] = var5_4;
        v64[1] = v55;
        v64[0] = v53;
        ZkmStringPool.a("\u00fd", (Object)v52, (Object)v64, (long)-9025084835472661686L, (long)var3_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            Totems totems;
            long l;
            long l2;
            long l3;
            long l4;
            GuiGraphicsExtractor guiGraphicsExtractor;
            long l5;
            block5: {
                l5 = (Long)objectArray[0];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                long l6 = l5;
                l4 = l6 ^ 0x47AF68606D8AL;
                l3 = l6 ^ 0x1BF658014ACL;
                l2 = l6 ^ 0x621F20112538L;
                l = l6 ^ 0xF84A1B99EB1L;
                CallSite callSite = ZkmStringPool.a("r", (long)8469037135489789837L, (long)l5);
                
                totems = this;
                if (callSite == null) break block5;
            
                {
                    if (!totems.K.a().booleanValue()) break block6;
                }
                totems = this;
            }
            double d = totems.x.a(new Object[0]) * HUD.x.A.a(new Object[0]);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ItemStack itemStack = new ItemStack((ItemLike)Items.TOTEM_OF_UNDYING, (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8475840424449093212L, (long)l5));
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l4;
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = true;
            objectArray5[5] = Float.valueOf((float)d);
            objectArray5[4] = l3;
            objectArray5[3] = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)8382766177692697564L, (long)l5) + 4.0 * d);
            objectArray5[2] = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8585122493168347379L, (long)l5) + 4.0 * d);
            objectArray5[1] = itemStack;
            objectArray5[0] = guiGraphicsExtractor;
            ClientComponent75.b(objectArray5);
        }
    }

    /*
     * Exception decompiling
     */
    private int b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Enabled aggressive block sorting
     */
    static {
        S = 20110706047534L;
        V = new HashMap(13);
        long l = S ^ 0x122F01496F78L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 9206682063896563150L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                W = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                R = new Totems();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String c(byte[] byArray) {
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

