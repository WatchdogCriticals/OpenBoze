/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.font.GlyphProvider
 *  com.mojang.blaze3d.font.GlyphProvider$Conditional
 *  com.mojang.blaze3d.font.TrueTypeGlyphProvider
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.font.FontOption
 *  net.minecraft.client.gui.font.FontOption$Filter
 *  net.minecraft.client.gui.font.FontSet
 *  net.minecraft.client.gui.font.providers.FreeTypeUtil
 *  org.lwjgl.PointerBuffer
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.util.freetype.FT_Face
 *  org.lwjgl.util.freetype.FreeType
 */
package dev.boze.client.utils;

import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.font.TrueTypeGlyphProvider;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontOption;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class TrueTypeGuiHelper {
    private static volatile FontSet a;
    private static volatile List b;
    private static volatile String c;
    private static volatile GlyphProvider d;
    private static final long e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static synchronized void a(Object[] var0) {
        block13: {
            var3_1 = (String)var0[0];
            var1_2 = (Long)var0[1];
            var4_3 = (var1_2 = TrueTypeGuiHelper.e ^ var1_2) ^ 83294078277956L;
            var6_4 = ZkmStringPool.a("r", (long)4339885600095060747L, (long)var1_2);
            try {
                v0 = var3_1;
                if (var6_4 != null) break block13;
            }
            catch (IllegalStateException v1) {
                try {
                    throw ZkmStringPool.a("r", (Object)v1, (long)4504527080511706488L, (long)var1_2);
                }
                catch (IllegalStateException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)4504527080511706488L, (long)var1_2);
                    }
                    catch (IllegalStateException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)4504527080511706488L, (long)var1_2);
                        }
                        catch (IllegalStateException v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)4504527080511706488L, (long)var1_2);
                        }
                    }
                }
            }
            {
                if (v0 == null) ** GOTO lbl-1000
                v5 = var3_1;
            }
            if (v5.isBlank()) lbl-1000:
            // 2 sources

            {
                v0 = "vanilla";
            } else {
                v0 = var3_1;
            }
        }
        TrueTypeGuiHelper.c = v0;
        v6 = new Object[1];
        v6[0] = var4_3;
        TrueTypeGuiHelper.c(v6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block5: {
            FontSet fontSet = (FontSet)objectArray[0];
            List list = (List)objectArray[1];
            long l = (Long)objectArray[2];
            l = e ^ l;
            try {
                a = fontSet;
                b = List.copyOf(list);
                if (d != null) break block5;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-4079400751968293736L, (long)l);
                }
                catch (IllegalStateException illegalStateException2) {
                    throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-4079400751968293736L, (long)l);
                }
            }
            {
                if ("vanilla".equals(c)) return;
            }
        }
        TrueTypeGuiHelper.d();
    }

    /*
     * Unable to fully structure code
     */
    private static void c(Object[] var0) {
        block10: {
            block9: {
                var1_1 = (Long)var0[0];
                var1_1 = TrueTypeGuiHelper.e ^ var1_1;
                var4_2 = Minecraft.getInstance();
                var3_3 = ZkmStringPool.a("r", (long)1376470040920058923L, (long)var1_1);
                try {
                    if (var4_2 != null) break block9;
                }
                catch (IllegalStateException v0) {
                    throw ZkmStringPool.a("r", (Object)v0, (long)1270896094673975896L, (long)var1_1);
                }
                return;
            }
            try {
                try {
                    if (!var4_2.isSameThread()) {
                    }
                    ** GOTO lbl27
                }
                catch (IllegalStateException v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)1270896094673975896L, (long)var1_1);
                }
                v2 = var4_2;
            }
            catch (IllegalStateException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)1270896094673975896L, (long)var1_1);
            }
            try {
                v2.execute((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, d(), ()V)());
                break block10;
lbl27:
                // 1 sources

                TrueTypeGuiHelper.d();
            }
            catch (IllegalStateException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)1270896094673975896L, (long)var1_1);
            }
        }
    }

    private static synchronized void d() {
        block3: {
            GlyphProvider glyphProvider;
            block2: {
                long l;
                long l2 = l = e ^ 0x457C0A6C3910L;
                long l3 = l2 ^ 0x5FE1121D7400L;
                long l4 = l2 ^ 0x14237ADC177BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8455472773279550055L, (long)l);
                Object[] objectArray = new Object[2];
                objectArray[1] = c;
                objectArray[0] = l3;
                GlyphProvider glyphProvider2 = TrueTypeGuiHelper.a(objectArray);
                GlyphProvider glyphProvider3 = d;
                d = glyphProvider2;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                TrueTypeGuiHelper.e(objectArray2);
                CallSite callSite2 = callSite;
                try {
                    glyphProvider = glyphProvider3;
                    if (callSite2 != null) break block2;
                    if (glyphProvider == null) break block3;
                }
                catch (IllegalStateException illegalStateException) {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-8642067687111416854L, (long)l);
                }
                glyphProvider = glyphProvider3;
            }
            glyphProvider.close();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        Set set;
        List list;
        FontSet fontSet;
        block12: {
            CallSite callSite;
            block11: {
                long l;
                long l2;
                block10: {
                    l2 = (Long)objectArray[0];
                    l = (l2 = e ^ l2) ^ 0x7D11C25B6A55L;
                    fontSet = a;
                    callSite = ZkmStringPool.a("r", (long)3150010026056209542L, (long)l2);
                    list = b;
                    try {
                        if (fontSet == null) return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)2958302124507071221L, (long)l2);
                        }
                        catch (IllegalStateException illegalStateException2) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)2958302124507071221L, (long)l2);
                        }
                    }
                    {
                        if (list != null) break block10;
                        return;
                    }
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                set = TrueTypeGuiHelper.a(objectArray2);
                try {
                    if (callSite != null) break block11;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)2958302124507071221L, (long)l2);
                    }
                    catch (IllegalStateException illegalStateException3) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException3, (long)2958302124507071221L, (long)l2);
                    }
                }
                {
                    if (d != null) break block12;
                }
                fontSet.reload(list, set);
            }
            if (callSite == null) return;
        }
        ArrayList<GlyphProvider.Conditional> arrayList = new ArrayList<GlyphProvider.Conditional>(list.size() + 1);
        arrayList.add(new GlyphProvider.Conditional(d, FontOption.Filter.ALWAYS_PASS));
        arrayList.addAll(list);
        fontSet.reload(arrayList, set);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static GlyphProvider a(Object[] var0) {
        block48: {
            block46: {
                block47: {
                    block45: {
                        block44: {
                            block43: {
                                var2_1 = (Long)var0[0];
                                var1_2 = (String)var0[1];
                                var4_3 = (var2_1 = TrueTypeGuiHelper.e ^ var2_1) ^ 95796210453885L;
                                var6_4 = ZkmStringPool.a("r", (long)5245671773994661885L, (long)var2_1);
                                try {
                                    v0 = var1_2;
                                    if (var6_4 != null) break block43;
                                    if (v0 != null) {
                                    }
                                    ** GOTO lbl32
                                }
                                catch (Throwable v1) {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)5365277929368871310L, (long)var2_1);
                                }
                                v0 = var1_2;
                            }
                            v2 = v0.isBlank();
                            if (var6_4 != null) break block44;
                            {
                                catch (Throwable v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)5365277929368871310L, (long)var2_1);
                                }
                            }
                            try {
                                if (v2) ** GOTO lbl32
                                v2 = "vanilla".equals(var1_2);
                            }
                            catch (Throwable v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)5365277929368871310L, (long)var2_1);
                            }
                        }
                        try {
                            if (!v2) break block45;
lbl32:
                            // 3 sources

                            return null;
                        }
                        catch (Throwable v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)5365277929368871310L, (long)var2_1);
                        }
                    }
                    v6 = new Object[4];
                    v6[3] = var4_3;
                    v6[2] = ".ttf";
                    v6[1] = var1_2;
                    v6[0] = GETFileHelper.a;
                    var7_5 = FileHelper3.a(v6);
                    if (var6_4 != null) break block46;
                    {
                        catch (Throwable v7) {
                            throw ZkmStringPool.a("r", (Object)v7, (long)5365277929368871310L, (long)var2_1);
                        }
                    }
                    if (var7_5 != null) {
                        break block47;
                    }
                    ** GOTO lbl57
                }
                try {
                    block53: {
                        if (var7_5.exists()) break block48;
                        break block53;
                        catch (Throwable v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)5365277929368871310L, (long)var2_1);
                        }
                    }
                    Bootstrap.a.warn("VanillaFontOverride: font file not found: " + var1_2);
                }
                catch (Throwable v9) {
                    throw ZkmStringPool.a("r", (Object)v9, (long)5365277929368871310L, (long)var2_1);
                }
            }
            return null;
        }
        var8_6 = null;
        var9_7 = null;
        try {
            var10_8 = Files.readAllBytes(var7_5.toPath());
            var8_6 = MemoryUtil.memAlloc((int)var10_8.length);
            var8_6.put(var10_8);
            var8_6.flip();
            var11_10 = FreeTypeUtil.LIBRARY_LOCK;
            synchronized (var11_10) {
                block51: {
                    block49: {
                        var12_12 /* !! */  = MemoryStack.stackPush();
                        try {
                            var13_13 = var12_12 /* !! */ .mallocPointer(1);
                            FreeTypeUtil.assertError((int)FreeType.FT_New_Memory_Face((long)FreeTypeUtil.getLibrary(), (ByteBuffer)var8_6, (long)0L, (PointerBuffer)var13_13), (String)"Initializing font face");
                            var9_7 = FT_Face.create((long)var13_13.get());
                        }
                        catch (Throwable var13_14) {
                            block50: {
                                try {
                                    if (var12_12 /* !! */  == null) break block50;
                                }
                                catch (Throwable v10) {
                                    throw ZkmStringPool.a("r", (Object)v10, (long)5365277929368871310L, (long)var2_1);
                                }
                                try {
                                    var12_12 /* !! */ .close();
                                }
                                catch (Throwable var14_15) {
                                    var13_14.addSuppressed(var14_15);
                                }
                            }
                            throw var13_14;
                        }
                        try {
                            if (var12_12 /* !! */  == null) break block49;
                        }
                        catch (Throwable v11) {
                            throw ZkmStringPool.a("r", (Object)v11, (long)5365277929368871310L, (long)var2_1);
                        }
                        var12_12 /* !! */ .close();
                    }
                    var12_12 /* !! */  = FreeType.FT_Get_Font_Format((FT_Face)var9_7);
                    v12 = "TrueType".equals(var12_12 /* !! */ );
                    {
                        catch (Throwable v13) {
                            throw ZkmStringPool.a("r", (Object)v13, (long)5365277929368871310L, (long)var2_1);
                        }
                    }
                    try {
                        if (v12) break block51;
                        throw new IllegalStateException("Font is not TTF, was " + (String)var12_12 /* !! */ );
                    }
                    catch (Throwable v14) {
                        throw ZkmStringPool.a("r", (Object)v14, (long)5365277929368871310L, (long)var2_1);
                    }
                }
                FreeTypeUtil.assertError((int)FreeType.FT_Select_Charmap((FT_Face)var9_7, (int)FreeType.FT_ENCODING_UNICODE), (String)"Find unicode charmap");
                return new TrueTypeGlyphProvider(var8_6, var9_7, 9.9f, 2.0f, 0.0f, 0.0f, "");
            }
        }
        catch (Exception var10_9) {
            block52: {
                Bootstrap.a.error("VanillaFontOverride: failed to load font " + var1_2, (Throwable)var10_9);
                var11_11 = FreeTypeUtil.LIBRARY_LOCK;
                synchronized (var11_11) {
                    try {
                        if (var9_7 != null) {
                            FreeType.FT_Done_Face(var9_7);
                        }
                    }
                    catch (Throwable v15) {
                        throw ZkmStringPool.a("r", (Object)v15, (long)5365277929368871310L, (long)var2_1);
                    }
                }
                try {
                    if (var8_6 == null) break block52;
                }
                catch (Throwable v16) {
                    throw ZkmStringPool.a("r", (Object)v16, (long)5365277929368871310L, (long)var2_1);
                }
                MemoryUtil.memFree((ByteBuffer)var8_6);
            }
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Set a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        EnumSet<FontOption> enumSet;
        long l;
        block19: {
            Minecraft minecraft;
            block20: {
                Object object;
                block18: {
                    Minecraft minecraft2;
                    block17: {
                        l = (Long)objectArray[0];
                        l = e ^ l;
                        enumSet = EnumSet.noneOf(FontOption.class);
                        callSite = ZkmStringPool.a("r", (long)-610719896293603145L, (long)l);
                        minecraft = Minecraft.getInstance();
                        try {
                            minecraft2 = minecraft;
                            if (callSite != null) break block17;
                            if (minecraft2 == null) return enumSet;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-774799407222563132L, (long)l);
                        }
                        minecraft2 = minecraft;
                    }
                    try {
                        object = minecraft2.options;
                        if (callSite != null) break block18;
                    }
                    catch (IllegalStateException illegalStateException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-774799407222563132L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException2) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-774799407222563132L, (long)l);
                        }
                    }
                    {
                        if (object == null) return enumSet;
                    }
                    object = minecraft.options.forceUnicodeFont().get();
                }
                try {
                    bl = (Boolean)object;
                    if (callSite != null) break block19;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-774799407222563132L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException3) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException3, (long)-774799407222563132L, (long)l);
                    }
                }
                {
                    if (!bl) break block20;
                }
                enumSet.add(FontOption.UNIFORM);
            }
            bl = (Boolean)minecraft.options.japaneseGlyphVariants().get();
        }
        try {
            if (callSite != null) return enumSet;
        }
        catch (IllegalStateException illegalStateException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-774799407222563132L, (long)l);
            }
            catch (IllegalStateException illegalStateException4) {
                throw ZkmStringPool.a("r", (Object)illegalStateException4, (long)-774799407222563132L, (long)l);
            }
        }
        {
            if (!bl) return enumSet;
        }
        bl = enumSet.add(FontOption.JAPANESE_VARIANTS);
        return enumSet;
    }

    static {
        e = 36289647523428L;
        c = "vanilla";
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

