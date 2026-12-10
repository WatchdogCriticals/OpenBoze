/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket
 *  net.minecraft.server.level.BlockDestructionProgress
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.block.state.BlockState
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent105;
import dev.boze.client.gui.components.ClientComponent123;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.mixin.WorldRendererAccessor;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent154
implements MinecraftAccessor {
    public static final ClientComponent154 a;
    private final HashMap b = new HashMap();
    private final ConcurrentHashMap c = new ConcurrentHashMap();
    private final ConcurrentHashMap d = new ConcurrentHashMap();
    private final ConcurrentHashMap e = new ConcurrentHashMap();
    private final ConcurrentHashMap f = new ConcurrentHashMap();
    private final HashMap g = new HashMap();
    private final HashMap h = new HashMap();
    private static final long j;
    private static final long k;

    private ClientComponent154() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public HashMap a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block21: {
            block22: {
                l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = j ^ l;
                callSite = ZkmStringPool.a("r", (long)7248748904954794206L, (long)l);
                
                bl = bl2;
                if (callSite == false) break block21;
            
                {
                    if (!bl) break block22;
                    if (!this.h.isEmpty()) return this.h;
                }
                this.h.putAll(this.d);
                return this.h;
            }
            
            bl = this.g.isEmpty();
        
        }
        
        if (bl) {
            this.g.putAll(this.b);
        }
    
        
        if (ZkmStringPool.a("r", (long)7209618755234338489L, (long)l) != false) return this.g;
    
        {
            ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)7118406812082263487L, (long)l);
        }
        return this.g;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        Map.Entry entry;
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        l = j ^ l;
        Iterator iterator = this.e.entrySet().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)606817944144608301L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            entry = iterator.next();
            
            
            bl = ((BlockPos)entry.getValue()).equals((Object)blockPos);
        
        
            {
                if (!bl) continue;
            }
            return (Integer)entry.getKey();
        }
        iterator = this.f.entrySet().iterator();
        while (true) {
            boolean bl;
            if (!iterator.hasNext()) return -1;
            entry = iterator.next();
            
            
            bl = ((BlockPos)entry.getValue()).equals((Object)blockPos);
            continue;
        
        
            {
                if (!bl) continue;
            }
            break;
        }
        return (Integer)entry.getKey();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        block33: {
            block32: {
                var2_2 = ClientComponent154.j ^ 63841056114105L;
                var6_3 = var1_1.c;
                var4_4 = ZkmStringPool.a("r", (long)-5687008140726888741L, (long)var2_2);
                
                v0 = var6_3;
            
                {
                    if (v0 instanceof ClientboundBlockDestructionPacket == false) return;
                }
                var5_5 = (ClientboundBlockDestructionPacket)var6_3;
                
                if (ClientComponent154.l.player == null) break block32;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2) != ClientComponent154.l.player.getId()) break block32;
                    return;
                }
            }
            
            v6 = this.e.containsKey((int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2));
        
            if (!v6) break block33;
            var6_3 = (BlockPos)this.e.get((int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2));
            
            v8 = var6_3;
        
            {
                if (v8.equals((Object)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5744347218342829286L, (long)var2_2))) break block33;
                v14 = AntiCheat.x.S.a();
            }
            if (!v14.booleanValue()) ** GOTO lbl67
            v15 = this.f;
            v16 = (int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2);
            if (v15.containsKey(v16)) {
                var7_6 = (BlockPos)this.f.get((int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2));
                this.c.remove(var7_6);
                this.d.remove(var7_6);
            }
            
            this.f.put((int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2), var6_3);
            break block33;
lbl67:
            // 1 sources

            this.c.remove(var6_3);
            this.d.remove(var6_3);
        
        }
        this.c.put(ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5744347218342829286L, (long)var2_2), System.currentTimeMillis());
        this.d.put(ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5744347218342829286L, (long)var2_2), this.d.getOrDefault(ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5744347218342829286L, (long)var2_2), Float.valueOf(0.0f)));
        this.e.put((int)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5575863047362734033L, (long)var2_2), ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-5744347218342829286L, (long)var2_2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            long l = j ^ 0x39000D0817F7L;
            CallSite callSite = ZkmStringPool.a("r", (long)7126339481219831459L, (long)l);
            
            if (callSite == false) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        this.g.clear();
        this.h.clear();
        this.b.clear();
        ((WorldRendererAccessor)ClientComponent154.l.level).getBlockBreakingInfos().values().forEach(blockDestructionProgress -> {
            block2: {
                BlockDestructionProgress blockDestructionProgress2;
                float f;
                block3: {
                    long l = j ^ 0xB3B7ED0A19L;
                    f = Math.min(1.0f, Math.max((float)blockDestructionProgress.getProgress() / 8.0f, 0.125f));
                    CallSite callSite = ZkmStringPool.a("r", (long)9154658830571146061L, (long)l);
                    
                    blockDestructionProgress2 = blockDestructionProgress;
                    if (callSite == false) break block2;
                    if (blockDestructionProgress2.getId() != ClientComponent154.l.player.getId()) break block3;
                
                    f = Mth.clamp((float)((float)ClientComponent154.l.gameMode.getDestroyStage() * 0.1f), (float)0.0f, (float)1.0f);
                }
                this.b.put(blockDestructionProgress.getPos(), Float.valueOf(f));
                this.c.put(blockDestructionProgress.getPos(), System.currentTimeMillis());
                this.d.put(blockDestructionProgress.getPos(), Float.valueOf(f));
                blockDestructionProgress2 = this.e.put(blockDestructionProgress.getId(), blockDestructionProgress.getPos());
            }
        });
        this.c.entrySet().forEach(this::lambda$onRotate$1);
        this.d.replaceAll(this::a);
    }

    private float a(BlockPos blockPos, float f) {
        long l;
        long l2 = l = j ^ 0x7F1001FC0F89L;
        long l3 = l2 ^ 0x3CEABC42D4E5L;
        long l4 = l2 ^ 0x1A281534DF7EL;
        
        if (this.b.containsKey(blockPos)) {
            return f;
        }
    
        BlockState blockState = ClientComponent154.l.level.getBlockState(blockPos);
        Object[] objectArray = new Object[3];
        objectArray[2] = l4;
        objectArray[1] = SilentAltMode.Alt;
        objectArray[0] = blockState;
        int n = ClientComponent123.d(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ClientComponent154.l.player.getInventory().getItem(n);
        objectArray2[1] = l3;
        objectArray2[0] = blockPos;
        float f2 = ClientComponent105.a(objectArray2);
        return Math.min(1.0f, f + f2 * (1.0f / AntiCheat.x.R.a(new Object[0]).floatValue()));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$1(Map.Entry var1_1) {
        var2_2 = ClientComponent154.j ^ 113412846848525L;
        var4_3 = var2_2 ^ 97689517295567L;
        var6_4 = ZkmStringPool.a("r", (long)9126523822767593839L, (long)var2_2);
        
        v0 = ClientComponent154.l.level.getBlockState((BlockPos)var1_1.getKey()).isAir();
        if (var6_4 != false) return;
    
        {
            if (v0) ** GOTO lbl40
            cfr_temp_0 = System.currentTimeMillis() - (Long)var1_1.getValue() - ClientComponent154.k;
            if ((cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) > 0) ** GOTO lbl40
        }
        v7 = new Object[2];
        v7[1] = var4_3;
        v7[0] = (BlockPos)var1_1.getKey();
        if (this.a(v7) != ClientComponent154.l.player.getId()) return;
        
        
        if (ClientComponent154.l.gameMode.isDestroying() != false) return;
    
lbl40:
        // 3 sources

        this.c.remove(var1_1.getKey());
        this.d.remove(var1_1.getKey());
        var7_5 = var1_1;
        v0 = this.f.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRotate$2(java.util.Map$Entry java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((Map.Entry)var7_5));
        return;
    
    }

    private static /* synthetic */ boolean lambda$onRotate$2(Map.Entry entry, Map.Entry entry2) {
        return ((BlockPos)entry2.getValue()).equals(entry.getKey());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = 8006479671483L;
        long l = j ^ 0x65395D74CDF1L;
        if (ZkmStringPool.a("r", (long)-5090212087398654317L, (long)l) != false) {
            ZkmStringPool.a("r", (boolean)true, (long)-4705531775404176956L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7794413209745561260L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new ClientComponent154();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

