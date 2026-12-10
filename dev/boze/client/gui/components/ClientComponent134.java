/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode2;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState6;
import java.lang.invoke.CallSite;
import java.util.Random;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent134
implements MinecraftAccessor {
    private static final Random a;
    private static final long b;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        ModeComponent3 modeComponent3;
        long l;
        long l2;
        long l3;
        Vec3 vec3;
        block7: {
            ModeComponent3 modeComponent32;
            block8: {
                modeComponent32 = (ModeComponent3)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                int n = (Integer)objectArray[2];
                int n2 = (Integer)objectArray[3];
                int n3 = (Integer)objectArray[4];
                long l4 = l3 = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ b;
                l2 = l4 ^ 0x11A99E6137D1L;
                l = l4 ^ 0x15F5B706CC00L;
                long l5 = l4 ^ 0x62E1B8454932L;
                CallSite callSite = ZkmStringPool.a("r", (long)3186073565303569966L, (long)l3);
                
                modeComponent3 = modeComponent32;
                if (callSite != false) break block7;
            
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = modeComponent3;
                objectArray2[0] = l5;
                if (ClientComponent134.b(objectArray2)) break block8;
                return false;
            }
            modeComponent3 = modeComponent32;
        }
        
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        bl = modeComponent3.a(objectArray3) == NCPGrimMode2.Grim;
    
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = vec3;
        objectArray4[1] = l;
        objectArray4[0] = bl;
        ClientComponent134.a(objectArray4);
        return true;
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ModeComponent3 modeComponent3 = (ModeComponent3)objectArray[1];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0x793ACA896BE5L;
        long l4 = l2 ^ 0x47F33FE2F812L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l4;
        objectArray3[1] = modeComponent3.d(new Object[0]);
        objectArray3[0] = modeComponent3.a((Object[])objectArray2).interactMode;
        return ClientComponent134.c(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        long l3;
        block21: {
            long l4;
            NCPGrimMode4 nCPGrimMode4;
            block20: {
                nCPGrimMode4 = (NCPGrimMode4)((Object)objectArray[0]);
                boolean bl2 = (Boolean)objectArray[1];
                l3 = (Long)objectArray[2];
                long l5 = l3 = b ^ l3;
                l2 = l5 ^ 0x282D8183CA4BL;
                l4 = l5 ^ 0x6E098B9541F0L;
                l = l5 ^ 0x2F697E41A9B8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6925321943438255009L, (long)l3);
                
                boolean bl3 = bl2;
                if (callSite == false) return bl3;
                if (bl3) break block20;
                return true;
            
            }
            
            if (nCPGrimMode4 != NCPGrimMode4.NCP) break block21;
        
            {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                if (!ClientComponent134.d(objectArray2)) return false;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            
            if (!FloatState6.a(objectArray3)) return false;
            return true;
        
        }
        
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        bl = ClientComponent134.d(objectArray4);
    
        {
            if (bl) return true;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l2;
            if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray5, (long)-6997058486673239538L, (long)l3) == false) return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean d(Object[] objectArray) {
        double d;
        block35: {
            boolean bl;
            CallSite callSite;
            long l;
            block33: {
                block34: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    block27: {
                                        block28: {
                                            l = (Long)objectArray[0];
                                            l = b ^ l;
                                            callSite = ZkmStringPool.a("r", (long)2547477705889784033L, (long)l);
                                            
                                            bl = ClientComponent134.l.options.keyJump.isDown();
                                            if (callSite == false) break block27;
                                        
                                            if (!bl) break block28;
                                            return false;
                                        }
                                        bl = ClientComponent134.l.options.keyUp.isDown();
                                    }
                                    
                                    if (callSite == false) break block29;
                                
                                    if (!bl) break block30;
                                    return false;
                                }
                                bl = ClientComponent134.l.options.keyDown.isDown();
                            }
                            
                            if (callSite == false) break block31;
                        
                            if (!bl) break block32;
                            return false;
                        }
                        bl = ClientComponent134.l.options.keyLeft.isDown();
                    }
                    
                    if (callSite == false) break block33;
                
                    if (!bl) break block34;
                    return false;
                }
                
                bl = ClientComponent134.l.options.keyRight.isDown();
            
            }
            
            if (bl) {
                return false;
            }
        
            Vec3 vec3 = ClientComponent134.l.player.position();
            
            double d2 = vec3.distanceToSqr(ClientComponent134.l.player.xo, ClientComponent134.l.player.yo, ClientComponent134.l.player.zo) - 0.0;
            d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
            if (callSite == false) return (boolean)d;
            if (d > 0) break block35;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean e(Object[] objectArray) {
        float f;
        float f2;
        block5: {
            boolean bl;
            f2 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            f = ((Float)objectArray[2]).floatValue();
            long l2 = (l = b ^ l) ^ 0x18D4AACBFF28L;
            CallSite callSite = ZkmStringPool.a("r", (long)2394831704834155143L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = FloatState6.a(objectArray2);
            if (callSite == false) return bl;
        
            if (bl) break block5;
            return false;
        }
        FloatState6.b(new Object[0]);
        f = Math.clamp(f, -90.0f, 90.0f);
        ClientComponent134.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Rot(f2, f, ClientComponent134.l.player.onGround(), ClientComponent134.l.player.horizontalCollision));
        ((ClientPlayerEntityAccessor)ClientComponent134.l.player).setLastYawClient(f2);
        ((ClientPlayerEntityAccessor)ClientComponent134.l.player).setLastPitchClient(f);
        return true;
    }

    public static void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        long l = (Long)objectArray[1];
        Vec3 vec3 = (Vec3)objectArray[2];
        long l2 = (l = b ^ l) ^ 0x57C30E68A29FL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = vec3;
        objectArray2[1] = l2;
        objectArray2[0] = bl;
        ClientComponent134.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        block13: {
            float[] fArray;
            long l;
            long l2;
            Vec3 vec3;
            block10: {
                float[] fArray2;
                CallSite callSite;
                long l3;
                boolean bl;
                block12: {
                    block11: {
                        Object object;
                        long l4;
                        long l5;
                        block9: {
                            boolean bl2 = (Boolean)objectArray[0];
                            l5 = (Long)objectArray[1];
                            vec3 = (Vec3)objectArray[2];
                            bl = (Boolean)objectArray[3];
                            long l6 = l5 = b ^ l5;
                            long l7 = l6 ^ 0x4F09BF4A15F4L;
                            l3 = l6 ^ 0x1D3F9969E615L;
                            l2 = l6 ^ 0x2C6583DCE151L;
                            l4 = l6 ^ 0x6FCEA6C10C2CL;
                            l = l6 ^ 0x1B8BF33A7461L;
                            callSite = ZkmStringPool.a("r", (long)4637361016587207648L, (long)l5);
                            
                            object = bl2;
                            if (callSite == false) break block9;
                        
                            {
                                if (!object) break block10;
                            }
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l7;
                            object = ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray2, (long)4709097546972941745L, (long)l5);
                        }
                        
                        if (!object) break block11;
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l4;
                        objectArray3[1] = vec3;
                        objectArray3[0] = new Vec3(((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastXClient(), ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastYClient() + (double)ClientComponent134.l.player.getEyeHeight(ClientComponent134.l.player.getPose()), ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastZClient());
                        fArray2 = ClientComponent102.b(objectArray3);
                        break block12;
                    
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l2;
                    objectArray4[0] = vec3;
                    fArray2 = ClientComponent102.a(objectArray4);
                }
                fArray = fArray2;
                fArray = new float[]{fArray[0] + a.nextFloat(-0.01f, 0.01f), fArray[1] + a.nextFloat(-0.01f, 0.01f)};
                fArray[1] = Math.clamp(fArray[1], -90.0f, 90.0f);
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = bl;
                objectArray5[2] = Float.valueOf(fArray[1]);
                objectArray5[1] = Float.valueOf(fArray[0]);
                objectArray5[0] = l3;
                ClientComponent134.e(objectArray5);
                if (callSite != false) break block13;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l2;
            objectArray6[0] = vec3;
            fArray = ClientComponent102.a(objectArray6);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = Float.valueOf(fArray[1]);
            objectArray7[1] = l;
            objectArray7[0] = Float.valueOf(fArray[0]);
            ClientComponent134.e(objectArray7);
        }
    }

    public static void c(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        float f2 = ((Float)objectArray[3]).floatValue();
        long l2 = (l = b ^ l) ^ 0x1FB014137258L;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = false;
        objectArray2[3] = Float.valueOf(f2);
        objectArray2[2] = l2;
        objectArray2[1] = Float.valueOf(f);
        objectArray2[0] = bl;
        ClientComponent134.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        boolean bl;
        long l;
        float f;
        float f2;
        block10: {
            boolean bl2 = (Boolean)objectArray[0];
            f2 = ((Float)objectArray[1]).floatValue();
            long l2 = (Long)objectArray[2];
            f = ((Float)objectArray[3]).floatValue();
            boolean bl3 = (Boolean)objectArray[4];
            long l3 = l2 = b ^ l2;
            long l4 = l3 ^ 0x6760A672BB7FL;
            l = l3 ^ 0x61D4CC21290BL;
            CallSite callSite = ZkmStringPool.a("r", (long)2288406333035859419L, (long)l2);
            
            if (ClientComponent134.l.player == null) {
                return;
            }
        
            
            bl = bl2;
            if (callSite != false) return;
        
            {
                if (!bl) break block10;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = bl3;
            objectArray2[2] = Float.valueOf(f);
            objectArray2[1] = Float.valueOf(f2);
            objectArray2[0] = l4;
            ClientComponent134.e(objectArray2);
            return;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = Float.valueOf(f);
        objectArray3[1] = l;
        objectArray3[0] = Float.valueOf(f2);
        bl = ClientComponent134.e(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] var0) {
        block14: {
            block13: {
                var3_1 = (Long)var0[0];
                var2_2 = ((Float)var0[1]).floatValue();
                var5_3 = ((Float)var0[2]).floatValue();
                var1_4 = (Boolean)var0[3];
                var6_5 = (var3_1 = ClientComponent134.b ^ var3_1) ^ 97052479383271L;
                var8_6 = ZkmStringPool.a("r", (long)-5528133310222946061L, (long)var3_1);
                
                if (var8_6 == false) break block13;
            
                {
                    v3 = new Object[1];
                    v3[0] = var6_5;
                    if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)v3, (long)-5599940222436983134L, (long)var3_1) == false && !var1_4) ** GOTO lbl28
                }
                ClientComponent134.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastXClient(), ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastYClient(), ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastZClient(), var2_2, var5_3, ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastOnGround(), ((ClientPlayerEntityAccessor)ClientComponent134.l.player).getLastHorizontalCollision()));
            }
            
            if (var8_6 != false) break block14;
lbl28:
            // 2 sources

            ClientComponent134.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(ClientComponent134.l.player.getX(), ClientComponent134.l.player.getY(), ClientComponent134.l.player.getZ(), var2_2, var5_3, ClientComponent134.l.player.onGround(), ClientComponent134.l.player.horizontalCollision));
        
        }
        
        ((ClientPlayerEntityAccessor)ClientComponent134.l.player).setLastYawClient(var2_2);
        ((ClientPlayerEntityAccessor)ClientComponent134.l.player).setLastPitchClient(var5_3);
        if (ZkmStringPool.a("r", (long)-5588522759007682363L, (long)var3_1) != false) return;
        ZkmStringPool.a("r", (int)(++var8_6), (long)-5741067057070971106L, (long)var3_1);
        return;
    
    }

    static {
        b = 11488713315590L;
        a = new Random();
    }
}

