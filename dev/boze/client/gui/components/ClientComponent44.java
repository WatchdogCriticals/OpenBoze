/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class ClientComponent44
implements MinecraftAccessor {
    private int a = -1;
    private int b = -1;
    private int c = -1;
    private Vec3 d;
    private static final long e = 7798609085299L;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] var1_1) {
        block31: {
            block30: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (LivingEntity)var1_1[1];
                var5_4 = (Integer)var1_1[2];
                var6_5 = (var2_2 = ClientComponent44.e ^ var2_2) ^ 36349035192173L;
                var9_6 = Math.min((int)ClientComponent44.f, Math.max(0, var5_4));
                var8_7 = ZkmStringPool.a("r", (long)3795891203916610946L, (long)var2_2);
                
                if (var9_6 == 0) {
                    return var4_3.position();
                }
            
                
                v1 = this.d;
                if (var8_7 == null) return v1;
            
                {
                    if (v1 == null) break block30;
                    v10 = this;
                }
                if (var2_2 <= 0L) break block31;
                if (v10.c != var4_3.getId()) break block30;
                v10 = this;
                if (var2_2 >= 0L) {
                    if (v10.b == var9_6) {
                        v10 = this;
                        if (var2_2 >= 0L) {
                            if (v10.a == ClientComponent44.l.player.tickCount) {
                                return this.d;
                            } else {
                                ** GOTO lbl56
                            }
                        } else {
                            ** GOTO lbl55
                        }
                    } else {
                        ** GOTO lbl54
                    }
                }
                break block31;
lbl54:
                // 2 sources

                break block30;
lbl55:
                // 2 sources

                break block31;
            }
            v11 = new Object[3];
            v11[2] = var6_5;
            v11[1] = var9_6;
            v11[0] = var4_3;
            this.d = ZkmStringPool.a("r", (Object)v11, (long)3971055310522891577L, (long)var2_2);
            this.c = var4_3.getId();
            this.b = var9_6;
            v10 = this;
        }
        v10.a = ClientComponent44.l.player.tickCount;
        v1 = this.d;
        return v1;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Vec3 b(Object[] objectArray) {
        Player player;
        LivingEntity livingEntity;
        int n;
        LivingEntity livingEntity2;
        block22: {
            block23: {
                long l;
                long l2;
                block24: {
                    double d;
                    block28: {
                        block27: {
                            double d2;
                            block26: {
                                livingEntity2 = (LivingEntity)objectArray[0];
                                n = (Integer)objectArray[1];
                                l2 = (Long)objectArray[2];
                                l = (l2 = e ^ l2) ^ 0x28552429F3CBL;
                                CallSite callSite = ZkmStringPool.a("r", (long)-6290524924817890916L, (long)l2);
                                try {
                                    livingEntity = livingEntity2;
                                    if (callSite == null) break block22;
                                    if (!(livingEntity instanceof Player)) break block23;
                                }
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                                }
                                player = (Player)livingEntity2;
                                double d3 = player.xo - player.getX();
                                double d4 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                {
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                                    }
                                }
                                if (d4 != false) break block24;
                                double d5 = player.yo - player.getY();
                                d2 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                break block26;
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                                }
                            }
                            if (d2 != false) break block24;
                            break block27;
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                            }
                        }
                        double d6 = player.zo - player.getZ();
                        d = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                        break block28;
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                        }
                    }
                    try {
                        if (d == false) {
                            return player.position();
                        }
                        break block24;
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                    }
                }
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l;
                    objectArray2[1] = player;
                    objectArray2[0] = n;
                    Pair pair = ClientComponent100.a(objectArray2);
                    Pair pair2 = pair;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                        }
                    }
                    try {
                        if (pair2 != null) {
                            return ((LocalPlayer)pair.getFirst()).position();
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-6112729335106153301L, (long)l2);
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            livingEntity = livingEntity2;
        }
        player = livingEntity.position().subtract(livingEntity2.xo, livingEntity2.yo, livingEntity2.zo);
        return livingEntity2.position().add(player.x * (double)n, 0.0, player.z * (double)n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = e ^ 0xF9E85A4A5DCL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -830052028462121148L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

