/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Options
 *  net.minecraft.client.player.LocalPlayer
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IdleFirstHoldMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent115
implements MinecraftAccessor {
    private IdleFirstHoldMode a = IdleFirstHoldMode.Idle;
    private int b = 0;
    private boolean c = false;
    private static final long d = 30501328480975L;
    private static final long e;

    public boolean a(Object[] objectArray) {
        return this.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block13: {
            LocalPlayer localPlayer;
            block12: {
                l = (Long)objectArray[0];
                l = d ^ l;
                callSite = ZkmStringPool.a("r", (long)-8242930634015508133L, (long)l);
                
                localPlayer = ClientComponent115.l.player;
                if (callSite == null) break block12;
            
                {
                    if (localPlayer == null) return false;
                }
                localPlayer = ClientComponent115.l.player;
            }
            
            bl = localPlayer.isVisuallyCrawling();
            if (callSite == null) break block13;
        
            {
                if (!bl) return false;
            }
            bl = ClientComponent115.l.player.onGround();
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Exception decompiling
     */
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [44[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block12: {
            boolean bl;
            ClientComponent115 clientComponent115;
            long l;
            block11: {
                boolean bl2;
                block9: {
                    long l2;
                    block10: {
                        l2 = (Long)objectArray[0];
                        long l3 = l2 = d ^ l2;
                        long l4 = l3 ^ 0x75A4FE3163EL;
                        long l5 = l3 ^ 0x17DAF3DD58C2L;
                        l = l3 ^ 0x44C6F976088CL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-7937021612858874598L, (long)l2);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        bl2 = ClientComponent114.b(objectArray2);
                        if (callSite == null) break block9;
                    
                        {
                            if (!bl2) break block10;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        this.c(objectArray3);
                        return;
                    }
                    
                    this.a = IdleFirstHoldMode.Idle;
                    clientComponent115 = this;
                    bl = false;
                    if (l2 < 0L) break block11;
                    clientComponent115.b = bl;
                    bl2 = this.c;
                
                }
                if (bl2) break block12;
                clientComponent115 = this;
                bl = true;
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = bl;
            clientComponent115.e(objectArray4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block6: {
            ClientComponent115 clientComponent115;
            long l;
            block5: {
                long l2 = (Long)objectArray[0];
                l = (l2 = d ^ l2) ^ 0x5821124C747DL;
                this.a = IdleFirstHoldMode.Idle;
                this.b = 0;
                CallSite callSite = ZkmStringPool.a("r", (long)-1356968860581324309L, (long)l2);
                
                clientComponent115 = this;
                if (callSite == null) break block5;
            
                {
                    if (!clientComponent115.c) break block6;
                }
                clientComponent115 = this;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = false;
            clientComponent115.e(objectArray2);
        }
    }

    public void d(Object[] objectArray) {
        this.a = IdleFirstHoldMode.Idle;
        this.b = 0;
        this.c = false;
    }

    private void e(Object[] objectArray) {
        Options options;
        long l;
        boolean bl;
        block2: {
            block3: {
                bl = (Boolean)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = d ^ l2) ^ 0x4692BEDC625EL;
                this.c = bl;
                CallSite callSite = ZkmStringPool.a("r", (long)-893586713004374183L, (long)l2);
                
                options = ClientComponent115.l.options;
                if (callSite == null) break block2;
                if (options != null) break block3;
            
                return;
            }
            ClientComponent115.l.options.keyJump.setDown(bl);
            options = ClientComponent115.l.options;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = options.keyJump;
        objectArray2[0] = l;
        ClientComponent112.c(objectArray2);
    }

    private static int a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        return ThreadLocalRandom.current().nextInt(n, n2 + 1);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = d ^ 0x1FBAFBB5C8B8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8225342778369478169L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

