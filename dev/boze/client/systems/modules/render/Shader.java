/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.platform.TextureUtil
 *  com.mojang.blaze3d.textures.FilterMode
 *  org.lwjgl.stb.STBImage
 *  org.lwjgl.system.MemoryStack
 */
package dev.boze.client.systems.modules.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.renderer.TextureWrapper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.ClientAccessor9;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Shader
extends Module
implements ClientAccessor9 {
    public static final Shader x;
    public final ValueSetting9 y;
    public final ValueSetting9 z;
    public final ValueSetting2 A;
    public final ModeOption B;
    public final ValueSetting9 C;
    public final ValueSetting2 D;
    public final ValueSetting9 E;
    public final ToggleOption F;
    public final ValueSetting G;
    public final ValueSetting9 H;
    public final ValueSetting2 I;
    private String J;
    private TextureWrapper K;
    private static final long L;
    private static final Map O;
    private static final long P;

    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x7A8C2E8A91B6L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return ClientComponent130.a(objectArray2);
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x55D3450E345BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return ClientComponent130.b(objectArray2);
    }

    private Shader() {
        long l;
        long l2 = l = L ^ 0x76CDC9AFE7D3L;
        long l3 = l2 ^ 0x99C275AF147L;
        long l4 = l2 ^ 0x20FD611E3607L;
        long l5 = l2 ^ 0x62B8432DED17L;
        super("Shader", "Configure shader for 3D renders", HudGraphMode.Render, l5);
        this.y = new ValueSetting9("Fill", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity of shader fill\nSet to 0 to disable fill\n");
        this.z = new ValueSetting9("Outline", 1.0f, 0.1f, 1.0f, 0.01f, "Opacity of shader outline\n");
        this.A = new ValueSetting2("Radius", 1, 0, (int)P, 1, "Radius of shader outline\nSet to 0 to disable outline\n");
        this.B = new ModeOption("Quality", LowMediumMode.High, "Outline quality\nHigher quality means more fps impact\nLower quality can cause artifacts\n", () -> {
            int n;
            long l = L ^ 0x1A810CD4511CL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7057712380361719215L, (long)l);
            
            n = this.A.a(new Object[0]);
            if (callSite != false) return n != 0;
        
            if (n <= 3) return 0 != 0;
            return 1 != 0;
        });
        this.C = new ValueSetting9("Glow", 0.0f, 0.0f, 0.5f, 0.01f, "Glow intensity of outline\nSet to 0 to disable glow\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x6DC2785397B9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)6388497602227078388L, (long)l);
                    
                    bl = this.A.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.D = new ValueSetting2("Bloom", 0, 0, 5, 1, "Bloom passes\nSet to 0 to disable bloom\n");
        this.E = new ValueSetting9("Spread", 1.0f, 1.0f, 5.0f, 0.01f, "Spread of bloom", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x22CF7A8FFE3FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3543998336169307506L, (long)l);
                    
                    bl = this.D.a(new Object[0]).intValue();
                    if (callSite != false) break block2;
                    if (bl <= false) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, l3, this.D);
        this.F = new ToggleOption("KeepOriginal", false, l4, "Keep original un-blurred output\nThen, add blur on top of it\nInstead of replacing original output with blurred one\n", (OptionBase)this.D);
        this.G = new ValueSetting("Image", "", "Image to use for shader\nSet ImageOpacity to 0 to disable\n");
        this.H = new ValueSetting9("ImageOpacity", 0.5f, 0.0f, 1.0f, 0.01f, "Opacity of image for fill", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = L ^ 0x3E3E2A0E6AF2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6393402902711653155L, (long)l);
                    
                    bl = this.G.b(new Object[0]).isEmpty();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.I = new ValueSetting2("Thickness", 3, 1, 5, 1, "Bloom passes for Line shader mode\nHigher = thicker bloom\n");
        this.J = "";
        this.K = null;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2948089463264657743L, (long)l);
    }

    /*
     * Unable to fully structure code
     */
    private void a(Object[] var1_1) {
        block14: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (InputStream)var1_1[1];
            v0 = var2_2 = Shader.L ^ var2_2;
            var5_4 = v0 ^ 93311859711549L;
            var7_5 = v0 ^ 28985976698354L;
            var9_6 = ZkmStringPool.a("r", (long)-4303863400026105831L, (long)var2_2);
            try {
                block15: {
                    block12: {
                        block13: {
                            var10_7 = TextureUtil.readResource((InputStream)var4_3);
                            try {
                                v1 = var10_7;
                                if (var9_6 != false) break block12;
                                if (v1 != null) break block13;
                            }
                            catch (Throwable v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-4150115886750887370L, (long)var2_2);
                            }
                            return;
                        }
                        v1 = var10_7.rewind();
                    }
                    var11_9 = MemoryStack.stackPush();
                    try {
                        var12_10 = var11_9.mallocInt(1);
                        var13_12 = var11_9.mallocInt(1);
                        var14_14 = var11_9.mallocInt(1);
                        STBImage.stbi_set_flip_vertically_on_load((boolean)true);
                        var15_15 = STBImage.stbi_load_from_memory((ByteBuffer)var10_7, (IntBuffer)var12_10, (IntBuffer)var13_12, (IntBuffer)var14_14, (int)4);
                        this.K = new TextureWrapper(var12_10.get(0), var13_12.get(0), GpuFormat.RGBA8_UNORM, FilterMode.NEAREST, var5_4, FilterMode.NEAREST);
                        v3 = new Object[2];
                        v3[1] = var15_15;
                        v3[0] = var7_5;
                        this.K.a(v3);
                        STBImage.stbi_image_free((ByteBuffer)var15_15);
                        STBImage.stbi_set_flip_vertically_on_load((boolean)false);
                        if (var2_2 <= 0L) break block14;
                        v4 = var11_9;
                        if (var9_6 != false) break block15;
                    }
                    catch (Throwable var12_11) {
                        block16: {
                            try {
                                if (var2_2 < 0L) break block16;
                                v5 = var11_9;
                                if (var9_6 == false) {
                                    if (v5 == null) break block16;
                                }
                                ** GOTO lbl52
                            }
                            catch (Throwable v6) {
                                throw ZkmStringPool.a("r", (Object)v6, (long)-4150115886750887370L, (long)var2_2);
                            }
                            try {
                                v5 = var11_9;
lbl52:
                                // 2 sources

                                v5.close();
                            }
                            catch (Throwable var13_13) {
                                var12_11.addSuppressed(var13_13);
                            }
                        }
                        throw var12_11;
                    }
                    if (v4 == null) break block14;
                    v4 = var11_9;
                }
                v4.close();
            }
            catch (Exception var10_8) {
                this.G.d(new Object[]{""});
            }
        }
        this.J = this.G.b(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public TextureWrapper a(Object[] objectArray) {
        Shader shader;
        block14: {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block12: {
                block13: {
                    l3 = (Long)objectArray[0];
                    long l4 = l3 = L ^ l3;
                    l2 = l4 ^ 0x194BCA5722FEL;
                    l = l4 ^ 0x45B75EAC18C8L;
                    callSite = ZkmStringPool.a("r", (long)1522357017403858619L, (long)l3);
                    
                    bl = this.G.b(new Object[0]).isEmpty();
                    if (callSite == false) break block12;
                
                    if (!bl) break block13;
                    return null;
                }
                
                bl = this.G.b(new Object[0]).equals(this.J);
            
            }
            
            if (bl) break block14;
            shader = this;
            if (callSite == false) return shader.K;
        
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            FileInputStream fileInputStream = shader.G.a(objectArray2);
            
            if (l3 > 0L && fileInputStream != null) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = fileInputStream;
                objectArray3[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1603219743518999773L, (long)l3);
            }
        
        }
        shader = this;
        return shader.K;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        L = 109619782994696L;
        O = new HashMap(13);
        long l = L ^ 0x7EFE7634A019L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2578964134837007176L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                P = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Shader();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

