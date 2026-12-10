/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent82;
import dev.boze.client.utils.access.ClientAccessor7;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AccountComponent1
implements ClientAccessor7 {
    private List a = new ArrayList();
    private static final long b = 131840248869621L;
    private static final Map e = new HashMap(13);

    public ClientComponent82 a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return (ClientComponent82)this.a.get(n);
    }

    public void a(Object[] objectArray) {
        ClientComponent82 clientComponent82 = (ClientComponent82)objectArray[0];
        this.b(new Object[]{clientComponent82});
    }

    public void b(Object[] objectArray) {
        ClientComponent82 clientComponent82 = (ClientComponent82)objectArray[0];
        ClientComponent82 clientComponent823 = clientComponent82;
        this.a.removeIf(clientComponent822 -> {
            ClientComponent82 clientComponent823;
            CallSite callSite;
            long l;
            block7: {
                l = b ^ 0x53A0C958AD29L;
                callSite = ZkmStringPool.a("r", (long)-2782739805499311691L, (long)l);
                
                clientComponent823 = clientComponent822;
                if (callSite != false) break block7;
            
                {
                    if (clientComponent823.a(new Object[0]) != clientComponent823.a(new Object[0])) return false;
                }
                clientComponent823 = clientComponent822;
            }
            
            boolean bl = clientComponent823.a().equalsIgnoreCase(clientComponent823.a());
            if (callSite != false) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.a.add(clientComponent82);
    }

    public boolean a(Object[] objectArray) {
        ClientComponent82 clientComponent82 = (ClientComponent82)objectArray[0];
        return this.a.contains(clientComponent82);
    }

    public void c(Object[] objectArray) {
        ClientComponent82 clientComponent82 = (ClientComponent82)objectArray[0];
        this.a.remove(clientComponent82);
    }

    public int a(Object[] objectArray) {
        return this.a.size();
    }

    public List a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        block7: {
            long l = (Long)objectArray[0];
            long l2 = l ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)5389465969042495100L, (long)l);
            
            if (this.a.isEmpty()) {
                return null;
            }
        
            jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            for (ClientComponent82 clientComponent82 : this.a) {
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                jsonArray.add((JsonElement)clientComponent82.a(objectArray2));
                if (callSite != false) {
                    continue;
                }
                break block7;
            
            }
            jsonObject.add("accounts", (JsonElement)jsonArray);
        }
        return jsonObject;
    }

    /*
     * Exception decompiling
     */
    public AccountComponent1 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

