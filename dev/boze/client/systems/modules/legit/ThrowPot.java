/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.SplashPotionItem
 *  net.minecraft.world.item.alchemy.PotionContents
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BuffMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.ThrowSwapBackMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.KeybindHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.alchemy.PotionContents;

public class ThrowPot
extends Module {
    public static final ThrowPot x;
    private final ModeOption y;
    private ThrowSwapBackMode z;
    private int A;
    private static final long B;
    private static final Map E;

    public ThrowPot() {
        long l = B ^ 0x6A7D53AF0516L;
        long l2 = l ^ 0x3816DB28C2FL;
        super("ThrowPot", "Auto swaps and throws a potion", HudGraphMode.Legit, l2);
        this.y = new ModeOption("Mode", BuffMode.Buff, "What type of potions to throw");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x6DC56EF633CEL;
        long l4 = l2 ^ 0x3D997572FDFCL;
        this.z = ThrowSwapBackMode.Throw;
        this.A = -1;
        CallSite callSite = ZkmStringPool.a("r", (long)-433675213951729583L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        object = ClientComponent80.a(objectArray2);
        if (callSite != false) return;
    
        {
            if (object) return;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l = B ^ 0x764C6AB8BBEL;
        long l2 = l ^ 0x154EB107C161L;
        CallSite callSite = ZkmStringPool.a("r", (long)-4179026688980012015L, (long)l);
        
        if (this.z != ThrowSwapBackMode.SwapBack) return;
    
        {
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) return;
            object = this.A;
            if (callSite == false) return;
        }
        if (object == -1) return;
        ThrowPot.l.player.getInventory().setSelectedSlot(this.A);
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4123822354438294367L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeybindHelper keybindHelper) {
        block13: {
            block15: {
                int n;
                block16: {
                    ThrowPot throwPot;
                    CallSite callSite;
                    long l;
                    int n2;
                    int n3;
                    int n4;
                    long l2;
                    block14: {
                        long l3 = l2 = B ^ 0x1EC41885644BL;
                        long l4 = l3 ^ 0x3E8E6E57C80DL;
                        n4 = (int)(l4 >>> 32);
                        n3 = (int)(l4 << 32 >>> 48);
                        n2 = (int)(l4 << 48 >>> 48);
                        l = l3 ^ 0xCEE6F292E94L;
                        callSite = ZkmStringPool.a("r", (long)3023046742973537252L, (long)l2);
                        
                        if (!keybindHelper.a(new Object[0]).same(ThrowPot.l.options.keyUse)) break block13;
                    
                        {
                            throwPot = this;
                            if (callSite == false) break block14;
                            if (throwPot.z != ThrowSwapBackMode.Throw) break block13;
                        }
                        throwPot = this;
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = (int)((char)n2);
                    objectArray[2] = n3;
                    objectArray[1] = n4;
                    objectArray[0] = throwPot::lambda$onKeyBindingIsPressed$0;
                    n = ClientComponent118.c(objectArray);
                    
                    if (callSite == false) break block15;
                
                    {
                        if (n != -1) break block16;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l;
                    objectArray2[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2967912605392116564L, (long)l2);
                    return;
                }
                this.A = ThrowPot.l.player.getInventory().getSelectedSlot();
                ThrowPot.l.player.getInventory().setSelectedSlot(n);
                keybindHelper.a(new Object[]{true});
            }
            this.z = ThrowSwapBackMode.SwapBack;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$onKeyBindingIsPressed$0(ItemStack var1_1) {
        block33: {
            block32: {
                var2_2 = ThrowPot.B ^ 71873564908358L;
                var4_3 = ZkmStringPool.a("r", (long)6169412921858501684L, (long)var2_2);
                
                v0 = var1_1.getItem();
            
                {
                    if (v0 instanceof SplashPotionItem) break block32;
                    return false;
                }
            }
            var5_4 = ((PotionContents)var1_1.get(DataComponents.POTION_CONTENTS)).getAllEffects().iterator();
            
            if (var5_4 == null) return false;
        
            
            v4 = var5_4.hasNext();
        
            {
                if (v4) break block33;
                return false;
            }
        }
        while (var5_4.hasNext() != false) {
            block34: {
                var6_5 = (MobEffectInstance)var5_4.next();
                
                
                v7 = ((MobEffect)var6_5.getEffect().value()).isBeneficial();
            
            
                {
                    if (!v7) break block34;
                    ** if (this.y.a() != BuffMode.DeBuff) goto lbl53
                }
lbl52:
                // 1 sources

                return false;
            }
            
            if (((MobEffect)var6_5.getEffect().value()).isBeneficial()) continue;
        
            {
                if (this.y.a() == BuffMode.Buff) ** break;
            }
        }
        return true;
        return false;
    }

    static {
        B = 33240574740725L;
        E = new HashMap(13);
        x = new ThrowPot();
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

