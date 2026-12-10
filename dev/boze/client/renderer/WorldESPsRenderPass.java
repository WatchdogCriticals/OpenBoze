/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.client.renderer.DynamicUniformStorage$DynamicUniform
 *  net.minecraft.client.renderer.feature.ItemFeatureRenderer
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.util.Util
 *  org.joml.Vector4f
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LowMediumMode;
import dev.boze.client.enums.OffonMode;
import dev.boze.client.gui.components.ClientComponent70;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.gui.components.ClientComponent77;
import dev.boze.client.gui.components.TextComponent5;
import dev.boze.client.mixininterfaces.IWorldRenderer;
import dev.boze.client.renderer.BozeESPImageRenderHelper;
import dev.boze.client.renderer.DynamicUniformImpl9;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GlintUniformHelper;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.UMaskRenderHelper;
import dev.boze.client.renderer.WorldEspUniformHelper;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.ClientHelper5;
import dev.boze.client.utils.ModuleHelper4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.util.Util;
import org.joml.Vector4f;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WorldESPsRenderPass
extends TextComponent5 {
    public final Jo8AebRenderHelper f;
    private final UMaskRenderHelper g;
    private static final long h = 71722731516964L;
    private static final Map q = new HashMap(13);

    public WorldESPsRenderPass(long l, RenderPipeline renderPipeline) {
        long l2 = l = h ^ l;
        long l3 = l2 ^ 0x7DCA13BE78E8L;
        long l4 = l2 ^ 0x1225948C3B85L;
        long l5 = l2 ^ 0x1AE6F6C65F1EL;
        this.f = new Jo8AebRenderHelper(false, l3, true);
        this.g = new UMaskRenderHelper(Shader.x.D.a(new Object[0]), Shader.x.E.a(new Object[0]).floatValue(), l5, Shader.x.F.a());
        Object[] objectArray = new Object[2];
        objectArray[1] = renderPipeline;
        objectArray[0] = l4;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        CallSite callSite = ZkmStringPool.a("r", (long)2916172462854444084L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = super.b(objectArray2);
        if (callSite == false) return bl;
    
        {
            if (!bl) return false;
        }
        RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Boze World ESPs Clear Pass", this.a.getColorTextureView(), Optional.of(new Vector4f(0.0f, 0.0f, 0.0f, 0.0f))).close();
        return true;
    }

    public void g(Object[] objectArray) {
        Object object;
        long l;
        block5: {
            block6: {
                l = (Long)objectArray[0];
                long l2 = (l = h ^ l) ^ 0x19C1E8A64EF9L;
                CallSite callSite = ZkmStringPool.a("r", (long)6627678952377378742L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = this.a(objectArray2);
                if (callSite == false) break block5;
                if (object) break block6;
            
                return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)6447654725643038951L, (long)l);
        }
        
        if (object) {
            ((IWorldRenderer)WorldESPsRenderPass.l.levelRenderer).boze$setEntityFramebuffer(this.a);
            ((IWorldRenderer)WorldESPsRenderPass.l.levelRenderer).boze$restoreEntityFramebuffer();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h(Object[] objectArray) {
        block13: {
            UMaskRenderHelper uMaskRenderHelper;
            long l;
            long l2;
            block14: {
                long l3;
                block12: {
                    WorldESPsRenderPass worldESPsRenderPass;
                    l2 = (Long)objectArray[0];
                    long l4 = l2 = h ^ l2;
                    long l5 = l4 ^ 0x125B6C6D6173L;
                    long l6 = l4 ^ 0x2D35923E9DA3L;
                    l3 = l4 ^ 0x4676C34A3490L;
                    l = l4 ^ 0x457FCCD60743L;
                    long l7 = l4 ^ 0x12BBCA0E2A0EL;
                    long l8 = l4 ^ 0x4D314C4FEFE2L;
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = l5;
                    objectArray2[2] = (boolean)Shader.x.F.a();
                    objectArray2[1] = Float.valueOf(Shader.x.E.a(new Object[0]).floatValue());
                    objectArray2[0] = (int)Shader.x.D.a(new Object[0]);
                    this.g.a(objectArray2);
                    CallSite callSite = ZkmStringPool.a("r", (long)4684698491132867484L, (long)l2);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = null;
                    objectArray3[0] = OffonMode.OFF;
                    this.g.b(objectArray3);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l6;
                    this.i(objectArray4);
                    CallSite callSite2 = callSite;
                    
                    worldESPsRenderPass = this;
                
                    {
                        if (worldESPsRenderPass.g.a(new Object[0]) <= 0) break block12;
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l8;
                    Object[] objectArray6 = new Object[5];
                    objectArray6[4] = true;
                    objectArray6[3] = null;
                    objectArray6[2] = l7;
                    objectArray6[1] = this.g.a(objectArray5);
                    objectArray6[0] = null;
                    this.d(objectArray6);
                    break block14;
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l3;
                objectArray7[0] = null;
                this.c(objectArray7);
            }
            
            uMaskRenderHelper = this.g;
        
            {
                if (uMaskRenderHelper.a(new Object[0]) <= 0) break block13;
            }
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l;
            this.g.c(objectArray8);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void i(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        block16: {
            int n;
            CallSite callSite2;
            long l4;
            long l5;
            block14: {
                block15: {
                    block12: {
                        block13: {
                            l5 = (Long)objectArray[0];
                            long l6 = l5 = h ^ l5;
                            l4 = l6 ^ 0x586A0E683604L;
                            long l7 = l6 ^ 0x5F3468BBFF8CL;
                            l3 = l6 ^ 0x336BF068F8F5L;
                            l2 = l6 ^ 0x44E0245F0A21L;
                            l = l6 ^ 0x5B6E7478F96BL;
                            callSite2 = ZkmStringPool.a("r", (long)-1692218232689534437L, (long)l5);
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            n = this.a(objectArray2);
                            if (callSite2 != false) break block12;
                            if (n != 0) break block13;
                            return;
                        
                        }
                        float f = Shader.x.H.a(new Object[0]).floatValue() - 0.0f;
                        n = f == 0.0f ? (byte)0 : (f < 0.0f ? (byte)-1 : 1);
                    }
                    
                    if (callSite2 != false) break block14;
                    if (n > 0) break block15;
                    return;
                
                }
                
                n = Shader.x.G.b(new Object[0]).isEmpty() ? 1 : 0;
            
            }
            if (n != 0) {
                return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            callSite = ZkmStringPool.a("\u00fd", (Object)Shader.x, (Object)objectArray3, (long)-1532852671048579162L, (long)l5);
            
            if (callSite2 != false) return;
        
            if (callSite != null) break block16;
            return;
        }
        ClientComponent76.a = true;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l2;
        objectArray4[2] = ClientHelper5.a;
        objectArray4[1] = EspPipelineHelper.t;
        objectArray4[0] = WorldESPsRenderPass.l.gameRenderer.mainRenderTarget();
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(WorldESPsRenderPass.l.getWindow().getWidth(), WorldESPsRenderPass.l.getWindow().getHeight()));
        objectArray5[0] = "SizeUBO";
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = BozeESPImageRenderHelper.a(new Object[]{Float.valueOf(Shader.x.H.a(new Object[0]).floatValue())});
        objectArray6[0] = "EspImageUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray7[2] = l;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Texture";
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = callSite.getSampler();
        objectArray8[2] = l;
        objectArray8[1] = callSite.getTextureView();
        objectArray8[0] = "u_Image";
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l3;
        ClientComponent77.d(objectArray4).e(objectArray5).e(objectArray6).f(objectArray7).f(objectArray8).a(objectArray9);
        ClientComponent76.a = false;
    }

    public void j(Object[] objectArray) {
        AbstractTexture abstractTexture;
        boolean bl;
        long l;
        long l2;
        long l3;
        float f;
        float f2;
        block5: {
            boolean bl2;
            block6: {
                long l4 = (Long)objectArray[0];
                bl2 = (Boolean)objectArray[1];
                f2 = ((Float)objectArray[2]).floatValue();
                f = ((Float)objectArray[3]).floatValue();
                long l5 = l4 = h ^ l4;
                long l6 = l5 ^ 0x50B9ACC0B7C9L;
                l3 = l5 ^ 0x3CE63413B0B0L;
                l2 = l5 ^ 0x4B6DE0244264L;
                l = l5 ^ 0x54E3B003B12EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6863195602207731106L, (long)l4);
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    bl = this.a(objectArray2);
                    if (callSite != false) break block5;
                    if (bl) break block6;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-6736081468866085738L, (long)l4);
                }
                return;
            }
            bl = bl2;
        }
        if (!bl) {
            return;
        }
        try {
            abstractTexture = WorldESPsRenderPass.l.getTextureManager().getTexture(ItemFeatureRenderer.ENCHANTED_GLINT_ARMOR);
            abstractTexture.getTextureView();
        }
        catch (Exception exception) {
            return;
        }
        long l7 = (long)((double)Util.getMillis() * (Double)WorldESPsRenderPass.l.options.glintSpeed().get() * (double)f * 8.0);
        float f3 = (float)(l7 % 110000L) / 110000.0f;
        float f4 = (float)(l7 % 30000L) / 30000.0f;
        ClientComponent76.a = true;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l2;
        objectArray3[2] = ClientHelper5.a;
        objectArray3[1] = EspPipelineHelper.w;
        objectArray3[0] = WorldESPsRenderPass.l.gameRenderer.mainRenderTarget();
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = TextComponent5.d.writeUniform((DynamicUniformStorage.DynamicUniform)new DynamicUniformImpl9(WorldESPsRenderPass.l.getWindow().getWidth(), WorldESPsRenderPass.l.getWindow().getHeight()));
        objectArray4[0] = "SizeUBO";
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = Float.valueOf(f2);
        objectArray5[1] = Float.valueOf(f4);
        objectArray5[0] = Float.valueOf(f3);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = GlintUniformHelper.a(objectArray5);
        objectArray6[0] = "GlintUBO";
        Object[] objectArray7 = new Object[4];
        objectArray7[3] = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
        objectArray7[2] = l;
        objectArray7[1] = this.a.getColorTextureView();
        objectArray7[0] = "u_Mask";
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = abstractTexture.getSampler();
        objectArray8[2] = l;
        objectArray8[1] = abstractTexture.getTextureView();
        objectArray8[0] = "u_GlintTexture";
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l3;
        ClientComponent77.d(objectArray3).e(objectArray4).e(objectArray6).f(objectArray7).f(objectArray8).a(objectArray9);
        ClientComponent76.a = false;
    }

    @Override
    public void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l;
        long l3 = l2 ^ 0x28BCF6AD485AL;
        long l4 = l2 ^ 0L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l4;
        objectArray2[1] = n2;
        objectArray2[0] = n;
        super.e(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l3;
        objectArray3[1] = n2;
        objectArray3[0] = n;
        this.g.i(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)1659672462832575895L, (long)l);
            
            bl = this.b.equals(EspPipelineHelper.s);
            if (callSite != false) return bl;
        
            if (!bl) break block5;
            return ModuleHelper4.o;
        }
        bl = ModuleHelper4.n;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block31: {
            block30: {
                block28: {
                    block29: {
                        var2_2 = (ClientComponent77)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        v0 = var3_3;
                        var5_4 = v0 ^ 79420729528541L;
                        var7_5 = v0 ^ 59955124391719L;
                        var9_6 = v0 ^ 101527519969520L;
                        var11_7 = v0 ^ 118531408413110L;
                        var13_8 = ZkmStringPool.a("r", (long)5931883589142736414L, (long)var3_3);
                        
                        v1 = var2_2;
                        v2 = "EspUBO";
                        v3 /* !! */  = Shader.x.A.a(new Object[0]);
                        if (var13_8 == false) break block28;
                    
                        {
                            if (v3 /* !! */  <= ((LowMediumMode)Shader.x.B.a()).minRadius) break block29;
                        }
                        v6 = new Object[1];
                        v6[0] = var5_4;
                        v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)((LowMediumMode)Shader.x.B.a()), (Object)v6, (long)6048588486636403346L, (long)var3_3);
                        break block28;
                    }
                    v3 /* !! */  = 0;
                }
                
                cfr_temp_0 = Shader.x.C.a(new Object[0]).floatValue() - 0.0f;
                v7 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                if (var13_8 == false) break block30;
            
                {
                    if (v7 > 0) ** GOTO lbl-1000
                    ** if (Shader.x.D.a((Object[])new Object[0]).intValue() <= 0) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v7 = Shader.x.A.a(new Object[0]) + 1;
                    ** GOTO lbl52
                }
lbl-1000:
                // 1 sources

                {
                    v7 = (float)false;
                }
            }
            
            v12 = Shader.x.A.a(new Object[0]) + 1;
            v13 = Shader.x.C.a(new Object[0]).floatValue();
            if (var13_8 == false) break block31;
        
            {
                v13 = v13 > 0.0f ? Shader.x.C.a(new Object[0]).floatValue() : 10000.0f;
            }
        }
        
        v16 = new Object[6];
        v16[5] = Float.valueOf(Shader.x.y.a(new Object[0]).floatValue());
        v16[4] = Float.valueOf(Shader.x.z.a(new Object[0]).floatValue());
        v16[3] = Float.valueOf(v13);
        v16[2] = v12;
        v16[1] = (int)v7;
        v16[0] = v3 /* !! */ ;
        v17 = new Object[2];
        v17[1] = WorldEspUniformHelper.a(v16);
        v17[0] = v2;
        v18 = v1.e(v17);
        if (var13_8 == false) return;
    
        {
            if (this.b != EspPipelineHelper.s) return;
        }
        v21 = new Object[1];
        v21[0] = var7_5;
        v22 = new Object[1];
        v22[0] = var9_6;
        v23 = new Object[4];
        v23[3] = ClientComponent70.a(v22);
        v23[2] = var11_7;
        v23[1] = ClientComponent70.a(v21);
        v23[0] = "u_Gradient";
        v18 = var2_2.f(v23);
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

