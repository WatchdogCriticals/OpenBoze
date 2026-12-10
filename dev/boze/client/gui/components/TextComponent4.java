/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.client.gui.Font$GlyphVisitor
 *  net.minecraft.client.gui.Font$PreparedText
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Vector4f
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.enums.KeepAddMode;
import dev.boze.client.enums.ModColorMode;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent74;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.components.TextComponent2;
import dev.boze.client.gui.components.TextComponent3;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.instances.impl.GlyphVisitorImpl;
import dev.boze.client.renderer.DynamicUniformImpl7;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.systems.modules.client.Fonts;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.StringState8;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextComponent4
implements ClientAccessor23,
MinecraftAccessor {
    public static final TextComponent4 a;
    private final ClientComponent63 b = new ClientComponent63(EspPipelineHelper.q);
    public static RenderTarget c;
    public static boolean d;
    public static RenderTarget e;
    public static boolean f;
    private static UMaskRenderHelper g;
    private static int h;
    private final ClientComponent74 i = new ClientComponent74("Boze text", 2048);
    private final ClientComponent74 j = new ClientComponent74("Boze gradient text", 2048);
    private final Matrix4f k = new Matrix4f();
    private double m = 1.7;
    private double n = 1.0;
    private boolean o;
    private double p = 1.0;
    private boolean q = false;
    private final List r = new LinkedList();
    private final List s = new LinkedList();
    private static final long u;
    private static final Map x;

    public static void p(Object[] objectArray) {
        TextComponent4.a.i.b(new Object[0]);
        TextComponent4.a.j.b(new Object[0]);
    }

    @Override
    public void h(Object[] objectArray) {
        double d = (Double)objectArray[0];
    }

    @Override
    public double d(Object[] objectArray) {
        int n;
        int n2;
        block10: {
            block11: {
                CallSite callSite;
                long l;
                block8: {
                    String string;
                    boolean bl;
                    block9: {
                        int n3;
                        String string2;
                        block7: {
                            boolean bl2;
                            block6: {
                                string2 = (String)objectArray[0];
                                l = (Long)objectArray[1];
                                n3 = (Integer)objectArray[2];
                                bl = (Boolean)objectArray[3];
                                callSite = ZkmStringPool.a("r", (long)-8300733133639771195L, (long)l);
                                try {
                                    bl2 = TextComponent2.a;
                                    if (callSite == null) break block6;
                                    if (!bl2) break block7;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8316427551725076810L, (long)l);
                                }
                                bl2 = true;
                            }
                            bl = bl2;
                        }
                        string = string2;
                        try {
                            n2 = n3;
                            n = string.length();
                            if (callSite == null) break block8;
                            if (n2 == n) break block9;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8316427551725076810L, (long)l);
                        }
                        string = string.substring(0, n3);
                    }
                    n2 = TextComponent4.l.font.width(string);
                    n = bl ? 1 : 0;
                }
                try {
                    if (callSite == null) break block10;
                    if (n == 0) break block11;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8316427551725076810L, (long)l);
                }
                n = 1;
                break block10;
            }
            n = 0;
        }
        return (double)(n2 + n) * this.m * this.n;
    }

    @Override
    public double g(Object[] objectArray) {
        int n;
        int n2;
        block2: {
            block3: {
                int n3 = ((Boolean)objectArray[0]).booleanValue();
                long l = (Long)objectArray[1];
                CallSite callSite = ZkmStringPool.a("r", (long)-3602439018742785783L, (long)l);
                Objects.requireNonNull(TextComponent4.l.font);
                CallSite callSite2 = callSite;
                try {
                    n2 = 9;
                    n = n3;
                    if (callSite2 == null) break block2;
                    if (n == 0) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3577455930685129606L, (long)l);
                }
                n = 2;
                break block2;
            }
            n = 1;
        }
        return (double)(n2 + n) * this.m * this.n;
    }

    @Override
    public double i(Object[] objectArray) {
        double d;
        boolean bl;
        double d2;
        long l;
        long l2;
        block24: {
            boolean bl2;
            block25: {
                CallSite callSite;
                boolean bl3;
                block26: {
                    int n;
                    double d3;
                    double d4;
                    double d5;
                    String string;
                    block21: {
                        long l3;
                        StringState9 stringState9;
                        block22: {
                            int n2;
                            block23: {
                                int n3;
                                long l4;
                                block19: {
                                    block20: {
                                        l2 = (Long)objectArray[0];
                                        string = (String)objectArray[1];
                                        d5 = (Double)objectArray[2];
                                        d4 = (Double)objectArray[3];
                                        stringState9 = (StringState9)objectArray[4];
                                        bl3 = (Boolean)objectArray[5];
                                        long l5 = l2;
                                        l3 = l5 ^ 0x21A145DE300EL;
                                        l = l5 ^ 0x74753F265CC0L;
                                        l4 = l5 ^ 0x21A145DE300EL;
                                        long l6 = l5 ^ 0x2361E422AD84L;
                                        bl2 = this.o;
                                        callSite = ZkmStringPool.a("r", (long)-8577408553211781122L, (long)l2);
                                        try {
                                            if (!bl2) {
                                                Object[] objectArray2 = new Object[1];
                                                objectArray2[0] = l6;
                                                this.l(objectArray2);
                                            }
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                                        }
                                        d3 = this.m * this.n;
                                        d5 += 0.5 * d3;
                                        d4 += 0.5 * d3;
                                        try {
                                            n3 = TextComponent2.a;
                                            if (callSite == null) break block19;
                                            if (n3 == 0) break block20;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                                        }
                                        bl3 = true;
                                    }
                                    n3 = TextComponent4.l.font.width(string);
                                }
                                d2 = n3;
                                ClientComponent79 clientComponent79 = stringState9.b;
                                try {
                                    n = clientComponent79 instanceof LYr4ZbCryptoHelper;
                                    if (callSite == null) break block21;
                                    if (n == 0) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                                }
                                LYr4ZbCryptoHelper lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l4;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l4;
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l4;
                                n2 = (int)(lYr4ZbCryptoHelper.a(objectArray3).a(new Object[0]) * 255.0f) << 16 | (int)(lYr4ZbCryptoHelper.a(objectArray4).b(new Object[0]) * 255.0f) << 8 | (int)(lYr4ZbCryptoHelper.a(objectArray5).c(new Object[0]) * 255.0f) | (int)(stringState9.c * 255.0f) << 24;
                                try {
                                    try {
                                        if (c != null) break block23;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                                    }
                                    c = new TextureTarget("Boze Vanilla Text Gradient", TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                                }
                            }
                            this.r.add(new StringState8(string, d5 / d3, d4 / d3 + 1.0, n2, bl3, this.m, this.n));
                            break block26;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l3;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l3;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l3;
                        n = (int)(stringState9.b.a(objectArray6).a(new Object[0]) * 255.0f) << 16 | (int)(stringState9.b.a(objectArray7).b(new Object[0]) * 255.0f) << 8 | (int)(stringState9.b.a(objectArray8).c(new Object[0]) * 255.0f) | (int)(stringState9.c * 255.0f) << 24;
                    }
                    int n4 = n;
                    this.s.add(new StringState8(string, d5 / d3, d4 / d3 + 1.0, n4, bl3, this.m, this.n));
                }
                try {
                    bl = bl3;
                    if (callSite == null) break block24;
                    if (!bl) break block25;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
                }
                d2 += 1.0;
            }
            bl = bl2;
        }
        try {
            if (!bl) {
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l;
                this.n(objectArray9);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
        }
        try {
            d = d2;
            if (ZkmStringPool.a("r", (long)-8636124577992977490L, (long)l2) != false) {
                ZkmStringPool.a("r", (Object)"q8EWec", (long)-8402532403397472181L, (long)l2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8598165157461640563L, (long)l2);
        }
        return d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void i(Object[] objectArray) {
        boolean bl;
        long l;
        boolean bl2;
        long l2;
        block10: {
            double d;
            block11: {
                l2 = (Long)objectArray[0];
                d = (Double)objectArray[1];
                bl2 = (Boolean)objectArray[2];
                ((Boolean)objectArray[3]).booleanValue();
                l = l2 ^ 0x736B0F205BACL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2687625365690888773L, (long)l2);
                try {
                    bl = this.o;
                    if (callSite == null) break block10;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2672779735920285496L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2672779735920285496L, (long)l2);
                    }
                }
                if (!bl) break block11;
                throw new RuntimeException("Tried to start building font while already building");
            }
            try {
                ClientComponent63.a = false;
                this.m = d * 1.7;
                this.n = 1.0;
                this.o = true;
                bl = bl2;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2672779735920285496L, (long)l2);
            }
        }
        try {
            if (!bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                this.b.d(objectArray2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2672779735920285496L, (long)l2);
        }
        this.q = bl2;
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

    private void q(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = u ^ l;
        try {
            if (c == null) {
                c = new TextureTarget("Boze Vanilla Text Gradient", TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight(), true, GpuFormat.RGBA8_UNORM);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)349881794960307963L, (long)l);
        }
    }

    private void r(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        RenderTarget renderTarget = (RenderTarget)objectArray[3];
        long l2 = l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ u;
        long l3 = l2 ^ 0x133600A48B8EL;
        long l4 = l2 ^ 0x4EA315FCC0F7L;
        long l5 = l2 ^ 0x2679592E8481L;
        long l6 = l2 ^ 0x4CA88D098B56L;
        long l7 = l2 ^ 0x64BDD493795AL;
        long l8 = l2 ^ 0x7B3384B48A10L;
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze Vanilla Text Clear Pass", c.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), c.getDepthTextureView(), OptionalDouble.of(0.0)).close();
        d = true;
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        matrix4fStack.pushMatrix();
        matrix4fStack.scale((float)this.m, (float)this.m, 1.0f);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        this.j.a(objectArray2);
        matrix4fStack.popMatrix();
        d = false;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l7;
        objectArray3[2] = ClientHelper5.a;
        objectArray3[1] = EspPipelineHelper.B;
        objectArray3[0] = renderTarget;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight()));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray5[2] = l8;
        objectArray5[1] = c.getColorTextureView();
        objectArray5[0] = "u_Texture";
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l5;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l6;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = ClientComponent70.a(objectArray7);
        objectArray8[2] = l8;
        objectArray8[1] = ClientComponent70.a(objectArray6);
        objectArray8[0] = "u_Gradient";
        ClientComponent77 clientComponent77 = ClientComponent77.d(objectArray3).e(objectArray4).f(objectArray5).f(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l3;
        clientComponent77.a(objectArray9);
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
        block176: {
            block175: {
                block174: {
                    block172: {
                        block173: {
                            block171: {
                                block170: {
                                    block169: {
                                        block166: {
                                            block162: {
                                                block161: {
                                                    block160: {
                                                        block159: {
                                                            block158: {
                                                                block177: {
                                                                    block157: {
                                                                        block154: {
                                                                            block156: {
                                                                                block155: {
                                                                                    block153: {
                                                                                        block152: {
                                                                                            block151: {
                                                                                                block150: {
                                                                                                    var2_2 = (GuiGraphicsExtractor)var1_1[0];
                                                                                                    var3_3 = (Long)var1_1[1];
                                                                                                    v0 = var3_3;
                                                                                                    v1 = v0 ^ 110595866707373L;
                                                                                                    var5_4 = (int)(v1 >>> 48);
                                                                                                    var6_5 = (int)(v1 << 16 >>> 32);
                                                                                                    var7_6 = (int)(v1 << 48 >>> 48);
                                                                                                    var8_7 = v0 ^ 62001258498106L;
                                                                                                    v2 = v0 ^ 128133870821566L;
                                                                                                    var10_8 = (int)(v2 >>> 56);
                                                                                                    var11_9 = v2 << 8 >>> 8;
                                                                                                    var13_10 = v0 ^ 35279988926258L;
                                                                                                    var15_11 = v0 ^ 25022052280954L;
                                                                                                    var17_12 = v0 ^ 132144252700165L;
                                                                                                    var19_13 = v0 ^ 134512265975829L;
                                                                                                    var21_14 = ZkmStringPool.a("r", (long)-6932467084244743998L, (long)var3_3);
                                                                                                    try {
                                                                                                        v3 = this.o;
                                                                                                    }
                                                                                                    catch (RuntimeException v4) {
                                                                                                        try {
                                                                                                            throw ZkmStringPool.a("r", (Object)v4, (long)-6948720045913494095L, (long)var3_3);
                                                                                                        }
                                                                                                        catch (RuntimeException v5) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v5, (long)-6948720045913494095L, (long)var3_3);
                                                                                                        }
                                                                                                    }
                                                                                                    {
                                                                                                        if (v3) break block150;
                                                                                                        throw new RuntimeException("Tried to end text rendering without starting it first");
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (this.q) break block151;
                                                                                                    }
                                                                                                    catch (RuntimeException v6) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v6, (long)-6948720045913494095L, (long)var3_3);
                                                                                                    }
                                                                                                    v7 = new Object[1];
                                                                                                    v7[0] = var8_7;
                                                                                                    this.b.e(v7);
                                                                                                }
                                                                                                catch (RuntimeException v8) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v8, (long)-6948720045913494095L, (long)var3_3);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (!this.s.isEmpty()) break block152;
                                                                                                }
                                                                                                catch (RuntimeException v9) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v9, (long)-6948720045913494095L, (long)var3_3);
                                                                                                }
                                                                                                v10 = this.r.isEmpty();
                                                                                            }
                                                                                            catch (RuntimeException v11) {
                                                                                                throw ZkmStringPool.a("r", (Object)v11, (long)-6948720045913494095L, (long)var3_3);
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (!v10) break block152;
                                                                                                }
                                                                                                catch (RuntimeException v12) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v12, (long)-6948720045913494095L, (long)var3_3);
                                                                                                }
                                                                                                this.m = 1.7;
                                                                                                this.n = 1.0;
                                                                                                this.o = false;
                                                                                                v13 = false;
                                                                                            }
                                                                                            catch (RuntimeException v14) {
                                                                                                throw ZkmStringPool.a("r", (Object)v14, (long)-6948720045913494095L, (long)var3_3);
                                                                                            }
                                                                                            ClientComponent63.a = v13;
                                                                                            return;
                                                                                        }
                                                                                        try {
                                                                                            if (TtfGuiHelper.a(new Object[0]) != GuihudMode.HUD) break block153;
                                                                                            v15 /* !! */  = HUD.x.P.a(new Object[0]);
                                                                                            break block154;
                                                                                        }
                                                                                        catch (RuntimeException v16) {
                                                                                            throw ZkmStringPool.a("r", (Object)v16, (long)-6948720045913494095L, (long)var3_3);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        v17 = Nametags.z;
                                                                                    }
                                                                                    catch (RuntimeException v18) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v18, (long)-6948720045913494095L, (long)var3_3);
                                                                                        }
                                                                                        catch (RuntimeException v19) {
                                                                                            throw ZkmStringPool.a("r", (Object)v19, (long)-6948720045913494095L, (long)var3_3);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (!v17) break block155;
                                                                                    }
                                                                                    v15 /* !! */  = (int)ZkmStringPool.a("r", (Object)new Object[0], (long)-7061656504371984533L, (long)var3_3);
                                                                                    break block154;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (!ClientComponent145.h) break block156;
                                                                                    }
                                                                                    catch (RuntimeException v20) {
                                                                                        throw ZkmStringPool.a("r", (Object)v20, (long)-6948720045913494095L, (long)var3_3);
                                                                                    }
                                                                                    v15 /* !! */  = ClientComponent145.a(new Object[0]);
                                                                                    break block154;
                                                                                }
                                                                                catch (RuntimeException v21) {
                                                                                    throw ZkmStringPool.a("r", (Object)v21, (long)-6948720045913494095L, (long)var3_3);
                                                                                }
                                                                            }
                                                                            v15 /* !! */  = 0;
                                                                        }
                                                                        var22_15 = v15 /* !! */ ;
                                                                        var23_16 = TextComponent3.a(new Object[0]);
                                                                        try {
                                                                            if (var23_16) break block157;
                                                                        }
                                                                        catch (RuntimeException v22) {
                                                                            throw ZkmStringPool.a("r", (Object)v22, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var22_15 <= 0) break block157;
                                                                            }
                                                                            catch (RuntimeException v23) {
                                                                                throw ZkmStringPool.a("r", (Object)v23, (long)-6948720045913494095L, (long)var3_3);
                                                                            }
                                                                            v24 = this.q;
                                                                        }
                                                                        catch (RuntimeException v25) {
                                                                            throw ZkmStringPool.a("r", (Object)v25, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                        try {
                                                                            if (v24) break block157;
                                                                        }
                                                                        catch (RuntimeException v26) {
                                                                            throw ZkmStringPool.a("r", (Object)v26, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                        v27 = true;
                                                                        break block177;
                                                                    }
                                                                    v27 = false;
                                                                }
                                                                var24_17 = v27;
                                                                try {
                                                                    v28 = var23_16;
                                                                }
                                                                catch (RuntimeException v29) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v29, (long)-6948720045913494095L, (long)var3_3);
                                                                    }
                                                                    catch (RuntimeException v30) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v30, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                        catch (RuntimeException v31) {
                                                                            throw ZkmStringPool.a("r", (Object)v31, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (!v28) break block158;
                                                                }
                                                                TextComponent4.f = true;
                                                                break block159;
                                                            }
                                                            try {
                                                                try {
                                                                    if (!var24_17) break block159;
                                                                }
                                                                catch (RuntimeException v32) {
                                                                    throw ZkmStringPool.a("r", (Object)v32, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                v33 = new Object[2];
                                                                v33[1] = var11_9;
                                                                v33[0] = (int)((byte)var10_8);
                                                                TextComponent4.u(v33);
                                                                RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$end$0(), ()Ljava/lang/String;)(), TextComponent4.e.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f)), TextComponent4.e.getDepthTextureView(), OptionalDouble.of(0.0)).close();
                                                                TextComponent4.f = true;
                                                            }
                                                            catch (RuntimeException v34) {
                                                                throw ZkmStringPool.a("r", (Object)v34, (long)-6948720045913494095L, (long)var3_3);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (!var23_16) break block160;
                                                            }
                                                            catch (RuntimeException v35) {
                                                                throw ZkmStringPool.a("r", (Object)v35, (long)-6948720045913494095L, (long)var3_3);
                                                            }
                                                            v36 = TextComponent3.a(new Object[0]);
                                                            break block161;
                                                        }
                                                        catch (RuntimeException v37) {
                                                            throw ZkmStringPool.a("r", (Object)v37, (long)-6948720045913494095L, (long)var3_3);
                                                        }
                                                    }
                                                    try {
                                                        v36 = var24_17 != false ? TextComponent4.e : TextComponent4.l.gameRenderer.mainRenderTarget();
                                                    }
                                                    catch (RuntimeException v38) {
                                                        throw ZkmStringPool.a("r", (Object)v38, (long)-6948720045913494095L, (long)var3_3);
                                                    }
                                                }
                                                var25_18 = v36;
                                                var26_19 = false;
                                                var27_20 = false;
                                                try {
                                                    if (this.s.isEmpty()) break block162;
                                                }
                                                catch (RuntimeException v39) {
                                                    throw ZkmStringPool.a("r", (Object)v39, (long)-6948720045913494095L, (long)var3_3);
                                                }
                                                for (StringState8 var29_22 : this.s) {
                                                    block179: {
                                                        block165: {
                                                            block164: {
                                                                block178: {
                                                                    block163: {
                                                                        try {
                                                                            try {
                                                                                v40 = var29_22.e;
                                                                            }
                                                                            catch (RuntimeException v41) {
                                                                                throw ZkmStringPool.a("r", (Object)v41, (long)-6948720045913494095L, (long)var3_3);
                                                                            }
                                                                        }
                                                                        catch (RuntimeException v42) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v42, (long)-6948720045913494095L, (long)var3_3);
                                                                            }
                                                                            catch (RuntimeException v43) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v43, (long)-6948720045913494095L, (long)var3_3);
                                                                                }
                                                                                catch (RuntimeException v44) {
                                                                                    throw ZkmStringPool.a("r", (Object)v44, (long)-6948720045913494095L, (long)var3_3);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (!v40 && !TextComponent2.a) continue;
                                                                        }
                                                                        var30_23 = false;
                                                                        var31_24 = null;
                                                                        try {
                                                                            if (Fonts.x.C.a() != ModColorMode.Color) break block163;
                                                                        }
                                                                        catch (RuntimeException v45) {
                                                                            throw ZkmStringPool.a("r", (Object)v45, (long)-6948720045913494095L, (long)var3_3);
                                                                        }
                                                                        var31_24 = Fonts.x.F.a(new Object[0]);
                                                                        var30_23 = var31_24.b instanceof LYr4ZbCryptoHelper;
                                                                        break block178;
                                                                    }
                                                                    if (Fonts.x.C.a() == ModColorMode.Mod) {
                                                                        var30_23 = false;
                                                                    }
                                                                }
                                                                try {
                                                                    if (var30_23) {
                                                                    }
                                                                    ** GOTO lbl-1000
                                                                }
                                                                catch (RuntimeException v46) {
                                                                    throw ZkmStringPool.a("r", (Object)v46, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                try {
                                                                    if (var26_19) break block164;
                                                                }
                                                                catch (RuntimeException v47) {
                                                                    throw ZkmStringPool.a("r", (Object)v47, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                v48 = new Object[1];
                                                                v48[0] = var19_13;
                                                                this.q(v48);
                                                                var26_19 = true;
                                                            }
                                                            v49 = new Object[1];
                                                            v49[0] = var13_10;
                                                            v50 = new Object[1];
                                                            v50[0] = var13_10;
                                                            v51 = new Object[1];
                                                            v51[0] = var13_10;
                                                            var32_25 = (int)(var31_24.b.a(v49).a(new Object[0]) * 255.0f) << 16 | (int)(var31_24.b.a(v50).b(new Object[0]) * 255.0f) << 8 | (int)(var31_24.b.a(v51).c(new Object[0]) * 255.0f) | (int)(var31_24.c * 255.0f) << 24;
                                                            try {
                                                                v52 = new Object[5];
                                                                v52[4] = this.j;
                                                                v52[3] = var32_25;
                                                                v52[2] = var29_22.c + 1.0;
                                                                v52[1] = var29_22.b + 1.0;
                                                                v52[0] = var29_22;
                                                                this.s(v52);
                                                                continue;
                                                            }
                                                            catch (RuntimeException v53) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v53, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                catch (RuntimeException v54) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v54, (long)-6948720045913494095L, (long)var3_3);
                                                                    }
                                                                    catch (RuntimeException v55) {
                                                                        throw ZkmStringPool.a("r", (Object)v55, (long)-6948720045913494095L, (long)var3_3);
                                                                    }
                                                                }
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                if (Fonts.x.C.a() != ModColorMode.Color) break block165;
                                                            }
                                                            var31_24 = Fonts.x.F.a(new Object[0]);
                                                            v56 = new Object[1];
                                                            v56[0] = var13_10;
                                                            v57 = new Object[1];
                                                            v57[0] = var13_10;
                                                            v58 = new Object[1];
                                                            v58[0] = var13_10;
                                                            var32_25 = (int)(var31_24.b.a(v56).a(new Object[0]) * 255.0f) << 16 | (int)(var31_24.b.a(v57).b(new Object[0]) * 255.0f) << 8 | (int)(var31_24.b.a(v58).c(new Object[0]) * 255.0f) | (int)(var31_24.c * 255.0f) << 24;
                                                            break block179;
                                                        }
                                                        var33_26 = var29_22.d;
                                                        var34_27 = var33_26 >> 24 & 255;
                                                        var35_28 = var33_26 >> 16 & 255;
                                                        var36_29 = var33_26 >> 8 & 255;
                                                        var37_30 = var33_26 & 255;
                                                        var38_31 = Fonts.x.D.a(new Object[0]).floatValue();
                                                        var39_32 = Fonts.x.E.a(new Object[0]).floatValue();
                                                        var40_33 = (int)((float)var34_27 * var38_31);
                                                        var41_34 = (int)((float)var35_28 * var39_32);
                                                        var42_35 = (int)((float)var36_29 * var39_32);
                                                        var43_36 = (int)((float)var37_30 * var39_32);
                                                        var32_25 = var40_33 << 24 | var41_34 << 16 | var42_35 << 8 | var43_36;
                                                    }
                                                    v59 = new Object[5];
                                                    v59[4] = this.i;
                                                    v59[3] = var32_25;
                                                    v59[2] = var29_22.c + 1.0;
                                                    v59[1] = var29_22.b + 1.0;
                                                    v59[0] = var29_22;
                                                    this.s(v59);
                                                    var27_20 = true;
                                                }
                                            }
                                            try {
                                                if (this.r.isEmpty()) break block166;
                                            }
                                            catch (RuntimeException v60) {
                                                throw ZkmStringPool.a("r", (Object)v60, (long)-6948720045913494095L, (long)var3_3);
                                            }
                                            for (StringState8 var29_22 : this.r) {
                                                block168: {
                                                    block180: {
                                                        block167: {
                                                            try {
                                                                try {
                                                                    v61 = var29_22.e;
                                                                }
                                                                catch (RuntimeException v62) {
                                                                    throw ZkmStringPool.a("r", (Object)v62, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                            }
                                                            catch (RuntimeException v63) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v63, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                catch (RuntimeException v64) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v64, (long)-6948720045913494095L, (long)var3_3);
                                                                    }
                                                                    catch (RuntimeException v65) {
                                                                        throw ZkmStringPool.a("r", (Object)v65, (long)-6948720045913494095L, (long)var3_3);
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (!v61 && !TextComponent2.a) continue;
                                                            }
                                                            var30_23 = false;
                                                            var31_24 = null;
                                                            try {
                                                                v66 = Fonts.x;
                                                            }
                                                            catch (RuntimeException v67) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v67, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                catch (RuntimeException v68) {
                                                                    throw ZkmStringPool.a("r", (Object)v68, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                            }
                                                            {
                                                                if (v66.C.a() != ModColorMode.Color) break block167;
                                                            }
                                                            var31_24 = Fonts.x.F.a(new Object[0]);
                                                            var30_23 = var31_24.b instanceof LYr4ZbCryptoHelper;
                                                            break block180;
                                                        }
                                                        var30_23 = true;
                                                    }
                                                    try {
                                                        v69 = var30_23;
                                                    }
                                                    catch (RuntimeException v70) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v70, (long)-6948720045913494095L, (long)var3_3);
                                                        }
                                                        catch (RuntimeException v71) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v71, (long)-6948720045913494095L, (long)var3_3);
                                                            }
                                                            catch (RuntimeException v72) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v72, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                                catch (RuntimeException v73) {
                                                                    throw ZkmStringPool.a("r", (Object)v73, (long)-6948720045913494095L, (long)var3_3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    {
                                                        if (!v69) break block168;
                                                        ** if (var26_19) goto lbl362
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        v74 = new Object[1];
                                                        v74[0] = var19_13;
                                                        this.q(v74);
                                                        v75 = var26_19 = true;
                                                    }
lbl362:
                                                    // 2 sources

                                                    if (Fonts.x.C.a() == ModColorMode.Color) {
                                                        v76 = new Object[1];
                                                        v76[0] = var13_10;
                                                        v77 = new Object[1];
                                                        v77[0] = var13_10;
                                                        v78 = new Object[1];
                                                        v78[0] = var13_10;
                                                        var32_25 = (int)(var31_24.b.a(v76).a(new Object[0]) * 255.0f) << 16 | (int)(var31_24.b.a(v77).b(new Object[0]) * 255.0f) << 8 | (int)(var31_24.b.a(v78).c(new Object[0]) * 255.0f) | (int)(var31_24.c * 255.0f) << 24;
                                                    } else {
                                                        var33_26 = var29_22.d;
                                                        var34_27 = var33_26 >> 24 & 255;
                                                        var35_28 = var33_26 >> 16 & 255;
                                                        var36_29 = var33_26 >> 8 & 255;
                                                        var37_30 = var33_26 & 255;
                                                        var38_31 = Fonts.x.D.a(new Object[0]).floatValue();
                                                        var39_32 = Fonts.x.E.a(new Object[0]).floatValue();
                                                        var40_33 = (int)((float)var34_27 * var38_31);
                                                        var41_34 = (int)((float)var35_28 * var39_32);
                                                        var42_35 = (int)((float)var36_29 * var39_32);
                                                        var43_36 = (int)((float)var37_30 * var39_32);
                                                        var32_25 = var40_33 << 24 | var41_34 << 16 | var42_35 << 8 | var43_36;
                                                    }
                                                    v79 = new Object[5];
                                                    v79[4] = this.j;
                                                    v79[3] = var32_25;
                                                    v79[2] = var29_22.c + 1.0;
                                                    v79[1] = var29_22.b + 1.0;
                                                    v79[0] = var29_22;
                                                    this.s(v79);
                                                    continue;
                                                }
                                                var31_24 = Fonts.x.F.a(new Object[0]);
                                                v80 = new Object[1];
                                                v80[0] = var13_10;
                                                v81 = new Object[1];
                                                v81[0] = var13_10;
                                                v82 = new Object[1];
                                                v82[0] = var13_10;
                                                var32_25 = (int)(var31_24.b.a(v80).a(new Object[0]) * 255.0f) << 16 | (int)(var31_24.b.a(v81).b(new Object[0]) * 255.0f) << 8 | (int)(var31_24.b.a(v82).c(new Object[0]) * 255.0f) | (int)(var31_24.c * 255.0f) << 24;
                                                v83 = new Object[5];
                                                v83[4] = this.i;
                                                v83[3] = var32_25;
                                                v83[2] = var29_22.c + 1.0;
                                                v83[1] = var29_22.b + 1.0;
                                                v83[0] = var29_22;
                                                this.s(v83);
                                                var27_20 = true;
                                            }
                                        }
                                        try {
                                            if (!var27_20) break block169;
                                        }
                                        catch (RuntimeException v84) {
                                            throw ZkmStringPool.a("r", (Object)v84, (long)-6948720045913494095L, (long)var3_3);
                                        }
                                        var28_21 = RenderSystem.getModelViewStack();
                                        var28_21.pushMatrix();
                                        var28_21.scale((float)this.m, (float)this.m, 1.0f);
                                        v85 = new Object[1];
                                        v85[0] = var17_12;
                                        this.i.a(v85);
                                        var28_21.popMatrix();
                                    }
                                    try {
                                        if (!var26_19) break block170;
                                    }
                                    catch (RuntimeException v86) {
                                        throw ZkmStringPool.a("r", (Object)v86, (long)-6948720045913494095L, (long)var3_3);
                                    }
                                    v87 = new Object[4];
                                    v87[3] = var25_18;
                                    v87[2] = (int)((short)var7_6);
                                    v87[1] = var6_5;
                                    v87[0] = (int)((short)var5_4);
                                    this.r(v87);
                                    var26_19 = false;
                                }
                                try {
                                    if (this.s.isEmpty()) break block171;
                                }
                                catch (RuntimeException v88) {
                                    throw ZkmStringPool.a("r", (Object)v88, (long)-6948720045913494095L, (long)var3_3);
                                }
                                for (StringState8 var29_22 : this.s) {
                                    try {
                                        v89 = new Object[5];
                                        v89[4] = this.i;
                                        v89[3] = var29_22.d;
                                        v89[2] = var29_22.c;
                                        v89[1] = var29_22.b;
                                        v89[0] = var29_22;
                                        this.s(v89);
                                    }
                                    catch (RuntimeException v90) {
                                        throw ZkmStringPool.a("r", (Object)v90, (long)-6948720045913494095L, (long)var3_3);
                                    }
                                }
                                var28_21 = RenderSystem.getModelViewStack();
                                var28_21.pushMatrix();
                                var28_21.scale((float)this.m, (float)this.m, 1.0f);
                                v91 = new Object[1];
                                v91[0] = var17_12;
                                this.i.a(v91);
                                this.s.clear();
                                var28_21.popMatrix();
                            }
                            try {
                                try {
                                    if (this.r.isEmpty()) break block172;
                                }
                                catch (RuntimeException v92) {
                                    throw ZkmStringPool.a("r", (Object)v92, (long)-6948720045913494095L, (long)var3_3);
                                }
                            }
                            catch (RuntimeException v93) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v93, (long)-6948720045913494095L, (long)var3_3);
                                }
                                catch (RuntimeException v94) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v94, (long)-6948720045913494095L, (long)var3_3);
                                    }
                                    catch (RuntimeException v95) {
                                        throw ZkmStringPool.a("r", (Object)v95, (long)-6948720045913494095L, (long)var3_3);
                                    }
                                }
                            }
                            {
                                if (var26_19) break block173;
                            }
                            v96 = new Object[1];
                            v96[0] = var19_13;
                            this.q(v96);
                            var26_19 = true;
                        }
                        for (StringState8 var29_22 : this.r) {
                            try {
                                v97 = new Object[5];
                                v97[4] = this.j;
                                v97[3] = var29_22.d;
                                v97[2] = var29_22.c;
                                v97[1] = var29_22.b;
                                v97[0] = var29_22;
                                this.s(v97);
                            }
                            catch (RuntimeException v98) {
                                throw ZkmStringPool.a("r", (Object)v98, (long)-6948720045913494095L, (long)var3_3);
                            }
                        }
                        this.r.clear();
                    }
                    try {
                        try {
                            if (!var26_19) break block174;
                        }
                        catch (RuntimeException v99) {
                            throw ZkmStringPool.a("r", (Object)v99, (long)-6948720045913494095L, (long)var3_3);
                        }
                        v100 = new Object[4];
                        v100[3] = var25_18;
                        v100[2] = (int)((short)var7_6);
                        v100[1] = var6_5;
                        v100[0] = (int)((short)var5_4);
                        this.r(v100);
                    }
                    catch (RuntimeException v101) {
                        throw ZkmStringPool.a("r", (Object)v101, (long)-6948720045913494095L, (long)var3_3);
                    }
                }
                try {
                    try {
                        if (!var23_16) break block175;
                    }
                    catch (RuntimeException v102) {
                        throw ZkmStringPool.a("r", (Object)v102, (long)-6948720045913494095L, (long)var3_3);
                    }
                    TextComponent4.f = false;
                    break block176;
                }
                catch (RuntimeException v103) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v103, (long)-6948720045913494095L, (long)var3_3);
                    }
                    catch (RuntimeException v104) {
                        throw ZkmStringPool.a("r", (Object)v104, (long)-6948720045913494095L, (long)var3_3);
                    }
                }
            }
            try {
                try {
                    if (!var24_17) break block176;
                }
                catch (RuntimeException v105) {
                    throw ZkmStringPool.a("r", (Object)v105, (long)-6948720045913494095L, (long)var3_3);
                }
                TextComponent4.f = false;
                v106 = new Object[2];
                v106[1] = var15_11;
                v106[0] = var22_15;
                this.t(v106);
            }
            catch (RuntimeException v107) {
                throw ZkmStringPool.a("r", (Object)v107, (long)-6948720045913494095L, (long)var3_3);
            }
        }
        this.m = 1.7;
        this.n = 1.0;
        this.o = false;
        ClientComponent63.a = false;
    }

    private void s(Object[] objectArray) {
        StringState8 stringState8 = (StringState8)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        ClientComponent74 clientComponent74 = (ClientComponent74)objectArray[4];
        Matrix4f matrix4f = new Matrix4f((Matrix4fc)this.k).scale((float)stringState8.g, (float)stringState8.g, 1.0f);
        Font.PreparedText preparedText = TextComponent4.l.font.prepareText(stringState8.a, (float)d, (float)d2, n, false, 0);
        preparedText.visit((Font.GlyphVisitor)new GlyphVisitorImpl(this, matrix4f, clientComponent74));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] var1_1) {
        block25: {
            block27: {
                block24: {
                    block26: {
                        block23: {
                            var4_2 = (Integer)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            v0 = var2_3 = TextComponent4.u ^ var2_3;
                            var5_4 = v0 ^ 48789966574680L;
                            var7_5 = v0 ^ 107073491985497L;
                            var9_6 = v0 ^ 16427409824848L;
                            var11_7 = v0 ^ 83338482542790L;
                            var13_8 = v0 ^ 126675438459593L;
                            var15_9 = v0 ^ 68205081954234L;
                            var17_10 = v0 ^ 10327138002375L;
                            var19_11 = v0 ^ 25194970453645L;
                            var21_12 = ZkmStringPool.a("r", (long)8570254645867373031L, (long)var2_3);
                            try {
                                v1 = Nametags.z;
                            }
                            catch (RuntimeException v2) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)8553579467402986644L, (long)var2_3);
                                }
                                catch (RuntimeException v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)8553579467402986644L, (long)var2_3);
                                }
                            }
                            {
                                if (!v1) break block23;
                            }
                            v4 /* !! */  = ZkmStringPool.a("r", (Object)new Object[0], (long)8534032537130842520L, (long)var2_3);
                            break block26;
                        }
                        try {
                            v4 /* !! */  = ClientComponent145.h != false ? ClientComponent145.a(new Object[0]) : (KeepAddMode)HUD.x.Q.a();
                        }
                        catch (RuntimeException v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)8553579467402986644L, (long)var2_3);
                        }
                    }
                    var22_13 /* !! */  = v4 /* !! */ ;
                    try {
                        v6 = Nametags.z;
                    }
                    catch (RuntimeException v7) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v7, (long)8553579467402986644L, (long)var2_3);
                        }
                        catch (RuntimeException v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)8553579467402986644L, (long)var2_3);
                        }
                    }
                    {
                        if (!v6) break block24;
                    }
                    v9 = ZkmStringPool.a("r", (Object)new Object[0], (long)8590250342245215388L, (long)var2_3);
                    break block27;
                }
                try {
                    v9 = ClientComponent145.h != false ? (Object)ClientComponent145.a(new Object[0]) : (Object)HUD.x.R.a(new Object[0]).floatValue();
                }
                catch (RuntimeException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)8553579467402986644L, (long)var2_3);
                }
            }
            var23_14 /* !! */  = v9;
            v11 = new Object[2];
            v11[1] = var4_2;
            v11[0] = var11_7;
            TextComponent4.v(v11);
            v12 = new Object[1];
            v12[0] = var13_8;
            var24_15 = TextComponent4.g.a(v12);
            RenderSystem.getDevice().createCommandEncoder().createRenderPass((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$processBloom$0(), ()Ljava/lang/String;)(), var24_15, Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
            var25_16 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight()));
            try {
                v13 = new Object[5];
                v13[4] = ClientHelper5.a;
                v13[3] = EspPipelineHelper.J;
                v13[2] = null;
                v13[1] = var15_9;
                v13[0] = var24_15;
                v14 = new Object[4];
                v14[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
                v14[2] = var17_10;
                v14[1] = TextComponent4.e.getColorTextureView();
                v14[0] = "u_Texture";
                v15 = new Object[2];
                v15[1] = var25_16;
                v15[0] = "SizeUBO";
                v16 = new Object[1];
                v16[0] = var7_5;
                ClientComponent77.c(v13).f(v14).e(v15).a(v16);
                if (var22_13 /* !! */  == KeepAddMode.Off) break block25;
            }
            catch (RuntimeException v17) {
                throw ZkmStringPool.a("r", (Object)v17, (long)8553579467402986644L, (long)var2_3);
            }
            var25_16 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight()));
            v18 = new Object[4];
            v18[3] = var19_11;
            v18[2] = ClientHelper5.a;
            v18[1] = EspPipelineHelper.J;
            v18[0] = TextComponent4.l.gameRenderer.mainRenderTarget();
            v19 = new Object[4];
            v19[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v19[2] = var17_10;
            v19[1] = TextComponent4.e.getColorTextureView();
            v19[0] = "u_Texture";
            v20 = new Object[2];
            v20[1] = var25_16;
            v20[0] = "SizeUBO";
            v21 = new Object[1];
            v21[0] = var7_5;
            ClientComponent77.d(v18).f(v19).e(v20).a(v21);
        }
        v22 = new Object[4];
        v22[3] = var5_4;
        v22[2] = false;
        v22[1] = Float.valueOf(1.0f);
        v22[0] = var4_2;
        TextComponent4.g.a(v22);
        v23 = new Object[1];
        v23[0] = var9_6;
        TextComponent4.g.d(v23);
        v24 = new Object[1];
        v24[0] = var13_8;
        var26_17 = TextComponent4.g.a(v24);
        var25_16 = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(TextComponent4.l.getWindow().getWidth(), TextComponent4.l.getWindow().getHeight()));
        var27_18 = UMaskRenderHelper.k.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl7((float)var23_14 /* !! */ ));
        try {
            try {
                if (var22_13 /* !! */  == KeepAddMode.Keep) {
                }
                ** GOTO lbl169
            }
            catch (RuntimeException v25) {
                throw ZkmStringPool.a("r", (Object)v25, (long)8553579467402986644L, (long)var2_3);
            }
            v26 = new Object[4];
            v26[3] = var19_11;
            v26[2] = ClientHelper5.a;
            v26[1] = EspPipelineHelper.L;
            v26[0] = TextComponent4.l.gameRenderer.mainRenderTarget();
            v27 = new Object[4];
            v27[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v27[2] = var17_10;
            v27[1] = var26_17;
            v27[0] = "u_Texture";
            v28 = new Object[4];
            v28[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            v28[2] = var17_10;
            v28[1] = TextComponent4.e.getColorTextureView();
            v28[0] = "u_Mask";
            v29 = new Object[2];
            v29[1] = var25_16;
            v29[0] = "SizeUBO";
            v30 = new Object[2];
            v30[1] = var27_18;
            v30[0] = "BloomUBO";
            v31 = new Object[1];
            v31[0] = var7_5;
            ClientComponent77.d(v26).f(v27).f(v28).e(v29).e(v30).a(v31);
        }
        catch (RuntimeException v32) {
            throw ZkmStringPool.a("r", (Object)v32, (long)8553579467402986644L, (long)var2_3);
        }
        try {
            return;
lbl169:
            // 1 sources

            v33 = new Object[4];
            v33[3] = var19_11;
            v33[2] = ClientHelper5.a;
            v33[1] = EspPipelineHelper.K;
            v33[0] = TextComponent4.l.gameRenderer.mainRenderTarget();
            v34 = new Object[4];
            v34[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            v34[2] = var17_10;
            v34[1] = var26_17;
            v34[0] = "u_Texture";
            v35 = new Object[2];
            v35[1] = var25_16;
            v35[0] = "SizeUBO";
            v36 = new Object[2];
            v36[1] = var27_18;
            v36[0] = "BloomUBO";
            v37 = new Object[1];
            v37[0] = var7_5;
            ClientComponent77.d(v33).f(v34).e(v35).e(v36).a(v37);
            return;
        }
        catch (RuntimeException v38) {
            throw ZkmStringPool.a("r", (Object)v38, (long)8553579467402986644L, (long)var2_3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void u(Object[] objectArray) {
        block24: {
            int n;
            int n2;
            block23: {
                RenderTarget renderTarget;
                block22: {
                    CallSite callSite;
                    long l;
                    block20: {
                        block21: {
                            int n3 = (Integer)objectArray[0];
                            long l2 = (Long)objectArray[1];
                            l = ((long)n3 << 56 | l2 << 8 >>> 8) ^ u;
                            n2 = TextComponent4.l.getWindow().getWidth();
                            n = TextComponent4.l.getWindow().getHeight();
                            callSite = ZkmStringPool.a("r", (long)8947468809057594147L, (long)l);
                            try {
                                renderTarget = e;
                                if (callSite == null) break block20;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8966677288086294096L, (long)l);
                                }
                                catch (RuntimeException runtimeException2) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8966677288086294096L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)8966677288086294096L, (long)l);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)8966677288086294096L, (long)l);
                                            }
                                            catch (RuntimeException runtimeException5) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException5, (long)8966677288086294096L, (long)l);
                                                }
                                                catch (RuntimeException runtimeException6) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)8966677288086294096L, (long)l);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                if (renderTarget == null) break block21;
                                if (TextComponent4.e.width != n2) break block21;
                            }
                            if (TextComponent4.e.height == n) break block24;
                        }
                        renderTarget = e;
                    }
                    try {
                        if (callSite == null) break block22;
                        if (renderTarget == null) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)8966677288086294096L, (long)l);
                    }
                    renderTarget = e;
                }
                renderTarget.destroyBuffers();
            }
            e = new TextureTarget("Boze Vanilla Bloom Capture", n2, n, true, GpuFormat.RGBA8_UNORM);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void v(Object[] objectArray) {
        long l;
        int n;
        block15: {
            int n2;
            long l2 = (Long)objectArray[0];
            n = (Integer)objectArray[1];
            long l3 = l2 = u ^ l2;
            l = l3 ^ 0xECD9A28079L;
            long l4 = l3 ^ 0x5485E9158FFEL;
            CallSite callSite = ZkmStringPool.a("r", (long)-2488607265596290434L, (long)l2);
            try {
                n2 = n;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2509223089408250099L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2509223089408250099L, (long)l2);
                }
            }
            {
                if (n2 == h) return;
            }
            h = n;
            try {
                if (n <= 0) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2509223089408250099L, (long)l2);
                }
                catch (RuntimeException runtimeException3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-2509223089408250099L, (long)l2);
                    }
                    catch (RuntimeException runtimeException4) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-2509223089408250099L, (long)l2);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-2509223089408250099L, (long)l2);
                        }
                    }
                }
            }
            {
                if (g != null) break block15;
            }
            g = new UMaskRenderHelper(n, 1.0f, l4, false);
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n;
        g.j(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void w(Object[] objectArray) {
        block14: {
            UMaskRenderHelper uMaskRenderHelper;
            long l;
            int n;
            int n2;
            block13: {
                CallSite callSite;
                long l2;
                block12: {
                    RenderTarget renderTarget;
                    block11: {
                        block9: {
                            block10: {
                                n2 = (Integer)objectArray[0];
                                l2 = (Long)objectArray[1];
                                n = (Integer)objectArray[2];
                                l = (l2 = u ^ l2) ^ 0x1BA6D57CD073L;
                                callSite = ZkmStringPool.a("r", (long)-6355232841671364411L, (long)l2);
                                try {
                                    renderTarget = c;
                                    if (callSite == null) break block9;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6370782150023080522L, (long)l2);
                                    }
                                    catch (RuntimeException runtimeException2) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6370782150023080522L, (long)l2);
                                    }
                                }
                                {
                                    if (renderTarget == null) break block10;
                                }
                                c.resize(n2, n);
                            }
                            renderTarget = e;
                        }
                        try {
                            if (callSite == null) break block11;
                            if (renderTarget == null) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6370782150023080522L, (long)l2);
                        }
                        renderTarget = e;
                    }
                    renderTarget.resize(n2, n);
                }
                try {
                    uMaskRenderHelper = g;
                    if (callSite == null) break block13;
                    if (uMaskRenderHelper == null) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6370782150023080522L, (long)l2);
                }
                uMaskRenderHelper = g;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l;
            objectArray2[1] = n;
            objectArray2[0] = n2;
            uMaskRenderHelper.i(objectArray2);
        }
    }

    private static /* synthetic */ String lambda$processBloom$0() {
        return "Boze Vanilla Bloom Input Clear";
    }

    private static /* synthetic */ String lambda$end$0() {
        return "Boze Vanilla Bloom Capture Clear";
    }

    static {
        u = 90272521798495L;
        x = new HashMap(13);
        a = new TextComponent4();
        d = false;
        e = null;
        f = false;
        g = null;
        h = 0;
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

