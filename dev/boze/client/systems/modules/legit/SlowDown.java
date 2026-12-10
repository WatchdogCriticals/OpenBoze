/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.EntityHitResult
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.KeybindHelper;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.ModuleState6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

public class SlowDown
extends Module {
    public static final SlowDown x;
    private final ToggleOption y;
    private final TargetComponent1 z;
    private boolean A;
    private boolean B;
    private static final long C;
    private static final Map F;

    private SlowDown() {
        long l = C ^ 0x2BE9787DEA3L;
        long l2 = l ^ 0x5974CE1CB571L;
        super("SlowDown", "Releases your forward key in the air so you always crit", HudGraphMode.Legit, l2);
        this.y = new ToggleOption("OnlyWhileHolding", true, "Only release your forward key while holding attack\nWhen off, releases whenever a target is in your crosshair");
        this.z = new TargetComponent1();
        this.A = false;
        this.B = false;
    }

    @Override
    public void l() {
        this.A = false;
        this.B = false;
    }

    @EventHandler
    public void a(ModuleState6 moduleState6) {
        long l = C ^ 0x192A118DE2D1L;
        
        if (moduleState6.c instanceof LivingEntity) {
            this.A = true;
        }
    
    }

    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        long l = C ^ 0x36D55F2A69BAL;
        long l2 = l ^ 0x295B7BEE7C01L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.B = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4038745879334303623L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block43: {
            block42: {
                block41: {
                    block39: {
                        block40: {
                            block37: {
                                block38: {
                                    block35: {
                                        block36: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = SlowDown.C ^ var2_2;
                                            var4_3 = v0 ^ 74505406568867L;
                                            var6_4 = v0 ^ 109635902635777L;
                                            var8_5 = ZkmStringPool.a("r", (long)1220787277785064161L, (long)var2_2);
                                            
                                            v1 = new Object[1];
                                            v1[0] = var4_3;
                                            v2 = ClientComponent80.a(v1);
                                            if (var8_5 == false) break block35;
                                        
                                            {
                                                if (v2) break block36;
                                                return false;
                                            }
                                        }
                                        v2 = SlowDown.l.player.onGround();
                                    }
                                    
                                    v5 = var8_5;
                                    if (var2_2 >= 0L) {
                                        if (v5 == false) break block37;
                                    }
                                    ** GOTO lbl44
                                
                                    {
                                        if (!v2) break block38;
                                    }
                                    this.A = false;
                                    return false;
                                }
                                v2 = this.A;
                            }
                            
                            v5 = var8_5;
lbl44:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v5 == false) break block39;
                            }
                            ** GOTO lbl61
                        
                            {
                                if (!v2) break block40;
                                return false;
                            }
                        }
                        v2 = this.y.a();
                    }
                    
                    if (var2_2 <= 0L) break block41;
                    v5 = var8_5;
lbl61:
                    // 2 sources

                    if (v5 == false) break block41;
                
                    {
                        if (!v2) break block42;
                        v13 = SlowDown.l;
                        if (var8_5 == false) break block43;
                    }
                    v2 = v13.options.keyAttack.isDown();
                }
                
                if (var2_2 <= 0L) return v2;
                if (!v2) {
                    return false;
                }
            
            }
            v13 = SlowDown.l;
        }
        var10_6 = v13.hitResult;
        
        v15 /* !! */  = var10_6 instanceof EntityHitResult;
        if (var8_5 == false) return v15 /* !! */ ;
        if (v15 /* !! */  == false) return false;
    
        var9_7 = (EntityHitResult)var10_6;
        
        v15 /* !! */  = var8_5;
        if (var2_2 < 0L) return v15 /* !! */ ;
        if (!v15 /* !! */ ) {
            return false;
        }
    
        var11_8 = var9_7.getEntity();
        
        if (var11_8 instanceof LivingEntity == false) return false;
    
        var10_6 = (LivingEntity)var11_8;
        v19 = new Object[2];
        v19[1] = var10_6;
        v19[0] = var6_4;
        return this.z.b(v19);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(KeybindHelper keybindHelper) {
        KeybindHelper keybindHelper2;
        block8: {
            block9: {
                long l = C ^ 0x547E2B8FFC85L;
                CallSite callSite = ZkmStringPool.a("r", (long)6039745407080899009L, (long)l);
                
                if (!this.B) {
                    return;
                }
            
                
                keybindHelper2 = keybindHelper;
                if (callSite == false) break block8;
            
                if (keybindHelper2.a(new Object[0]) == SlowDown.l.options.keyUp) break block9;
                return;
            }
            keybindHelper2 = keybindHelper;
        }
        keybindHelper2.a(new Object[]{false});
    }

    static {
        C = 48434532887070L;
        F = new HashMap(13);
        x = new SlowDown();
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

