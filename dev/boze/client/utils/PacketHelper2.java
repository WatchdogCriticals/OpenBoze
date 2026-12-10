/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundClientTickEndPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class PacketHelper2 {
    private Vec3 a;
    private Vec3 b = Vec3.ZERO;
    private boolean c;
    private boolean d;
    private static final long e = 83445728644396L;

    public void a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        this.a = vec3;
        this.b = Vec3.ZERO;
        this.c = false;
        this.d = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block25: {
            block27: {
                block28: {
                    block26: {
                        block24: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (Packet)var1_1[1];
                            var3_2 = PacketHelper2.e ^ var3_2;
                            var5_4 = ZkmStringPool.a("r", (long)7709407357604940233L, (long)var3_2);
                            
                            v0 /* !! */  = var2_3 instanceof ServerboundMovePlayerPacket;
                            if (var5_4 == false) break block24;
                            if (v0 /* !! */ ) {
                            }
                            ** GOTO lbl40
                        
                            var6_5 = (ServerboundMovePlayerPacket)var2_3;
                            
                            this.d = ZkmStringPool.a("\u00fd", (Object)var6_5, (long)7529747852867299359L, (long)var3_2);
                            if (ZkmStringPool.a("\u00fd", (Object)var6_5, (long)7723461254841016913L, (long)var3_2) == false) {
                                return;
                            }
                        
                            var7_6 = new Vec3((double)ZkmStringPool.a("\u00fd", (Object)var6_5, (double)0.0, (long)7721904445028124876L, (long)var3_2), (double)ZkmStringPool.a("\u00fd", (Object)var6_5, (double)0.0, (long)7631709300173744970L, (long)var3_2), (double)ZkmStringPool.a("\u00fd", (Object)var6_5, (double)0.0, (long)7620086513864590663L, (long)var3_2));
                            
                            v3 = this;
                            v4 = this.a;
                        
                            {
                                v7 = v4 == null ? Vec3.ZERO : var7_6.subtract(this.a);
                            }
                            
                            v3.b = v7;
                            this.a = var7_6;
                            this.c = true;
                            v0 /* !! */  = var5_4;
                            if (var3_2 < 0L) break block24;
                            if (v0 /* !! */ ) break block25;
lbl40:
                            // 2 sources

                            v0 /* !! */  = var2_3 instanceof ServerboundClientTickEndPacket;
                        
                        }
                        
                        if (var3_2 < 0L || var5_4 == false) break block26;
                    
                        {
                            if (!v0 /* !! */ ) break block25;
                            v12 = this;
                            v13 /* !! */  = var5_4;
                            if (var3_2 <= 0L) break block27;
                            if (!v13 /* !! */ ) break block28;
                        }
                        v0 /* !! */  = v12.c;
                    }
                    
                    if (!v0 /* !! */ ) {
                        this.b = Vec3.ZERO;
                    }
                
                    v12 = this;
                }
                v13 /* !! */  = false;
            }
            v12.c = v13 /* !! */ ;
        }
    }

    public Vec3 a(Object[] objectArray) {
        double d;
        double d2;
        Vec3 vec3;
        Vec3 vec32;
        long l = (Long)objectArray[0];
        l = e ^ l;
        
        Vec3 vec33;
        vec32 = vec33;
        vec3 = vec33;
        d2 = this.b.x;
        d = this.d ? 0.0 : this.b.y;
    
        vec32(d2, d, this.b.z);
        return vec3;
    }
}

