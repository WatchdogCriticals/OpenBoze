/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntIterator
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.render.Tunnels;
import dev.boze.client.utils.state.LongState19;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class VectorHelper4 {
    public final int a;
    public final int b;
    public volatile IntSet c;
    public volatile int d;
    public volatile boolean e;
    public int f;
    public boolean g;
    public final Tunnels h;
    private static final long i = 26771566486448L;
    private static final Map l = new HashMap(13);

    public VectorHelper4(Tunnels tunnels, int n, int n2) {
        Tunnels tunnels2 = tunnels;
        Objects.requireNonNull(tunnels2);
        this.h = tunnels2;
        this.f = 1;
        this.a = n;
        this.b = n2;
        this.g = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        RenderHelper renderHelper = (RenderHelper)objectArray[1];
        long l2 = l = i ^ l;
        long l3 = l2 ^ 0x137FC9F52B7BL;
        long l4 = l2 ^ 0x4CE555D5D7B5L;
        long l5 = l2 ^ 0x3E972441AE66L;
        long l6 = l2 ^ 0x5A998634333AL;
        long l7 = l2 ^ 0x268618899B69L;
        long l8 = l2 ^ 0x476C8586294L;
        CallSite callSite = ZkmStringPool.a("r", (long)9034574927444932346L, (long)l);
        
        if (this.c == null) {
            return;
        }
    
        IntIterator intIterator = this.c.iterator();
        while (intIterator.hasNext()) {
            int n = intIterator.nextInt();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = n;
            objectArray2[0] = l6;
            reference var20_13 = ZkmStringPool.a("r", (Object)objectArray2, (long)9057049417350811817L, (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n;
            objectArray3[0] = l7;
            CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray3, (long)9003663786475126893L, (long)l);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l8;
            objectArray4[0] = n;
            reference var22_15 = ZkmStringPool.a("r", (Object)objectArray4, (long)9108148060523125765L, (long)l);
            int n2 = 0;
            for (Direction direction : Direction.values()) {
                CallSite callSite3;
                
                
                if (direction.getAxis() == Direction.Axis.Y) {
                    continue;
                }
            
            
                
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = (int)(var22_15 + direction.getStepZ());
                objectArray5[3] = (int)callSite2;
                objectArray5[2] = (int)(var20_13 + direction.getStepX());
                objectArray5[1] = this;
                objectArray5[0] = l4;
                callSite3 = ZkmStringPool.a("\u00fd", (Object)this.h, (Object)objectArray5, (long)8657697891627070302L, (long)l);
            
                {
                    if (callSite3 == false) continue;
                }
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l5;
                objectArray6[0] = direction;
                n2 = n2 | LongState19.a(objectArray6);
            }
            AABB aABB = new AABB((double)(var20_13 += this.a * 16), (double)callSite2, (double)(var22_15 += this.b * 16), (double)(var20_13 + true), (double)callSite2 + Tunnels.x.z.a(new Object[0]), (double)(var22_15 + true));
            Object[] objectArray7 = new Object[6];
            objectArray7[5] = n2;
            objectArray7[4] = LinesTrianglesMode2.Full;
            objectArray7[3] = Tunnels.x.y.a(new Object[0]);
            objectArray7[2] = aABB;
            objectArray7[1] = l3;
            objectArray7[0] = renderHelper;
            Tunnels.x.A.i(objectArray7);
        }
    }

    public long a(Object[] objectArray) {
        return ChunkPos.pack((int)this.a, (int)this.b);
    }
}

