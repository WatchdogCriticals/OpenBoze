/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientHelper10 {
    private static final long a = 33797123516494L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ItemStack[] a(Object[] objectArray) {
        ItemStack[] itemStackArray;
        block5: {
            LivingEntity livingEntity = (LivingEntity)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)8595846579597508266L, (long)l);
            
            ItemStack[] itemStackArray2 = new ItemStack[4];
            itemStackArray2[0] = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
            itemStackArray2[1] = livingEntity.getItemBySlot(EquipmentSlot.CHEST);
            itemStackArray2[2] = livingEntity.getItemBySlot(EquipmentSlot.LEGS);
            itemStackArray = itemStackArray2;
            itemStackArray2[3] = livingEntity.getItemBySlot(EquipmentSlot.FEET);
            if (callSite != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)8434324279272114104L, (long)l) == false ? 1 : 0) != 0, (long)8425293117513299565L, (long)l);
            }
        }
        return itemStackArray;
    }

    public static ItemStack a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        return livingEntity.getItemBySlot(EquipmentSlot.CHEST);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(ItemStack itemStack) {
        int n;
        ItemStack itemStack2;
        CallSite callSite;
        long l;
        block10: {
            l = a ^ 0x22903FA2F2BAL;
            callSite = ZkmStringPool.a("r", (long)6741606095569507438L, (long)l);
            
            itemStack2 = itemStack;
            if (callSite == null) break block10;
        
            {
                if (itemStack2.getItem() != Items.ELYTRA) return 0 != 0;
            }
            itemStack2 = itemStack;
        }
        
        n = itemStack2.getDamageValue();
        if (callSite == null) return n != 0;
    
        {
            if (n >= itemStack.getMaxDamage() - (int)b) return 0 != 0;
        }
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block20: {
            block19: {
                block18: {
                    var2_1 = (Long)var0[0];
                    var1_2 = (Item)var0[1];
                    var2_1 = ClientHelper10.a ^ var2_1;
                    var4_3 = ZkmStringPool.a("r", (long)1293626979234158611L, (long)var2_1);
                    
                    v0 = var1_2;
                    v1 = Items.GOLDEN_HELMET;
                    if (var4_3 == null) break block18;
                
                    {
                        if (v0 == v1) return true;
                    }
                    v0 = var1_2;
                    v1 = Items.GOLDEN_CHESTPLATE;
                }
                
                v4 = var4_3;
                if (var2_1 >= 0L) {
                    if (v4 == null) break block19;
                }
                ** GOTO lbl38
            
                {
                    if (v0 == v1) return true;
                }
                v0 = var1_2;
                v1 = Items.GOLDEN_LEGGINGS;
            }
            
            if (var2_1 <= 0L) break block20;
            v4 = var4_3;
lbl38:
            // 2 sources

            if (v4 == null) break block20;
        
            {
                if (v0 == v1) return true;
            }
            v0 = var1_2;
            v1 = Items.GOLDEN_BOOTS;
        }
        
        if (v0 != v1) return false;
        return true;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x62C4FA757161L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4572962235186020914L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

