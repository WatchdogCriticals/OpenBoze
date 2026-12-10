/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 */
package dev.boze.client.utils;

import com.google.gson.Gson;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.TextComponent8;
import dev.boze.client.utils.NetworkHelper;
import dev.boze.client.utils.TexturesHelper;
import dev.boze.client.utils.state.LongState14;
import dev.boze.client.utils.state.StringState17;
import java.lang.invoke.CallSite;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TexturesUuidHelper {
    public static TextComponent8 a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        a = new TextComponent8();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static TextComponent8 a(Object[] objectArray) {
        UUID uUID;
        int n;
        int n2;
        int n3;
        long l;
        long l2;
        block7: {
            UUID uUID2;
            block8: {
                uUID2 = (UUID)objectArray[0];
                l2 = (Long)objectArray[1];
                long l3 = l2 = b ^ l2;
                l = l3 ^ 0x5F7DFD5BDDA5L;
                long l4 = l3 ^ 0x9C7B5DEFA59L;
                n3 = (int)(l4 >>> 48);
                n2 = (int)(l4 << 16 >>> 48);
                n = (int)(l4 << 32 >>> 32);
                CallSite callSite = ZkmStringPool.a("r", (long)-7460614112063588190L, (long)l2);
                
                uUID = uUID2;
                if (callSite != false) break block7;
            
                if (uUID != null) break block8;
                return null;
            }
            uUID = uUID2;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = uUID;
        objectArray2[0] = l;
        String string = TexturesUuidHelper.a(objectArray2);
        
        if (string == null) return null;
        TextComponent8 textComponent8 = new TextComponent8((short)n3, string, (char)n2, n);
        return textComponent8;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(Object[] objectArray) {
        StringState17 stringState17;
        TexturesHelper texturesHelper;
        block19: {
            Object object;
            CallSite callSite;
            long l;
            block17: {
                String string;
                block18: {
                    LongState14 longState14;
                    long l2;
                    block15: {
                        LongState14 longState142;
                        block16: {
                            l = (Long)objectArray[0];
                            UUID uUID = (UUID)objectArray[1];
                            long l3 = l = b ^ l;
                            long l4 = l3 ^ 0x72BC2DE1F5E7L;
                            l2 = l3 ^ 0x207E4226F7A7L;
                            long l5 = l3 ^ 0xF9DB6F124BFL;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = "https://sessionserver.mojang.com/session/minecraft/profile/" + String.valueOf(uUID);
                            objectArray2[0] = l4;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = LongState14.class;
                            objectArray3[0] = l5;
                            longState142 = (LongState14)NetworkHelper.a(objectArray2).b(objectArray3);
                            callSite = ZkmStringPool.a("r", (long)-7174376428714114856L, (long)l);
                            
                            longState14 = longState142;
                            if (callSite == false) break block15;
                        
                            if (longState14 != null) break block16;
                            return null;
                        }
                        longState14 = longState142;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "textures";
                    objectArray4[0] = l2;
                    string = longState14.a(objectArray4);
                    
                    object = string;
                    if (callSite == false) break block17;
                
                    if (object != null) break block18;
                    return null;
                }
                object = new Gson().fromJson(new String(Base64.getDecoder().decode(string)), TexturesHelper.class);
            }
            texturesHelper = (TexturesHelper)object;
            
            stringState17 = texturesHelper.a.a;
            if (callSite == false) return stringState17.a;
        
            if (stringState17 != null) break block19;
            return null;
        }
        stringState17 = texturesHelper.a.a;
        return stringState17.a;
    }

    static {
        b = 43900350879814L;
        e = new HashMap(13);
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

