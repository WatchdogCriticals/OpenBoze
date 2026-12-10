/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.AxeItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.item.TridentItem
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SwordAxeMode5;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState7;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

public class ShieldTrigger
extends Module {
    public static final ShieldTrigger x;
    private final Value0Setting y;
    private final ToggleOption z;
    private final ModeOption A;
    private final Value0Setting B;
    private final LongState16 C;
    private long D;
    private int E;
    private long F;
    private boolean G;
    private static final long H;
    private static final Map K;

    public ShieldTrigger() {
        long l;
        long l2 = l = H ^ 0x2D1B213B3232L;
        long l3 = l2 ^ 0x2E76F2BA9989L;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x8391649A788L;
        super("ShieldTrigger", "Automatically swaps to axe when hitting a shielded player", HudGraphMode.Legit, l5);
        this.y = new Value0Setting("SwapDelay", new int[]{4, 6}, 0, 20, 1, "Delay to swap");
        this.z = new ToggleOption("SwapBack", true, "Swaps back to previous slot after attacking");
        this.A = new ModeOption("Stun", SwordAxeMode5.Off, "Weapon to use for stun attack after breaking shield");
        ModeOption modeOption = this.A;
        String string = "Delay before clicking after swapping to weapon";
        int n2 = 1;
        int n3 = 20;
        int n4 = 0;
        int[] nArray = new int[]{2, 4};
        String string2 = "StunDelay";
        this.B = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)modeOption);
        this.C = new LongState16();
        this.D = -1L;
        this.E = -1;
        this.F = 0L;
        this.G = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.E = -1;
        this.F = 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block33: {
            block32: {
                v0 = var2_2 = ShieldTrigger.H ^ 140651017232601L;
                var4_3 = v0 ^ 44053198285220L;
                var6_4 = v0 ^ 55929797960394L;
                var8_5 = ZkmStringPool.a("r", (long)3639570637294324520L, (long)var2_2);
                
                cfr_temp_0 = this.F - 0L;
                v1 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
            
                {
                    if (v1 <= 0) break block32;
                }
                this.C.a(new Object[0]);
                return;
            }
            
            
            if (this.E == -1) return;
        
        
            {
                v7 = this;
            }
            v8 = new Object[2];
            v8[1] = (double)this.D;
            v8[0] = var6_4;
            if (v7.C.a(v8) == false) return;
            
            
            if (this.A.a() == SwordAxeMode5.Off) ** GOTO lbl76
        
        
            {
                cfr_temp_1 = this.F - -1L;
                if ((cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) != false) ** GOTO lbl76
            }
            v12 = new Object[1];
            v12[0] = var4_3;
            var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)3687605725426334955L, (long)var2_2);
            
            
            if (var9_6 != -1) {
            }
            ** GOTO lbl69
        
            ((KeyBindingAccessor)ShieldTrigger.l.options.keyHotbarSlots[var9_6]).setClickCount(1);
            this.F = this.B.g(new Object[0]);
        
            
            break block33;
lbl69:
            // 1 sources

            this.F = 0L;
        
        }
        
        return;
lbl76:
        // 2 sources

        v16 = this;
    
        
        v18 = v16.z.a();
    
        
        if (v18 == false) return;
        ((KeyBindingAccessor)ShieldTrigger.l.options.keyHotbarSlots[this.E]).setClickCount(1);
        v20 = this;
    
        v20.E = -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block38: {
            block39: {
                block36: {
                    block37: {
                        block34: {
                            block35: {
                                block32: {
                                    block33: {
                                        block30: {
                                            block31: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = (var2_2 = ShieldTrigger.H ^ var2_2) ^ 116042108218830L;
                                                var4_3 = (int)(v0 >>> 32);
                                                var5_4 = (int)(v0 << 32 >>> 48);
                                                var6_5 = (int)(v0 << 48 >>> 48);
                                                var8_6 = (SwordAxeMode5)this.A.a();
                                                var7_7 = ZkmStringPool.a("r", (long)5491950606771994151L, (long)var2_2);
                                                
                                                v1 = var8_6;
                                                v2 = SwordAxeMode5.Off;
                                                if (var7_7 == false) break block30;
                                            
                                                {
                                                    if (v1 != v2) break block31;
                                                    return -1;
                                                }
                                            }
                                            v1 = var8_6;
                                            v2 = SwordAxeMode5.Any;
                                        }
                                        
                                        v5 = var7_7;
                                        if (var2_2 > 0L) {
                                            if (v5 == false) break block32;
                                        }
                                        ** GOTO lbl51
                                    
                                        {
                                            if (v1 != v2) break block33;
                                        }
                                        v8 = new Object[4];
                                        v8[3] = (int)((char)var6_5);
                                        v8[2] = var5_4;
                                        v8[1] = var4_3;
                                        v8[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findWeaponSlot$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                        return ClientComponent118.c(v8);
                                    }
                                    v1 = var8_6;
                                    v2 = SwordAxeMode5.Sword;
                                }
                                
                                v5 = var7_7;
lbl51:
                                // 2 sources

                                if (var2_2 > 0L) {
                                    if (v5 == false) break block34;
                                }
                                ** GOTO lbl73
                            
                                {
                                    if (v1 != v2) break block35;
                                }
                                v11 = new Object[4];
                                v11[3] = (int)((char)var6_5);
                                v11[2] = var5_4;
                                v11[1] = var4_3;
                                v11[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findWeaponSlot$1(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                return ClientComponent118.c(v11);
                            }
                            v1 = var8_6;
                            v2 = SwordAxeMode5.Axe;
                        }
                        
                        v5 = var7_7;
lbl73:
                        // 2 sources

                        if (var2_2 > 0L) {
                            if (v5 == false) break block36;
                        }
                        ** GOTO lbl96
                    
                        {
                            if (v1 != v2) break block37;
                        }
                        v14 = new Object[4];
                        v14[3] = (int)((char)var6_5);
                        v14[2] = var5_4;
                        v14[1] = var4_3;
                        v14[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findWeaponSlot$2(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                        return ClientComponent118.c(v14);
                    }
                    v1 = var8_6;
                    v2 = SwordAxeMode5.Mace;
                }
                
                if (var2_2 < 0L) break block38;
                v5 = var7_7;
lbl96:
                // 2 sources

                if (v5 == false) break block38;
            
                {
                    if (v1 != v2) break block39;
                }
                v17 = new Object[4];
                v17[3] = (int)((char)var6_5);
                v17[2] = var5_4;
                v17[1] = var4_3;
                v17[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findWeaponSlot$3(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                return ClientComponent118.c(v17);
            }
            v1 = var8_6;
            v2 = SwordAxeMode5.Trident;
        }
        
        if (v1 != v2) return -1;
        v18 = new Object[4];
        v18[3] = (int)((char)var6_5);
        v18[2] = var5_4;
        v18[1] = var4_3;
        v18[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findWeaponSlot$4(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
        return ClientComponent118.c(v18);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        int n;
        block12: {
            long l;
            ShieldTrigger shieldTrigger;
            CallSite callSite;
            long l2;
            block11: {
                l2 = H ^ 0x4408F9122DDCL;
                long l3 = l2 ^ 0x495976743F4EL;
                callSite = ZkmStringPool.a("r", (long)8998212860822589168L, (long)l2);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = SequentialVanillaMode.Vanilla;
                n = clientComponent8.a(objectArray);
                if (callSite == false) break block11;
                if (n != 0) {
                    return;
                }
            
                long l4 = this.F - 0L;
                n = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
            }
            
            if (callSite == false) break block12;
        
            {
                if (n <= 0) return;
                shieldTrigger = this;
            }
            n = (l = --shieldTrigger.F - 0L) == 0L ? 0 : (l < 0L ? -1 : 1);
        }
        if (n != 0) return;
        this.G = true;
        ((KeyBindingAccessor)ShieldTrigger.l.options.keyAttack).setClickCount(1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState7 moduleState7) {
        int n;
        int n2;
        int n3;
        long l;
        block32: {
            int n4;
            CallSite callSite;
            block31: {
                int n5;
                int n6;
                int n7;
                block30: {
                    Entity entity;
                    block29: {
                        boolean bl;
                        block28: {
                            l = H ^ 0x42ABF24BA7C0L;
                            long l2 = l ^ 0x2E3F8DF61705L;
                            n7 = (int)(l2 >>> 32);
                            n6 = (int)(l2 << 32 >>> 48);
                            n5 = (int)(l2 << 48 >>> 48);
                            callSite = ZkmStringPool.a("r", (long)-649621916344711956L, (long)l);
                            
                            bl = moduleState7.a(new Object[0]);
                            if (callSite == false) break block28;
                            if (bl) {
                                return;
                            }
                        
                            
                            bl = this.G;
                        
                        }
                        if (bl) {
                            this.G = false;
                            return;
                        }
                        Entity entity2 = moduleState7.c;
                        
                        entity = entity2;
                        if (callSite == false) break block29;
                    
                        {
                            if (!(entity instanceof LivingEntity)) return;
                        }
                        entity = entity2;
                    }
                    LivingEntity livingEntity = (LivingEntity)entity;
                    
                    n4 = livingEntity.isBlocking();
                    if (callSite == false) break block30;
                
                    {
                        if (n4 == 0) return;
                    }
                    n4 = ShieldTrigger.l.player.getInventory().getSelectedItem().getItem() instanceof AxeItem;
                }
                
                if (callSite == false) break block31;
            
                {
                    if (n4 != 0) return;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((char)n5);
                objectArray[2] = n6;
                objectArray[1] = n7;
                objectArray[0] = itemStack -> itemStack.getItem() instanceof AxeItem;
                n4 = ClientComponent118.c(objectArray);
            }
            n3 = n4;
            
            n2 = n3;
            n = -1;
            if (callSite == false) break block32;
        
            {
                if (n2 == n) return;
            }
            n2 = n3;
            n = ShieldTrigger.l.player.getInventory().getTimesChanged();
        }
        
        if (n2 == n) return;
        this.E = ShieldTrigger.l.player.getInventory().getSelectedSlot();
        ShieldTrigger.l.player.getInventory().setSelectedSlot(n3);
        this.C.a(new Object[0]);
        this.D = (long)this.y.g(new Object[0]) * 50L;
        this.F = -1L;
        return;
    
    }

    private static /* synthetic */ boolean lambda$findWeaponSlot$4(ItemStack itemStack) {
        return itemStack.getItem() instanceof TridentItem;
    }

    private static /* synthetic */ boolean lambda$findWeaponSlot$3(ItemStack itemStack) {
        return itemStack.getItem() instanceof MaceItem;
    }

    private static /* synthetic */ boolean lambda$findWeaponSlot$2(ItemStack itemStack) {
        return itemStack.getItem() instanceof AxeItem;
    }

    private static /* synthetic */ boolean lambda$findWeaponSlot$1(ItemStack itemStack) {
        return itemStack.is(ItemTags.SWORDS);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$findWeaponSlot$0(ItemStack itemStack) {
        boolean bl;
        long l = H ^ 0x60633C24550L;
        CallSite callSite = ZkmStringPool.a("r", (long)1660460315230858913L, (long)l);
        
        bl = itemStack.is(ItemTags.SWORDS);
        if (callSite != false) return bl;
    
        {
            if (bl) return true;
            if (itemStack.getItem() instanceof AxeItem) return true;
        }
        if (itemStack.getItem() instanceof MaceItem) return true;
        if (!(itemStack.getItem() instanceof TridentItem)) return false;
        return true;
    }

    static {
        H = 91145208681590L;
        K = new HashMap(13);
        x = new ShieldTrigger();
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

