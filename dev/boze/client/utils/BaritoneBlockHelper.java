/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.BlockHelper8;
import dev.boze.client.utils.access.ClientAccessor26;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class BaritoneBlockHelper {
    private static final boolean a;
    private static final long c;

    public static boolean a() {
        return a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Object[] objectArray) {
        String string;
        block5: {
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1609466037605821022L, (long)l);
            
            if (callSite == null) return;
        
            if (a) break block5;
            return;
        }
        BlockHelper8.a(new Object[]{string});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        long l;
        ClientAccessor26 clientAccessor26;
        block5: {
            clientAccessor26 = (ClientAccessor26)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = c ^ l2) ^ 0x453CA7179F7EL;
            CallSite callSite = ZkmStringPool.a("r", (long)54826572337970377L, (long)l2);
            
            if (callSite == null) return;
        
            if (a) break block5;
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientAccessor26;
        objectArray2[0] = l;
        BlockHelper8.b(objectArray2);
    }

    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        
        if (!a) {
            return;
        }
    
        BlockHelper8.c(new Object[0]);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        
        if (!a) {
            return;
        }
    
        BlockHelper8.d(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)3306664529423225320L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.a(new Object[0]);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        block5: {
            long l2 = (Long)objectArray[0];
            l = (l2 = c ^ l2) ^ 0x31EFCA10F217L;
            CallSite callSite = ZkmStringPool.a("r", (long)3690680380889943868L, (long)l2);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        bl = BlockHelper8.b(objectArray2);
        return bl;
    }

    public static void e(Object[] objectArray) {
        int n;
        long l;
        int n2;
        block2: {
            int n3;
            block3: {
                long l2 = (Long)objectArray[0];
                n3 = (Integer)objectArray[1];
                n2 = (Integer)objectArray[2];
                l = (l2 = c ^ l2) ^ 0x17802AAF17FCL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5718276116796453713L, (long)l2);
                
                n = a;
                if (callSite == null) break block2;
                if (n != 0) break block3;
            
                return;
            }
            n = n3;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = n2;
        objectArray2[1] = l;
        objectArray2[0] = n;
        BlockHelper8.e(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void f(Object[] objectArray) {
        long l;
        BlockPos blockPos;
        block5: {
            long l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = (l2 = c ^ l2) ^ 0x71205682AD9DL;
            CallSite callSite = ZkmStringPool.a("r", (long)5351378370702521928L, (long)l2);
            
            if (callSite == null) return;
        
            if (a) break block5;
            return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockPos;
        objectArray2[0] = l;
        BlockHelper8.f(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-7306326078993242479L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.c(new Object[0]);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(Object[] objectArray) {
        boolean bl;
        long l;
        block5: {
            int n = (Integer)objectArray[0];
            int n2 = (Integer)objectArray[1];
            int n3 = (Integer)objectArray[2];
            long l2 = ((long)n << 48 | (long)n2 << 48 >>> 16 | (long)n3 << 32 >>> 32) ^ c;
            l = l2 ^ 0x41FEFD728C86L;
            CallSite callSite = ZkmStringPool.a("r", (long)1837168937982354805L, (long)l2);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        bl = BlockHelper8.d(objectArray2);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean f(Object[] objectArray) {
        boolean bl;
        long l;
        block5: {
            long l2 = (Long)objectArray[0];
            l = (l2 = c ^ l2) ^ 0x1DCE8718051CL;
            CallSite callSite = ZkmStringPool.a("r", (long)7541201991365596332L, (long)l2);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        bl = BlockHelper8.e(objectArray2);
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void g(Object[] objectArray) {
        Block[] blockArray;
        block5: {
            long l = (Long)objectArray[0];
            blockArray = (Block[])objectArray[1];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2490895503495585435L, (long)l);
            
            if (callSite == null) return;
        
            if (a) break block5;
            return;
        }
        BlockHelper8.h(new Object[]{blockArray});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean g(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2867118737169177538L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.f(new Object[0]);
        return bl;
    }

    public static void h(Object[] objectArray) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6357628134457058353L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (bl) break block3;
            
                return;
            }
            bl = bl2;
        }
        BlockHelper8.i(new Object[]{bl});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean h(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1101508285072929603L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.g(new Object[0]);
        return bl;
    }

    public static void i(Object[] objectArray) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2502922790734651064L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (bl) break block3;
            
                return;
            }
            bl = bl2;
        }
        BlockHelper8.j(new Object[]{bl});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean i(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4910160298026448944L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.h(new Object[0]);
        return bl;
    }

    public static void j(Object[] objectArray) {
        boolean bl;
        block2: {
            boolean bl2;
            block3: {
                bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-777155642089928387L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (bl) break block3;
            
                return;
            }
            bl = bl2;
        }
        BlockHelper8.k(new Object[]{bl});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean j(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6045677858244964333L, (long)l);
            
            bl = a;
            if (callSite == null) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = BlockHelper8.i(new Object[0]);
        return bl;
    }

    public static void k(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7653503636086494781L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.p(new Object[]{bl});
        }
    }

    public static void l(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7517108309274170458L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.r(new Object[]{bl});
        }
    }

    public static void m(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3238986303218241785L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.q(new Object[]{bl});
        }
    }

    public static void n(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7265312191619766488L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.F(new Object[]{bl});
        }
    }

    public static void o(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3259542201068343608L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.G(new Object[]{bl});
        }
    }

    public static void p(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8681568842396304497L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.H(new Object[]{bl});
        }
    }

    public static void q(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                int n = (Integer)objectArray[0];
                int n2 = (Integer)objectArray[1];
                boolean bl2 = (Boolean)objectArray[2];
                long l = ((long)n << 32 | (long)n2 << 32 >>> 32) ^ c;
                CallSite callSite = ZkmStringPool.a("r", (long)8612733217223117709L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.I(new Object[]{bl});
        }
    }

    public static void r(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1949554151694591750L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.J(new Object[]{bl});
        }
    }

    public static void s(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1304943186318913048L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.K(new Object[]{bl});
        }
    }

    public static void t(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4963990179143530728L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.L(new Object[]{bl});
        }
    }

    public static void u(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2085892431944671481L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.M(new Object[]{bl});
        }
    }

    public static void v(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7148814416220233534L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.N(new Object[]{bl});
        }
    }

    public static void w(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1323743936765357653L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.O(new Object[]{bl});
        }
    }

    public static void x(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3002855303350834600L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.P(new Object[]{bl});
        }
    }

    public static void y(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7018395288934522222L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.Q(new Object[]{bl});
        }
    }

    public static void z(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7947974795426370119L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.R(new Object[]{bl});
        }
    }

    public static void A(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6164657271172606343L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.S(new Object[]{bl});
        }
    }

    public static void B(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1011244260314378755L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.T(new Object[]{bl});
        }
    }

    public static void C(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6660788897273258084L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.U(new Object[]{bl});
        }
    }

    public static void D(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3629955475463130732L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.V(new Object[]{bl});
        }
    }

    public static void E(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1358529312504147666L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.W(new Object[]{bl});
        }
    }

    public static void F(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)18502501005655114L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.X(new Object[]{bl});
        }
    }

    public static void G(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8289978378909028096L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.Y(new Object[]{bl});
        }
    }

    public static void H(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8091941882031410248L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.s(new Object[]{bl});
        }
    }

    public static void I(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4606689787099399142L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.t(new Object[]{bl});
        }
    }

    public static void J(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6015276177674317681L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.Z(new Object[]{bl});
        }
    }

    public static void K(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3194304403390910560L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aa(new Object[]{bl});
        }
    }

    public static void L(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1141352826366784477L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ab(new Object[]{bl});
        }
    }

    public static void M(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7646799461824108053L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ac(new Object[]{bl});
        }
    }

    public static void N(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x23C0CD5CFE34L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1664127019360971540L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.y(new Object[]{bl2});
        }
    }

    public static void O(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3151394108869040056L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ad(new Object[]{bl});
        }
    }

    public static void P(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3125514477059823468L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ae(new Object[]{bl});
        }
    }

    public static void Q(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8377046719080728651L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.af(new Object[]{bl});
        }
    }

    public static void R(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6608696735873542077L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ag(new Object[]{bl});
        }
    }

    public static void S(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5625929271194202649L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ah(new Object[]{bl});
        }
    }

    public static void T(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4796309613707837060L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ai(new Object[]{bl});
        }
    }

    public static void U(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4730672100173725101L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aj(new Object[]{bl});
        }
    }

    public static void V(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2109578206339064141L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ak(new Object[]{bl});
        }
    }

    public static void W(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x26216F4EEB6CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-162181627230944844L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.o(new Object[]{bl2});
        }
    }

    public static void X(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x6BE1ED5FD762L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4489634267036435014L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.al(new Object[]{bl2});
        }
    }

    public static void Y(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x32F67066541CL;
                CallSite callSite = ZkmStringPool.a("r", (long)4814282564760420036L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.am(new Object[]{bl2});
        }
    }

    public static void Z(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x3A34E722ADBDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4940786621011048603L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.l(new Object[]{bl2});
        }
    }

    public static void aa(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x25D04A7588CCL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7052686106009705964L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.m(new Object[]{bl2});
        }
    }

    public static void ab(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3174359176596672518L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.an(new Object[]{bl});
        }
    }

    public static void ac(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4028370439700401132L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ao(new Object[]{bl});
        }
    }

    public static void ad(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7856251992299573517L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ap(new Object[]{bl});
        }
    }

    public static void ae(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5594227570634633641L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aq(new Object[]{bl});
        }
    }

    public static void af(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4889997847536058327L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ar(new Object[]{bl});
        }
    }

    public static void ag(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7908650539650486731L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.as(new Object[]{bl});
        }
    }

    public static void ah(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4079990455267411093L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.at(new Object[]{bl});
        }
    }

    public static void ai(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)9013841088918487324L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.au(new Object[]{bl});
        }
    }

    public static void aj(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2372049641085394145L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.av(new Object[]{bl});
        }
    }

    public static void ak(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3870392904882571710L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aw(new Object[]{bl});
        }
    }

    public static void al(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x46ADE0A2EA14L;
                CallSite callSite = ZkmStringPool.a("r", (long)-232023170609970996L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.ax(new Object[]{bl2});
        }
    }

    public static void am(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x4B8DA57F57FCL;
                CallSite callSite = ZkmStringPool.a("r", (long)4697180776783920420L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.ay(new Object[]{bl2});
        }
    }

    public static void an(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8480023728776841637L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.az(new Object[]{bl});
        }
    }

    public static void ao(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x487AD7E33F83L;
                CallSite callSite = ZkmStringPool.a("r", (long)2977089295709623643L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aA(new Object[]{bl2});
        }
    }

    public static void ap(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7999819463261208L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aB(new Object[]{bl});
        }
    }

    public static void aq(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x2E6FE98A6724L;
                CallSite callSite = ZkmStringPool.a("r", (long)8212270927099629052L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aC(new Object[]{bl2});
        }
    }

    public static void ar(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0xE1E1C8763F6L;
                CallSite callSite = ZkmStringPool.a("r", (long)8441426391719184686L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aD(new Object[]{bl2});
        }
    }

    public static void as(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0xED2786D9167L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8668030324851246145L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aE(new Object[]{bl2});
        }
    }

    public static void at(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x49DF9FDA37A8L;
                CallSite callSite = ZkmStringPool.a("r", (long)2412732399987907952L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aF(new Object[]{bl2});
        }
    }

    public static void au(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4119924463275787559L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aG(new Object[]{bl});
        }
    }

    public static void av(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7139798419009281822L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.w(new Object[]{bl});
        }
    }

    public static void aw(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x6E1FF5B802B6L;
                CallSite callSite = ZkmStringPool.a("r", (long)1469748622566942830L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aH(new Object[]{bl2});
        }
    }

    public static void ax(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x266B80BA9C8DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8476107780787636651L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aI(new Object[]{bl2});
        }
    }

    public static void ay(boolean bl) {
        block3: {
            boolean bl2;
            block2: {
                long l = c ^ 0x4CF9C508B859L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5869674156986445183L, (long)l);
                
                bl2 = a;
                if (callSite == null) break block2;
                if (!bl2) break block3;
            
                bl2 = bl;
            }
            BlockHelper8.aJ(new Object[]{bl2});
        }
    }

    public static void az(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6902029578368164803L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aK(new Object[]{bl});
        }
    }

    public static void aA(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1031127114730500677L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aL(new Object[]{bl});
        }
    }

    public static void aB(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5516445681822904454L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aM(new Object[]{bl});
        }
    }

    public static void aC(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2712415172716124592L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aN(new Object[]{bl});
        }
    }

    public static void aD(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6696776284500697316L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aO(new Object[]{bl});
        }
    }

    public static void aE(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8153637591218425132L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aP(new Object[]{bl});
        }
    }

    public static void aF(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2865164883348347849L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aQ(new Object[]{bl});
        }
    }

    public static void aG(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5096256785525160626L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aR(new Object[]{bl});
        }
    }

    public static void aH(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6556726918826796790L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aS(new Object[]{bl});
        }
    }

    public static void aI(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8669320810543481924L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aT(new Object[]{bl});
        }
    }

    public static void aJ(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4896095193380143098L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aU(new Object[]{bl});
        }
    }

    public static void aK(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-891261743996792918L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aV(new Object[]{bl});
        }
    }

    public static void aL(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7668992826718525030L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aW(new Object[]{bl});
        }
    }

    public static void aM(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2905676575810966617L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aX(new Object[]{bl});
        }
    }

    public static void aN(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2694958329105668462L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aY(new Object[]{bl});
        }
    }

    public static void aO(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8902087613269444481L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.aZ(new Object[]{bl});
        }
    }

    public static void aP(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8582213666637646610L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a0(new Object[]{bl});
        }
    }

    public static void aQ(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6531948651186398894L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a1(new Object[]{bl});
        }
    }

    public static void aR(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4892743098790363117L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a2(new Object[]{bl});
        }
    }

    public static void aS(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4075524250508182661L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a3(new Object[]{bl});
        }
    }

    public static void aT(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5378391709316789928L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a4(new Object[]{bl});
        }
    }

    public static void aU(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5260897845335274762L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a5(new Object[]{bl});
        }
    }

    public static void aV(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8455745339780991315L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a6(new Object[]{bl});
        }
    }

    public static void aW(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2863708718953651126L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a7(new Object[]{bl});
        }
    }

    public static void aX(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                int n = (Integer)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                int n2 = (Integer)objectArray[2];
                int n3 = (Integer)objectArray[3];
                long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ c;
                CallSite callSite = ZkmStringPool.a("r", (long)-3273082470149116264L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a8(new Object[]{bl});
        }
    }

    public static void aY(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7065230572760768007L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a9(new Object[]{bl});
        }
    }

    public static void aZ(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-538482204124052339L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.a_(new Object[]{bl});
        }
    }

    public static void a0(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2003582623672494022L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.n(new Object[]{bl});
        }
    }

    public static void a1(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3226079573784318159L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.ba(new Object[]{bl});
        }
    }

    public static void a2(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1034662075412705872L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bb(new Object[]{bl});
        }
    }

    public static void a3(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5357702022552925778L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bc(new Object[]{bl});
        }
    }

    public static void a4(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3432190000781185962L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bd(new Object[]{bl});
        }
    }

    public static void a5(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)271256185801605064L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.be(new Object[]{bl});
        }
    }

    public static void a6(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2357131883546008766L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bf(new Object[]{bl});
        }
    }

    public static void a7(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3517019717909466309L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bg(new Object[]{bl});
        }
    }

    public static void a8(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1357830480524603100L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bh(new Object[]{bl});
        }
    }

    public static void a9(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5422078413699069749L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bi(new Object[]{bl});
        }
    }

    public static void a_(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8006099898980799249L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bj(new Object[]{bl});
        }
    }

    public static void ba(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6457171723777713560L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bk(new Object[]{bl});
        }
    }

    public static void bb(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4986857141115795775L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bl(new Object[]{bl});
        }
    }

    public static void bc(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-756463385991116405L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bm(new Object[]{bl});
        }
    }

    public static void bd(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7127019850838744804L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bn(new Object[]{bl});
        }
    }

    public static void be(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2292651240033805275L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bo(new Object[]{bl});
        }
    }

    public static void bf(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)4099645917876569327L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.A(new Object[]{bl});
        }
    }

    public static void bg(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8721681325560071426L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bp(new Object[]{bl});
        }
    }

    public static void bh(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7409619198608120544L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bq(new Object[]{bl});
        }
    }

    public static void bi(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5566333909693018420L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.br(new Object[]{bl});
        }
    }

    public static void bj(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2182910374361162305L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.D(new Object[]{bl});
        }
    }

    public static void bk(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-869573506123624475L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.C(new Object[]{bl});
        }
    }

    public static void bl(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                long l = (Long)objectArray[0];
                boolean bl2 = (Boolean)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3103315834624595739L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bs(new Object[]{bl});
        }
    }

    public static void bm(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7346806511233767935L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bt(new Object[]{bl});
        }
    }

    public static void bn(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)842705944279578554L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bu(new Object[]{bl});
        }
    }

    public static void bo(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3071521223918278316L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bv(new Object[]{bl});
        }
    }

    public static void bp(Object[] objectArray) {
        block3: {
            boolean bl;
            block2: {
                boolean bl2 = (Boolean)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-9065281843397493190L, (long)l);
                
                bl = a;
                if (callSite == null) break block2;
                if (!bl) break block3;
            
                bl = bl2;
            }
            BlockHelper8.bw(new Object[]{bl});
        }
    }

    public static void N(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-291132031613270018L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bx(new Object[]{n});
        }
    }

    public static void W(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3930264178730519169L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.by(new Object[]{n});
        }
    }

    public static void X(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5236190186428216481L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bz(new Object[]{n});
        }
    }

    public static void Y(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5380445186237183649L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bA(new Object[]{n});
        }
    }

    public static void Z(int n) {
        block3: {
            int n2;
            block2: {
                long l = c ^ 0x2D949E37C2E4L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3154812089257220036L, (long)l);
                
                n2 = a;
                if (callSite == null) break block2;
                if (n2 == 0) break block3;
            
                n2 = n;
            }
            BlockHelper8.bB(new Object[]{n2});
        }
    }

    public static void aa(int n) {
        block3: {
            int n2;
            block2: {
                long l = c ^ 0x7D2DD29E9165L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8667586879524275267L, (long)l);
                
                n2 = a;
                if (callSite == null) break block2;
                if (n2 == 0) break block3;
            
                n2 = n;
            }
            BlockHelper8.bC(new Object[]{n2});
        }
    }

    public static void al(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7761131084028876735L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bD(new Object[]{n});
        }
    }

    public static void am(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1335327675474833028L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bE(new Object[]{n});
        }
    }

    public static void ao(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7630410443189884399L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bF(new Object[]{n});
        }
    }

    public static void aq(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)113588963964026264L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bG(new Object[]{n});
        }
    }

    public static void ar(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3905871205360650816L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bH(new Object[]{n});
        }
    }

    public static void as(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4571270559290934140L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bI(new Object[]{n});
        }
    }

    public static void at(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5329685307768485373L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bJ(new Object[]{n});
        }
    }

    public static void aw(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7010896746664533312L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bK(new Object[]{n});
        }
    }

    public static void ax(int n) {
        block3: {
            int n2;
            block2: {
                long l = c ^ 0x1E34F9FAC1BEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2923424677106144410L, (long)l);
                
                n2 = a;
                if (callSite == null) break block2;
                if (n2 == 0) break block3;
            
                n2 = n;
            }
            BlockHelper8.bL(new Object[]{n2});
        }
    }

    public static void ay(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4401844445756309790L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bM(new Object[]{n});
        }
    }

    public static void bq(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3960009333996767999L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bN(new Object[]{n});
        }
    }

    public static void br(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5477324646835531785L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bO(new Object[]{n});
        }
    }

    public static void bs(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5867035503307697504L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bP(new Object[]{n});
        }
    }

    public static void bt(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5830655684452723937L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bQ(new Object[]{n});
        }
    }

    public static void bu(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6983664996851490017L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bR(new Object[]{n});
        }
    }

    public static void bv(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-7016075386679696726L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bS(new Object[]{n});
        }
    }

    public static void bw(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1815288904156374331L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bT(new Object[]{n});
        }
    }

    public static void bx(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6351038478412588073L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bU(new Object[]{n});
        }
    }

    public static void by(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5868964907447594361L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bV(new Object[]{n});
        }
    }

    public static void bz(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2657952727268776169L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bW(new Object[]{n});
        }
    }

    public static void bA(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8944796019625394218L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bX(new Object[]{n});
        }
    }

    public static void bB(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7617526849041765821L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bY(new Object[]{n});
        }
    }

    public static void bC(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-6717518327807254835L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.bZ(new Object[]{n});
        }
    }

    public static void bD(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1161543995956849685L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b0(new Object[]{n});
        }
    }

    public static void bE(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2662397524182554873L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b1(new Object[]{n});
        }
    }

    public static void bF(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3410902957111432030L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b2(new Object[]{n});
        }
    }

    public static void bG(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5505358326683185261L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b3(new Object[]{n});
        }
    }

    public static void bH(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7934987448444621333L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b4(new Object[]{n});
        }
    }

    public static void bI(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-760609821027399302L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b5(new Object[]{n});
        }
    }

    public static void bJ(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2195584895868658292L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.z(new Object[]{n});
        }
    }

    public static void bK(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8254946584974036613L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b6(new Object[]{n});
        }
    }

    public static void bL(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6570124346208855846L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b7(new Object[]{n});
        }
    }

    public static void bM(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1495506329461057739L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b8(new Object[]{n});
        }
    }

    public static void bN(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8768806177239827899L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b9(new Object[]{n});
        }
    }

    public static void bO(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1736594984508384274L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.b_(new Object[]{n});
        }
    }

    public static void bP(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                int n2 = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8858771911227770619L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.ca(new Object[]{n});
        }
    }

    public static void bQ(Object[] objectArray) {
        block3: {
            int n;
            block2: {
                long l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1209175870596705484L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n2;
            }
            BlockHelper8.cb(new Object[]{n});
        }
    }

    public static void Z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.u(objectArray2);
        }
    
    }

    public static void aa(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        int n = (Integer)objectArray[2];
        long l2 = (l << 32 | (long)n << 32 >>> 32) ^ c;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cc(objectArray2);
        }
    
    }

    public static void ax(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cd(objectArray2);
        }
    
    }

    public static void bR(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.ce(objectArray2);
        }
    
    }

    public static void bS(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cf(objectArray2);
        }
    
    }

    public static void bT(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cg(objectArray2);
        }
    
    }

    public static void bU(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            BlockHelper8.ch(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void bV(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.ci(objectArray2);
        }
    
    }

    public static void bW(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.v(objectArray2);
        }
    
    }

    public static void bX(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cj(objectArray2);
        }
    
    }

    public static void bY(double d) {
        long l = c ^ 0x53007337746DL;
        
        if (a) {
            Object[] objectArray = new Object[1];
            objectArray[0] = d;
            BlockHelper8.ck(objectArray);
        }
    
    }

    public static void bZ(double d) {
        long l = c ^ 0x4CBE467E5686L;
        
        if (a) {
            Object[] objectArray = new Object[1];
            objectArray[0] = d;
            BlockHelper8.cl(objectArray);
        }
    
    }

    public static void b0(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cm(objectArray2);
        }
    
    }

    public static void b1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cn(objectArray2);
        }
    
    }

    public static void bY(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = c ^ l;
        
        if (a) {
            BlockHelper8.co(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cp(objectArray2);
        }
    
    }

    public static void b3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cq(objectArray2);
        }
    
    }

    public static void b4(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cr(objectArray2);
        }
    
    }

    public static void bZ(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cs(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.ct(objectArray2);
        }
    
    }

    public static void b6(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cu(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b7(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        long l2 = (l << 16 | (long)n << 48 >>> 48) ^ c;
        
        if (a) {
            BlockHelper8.cv(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b8(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cw(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cx(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void b_(Object[] objectArray) {
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        l = c ^ l;
        
        if (a) {
            BlockHelper8.x(new Object[]{Float.valueOf(f)});
        }
    
    }

    public static void ca(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.B(objectArray2);
        }
    
    }

    public static void cb(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        l = c ^ l;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            BlockHelper8.cy(objectArray2);
        }
    
    }

    public static void cc(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Rotation rotation = (Rotation)objectArray[1];
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cz(new Object[]{rotation});
        }
    
    }

    public static void cd(Object[] objectArray) {
        Mirror mirror = (Mirror)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        
        if (a) {
            BlockHelper8.cA(new Object[]{mirror});
        }
    
    }

    public static void ce(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (Long)objectArray[2];
        long l3 = (l << 16 | (long)n << 48 >>> 48) ^ c;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            BlockHelper8.cB(objectArray2);
        }
    
    }

    public static void cf(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cC(objectArray2);
        }
    
    }

    public static void cg(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (Long)objectArray[2];
        long l3 = (l << 16 | (long)n << 48 >>> 48) ^ c;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            BlockHelper8.cD(objectArray2);
        }
    
    }

    public static void ch(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cE(objectArray2);
        }
    
    }

    public static void ci(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cF(objectArray2);
        }
    
    }

    public static void cj(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cG(objectArray2);
        }
    
    }

    public static void ck(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cH(objectArray2);
        }
    
    }

    public static void cl(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cI(objectArray2);
        }
    
    }

    public static void cm(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.E(objectArray2);
        }
    
    }

    public static void cn(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = c ^ l2;
        
        if (a) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            BlockHelper8.cJ(objectArray2);
        }
    
    }

    public static void co(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x6A0527879152L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cK(objectArray2);
        }
    
    }

    public static void cp(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x25E70C5D3D10L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cL(objectArray2);
        }
    
    }

    public static void cq(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ c;
        long l2 = l ^ 0x445DF5FF158FL;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = stringState9;
            BlockHelper8.cM(objectArray2);
        }
    
    }

    public static void cr(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x358E5BA5A8DAL;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cN(objectArray2);
        }
    
    }

    public static void cs(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x6126B71CA670L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cO(objectArray2);
        }
    
    }

    public static void ct(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x549BB853A2EEL;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cP(objectArray2);
        }
    
    }

    public static void cu(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x7213F518BAA5L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = stringState9;
            BlockHelper8.cQ(objectArray2);
        }
    
    }

    public static void cv(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x7D5A443D6298L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = stringState9;
            BlockHelper8.cR(objectArray2);
        }
    
    }

    public static void cw(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x70621711EFCDL;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cS(objectArray2);
        }
    
    }

    public static void cx(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x549125FB28D0L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = stringState9;
            BlockHelper8.cT(objectArray2);
        }
    
    }

    public static void cy(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x5EC5A2300087L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = stringState9;
            BlockHelper8.cU(objectArray2);
        }
    
    }

    public static void cz(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x512814930375L;
        
        if (a) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = stringState9;
            objectArray2[0] = l2;
            BlockHelper8.cV(objectArray2);
        }
    
    }

    public static void cA(Object[] objectArray) {
        block3: {
            int n;
            int n2;
            int n3;
            block2: {
                int n4 = (Integer)objectArray[0];
                n3 = (Integer)objectArray[1];
                long l = (Long)objectArray[2];
                n2 = (Integer)objectArray[3];
                l = c ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4031652936790690809L, (long)l);
                
                n = a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n4;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = n2;
            objectArray2[1] = n3;
            objectArray2[0] = n;
            BlockHelper8.cW(objectArray2);
        }
    }

    static {
        c = 18321840607427L;
        long l = c ^ 0x3F0F44B070EBL;
        if (ZkmStringPool.a("r", (long)7365858765715839539L, (long)l) == null) {
            ZkmStringPool.a("r", (Object)new String[3], (long)7374852786683230481L, (long)l);
        }
        String string = "baritone";
        a = FabricLoader.getInstance().isModLoaded(string);
    }

    private static String a(byte[] byArray) {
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

