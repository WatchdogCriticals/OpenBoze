/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent150;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.combat.Surround;
import dev.boze.client.utils.AwaitPacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public class ClientComponent43
implements MinecraftAccessor {
    private static final long a = 42340614800452L;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=10000)
    public void a(ClientComponent5 clientComponent5) {
        AABB aABB;
        long l;
        long l2;
        long l3;
        long l4;
        block28: {
            Surround surround;
            AABB aABB2;
            CallSite callSite;
            long l5 = l4 = a ^ 0x59DB5B86AD6L;
            l3 = l5 ^ 0x2F0E9FFC6CB8L;
            long l6 = l5 ^ 0x4E1222100A7EL;
            l2 = l5 ^ 0x677044BB6ACAL;
            l = l5 ^ 0xEF0FA408FE7L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)7691888513646769607L, (long)l4);
            
            callSite = ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)new Object[0], (long)7497866910451253648L, (long)l4);
        
            {
                if (callSite != false) return;
            }
            if (Surround.x.L.a() == false) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            aABB = AwaitPacketHelper.a(objectArray);
            
            aABB2 = Surround.x.ae;
        
            {
                if (aABB2 == null) break block28;
                surround = Surround.x;
            }
            if (surround.ae.intersects(aABB)) {
                return;
            }
            Surround.x.ae = null;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = aABB;
        objectArray[0] = l;
        BlockPos[] blockPosArray = ClientComponent150.b(objectArray);
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>(Arrays.asList(blockPosArray));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = hashSet.size();
        reference var16_11 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7630619808087592481L, (long)l4);
        Iterator<BlockPos> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            float f;
            BlockPos blockPos = iterator.next();
            
            float f2 = ClientComponent43.l.level.getBlockState(blockPos).getBlock().getExplosionResistance() - 600.0f;
            f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
        
            {
                if (f < 0) continue;
            }
            reference v16 = --var16_11;
            if (v16 > 0) {
                continue;
            }
            break block29;
        }
        return;
        {
            block29: {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)7613248716932664888L, (long)l4);
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l3;
            objectArray3[0] = true;
            ZkmStringPool.a("\u00fd", (Object)Surround.x, (Object)objectArray3, (long)7718051741733247352L, (long)l4);
            return;
        }
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)7613248716932664888L, (long)l4);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int a(Object[] objectArray) {
        int n;
        int n2;
        long l;
        block9: {
            int n3;
            block10: {
                n3 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)302112998911630153L, (long)l);
                
                n2 = n3;
                n = 4;
                if (callSite == null) break block9;
            
                if (n2 != n) break block10;
                return Surround.x.M.a(new Object[0]);
            }
            
            n2 = n3;
            n = (int)b;
        
        }
        
        if (n2 != n) return Surround.x.O.a(new Object[0]);
        return Surround.x.N.a(new Object[0]);
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x53F22375DFB3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7718878100121626779L;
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

