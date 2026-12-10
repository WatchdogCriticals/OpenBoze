/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.Lighting$Entry
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.render.pip.PictureInPictureRenderer
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.blockentity.BannerRenderer
 *  net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.client.resources.model.sprite.SpriteGetter
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.entity.BannerPatternLayers
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.PictureInPictureRenderStateImpl;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public class BannerRenderer2
extends PictureInPictureRenderer
implements MinecraftAccessor {
    private final SpriteGetter a;
    private static final long b = 49933986374461L;
    private static final long d;

    public BannerRenderer2(SpriteGetter spriteGetter) {
        this.a = spriteGetter;
    }

    public Class getRenderStateClass() {
        return PictureInPictureRenderStateImpl.class;
    }

    public void a(Object[] objectArray) {
        PictureInPictureRenderStateImpl pictureInPictureRenderStateImpl = (PictureInPictureRenderStateImpl)objectArray[0];
        PoseStack poseStack = (PoseStack)objectArray[1];
        SubmitNodeCollector submitNodeCollector = (SubmitNodeCollector)objectArray[2];
        long l = (Long)objectArray[3];
        l = b ^ l;
        BannerRenderer2.l.gameRenderer.lighting().setupFor(Lighting.Entry.ITEMS_FLAT);
        poseStack.translate(0.0f, 0.25f, 0.0f);
        BannerRenderer.submitPatterns((SpriteGetter)this.a, (PoseStack)poseStack, (SubmitNodeCollector)submitNodeCollector, (int)((int)d), (int)OverlayTexture.NO_OVERLAY, (Model)ZkmStringPool.a("\u00fd", (Object)pictureInPictureRenderStateImpl, (long)6178881645135969339L, (long)l), (Object)Float.valueOf(0.0f), (boolean)true, (DyeColor)ZkmStringPool.a("\u00fd", (Object)pictureInPictureRenderStateImpl, (long)6164797309080231077L, (long)l), (BannerPatternLayers)ZkmStringPool.a("\u00fd", (Object)pictureInPictureRenderStateImpl, (long)6132548697671316078L, (long)l), null);
    }

    public String getTextureLabel() {
        return "banner-tooltip";
    }

    public void renderToTexture(PictureInPictureRenderState pictureInPictureRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector) {
        long l = b ^ 0xC65BACB985FL;
        long l2 = l ^ 0x52030152C9FCL;
        Object[] objectArray = new Object[4];
        objectArray[3] = l2;
        objectArray[2] = submitNodeCollector;
        objectArray[1] = poseStack;
        objectArray[0] = (PictureInPictureRenderStateImpl)pictureInPictureRenderState;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4886053718856378631L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = b ^ 0x4827090B389CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1253980817182027685L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

