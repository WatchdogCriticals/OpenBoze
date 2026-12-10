/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.DoubleState7;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent11
implements MinecraftAccessor {
    private float a;
    private float b;
    private boolean c = true;
    private static final long e = 127386413781034L;

    public ClientComponent11(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public ClientComponent11(Entity entity) {
        this.a = entity.getYRot();
        this.b = entity.getXRot();
    }

    public float a(Object[] objectArray) {
        return this.a;
    }

    public float b(Object[] objectArray) {
        return this.b;
    }

    public boolean a(Object[] objectArray) {
        return this.c;
    }

    public ClientComponent11 a(Object[] objectArray) {
        this.c = false;
        return this;
    }

    public ClientComponent11 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0x2BD21F1E3A73L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = null;
        objectArray2[1] = null;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    public ClientComponent11 c(Object[] objectArray) {
        Function function = (Function)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = ((long)n << 32 | l << 32 >>> 32) ^ e;
        long l3 = l2 ^ 0x24443D30D41CL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = function;
        objectArray2[1] = null;
        objectArray2[0] = l3;
        return this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent11 d(Object[] objectArray) {
        Function function;
        long l;
        block19: {
            List list;
            block20: {
                Optional<ClientComponent11> optional;
                ClientComponent11 clientComponent113;
                ClientComponent11 clientComponent114;
                CallSite callSite;
                long l2;
                Function function2;
                ClientComponent11 clientComponent115;
                block17: {
                    block18: {
                        l = (Long)objectArray[0];
                        clientComponent115 = (ClientComponent11)objectArray[1];
                        function2 = (Function)objectArray[2];
                        l2 = (l = e ^ l) ^ 0x5B43BAF888EFL;
                        ClientComponent11 clientComponent116 = GhostRotations.x.O;
                        ClientComponent11 clientComponent117 = new ClientComponent11((Entity)ClientComponent11.l.player);
                        callSite = ZkmStringPool.a("r", (long)-8609585252310231905L, (long)l);
                        
                        clientComponent114 = clientComponent115;
                        if (callSite != null) break block17;
                    
                        {
                            if (clientComponent114 != null) break block18;
                            clientComponent115 = clientComponent116 != null ? clientComponent116 : clientComponent117;
                        }
                    }
                    clientComponent114 = this.h(new Object[]{clientComponent115});
                }
                ClientComponent11 clientComponent118 = clientComponent114;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = clientComponent118;
                objectArray2[0] = l2;
                Pair[] pairArray = ClientComponent11.a(objectArray2);
                ClientComponent11 clientComponent119 = clientComponent113 = clientComponent115;
                list = Arrays.stream(pairArray).map(pair -> {
                    long l = e ^ 0x3A7B0BAD3559L;
                    long l2 = l ^ 0x28854B3F32E0L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = pair;
                    objectArray[1] = clientComponent119;
                    objectArray[0] = l2;
                    return ClientComponent11.l(objectArray);
                }).collect(Collectors.toList());
                
                function = function2;
                if (callSite != null) break block19;
                if (function == null) break block20;
            
                Optional<ClientComponent11> optional2 = list.stream().filter(function2::apply).findFirst();
                
                optional = optional2;
            
                {
                    if (!optional.isPresent()) break block20;
                    return optional2.get();
                }
            }
            function = list.stream().min((clientComponent11, clientComponent112) -> Double.compare(this.c(new Object[]{clientComponent11}), this.c(new Object[]{clientComponent112}))).orElse(null);
        }
        
        ClientComponent11 clientComponent1110 = (ClientComponent11)((Object)function);
        if (ZkmStringPool.a("r", (long)-8562672148772466013L, (long)l) == false) return clientComponent1110;
        ZkmStringPool.a("r", (Object)new String[5], (long)-8543778875722321396L, (long)l);
        return clientComponent1110;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent11 e(Object[] var1_1) {
        block21: {
            block22: {
                block20: {
                    var2_2 = (ClientComponent11)var1_1[0];
                    var4_3 = (Long)var1_1[1];
                    var3_4 = (double[])var1_1[2];
                    var4_3 = ClientComponent11.e ^ var4_3;
                    var6_5 = ZkmStringPool.a("r", (long)-829344511235512218L, (long)var4_3);
                    
                    if (var3_4[0] > var3_4[1]) {
                    }
                    ** GOTO lbl16
                
                    var3_4 = new double[]{var3_4[1] * 0.1, var3_4[0] * 0.1};
                    
                    break block20;
lbl16:
                    // 1 sources

                    v1 = 2;
                
                    v3 = new double[v1];
                    v3[0] = var3_4[0] * 0.1;
                    v3[1] = var3_4[1] * 0.1;
                    var3_4 = v3;
                }
                
                cfr_temp_0 = var3_4[0] - 1.0;
                v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            
                {
                    if (v4 != false || var3_4[1] != 1.0) ** GOTO lbl-1000
                }
                var7_6 = 1.0;
                
                break block21;
            
lbl-1000:
                // 1 sources

                {
                    cfr_temp_1 = var3_4[0] - var3_4[1];
                    if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) != false) ** GOTO lbl51
                }
                var9_7 = var3_4[0];
                
                break block22;
lbl51:
                // 1 sources

                v10 = ThreadLocalRandom.current().nextDouble(var3_4[0], var3_4[1]);
            
                var9_7 = v10;
            }
            var7_6 = Math.max(0.0, Math.min(1.0, var9_7 * DoubleState7.a * 0.05));
        }
        v12 = new Object[2];
        v12[1] = var7_6;
        v12[0] = var2_2;
        return this.f(v12);
    }

    public ClientComponent11 f(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        double d = (Double)objectArray[1];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = d;
        ClientComponent11 clientComponent112 = this.h(new Object[]{clientComponent11}).k(objectArray2);
        return this.j(new Object[]{clientComponent112});
    }

    public ClientComponent11 g(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        ClientComponent11 clientComponent112 = this.h(new Object[]{clientComponent11});
        return this.j(new Object[]{new ClientComponent11((float)((double)clientComponent112.a(new Object[0]) * d), (float)((double)clientComponent112.b(new Object[0]) * d2))});
    }

    public float c(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        return this.d(new Object[]{this.h(new Object[]{clientComponent11})});
    }

    public ClientComponent11 h(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        float f = clientComponent11.a(new Object[0]) - this.a(new Object[0]);
        float f2 = clientComponent11.b(new Object[0]) - this.b(new Object[0]);
        return new ClientComponent11(Mth.wrapDegrees((float)f), f2);
    }

    private float d(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        float f = clientComponent11.a(new Object[0]);
        float f2 = clientComponent11.b(new Object[0]);
        return (float)Math.sqrt(f * f + f2 * f2);
    }

    public Vec3 a(Object[] objectArray) {
        double d = Math.toRadians(this.a(new Object[0]));
        double d2 = Math.toRadians(this.b(new Object[0]));
        return new Vec3(-Math.sin(d) * Math.cos(d2), -Math.sin(d2), Math.cos(d) * Math.cos(d2));
    }

    public ClientComponent11 i(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return new ClientComponent11(this.a(new Object[0]), f);
    }

    public void a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        entity.setYRot(this.a(new Object[0]));
        entity.setXRot(this.b(new Object[0]));
    }

    public ClientComponent11 j(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        return new ClientComponent11(this.a(new Object[0]) + clientComponent11.a(new Object[0]), this.b(new Object[0]) + clientComponent11.b(new Object[0]));
    }

    public ClientComponent11 k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        return new ClientComponent11((float)((double)this.a(new Object[0]) * d), (float)((double)this.b(new Object[0]) * d));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        LocalPlayer localPlayer;
        double d;
        double d2;
        long l;
        block13: {
            Minecraft minecraft;
            CallSite callSite;
            block12: {
                l = (Long)objectArray[0];
                l = e ^ l;
                double d3 = (Double)ClientComponent11.l.options.sensitivity().get() * 0.6 + 0.2;
                callSite = ZkmStringPool.a("r", (long)8040817257564779405L, (long)l);
                d2 = d3 * d3 * d3;
                d = d2 * 8.0;
                
                minecraft = ClientComponent11.l;
                if (callSite != null) break block12;
            
                {
                    if (!minecraft.options.getCameraType().isFirstPerson()) return d;
                }
                minecraft = ClientComponent11.l;
            }
            
            localPlayer = minecraft.player;
            if (callSite != null) break block13;
        
            {
                if (localPlayer == null) return d;
            }
            localPlayer = ClientComponent11.l.player;
        }
        
        if (!localPlayer.isScoping()) return d;
        return d2;
    
    }

    public static double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0x3A459EEDB92FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return ClientComponent11.a(objectArray2) * 0.15;
    }

    public static ClientComponent11 l(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[1];
        Pair pair = (Pair)objectArray[2];
        long l2 = (l = e ^ l) ^ 0x1D87427D4ACL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        double d = ClientComponent11.b(objectArray2);
        ClientComponent11 clientComponent112 = new ClientComponent11((float)((Double)pair.getFirst() * d), (float)((Double)pair.getSecond() * d));
        ClientComponent11 clientComponent113 = clientComponent11.j(new Object[]{clientComponent112});
        clientComponent113 = clientComponent113.i(new Object[]{Float.valueOf(Math.max(-90.0f, Math.min(90.0f, clientComponent113.b)))});
        return clientComponent113;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Pair[] a(Object[] objectArray) {
        Pair[] pairArray;
        block5: {
            long l = (Long)objectArray[0];
            ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[1];
            long l2 = (l = e ^ l) ^ 0x31B8D98586F8L;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            double d = ClientComponent11.b(objectArray2);
            double d2 = (double)(-clientComponent11.a(new Object[0])) / d;
            double d3 = (double)(-clientComponent11.b(new Object[0])) / d;
            CallSite callSite = ZkmStringPool.a("r", (long)5783100539068910682L, (long)l);
            
            Pair[] pairArray2 = new Pair[4];
            pairArray2[0] = Pair.of((Object)Math.floor(d2), (Object)Math.floor(d3));
            pairArray2[1] = Pair.of((Object)Math.ceil(d2), (Object)Math.floor(d3));
            pairArray2[2] = Pair.of((Object)Math.ceil(d2), (Object)Math.ceil(d3));
            pairArray = pairArray2;
            pairArray2[3] = Pair.of((Object)Math.floor(d2), (Object)Math.ceil(d3));
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)5823656111965905509L, (long)l) == false ? 1 : 0) != 0, (long)5850688485007643568L, (long)l);
            }
        }
        return pairArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        int n;
        CallSite callSite;
        long l;
        block24: {
            Object object2;
            block22: {
                block23: {
                    Object object3;
                    block20: {
                        block21: {
                            l = e ^ 0x43B87DAEF335L;
                            callSite = ZkmStringPool.a("r", (long)-6434621660078441816L, (long)l);
                            
                            object3 = this;
                            if (callSite != null) break block20;
                        
                            {
                                if (object3 != object) break block21;
                                return true;
                            }
                        }
                        object3 = object;
                    }
                    
                    if (object3 == null) return false;
                
                    {
                        object2 = this.getClass();
                        if (callSite != null) break block22;
                        if (object2 == object.getClass()) break block23;
                        return false;
                    }
                }
                object2 = object;
            }
            ClientComponent11 clientComponent11 = (ClientComponent11)object2;
            
            n = Float.compare(this.a, clientComponent11.a);
            if (callSite != null) break block24;
        
            {
                if (n != 0) return 0 != 0;
            }
            n = Float.compare(this.b, clientComponent11.b);
        }
        
        if (callSite != null) return n != 0;
        if (n != 0) return 0 != 0;
        return 1 != 0;
    
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.a), Float.valueOf(this.b));
    }

    static {
        long l = e ^ 0x4DE17AF813DFL;
        if (ZkmStringPool.a("r", (long)5069276267382807106L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new String[1], (long)5166563757113310417L, (long)l);
        }
    }
}

