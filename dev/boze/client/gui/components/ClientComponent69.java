/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class ClientComponent69
implements MinecraftAccessor {
    public static boolean a;
    private static final long b;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Could not resolve type clashes
     * Loose catch block
     */
    @EventHandler
    public static void a(GuiHelper guiHelper) {
        long l;
        long l2 = l = b ^ 0x521C05B1DC7FL;
        long l3 = l2 ^ 0x4C24B2289EDDL;
        long l4 = l2 ^ 0x1B30692C6F99L;
        long l5 = l2 ^ 0x38518D0EC21DL;
        long l6 = l2 ^ 0x6680BFC2F557L;
        long l7 = l2 ^ 0x44C0ABB084EAL;
        TextComponent4 textComponent4 = TextComponent4.a;
        HashMap hashMap = ClientComponent70.a(new Object[0]);
        CallSite callSite = ZkmStringPool.a("r", (long)5197446984401197858L, (long)l);
        
        if (hashMap.isEmpty()) {
            return;
        }
    
        ArrayList arrayList = new ArrayList(hashMap.entrySet());
        arrayList.sort(Map.Entry.comparingByValue());
        double d = 5.0;
        double d2 = 5.0;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        textComponent4.l(objectArray);
        for (Map.Entry entry : arrayList) {
            Object object;
            Object object2;
            LYr4ZbCryptoHelper lYr4ZbCryptoHelper;
            float f;
            String string;
            block15: {
                block13: {
                    string = (String)entry.getKey();
                    f = ((Float)entry.getValue()).floatValue();
                    lYr4ZbCryptoHelper = null;
                    
                    if (!LYr4ZbCryptoHelper.c.containsKey(string)) break block13;
                
                    lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)LYr4ZbCryptoHelper.c.get(string);
                    break block15;
                }
                object2 = Colors.x.y;
                synchronized (object2) {
                    block14: {
                        ClientComponent79 clientComponent79;
                        object = (ClientComponent79)Colors.x.y.get(string);
                        ClientComponent79 clientComponent792 = object;
                        {
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)5273953101227691954L, (long)l);
                            }
                        }
                        
                        if (!(clientComponent792 instanceof LYr4ZbCryptoHelper)) break block14;
                        clientComponent79 = object;
                    
                        lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
                    }
                }
            }
            object2 = String.format("%s: %.4f", string, Float.valueOf(f));
            object = lYr4ZbCryptoHelper != null ? new StringState9(lYr4ZbCryptoHelper, 1.0f, l6, 1.0f) : ISO88591CryptoHelper3.a;
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = false;
            objectArray2[4] = object;
            objectArray2[3] = d2;
            objectArray2[2] = d;
            objectArray2[1] = object2;
            objectArray2[0] = l5;
            textComponent4.i(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l7;
            objectArray3[0] = false;
            d2 += textComponent4.g(objectArray3);
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        textComponent4.n(objectArray4);
    }

    static {
        b = 128867448296007L;
        a = false;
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

