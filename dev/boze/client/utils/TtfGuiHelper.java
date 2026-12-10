/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.gui.components.TextComponent2;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.utils.ClientHelper15;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.data.CollectionHolder;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TtfGuiHelper {
    private static GuihudMode a;
    private static Map b;
    private static Map c;
    private static Map d;
    private static final long e;
    private static final Map h;

    public static void a(Object[] objectArray) {
        GuihudMode guihudMode = (GuihudMode)((Object)objectArray[0]);
        a = guihudMode;
    }

    public static GuihudMode a(Object[] objectArray) {
        return a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static TextComponent2 a(Object[] var0) {
        block10: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = TtfGuiHelper.e ^ var1_1) ^ 122986466905856L;
            var6_3 = TtfGuiHelper.c.getOrDefault((Object)TtfGuiHelper.a, "lexend");
            var5_4 = ZkmStringPool.a("r", (long)-3244459852360766008L, (long)var1_1);
            
            v0 = TtfGuiHelper.b.containsKey(var6_3);
            if (var5_4 != null) break block10;
        
            {
                if (!v0) ** GOTO lbl24
                v0 = var6_3.equals(TtfGuiHelper.c.get((Object)TtfGuiHelper.a));
            }
        }
        
        if (v0 != false) return (TextComponent2)TtfGuiHelper.b.get(var6_3);
lbl24:
        // 2 sources

        v4 = new Object[2];
        v4[1] = var3_2;
        v4[0] = TtfGuiHelper.a;
        TtfGuiHelper.d(v4);
        return (TextComponent2)TtfGuiHelper.b.get(var6_3);
    
    }

    public static void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        c.put(a, string);
        d.put(a, false);
    }

    public static void c(Object[] objectArray) {
        d.put(a, true);
    }

    public static TextComponent4 a(Object[] objectArray) {
        return TextComponent4.a;
    }

    public static boolean a(Object[] objectArray) {
        return d.getOrDefault((Object)a, false);
    }

    /*
     * Unable to fully structure code
     */
    private static void d(Object[] var0) {
        block24: {
            block23: {
                block20: {
                    block22: {
                        block19: {
                            var1_1 = (GuihudMode)var0[0];
                            var2_2 = (Long)var0[1];
                            v0 = var2_2 = TtfGuiHelper.e ^ var2_2;
                            var4_3 = v0 ^ 114423030577614L;
                            var6_4 = v0 ^ 90923159036294L;
                            var8_5 = v0 ^ 130459245728631L;
                            v1 = v0 ^ 30331727794613L;
                            var10_6 = (int)(v1 >>> 48);
                            var11_7 = (int)(v1 << 16 >>> 32);
                            var12_8 = (int)(v1 << 48 >>> 48);
                            var13_9 = v0 ^ 125590112463280L;
                            var16_10 = (String)TtfGuiHelper.c.get((Object)var1_1);
                            var15_11 = ZkmStringPool.a("r", (long)8970996318041375566L, (long)var2_2);
                            try {
                                if (var16_10 != null) break block19;
                            }
                            catch (Exception v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)8968109373069583806L, (long)var2_2);
                            }
                            var16_10 = "lexend";
                            TtfGuiHelper.c.put(var1_1, var16_10);
                        }
                        if (TtfGuiHelper.b.containsKey(var16_10)) break block24;
                        v3 = new Object[4];
                        v3[3] = var4_3;
                        v3[2] = ".ttf";
                        v3[1] = var16_10;
                        v3[0] = GETFileHelper.a;
                        var17_12 = FileHelper3.a(v3);
                        v4 = var17_12;
                        {
                            catch (Exception v5) {
                                throw ZkmStringPool.a("r", (Object)v5, (long)8968109373069583806L, (long)var2_2);
                            }
                        }
                        if (v4 != null) break block20;
                        try {
                            block25: {
                                TtfGuiHelper.c.put(var1_1, "lexend");
                                if (var16_10.equals("lexend")) break block22;
                                break block25;
                                catch (Exception v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)8968109373069583806L, (long)var2_2);
                                }
                            }
                            v7 = new Object[2];
                            v7[1] = var6_4;
                            v7[0] = var1_1;
                            TtfGuiHelper.d(v7);
                        }
                        catch (Exception v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)8968109373069583806L, (long)var2_2);
                        }
                    }
                    return;
                }
                if (var17_12.exists()) break block23;
                {
                    catch (Exception v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)8968109373069583806L, (long)var2_2);
                    }
                }
                ** try [egrp 5[TRYBLOCK] [13 : 314->340)] { 
                {
lbl67:
                    // 1 sources

                    if (var16_10.equals("lexend")) {
                    }
                    ** GOTO lbl-1000
                }
lbl70:
                // 1 sources

                catch (Exception v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)8968109373069583806L, (long)var2_2);
                }
                try {
                    v11 = new Object[3];
                    v11[2] = var17_12;
                    v11[1] = Minecraft.class.getClassLoader().getResourceAsStream("assets/boze/fonts/lexend.ttf");
                    v11[0] = var8_5;
                    ClientHelper15.a(v11);
                }
                catch (Exception var18_13) {
                    ** try [egrp 7[TRYBLOCK] [15 : 397->414)] { 
                }
lbl83:
                // 1 sources

                break block23;
lbl-1000:
                // 1 sources

                {
                    TtfGuiHelper.c.put(var1_1, "lexend");
                }
lbl-1000:
                // 1 sources

                {
                    catch (Exception v12) {
                        throw ZkmStringPool.a("r", (Object)v12, (long)8968109373069583806L, (long)var2_2);
                    }
                }
                v13 = new Object[2];
                v13[1] = var6_4;
                v13[0] = var1_1;
                TtfGuiHelper.d(v13);
                return;
            }
            try {
                TtfGuiHelper.b.put(var16_10, new TextComponent2((short)var10_6, var11_7, var17_12, var12_8));
            }
            catch (IOException var18_14) {
                v14 = new Object[2];
                v14[1] = var13_9;
                v14[0] = var18_14;
                CollectionHolder.a(v14);
            }
        }
    }

    static {
        e = 90923159036294L;
        h = new HashMap(13);
        a = GuihudMode.WORLD;
        b = new HashMap();
        c = new HashMap();
        d = new HashMap();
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

