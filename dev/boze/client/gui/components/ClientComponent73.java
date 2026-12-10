/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  org.joml.Matrix3x2fStack
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.enums.RgbaHsbaMode;
import dev.boze.client.gui.components.ClientComponent72;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.renderer.GuiUniformRenderPass;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

public class ClientComponent73
implements MinecraftAccessor {
    public static FloatState5 a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block121: {
            block118: {
                block119: {
                    block117: {
                        block124: {
                            block116: {
                                block115: {
                                    block114: {
                                        block113: {
                                            block123: {
                                                block112: {
                                                    block122: {
                                                        block111: {
                                                            var2_1 = (Long)var0[0];
                                                            var1_2 = (GuiGraphicsExtractor)var0[1];
                                                            v0 = var2_1 = ClientComponent73.b ^ var2_1;
                                                            var4_3 = v0 ^ 99243567953864L;
                                                            var6_4 = v0 ^ 50640724300114L;
                                                            var8_5 = v0 ^ 118569548083926L;
                                                            var10_6 = v0 ^ 51111896912114L;
                                                            var12_7 = v0 ^ 37900301818664L;
                                                            var14_8 = v0 ^ 119589164036157L;
                                                            var16_9 = v0 ^ 112639083218583L;
                                                            var18_10 = v0 ^ 105215885627644L;
                                                            var20_11 = v0 ^ 29048637736534L;
                                                            var22_12 = ZkmStringPool.a("r", (long)5038816066686925532L, (long)var2_1);
                                                            
                                                            v1 = ClientComponent73.l.gui.screen() instanceof ClickGuiScreen;
                                                        
                                                            {
                                                                if (!v1) break block111;
                                                            }
                                                            
                                                            if (!ClickGuiScreen.j.k) break block111;
                                                        
                                                            v5 = true;
                                                            break block122;
                                                        }
                                                        v5 = false;
                                                    }
                                                    var23_13 = v5;
                                                    
                                                    v6 = ClientComponent73.l.gui.screen() instanceof ClickGuiScreen;
                                                
                                                    {
                                                        if (!v6) break block112;
                                                    }
                                                    
                                                    if (ClickGuiScreen.j.k) break block112;
                                                
                                                    v10 = true;
                                                    break block123;
                                                }
                                                v10 = false;
                                            }
                                            var24_14 = v10;
                                            
                                            if (ClientComponent73.l.options == null) {
                                                return;
                                            }
                                        
                                            
                                            v12 = var24_14;
                                        
                                            {
                                                if (!v12) break block113;
                                                ** if (Gui.x.aN.a().booleanValue()) goto lbl-1000
                                            }
lbl75:
                                            // 1 sources

                                            return;
lbl-1000:
                                            // 1 sources

                                            {
                                                break block114;
                                            }
                                        }
                                        
                                        
                                        if (!ClientComponent73.l.gui.hud.isHidden()) break block114;
                                    
                                    
                                        {
                                            if (var23_13) break block114;
                                        }
                                        return;
                                    }
                                    
                                    
                                    if (var23_13) break block115;
                                
                                
                                    {
                                        if (HUD.x.y.a().booleanValue()) break block115;
                                    }
                                    return;
                                }
                                var25_15 = false;
                                for (Iterator<E> var27_18 : ZkmStringPool.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
                                    
                                    
                                    v22 = var27_18 instanceof Scale;
                                
                                
                                    {
                                        if (!v22) continue;
                                    }
                                    
                                    if (ZkmStringPool.a("\u00fd", (Object)var27_18, (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
                                
                                    var25_15 = true;
                                    
                                    break;
                                
                                }
                                
                                if (!var25_15) {
                                    return;
                                }
                            
                                v29 = new Object[1];
                                v29[0] = var4_3;
                                ClientComponent72.h.a(v29);
                                
                                if (!HUD.x.ak.a().booleanValue()) break block116;
                            
                                
                                if (var23_13) break block116;
                            
                                v32 = true;
                                break block124;
                            }
                            v32 = false;
                        }
                        var26_17 = v32;
                        
                        if (!var26_17) break block117;
                    
                        var27_18 = RenderSystem.getModelViewStack();
                        var27_18.pushMatrix();
                        var27_18.translate(ClientComponent72.h.a(new Object[0]), ClientComponent72.h.b(new Object[0]), 0.0f);
                        var28_19 /* !! */  = var1_2.pose();
                        var28_19 /* !! */ .pushMatrix();
                        var28_19 /* !! */ .translate(ClientComponent72.h.a(new Object[0]), ClientComponent72.h.b(new Object[0]));
                    }
                    TtfGuiHelper.a(new Object[]{GuihudMode.HUD});
                    FloatState5.c(new Object[0]);
                    v34 = new Object[1];
                    v34[0] = var16_9;
                    v35 = new Object[2];
                    v35[1] = var18_10;
                    v35[0] = (double)HUD.x.A.a(new Object[0]);
                    ClientAccessor23.a(v34).k(v35);
                    
                    
                    if (!HUD.x.ac.a().booleanValue()) break block118;
                
                    v37 = HUD.x.aa.a();
                
                    
                    
                    if (!v37) {
                    }
                    ** GOTO lbl-1000
                
                    v40 = ClientComponent73.l.gui.screen() instanceof ClickGuiScreen;
                
                    
                    if (!v40) break block118;
                
lbl-1000:
                    // 2 sources

                    {
                        if (ClientComponent73.a != null) break block119;
                    }
                    ClientComponent73.a = new FloatState5(RgbaHsbaMode.RGBA);
                }
                v45 = new Object[1];
                v45[0] = var6_4;
                ClientComponent73.a.u(v45);
            }
            for (Matrix3x2fStack var28_19 : ZkmStringPool.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
                
                
                v46 = var28_19 /* !! */  instanceof Scale;
            
            
                if (!v46 || ZkmStringPool.a("\u00fd", (Object)var28_19 /* !! */ , (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
                v50 = new Object[1];
                v50[0] = var16_9;
                var29_20 = ClientAccessor23.a(v50).c(new Object[0]);
                v51 = new Object[1];
                v51[0] = var16_9;
                v52 = new Object[1];
                v52[0] = var29_20 * ((Scale)var28_19 /* !! */ ).x.a(new Object[0]);
                ClientAccessor23.a(v51).m(v52);
                v53 = new Object[2];
                v53[1] = var1_2;
                v53[0] = var20_11;
                ZkmStringPool.a("\u00fd", (Object)((Scale)var28_19 /* !! */ ), (Object)v53, (long)4928454384097801839L, (long)var2_1);
                v54 = new Object[1];
                v54[0] = var16_9;
                v55 = new Object[1];
                v55[0] = var29_20;
                ClientAccessor23.a(v54).m(v55);
            }
            
            
            if (!HUD.x.ac.a().booleanValue()) break block121;
        
            v57 = HUD.x.aa.a();
        
            
            
            if (!v57) {
            }
            ** GOTO lbl284
        
            v60 = ClientComponent73.l.gui.screen() instanceof ClickGuiScreen;
        
            
            if (!v60) break block121;
lbl284:
            // 2 sources

            v62 = new Object[1];
            v62[0] = var8_5;
            ClientComponent73.b(v62);
        
        }
        for (Matrix3x2fStack var28_19 : ZkmStringPool.a("r", (Object)new Object[0], (long)4982233449940602946L, (long)var2_1).a) {
            
            v64 /* !! */  = var28_19 /* !! */ ;
        
            {
                if (!(v64 /* !! */  instanceof ClientAccessor18)) continue;
            }
            var29_21 = (ClientAccessor18)var28_19 /* !! */ ;
            
            if (ZkmStringPool.a("\u00fd", (Object)var28_19 /* !! */ , (Object)new Object[0], (long)5093247457480175411L, (long)var2_1) == false) continue;
            v67 = new Object[2];
            v67[1] = var1_2;
            v67[0] = var14_8;
            ZkmStringPool.a("\u00fd", (Object)var29_21, (Object)v67, (long)5100119734414620425L, (long)var2_1);
        
        }
        
        v69 = new Object[1];
        v69[0] = var10_6;
        FloatState5.d(v69);
        v70 = new Object[1];
        v70[0] = var16_9;
        v71 = new Object[2];
        v71[1] = var12_7;
        v71[0] = var1_2;
        ClientAccessor23.a(v70).o(v71);
        v72 = var26_17;
    
        
        if (v72) {
            var1_2.pose().popMatrix();
            RenderSystem.getModelViewStack().popMatrix();
        }
    
        TtfGuiHelper.a(new Object[]{GuihudMode.WORLD});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block21: {
            GuiUniformRenderPass guiUniformRenderPass;
            boolean bl;
            long l;
            long l2;
            block22: {
                block23: {
                    boolean bl2;
                    CallSite callSite;
                    block20: {
                        l2 = (Long)objectArray[0];
                        l = (l2 = b ^ l2) ^ 0x52EA0F34406FL;
                        callSite = ZkmStringPool.a("r", (long)-4946613182018403221L, (long)l2);
                        
                        bl = HUD.x.ac.a();
                        if (callSite != null) break block20;
                    
                        {
                            if (!bl) break block21;
                        }
                        bl = HUD.x.aa.a();
                    }
                    
                    if (callSite != null) break block22;
                
                    {
                        if (bl) break block23;
                        bl2 = ClientComponent73.l.gui.screen() instanceof ClickGuiScreen;
                    }
                    if (!bl2) break block21;
                }
                bl = HUD.x.ad.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            guiUniformRenderPass = bl ? ModuleHelper4.h : ModuleHelper4.g;
        
            GuiUniformRenderPass guiUniformRenderPass2 = guiUniformRenderPass;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            guiUniformRenderPass2.h(objectArray2);
        }
    }

    static {
        b = 11916322507873L;
    }
}

