/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;

public class BlockHelper10
extends BlockPos {
    public final boolean a;
    private static final long b = 132021469577877L;

    public BlockHelper10(BlockPos blockPos) {
        this(blockPos, false);
    }

    public BlockHelper10(BlockPos blockPos, boolean bl) {
        super((Vec3i)blockPos);
        this.a = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        int n;
        int n2;
        block34: {
            Object object2;
            CallSite callSite;
            long l;
            block33: {
                block32: {
                    Object object3;
                    block30: {
                        block31: {
                            block28: {
                                block29: {
                                    l = b ^ 0x39145FDDD3B7L;
                                    callSite = ZkmStringPool.a("r", (long)-3149142249570014340L, (long)l);
                                    
                                    object3 = this;
                                    if (callSite == null) break block28;
                                
                                    {
                                        if (object3 != object) break block29;
                                        return true;
                                    }
                                }
                                object3 = object;
                            }
                            
                            if (callSite == null) break block30;
                        
                            {
                                if (object3 instanceof BlockHelper10) break block31;
                                return false;
                            }
                        }
                        object3 = object;
                    }
                    object2 = object3;
                    
                    n2 = this.getX();
                    n = object2.getX();
                    if (callSite == null) break block32;
                
                    {
                        if (n2 != n) return false;
                    }
                    n2 = this.getY();
                    n = object2.getY();
                }
                
                if (callSite == null) break block33;
            
                {
                    if (n2 != n) return false;
                }
                n2 = this.getZ();
                n = object2.getZ();
            }
            
            if (callSite == null) break block34;
        
            {
                if (n2 != n) return false;
                n2 = this.a ? 1 : 0;
            }
            n = object2.a ? 1 : 0;
        }
        if (n2 != n) return false;
        return true;
    }

    public int hashCode() {
        int n;
        int n2;
        block2: {
            block3: {
                long l = b ^ 0x34F9191518AL;
                CallSite callSite = ZkmStringPool.a("r", (long)6230384377675180353L, (long)l);
                
                int n = super.hashCode() * 2;
                n = this.a;
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = 1;
                break block2;
            }
            n = 0;
        }
        return n2 + n;
    }
}

