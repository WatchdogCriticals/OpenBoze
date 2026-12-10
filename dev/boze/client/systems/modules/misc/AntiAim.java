/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.JitterFOVJitterMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class AntiAim
extends Module {
    public static final AntiAim x;
    private final ModeOption y;
    private final ModeOption z;
    private final ValueSetting9 A;
    private final ValueSetting9 B;
    private final ValueSetting9 C;
    private final ModeOption D;
    private final ValueSetting9 E;
    private final ValueSetting9 F;
    private final ValueSetting9 G;
    private final ValueSetting2 H;
    private int I;
    private float J;
    private float K;
    private boolean L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    public AntiAim() {
        long l;
        long l2 = l = M ^ 0x419D427956DCL;
        long l3 = l2 ^ 0x46B473B2D5F6L;
        long l4 = l2 ^ 0x2D9017C5C9A6L;
        super("AntiAim", "Spoof your rotations in various different ways", HudGraphMode.Misc, l4);
        this.y = new ModeOption("Mode", NCPGrimMode4.Grim, "Interaction mode");
        this.z = new ModeOption("Yaw", JitterFOVJitterMode.Jitter, "Mode for spoofing your yaw");
        this.A = new ValueSetting9("Range", 180.0f, 0.0f, 180.0f, 0.1f, "Range for yaw jitter", () -> {
            JitterFOVJitterMode jitterFOVJitterMode;
            Enum enum_;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = M ^ 0x107D39C7A8BL;
                    callSite = ZkmStringPool.a("r", (long)2525646746129359139L, (long)l);
                    
                    enum_ = this.z.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Jitter;
                    if (callSite == null) break block12;
                
                    {
                        if (enum_ == jitterFOVJitterMode) return true;
                    }
                    enum_ = this.z.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Random;
                }
                
                if (callSite == null) break block13;
            
                {
                    if (enum_ == jitterFOVJitterMode) return true;
                }
                enum_ = this.z.a();
                jitterFOVJitterMode = JitterFOVJitterMode.FOVJitter;
            }
            
            if (enum_ != jitterFOVJitterMode) return false;
            return true;
        
        }, l3, this.z);
        this.B = new ValueSetting9("YawLock", 0.0f, -180.0f, 180.0f, 0.1f, "Yaw to look at", () -> {
            boolean bl;
            long l = M ^ 0x2B61D942BE9BL;
            
            bl = this.z.a() == JitterFOVJitterMode.Lock;
        
            return bl;
        }, l3, this.z);
        this.C = new ValueSetting9("YawAdd", 0.0f, -180.0f, 180.0f, 0.1f, "Amount of yaw to add to your yaw", () -> {
            JitterFOVJitterMode jitterFOVJitterMode;
            Enum enum_;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = M ^ 0x5EB2ED2CD25CL;
                    callSite = ZkmStringPool.a("r", (long)-8368891107767367180L, (long)l);
                    
                    enum_ = this.z.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Offset;
                    if (callSite == null) break block12;
                
                    {
                        if (enum_ == jitterFOVJitterMode) return true;
                    }
                    enum_ = this.z.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Stare;
                }
                
                if (callSite == null) break block13;
            
                {
                    if (enum_ == jitterFOVJitterMode) return true;
                }
                enum_ = this.z.a();
                jitterFOVJitterMode = JitterFOVJitterMode.Spin;
            }
            
            if (enum_ != jitterFOVJitterMode) return false;
            return true;
        
        }, l3, this.z);
        this.D = new ModeOption("Pitch", JitterFOVJitterMode.Lock, "Mode for spoofing your pitch");
        this.E = new ValueSetting9("Range", 90.0f, 0.0f, 90.0f, 0.1f, "Range for pitch jitter", () -> {
            JitterFOVJitterMode jitterFOVJitterMode;
            Enum enum_;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = M ^ 0x31CAAAFAA66CL;
                    callSite = ZkmStringPool.a("r", (long)-5675022122238524L, (long)l);
                    
                    enum_ = this.D.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Jitter;
                    if (callSite == null) break block12;
                
                    {
                        if (enum_ == jitterFOVJitterMode) return true;
                    }
                    enum_ = this.D.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Random;
                }
                
                if (callSite == null) break block13;
            
                {
                    if (enum_ == jitterFOVJitterMode) return true;
                }
                enum_ = this.D.a();
                jitterFOVJitterMode = JitterFOVJitterMode.FOVJitter;
            }
            
            if (enum_ != jitterFOVJitterMode) return false;
            return true;
        
        }, l3, this.D);
        this.F = new ValueSetting9("PitchLock", 0.0f, -90.0f, 90.0f, 0.1f, "Pitch to look at", () -> {
            boolean bl;
            long l = M ^ 0x4B245FEA2196L;
            
            bl = this.D.a() == JitterFOVJitterMode.Lock;
        
            return bl;
        }, l3, this.D);
        this.G = new ValueSetting9("PitchAdd", 0.0f, -90.0f, 90.0f, 0.1f, "Amount of pitch to add to your pitch", () -> {
            JitterFOVJitterMode jitterFOVJitterMode;
            Enum enum_;
            long l;
            block13: {
                CallSite callSite;
                block12: {
                    l = M ^ 0x6F4233EC22B3L;
                    callSite = ZkmStringPool.a("r", (long)8877870369555953947L, (long)l);
                    
                    enum_ = this.D.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Offset;
                    if (callSite == null) break block12;
                
                    {
                        if (enum_ == jitterFOVJitterMode) return true;
                    }
                    enum_ = this.D.a();
                    jitterFOVJitterMode = JitterFOVJitterMode.Stare;
                }
                
                if (callSite == null) break block13;
            
                {
                    if (enum_ == jitterFOVJitterMode) return true;
                }
                enum_ = this.D.a();
                jitterFOVJitterMode = JitterFOVJitterMode.Spin;
            }
            
            if (enum_ != jitterFOVJitterMode) return false;
            return true;
        
        }, l3, this.D);
        this.H = new ValueSetting2("Interval", 0, 0, (int)Q, 1, "Interval for rotation updates");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            block5: {
                long l = (Long)objectArray[0];
                this.I = 0;
                CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l);
                
                if (callSite == null) break block5;
            
                {
                    if (AntiAim.l.player == null) break block6;
                }
                this.J = AntiAim.l.player.getYRot();
            }
            this.K = AntiAim.l.player.getXRot();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=-999)
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2;
        block5: {
            long l3 = l2 = M ^ 0x6C6D8E47B210L;
            l = l3 ^ 0x2E193EF70847L;
            long l4 = l3 ^ 0x58BBE8E76D10L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1470553647007749704L, (long)l2);
            
            if (callSite == null) return;
        
            Object[] objectArray = new Object[3];
            objectArray[2] = true;
            objectArray[1] = l4;
            objectArray[0] = (NCPGrimMode4)this.y.a();
            if (!clientComponent5.b(objectArray)) break block5;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = clientComponent5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1717398545374673946L, (long)l2);
    }

    /*
     * Exception decompiling
     */
    private void b(Object[] var1_1) {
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
     * Enabled aggressive block sorting
     */
    static {
        M = 30554515267254L;
        P = new HashMap(13);
        long l = M ^ 0x6AA9EF88EE3EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5151388866982326253L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AntiAim();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

