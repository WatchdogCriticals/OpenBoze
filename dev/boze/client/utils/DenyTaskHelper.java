/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ServerData
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class DenyTaskHelper {
    public static final DenyTaskHelper a;
    private final Set b = new CopyOnWriteArraySet();
    private volatile String c = null;
    private static final long d;
    private static final Map g;

    private DenyTaskHelper() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        String string;
        long l;
        block13: {
            String string2;
            block12: {
                l = (Long)objectArray[0];
                string = (String)objectArray[1];
                l = d ^ l;
                callSite = ZkmStringPool.a("r", (long)1714770838433189583L, (long)l);
                
                string2 = string;
                if (callSite == null) break block12;
                if (string2 == null) return;
            
                string2 = string;
            }
            
            bl = string2.isEmpty();
            if (callSite == null) break block13;
        
            {
                if (bl) return;
            }
            bl = "?".equals(string);
        }
        
        if (callSite == null) return;
    
        {
            if (bl) return;
        }
        bl = this.b.add(string);
    }

    public List a(Object[] objectArray) {
        return new ArrayList(this.b);
    }

    /*
     * Exception decompiling
     */
    public boolean a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [47[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
        String string;
        String string2;
        long l;
        long l2;
        long l3;
        block18: {
            String string3;
            long l4;
            block17: {
                l3 = (Long)objectArray[0];
                long l5 = l3 = d ^ l3;
                l2 = l5 ^ 0x18970FD85662L;
                l4 = l5 ^ 0x4AC4FB74D88CL;
                l = l5 ^ 0x593CBC7DB2A3L;
                CallSite callSite = ZkmStringPool.a("r", (long)3317009973968271115L, (long)l3);
                
                if (callSite == null) return;
            
                {
                    if (IRCCryptoHelper.a.b(new Object[0]) && MutesTaskHelper.a.a(new Object[0])) break block17;
                }
                this.c = null;
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            string2 = DenyTaskHelper.a(objectArray2);
            
            string3 = this.c;
        
            {
                if (string3 != null) break block18;
            }
            this.c = string2;
            return;
        }
        
        string = this.c;
    
        
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string2;
        objectArray3[1] = l2;
        objectArray3[0] = string;
        if (DenyTaskHelper.b(objectArray3)) return;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = "party leave";
        objectArray4[0] = l;
        IRCCryptoHelper.a.f(objectArray4);
        DenyTaskHelper denyTaskHelper = this;
    
        denyTaskHelper.c = null;
    }

    public void c(Object[] objectArray) {
        this.b.clear();
        this.c = null;
    }

    private static String a(Object[] objectArray) {
        String string;
        block4: {
            block3: {
                ServerData serverData;
                block2: {
                    long l = (Long)objectArray[0];
                    l = d ^ l;
                    ServerData serverData2 = Minecraft.getInstance().getCurrentServer();
                    CallSite callSite = ZkmStringPool.a("r", (long)-4570178528831694448L, (long)l);
                    
                    serverData = serverData2;
                    if (callSite == null) break block2;
                    if (serverData == null) break block3;
                
                    serverData = serverData2;
                }
                string = serverData.ip;
                break block4;
            }
            string = null;
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] objectArray) {
        String string;
        String string2;
        block8: {
            String string3;
            block9: {
                string3 = (String)objectArray[0];
                long l = (Long)objectArray[1];
                string2 = (String)objectArray[2];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5655716858288019326L, (long)l);
                
                string = string3;
                if (callSite == null) break block8;
            
                {
                    if (string != null) break block9;
                    if (string2 != null) return false;
                }
                return true;
            }
            string = string3;
        }
        boolean bl = string.equals(string2);
        return bl;
    }

    private void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string3 = string;
        this.b.removeIf(string2 -> string2.equalsIgnoreCase(string3));
    }

    private static boolean c(Object[] objectArray) {
        Collection collection = (Collection)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        l = d ^ l;
        Iterator iterator = collection.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)439803795901931289L, (long)l);
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            
            boolean bl;
            
            bl = string2.equalsIgnoreCase(string);
        
            if (!bl) continue;
        
            return true;
        }
        return false;
    }

    static {
        d = 104368802379287L;
        g = new HashMap(13);
        a = new DenyTaskHelper();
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

