/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord23;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ShulkerComponent1
implements MinecraftAccessor,
ClientAccessor2 {
    public final ToggleOption a;
    public final KeybindSetting b;
    private final SliderOption c;
    private final ToggleOption d;
    private final OptionBase[] e;
    public DataRecord23 f;
    private HashSet g;
    private static final long h = 76001534167896L;
    private static final Map k = new HashMap(13);
    private static final long m;

    public ShulkerComponent1() {
        long l;
        long l2 = l = h ^ 0x4D2B6D585198L;
        long l3 = l2 ^ 0x78971E1815E4L;
        long l4 = l2 ^ 0x3DB661A2001CL;
        long l5 = l2 ^ 0x3D3C3548F4A3L;
        this.a = new ToggleOption("AntiRegear", false, "Whether or not to enable anti regear");
        this.b = new KeybindSetting(l3, "Bind", ClientComponent113.a(new Object[0]), "The bind to toggle anti regear (optional)", (OptionBase)this.a);
        this.c = new SliderOption("Range", 4.5, 1.0, 6.0, 0.1, "The range to check for shulkers within", l5, this.a);
        this.d = new ToggleOption("VisualRange", false, l4, "Only mine shulkers when non-friend players are in visual range", (OptionBase)this.a);
        this.e = new OptionBase[]{this.a, this.b, this.c, this.d};
        this.f = null;
        this.g = new HashSet();
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.e;
    }

    public void a(Object[] objectArray) {
        this.f = null;
    }

    /*
     * Exception decompiling
     */
    public BlockHelper5 a(Object[] var1_1) {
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (var2_2 = ShulkerComponent1.h ^ var2_2) ^ 51721220439124L;
        var7_4 = ShulkerComponent1.l.level.players().iterator();
        var6_5 = ZkmStringPool.a("r", (long)-7995401195994789268L, (long)var2_2);
        while (var7_4.hasNext()) {
            block15: {
                block16: {
                    block13: {
                        block14: {
                            block12: {
                                var8_6 = (Player)var7_4.next();
                                
                                v0 = var8_6;
                                if (var2_2 <= 0L || var6_5 == null) break block12;
                            
                                if (v0 == ShulkerComponent1.l.player) {
                                    continue;
                                }
                                v0 = var8_6;
                            }
                            
                            v3 /* !! */  = v0 instanceof RemotePlayerSubclass;
                            v4 = var6_5;
                            if (var2_2 >= 0L) {
                                if (v4 == null) break block13;
                                if (!v3 /* !! */ ) break block14;
                            }
                            ** GOTO lbl43
                        
                            if (var2_2 >= 0L) continue;
                        }
                        v6 = new Object[2];
                        v6[1] = var4_3;
                        v6[0] = var8_6;
                        v3 /* !! */  = ZkmStringPool.a("r", (Object)v6, (long)-8065182684964952905L, (long)var2_2);
                    }
                    
                    v4 = var6_5;
lbl43:
                    // 2 sources

                    if (v4 == null) break block15;
                    if (!v3 /* !! */ ) break block16;
                
                    if (var2_2 >= 0L) continue;
                }
                v3 /* !! */  = true;
            }
            return v3 /* !! */ ;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block5: {
            int n;
            BlockPos blockPos;
            block6: {
                blockPos = (BlockPos)objectArray[0];
                long l = (Long)objectArray[1];
                l = h ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8708023113973670848L, (long)l);
                
                n = this.g.size();
                if (callSite == null) break block5;
            
                {
                    if (n <= (int)m) break block6;
                }
                this.g.clear();
            }
            n = this.g.add(blockPos) ? 1 : 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = h ^ 0x614017E58704L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5479740825673972216L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

