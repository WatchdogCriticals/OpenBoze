/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.vertex.PoseStack
 */
package dev.boze.client.instances.impl;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.api.internal.interfaces.IWorldRender;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WorldRenderImpl
implements IWorldRender {
    private final Jo8AebRenderHelper a;
    private boolean b;
    private static final long c = 59203213073523L;
    private static final Map f = new HashMap(13);

    public WorldRenderImpl() {
        long l = c ^ 0x2BB0A0F280B0L;
        long l2 = l ^ 0x6E051CE1ED6EL;
        this.a = new Jo8AebRenderHelper(false, l2, true);
        this.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void start() {
        block5: {
            WorldRenderImpl worldRenderImpl;
            block6: {
                long l = c ^ 0x7EFF212A9F57L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8679809800883477987L, (long)l);
                try {
                    worldRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8793758396131858369L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8793758396131858369L, (long)l);
                    }
                }
                if (!worldRenderImpl.b) break block6;
                throw new RuntimeException("World rendering session already started");
            }
            worldRenderImpl = this;
        }
        worldRenderImpl.b = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void draw(PoseStack poseStack, RenderTarget renderTarget) {
        block5: {
            WorldRenderImpl worldRenderImpl;
            long l;
            block6: {
                long l2 = c ^ 0x5D279F0D68CFL;
                l = l2 ^ 0x639D9DCF2A63L;
                CallSite callSite = ZkmStringPool.a("r", (long)8075865772947477893L, (long)l2);
                try {
                    worldRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)8245642921552142247L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8245642921552142247L, (long)l2);
                    }
                }
                if (worldRenderImpl.b) break block6;
                throw new RuntimeException("World rendering session not started");
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = renderTarget;
            objectArray[0] = poseStack;
            this.a.d(objectArray);
            worldRenderImpl = this;
        }
        worldRenderImpl.b = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void boxLines(ClientColor clientColor, float f, double d, double d2, double d3, double d4, double d5, double d6, float f2) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = c ^ 0xA6F734E6D23L;
            l = l2 ^ 0x732DD3FE328EL;
            CallSite callSite = ZkmStringPool.a("r", (long)8502631621072392297L, (long)l2);
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8611515549330397771L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8611515549330397771L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)8611515549330397771L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)8611515549330397771L, (long)l2);
        }
        float f3 = 1.0f - Math.max(0.0f, f2);
        float f4 = 1.0f + Math.min(0.0f, f2);
        Object[] objectArray = new Object[11];
        objectArray[10] = 0;
        objectArray[9] = Float.valueOf(f * f4);
        objectArray[8] = Float.valueOf(f * f3);
        objectArray[7] = stringState.a(new Object[0]);
        objectArray[6] = d6;
        objectArray[5] = l;
        objectArray[4] = d5;
        objectArray[3] = d4;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        this.a.m(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void boxSides(ClientColor clientColor, float f, double d, double d2, double d3, double d4, double d5, double d6, float f2) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = c ^ 0x4470925DC5EEL;
            l = l2 ^ 0x5F67B4234203L;
            CallSite callSite = ZkmStringPool.a("r", (long)-2507901949121808220L, (long)l2);
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2355538891214884218L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2355538891214884218L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2355538891214884218L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2355538891214884218L, (long)l2);
        }
        float f3 = 1.0f - Math.max(0.0f, f2);
        float f4 = 1.0f + Math.min(0.0f, f2);
        Object[] objectArray = new Object[11];
        objectArray[10] = 0;
        objectArray[9] = Float.valueOf(f * f4);
        objectArray[8] = l;
        objectArray[7] = Float.valueOf(f * f3);
        objectArray[6] = stringState.a(new Object[0]);
        objectArray[5] = d6;
        objectArray[4] = d5;
        objectArray[3] = d4;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        this.a.j(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void side(ClientColor clientColor, float f, byte by, double d, double d2, double d3, double d4, double d5, double d6) {
        int n;
        StringState stringState;
        long l;
        block29: {
            int n2;
            int n3;
            long l2;
            block28: {
                block27: {
                    block26: {
                        block25: {
                            block24: {
                                boolean bl;
                                block23: {
                                    boolean bl2;
                                    l2 = c ^ 0x247792380892L;
                                    l = l2 ^ 0x1979286DF53FL;
                                    CallSite callSite = ZkmStringPool.a("r", (long)1174951809063613912L, (long)l2);
                                    try {
                                        bl2 = this.b;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                                        }
                                        catch (RuntimeException runtimeException2) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)1311411556556292090L, (long)l2);
                                        }
                                    }
                                    if (bl2) break block23;
                                    throw new RuntimeException("World rendering session not started");
                                }
                                try {
                                    bl = clientColor instanceof StringState;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                                }
                                if (!bl) return;
                                stringState = (StringState)clientColor;
                                try {
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                                }
                                n = 0;
                                try {
                                    if (by == 2) break block24;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                                }
                                n |= 2;
                            }
                            try {
                                if (by == 4) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                            }
                            n |= 4;
                        }
                        try {
                            if (by == 8) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                        }
                        n |= 8;
                    }
                    try {
                        if (by == 16) break block27;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                    }
                    n |= 0x10;
                }
                try {
                    if (by == 32) break block28;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                }
                n |= 0x20;
            }
            try {
                try {
                    if (by == 64) break block29;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
                }
                n3 = n;
                n2 = 64;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1311411556556292090L, (long)l2);
            }
            n = n3 | n2;
        }
        Object[] objectArray = new Object[10];
        objectArray[9] = n;
        objectArray[8] = Float.valueOf(f);
        objectArray[7] = stringState.a(new Object[0]);
        objectArray[6] = d6;
        objectArray[5] = d5;
        objectArray[4] = d4;
        objectArray[3] = d3;
        objectArray[2] = l;
        objectArray[1] = d2;
        objectArray[0] = d;
        this.a.i(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void line(ClientColor clientColor, float f, double d, double d2, double d3, double d4, double d5, double d6) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = c ^ 0x72FFF424FE8EL;
            l = l2 ^ 0x7CEA6E6A76B6L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1850395633799887932L, (long)l2);
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2004304880218551834L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2004304880218551834L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2004304880218551834L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2004304880218551834L, (long)l2);
        }
        Object[] objectArray = new Object[10];
        objectArray[9] = Float.valueOf(f);
        objectArray[8] = Float.valueOf(f);
        objectArray[7] = stringState.a(new Object[0]);
        objectArray[6] = d6;
        objectArray[5] = l;
        objectArray[4] = d5;
        objectArray[3] = d4;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        this.a.p(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void triangle(ClientColor clientColor, float f, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = c ^ 0x7ABBBFF90165L;
            l = l2 ^ 0xF3B9EEBEE37L;
            CallSite callSite = ZkmStringPool.a("r", (long)1853542124359875631L, (long)l2);
            try {
                bl2 = this.b;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)2000811068407952909L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2000811068407952909L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("World rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2000811068407952909L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2000811068407952909L, (long)l2);
        }
        Object[] objectArray = new Object[12];
        objectArray[11] = Float.valueOf(f);
        objectArray[10] = stringState.a(new Object[0]);
        objectArray[9] = d9;
        objectArray[8] = l;
        objectArray[7] = d8;
        objectArray[6] = d7;
        objectArray[5] = d6;
        objectArray[4] = d5;
        objectArray[3] = d4;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        this.a.q(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void shaderBoxSides(ClientColor var1_1, float var2_2, double var3_3, double var5_4, double var7_5, double var9_6, double var11_7, double var13_8, float var15_9) {
        block9: {
            block8: {
                v0 = var16_10 = WorldRenderImpl.c ^ 92178079227966L;
                var18_11 = v0 ^ 120331741245711L;
                var20_12 = v0 ^ 19534779015562L;
                var22_13 = v0 ^ 97672737095782L;
                var24_14 = v0 ^ 80001413523411L;
                var26_15 = v0 ^ 5897136264993L;
                var28_16 = ZkmStringPool.a("r", (long)4098895594421181812L, (long)var16_10);
                try {
                    v1 = var1_1;
                    if (var28_16 == null) break block8;
                }
                catch (RuntimeException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)4224207670027097942L, (long)var16_10);
                    }
                    catch (RuntimeException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)4224207670027097942L, (long)var16_10);
                    }
                }
                {
                    if (!(v1 instanceof StringState)) ** GOTO lbl24
                }
                v1 = var1_1;
            }
            var29_17 = (StringState)v1;
            try {
                if (var28_16 != null) break block9;
lbl24:
                // 2 sources

                return;
            }
            catch (RuntimeException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)4224207670027097942L, (long)var16_10);
            }
        }
        var30_18 = 1.0f - Math.max(0.0f, var15_9);
        var31_19 = 1.0f + Math.min(0.0f, var15_9);
        var32_20 = var29_17.a(new Object[0]);
        v5 = new Object[2];
        v5[1] = var32_20;
        v5[0] = var18_11;
        this.a(v5);
        v6 = new Object[2];
        v6[1] = var32_20;
        v6[0] = var20_12;
        v7 = new Object[1];
        v7[0] = var22_13;
        v8 = new Object[11];
        v8[10] = 0;
        v8[9] = Float.valueOf(var2_2 * var31_19);
        v8[8] = var24_14;
        v8[7] = Float.valueOf(var2_2 * var30_18);
        v8[6] = var32_20.a(v7);
        v8[5] = var13_8;
        v8[4] = var11_7;
        v8[3] = var9_6;
        v8[2] = var7_5;
        v8[1] = var5_4;
        v8[0] = var3_3;
        this.a(v6).j(v8);
        v9 = new Object[2];
        v9[1] = var26_15;
        v9[0] = var32_20;
        this.b(v9);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void shaderSide(ClientColor clientColor, float f, byte by, double d, double d2, double d3, double d4, double d5, double d6, float f2) {
        int n;
        ClientComponent79 clientComponent79;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block25: {
            int n2;
            int n3;
            long l6;
            block24: {
                block23: {
                    block22: {
                        block21: {
                            block20: {
                                ClientColor clientColor2;
                                long l7 = l6 = c ^ 0x66439F31B56AL;
                                l5 = l7 ^ 0x58E6942BA45BL;
                                l4 = l7 ^ 0x2452350AF4DEL;
                                l3 = l7 ^ 0x6D434A561532L;
                                l2 = l7 ^ 0x7D54B94F3287L;
                                l = l7 ^ 0x30CB762CC275L;
                                CallSite callSite = ZkmStringPool.a("r", (long)-5929544961761884128L, (long)l6);
                                ClientColor clientColor3 = clientColor;
                                {
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                                    }
                                }
                                try {
                                    if (!(clientColor3 instanceof StringState)) return;
                                    clientColor2 = clientColor;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                                }
                                StringState stringState = (StringState)clientColor2;
                                try {
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                                }
                                clientComponent79 = stringState.a(new Object[0]);
                                n = 0;
                                try {
                                    if (by == 2) break block20;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                                }
                                n |= 2;
                            }
                            try {
                                if (by == 4) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                            }
                            n |= 4;
                        }
                        try {
                            if (by == 8) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                        }
                        n |= 8;
                    }
                    try {
                        if (by == 16) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                    }
                    n |= 0x10;
                }
                try {
                    if (by == 32) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
                }
                n |= 0x20;
            }
            try {
                if (by == 64) break block25;
                n3 = n;
                n2 = 64;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5779433437615586814L, (long)l6);
            }
            n = n3 | n2;
        }
        float f3 = 1.0f - Math.max(0.0f, f2);
        float f4 = 1.0f + Math.min(0.0f, f2);
        Object[] objectArray = new Object[2];
        objectArray[1] = clientComponent79;
        objectArray[0] = l5;
        this.a(objectArray);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = clientComponent79;
            objectArray2[0] = l4;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            Object[] objectArray4 = new Object[11];
            objectArray4[10] = n;
            objectArray4[9] = Float.valueOf(f * f4);
            objectArray4[8] = l2;
            objectArray4[7] = Float.valueOf(f * f3);
            objectArray4[6] = clientComponent79.a(objectArray3);
            objectArray4[5] = d6;
            objectArray4[4] = d5;
            objectArray4[3] = d4;
            objectArray4[2] = d3;
            objectArray4[1] = d2;
            objectArray4[0] = d;
            this.a(objectArray2).j(objectArray4);
        }
        catch (Throwable throwable) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = clientComponent79;
            this.b(objectArray5);
            throw throwable;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = clientComponent79;
        this.b(objectArray6);
    }

    private void a(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1557800698151596040L, (long)l);
                try {
                    bl = clientComponent79 instanceof LYr4ZbCryptoHelper;
                    if (callSite == null) break block2;
                    if (!bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1721288571526003242L, (long)l);
                }
                bl = true;
            }
            ClientComponent63.a = bl;
        }
    }

    private void b(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8336166581892093478L, (long)l);
                try {
                    bl = clientComponent79 instanceof LYr4ZbCryptoHelper;
                    if (callSite == null) break block2;
                    if (!bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8200306136435940356L, (long)l);
                }
                bl = false;
            }
            ClientComponent63.a = bl;
        }
    }

    private Jo8AebRenderHelper a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[1];
        l = c ^ l;
        try {
            if (clientComponent79 instanceof LYr4ZbCryptoHelper) {
                return ModuleHelper4.b.f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5144872615753444015L, (long)l);
        }
        return ModuleHelper4.a.f;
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

