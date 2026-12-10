/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.projectile.FireworkRocketEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.component.Fireworks
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.FireworkRocketEntityAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Fireworks;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent107
implements MinecraftAccessor {
    private static final long a = 118623980862220L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        LocalPlayer localPlayer;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = a ^ l;
            callSite = ZkmStringPool.a("r", (long)3510289863698240784L, (long)l);
            
            localPlayer = ClientComponent107.l.player;
            if (callSite == null) break block7;
        
            {
                if (localPlayer == null) return false;
            }
            localPlayer = ClientComponent107.l.player;
        }
        
        boolean bl = localPlayer.isUsingItem();
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Minecraft minecraft;
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)3932055969937445686L, (long)l);
        
        minecraft = ClientComponent107.l;
    
        {
            if (minecraft.level == null) return false;
        }
        
        
        if (ClientComponent107.l.player == null) {
            return false;
        }
    
    
        Iterator iterator = ClientComponent107.l.level.entitiesForRendering().iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Entity entity;
            Entity entity2 = (Entity)iterator.next();
            
            entity = entity2;
        
            {
                bl = entity instanceof FireworkRocketEntity;
            }
            if (!bl) continue;
            FireworkRocketEntity fireworkRocketEntity = (FireworkRocketEntity)entity2;
            if (ClientComponent107.l.player.equals((Object)((FireworkRocketEntityAccessor)fireworkRocketEntity).getAttachedToEntity())) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)3796003118026641721L, (long)l);
        }
    }

    public static int a(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        ((Long)objectArray[1]).longValue();
        int n = 1;
        Fireworks fireworks = (Fireworks)itemStack.get(DataComponents.FIREWORKS);
        if (fireworks != null) {
            n += fireworks.flightDuration();
        }
        return (int)b * n;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6B3695C4D8E7L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8781694604076940075L;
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

