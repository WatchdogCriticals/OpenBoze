/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

public class Hitboxes
extends Module {
    public static final Hitboxes x;
    private final SliderOption y;
    private final ToggleOption z;
    private final TargetComponent1 A;
    private static final long B;
    private static final Map E;

    public Hitboxes() {
        long l;
        long l2 = l = B ^ 0x45989C96591BL;
        long l3 = l2 ^ 0xEDD6EA2E9C5L;
        long l4 = l3 >>> 8;
        int n = (int)(l3 << 56 >>> 56);
        long l5 = l2 ^ 0x518310FEDAD6L;
        super("Hitboxes", "Expands entity hitboxes", HudGraphMode.Combat, l5);
        this.y = new SliderOption("Expand", 0.5, 0.0, 2.5, 0.1, "How much to expand hitbox");
        this.z = new ToggleOption("OnlyWeapon", false, "Only expand hitbox when holding weapon");
        this.A = new TargetComponent1(l4, false, (byte)n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] var1_1) {
        block40: {
            block39: {
                block38: {
                    block37: {
                        block35: {
                            block36: {
                                var3_2 = (Long)var1_1[0];
                                var2_3 = (Entity)var1_1[1];
                                var5_4 = (var3_2 = Hitboxes.B ^ var3_2) ^ 104363852152125L;
                                var7_5 = ZkmStringPool.a("r", (long)5975049150389450939L, (long)var3_2);
                                
                                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5843640379814606981L, (long)var3_2);
                                if (var7_5 != null) break block35;
                            
                                {
                                    if (v0 /* !! */  != false) break block36;
                                    return 0.0;
                                }
                            }
                            v3 = new Object[2];
                            v3[1] = var2_3;
                            v3[0] = var5_4;
                            v0 /* !! */  = (CallSite)this.A.b(v3);
                        }
                        
                        if (var3_2 <= 0L || var7_5 != null) break block37;
                    
                        {
                            if (v0 /* !! */  == false) return 0.0;
                            v0 /* !! */  = (CallSite)this.z.a();
                        }
                    }
                    
                    if (var3_2 > 0L) {
                        if (v0 /* !! */  == false) return this.y.a(new Object[0]);
                    }
                    ** GOTO lbl53
                
                    {
                        v0 /* !! */  = (CallSite)Hitboxes.l.player.getMainHandItem().is(ItemTags.SWORDS);
lbl53:
                        // 2 sources

                        v10 = var7_5;
                        if (var3_2 <= 0L) ** GOTO lbl61
                        if (v10 != null) break block38;
                        if (v0 /* !! */  != false) return this.y.a(new Object[0]);
                    }
                    v0 /* !! */  = (CallSite)(Hitboxes.l.player.getMainHandItem().getItem() instanceof AxeItem);
                }
                
                v10 = var7_5;
lbl61:
                // 2 sources

                if (var3_2 > 0L) {
                    if (v10 != null) break block39;
                }
                ** GOTO lbl76
            
                {
                    if (v0 /* !! */  != false) return this.y.a(new Object[0]);
                }
                v0 /* !! */  = (CallSite)(Hitboxes.l.player.getMainHandItem().getItem() instanceof TridentItem);
            }
            
            if (var3_2 <= 0L) break block40;
            v10 = var7_5;
lbl76:
            // 2 sources

            if (v10 != null) break block40;
        
            {
                if (v0 /* !! */  != false) return this.y.a(new Object[0]);
            }
            v0 /* !! */  = (CallSite)(Hitboxes.l.player.getMainHandItem().getItem() instanceof MaceItem);
        }
        
        if (v0 /* !! */  != false) return this.y.a(new Object[0]);
        return 0.0;
    
    }

    static {
        B = 109800282341889L;
        E = new HashMap(13);
        x = new Hitboxes();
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

