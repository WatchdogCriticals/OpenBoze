/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.WebBlock
 */
package dev.boze.client.systems.modules.movement.speed;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.systems.modules.movement.Speed;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import net.minecraft.world.level.block.WebBlock;

public class SpeedHelper
extends ClientComponent64 {
    private float b;
    private float c;
    private float d = -420.0f;

    public SpeedHelper(Speed speed) {
        super(speed);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    @Override
    public void c(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState20 moduleState20 = (ModuleState20)objectArray[1];
    }

    @Override
    public void e(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState15 moduleState15 = (ModuleState15)objectArray[1];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void g(Object[] var1_1) {
        block101: {
            block100: {
                block99: {
                    block98: {
                        block97: {
                            block96: {
                                block95: {
                                    var4_2 = (BooleanState2)var1_1[0];
                                    var2_3 = (Long)var1_1[1];
                                    v0 = var2_3;
                                    var5_4 = v0 ^ 136799621083924L;
                                    var7_5 = v0 ^ 110321971771935L;
                                    var9_6 = v0 ^ 28319517678030L;
                                    var11_7 = v0 ^ 57193947147455L;
                                    var13_8 = v0 ^ 60369768635139L;
                                    var15_9 = v0 ^ 77196233955134L;
                                    var17_10 = v0 ^ 114815125558448L;
                                    var19_11 = v0 ^ 51717222303373L;
                                    var21_12 = ZkmStringPool.a("r", (long)-7096892680888639592L, (long)var2_3);
                                    
                                    if (SpeedHelper.l.player.isShiftKeyDown()) {
                                        return;
                                    }
                                
                                    
                                    
                                    if (this.a.E.a().booleanValue()) break block95;
                                
                                
                                    {
                                        if (SpeedHelper.l.player.isInWater() != false) return;
                                    }
                                    
                                    
                                    if (SpeedHelper.l.player.isUnderWater() != false) return;
                                
                                    v7 = SpeedHelper.l.player.isInLava();
                                
                                    
                                    if (v7) {
                                        return;
                                    }
                                
                                }
                                
                                
                                if (this.a.F.a().booleanValue()) break block96;
                            
                            
                                {
                                    v13 = new Object[2];
                                    v13[1] = WebBlock.class;
                                    v13[0] = var15_9;
                                    if (!ClientComponent94.o(v13)) break block96;
                                }
                                return;
                            }
                            v14 = new Object[1];
                            v14[0] = var5_4;
                            
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-7115460212586267493L, (long)var2_3) != false) {
                                return;
                            }
                        
                            
                            
                            if (GhostRotations.x.y.a().booleanValue()) break block97;
                        
                            v17 = new Object[2];
                            v17[1] = var9_6;
                            v17[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v17, (long)-7031753004521968626L, (long)var2_3);
                            v18 = new Object[3];
                            v18[2] = new Object[0];
                            v18[1] = var17_10;
                            v18[0] = "Speed -> Mode -> Ghost only works with GhostRotations -> Silent on";
                            ChatImpl.f(v18);
                            return;
                        
                        }
                        
                        
                        if (!var4_2.a(new Object[0])) break block98;
                    
                        this.d = -420.0f;
                        return;
                    
                    }
                    v22 = new Object[1];
                    v22[0] = var19_11;
                    this.d = GhostRotations.x.d(v22);
                    
                    
                    if (this.b != 0.0f) break block99;
                
                
                    {
                        if (this.c != 0.0f) break block99;
                    }
                    this.d = -420.0f;
                    return;
                }
                
                
                if (this.b == 0.0f) ** GOTO lbl-1000
            
            
                {
                    if (!(this.c >= 1.0f)) ** GOTO lbl157
                }
                
                this.d = this.d + (float)(this.b > 0.0f ? -45 : 45);
                break block100;
lbl157:
                // 1 sources

                cfr_temp_0 = this.c - -1.0f;
                v32 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            
                
                
                if (v32 > 0) break block100;
            
            
                {
                    v37 = this;
                    v37.d = v37.d + (float)(this.b > 0.0f ? 45 : -45);
                }
            }
            
            cfr_temp_1 = this.b - 0.0f;
            v38 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1);
        
            
            if (v38 >= 0) ** GOTO lbl224
            this.d += 180.0f;
        
lbl-1000:
            // 1 sources

            {
                cfr_temp_2 = this.c - 0.0f;
                v43 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
            }
            
            if (v43 == false) break block101;
        
            {
                if (!(this.c >= 1.0f)) ** GOTO lbl-1000
            }
            this.d += -90.0f;
            break block101;
lbl-1000:
            // 1 sources

            {
                cfr_temp_3 = this.c - 1.0f;
                v49 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
            }
            
            if (v49 <= 0) {
                this.d += 90.0f;
            }
        
        }
        this.d %= 360.0f;
        v51 = new Object[1];
        v51[0] = var13_8;
        var22_13 = new ClientComponent11(this.d, GhostRotations.x.c(v51));
        v52 = new Object[3];
        v52[2] = this.a.T.a();
        v52[1] = var7_5;
        v52[0] = var22_13;
        var23_14 = var4_2.a(new Object[0]).e(v52);
        v53 = new Object[1];
        v53[0] = var11_7;
        var24_15 = var23_14.b(v53).a(new Object[0]);
        var4_2.a(new Object[]{var24_15});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] var1_1) {
        block78: {
            block77: {
                block80: {
                    block75: {
                        block76: {
                            block79: {
                                block73: {
                                    block74: {
                                        block72: {
                                            block70: {
                                                block71: {
                                                    block66: {
                                                        block67: {
                                                            block69: {
                                                                block68: {
                                                                    block65: {
                                                                        var4_2 = (BooleanState)var1_1[0];
                                                                        var2_3 = (Long)var1_1[1];
                                                                        v0 = var2_3;
                                                                        var5_4 = v0 ^ 8142337129493L;
                                                                        var7_5 = v0 ^ 125948444800498L;
                                                                        var9_6 = v0 ^ 67316294817855L;
                                                                        var11_7 = ZkmStringPool.a("r", (long)-3277566398672580455L, (long)var2_3);
                                                                        
                                                                        v1 /* !! */  = SpeedHelper.l.player.isShiftKeyDown();
                                                                        if (var11_7 != null) break block65;
                                                                        if (v1 /* !! */ ) {
                                                                            return;
                                                                        }
                                                                    
                                                                        v1 /* !! */  = this.a.E.a();
                                                                    }
                                                                    
                                                                    if (var11_7 != null) break block66;
                                                                
                                                                    {
                                                                        if (v1 /* !! */ ) break block67;
                                                                        v1 /* !! */  = SpeedHelper.l.player.isInWater();
                                                                        v7 = var11_7;
                                                                        if (var2_3 < 0L) ** GOTO lbl44
                                                                        if (v7 != null) break block68;
                                                                    }
                                                                    if (v1 /* !! */  != false) return;
                                                                    v1 /* !! */  = SpeedHelper.l.player.isUnderWater();
                                                                }
                                                                
                                                                v7 = var11_7;
lbl44:
                                                                // 2 sources

                                                                if (var2_3 > 0L) {
                                                                    if (v7 != null) break block69;
                                                                }
                                                                ** GOTO lbl58
                                                            
                                                                {
                                                                    if (v1 /* !! */  != false) return;
                                                                }
                                                                v1 /* !! */  = SpeedHelper.l.player.isInLava();
                                                            }
                                                            
                                                            v7 = var11_7;
lbl58:
                                                            // 2 sources

                                                            if (var2_3 > 0L) {
                                                                if (v7 != null) break block66;
                                                                if (v1 /* !! */ ) {
                                                                    return;
                                                                }
                                                            }
                                                            ** GOTO lbl71
                                                        
                                                        }
                                                        v1 /* !! */  = this.a.F.a();
                                                    }
                                                    
                                                    v7 = var11_7;
lbl71:
                                                    // 2 sources

                                                    if (v7 != null) break block70;
                                                
                                                    {
                                                        if (v1 /* !! */ ) break block71;
                                                        v14 = new Object[2];
                                                        v14[1] = WebBlock.class;
                                                        v14[0] = var9_6;
                                                        v1 /* !! */  = ClientComponent94.o(v14);
                                                        ** if (var11_7 != null) goto lbl-1000
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        if (v1 /* !! */ ) {
                                                            return;
                                                        } else {
                                                            ** GOTO lbl91
                                                        }
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        break block70;
                                                    }
                                                }
                                                
                                                v15 = this;
                                                if (var2_3 < 0L || var11_7 != null) break block72;
                                                v16 = new Object[1];
                                                v16[0] = var5_4;
                                                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v15, (Object)v16, (long)-3296153692749433958L, (long)var2_3);
                                            
                                            }
                                            if (v1 /* !! */ ) {
                                                return;
                                            }
                                            v15 = this;
                                        }
                                        
                                        v18 = var4_2.b;
                                        if (var2_3 < 0L || var11_7 != null) break block73;
                                    
                                        {
                                            if (!v18) break block74;
                                        }
                                        v21 = 1.0f;
                                        break block79;
                                    }
                                    v18 = var4_2.c;
                                }
                                
                                v21 = v18 != false ? -1.0f : 0.0f;
                            
                            }
                            
                            v15.b = v21;
                            v23 = this;
                            v24 = var4_2.d;
                            if (var2_3 <= 0L || var11_7 != null) break block75;
                        
                            {
                                if (!v24) break block76;
                            }
                            v27 = 1.0f;
                            break block80;
                        }
                        v24 = var4_2.e;
                    }
                    
                    v27 = v24 != false ? -1.0f : 0.0f;
                
                }
                
                v23.c = v27;
                v29 = new Object[1];
                v29[0] = var7_5;
                v30 = var4_2.a(v29);
                if (var2_3 < 0L || var11_7 != null) break block77;
            
                {
                    if (v30 == false) return;
                    var4_2.a(new Object[0]);
                    var4_2.b = true;
                }
                v30 = this.a.Q.a();
            }
            
            if (var2_3 > 0L) {
                if (v30) break block78;
            }
            ** GOTO lbl181
        
            {
                v30 = SpeedHelper.l.player.onGround();
lbl181:
                // 2 sources

                if (!v30) break block78;
            }
            var4_2.f = true;
        }
        var4_2.h = true;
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

