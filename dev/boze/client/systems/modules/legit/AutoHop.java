/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.SlabBlock
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.mixininterfaces.IEntity;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.BooleanState;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.SlabBlock;

public class AutoHop
extends Module {
    public static final AutoHop x;
    private final ToggleOption y;
    private static final long z;
    private static final Map C;

    private AutoHop() {
        long l = z ^ 0x6D1C602BB7F2L;
        long l2 = l ^ 0x85D7F27AB8L;
        super("AutoHop", "Automatically hops for you", HudGraphMode.Legit, l2);
        this.y = new ToggleOption("NoSlabs", false, "Don't hop on slabs\nOn some servers, this can cause you to fly\n");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(BooleanState var1_1) {
        block36: {
            block35: {
                block33: {
                    block34: {
                        block32: {
                            block31: {
                                block30: {
                                    var2_2 = AutoHop.z ^ 84034286971168L;
                                    var4_3 = var2_2 ^ 81792769115313L;
                                    var6_4 = ZkmStringPool.a("r", (long)-2050508871955637727L, (long)var2_2);
                                    
                                    v0 = AutoHop.l.player.isInLava();
                                    if (var6_4 != false) break block30;
                                
                                    {
                                        if (v0 != false) return;
                                    }
                                    v0 = ((IEntity)AutoHop.l.player).isInWater();
                                }
                                
                                if (var6_4 != false) break block31;
                            
                                {
                                    if (v0 != false) return;
                                }
                                v5 = new Object[1];
                                v5[0] = var4_3;
                                v0 = var1_1.a(v5);
                            }
                            
                            if (var6_4 != false) break block32;
                        
                            {
                                if (v0 == false) return;
                            }
                            v0 = AutoHop.l.player.getAbilities().mayfly;
                        }
                        
                        if (var6_4 != false) break block33;
                    
                        {
                            if (!v0) break block34;
                            ** if (AutoHop.l.player.onGround()) goto lbl56
                        }
lbl55:
                        // 1 sources

                        return;
                    }
                    v0 = this.y.a();
                }
                
                if (var6_4 != false) break block35;
            
                {
                    if (!v0) break block36;
                }
                v0 = AutoHop.l.level.getBlockState(AutoHop.l.player.blockPosition()).getBlock() instanceof SlabBlock;
            }
            if (v0) {
                return;
            }
        }
        var1_1.f = true;
    }

    static {
        z = 28994877656198L;
        C = new HashMap(13);
        x = new AutoHop();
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

