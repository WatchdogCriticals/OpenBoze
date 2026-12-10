/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.GpuFormat
 *  com.mojang.blaze3d.textures.AddressMode
 *  com.mojang.blaze3d.textures.FilterMode
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.stb.STBTTFontinfo
 *  org.lwjgl.stb.STBTTPackContext
 *  org.lwjgl.stb.STBTTPackedchar
 *  org.lwjgl.stb.STBTTPackedchar$Buffer
 *  org.lwjgl.stb.STBTruetype
 *  org.lwjgl.system.MemoryStack
 */
package dev.boze.client.utils.state;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.renderer.TextureWrapper;
import dev.boze.client.utils.state.FloatState4;
import java.lang.invoke.CallSite;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IntState4 {
    public TextureWrapper a;
    private final int b;
    private final float c;
    private final float d;
    private final FloatState4[] e;
    private static final long f = 73790603815894L;
    private static final Map i = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public IntState4(ByteBuffer byteBuffer, int n, short s, short s2, int n2) {
        IntBuffer intBuffer;
        STBTTPackedchar.Buffer buffer;
        block7: {
            long l;
            long l2 = l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)s2 << 48 >>> 48) ^ f;
            long l3 = l2 ^ 0x662F43F42E68L;
            long l4 = l2 ^ 0x407F59B99CE2L;
            this.b = n2;
            STBTTFontinfo sTBTTFontinfo = STBTTFontinfo.create();
            STBTruetype.stbtt_InitFont((STBTTFontinfo)sTBTTFontinfo, (ByteBuffer)byteBuffer);
            this.e = new FloatState4[128];
            CallSite callSite = ZkmStringPool.a("r", (long)7899239828664482455L, (long)l);
            buffer = STBTTPackedchar.create((int)this.e.length);
            ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer((int)0x400000);
            STBTTPackContext sTBTTPackContext = STBTTPackContext.create();
            STBTruetype.stbtt_PackBegin((STBTTPackContext)sTBTTPackContext, (ByteBuffer)byteBuffer2, (int)2048, (int)2048, (int)0, (int)1);
            STBTruetype.stbtt_PackSetOversampling((STBTTPackContext)sTBTTPackContext, (int)2, (int)2);
            STBTruetype.stbtt_PackFontRange((STBTTPackContext)sTBTTPackContext, (ByteBuffer)byteBuffer, (int)0, (float)n2, (int)32, (STBTTPackedchar.Buffer)buffer);
            STBTruetype.stbtt_PackEnd((STBTTPackContext)sTBTTPackContext);
            this.a = new TextureWrapper(2048, 2048, GpuFormat.R8_UNORM, l3, FilterMode.LINEAR, FilterMode.LINEAR, AddressMode.CLAMP_TO_EDGE);
            Object[] objectArray = new Object[2];
            objectArray[1] = byteBuffer2;
            objectArray[0] = l4;
            this.a.a(objectArray);
            CallSite callSite2 = callSite;
            this.c = STBTruetype.stbtt_ScaleForPixelHeight((STBTTFontinfo)sTBTTFontinfo, (float)n2);
            MemoryStack memoryStack = MemoryStack.stackPush();
            try {
                intBuffer = memoryStack.mallocInt(1);
                STBTruetype.stbtt_GetFontVMetrics((STBTTFontinfo)sTBTTFontinfo, (IntBuffer)intBuffer, null, null);
                this.d = intBuffer.get(0);
                if (memoryStack == null) break block7;
            }
            catch (Throwable throwable) {
                try {
                    if (memoryStack == null) throw throwable;
                }
                catch (Throwable throwable2) {
                    throw ZkmStringPool.a("r", (Object)throwable2, (long)7909709242211449448L, (long)l);
                }
                try {
                    memoryStack.close();
                    throw throwable;
                }
                catch (Throwable throwable3) {
                    throwable.addSuppressed(throwable3);
                }
                throw throwable;
            }
            memoryStack.close();
        }
        int n3 = 0;
        while (n3 < this.e.length) {
            intBuffer = (STBTTPackedchar)buffer.get(n3);
            float f = 4.8828125E-4f;
            float f2 = 4.8828125E-4f;
            this.e[n3] = new FloatState4(intBuffer.xoff(), intBuffer.yoff(), intBuffer.xoff2(), intBuffer.yoff2(), (float)intBuffer.x0() * f, (float)intBuffer.y0() * f2, (float)intBuffer.x1() * f, (float)intBuffer.y1() * f2, intBuffer.xadvance());
            ++n3;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        int n = (Integer)objectArray[2];
        l = f ^ l;
        double d = 0.0;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)1158259385741575962L, (long)l);
        while (true) {
            int n3;
            block16: {
                block15: {
                    int n4;
                    if (n2 >= n) {
                        return d;
                    }
                    n3 = string.charAt(n2);
                    
                    n4 = n3;
                
                    {
                        if (n4 < 32) break block15;
                        if (n3 <= 128) break block16;
                    }
                }
                n3 = 32;
            }
            FloatState4 floatState4 = this.e[n3 - 32];
            d += (double)floatState4.i;
            ++n2;
        }
    }

    public double b(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double c(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[4];
        long l = (Long)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        double d3 = (Double)objectArray[7];
        long l2 = l = IntState4.f ^ l;
        long l3 = l2 ^ 0x17FB7137FA51L;
        long l4 = l2 ^ 0x15C3648A553L;
        long l5 = l2 ^ 0x7415FD4F056L;
        long l6 = l2 ^ 0x2B257907180FL;
        long l7 = l2 ^ 0x191CBC2B9E2CL;
        d2 += (double)(this.d * this.c) * d3;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)5237346332835897254L, (long)l);
        while (true) {
            int n2;
            block16: {
                block15: {
                    int n3;
                    if (n >= string.length()) {
                        return d;
                    }
                    n2 = string.charAt(n);
                    
                    n3 = n2;
                
                    {
                        if (n3 < 32) break block15;
                        if (n2 <= 128) break block16;
                    }
                }
                n2 = 32;
            }
            FloatState4 floatState4 = this.e[n2 - 32];
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            clientComponent63.g(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d2 + (double)floatState4.b * d3;
            objectArray3[1] = l6;
            objectArray3[0] = d + (double)floatState4.a * d3;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (double)floatState4.f;
            objectArray4[1] = l6;
            objectArray4[0] = (double)floatState4.e;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l5;
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l7;
            objectArray6[1] = Float.valueOf(f);
            objectArray6[0] = clientComponent79.a(objectArray5);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = d2 + (double)floatState4.d * d3;
            objectArray7[1] = l6;
            objectArray7[0] = d + (double)floatState4.a * d3;
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = (double)floatState4.h;
            objectArray8[1] = l6;
            objectArray8[0] = (double)floatState4.e;
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = l5;
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = l7;
            objectArray10[1] = Float.valueOf(f);
            objectArray10[0] = clientComponent79.a(objectArray9);
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = d2 + (double)floatState4.d * d3;
            objectArray11[1] = l6;
            objectArray11[0] = d + (double)floatState4.c * d3;
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = (double)floatState4.h;
            objectArray12[1] = l6;
            objectArray12[0] = (double)floatState4.g;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l5;
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l7;
            objectArray14[1] = Float.valueOf(f);
            objectArray14[0] = clientComponent79.a(objectArray13);
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = d2 + (double)floatState4.b * d3;
            objectArray15[1] = l6;
            objectArray15[0] = d + (double)floatState4.c * d3;
            Object[] objectArray16 = new Object[3];
            objectArray16[2] = (double)floatState4.f;
            objectArray16[1] = l6;
            objectArray16[0] = (double)floatState4.g;
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l5;
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = l7;
            objectArray18[1] = Float.valueOf(f);
            objectArray18[0] = clientComponent79.a(objectArray17);
            Object[] objectArray19 = new Object[5];
            objectArray19[4] = clientComponent63.b(objectArray15).b(objectArray16).e(objectArray18).a(new Object[0]);
            objectArray19[3] = clientComponent63.b(objectArray11).b(objectArray12).e(objectArray14).a(new Object[0]);
            objectArray19[2] = clientComponent63.b(objectArray7).b(objectArray8).e(objectArray10).a(new Object[0]);
            objectArray19[1] = l4;
            objectArray19[0] = clientComponent63.b(objectArray3).b(objectArray4).e(objectArray6).a(new Object[0]);
            clientComponent63.b(objectArray19);
            d += (double)floatState4.i * d3;
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        float f2 = ((Float)objectArray[5]).floatValue();
        long l = (Long)objectArray[6];
        float f3 = ((Float)objectArray[7]).floatValue();
        float f4 = ((Float)objectArray[8]).floatValue();
        double d3 = (Double)objectArray[9];
        long l2 = l = IntState4.f ^ l;
        long l3 = l2 ^ 0x466B7854D36FL;
        long l4 = l2 ^ 0x50CC3F2B8C6DL;
        long l5 = l2 ^ 0x42E4E1FAC70AL;
        long l6 = l2 ^ 0x7AB570643131L;
        d2 += (double)(this.d * this.c) * d3;
        CallSite callSite = ZkmStringPool.a("r", (long)7030289639105885848L, (long)l);
        int n = 0;
        while (true) {
            int n2;
            block16: {
                block15: {
                    int n3;
                    if (n >= string.length()) {
                        return;
                    }
                    n2 = string.charAt(n);
                    
                    n3 = n2;
                
                    {
                        if (n3 < 32) break block15;
                        if (n2 <= 128) break block16;
                    }
                }
                n2 = 32;
            }
            FloatState4 floatState4 = this.e[n2 - 32];
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            clientComponent63.g(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d2 + (double)floatState4.b * d3;
            objectArray3[1] = l6;
            objectArray3[0] = d + (double)floatState4.a * d3;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (double)floatState4.f;
            objectArray4[1] = l6;
            objectArray4[0] = (double)floatState4.e;
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = Float.valueOf(f4);
            objectArray5[3] = l5;
            objectArray5[2] = Float.valueOf(f3);
            objectArray5[1] = Float.valueOf(f2);
            objectArray5[0] = Float.valueOf(f);
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = d2 + (double)floatState4.d * d3;
            objectArray6[1] = l6;
            objectArray6[0] = d + (double)floatState4.a * d3;
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = (double)floatState4.h;
            objectArray7[1] = l6;
            objectArray7[0] = (double)floatState4.e;
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = Float.valueOf(f4);
            objectArray8[3] = l5;
            objectArray8[2] = Float.valueOf(f3);
            objectArray8[1] = Float.valueOf(f2);
            objectArray8[0] = Float.valueOf(f);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = d2 + (double)floatState4.d * d3;
            objectArray9[1] = l6;
            objectArray9[0] = d + (double)floatState4.c * d3;
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = (double)floatState4.h;
            objectArray10[1] = l6;
            objectArray10[0] = (double)floatState4.g;
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = Float.valueOf(f4);
            objectArray11[3] = l5;
            objectArray11[2] = Float.valueOf(f3);
            objectArray11[1] = Float.valueOf(f2);
            objectArray11[0] = Float.valueOf(f);
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = d2 + (double)floatState4.b * d3;
            objectArray12[1] = l6;
            objectArray12[0] = d + (double)floatState4.c * d3;
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = (double)floatState4.f;
            objectArray13[1] = l6;
            objectArray13[0] = (double)floatState4.g;
            Object[] objectArray14 = new Object[5];
            objectArray14[4] = Float.valueOf(f4);
            objectArray14[3] = l5;
            objectArray14[2] = Float.valueOf(f3);
            objectArray14[1] = Float.valueOf(f2);
            objectArray14[0] = Float.valueOf(f);
            Object[] objectArray15 = new Object[5];
            objectArray15[4] = clientComponent63.b(objectArray12).b(objectArray13).d(objectArray14).a(new Object[0]);
            objectArray15[3] = clientComponent63.b(objectArray9).b(objectArray10).d(objectArray11).a(new Object[0]);
            objectArray15[2] = clientComponent63.b(objectArray6).b(objectArray7).d(objectArray8).a(new Object[0]);
            objectArray15[1] = l4;
            objectArray15[0] = clientComponent63.b(objectArray3).b(objectArray4).d(objectArray5).a(new Object[0]);
            clientComponent63.b(objectArray15);
            d += (double)floatState4.i * d3;
            ++n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        ClientComponent63 clientComponent63 = (ClientComponent63)objectArray[0];
        String string = (String)objectArray[1];
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[5];
        float f = ((Float)objectArray[6]).floatValue();
        float f2 = ((Float)objectArray[7]).floatValue();
        double d3 = (Double)objectArray[8];
        long l2 = l = IntState4.f ^ l;
        long l3 = l2 ^ 0xC57411A178DL;
        long l4 = l2 ^ 0x1AF00665488FL;
        long l5 = l2 ^ 0x8D8D8B403E8L;
        long l6 = l2 ^ 0x1CED6FF91D8AL;
        long l7 = l2 ^ 0x3089492AF5D3L;
        d2 += (double)(this.d * this.c) * d3;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-6524923036908572038L, (long)l);
        while (true) {
            int n2;
            block16: {
                block15: {
                    int n3;
                    if (n >= string.length()) {
                        return;
                    }
                    n2 = string.charAt(n);
                    
                    n3 = n2;
                
                    {
                        if (n3 < 32) break block15;
                        if (n2 <= 128) break block16;
                    }
                }
                n2 = 32;
            }
            FloatState4 floatState4 = this.e[n2 - 32];
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            clientComponent63.g(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = d2 + (double)floatState4.b * d3;
            objectArray3[1] = l7;
            objectArray3[0] = d + (double)floatState4.a * d3;
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = (double)floatState4.f;
            objectArray4[1] = l7;
            objectArray4[0] = (double)floatState4.e;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l6;
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l6;
            Object[] objectArray7 = new Object[5];
            objectArray7[4] = Float.valueOf(f);
            objectArray7[3] = l5;
            objectArray7[2] = Float.valueOf(f2);
            objectArray7[1] = Float.valueOf(clientComponent79.a(objectArray6).b(new Object[0]));
            objectArray7[0] = Float.valueOf(clientComponent79.a(objectArray5).a(new Object[0]));
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = d2 + (double)floatState4.d * d3;
            objectArray8[1] = l7;
            objectArray8[0] = d + (double)floatState4.a * d3;
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = (double)floatState4.h;
            objectArray9[1] = l7;
            objectArray9[0] = (double)floatState4.e;
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l6;
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l6;
            Object[] objectArray12 = new Object[5];
            objectArray12[4] = Float.valueOf(f);
            objectArray12[3] = l5;
            objectArray12[2] = Float.valueOf(f2);
            objectArray12[1] = Float.valueOf(clientComponent79.a(objectArray11).b(new Object[0]));
            objectArray12[0] = Float.valueOf(clientComponent79.a(objectArray10).a(new Object[0]));
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = d2 + (double)floatState4.d * d3;
            objectArray13[1] = l7;
            objectArray13[0] = d + (double)floatState4.c * d3;
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = (double)floatState4.h;
            objectArray14[1] = l7;
            objectArray14[0] = (double)floatState4.g;
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l6;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l6;
            Object[] objectArray17 = new Object[5];
            objectArray17[4] = Float.valueOf(f);
            objectArray17[3] = l5;
            objectArray17[2] = Float.valueOf(f2);
            objectArray17[1] = Float.valueOf(clientComponent79.a(objectArray16).b(new Object[0]));
            objectArray17[0] = Float.valueOf(clientComponent79.a(objectArray15).a(new Object[0]));
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = d2 + (double)floatState4.b * d3;
            objectArray18[1] = l7;
            objectArray18[0] = d + (double)floatState4.c * d3;
            Object[] objectArray19 = new Object[3];
            objectArray19[2] = (double)floatState4.f;
            objectArray19[1] = l7;
            objectArray19[0] = (double)floatState4.g;
            Object[] objectArray20 = new Object[1];
            objectArray20[0] = l6;
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l6;
            Object[] objectArray22 = new Object[5];
            objectArray22[4] = Float.valueOf(f);
            objectArray22[3] = l5;
            objectArray22[2] = Float.valueOf(f2);
            objectArray22[1] = Float.valueOf(clientComponent79.a(objectArray21).b(new Object[0]));
            objectArray22[0] = Float.valueOf(clientComponent79.a(objectArray20).a(new Object[0]));
            Object[] objectArray23 = new Object[5];
            objectArray23[4] = clientComponent63.b(objectArray18).b(objectArray19).d(objectArray22).a(new Object[0]);
            objectArray23[3] = clientComponent63.b(objectArray13).b(objectArray14).d(objectArray17).a(new Object[0]);
            objectArray23[2] = clientComponent63.b(objectArray8).b(objectArray9).d(objectArray12).a(new Object[0]);
            objectArray23[1] = l4;
            objectArray23[0] = clientComponent63.b(objectArray3).b(objectArray4).d(objectArray7).a(new Object[0]);
            clientComponent63.b(objectArray23);
            d += (double)floatState4.i * d3;
            ++n;
        }
    }
}

