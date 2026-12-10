/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.Style
 *  net.minecraft.util.StringDecomposer
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.data.ClientData31;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState8;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.StringDecomposer;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TaskHelper2 {
    private static final long a = 51481286998929L;
    private static final Map d = new HashMap(13);

    public static List a(Object[] objectArray) {
        LongState8 longState8;
        Component component = (Component)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = a ^ l) ^ 0x6D6957158A45L;
        LongState8 longState82 = longState8 = new LongState8();
        StringDecomposer.iterateFormatted((FormattedText)component, (Style)Style.EMPTY, (arg_0, arg_1, arg_2) -> TaskHelper2.lambda$flattenLines$0(longState82, arg_0, arg_1, arg_2));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return longState8.a(objectArray2);
    }

    public static double a(Object[] objectArray) {
        boolean bl;
        double d;
        block7: {
            block6: {
                long l = (Long)objectArray[0];
                ClientAccessor23 clientAccessor23 = (ClientAccessor23)objectArray[1];
                Component component = (Component)objectArray[2];
                boolean bl2 = (Boolean)objectArray[3];
                long l2 = l = a ^ l;
                long l3 = l2 ^ 0x6197A7FC0931L;
                long l4 = l2 ^ 0x4595319A8E54L;
                d = 0.0;
                CallSite callSite = ZkmStringPool.a("r", (long)8603193437012418668L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l3;
                objectArray2[0] = component;
                for (List list : TaskHelper2.a(objectArray2)) {
                    double d2 = 0.0;
                    for (ClientData31 clientData31 : list) {
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = false;
                        objectArray3[1] = clientData31.bz();
                        objectArray3[0] = l4;
                        d2 += clientAccessor23.e(objectArray3);
                        
                    
                    }
                    d = Math.max(d, d2);
                }
                
                if (!bl2) break block6;
            
                bl = true;
                break block7;
            }
            bl = false;
        }
        return d + (double)bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double b(Object[] objectArray) {
        ClientAccessor23 clientAccessor23 = (ClientAccessor23)objectArray[0];
        Component component = (Component)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        StringState9 stringState9 = (StringState9)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        long l = (Long)objectArray[6];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x41159E2CEB61L;
        long l4 = l2 ^ 0x155E27E31309L;
        long l5 = l2 ^ 0x35CBDD8B2647L;
        long l6 = l2 ^ 0x5C8C895371B4L;
        long l7 = l2 ^ 0x7F9FE9DD8717L;
        long l8 = l2 ^ 0x30ECF63C1E0L;
        long l9 = l2 ^ 0x788E1F35F6D1L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l8;
        objectArray2[0] = bl;
        double d3 = clientAccessor23.g(objectArray2);
        double d4 = 0.0;
        CallSite callSite = ZkmStringPool.a("r", (long)1144358242931415273L, (long)l);
        double d5 = d2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l6;
        objectArray3[0] = component;
        Iterator iterator = TaskHelper2.a(objectArray3).iterator();
        while (iterator.hasNext()) {
            List list = (List)iterator.next();
            double d6 = d;
            for (ClientData31 clientData31 : list) {
                StringState9 stringState92;
                double d7;
                Style style;
                block20: {
                    block19: {
                        CallSite callSite2;
                        String string;
                        block18: {
                            block17: {
                                style = clientData31.bA();
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = false;
                                objectArray4[1] = clientData31.bz();
                                objectArray4[0] = l9;
                                d7 = clientAccessor23.e(objectArray4);
                                Object[] objectArray5 = new Object[3];
                                objectArray5[2] = stringState9;
                                objectArray5[1] = style;
                                objectArray5[0] = l3;
                                stringState92 = TaskHelper2.a(objectArray5);
                                
                                if (ZkmStringPool.a("\u00fd", (Object)style, (long)1015264271012673675L, (long)l) == false) break block17;
                                Object[] objectArray6 = new Object[2];
                                objectArray6[1] = clientData31.bz();
                                objectArray6[0] = l5;
                                string = TaskHelper2.a(objectArray6);
                                break block18;
                            
                            }
                            string = clientData31.bz();
                        }
                        String string2 = string;
                        
                        Object[] objectArray7 = new Object[6];
                        objectArray7[5] = bl;
                        objectArray7[4] = stringState92;
                        objectArray7[3] = d5;
                        objectArray7[2] = d6;
                        objectArray7[1] = string2;
                        objectArray7[0] = l7;
                        clientAccessor23.i(objectArray7);
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)style, (long)965444618542004995L, (long)l);
                    
                        {
                            if (callSite2 == false) break block19;
                        }
                        Object[] objectArray8 = new Object[6];
                        objectArray8[5] = false;
                        objectArray8[4] = stringState92;
                        objectArray8[3] = d5;
                        objectArray8[2] = d6 + 0.6;
                        objectArray8[1] = string2;
                        objectArray8[0] = l7;
                        clientAccessor23.i(objectArray8);
                    }
                    
                    
                    if (ZkmStringPool.a("\u00fd", (Object)style, (long)1135585874635361369L, (long)l) == false) break block20;
                
                    Object[] objectArray9 = new Object[6];
                    objectArray9[5] = stringState92;
                    objectArray9[4] = 1.0;
                    objectArray9[3] = d7;
                    objectArray9[2] = d5 + d3 - 1.0;
                    objectArray9[1] = l4;
                    objectArray9[0] = d6;
                    FloatState5.g(objectArray9);
                
                }
                
                if (ZkmStringPool.a("\u00fd", (Object)style, (long)985531121346313469L, (long)l) != false) {
                    Object[] objectArray10 = new Object[6];
                    objectArray10[5] = stringState92;
                    objectArray10[4] = 1.0;
                    objectArray10[3] = d7;
                    objectArray10[2] = d5 + d3 * 0.5;
                    objectArray10[1] = l4;
                    objectArray10[0] = d6;
                    FloatState5.g(objectArray10);
                }
            
                d6 += d7;
            }
            d4 = Math.max(d4, d6 - d);
            d5 += d3;
        }
        return d4;
    }

    private static StringState9 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Style style = (Style)objectArray[1];
        StringState9 stringState9 = (StringState9)objectArray[2];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x1AC56EE4F6FCL;
        long l4 = l2 ^ 0x4E892EEFA0ADL;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)style, (long)2128627705245375866L, (long)l);
        
        if (callSite == null) {
            return stringState9;
        }
    
        return new StringState9(new IntState5(l3, (int)ZkmStringPool.a("\u00fd", (Object)callSite, (long)2233320531748064284L, (long)l)), stringState9.c, l4, stringState9.d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = a ^ l;
        char[] cArray = new char[string.length()];
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        CallSite callSite = ZkmStringPool.a("r", (long)-3299017723753904833L, (long)l);
        int n = 0;
        while (n < cArray.length) {
            char c;
            char c2 = string.charAt(n);
            
            char[] cArray2 = cArray;
            int n2 = n;
            c = c2;
        
            {
                cArray2[n2] = c == ' ' ? 32 : (int)"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(threadLocalRandom.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length()));
            }
            ++n;
        }
        return new String(cArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$flattenLines$0(LongState8 var0, int var1_1, Style var2_2, int var3_3) {
        block7: {
            v0 = var4_4 = TaskHelper2.a ^ 122705434853852L;
            var6_5 = v0 ^ 50893146982805L;
            var8_6 = v0 ^ 33968655624566L;
            var10_7 = ZkmStringPool.a("r", (long)-4711131967945037418L, (long)var4_4);
            
            if (var10_7 == null) break block7;
        
            {
                if (var3_3 != 10) ** GOTO lbl22
            }
            v3 = new Object[1];
            v3[0] = var6_5;
            var0.c(v3);
        }
        
        if (var10_7 != null) return true;
lbl22:
        // 2 sources

        v4 = new Object[3];
        v4[2] = var8_6;
        v4[1] = var3_3;
        v4[0] = var2_2;
        var0.a(v4);
        return true;
    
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

