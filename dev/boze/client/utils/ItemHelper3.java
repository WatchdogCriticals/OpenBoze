/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantments
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SmartStrictMode;
import dev.boze.client.systems.modules.combat.AutoMend;
import dev.boze.client.systems.modules.misc.AutoArmor;
import dev.boze.client.utils.ItemHelper7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemHelper3 {
    public final EquipmentSlot a;
    private int b;
    private int c;
    private int d;
    private int e;
    public final AutoArmor f;
    private static final long g = 52998485936140L;
    private static final Map j = new HashMap(13);

    public ItemHelper3(AutoArmor autoArmor, EquipmentSlot equipmentSlot) {
        AutoArmor autoArmor2 = autoArmor;
        Objects.requireNonNull(autoArmor2);
        this.f = autoArmor2;
        this.a = equipmentSlot;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block6: {
            int n;
            block5: {
                ItemStack itemStack = (ItemStack)objectArray[0];
                long l = (Long)objectArray[1];
                n = (Integer)objectArray[2];
                long l2 = (l = g ^ l) ^ 0x11BB0EFD02A7L;
                int n2 = (int)(l2 >>> 48);
                int n3 = (int)(l2 << 16 >>> 32);
                int n4 = (int)(l2 << 48 >>> 48);
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = (int)((char)n4);
                objectArray2[3] = true;
                objectArray2[2] = n3;
                objectArray2[1] = itemStack;
                objectArray2[0] = (int)((short)n2);
                CallSite callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-3485132298263160362L, (long)l);
                CallSite callSite2 = ZkmStringPool.a("r", (long)-3681519943098855737L, (long)l);
                
                if (callSite2 == null) break block5;
            
                {
                    if (callSite <= this.c) break block6;
                }
                this.c = (int)callSite;
            }
            this.b = n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] var1_1) {
        block27: {
            block26: {
                block25: {
                    block28: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = ItemHelper3.g ^ var2_2;
                        var4_3 = v0 ^ 130825918840810L;
                        var6_4 = v0 ^ 59382156977552L;
                        v1 = v0 ^ 122499438185391L;
                        var8_5 = (int)(v1 >>> 48);
                        var9_6 = (int)(v1 << 16 >>> 32);
                        var10_7 = (int)(v1 << 48 >>> 48);
                        var11_8 = v0 ^ 52088828885323L;
                        var13_9 = v0 ^ 7239964341273L;
                        var15_10 = v0 ^ 120569743762134L;
                        var17_11 = ZkmStringPool.a("r", (long)5035274851255912399L, (long)var2_2);
                        
                        v2 = new Object[1];
                        v2[0] = var15_10;
                        if (ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v2, (long)5011723550348255073L, (long)var2_2) != false) {
                            return;
                        }
                    
                        var18_12 = MinecraftAccessor.l.player.getItemBySlot(this.a);
                        
                        v4 = var18_12;
                    
                        {
                            if (v4.getItem() != Items.ELYTRA) break block25;
                            if (var18_12.getDamageValue() < var18_12.getMaxDamage() - 10) ** GOTO lbl-1000
                        }
                        this.d = -1;
                        break block28;
lbl-1000:
                        // 1 sources

                        {
                            v10 = new Object[1];
                            v10[0] = var4_3;
                            this.d = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v10, (long)5123889494555801348L, (long)var2_2) != false ? 690420 : -1;
                        }
                    }
                    this.e = var18_12.getMaxDamage() - var18_12.getDamageValue();
                    return;
                }
                
                v11 = new Object[3];
                v11[2] = this.f.at;
                v11[1] = var6_4;
                v11[0] = var18_12;
                ItemHelper7.a(v11);
                v12 = this.f.at.containsKey((Object)Enchantments.BINDING_CURSE);
            
                {
                    if (!v12) break block26;
                }
                this.d = 0x7FFFFFFF;
                return;
            }
            
            v15 = new Object[5];
            v15[4] = (int)((char)var10_7);
            v15[3] = true;
            v15[2] = var9_6;
            v15[1] = var18_12;
            v15[0] = (int)((short)var8_5);
            this.d = (int)ZkmStringPool.a("r", (Object)v15, (long)5091931194003165406L, (long)var2_2);
            v16 = new Object[2];
            v16[1] = var11_8;
            v16[0] = this.d;
            this.d = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)4995477101776045326L, (long)var2_2);
            v17 = new Object[3];
            v17[2] = var18_12;
            v17[1] = var13_9;
            v17[0] = this.d;
            this.d = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)4900579257407597679L, (long)var2_2);
            v18 = var18_12.isEmpty();
        
            
            if (v18) break block27;
            v20 = this;
            v21 = var18_12.getMaxDamage() - var18_12.getDamageValue();
        
            v20.e = v21;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a() {
        block12: {
            var1_1 = ItemHelper3.g ^ 85778365506861L;
            var3_2 = var1_1 ^ 25572701325443L;
            var5_3 = ZkmStringPool.a("r", (long)-1580619810581075905L, (long)var1_1);
            
            v0 = new Object[1];
            v0[0] = var3_2;
            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v0, (long)-1621611910486309369L, (long)var1_1);
            if (var5_3 == null) return (int)v1 /* !! */ ;
        
            {
                if (v1 /* !! */  == false) break block12;
                ** if (this.e > 15) goto lbl26
            }
lbl25:
            // 1 sources

            return -1;
        }
        v1 /* !! */  = (CallSite)this.c;
        return (int)v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] var1_1) {
        block66: {
            block68: {
                block67: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = ItemHelper3.g ^ var2_2;
                    var4_3 = v0 ^ 6744560906018L;
                    var6_4 = v0 ^ 17588068875252L;
                    var8_5 = v0 ^ 59970403958632L;
                    var10_6 = v0 ^ 31837056766295L;
                    var12_7 = v0 ^ 67468670689678L;
                    var14_8 = v0 ^ 113204311516872L;
                    var16_9 = ZkmStringPool.a("r", (long)4755493968935388113L, (long)var2_2);
                    
                    v1 = new Object[1];
                    v1[0] = var14_8;
                    v2 = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v1, (long)4725176892201540479L, (long)var2_2);
                
                    {
                        if (v2 != false) return;
                    }
                    
                    if (this.d == 0x7FFFFFFF) {
                        return;
                    }
                
                    var17_10 = MinecraftAccessor.l.player.getItemBySlot(this.a);
                    
                    v6 = new Object[3];
                    v6[2] = this.f.at;
                    v6[1] = var12_7;
                    v6[0] = var17_10;
                    ItemHelper7.a(v6);
                    v7 = new Object[2];
                    v7[1] = true;
                    v7[0] = var10_6;
                    if (ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v7, (long)4894980403790003732L, (long)var2_2) != false) {
                        return;
                    }
                
                    var18_11 = false;
                    
                    v9 = ZkmStringPool.a("\u00fd", (Object)AutoMend.x, (Object)new Object[0], (long)4634469191002778061L, (long)var2_2);
                
                    {
                        if (v9 == false) break block66;
                        v17 = AutoMend.x.F.a();
                    }
                    if (!v17) break block66;
                    if (var17_10.isEmpty()) break block66;
                    v18 = var17_10.isDamageableItem();
                    if (!v18) break block66;
                    var19_12 = 1.0f - (float)var17_10.getDamageValue() / (float)var17_10.getMaxDamage();
                    
                    if (!(var19_12 >= AutoMend.x.G.a(new Object[0]).floatValue())) break block67;
                
                    v20 = true;
                    break block68;
                }
                v20 = false;
            }
            var18_11 = v20;
        }
        
        
        if (!var18_11) ** GOTO lbl-1000
    
    
        {
            v26 = AutoMend.x.H.a();
            if (!v26) ** GOTO lbl116
        }
        v27 = new Object[2];
        v27[1] = var4_3;
        v27[0] = this.a.getIndex();
        
        if (ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v27, (long)4791106625674088017L, (long)var2_2) != false) return;
lbl116:
        // 2 sources

        v28 = this.f;
        v29 = this.a.getIndex();
    
        
        v31 = new Object[2];
        v31[1] = v29;
        v31[0] = var6_4;
        ZkmStringPool.a("\u00fd", (Object)v28, (Object)v31, (long)4826211992554699758L, (long)var2_2);
        return;
    
lbl-1000:
        // 1 sources

        {
            v34 = this.c;
        }
        
        if (v34 > this.d) {
            v35 = new Object[3];
            v35[2] = this.a.getIndex();
            v35[1] = this.b;
            v35[0] = var8_5;
            ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v35, (long)4653520332503169250L, (long)var2_2);
            return;
        }
    
        
        
        if (this.f.V.a() != SmartStrictMode.Strict) return;
    
        v39 = this;
    
        
        
        if (v39.e > 15) return;
    
        v42 = this;
    
        v44 = new Object[2];
        v44[1] = this.a.getIndex();
        v44[0] = var6_4;
        ZkmStringPool.a("\u00fd", (Object)v42.f, (Object)v44, (long)4826211992554699758L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Slot a(Object[] objectArray) {
        int n;
        ItemHelper3 itemHelper3;
        AbstractContainerMenu abstractContainerMenu;
        block21: {
            block22: {
                int n2;
                Object object;
                CallSite callSite;
                long l;
                block19: {
                    block20: {
                        block18: {
                            l = (Long)objectArray[0];
                            long l2 = (l = g ^ l) ^ 0x2FC976E8BEB5L;
                            callSite = ZkmStringPool.a("r", (long)-7384881196506358868L, (long)l);
                            
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            object = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)objectArray2, (long)-7354806566557564158L, (long)l);
                            if (callSite == null) break block18;
                        
                            {
                                if (object != false) return null;
                            }
                            object = this.d;
                        }
                        
                        n2 = 0;
                        if (l <= 0L || callSite == null) break block19;
                    
                        {
                            if (object != n2) break block20;
                            return null;
                        }
                    }
                    object = this.c;
                    n2 = this.d;
                }
                
                if (object <= n2) return null;
            
                {
                    abstractContainerMenu = MinecraftAccessor.l.player.containerMenu;
                    itemHelper3 = this;
                    if (callSite == null) break block21;
                    if (itemHelper3.b >= 0) break block22;
                }
                n = 0 + this.b;
                return abstractContainerMenu.getSlot(n);
            }
            itemHelper3 = this;
        }
        n = itemHelper3.b;
        return abstractContainerMenu.getSlot(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int b(Object[] var1_1) {
        block31: {
            block32: {
                block30: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = ItemHelper3.g ^ var2_2) ^ 100745953557357L;
                    var6_4 = ZkmStringPool.a("r", (long)2043461895845338740L, (long)var2_2);
                    
                    v0 = new Object[1];
                    v0[0] = var4_3;
                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)v0, (long)2032827730274207450L, (long)var2_2);
                    if (var6_4 == null) return (int)v1 /* !! */ ;
                
                    {
                        if (v1 /* !! */  != false) break block30;
                        v6 = this.d;
                        v7 = var6_4;
                        if (var2_2 < 0L) ** GOTO lbl38
                        if (v7 == null) break block31;
                    }
                    if (v6 != 0) break block32;
                }
                v1 /* !! */  = (CallSite)-1;
                return (int)v1 /* !! */ ;
            }
            v6 = this.b;
        }
        
        v7 = var6_4;
lbl38:
        // 2 sources

        if (v7 == null) return v6;
    
        {
            if (v6 < 0) return -1;
            v6 = this.b;
        }
        if (var2_2 < 0L) return v6;
        if (v6 > 0) return -1;
        if (this.c > this.d) return this.b;
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        int n;
        block9: {
            int n2;
            block10: {
                boolean bl;
                n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = g ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5429093057950058872L, (long)l);
                
                n = this.f.W.a().booleanValue();
                if (callSite == null) break block9;
            
                {
                    if (n == 0) break block10;
                    bl = this.f.at.containsKey((Object)Enchantments.BINDING_CURSE);
                }
                if (bl) {
                    n2 -= 2;
                }
            }
            n = n2;
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int c(Object[] objectArray) {
        Object object;
        int n;
        block19: {
            boolean bl;
            n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            ItemStack itemStack = (ItemStack)objectArray[2];
            long l2 = (l = g ^ l) ^ 0x4080A965DB66L;
            CallSite callSite = ZkmStringPool.a("r", (long)8788164901609421786L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this.f, (Object)objectArray2, (long)8834856638264989154L, (long)l);
            if (callSite == null) return (int)object;
        
            {
                if (object == false) break block19;
                bl = itemStack.isDamageableItem();
            }
            if (bl) {
                if (itemStack.getMaxDamage() - itemStack.getDamageValue() <= 0) {
                    return -1;
                }
            }
        }
        object = n;
        return (int)object;
    }
}

