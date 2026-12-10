/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package dev.boze.client.utils.state;

import com.google.gson.annotations.SerializedName;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.StringState11;
import java.util.HashMap;
import java.util.Map;

public class LongState13 {
    @SerializedName(value="items")
    private StringState11[] a;
    private static final long b = 87332258145102L;
    private static final Map e = new HashMap(13);

    private LongState13() {
    }

    /*
     * Unable to fully structure code
     */
    public boolean a(Object[] var1_1) {
        block18: {
            block17: {
                var2_2 = (Long)var1_1[0];
                var2_2 = LongState13.b ^ var2_2;
                var4_3 = ZkmStringPool.a("r", (long)-7470735773486876538L, (long)var2_2);
                
                if (this.a == null) {
                    return false;
                }
            
                var5_4 = false;
                var6_5 = false;
                for (StringState11 var10_9 : this.a) {
                    
                    
                    v1 = var10_9.a.equals("product_minecraft");
                
                    if (v1) {
                    }
                    ** GOTO lbl28
                
                    var5_4 = true;
                    
                    continue;
lbl28:
                    // 1 sources

                    v4 = var10_9.a.equals("game_minecraft");
                
                    
                    if (!v4) continue;
                
                    var6_5 = true;
                }
                
                if (!var5_4) break block17;
            
                
                if (!var6_5) break block17;
            
                v9 = true;
                break block18;
            }
            v9 = false;
        }
        return v9;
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

