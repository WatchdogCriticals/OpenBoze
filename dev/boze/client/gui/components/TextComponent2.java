/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.ModColorMode;
import dev.boze.client.gui.components.AddonComponent1;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent3;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.renderer.DynamicUniformImpl7;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.systems.modules.client.Fonts;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.TaskHelper2;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState4;
import dev.boze.client.utils.state.StringState9;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent2
implements ClientAccessor23,
MinecraftAccessor {
    public static boolean a;
    private static UMaskRenderHelper b;
    private static GpuTextureView c;
    private static int d;
    private final ClientComponent63 e;
    private final ClientComponent63 f;
    private final IntState4[] g;
    private IntState4 h;
    private final TextComponent4 i;
    private boolean j;
    private boolean k;
    private boolean m;
    private double n;
    private final int o;
    private final double p;
    private static String q;
    private static final long r;
    private static final Map v;

    public TextComponent2(short s, int n, File file, int n2) {
        block4: {
            long l = ((long)s << 48 | (long)n << 32 >>> 16 | (long)n2 << 48 >>> 48) ^ r;
            long l2 = l ^ 0x609C3E2B550EL;
            int n3 = (int)(l2 >>> 32);
            int n4 = (int)(l2 << 32 >>> 48);
            int n5 = (int)(l2 << 48 >>> 48);
            this.e = new ClientComponent63(EspPipelineHelper.o);
            this.f = new ClientComponent63(EspPipelineHelper.p);
            this.i = new TextComponent4();
            CallSite callSite = ZkmStringPool.a("r", (long)6000940147862455375L, (long)l);
            this.j = false;
            this.n = 1.0;
            byte[] byArray = Files.readAllBytes(file.toPath());
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)byArray.length).put(byArray);
            this.g = new IntState4[9];
            for (int i = 0; i < this.g.length; ++i) {
                try {
                    ((Buffer)byteBuffer).flip();
                    this.g[i] = new IntState4(byteBuffer, n3, (short)n4, (short)n5, (int)Math.round(18.0 * ((double)i * 0.5 + 1.0)));
                    if (callSite != null) {
                        continue;
                    }
                    break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5803551911165115822L, (long)l);
                }
            }
            this.o = 18;
            this.p = 1.0;
        }
    }

    public TextComponent2(long l, InputStream inputStream) {
        block4: {
            long l2 = l = r ^ l;
            long l3 = l2 ^ 0x5C36DA9805EBL;
            int n = (int)(l3 >>> 32);
            int n2 = (int)(l3 << 32 >>> 48);
            int n3 = (int)(l3 << 48 >>> 48);
            long l4 = l2 ^ 0x3EB205212AFBL;
            this.e = new ClientComponent63(EspPipelineHelper.o);
            this.f = new ClientComponent63(EspPipelineHelper.p);
            this.i = new TextComponent4();
            this.j = false;
            CallSite callSite = ZkmStringPool.a("r", (long)261951978505737386L, (long)l);
            this.n = 1.0;
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = inputStream;
            byte[] byArray = TextComponent2.a(objectArray);
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)byArray.length).put(byArray).flip();
            this.g = new IntState4[9];
            for (int i = 0; i < this.g.length; ++i) {
                try {
                    ((Buffer)byteBuffer).flip();
                    this.g[i] = new IntState4(byteBuffer, n, (short)n2, (short)n3, (int)Math.round(18.0 * ((double)i * 0.5 + 1.0)));
                    if (callSite != null) {
                        continue;
                    }
                    break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)31357092643892555L, (long)l);
                }
            }
            this.o = 18;
            this.p = 1.0;
        }
    }

    @Override
    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void i(Object[] var1_1) {
        block34: {
            block35: {
                block33: {
                    block32: {
                        block31: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (Double)var1_1[1];
                            var7_4 = (Boolean)var1_1[2];
                            var6_5 = (Boolean)var1_1[3];
                            var8_6 = var2_2 ^ 126903652473772L;
                            var10_7 = ZkmStringPool.a("r", (long)-2687625365690888773L, (long)var2_2);
                            try {
                                v0 = this.k;
                            }
                            catch (RuntimeException v1) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)-2774668119097232294L, (long)var2_2);
                                }
                                catch (RuntimeException v2) {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)-2774668119097232294L, (long)var2_2);
                                }
                            }
                            if (!v0) break block31;
                            throw new RuntimeException("Tried to start building font while already building");
                        }
                        ClientComponent63.a = false;
                        try {
                            try {
                                if (var7_4) break block32;
                            }
                            catch (RuntimeException v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-2774668119097232294L, (long)var2_2);
                            }
                            v4 = new Object[1];
                            v4[0] = var8_6;
                            this.e.d(v4);
                            v5 = new Object[1];
                            v5[0] = var8_6;
                            this.f.d(v5);
                        }
                        catch (RuntimeException v6) {
                            throw ZkmStringPool.a("r", (Object)v6, (long)-2774668119097232294L, (long)var2_2);
                        }
                    }
                    try {
                        if (!var6_5) break block33;
                        this.h = this.g[this.g.length - 1];
                        break block34;
                    }
                    catch (RuntimeException v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-2774668119097232294L, (long)var2_2);
                    }
                }
                var11_8 = Math.floor(var4_3 * 10.0) / 10.0;
                try {
                    if (var11_8 >= 3.0) {
                    }
                    ** GOTO lbl56
                }
                catch (RuntimeException v8) {
                    throw ZkmStringPool.a("r", (Object)v8, (long)-2774668119097232294L, (long)var2_2);
                }
                var13_9 = 5;
                try {
                    break block35;
lbl56:
                    // 1 sources

                    cfr_temp_0 = var11_8 - 2.5;
                    v9 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                catch (RuntimeException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)-2774668119097232294L, (long)var2_2);
                }
                try {
                    if (v9 >= 0) {
                    }
                    ** GOTO lbl70
                }
                catch (RuntimeException v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)-2774668119097232294L, (long)var2_2);
                }
                var13_9 = 4;
                try {
                    break block35;
lbl70:
                    // 1 sources

                    cfr_temp_1 = var11_8 - 2.0;
                    v12 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                }
                catch (RuntimeException v13) {
                    throw ZkmStringPool.a("r", (Object)v13, (long)-2774668119097232294L, (long)var2_2);
                }
                try {
                    if (v12 >= 0) {
                    }
                    ** GOTO lbl84
                }
                catch (RuntimeException v14) {
                    throw ZkmStringPool.a("r", (Object)v14, (long)-2774668119097232294L, (long)var2_2);
                }
                var13_9 = 3;
                try {
                    break block35;
lbl84:
                    // 1 sources

                    cfr_temp_2 = var11_8 - 1.5;
                    v15 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                catch (RuntimeException v16) {
                    throw ZkmStringPool.a("r", (Object)v16, (long)-2774668119097232294L, (long)var2_2);
                }
                try {
                    if (v15 >= 0) {
                    }
                    ** GOTO lbl98
                }
                catch (RuntimeException v17) {
                    throw ZkmStringPool.a("r", (Object)v17, (long)-2774668119097232294L, (long)var2_2);
                }
                var13_9 = 2;
                try {
                    break block35;
lbl98:
                    // 1 sources

                    v18 = 1;
                }
                catch (RuntimeException v19) {
                    throw ZkmStringPool.a("r", (Object)v19, (long)-2774668119097232294L, (long)var2_2);
                }
                var13_9 = v18;
            }
            this.h = this.g[var13_9 - 1 + (Integer)TextComponent2.l.options.guiScale().get()];
        }
        this.k = true;
        this.m = var7_4;
        this.j = false;
        var11_8 = this.h.b(new Object[0]) / (double)this.o;
        this.n = 1.0 + (var4_3 - var11_8) / var11_8;
    }

    @Override
    public double c(Object[] objectArray) {
        return this.n;
    }

    @Override
    public void m(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.n = d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double d(Object[] objectArray) {
        boolean bl;
        double d;
        block22: {
            IntState4 intState4;
            boolean bl2;
            String string;
            CallSite callSite;
            long l;
            boolean bl3;
            long l2;
            block20: {
                block21: {
                    long l3;
                    long l4;
                    block18: {
                        long l5;
                        block19: {
                            String string2;
                            String string3 = (String)objectArray[0];
                            l2 = (Long)objectArray[1];
                            int n = (Integer)objectArray[2];
                            bl3 = (Boolean)objectArray[3];
                            long l6 = l2;
                            long l7 = l6 ^ 0x5F3AB2DC0038L;
                            l5 = l6 ^ 0x51765FEE0B14L;
                            long l8 = l6 ^ 0x61F72E888940L;
                            l4 = l6 ^ 0x7C44E81A284EL;
                            l = l6 ^ 0x6AEB484FF709L;
                            l3 = l6 ^ 0x347DE89475FDL;
                            callSite = ZkmStringPool.a("r", (long)-8300733133639771195L, (long)l2);
                            try {
                                string2 = n != string3.length() ? string3.substring(0, n) : string3;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
                            }
                            string = string2;
                            try {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l8;
                                objectArray2[0] = string;
                                bl2 = TextComponent2.a(objectArray2);
                                if (callSite == null) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
                                }
                                catch (RuntimeException runtimeException2) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8142477604618247644L, (long)l2);
                                }
                            }
                            {
                                if (!bl2) break block19;
                            }
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = bl3;
                            objectArray3[2] = ZkmStringPool.a("r", (Object)string, (long)-8291023171635716707L, (long)l2);
                            objectArray3[1] = this;
                            objectArray3[0] = l7;
                            return TaskHelper2.a(objectArray3);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = string;
                        objectArray4[0] = l5;
                        bl2 = TextComponent2.b(objectArray4);
                    }
                    try {
                        if (callSite == null) break block20;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-8142477604618247644L, (long)l2);
                        }
                    }
                    {
                        if (!bl2) break block21;
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l4;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = this.k(objectArray5);
                    this.i.m(objectArray6);
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = bl3;
                    objectArray7[1] = string;
                    objectArray7[0] = l3;
                    return this.i.e(objectArray7);
                }
                try {
                    bl2 = this.k;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
                }
            }
            try {
                intState4 = bl2 ? this.h : this.g[0];
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
            }
            IntState4 intState42 = intState4;
            try {
                Object[] objectArray8 = new Object[3];
                objectArray8[2] = string.length();
                objectArray8[1] = string;
                objectArray8[0] = l;
                d = intState42.a(objectArray8);
                bl = bl3;
                if (callSite == null) return (d + (double)bl) * this.n;
                if (!bl) break block22;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8142477604618247644L, (long)l2);
            }
            bl = true;
            return (d + (double)bl) * this.n;
        }
        bl = false;
        return (d + (double)bl) * this.n;
    }

    @Override
    public double g(Object[] objectArray) {
        boolean bl;
        double d;
        block10: {
            block11: {
                IntState4 intState4;
                boolean bl2;
                CallSite callSite;
                long l;
                boolean bl3;
                block8: {
                    block9: {
                        bl3 = (Boolean)objectArray[0];
                        l = (Long)objectArray[1];
                        callSite = ZkmStringPool.a("r", (long)-3602439018742785783L, (long)l);
                        try {
                            bl2 = a;
                            if (callSite == null) break block8;
                            if (!bl2) break block9;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3617423769617456920L, (long)l);
                        }
                        bl3 = true;
                    }
                    try {
                        bl2 = this.k;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3617423769617456920L, (long)l);
                    }
                }
                try {
                    intState4 = bl2 ? this.h : this.g[0];
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3617423769617456920L, (long)l);
                }
                IntState4 intState42 = intState4;
                try {
                    d = intState42.b(new Object[0]);
                    bl = bl3;
                    if (callSite == null) break block10;
                    if (!bl) break block11;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3617423769617456920L, (long)l);
                }
                bl = true;
                break block10;
            }
            bl = false;
        }
        return (d + (double)bl) * this.n * this.p;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double i(Object[] var1_1) {
        block43: {
            block44: {
                block42: {
                    block41: {
                        block40: {
                            block39: {
                                var8_2 = (Long)var1_1[0];
                                var10_3 = (String)var1_1[1];
                                var3_4 = (Double)var1_1[2];
                                var5_5 = (Double)var1_1[3];
                                var2_6 = (StringState9)var1_1[4];
                                var7_7 = (Boolean)var1_1[5];
                                v0 = var8_2;
                                var11_8 = v0 ^ 89393336384646L;
                                var13_9 = v0 ^ 107864908762927L;
                                var15_10 = v0 ^ 52792591115904L;
                                var17_11 = v0 ^ 112135903423374L;
                                var19_12 = v0 ^ 0L;
                                var21_13 = v0 ^ 67957520599529L;
                                var23_14 = v0 ^ 90826494741883L;
                                var25_15 = v0 ^ 87037351177333L;
                                var27_16 = v0 ^ 36976545640462L;
                                var29_17 = v0 ^ 138884690036306L;
                                var31_18 = v0 ^ 75935074066454L;
                                var33_19 = ZkmStringPool.a("r", (long)-8577408553211781122L, (long)var8_2);
                                try {
                                    v1 = this.k;
                                }
                                catch (RuntimeException v2) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v2, (long)-8414086748885490145L, (long)var8_2);
                                    }
                                    catch (RuntimeException v3) {
                                        throw ZkmStringPool.a("r", (Object)v3, (long)-8414086748885490145L, (long)var8_2);
                                    }
                                }
                                {
                                    if (v1) break block39;
                                    throw new RuntimeException("Tried to render text without starting text rendering");
                                }
                            }
                            try {
                                if (!TextComponent2.a) break block40;
                            }
                            catch (RuntimeException v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-8414086748885490145L, (long)var8_2);
                            }
                            var7_7 = true;
                        }
                        v5 = new Object[2];
                        v5[1] = var23_14;
                        v5[0] = var10_3;
                        try {
                            try {
                                if (!TextComponent2.a(v5)) break block41;
                            }
                            catch (RuntimeException v6) {
                                throw ZkmStringPool.a("r", (Object)v6, (long)-8414086748885490145L, (long)var8_2);
                            }
                            v7 = new Object[7];
                            v7[6] = var11_8;
                            v7[5] = var7_7;
                            v7[4] = var2_6;
                            v7[3] = var5_5;
                            v7[2] = var3_4;
                            v7[1] = ZkmStringPool.a("r", (Object)var10_3, (long)-8589651783563683418L, (long)var8_2);
                            v7[0] = this;
                            return TaskHelper2.b(v7);
                        }
                        catch (RuntimeException v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)-8414086748885490145L, (long)var8_2);
                        }
                    }
                    v9 = new Object[2];
                    v9[1] = var10_3;
                    v9[0] = var13_9;
                    try {
                        try {
                            if (!TextComponent2.b(v9)) break block42;
                        }
                        catch (RuntimeException v10) {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-8414086748885490145L, (long)var8_2);
                        }
                        v11 = new Object[1];
                        v11[0] = var15_10;
                        this.v(v11);
                        v12 = new Object[1];
                        v12[0] = var25_15;
                        v13 = new Object[1];
                        v13[0] = this.k(v12);
                        this.i.m(v13);
                        v14 = new Object[6];
                        v14[5] = var7_7;
                        v14[4] = var2_6;
                        v14[3] = var5_5;
                        v14[2] = var3_4;
                        v14[1] = var10_3;
                        v14[0] = var19_12;
                        return this.i.i(v14);
                    }
                    catch (RuntimeException v15) {
                        throw ZkmStringPool.a("r", (Object)v15, (long)-8414086748885490145L, (long)var8_2);
                    }
                }
                try {
                    v16 = var2_6.b instanceof LYr4ZbCryptoHelper != false ? this.f : this.e;
                }
                catch (RuntimeException v17) {
                    throw ZkmStringPool.a("r", (Object)v17, (long)-8414086748885490145L, (long)var8_2);
                }
                var34_20 = v16;
                var35_21 = 0.0;
                try {
                    v18 = var7_7;
                }
                catch (RuntimeException v19) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v19, (long)-8414086748885490145L, (long)var8_2);
                    }
                    catch (RuntimeException v20) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v20, (long)-8414086748885490145L, (long)var8_2);
                        }
                        catch (RuntimeException v21) {
                            throw ZkmStringPool.a("r", (Object)v21, (long)-8414086748885490145L, (long)var8_2);
                        }
                    }
                }
                {
                    if (!v18) break block43;
                    if (Fonts.x.C.a() != ModColorMode.Color) ** GOTO lbl144
                }
                var35_21 += 1.0;
                var37_22 = Fonts.x.F.a(new Object[0]);
                try {
                    v22 = var37_22.b instanceof LYr4ZbCryptoHelper != false ? this.f : this.e;
                }
                catch (RuntimeException v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)-8414086748885490145L, (long)var8_2);
                }
                var38_23 = v22;
                try {
                    v24 = new Object[8];
                    v24[7] = this.n;
                    v24[6] = Float.valueOf(var37_22.c);
                    v24[5] = var17_11;
                    v24[4] = var37_22.b;
                    v24[3] = var5_5 + 1.0;
                    v24[2] = var3_4 + 1.0;
                    v24[1] = var10_3;
                    v24[0] = var38_23;
                    this.h.c(v24);
                    break block43;
lbl144:
                    // 1 sources

                    v25 = Fonts.x.C.a();
                    v26 = ModColorMode.Mod;
                }
                catch (RuntimeException v27) {
                    throw ZkmStringPool.a("r", (Object)v27, (long)-8414086748885490145L, (long)var8_2);
                }
                try {
                    if (v25 != v26) break block43;
                }
                catch (RuntimeException v28) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v28, (long)-8414086748885490145L, (long)var8_2);
                    }
                    catch (RuntimeException v29) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v29, (long)-8414086748885490145L, (long)var8_2);
                        }
                        catch (RuntimeException v30) {
                            throw ZkmStringPool.a("r", (Object)v30, (long)-8414086748885490145L, (long)var8_2);
                        }
                    }
                }
                {
                    if (!(var2_6.b instanceof LYr4ZbCryptoHelper)) break block44;
                }
                v31 = new Object[9];
                v31[8] = this.n;
                v31[7] = Float.valueOf(Fonts.x.E.a(new Object[0]).floatValue());
                v31[6] = Float.valueOf(var2_6.c * Fonts.x.D.a(new Object[0]).floatValue());
                v31[5] = var2_6.b;
                v31[4] = var29_17;
                v31[3] = var5_5 + 1.0;
                v31[2] = var3_4 + 1.0;
                v31[1] = var10_3;
                v31[0] = this.f;
                this.h.b(v31);
                break block43;
            }
            v32 = new Object[1];
            v32[0] = var27_16;
            v33 = new Object[1];
            v33[0] = var27_16;
            v34 = new Object[1];
            v34[0] = var27_16;
            v35 = new Object[11];
            v35[10] = this.n;
            v35[9] = Float.valueOf(Fonts.x.E.a(new Object[0]).floatValue());
            v35[8] = Float.valueOf(var2_6.c * Fonts.x.D.a(new Object[0]).floatValue());
            v35[7] = Float.valueOf(var2_6.b.a(v34).c(new Object[0]));
            v35[6] = Float.valueOf(var2_6.b.a(v33).b(new Object[0]));
            v35[5] = Float.valueOf(var2_6.b.a(v32).a(new Object[0]));
            v35[4] = var31_18;
            v35[3] = var5_5 + 1.0;
            v35[2] = var3_4 + 1.0;
            v35[1] = var10_3;
            v35[0] = this.e;
            this.u(v35);
        }
        try {
            v36 = var34_20.a(new Object[0]);
        }
        catch (RuntimeException v37) {
            throw ZkmStringPool.a("r", (Object)v37, (long)-8414086748885490145L, (long)var8_2);
        }
        if (!v36) {
            v38 = new Object[1];
            v38[0] = var21_13;
            var34_20.d(v38);
        }
        v39 = new Object[8];
        v39[7] = this.n;
        v39[6] = Float.valueOf(var2_6.c);
        v39[5] = var17_11;
        v39[4] = var2_6.b;
        v39[3] = var5_5;
        v39[2] = var3_4;
        v39[1] = var10_3;
        v39[0] = var34_20;
        return var35_21 += this.h.c(v39);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void o(Object[] var1_1) {
        block108: {
            block107: {
                block104: {
                    block106: {
                        block105: {
                            block103: {
                                block101: {
                                    block102: {
                                        block99: {
                                            block100: {
                                                block98: {
                                                    block97: {
                                                        block96: {
                                                            block95: {
                                                                var4_2 = (GuiGraphicsExtractor)var1_1[0];
                                                                var2_3 = (Long)var1_1[1];
                                                                v0 = var2_3;
                                                                var5_4 = v0 ^ 0L;
                                                                var7_5 = v0 ^ 62001258498106L;
                                                                var9_6 = v0 ^ 26120236144989L;
                                                                var11_7 = v0 ^ 85933582319048L;
                                                                var13_8 = ZkmStringPool.a("r", (long)-6932467084244743998L, (long)var2_3);
                                                                try {
                                                                    v1 = this.k;
                                                                }
                                                                catch (RuntimeException v2) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v2, (long)-7203743889563258589L, (long)var2_3);
                                                                    }
                                                                    catch (RuntimeException v3) {
                                                                        throw ZkmStringPool.a("r", (Object)v3, (long)-7203743889563258589L, (long)var2_3);
                                                                    }
                                                                }
                                                                {
                                                                    if (v1) break block95;
                                                                    throw new RuntimeException("Tried to end text rendering without starting it first");
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (!this.j) break block96;
                                                                }
                                                                catch (RuntimeException v4) {
                                                                    throw ZkmStringPool.a("r", (Object)v4, (long)-7203743889563258589L, (long)var2_3);
                                                                }
                                                                v5 = new Object[2];
                                                                v5[1] = var5_4;
                                                                v5[0] = var4_2;
                                                                this.i.o(v5);
                                                                this.j = false;
                                                            }
                                                            catch (RuntimeException v6) {
                                                                throw ZkmStringPool.a("r", (Object)v6, (long)-7203743889563258589L, (long)var2_3);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (!this.m) break block97;
                                                            }
                                                            catch (RuntimeException v7) {
                                                                throw ZkmStringPool.a("r", (Object)v7, (long)-7203743889563258589L, (long)var2_3);
                                                            }
                                                            this.k = false;
                                                            this.n = 1.0;
                                                            ClientComponent63.a = false;
                                                            return;
                                                        }
                                                        catch (RuntimeException v8) {
                                                            throw ZkmStringPool.a("r", (Object)v8, (long)-7203743889563258589L, (long)var2_3);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (!this.e.a(new Object[0])) break block98;
                                                        }
                                                        catch (RuntimeException v9) {
                                                            throw ZkmStringPool.a("r", (Object)v9, (long)-7203743889563258589L, (long)var2_3);
                                                        }
                                                        v10 = new Object[1];
                                                        v10[0] = var7_5;
                                                        this.e.e(v10);
                                                    }
                                                    catch (RuntimeException v11) {
                                                        throw ZkmStringPool.a("r", (Object)v11, (long)-7203743889563258589L, (long)var2_3);
                                                    }
                                                }
                                                try {
                                                    v12 = this.f.a(new Object[0]);
                                                }
                                                catch (RuntimeException v13) {
                                                    throw ZkmStringPool.a("r", (Object)v13, (long)-7203743889563258589L, (long)var2_3);
                                                }
                                                try {
                                                    if (v12) {
                                                        v14 = new Object[1];
                                                        v14[0] = var7_5;
                                                        this.f.e(v14);
                                                    }
                                                }
                                                catch (RuntimeException v15) {
                                                    throw ZkmStringPool.a("r", (Object)v15, (long)-7203743889563258589L, (long)var2_3);
                                                }
                                                var14_9 = this.h.a.getTextureView();
                                                try {
                                                    v16 = TextComponent3.a(new Object[0]);
                                                }
                                                catch (RuntimeException v17) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v17, (long)-7203743889563258589L, (long)var2_3);
                                                    }
                                                    catch (RuntimeException v18) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v18, (long)-7203743889563258589L, (long)var2_3);
                                                        }
                                                        catch (RuntimeException v19) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v19, (long)-7203743889563258589L, (long)var2_3);
                                                            }
                                                            catch (RuntimeException v20) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v20, (long)-7203743889563258589L, (long)var2_3);
                                                                }
                                                                catch (RuntimeException v21) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v21, (long)-7203743889563258589L, (long)var2_3);
                                                                    }
                                                                    catch (RuntimeException v22) {
                                                                        throw ZkmStringPool.a("r", (Object)v22, (long)-7203743889563258589L, (long)var2_3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (!v16) break block99;
                                                    if (this.e.b(new Object[0]) > 0) break block100;
                                                }
                                                if (this.f.b(new Object[0]) <= 0) break block99;
                                            }
                                            v23 = new Object[4];
                                            v23[3] = var14_9;
                                            v23[2] = null;
                                            v23[1] = var11_7;
                                            v23[0] = TextComponent3.a(new Object[0]).getColorTextureView();
                                            this.q(v23);
                                            this.k = false;
                                            this.n = 1.0;
                                            ClientComponent63.a = false;
                                            return;
                                        }
                                        try {
                                            try {
                                                if (!AddonComponent1.a(new Object[0])) break block101;
                                            }
                                            catch (RuntimeException v24) {
                                                throw ZkmStringPool.a("r", (Object)v24, (long)-7203743889563258589L, (long)var2_3);
                                            }
                                            v25 = this.e.b(new Object[0]);
                                        }
                                        catch (RuntimeException v26) {
                                            throw ZkmStringPool.a("r", (Object)v26, (long)-7203743889563258589L, (long)var2_3);
                                        }
                                        try {
                                            try {
                                                if (v25 > 0) break block102;
                                            }
                                            catch (RuntimeException v27) {
                                                throw ZkmStringPool.a("r", (Object)v27, (long)-7203743889563258589L, (long)var2_3);
                                            }
                                        }
                                        catch (RuntimeException v28) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v28, (long)-7203743889563258589L, (long)var2_3);
                                            }
                                            catch (RuntimeException v29) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v29, (long)-7203743889563258589L, (long)var2_3);
                                                }
                                                catch (RuntimeException v30) {
                                                    throw ZkmStringPool.a("r", (Object)v30, (long)-7203743889563258589L, (long)var2_3);
                                                }
                                            }
                                        }
                                        {
                                            if (this.f.b(new Object[0]) <= 0) break block101;
                                        }
                                    }
                                    v31 = new Object[4];
                                    v31[3] = var14_9;
                                    v31[2] = null;
                                    v31[1] = var11_7;
                                    v31[0] = AddonComponent1.a(new Object[0]).getColorTextureView();
                                    this.q(v31);
                                    this.k = false;
                                    this.n = 1.0;
                                    ClientComponent63.a = false;
                                    return;
                                }
                                try {
                                    if (TtfGuiHelper.a(new Object[0]) != GuihudMode.HUD) break block103;
                                    v32 /* !! */  = HUD.x.P.a(new Object[0]);
                                    break block104;
                                }
                                catch (RuntimeException v33) {
                                    throw ZkmStringPool.a("r", (Object)v33, (long)-7203743889563258589L, (long)var2_3);
                                }
                            }
                            try {
                                v34 = Nametags.z;
                            }
                            catch (RuntimeException v35) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v35, (long)-7203743889563258589L, (long)var2_3);
                                }
                                catch (RuntimeException v36) {
                                    throw ZkmStringPool.a("r", (Object)v36, (long)-7203743889563258589L, (long)var2_3);
                                }
                            }
                            {
                                if (!v34) break block105;
                            }
                            v32 /* !! */  = (int)ZkmStringPool.a("r", (Object)new Object[0], (long)-7061656504371984533L, (long)var2_3);
                            break block104;
                        }
                        try {
                            try {
                                if (!ClientComponent145.h) break block106;
                            }
                            catch (RuntimeException v37) {
                                throw ZkmStringPool.a("r", (Object)v37, (long)-7203743889563258589L, (long)var2_3);
                            }
                            v32 /* !! */  = ClientComponent145.a(new Object[0]);
                            break block104;
                        }
                        catch (RuntimeException v38) {
                            throw ZkmStringPool.a("r", (Object)v38, (long)-7203743889563258589L, (long)var2_3);
                        }
                    }
                    v32 /* !! */  = 0;
                }
                var15_10 = v32 /* !! */ ;
                try {
                    v39 = var15_10;
                }
                catch (RuntimeException v40) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v40, (long)-7203743889563258589L, (long)var2_3);
                    }
                    catch (RuntimeException v41) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v41, (long)-7203743889563258589L, (long)var2_3);
                        }
                        catch (RuntimeException v42) {
                            throw ZkmStringPool.a("r", (Object)v42, (long)-7203743889563258589L, (long)var2_3);
                        }
                    }
                }
                {
                    if (v39 <= 0) ** GOTO lbl229
                    v43 = this.m;
                }
                try {
                    if (!v43) {
                    }
                    ** GOTO lbl229
                }
                catch (RuntimeException v44) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v44, (long)-7203743889563258589L, (long)var2_3);
                    }
                    catch (RuntimeException v45) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v45, (long)-7203743889563258589L, (long)var2_3);
                        }
                        catch (RuntimeException v46) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v46, (long)-7203743889563258589L, (long)var2_3);
                            }
                            catch (RuntimeException v47) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v47, (long)-7203743889563258589L, (long)var2_3);
                                }
                                catch (RuntimeException v48) {
                                    throw ZkmStringPool.a("r", (Object)v48, (long)-7203743889563258589L, (long)var2_3);
                                }
                            }
                        }
                    }
                }
                {
                    if (this.e.b(new Object[0]) > 0) break block107;
                }
                if (this.f.b(new Object[0]) <= 0) ** GOTO lbl229
            }
            try {
                v49 = new Object[3];
                v49[2] = var15_10;
                v49[1] = var14_9;
                v49[0] = var9_6;
                this.p(v49);
                break block108;
lbl229:
                // 3 sources

                v50 = this;
            }
            catch (RuntimeException v51) {
                throw ZkmStringPool.a("r", (Object)v51, (long)-7203743889563258589L, (long)var2_3);
            }
            v52 = new Object[4];
            v52[3] = var14_9;
            v52[2] = TextComponent2.l.gameRenderer.mainRenderTarget().getDepthTextureView();
            v52[1] = var11_7;
            v52[0] = TextComponent2.l.gameRenderer.mainRenderTarget().getColorTextureView();
            v50.q(v52);
        }
        this.k = false;
        this.n = 1.0;
        ClientComponent63.a = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] var1_1) {
        block31: {
            block33: {
                block30: {
                    block32: {
                        block29: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (GpuTextureView)var1_1[1];
                            var5_4 = (Integer)var1_1[2];
                            v0 = var2_2 = TextComponent2.r ^ var2_2;
                            var6_5 = v0 ^ 49609110018978L;
                            var8_6 = v0 ^ 105693587008419L;
                            var10_7 = v0 ^ 17255101125546L;
                            var12_8 = v0 ^ 1806075458458L;
                            var14_9 = v0 ^ 7182449198671L;
                            var16_10 = v0 ^ 12908028566295L;
                            var18_11 = v0 ^ 125845314458931L;
                            var20_12 = v0 ^ 26024826018167L;
                            var22_13 = v0 ^ 8955822959165L;
                            var24_14 = ZkmStringPool.a("r", (long)8725065052900683293L, (long)var2_2);
                            try {
                                v1 = Nametags.z;
                            }
                            catch (RuntimeException v2) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)8851944381307951100L, (long)var2_2);
                                }
                                catch (RuntimeException v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)8851944381307951100L, (long)var2_2);
                                }
                            }
                            {
                                if (!v1) break block29;
                            }
                            v4 /* !! */  = ZkmStringPool.a("r", (Object)new Object[0], (long)8760899999460374114L, (long)var2_2);
                            break block32;
                        }
                        try {
                            v4 /* !! */  = ClientComponent145.h != false ? ClientComponent145.a(new Object[0]) : (KeepAddMode)HUD.x.Q.a();
                        }
                        catch (RuntimeException v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)8851944381307951100L, (long)var2_2);
                        }
                    }
                    var25_15 /* !! */  = v4 /* !! */ ;
                    try {
                        v6 = Nametags.z;
                    }
                    catch (RuntimeException v7) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v7, (long)8851944381307951100L, (long)var2_2);
                        }
                        catch (RuntimeException v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)8851944381307951100L, (long)var2_2);
                        }
                    }
                    {
                        if (!v6) break block30;
                    }
                    v9 = ZkmStringPool.a("r", (Object)new Object[0], (long)8704528361507332966L, (long)var2_2);
                    break block33;
                }
                try {
                    v9 = ClientComponent145.h != false ? (Object)ClientComponent145.a(new Object[0]) : (Object)HUD.x.R.a(new Object[0]).floatValue();
                }
                catch (RuntimeException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)8851944381307951100L, (long)var2_2);
                }
            }
            var26_16 /* !! */  = v9;
            v11 = new Object[2];
            v11[1] = var5_4;
            v11[0] = var12_8;
            TextComponent2.r(v11);
            v12 = new Object[1];
            v12[0] = var18_11;
            var27_17 = TextComponent2.b.a(v12);
            try {
                RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderWithBloom$0(), ()Ljava/lang/String;)(), var27_17, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
                v13 = new Object[4];
                v13[3] = var4_3;
                v13[2] = null;
                v13[1] = var16_10;
                v13[0] = var27_17;
                this.q(v13);
                v14 /* !! */  = var25_15 /* !! */ ;
                v15 = KeepAddMode.Keep;
            }
            catch (RuntimeException v16) {
                try {
                    throw ZkmStringPool.a("r", (Object)v16, (long)8851944381307951100L, (long)var2_2);
                }
                catch (RuntimeException v17) {
                    throw ZkmStringPool.a("r", (Object)v17, (long)8851944381307951100L, (long)var2_2);
                }
            }
            {
                if (v14 /* !! */  != v15) break block31;
            }
            v18 = new Object[1];
            v18[0] = var14_9;
            TextComponent2.s(v18);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$renderWithBloom$1(), ()Ljava/lang/String;)(), TextComponent2.c, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            v19 = new Object[4];
            v19[3] = var4_3;
            v19[2] = null;
            v19[1] = var16_10;
            v19[0] = TextComponent2.c;
            this.q(v19);
        }
        try {
            if (var25_15 /* !! */  != KeepAddMode.Off) {
                v20 = new Object[4];
                v20[3] = var4_3;
                v20[2] = TextComponent2.l.gameRenderer.mainRenderTarget().getDepthTextureView();
                v20[1] = var16_10;
                v20[0] = TextComponent2.l.gameRenderer.mainRenderTarget().getColorTextureView();
                this.q(v20);
            }
        }
        catch (RuntimeException v21) {
            throw ZkmStringPool.a("r", (Object)v21, (long)8851944381307951100L, (long)var2_2);
        }
        v22 = new Object[4];
        v22[3] = var6_5;
        v22[2] = false;
        v22[1] = Float.valueOf(1.0f);
        v22[0] = var5_4;
        TextComponent2.b.a(v22);
        v23 = new Object[1];
        v23[0] = var10_7;
        TextComponent2.b.d(v23);
        v24 = new Object[1];
        v24[0] = var18_11;
        var28_18 = TextComponent2.b.a(v24);
        var29_19 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent2.l.getWindow().getWidth(), TextComponent2.l.getWindow().getHeight()));
        var30_20 = UMaskRenderHelper.k.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl7((float)var26_16 /* !! */ ));
        try {
            try {
                if (var25_15 /* !! */  == KeepAddMode.Keep) {
                }
                ** GOTO lbl165
            }
            catch (RuntimeException v25) {
                throw ZkmStringPool.a("r", (Object)v25, (long)8851944381307951100L, (long)var2_2);
            }
            v26 = new Object[4];
            v26[3] = var20_12;
            v26[2] = ClientHelper5.a;
            v26[1] = EspPipelineHelper.L;
            v26[0] = TextComponent2.l.gameRenderer.mainRenderTarget();
            v27 = new Object[4];
            v27[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v27[2] = var22_13;
            v27[1] = var28_18;
            v27[0] = "u_Texture";
            v28 = new Object[4];
            v28[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            v28[2] = var22_13;
            v28[1] = TextComponent2.c;
            v28[0] = "u_Mask";
            v29 = new Object[2];
            v29[1] = var29_19;
            v29[0] = "SizeUBO";
            v30 = new Object[2];
            v30[1] = var30_20;
            v30[0] = "BloomUBO";
            v31 = new Object[1];
            v31[0] = var8_6;
            ClientComponent77.d(v26).f(v27).f(v28).e(v29).e(v30).a(v31);
        }
        catch (RuntimeException v32) {
            throw ZkmStringPool.a("r", (Object)v32, (long)8851944381307951100L, (long)var2_2);
        }
        try {
            return;
lbl165:
            // 1 sources

            v33 = new Object[4];
            v33[3] = var20_12;
            v33[2] = ClientHelper5.a;
            v33[1] = EspPipelineHelper.K;
            v33[0] = TextComponent2.l.gameRenderer.mainRenderTarget();
            v34 = new Object[4];
            v34[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v34[2] = var22_13;
            v34[1] = var28_18;
            v34[0] = "u_Texture";
            v35 = new Object[2];
            v35[1] = var29_19;
            v35[0] = "SizeUBO";
            v36 = new Object[2];
            v36[1] = var30_20;
            v36[0] = "BloomUBO";
            v37 = new Object[1];
            v37[0] = var8_6;
            ClientComponent77.d(v33).f(v34).e(v35).e(v36).a(v37);
            return;
        }
        catch (RuntimeException v38) {
            throw ZkmStringPool.a("r", (Object)v38, (long)8851944381307951100L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        int n;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        GpuTextureView gpuTextureView;
        GpuTextureView gpuTextureView2;
        long l6;
        GpuTextureView gpuTextureView3;
        block7: {
            block8: {
                gpuTextureView3 = (GpuTextureView)objectArray[0];
                l6 = (Long)objectArray[1];
                gpuTextureView2 = (GpuTextureView)objectArray[2];
                gpuTextureView = (GpuTextureView)objectArray[3];
                long l7 = l6 = r ^ l6;
                l5 = l7 ^ 0x39C6DB750F36L;
                l4 = l7 ^ 0xC8982FF0039L;
                l3 = l7 ^ 0x665856D80FEEL;
                l2 = l7 ^ 0x66AF1DAFECD5L;
                l = l7 ^ 0x51C35F650EA8L;
                CallSite callSite = ZkmStringPool.a("r", (long)2125964652269636232L, (long)l6);
                try {
                    n = this.e.b(new Object[0]);
                    if (callSite == null) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2183460104611853161L, (long)l6);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2183460104611853161L, (long)l6);
                    }
                }
                {
                    if (n <= 0) break block8;
                }
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = this.e;
                objectArray2[3] = EspPipelineHelper.o;
                objectArray2[2] = gpuTextureView2;
                objectArray2[1] = l2;
                objectArray2[0] = gpuTextureView3;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = this.h.a.getSampler();
                objectArray3[2] = l;
                objectArray3[1] = gpuTextureView;
                objectArray3[0] = "u_Texture";
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                ClientComponent77.c(objectArray2).f(objectArray3).a(objectArray4);
            }
            n = this.f.b(new Object[0]);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = this.f;
            objectArray5[3] = EspPipelineHelper.p;
            objectArray5[2] = gpuTextureView2;
            objectArray5[1] = l2;
            objectArray5[0] = gpuTextureView3;
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = this.h.a.getSampler();
            objectArray6[2] = l;
            objectArray6[1] = gpuTextureView;
            objectArray6[0] = "u_FontTexture";
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l4;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l3;
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = ClientComponent70.a(objectArray8);
            objectArray9[2] = l;
            objectArray9[1] = ClientComponent70.a(objectArray7);
            objectArray9[0] = "u_Texture";
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l5;
            ClientComponent77.c(objectArray5).f(objectArray6).f(objectArray9).a(objectArray10);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2183460104611853161L, (long)l6);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void r(Object[] objectArray) {
        long l;
        int n;
        block15: {
            int n2;
            long l2 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l3 = l2 = r ^ l2;
            l = l3 ^ 0x4B83EA972802L;
            long l4 = l3 ^ 0x1FEADA202785L;
            CallSite callSite = ZkmStringPool.a("r", (long)8434674271948169733L, (long)l2);
            try {
                n2 = n;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8556909095635459044L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8556909095635459044L, (long)l2);
                }
            }
            {
                if (n2 == d) return;
            }
            d = n;
            try {
                if (n <= 0) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8556909095635459044L, (long)l2);
                }
                catch (RuntimeException runtimeException3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)8556909095635459044L, (long)l2);
                    }
                    catch (RuntimeException runtimeException4) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)8556909095635459044L, (long)l2);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)8556909095635459044L, (long)l2);
                        }
                    }
                }
            }
            {
                if (b != null) break block15;
            }
            b = new UMaskRenderHelper(n, 1.0f, l4, false);
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n;
        b.j(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void s(Object[] objectArray) {
        block27: {
            GpuTextureView gpuTextureView;
            block25: {
                int n;
                int n2;
                block26: {
                    CallSite callSite;
                    long l;
                    block23: {
                        block24: {
                            l = (Long)objectArray[0];
                            l = r ^ l;
                            n2 = TextComponent2.l.getWindow().getWidth();
                            n = TextComponent2.l.getWindow().getHeight();
                            callSite = ZkmStringPool.a("r", (long)4672762392398125008L, (long)l);
                            try {
                                gpuTextureView = c;
                                if (callSite == null) break block23;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4833831694077275697L, (long)l);
                                }
                                catch (RuntimeException runtimeException2) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4833831694077275697L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4833831694077275697L, (long)l);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4833831694077275697L, (long)l);
                                            }
                                            catch (RuntimeException runtimeException5) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException5, (long)4833831694077275697L, (long)l);
                                                }
                                                catch (RuntimeException runtimeException6) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)4833831694077275697L, (long)l);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (gpuTextureView == null) break block24;
                                if (c.getWidth(0) != n2) break block24;
                            }
                            if (c.getHeight(0) == n) break block27;
                        }
                        gpuTextureView = c;
                    }
                    try {
                        if (callSite == null) break block25;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4833831694077275697L, (long)l);
                        }
                        catch (RuntimeException runtimeException7) {
                            throw ZkmStringPool.a("r", (Object)runtimeException7, (long)4833831694077275697L, (long)l);
                        }
                    }
                    {
                        if (gpuTextureView == null) break block26;
                    }
                    c.close();
                }
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Text Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n2, n, 1, 1));
            }
            c = gpuTextureView;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void t(Object[] objectArray) {
        block10: {
            GpuTextureView gpuTextureView;
            block9: {
                CallSite callSite;
                long l;
                int n;
                int n2;
                block8: {
                    UMaskRenderHelper uMaskRenderHelper;
                    long l2;
                    block7: {
                        n2 = (Integer)objectArray[0];
                        n = (Integer)objectArray[1];
                        l = (Long)objectArray[2];
                        l2 = (l = r ^ l) ^ 0x54FDB914ADA3L;
                        callSite = ZkmStringPool.a("r", (long)-2729777045161620203L, (long)l);
                        try {
                            uMaskRenderHelper = b;
                            if (callSite == null) break block7;
                            if (uMaskRenderHelper == null) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2751656704640699148L, (long)l);
                        }
                        uMaskRenderHelper = b;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = n;
                    objectArray2[0] = n2;
                    uMaskRenderHelper.i(objectArray2);
                }
                try {
                    gpuTextureView = c;
                    if (callSite == null) break block9;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2751656704640699148L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2751656704640699148L, (long)l);
                    }
                }
                {
                    if (gpuTextureView == null) break block10;
                }
                c.close();
                gpuTextureView = RenderSystem.getDevice().createTextureView(RenderSystem.getDevice().createTexture("Boze Text Bloom Mask", 15, GpuFormat.RGBA8_UNORM, n2, n, 1, 1));
            }
            c = gpuTextureView;
        }
    }

    private static byte[] a(Object[] objectArray) {
        InputStream inputStream = (InputStream)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)6258823735254434259L, (long)l);
        try {
            ByteArrayOutputStream byteArrayOutputStream;
            block6: {
                int n;
                byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] byArray = new byte[256];
                while ((n = inputStream.read(byArray)) > 0) {
                    try {
                        byteArrayOutputStream.write(byArray, 0, n);
                        if (callSite != null) {
                            continue;
                        }
                        break block6;
                    }
                    catch (IOException iOException) {
                        throw ZkmStringPool.a("r", (Object)iOException, (long)6131101090020472882L, (long)l);
                    }
                }
                inputStream.close();
            }
            return byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            Bootstrap.a.error("Failed to read bytes from input stream for font");
            return new byte[0];
        }
    }

    public void u(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        float f2 = ((Float)objectArray[6]).floatValue();
        float f3 = ((Float)objectArray[7]).floatValue();
        float f4 = ((Float)objectArray[8]).floatValue();
        float f5 = ((Float)objectArray[9]).floatValue();
        double d3 = (Double)objectArray[10];
        long l2 = (l = r ^ l) ^ 0x2327AB7B5D24L;
        Object[] objectArray2 = new Object[10];
        objectArray2[9] = d3;
        objectArray2[8] = Float.valueOf(f4);
        objectArray2[7] = Float.valueOf(f3 * f5);
        objectArray2[6] = l2;
        objectArray2[5] = Float.valueOf(f2 * f5);
        objectArray2[4] = Float.valueOf(f * f5);
        objectArray2[3] = d2;
        objectArray2[2] = d;
        objectArray2[1] = string;
        objectArray2[0] = clientComponent63;
        this.h.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)8795508758767463687L, (long)l);
        while (n + 1 < string.length()) {
            block11: {
                char c;
                try {
                    try {
                        c = string.charAt(n);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)8773619478091666662L, (long)l);
                    }
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)8773619478091666662L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8773619478091666662L, (long)l);
                    }
                }
                {
                    if (c != '\u00a7') break block11;
                }
                try {
                    if ("0123456789abcdefklmnor".indexOf(Character.toLowerCase(string.charAt(n + 1))) >= 0) {
                        return true;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8773619478091666662L, (long)l);
                }
            }
            ++n;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean b(Object[] var0) {
        var1_1 = (Long)var0[0];
        var3_2 = (String)var0[1];
        var1_1 = TextComponent2.r ^ var1_1;
        var5_3 = 0;
        var4_4 = ZkmStringPool.a("r", (long)-550604512842387629L, (long)var1_1);
        while (var5_3 < var3_2.length()) {
            var6_5 = var3_2.charAt(var5_3);
            try {
                try {
                    v0 = var6_5;
                }
                catch (RuntimeException v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-318039308042987854L, (long)var1_1);
                }
            }
            catch (RuntimeException v2) {
                try {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-318039308042987854L, (long)var1_1);
                }
                catch (RuntimeException v3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-318039308042987854L, (long)var1_1);
                    }
                    catch (RuntimeException v4) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-318039308042987854L, (long)var1_1);
                        }
                        catch (RuntimeException v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)-318039308042987854L, (long)var1_1);
                        }
                    }
                }
            }
            {
                if (v0 < ' ') return true;
                ** if (var6_5 <= '~') goto lbl29
            }
lbl28:
            // 1 sources

            return true;
lbl29:
            // 1 sources

            ++var5_3;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] objectArray) {
        block6: {
            block5: {
                TextComponent2 textComponent2;
                long l = (Long)objectArray[0];
                long l2 = (l = r ^ l) ^ 0x1E26918785EAL;
                CallSite callSite = ZkmStringPool.a("r", (long)1293815145532524284L, (long)l);
                try {
                    textComponent2 = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)1313163190154919709L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)1313163190154919709L, (long)l);
                    }
                }
                {
                    if (textComponent2.j) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = 1.0;
                this.i.k(objectArray2);
                textComponent2 = this;
            }
            textComponent2.j = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double k(Object[] objectArray) {
        double d;
        double d2;
        block12: {
            double d3;
            double d4;
            block13: {
                IntState4 intState4;
                CallSite callSite;
                long l;
                block14: {
                    TextComponent2 textComponent2;
                    block10: {
                        block11: {
                            l = (Long)objectArray[0];
                            l = r ^ l;
                            callSite = ZkmStringPool.a("r", (long)-2665584323084071927L, (long)l);
                            try {
                                textComponent2 = this;
                                if (callSite == null) break block10;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2824823640740547096L, (long)l);
                                }
                                catch (RuntimeException runtimeException2) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2824823640740547096L, (long)l);
                                }
                            }
                            {
                                if (!textComponent2.k) break block11;
                            }
                            intState4 = this.h;
                            break block14;
                        }
                        textComponent2 = this;
                    }
                    intState4 = textComponent2.g[0];
                }
                IntState4 intState42 = intState4;
                d4 = intState42.b(new Object[0]) * this.n;
                long cfr_ignored_0 = 0x8B51CB7289F9DEL ^ l;
                Objects.requireNonNull(TextComponent2.l.font);
                d3 = (double)(9 + 1) * 1.7;
                try {
                    d2 = d3;
                    d = 0.0;
                    if (callSite == null) break block12;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2824823640740547096L, (long)l);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-2824823640740547096L, (long)l);
                    }
                }
                {
                    if (!(d2 <= d)) break block13;
                }
                return 1.0;
            }
            d2 = d4;
            d = d3;
        }
        double d5 = d2 / d;
        return d5;
    }

    private static /* synthetic */ String lambda$renderWithBloom$1() {
        return "Boze Text Bloom Mask Clear";
    }

    private static /* synthetic */ String lambda$renderWithBloom$0() {
        return "Boze Text Bloom Clear";
    }

    static {
        r = 90551025500034L;
        long l = r ^ 0x90BE558F265L;
        v = new HashMap(13);
        ZkmStringPool.a("r", (Object)"baQM4", (long)-8455946571268173431L, (long)l);
        a = false;
        b = null;
        c = null;
        d = 0;
    }

    public static void b(String string) {
        q = string;
    }

    public static String b() {
        return q;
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

