/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent85;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.MCA;
import dev.boze.client.utils.state.ModuleState22;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;

public class NoEntityTrace
extends Module {
    public static final NoEntityTrace x;
    private ToggleOption y;
    private ToggleOption z;
    private ToggleOption A;
    private static final long B;
    private static final Map E;

    public NoEntityTrace() {
        long l = B ^ 0x30D9D638762AL;
        long l2 = l ^ 0x1BBE6A361A40L;
        super("NoEntityTrace", "Skip entity tracing", HudGraphMode.Misc, l2);
        this.y = new ToggleOption("PickaxeOnly", true, "Only skip trace when holding a pickaxe");
        this.z = new ToggleOption("SwordOnly", false, "Only skip trace when holding a sword");
        this.A = new ToggleOption("AntiAnger", false, "Only skip trace for non-angered neutral mobs");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block51: {
            block52: {
                block49: {
                    block50: {
                        block47: {
                            block48: {
                                block45: {
                                    block46: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = NoEntityTrace.B ^ var2_2) ^ 34448664641484L;
                                        var6_4 = ZkmStringPool.a("r", (long)-800022794068314422L, (long)var2_2);
                                        
                                        v0 = new Object[1];
                                        v0[0] = var4_3;
                                        v1 = ClientComponent80.a(v0);
                                        if (var6_4 == null) break block45;
                                    
                                        {
                                            if (v1) break block46;
                                            return false;
                                        }
                                    }
                                    v1 = NoEntityTrace.l.options.keyPickItem.isDown();
                                }
                                
                                if (var6_4 == null) break block47;
                            
                                {
                                    if (!v1) break block48;
                                    ** if (ZkmStringPool.a("\u00fd", (Object)MCA.x, (Object)new Object[0], (long)-771340130332320554L, (long)var2_2) == false) goto lbl40
                                }
lbl39:
                                // 1 sources

                                return false;
                            }
                            v1 = this.y.a();
                        }
                        var7_5 = v1;
                        var8_6 = this.z.a();
                        
                        v8 = var7_5;
                        if (var6_4 == null) break block49;
                    
                        {
                            if (v8) break block50;
                            if (var8_6 == false) return true;
                        }
                    }
                    v8 = NoEntityTrace.l.player.getMainHandItem().is(ItemTags.MINING_ENCHANTABLE);
                }
                var9_7 = v8;
                var10_8 = NoEntityTrace.l.player.getMainHandItem().is(ItemTags.SWORDS);
                
                v13 = var7_5;
                v14 = var6_4;
                if (var2_2 > 0L) {
                    if (v14 == null) break block51;
                }
                ** GOTO lbl91
            
                {
                    if (!v13) break block52;
                    v18 = var9_7;
                    if (var6_4 == null) return v18;
                }
                if (v18 != false) return true;
            }
            v13 = var8_6;
        }
        
        v14 = var6_4;
lbl91:
        // 2 sources

        if (v14 == null) return v13;
    
        {
            if (v13 == false) return false;
            v18 = var10_8;
            if (var6_4 == null) return v18;
        }
        if (v18 != false) return true;
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] var1_1) {
        block19: {
            block17: {
                block18: {
                    block15: {
                        block16: {
                            var2_2 = (Entity)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            v0 = var3_3 = NoEntityTrace.B ^ var3_3;
                            var5_4 = v0 ^ 64168968508397L;
                            var7_5 = v0 ^ 35132341994699L;
                            var9_6 = ZkmStringPool.a("r", (long)-7095143230171127897L, (long)var3_3);
                            
                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7194811085629704773L, (long)var3_3);
                            if (var9_6 == null) break block15;
                        
                            if (v1 /* !! */  != false) break block16;
                            return false;
                        }
                        v1 /* !! */  = (CallSite)this.A.a();
                    }
                    
                    v4 = var9_6;
                    if (var3_3 < 0L) ** GOTO lbl43
                    if (v4 == null) break block17;
                
                    if (v1 /* !! */  != false) break block18;
                    return false;
                }
                v7 = new Object[1];
                v7[0] = var7_5;
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-7015931452373375538L, (long)var3_3);
            }
            
            v4 = var9_6;
lbl43:
            // 2 sources

            if (v4 == null) return (boolean)v1 /* !! */ ;
        
            if (v1 /* !! */  != false) break block19;
            return false;
        }
        v10 = new Object[2];
        v10[1] = var5_4;
        v10[0] = var2_2;
        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-7177226265199511759L, (long)var3_3);
        return (boolean)v1 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     */
    private boolean c(Object[] var1_1) {
        block38: {
            block39: {
                block40: {
                    block41: {
                        block34: {
                            block35: {
                                block36: {
                                    block37: {
                                        block30: {
                                            block31: {
                                                block32: {
                                                    block33: {
                                                        block26: {
                                                            block27: {
                                                                block28: {
                                                                    block29: {
                                                                        block23: {
                                                                            block24: {
                                                                                block42: {
                                                                                    block25: {
                                                                                        var4_2 = (Entity)var1_1[0];
                                                                                        var2_3 = (Long)var1_1[1];
                                                                                        v0 = var2_3 = NoEntityTrace.B ^ var2_3;
                                                                                        var5_4 = v0 ^ 13907033270203L;
                                                                                        var7_5 = v0 ^ 11238075303492L;
                                                                                        var9_6 = ZkmStringPool.a("r", (long)-2034613081983245844L, (long)var2_3);
                                                                                        
                                                                                        v1 = var4_2 instanceof ZombifiedPiglin;
                                                                                        if (var9_6 == null) break block23;
                                                                                        if (!v1) break block24;
                                                                                    
                                                                                        var10_7 = (ZombifiedPiglin)var4_2;
                                                                                        
                                                                                        v3 = new Object[2];
                                                                                        v3[1] = var5_4;
                                                                                        v3[0] = var10_7;
                                                                                        if (ClientComponent85.b(v3)) break block25;
                                                                                    
                                                                                        v5 = true;
                                                                                        break block42;
                                                                                    }
                                                                                    v5 = false;
                                                                                }
                                                                                return v5;
                                                                            }
                                                                            v1 = var4_2 instanceof EnderMan;
                                                                        }
                                                                        
                                                                        v6 = var9_6;
                                                                        if (var2_3 > 0L) {
                                                                            if (v6 == null) break block26;
                                                                            if (!v1) break block27;
                                                                        }
                                                                        ** GOTO lbl63
                                                                    
                                                                        var10_8 = (EnderMan)var4_2;
                                                                        
                                                                        v8 = ClientComponent85.a(new Object[]{var10_8});
                                                                        if (var9_6 == null) break block28;
                                                                        if (v8) break block29;
                                                                    
                                                                        v8 = true;
                                                                        break block28;
                                                                    }
                                                                    v8 = false;
                                                                }
                                                                return v8;
                                                            }
                                                            v1 = var4_2 instanceof IronGolem;
                                                        }
                                                        
                                                        v6 = var9_6;
lbl63:
                                                        // 2 sources

                                                        if (var2_3 > 0L) {
                                                            if (v6 == null) break block30;
                                                            if (!v1) break block31;
                                                        }
                                                        ** GOTO lbl93
                                                    
                                                        var10_9 = (IronGolem)var4_2;
                                                        
                                                        v11 = new Object[2];
                                                        v11[1] = var10_9;
                                                        v11[0] = var7_5;
                                                        v12 = ClientComponent85.c(v11);
                                                        if (var9_6 == null) break block32;
                                                        if (v12) break block33;
                                                    
                                                        v12 = true;
                                                        break block32;
                                                    }
                                                    v12 = false;
                                                }
                                                return v12;
                                            }
                                            v1 = var4_2 instanceof Wolf;
                                        }
                                        
                                        v6 = var9_6;
lbl93:
                                        // 2 sources

                                        if (var2_3 > 0L) {
                                            if (v6 == null) break block34;
                                            if (!v1) break block35;
                                        }
                                        ** GOTO lbl119
                                    
                                        var10_10 = (Wolf)var4_2;
                                        
                                        v15 = ClientComponent85.d(new Object[]{var10_10});
                                        if (var9_6 == null) break block36;
                                        if (v15) break block37;
                                    
                                        v15 = true;
                                        break block36;
                                    }
                                    v15 = false;
                                }
                                return v15;
                            }
                            v1 = var4_2 instanceof Llama;
                        }
                        
                        v6 = var9_6;
lbl119:
                        // 2 sources

                        if (v6 == null) break block38;
                        if (!v1) break block39;
                    
                        var10_11 = (Llama)var4_2;
                        
                        v18 = var10_11.isAggressive();
                        if (var9_6 == null) break block40;
                        if (v18) break block41;
                    
                        v18 = true;
                        break block40;
                    }
                    v18 = false;
                }
                return v18;
            }
            v1 = false;
        }
        return v1;
    }

    @EventHandler
    public void a(ModuleState22 moduleState22) {
        Object object;
        block3: {
            block4: {
                long l = B ^ 0x5877E7839A33L;
                long l2 = l ^ 0x1B6E536669E7L;
                CallSite callSite = ZkmStringPool.a("r", (long)3505199429638713995L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3715015704562288866L, (long)l);
                if (callSite == null) break block3;
                if (object != false) break block4;
            
                return;
            }
            object = this.A.a();
        }
        if (object != false) {
            return;
        }
        moduleState22.b(new Object[]{true});
    }

    static {
        B = 101846269406630L;
        E = new HashMap(13);
        x = new NoEntityTrace();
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

