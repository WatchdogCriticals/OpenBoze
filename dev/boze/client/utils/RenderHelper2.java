/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.SubmitNodeCollector
 *  net.minecraft.client.renderer.SubmitNodeStorage
 *  net.minecraft.client.renderer.entity.state.LivingEntityRenderState
 *  net.minecraft.client.renderer.feature.FeatureRenderDispatcher
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.instances.impl.VertexConsumerImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.utils.state.LongState6;
import dev.boze.client.utils.state.StringState9;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class RenderHelper2 {
    private static final PoseStack a;
    public static boolean b;
    public static boolean c;
    private static final SubmitNodeStorage d;
    private static final FeatureRenderDispatcher e;
    private static final long g;

    public static void a(Object[] objectArray) {
        Jo8AebRenderHelper jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        Entity entity = (Entity)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        boolean bl = (Boolean)objectArray[4];
        LinesTrianglesMode2 linesTrianglesMode2 = (LinesTrianglesMode2)((Object)objectArray[5]);
        long l = (Long)objectArray[6];
        long l2 = (l = g ^ l) ^ 0x6CD95981F0A6L;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = linesTrianglesMode2;
        objectArray2[7] = bl;
        objectArray2[6] = l2;
        objectArray2[5] = Float.valueOf(stringState9.d);
        objectArray2[4] = Float.valueOf(stringState9.c);
        objectArray2[3] = stringState9.b;
        objectArray2[2] = entity;
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = jo8AebRenderHelper;
        RenderHelper2.b(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        block34: {
            block36: {
                block35: {
                    block29: {
                        block24: {
                            block25: {
                                block30: {
                                    block28: {
                                        block27: {
                                            var3_1 = (Jo8AebRenderHelper)var0[0];
                                            var2_2 = ((Float)var0[1]).floatValue();
                                            var1_3 = (Entity)var0[2];
                                            var5_4 = (ClientComponent79)var0[3];
                                            var8_5 = ((Float)var0[4]).floatValue();
                                            var9_6 = ((Float)var0[5]).floatValue();
                                            var6_7 = (Long)var0[6];
                                            var4_8 = (Boolean)var0[7];
                                            var10_9 = (LinesTrianglesMode2)var0[8];
                                            var6_7 = RenderHelper2.g ^ var6_7;
                                            var11_10 = ZkmStringPool.a("r", (long)558668435007412140L, (long)var6_7);
                                            if (Minecraft.getInstance().level.tickRateManager().isFrozen()) {
                                                var2_2 = 1.0f;
                                            }
                                            var12_11 = var1_3.xOld;
                                            var14_12 = var1_3.yOld;
                                            var16_13 = var1_3.zOld;
                                            v0 = var12_11;
                                            v1 = 0.0;
                                            if (var11_10 != false) break block24;
                                            {
                                                catch (MatchException v2) {
                                                    throw ZkmStringPool.a("r", (Object)v2, (long)556556082835422702L, (long)var6_7);
                                                }
                                            }
                                            if (v0 != v1) break block25;
                                            v3 = var14_12;
                                            v4 = 0.0;
                                            break block27;
                                            catch (MatchException v5) {
                                                throw ZkmStringPool.a("r", (Object)v5, (long)556556082835422702L, (long)var6_7);
                                            }
                                        }
                                        if (v3 != v4) break block25;
                                        break block28;
                                        catch (MatchException v6) {
                                            throw ZkmStringPool.a("r", (Object)v6, (long)556556082835422702L, (long)var6_7);
                                        }
                                    }
                                    
                                    v7 = var16_13;
                                    if (var6_7 < 0L) break block29;
                                    if (v7 != 0.0) break block25;
                                    break block30;
                                    catch (MatchException v8) {
                                        throw ZkmStringPool.a("r", (Object)v8, (long)556556082835422702L, (long)var6_7);
                                    }
                                
                                }
                                var12_11 = var1_3.getX();
                                var14_12 = var1_3.getY();
                                var16_13 = var1_3.getZ();
                            }
                            v0 = var2_2;
                            v1 = var12_11;
                        }
                        v7 = Mth.lerp((double)v0, (double)v1, (double)var1_3.getX());
                    }
                    var18_14 = v7;
                    var20_15 = Mth.lerp((double)var2_2, (double)var14_12, (double)var1_3.getY());
                    var22_16 = Mth.lerp((double)var2_2, (double)var16_13, (double)var1_3.getZ());
                    RenderHelper2.b = true;
                    RenderHelper2.c = var4_8;
                    try {
                        block32: {
                            block31: {
                                var24_17 = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(var1_3);
                                var25_18 = var24_17.createRenderState(var1_3, var2_2);
                                var25_18.isInvisible = false;
                                v10 = var25_18;
                                if (var11_10 != false) break block31;
                                {
                                    catch (MatchException v11) {
                                        throw ZkmStringPool.a("r", (Object)v11, (long)556556082835422702L, (long)var6_7);
                                    }
                                }
                                
                                if (!(v10 instanceof LivingEntityRenderState)) break block32;
                                v10 = var25_18;
                            
                            }
                            var26_19 = (LivingEntityRenderState)v10;
                            var26_19.isInvisibleToPlayer = false;
                        }
                        var26_19 = var24_17.getRenderOffset(var25_18);
                        var18_14 += var26_19.x;
                        var20_15 += var26_19.y;
                        var22_16 += var26_19.z;
                        v13 = new Object[8];
                        v13[7] = var10_9;
                        v13[6] = Float.valueOf(var9_6);
                        v13[5] = Float.valueOf(var8_5);
                        v13[4] = var5_4;
                        v13[3] = var22_16;
                        v13[2] = var20_15;
                        v13[1] = var18_14;
                        v13[0] = var3_1;
                        VertexConsumerImpl.a(v13);
                        var24_17.submit(var25_18, RenderHelper2.a, (SubmitNodeCollector)RenderHelper2.d, Minecraft.getInstance().gameRenderer.gameRenderState().levelRenderState.cameraRenderState);
                        RenderHelper2.e.renderAllFeatures(RenderHelper2.d);
                    }
                    finally {
                        RenderHelper2.c = false;
                        RenderHelper2.b = false;
                        RenderHelper2.d.submitsPerOrder.clear();
                    }
                    
                    v14 = var11_10;
                    if (var6_7 > 0L) {
                        if (v14 == false) break block34;
                        v14 = ZkmStringPool.a("r", (long)390974736383991525L, (long)var6_7);
                    }
                    if (v14 == false) break block35;
                    ** GOTO lbl120
                
                }
                v16 = true;
            }
            ZkmStringPool.a("r", (boolean)v16, (long)410593696808437555L, (long)var6_7);
        }
    }

    static {
        g = 25013653150168L;
        long l = g ^ 0x44FA35A4B7AFL;
        long l2 = l ^ 0x6DF4AD68F212L;
        a = new PoseStack();
        d = new SubmitNodeStorage();
        ZkmStringPool.a("r", (boolean)false, (long)-6281631391811488435L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        e = new FeatureRenderDispatcher(LongState6.a(objectArray), Minecraft.getInstance().getModelManager(), Minecraft.getInstance().getAtlasManager(), Minecraft.getInstance().font, Minecraft.getInstance().gameRenderer.gameRenderState());
    }
}

