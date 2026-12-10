/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.platform.NativeImage
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  org.lwjgl.system.MemoryUtil
 */
package dev.boze.client.renderer;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.lwjgl.system.MemoryUtil;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TextureWrapper
extends AbstractTexture {
    private static final long c = 121373945585L;
    private static final long h;

    public TextureWrapper(int n, int n2, GpuFormat gpuFormat, FilterMode filterMode, long l, FilterMode filterMode2) {
        long l2 = (l = c ^ l) ^ 0x68CD56A6B7B4L;
        this(n, n2, gpuFormat, l2, filterMode, filterMode2, AddressMode.REPEAT);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TextureWrapper(int n, int n2, GpuFormat gpuFormat, long l, FilterMode filterMode, FilterMode filterMode2, AddressMode addressMode) {
        block5: {
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)3436856981816443368L, (long)l);
            CallSite callSite2 = callSite;
            try {
                this.texture = RenderSystem.getDevice().createTexture("", (int)h, gpuFormat, n, n2, 1, 1);
                this.sampler = RenderSystem.getSamplerCache().getSampler(addressMode, addressMode, filterMode, filterMode2, false);
                this.textureView = RenderSystem.getDevice().createTextureView(this.texture);
                if (callSite2 != null) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)3354314209481990514L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)3354314209481990514L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3236332404661804637L, (long)l) == false ? 1 : 0) != 0, (long)3245364020981018504L, (long)l);
            }
        }
    }

    public int a(Object[] objectArray) {
        return this.getTexture().getWidth(0);
    }

    public int b(Object[] objectArray) {
        return this.getTexture().getHeight(0);
    }

    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ByteBuffer byteBuffer = (ByteBuffer)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x3E4F6FA69AE7L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        NativeImage nativeImage = this.a(objectArray2);
        byteBuffer.rewind();
        CallSite callSite = ZkmStringPool.a("r", (long)-7117924474444303518L, (long)l);
        MemoryUtil.memCopy((long)MemoryUtil.memAddress((ByteBuffer)byteBuffer), (long)nativeImage.getPointer(), (long)byteBuffer.remaining());
        CallSite callSite2 = callSite;
        try {
            RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.texture, nativeImage);
            nativeImage.close();
            if (ZkmStringPool.a("r", (long)-7033525869050172201L, (long)l) == false) {
                ZkmStringPool.a("r", (Object)new String[2], (long)-7069971013184435390L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7203844808514366472L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private NativeImage a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x6FF762056562L;
        if (ZkmStringPool.a("r", (long)1005548527340397486L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new String[4], (long)949708372262771598L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6897623974636119153L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                h = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

