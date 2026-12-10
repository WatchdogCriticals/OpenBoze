/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.StrictMode;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord19;
import dev.boze.client.utils.state.LongState15;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent39
implements MinecraftAccessor {
    private final AutoCrystal a;
    public float b = 1.0f;
    private final float[] c = new float[20];
    private int d = 0;
    private long e;
    public EndCrystal f = null;
    public Entity[] g = null;
    public boolean h = false;
    private final LongState16 i = new LongState16();
    public BlockPos j = null;
    public DataRecord19 k = null;
    public boolean m = false;
    public double n = 0.0;
    public double o = 0.0;
    public LivingEntity p = null;
    private HashMap q = new HashMap();
    private final int[] r = new int[10];
    private int s = 0;
    private HashMap t = new HashMap();
    private HashMap u = new HashMap();
    private final int[] v = new int[10];
    private int w = 0;
    public BlockPos x = null;
    private static final long y = 35750629501545L;
    private static final Map B = new HashMap(13);

    public ClientComponent39(long l, int n, AutoCrystal autoCrystal) {
        this.a = autoCrystal;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block20: {
            block19: {
                block17: {
                    block18: {
                        block16: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = ClientComponent39.y ^ var2_2;
                            var4_3 = v0 ^ 84975482613375L;
                            var6_4 = v0 ^ 90796464190869L;
                            var8_5 = ZkmStringPool.a("r", (long)-1891339240245981559L, (long)var2_2);
                            v1 = this;
                            if (var8_5 != false) break block16;
                            {
                                catch (ConcurrentModificationException v2) {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)-1923077172923732032L, (long)var2_2);
                                }
                                ** try [egrp 1[TRYBLOCK] [3 : 51->79)] { 
lbl15:
                                // 1 sources

                                if (v1.a.K.a().booleanValue()) {
                                }
                                ** GOTO lbl25
                            }
lbl-1000:
                            // 1 sources

                            {
                                catch (ConcurrentModificationException v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)-1923077172923732032L, (long)var2_2);
                                }
                                ** try [egrp 2[TRYBLOCK] [6 : 79->128)] { 
lbl21:
                                // 1 sources

                                this.b = 20.0f / Mth.clamp((float)ISO88591PacketHelper.d(new Object[0]), (float)10.0f, (float)20.0f);
                                v4 /* !! */  = var8_5;
                                if (var2_2 < 0L) break block17;
                                if (!v4 /* !! */ ) break block18;
lbl25:
                                // 2 sources

                                v1 = this;
                            }
lbl27:
                            // 1 sources

                            catch (ConcurrentModificationException v5) {
                                throw ZkmStringPool.a("r", (Object)v5, (long)-1923077172923732032L, (long)var2_2);
                            }
                        }
                        v1.b = 1.0f;
                    }
                    try {
                        v4 /* !! */  = this.q.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$update$0(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)());
                    }
                    catch (ConcurrentModificationException var9_6) {
                        // empty catch block
                    }
                }
                try {
                    this.t.entrySet().removeIf((Predicate<Map.Entry>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$update$1(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Z)((ClientComponent39)this));
                }
                catch (ConcurrentModificationException var9_7) {
                    // empty catch block
                }
                try {
                    v6 = this;
                    if (var8_5 != false) break block19;
                }
                catch (ConcurrentModificationException v7) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-1923077172923732032L, (long)var2_2);
                    }
                    catch (ConcurrentModificationException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-1923077172923732032L, (long)var2_2);
                    }
                }
                {
                    v9 = new Object[1];
                    v9[0] = var4_3;
                    v10 = new Object[2];
                    v10[1] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-1765430146302573422L, (long)var2_2) * 3.0f);
                    v10[0] = var6_4;
                    if (!v6.i.a(v10)) break block20;
                }
                v6 = this;
            }
            v6.j = null;
        }
    }

    public void b(Object[] objectArray) {
        block4: {
            long l = (Long)objectArray[0];
            BlockPos blockPos = (BlockPos)objectArray[1];
            l = y ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7310627560012385853L, (long)l);
            try {
                int n;
                block5: {
                    long l2 = (Long)this.t.remove(blockPos);
                    this.u.remove(blockPos);
                    n = (int)(System.currentTimeMillis() - l2);
                    try {
                        if (callSite != false) break block4;
                        if (n <= 0) break block5;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)7348703006745849716L, (long)l);
                    }
                    return;
                }
                this.v[this.w % this.v.length] = n;
                ++this.w;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        int n = (Integer)objectArray[1];
        try {
            this.t.putIfAbsent(blockPos, System.currentTimeMillis());
            this.u.putIfAbsent(blockPos, n);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        boolean bl;
        block14: {
            long l;
            block15: {
                CallSite callSite;
                BlockPos blockPos;
                block13: {
                    l = (Long)objectArray[0];
                    blockPos = (BlockPos)objectArray[1];
                    l = y ^ l;
                    callSite = ZkmStringPool.a("r", (long)7524047926963285564L, (long)l);
                    try {
                        long l2 = (Long)this.q.remove(blockPos);
                        int n = (int)(System.currentTimeMillis() - l2);
                        try {
                            if (callSite == false) break block13;
                            if (n > 0) {
                                return;
                            }
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)7562272272143573629L, (long)l);
                        }
                        this.r[this.s % this.r.length] = n;
                        ++this.s;
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                try {
                    bl = blockPos.equals((Object)this.j);
                    if (callSite == false) break block14;
                }
                catch (Exception exception) {
                    try {
                        throw ZkmStringPool.a("r", (Object)exception, (long)7562272272143573629L, (long)l);
                    }
                    catch (Exception exception2) {
                        throw ZkmStringPool.a("r", (Object)exception2, (long)7562272272143573629L, (long)l);
                    }
                }
                {
                    if (!bl) break block15;
                }
                this.j = null;
            }
            try {
                if (l <= 0L) return;
                long l3 = this.e - 0L;
                bl = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)7562272272143573629L, (long)l);
            }
        }
        if (bl) {
            float f;
            this.c[this.d % this.c.length] = f = (float)(System.currentTimeMillis() - this.e);
            ++this.d;
        }
        this.e = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        boolean bl;
        BlockPos blockPos;
        long l;
        block7: {
            l = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            l = y ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4407343190386431588L, (long)l);
            this.a.ah.q.putIfAbsent(blockPos, System.currentTimeMillis());
            CallSite callSite2 = callSite;
            try {
                bl = this.a.L.a();
                if (callSite2 != false) break block7;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                try {
                    throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)-4442027236218779435L, (long)l);
                }
                catch (ConcurrentModificationException concurrentModificationException2) {
                    throw ZkmStringPool.a("r", (Object)concurrentModificationException2, (long)-4442027236218779435L, (long)l);
                }
            }
            {
                if (!bl) return;
            }
            bl = blockPos.equals((Object)this.j);
        }
        try {
            if (bl) return;
            this.j = blockPos;
            this.i.a(new Object[0]);
            return;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)-4442027236218779435L, (long)l);
        }
    }

    public boolean a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        return this.q.containsKey(blockPos);
    }

    public void f(Object[] objectArray) {
        DataRecord19 dataRecord19 = (DataRecord19)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        LivingEntity livingEntity = (LivingEntity)objectArray[3];
        this.k = dataRecord19;
        this.n = d;
        this.o = d2;
        this.p = livingEntity;
    }

    public void g(Object[] objectArray) {
        this.f = null;
        this.g = null;
    }

    public void h(Object[] objectArray) {
        this.k = null;
        this.m = false;
        this.n = 0.0;
        this.o = 0.0;
        this.p = null;
    }

    public void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = y ^ l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)3428614302437501045L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)3421594187980407650L, (long)l);
    }

    public void j(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ y;
        long l2 = l ^ 0x5260317EA63L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5986381196551225744L, (long)l);
        this.e = 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(Object[] objectArray) {
        float f;
        block20: {
            float f2;
            float f3;
            block22: {
                float f4;
                block21: {
                    float f5;
                    float f6;
                    float f7;
                    long l;
                    block19: {
                        l = (Long)objectArray[0];
                        l = y ^ l;
                        CallSite callSite = ZkmStringPool.a("r", (long)3344998817129785405L, (long)l);
                        try {
                            if (this.p == null) {
                                return 0.0f;
                            }
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)3383203440624739452L, (long)l);
                        }
                        f7 = 0.0f;
                        f6 = 0.0f;
                        float[] fArray = this.c;
                        int n = fArray.length;
                        int n2 = 0;
                        while (n2 < n) {
                            CallSite callSite2;
                            block17: {
                                block18: {
                                    float f8 = fArray[n2];
                                    try {
                                        callSite2 = callSite;
                                        if (l <= 0L) break block17;
                                        if (callSite2 == false) break block18;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)3383203440624739452L, (long)l);
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException2) {
                                            throw ZkmStringPool.a("r", (Object)concurrentModificationException2, (long)3383203440624739452L, (long)l);
                                        }
                                    }
                                    {
                                        float f9 = f8 - 0.0f;
                                        f5 = f9 == 0.0f ? 0 : (f9 > 0.0f ? 1 : -1);
                                        if (l <= 0L || callSite == false) break block19;
                                    }
                                    if (f5 > 0) {
                                        f6 += f8;
                                        f7 += 1.0f;
                                    }
                                    ++n2;
                                }
                                callSite2 = callSite;
                            }
                            if (callSite2 != false) continue;
                        }
                        try {
                            f = f7;
                            if (l <= 0L) break block20;
                            f4 = 0.0f;
                            if (l < 0L) break block21;
                            if (callSite == false) break block22;
                            float f10 = f - f4;
                            f5 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)3383203440624739452L, (long)l);
                        }
                    }
                    try {
                        if (f5 == false) {
                            return 0.0f;
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)3383203440624739452L, (long)l);
                    }
                    f3 = 20.0f;
                    f4 = f6 / f7;
                }
                f2 = f4 / 50.0f;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 1;
            objectArray2[0] = Float.valueOf((float)(f3 / f2));
            f = LongState15.a(objectArray2);
        }
        return f;
    }

    public float b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = y ^ l) ^ 0x6881590A5F75L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.v;
        objectArray2[0] = l2;
        return (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-627767632299725617L, (long)l);
    }

    public float c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = y ^ l) ^ 0x627EFA1D8A2AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.r;
        objectArray2[0] = l2;
        return (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2456346728012364176L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float d(Object[] var1_1) {
        block13: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (int[])var1_1[1];
            var3_2 = ClientComponent39.y ^ var3_2;
            var6_4 = 0.0f;
            var7_5 = 0;
            var5_6 = ZkmStringPool.a("r", (long)-4497490958534268196L, (long)var3_2);
            var8_7 = var2_3;
            var9_8 = var8_7.length;
            var10_9 = 0;
            while (var10_9 < var9_8) {
                block11: {
                    block12: {
                        var11_10 = var8_7[var10_9];
                        try {
                            v0 = var5_6;
                            if (var3_2 < 0L) break block11;
                            if (v0 != false) break block12;
                        }
                        catch (ConcurrentModificationException v1) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v1, (long)-4532041012081669227L, (long)var3_2);
                            }
                            catch (ConcurrentModificationException v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-4532041012081669227L, (long)var3_2);
                            }
                        }
                        {
                            cfr_temp_0 = (float)var11_10 - 0.0f;
                            v3 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            v4 /* !! */  = var5_6;
                            if (var3_2 <= 0L) ** GOTO lbl42
                            if (v4 /* !! */ ) break block13;
                        }
                        if (v3 > 0) {
                            var6_4 += (float)var11_10;
                            ++var7_5;
                        }
                        ++var10_9;
                    }
                    v0 = var5_6;
                }
                if (v0 == false) continue;
                {
                }
            }
            if (var3_2 < 0L) return var6_4 / (float)var7_5;
            v3 = var7_5;
        }
        try {
            v4 /* !! */  = true;
lbl42:
            // 2 sources

            if (v3 >= v4 /* !! */ ) return var6_4 / (float)var7_5;
            return 100.0f;
        }
        catch (ConcurrentModificationException v5) {
            throw ZkmStringPool.a("r", (Object)v5, (long)-4532041012081669227L, (long)var3_2);
        }
    }

    public LivingEntity a(Object[] objectArray) {
        return this.p;
    }

    public double a(Object[] objectArray) {
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockPos a(Object[] objectArray) {
        DataRecord19 dataRecord19;
        long l;
        block5: {
            l = (Long)objectArray[0];
            l = y ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7539173280091931625L, (long)l);
            try {
                dataRecord19 = this.k;
                if (callSite != false) break block5;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                try {
                    throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)7507431705547465376L, (long)l);
                }
                catch (ConcurrentModificationException concurrentModificationException2) {
                    throw ZkmStringPool.a("r", (Object)concurrentModificationException2, (long)7507431705547465376L, (long)l);
                }
            }
            {
                if (dataRecord19 == null) return null;
            }
            dataRecord19 = this.k;
        }
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)dataRecord19, (long)7730417949859752581L, (long)l);
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$update$1(Map.Entry entry) {
        long l;
        block22: {
            block23: {
                block24: {
                    boolean bl;
                    Entity entity;
                    long l2 = y ^ 0x369D08742F94L;
                    CallSite callSite = ZkmStringPool.a("r", (long)4885780665840576644L, (long)l2);
                    try {
                        long l3 = System.currentTimeMillis() - (Long)entry.getValue() - 1000L;
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (callSite != false) break block22;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)4846577824786565581L, (long)l2);
                        }
                        catch (ConcurrentModificationException concurrentModificationException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)concurrentModificationException2, (long)4846577824786565581L, (long)l2);
                            }
                            catch (ConcurrentModificationException concurrentModificationException3) {
                                throw ZkmStringPool.a("r", (Object)concurrentModificationException3, (long)4846577824786565581L, (long)l2);
                            }
                        }
                    }
                    {
                        if (l <= 0) break block23;
                        if (this.a.F.e.a() != StrictMode.Strict) break block24;
                    }
                    Integer n = (Integer)this.u.remove(entry.getKey());
                    try {
                        if (n == null) break block24;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)4846577824786565581L, (long)l2);
                    }
                    Entity entity2 = ClientComponent39.l.level.getEntity(n.intValue());
                    try {
                        entity = entity2;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)4846577824786565581L, (long)l2);
                        }
                        catch (ConcurrentModificationException concurrentModificationException4) {
                            try {
                                throw ZkmStringPool.a("r", (Object)concurrentModificationException4, (long)4846577824786565581L, (long)l2);
                            }
                            catch (ConcurrentModificationException concurrentModificationException5) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)concurrentModificationException5, (long)4846577824786565581L, (long)l2);
                                }
                                catch (ConcurrentModificationException concurrentModificationException6) {
                                    throw ZkmStringPool.a("r", (Object)concurrentModificationException6, (long)4846577824786565581L, (long)l2);
                                }
                            }
                        }
                    }
                    {
                        if (entity == null) break block24;
                        bl = entity2 instanceof EndCrystal;
                    }
                    if (bl) {
                        ((IEndCrystalEntity)entity2).setAbandoned();
                    }
                }
                this.u.remove(entry.getKey());
                return true;
            }
            l = 0;
        }
        return (boolean)l;
    }

    private static /* synthetic */ boolean lambda$update$0(Map.Entry entry) {
        long l;
        block2: {
            block3: {
                long l2 = y ^ 0x41EA4F40203EL;
                CallSite callSite = ZkmStringPool.a("r", (long)5508087629663046182L, (long)l2);
                try {
                    long l3 = System.currentTimeMillis() - (Long)entry.getValue() - 1000L;
                    l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                    if (callSite == false) break block2;
                    if (l <= 0) break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ZkmStringPool.a("r", (Object)concurrentModificationException, (long)5541951664711550567L, (long)l2);
                }
                l = 1;
                break block2;
            }
            l = 0;
        }
        return (boolean)l;
    }
}

