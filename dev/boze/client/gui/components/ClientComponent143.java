/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$Action
 *  net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket$Entry
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.UuidHelper;
import dev.boze.client.utils.UuidHelper2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.ModuleState10;
import java.security.Key;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;

public class ClientComponent143
implements MinecraftAccessor {
    public static final ClientComponent143 a;
    private long b = 0L;
    private static final long c;
    private static final long d;

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        this.b = System.currentTimeMillis();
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
        block41: {
            block42: {
                var2_2 = ClientComponent143.c ^ 68924361824185L;
                var4_3 = ZkmStringPool.a("r", (long)-7092663638063506177L, (long)var2_2);
                
                if (System.currentTimeMillis() - this.b < ClientComponent143.d) {
                    return;
                }
            
                var7_4 = var1_1.c;
                
                if (!(var7_4 instanceof ClientboundPlayerInfoUpdatePacket)) break block41;
            
                var5_5 = (ClientboundPlayerInfoUpdatePacket)var7_4;
                
                v2 = var5_5;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)v2, (long)-7168334038667495825L, (long)var2_2).contains(ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER)) break block42;
                    return;
                }
            }
            var7_4 = ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-7197641917659506012L, (long)var2_2).iterator();
            while (var7_4.hasNext() != false) {
                block44: {
                    block43: {
                        var8_6 = (ClientboundPlayerInfoUpdatePacket.Entry)var7_4.next();
                        var9_8 = ZkmStringPool.a("\u00fd", (Object)var8_6, (long)-6960048153328096611L, (long)var2_2);
                        
                        
                        v5 = var9_8;
                    
                        if (v5 != null) {
                        }
                        ** GOTO lbl48
                    
                        
                        
                        if (var9_8.name() != null) break block43;
                    
lbl48:
                        // 2 sources

                        v9 = "";
                        break block44;
                    
                    }
                    v9 = var9_8.name();
                }
                var10_10 = v9;
                v11 = new Object[2];
                v11[1] = ZkmStringPool.a("\u00fd", (Object)var8_6, (long)-7118512699279915155L, (long)var2_2);
                v11[0] = var10_10;
                Bootstrap.d.post(UuidHelper.a(v11));
            }
            return;
        }
        var7_4 = var1_1.c;
        
        v12 = var7_4 instanceof ClientboundPlayerInfoRemovePacket;
    
        if (v12 == false) return;
        var6_12 = (ClientboundPlayerInfoRemovePacket)var7_4;
        var7_4 = ZkmStringPool.a("\u00fd", (Object)var6_12, (long)-7001191104673094731L, (long)var2_2).iterator();
        while (var7_4.hasNext() != false) {
            block45: {
                var8_7 = (UUID)var7_4.next();
                var9_9 = "";
                
                if (ClientComponent143.l.getConnection() == null) break block45;
            
                var10_11 = ClientComponent143.l.getConnection().getPlayerInfo(var8_7);
                
                v15 = var10_11;
            
                {
                    if (v15 == null) break block45;
                    ** if (var10_11.getProfile() == null) goto lbl103
                }
lbl-1000:
                // 1 sources

                {
                    if (var10_11.getProfile().name() != null) {
                        var9_9 = var10_11.getProfile().name();
                    }
                }
            }
            v21 = new Object[2];
            v21[1] = var8_7;
            v21[0] = var9_9;
            Bootstrap.d.post(UuidHelper2.a(v21));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 7030373862585L;
        long l = c ^ 0x46D03A69E7B4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5989565050465942854L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new ClientComponent143();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

