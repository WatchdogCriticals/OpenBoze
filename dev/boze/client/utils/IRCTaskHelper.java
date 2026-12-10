/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.chat.ClickEvent$RunCommand
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.IRC;
import dev.boze.client.utils.data.ClientData44;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class IRCTaskHelper {
    public static final IRCTaskHelper a;
    private final Map b = new ConcurrentHashMap();
    private final AtomicInteger c = new AtomicInteger(1);
    private static final long d;
    private static final Map g;

    private IRCTaskHelper() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            JsonObject jsonObject = (JsonObject)objectArray[1];
            long l2 = l = d ^ l;
            long l3 = l2 ^ 0x3AA0F94F2866L;
            long l4 = l2 ^ 0x148FBDB9BFC7L;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = "?";
            objectArray2[2] = "from";
            objectArray2[1] = l3;
            objectArray2[0] = jsonObject;
            String string = IRCTaskHelper.a(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = "shared";
            objectArray3[2] = "name";
            objectArray3[1] = l3;
            objectArray3[0] = jsonObject;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l4;
            objectArray4[1] = "x";
            objectArray4[0] = jsonObject;
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l4;
            objectArray5[1] = "y";
            objectArray5[0] = jsonObject;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l4;
            objectArray6[1] = "z";
            objectArray6[0] = jsonObject;
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = "overworld";
            objectArray7[2] = "dim";
            objectArray7[1] = l3;
            objectArray7[0] = jsonObject;
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = "";
            objectArray8[2] = "ip";
            objectArray8[1] = l3;
            objectArray8[0] = jsonObject;
            ClientComponent152 clientComponent152 = new ClientComponent152(IRCTaskHelper.a(objectArray3), IRCTaskHelper.a(objectArray4), IRCTaskHelper.a(objectArray5), IRCTaskHelper.a(objectArray6), IRCTaskHelper.a(objectArray7), IRCTaskHelper.a(objectArray8));
            CallSite callSite = ZkmStringPool.a("r", (long)6602648049448583842L, (long)l);
            int n = this.c.getAndIncrement();
            this.b.put(n, new ClientData44(string, clientComponent152));
            String string2 = IRC.x.y.b(new Object[0]);
            try {
                int n2 = n;
                String string3 = string2;
                ClientComponent152 clientComponent1522 = clientComponent152;
                String string4 = string;
                Minecraft.getInstance().execute(() -> {
                    Object object;
                    String string3;
                    int n2;
                    int n3;
                    int n4;
                    String string4;
                    String string5;
                    long l;
                    long l2;
                    long l3;
                    block7: {
                        String string6;
                        block5: {
                            block6: {
                                long l4 = l3 = d ^ 0x36AB759E2030L;
                                l2 = l4 ^ 0x560EAB8A7F98L;
                                l = l4 ^ 0xC4037AF521AL;
                                CallSite callSite = ZkmStringPool.a("r", (long)8682707824718258556L, (long)l3);
                                try {
                                    string5 = string4;
                                    string4 = clientComponent152.a;
                                    n4 = clientComponent152.b;
                                    n3 = clientComponent152.c;
                                    n2 = clientComponent152.d;
                                    string3 = clientComponent152.e.replace("_", " ");
                                    string6 = clientComponent152.f;
                                    if (callSite == null) break block5;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)8739130171870977065L, (long)l3);
                                    }
                                    catch (NumberFormatException numberFormatException2) {
                                        throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)8739130171870977065L, (long)l3);
                                    }
                                }
                                {
                                    if (!string6.isEmpty()) break block6;
                                }
                                object = "";
                                break block7;
                            }
                            string6 = clientComponent152.f;
                        }
                        object = " on " + string6;
                    }
                    String string7 = object;
                    String string8 = string3;
                    int n5 = n2;
                    int n6 = n3;
                    int n7 = n4;
                    String string9 = string4;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l;
                    objectArray[2] = string3 + "/waypoint accept " + n2;
                    objectArray[1] = ChatFormatting.GREEN;
                    objectArray[0] = "[Accept]";
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l;
                    objectArray2[2] = string3 + "/waypoint deny " + n2;
                    objectArray2[1] = ChatFormatting.RED;
                    objectArray2[0] = "[Deny]";
                    CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)(string5 + " shared waypoint '" + string9 + "' (X" + n7 + " Y" + n6 + " Z" + n5 + " in " + string8 + string7 + ") "), (long)8656489426677082447L, (long)l3), (Object)ChatFormatting.AQUA, (long)8841533632647356103L, (long)l3), (Object)IRCTaskHelper.a(objectArray), (long)8799620116408289360L, (long)l3), (Object)ZkmStringPool.a("r", (Object)" ", (long)8656489426677082447L, (long)l3), (long)8799620116408289360L, (long)l3), (Object)IRCTaskHelper.a(objectArray2), (long)8799620116408289360L, (long)l3);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = callSite;
                    objectArray3[1] = l2;
                    objectArray3[0] = "IRC";
                    ChatImpl.j(objectArray3);
                });
                if (callSite != null) break block5;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)6528492396242386935L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)6528492396242386935L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)6498380201667307674L, (long)l) == false ? 1 : 0) != 0, (long)6615497651067836751L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    public boolean a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [23[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    public void b(Object[] objectArray) {
        this.b.clear();
    }

    private static Component a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ChatFormatting chatFormatting = (ChatFormatting)objectArray[1];
        String string2 = (String)objectArray[2];
        long l = (Long)objectArray[3];
        l = d ^ l;
        String string3 = string2;
        ChatFormatting chatFormatting2 = chatFormatting;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)string, (long)8558045065293211561L, (long)l), style -> {
            long l = d ^ 0x5A7D51481BFAL;
            return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)style, (Object)chatFormatting2, (long)4627348083191834507L, (long)l), (Object)true, (long)4714840794977129916L, (long)l), (Object)new ClickEvent.RunCommand(string3), (long)4776411748856569361L, (long)l);
        }, (long)8567275805639757566L, (long)l);
    }

    private static Integer a(Object[] objectArray) {
        String string = (String)objectArray[0];
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        String string;
        String string2;
        block11: {
            JsonElement jsonElement;
            boolean bl;
            String string3;
            long l;
            JsonObject jsonObject;
            block10: {
                jsonObject = (JsonObject)objectArray[0];
                l = (Long)objectArray[1];
                string3 = (String)objectArray[2];
                string2 = (String)objectArray[3];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3403358387280967224L, (long)l);
                try {
                    bl = jsonObject.has(string3);
                    if (callSite == null) break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3315674338977958765L, (long)l);
                    }
                    catch (NumberFormatException numberFormatException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)3315674338977958765L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException3) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)3315674338977958765L, (long)l);
                        }
                    }
                }
                {
                    if (!bl) break block11;
                    bl = jsonObject.get(string3).isJsonPrimitive();
                }
            }
            try {
                if (!bl) break block11;
                jsonElement = jsonObject.get(string3);
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)3315674338977958765L, (long)l);
            }
            string = jsonElement.getAsString();
            return string;
        }
        string = string2;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int a(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        String string;
        JsonObject jsonObject;
        block10: {
            jsonObject = (JsonObject)objectArray[0];
            string = (String)objectArray[1];
            l = (Long)objectArray[2];
            l = d ^ l;
            callSite = ZkmStringPool.a("r", (long)-5144792732475268711L, (long)l);
            try {
                n = jsonObject.has(string);
                if (callSite == null) break block10;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5070338423884194612L, (long)l);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-5070338423884194612L, (long)l);
                }
            }
            {
                if (n == 0) return 0;
            }
            n = jsonObject.get(string).isJsonPrimitive() ? 1 : 0;
        }
        try {
            if (callSite == null) return n;
        }
        catch (NumberFormatException numberFormatException) {
            try {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-5070338423884194612L, (long)l);
            }
            catch (NumberFormatException numberFormatException3) {
                throw ZkmStringPool.a("r", (Object)numberFormatException3, (long)-5070338423884194612L, (long)l);
            }
        }
        {
            if (n == 0) return 0;
        }
        n = jsonObject.get(string).getAsInt();
        return n;
    }

    static {
        d = 74355282959612L;
        g = new HashMap(13);
        a = new IRCTaskHelper();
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

