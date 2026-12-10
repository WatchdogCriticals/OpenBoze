/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.chunk.ChunkAccess
 */
package dev.boze.client.instances.impl;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.ClientChunkManagerAccessor;
import dev.boze.client.mixin.ClientChunkMapAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.world.level.chunk.ChunkAccess;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IteratorImpl2
implements Iterator,
MinecraftAccessor {
    private final ClientChunkMapAccessor a;
    private final boolean b;
    private int c;
    private ChunkAccess d;
    private static final long e = 136452582494760L;

    public IteratorImpl2(boolean bl, long l) {
        long l2 = (l = e ^ l) ^ 0x7E004AD602ADL;
        this.a = (ClientChunkMapAccessor)((ClientChunkManagerAccessor)IteratorImpl2.l.level.getChunkSource()).getChunks();
        this.c = 0;
        this.b = bl;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ChunkAccess a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0x29E62D6CE4ADL;
        ChunkAccess chunkAccess = this.d;
        CallSite callSite = ZkmStringPool.a("r", (long)-6736591080216946833L, (long)l);
        this.d = null;
        while (this.c < this.a.getChunks().length()) {
            boolean bl;
            block9: {
                IteratorImpl2 iteratorImpl2;
                block8: {
                    
                    this.d = (ChunkAccess)this.a.getChunks().get(this.c++);
                    iteratorImpl2 = this;
                    if (callSite == null) break block8;
                    if (iteratorImpl2.d == null) continue;
                
                    iteratorImpl2 = this;
                }
                
                bl = iteratorImpl2.b;
                if (callSite == null) break block9;
            
                {
                    if (!bl) break;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = this.d;
                bl = this.a(objectArray2);
            }
            if (!bl) continue;
        }
        return chunkAccess;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block19: {
            int n;
            int n2;
            block18: {
                block17: {
                    ChunkAccess chunkAccess = (ChunkAccess)objectArray[0];
                    l = (Long)objectArray[1];
                    l = e ^ l;
                    n2 = chunkAccess.getPos().x;
                    callSite = ZkmStringPool.a("r", (long)1443271630599168490L, (long)l);
                    n = chunkAccess.getPos().z;
                    
                    bl = IteratorImpl2.l.level.getChunkSource().hasChunk(n2 + 1, n);
                    if (callSite == null) break block17;
                
                    {
                        if (!bl) return false;
                    }
                    bl = IteratorImpl2.l.level.getChunkSource().hasChunk(n2 - 1, n);
                }
                
                if (callSite == null) break block18;
            
                {
                    if (!bl) return false;
                }
                bl = IteratorImpl2.l.level.getChunkSource().hasChunk(n2, n + 1);
            }
            
            if (callSite == null) break block19;
        
            {
                if (!bl) return false;
            }
            bl = IteratorImpl2.l.level.getChunkSource().hasChunk(n2, n - 1);
        }
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    @Override
    public boolean hasNext() {
        boolean bl;
        long l = e ^ 0x6EDFBE054A27L;
        
        bl = this.d != null;
    
        return bl;
    }

    public ChunkAccess b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0x4E5C4AE2DD0AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.a(objectArray2);
    }

    public static Iterable a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        boolean bl2 = bl;
        return () -> {
            long l = e ^ 0x1B1B999F283CL;
            long l2 = l ^ 0x1B7D8045DC9CL;
            return new IteratorImpl2(bl2, l2);
        };
    }

    public Object next() {
        long l = e ^ 0x7A7ADC9F3166L;
        long l2 = l ^ 0x4A40C5711A61L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.b(objectArray);
    }
}

