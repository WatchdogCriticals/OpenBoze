/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundInteractPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.OnceSmartMode;
import dev.boze.client.gui.components.ClientComponent100;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState6;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BackTrack
extends Module {
    public static final BackTrack x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ValueSetting2 A;
    private final ToggleOption B;
    private final Queue C;
    private final Queue D;
    private final AtomicBoolean E;
    public int F;
    private static final long G;
    private static final Map J;

    public BackTrack() {
        long l = G ^ 0x1A62B871F58AL;
        long l2 = l ^ 0x17C1DC986763L;
        super("BackTrack", "Simulates lag spike to let you hit players' past positions", HudGraphMode.Combat, l2);
        this.y = new ModeOption("Mode", OnceSmartMode.Once, "Mode for BackTrack\n - Once: BackTrack on enable\n - Smart: BackTrack when chasing\nOnce is recommended, smart guesses your next moves\nWith once you can enable when you know it's the best time\n");
        this.z = new ValueSetting2("Ticks", 10, 1, 100, 1, "Max ticks for backtracking\nHigh ticks can get you kicked\n");
        this.A = new ValueSetting2("Cooldown", 100, 1, 1000, 1, "Cooldown in ticks for smart mode", () -> {
            boolean bl;
            long l = G ^ 0x45781A2569EAL;
            
            bl = this.y.a() == OnceSmartMode.Smart;
        
            return bl;
        });
        this.B = new ToggleOption("Friends", false, "Target friends");
        this.C = new LinkedList();
        this.D = new LinkedList();
        this.E = new AtomicBoolean(false);
        this.F = 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        BackTrack backTrack;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                backTrack = this;
                if (callSite != null) break block5;
            
                if (backTrack.F < 0) break block6;
                return this.C.size() + "," + this.D.size();
            }
            backTrack = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        
        BackTrack backTrack = this;
        n = this.y.a() == OnceSmartMode.Once ? 0 : -1;
    
        backTrack.F = n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block17: {
            BackTrack backTrack;
            long l;
            long l2;
            block19: {
                block18: {
                    boolean bl;
                    CallSite callSite;
                    block16: {
                        long l3 = l2 = G ^ 0xEE5132252A5L;
                        long l4 = l3 ^ 0x28CC25FECD98L;
                        l = l3 ^ 0x43FE35D7D1FDL;
                        callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        bl = ClientComponent80.a(objectArray);
                        if (callSite != null) break block16;
                    
                        {
                            if (!bl) break block17;
                            bl = this.C.isEmpty();
                        }
                    }
                    
                    if (!bl) break block18;
                
                    {
                        backTrack = this;
                        if (callSite != null) break block19;
                        if (backTrack.D.isEmpty()) break block17;
                    }
                }
                backTrack = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)backTrack, (Object)objectArray, (long)545214831819578031L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        BackTrack backTrack;
        CallSite callSite;
        long l;
        block17: {
            block18: {
                l = (Long)objectArray[0];
                long l2 = (l = G ^ l) ^ 0x541E6B0A823DL;
                callSite = ZkmStringPool.a("r", (long)-8776165185483854748L, (long)l);
                
                backTrack = this;
                if (callSite != null) break block17;
            
                {
                    if (backTrack.y.a() != OnceSmartMode.Once) break block18;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8751208685268462281L, (long)l);
            }
            backTrack = this;
        }
        backTrack.E.set(true);
        block9: while (!this.C.isEmpty()) {
            
            BackTrack.l.player.connection.send((Packet)this.C.poll());
            do {
                CallSite callSite2 = callSite;
                if (l > 0L) {
                    if (callSite2 != null) return;
                    callSite2 = callSite;
                }
                if (callSite2 == null) continue block9;
            } while (l < 0L);
            break;
        
        }
        block11: while (!this.D.isEmpty()) {
            Packet packet = (Packet)this.D.poll();
            
            ZkmStringPool.a("\u00fd", (Object)packet, (Object)BackTrack.l.player.connection, (long)-8808418806245434272L, (long)l);
            do {
                CallSite callSite3 = callSite;
                if (l >= 0L) {
                    if (callSite3 != null) return;
                    callSite3 = callSite;
                }
                if (callSite3 == null) continue block11;
            } while (l < 0L);
            break;
        
        }
        this.E.set(false);
        this.F = -this.A.a(new Object[0]).intValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder5 var1_1) {
        block85: {
            block84: {
                v0 = var2_2 = BackTrack.G ^ 32064319144345L;
                var4_3 = v0 ^ 138851829355481L;
                var6_4 = v0 ^ 64874281885348L;
                var8_5 = v0 ^ 88178508677825L;
                var10_6 = v0 ^ 75912710340494L;
                var12_7 = v0 ^ 46758974437565L;
                var14_8 = v0 ^ 118748587314994L;
                var16_9 = ZkmStringPool.a("r", (long)1716124438378331520L, (long)var2_2);
                
                v1 = new Object[1];
                v1[0] = var6_4;
                v2 = ClientComponent80.a(v1);
            
                {
                    if (v2) break block84;
                    ** if (this.y.a() != OnceSmartMode.Smart) goto lbl34
                }
lbl-1000:
                // 1 sources

                {
                    this.F = -1;
                    return;
                }
lbl34:
                // 1 sources

                v8 = new Object[1];
                v8[0] = var4_3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)1686980997884609747L, (long)var2_2);
                return;
            }
            
            v9 = -1;
        
            {
                if (this.F >= v9) ** GOTO lbl64
                ** if (this.y.a() != OnceSmartMode.Smart) goto lbl61
            }
lbl-1000:
            // 1 sources

            {
                ++this.F;
                return;
            }
lbl61:
            // 1 sources

            
            this.F = 0;
            return;
lbl64:
            // 1 sources

            v15 = this.F;
            v16 = -1;
        
            
            
            if (v15 != v16) ** GOTO lbl-1000
        
        
            {
                if (this.y.a() != OnceSmartMode.Smart) ** GOTO lbl197
            }
            var17_10 = false;
            for (Object var19_12 : BackTrack.l.level.players()) {
                
                
                v21 = new Object[2];
                v21[1] = var19_12;
                v21[0] = var10_6;
                v22 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)1493135590113933601L, (long)var2_2);
            
                if (v22 == false) {
                    continue;
                }
            
                v25 = new Object[1];
                v25[0] = var12_7;
                
                if (!((double)BackTrack.l.player.distanceTo((Entity)var19_12) <= ZkmStringPool.a("r", (Object)v25, (long)1499368858465567328L, (long)var2_2))) continue;
            
                var17_10 = true;
                
                break;
            
            }
            
            
            if (var17_10) break block85;
        
            v29 = this.z.a(new Object[0]);
        
            v31 = new Object[3];
            v31[2] = var14_8;
            v31[1] = BackTrack.l.player;
            v31[0] = v29;
            var18_11 = ClientComponent100.a(v31);
            var19_12 = (ArrayList)var18_11.getSecond();
            for (Player var21_14 : BackTrack.l.level.players()) {
                
                
                v32 = new Object[2];
                v32[1] = var21_14;
                v32[0] = var10_6;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)1493135590113933601L, (long)var2_2) == false) {
                    continue;
                }
            
            
                var22_15 = var21_14.position();
                
                if (var22_15.distanceToSqr(var21_14.xo, var21_14.yo, var21_14.zo) < 1.0E-4) {
                    continue;
                }
            
                var23_16 = null;
                for (var24_17 = 0; var24_17 < var19_12.size(); ++var24_17) {
                    var25_18 = (Vec3)var19_12.get(var24_17);
                    
                    v36 = new Object[1];
                    v36[0] = var12_7;
                    cfr_temp_0 = var25_18.distanceTo(var22_15) - ZkmStringPool.a("r", (Object)v36, (long)1499368858465567328L, (long)var2_2);
                    v37 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                
                    
                    if (v37 > 0) continue;
                
                    v40 = new Object[3];
                    v40[2] = var14_8;
                    v40[1] = var21_14;
                    v40[0] = (int)this.z.a(new Object[0]);
                    var23_16 = ClientComponent100.a(v40);
                    var26_19 = 0;
                    while (true) {
                        if (var26_19 >= this.z.a(new Object[0])) {
                            this.F = 0;
                            return;
                        }
                        
                        
                        v41 = new Object[1];
                        v41[0] = var12_7;
                        if (((Vec3)var19_12.get(var26_19)).distanceTo((Vec3)((ArrayList)var23_16.getSecond()).get(var26_19)) <= ZkmStringPool.a("r", (Object)v41, (long)1499368858465567328L, (long)var2_2)) {
                            return;
                        }
                    
                    
                        ++var26_19;
                    }
                }
            }
        }
        
        return;
lbl197:
        // 1 sources

        v44 = this;
    
        
        v44.F = 0;
        return;
    
lbl-1000:
        // 1 sources

        {
            v48 = this.F;
        }
        
        if (v48 >= this.z.a(new Object[0])) {
            v49 = new Object[1];
            v49[0] = var8_5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v49, (long)1489827039960189331L, (long)var2_2);
            return;
        }
    
        ++this.F;
    }

    @EventHandler
    public void a(ModuleState6 moduleState6) {
        int n;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = G ^ 0x25A6237C30D8L;
                l = l2 ^ 0x68BD0589B380L;
                CallSite callSite = ZkmStringPool.a("r", (long)7390933217551731905L, (long)l2);
                
                n = this.F;
                if (callSite != null) break block5;
                if (n >= 0) break block6;
            
                return;
            }
            n = moduleState6.c instanceof OtherClientPlayerEntityImpl;
        }
        
        if (n != 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7344761051197421778L, (long)l2);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        int n;
        CallSite callSite;
        long l;
        block14: {
            long l2;
            block13: {
                l = G ^ 0x175455A2C3FDL;
                l2 = l ^ 0x317D637E5CC0L;
                callSite = ZkmStringPool.a("r", (long)-7659237133620559900L, (long)l);
                
                n = this.E.get();
                if (callSite != null) break block13;
            
                {
                    if (n != 0) return;
                }
                n = this.F;
            }
            
            if (callSite != null) break block14;
        
            {
                if (n < 0) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            n = ClientComponent80.a(objectArray) ? 1 : 0;
        }
        
        if (callSite != null) return;
        if (n == 0) {
            return;
        }
    
        moduleState10.a(new Object[0]);
        n = this.D.add(moduleState10.c) ? 1 : 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        int n;
        long l;
        long l2;
        block17: {
            CallSite callSite;
            block16: {
                long l3;
                block15: {
                    long l4 = l2 = G ^ 0x8B5B187ED81L;
                    l3 = l4 ^ 0x2E9C875B72BCL;
                    l = l4 ^ 0x45AE97726ED9L;
                    callSite = ZkmStringPool.a("r", (long)-4915411220649635432L, (long)l2);
                    
                    n = this.E.get();
                    if (callSite != null) break block15;
                
                    {
                        if (n != 0) return;
                    }
                    n = this.F;
                }
                
                if (callSite != null) break block16;
            
                {
                    if (n < 0) return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                n = ClientComponent80.a(objectArray) ? 1 : 0;
            }
            
            if (callSite != null) break block17;
            if (n == 0) {
                return;
            }
        
            
            moduleState11.a(new Object[0]);
            this.C.add(moduleState11.c);
            n = moduleState11.c instanceof ServerboundInteractPacket;
        
        }
        if (n == 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5137208249853614709L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block36: {
            block40: {
                block41: {
                    block38: {
                        block39: {
                            block37: {
                                block34: {
                                    block35: {
                                        var3_2 = (Long)var1_1[0];
                                        var2_3 = (Entity)var1_1[1];
                                        v0 = var3_2 = BackTrack.G ^ var3_2;
                                        var5_4 = v0 ^ 84165010137324L;
                                        var7_5 = v0 ^ 74510359222004L;
                                        var9_6 = v0 ^ 113941695264478L;
                                        var11_7 = ZkmStringPool.a("r", (long)8897944612909895979L, (long)var3_2);
                                        
                                        v1 = new Object[2];
                                        v1[1] = var2_3;
                                        v1[0] = var5_4;
                                        v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)8739088654007166707L, (long)var3_2);
                                        if (var11_7 != null) break block34;
                                    
                                        {
                                            if (v2 /* !! */  != false) break block35;
                                            return false;
                                        }
                                    }
                                    v2 /* !! */  = (CallSite)(var2_3 instanceof Player);
                                }
                                
                                if (var11_7 != null) return (boolean)v2 /* !! */ ;
                            
                                {
                                    if (v2 /* !! */  == false) break block36;
                                    v9 = var2_3;
                                    if (var3_2 <= 0L) break block37;
                                }
                                if (v9 == BackTrack.l.player) {
                                    return false;
                                }
                                v9 = var2_3;
                            }
                            
                            v10 /* !! */  = v9 instanceof RemotePlayerSubclass;
                            v11 = var11_7;
                            if (var3_2 > 0L) {
                                if (v11 != null) break block38;
                            }
                            ** GOTO lbl72
                        
                            {
                                if (!v10 /* !! */ ) break block39;
                                return false;
                            }
                        }
                        v14 = new Object[2];
                        v14[1] = var7_5;
                        v14[0] = var2_3;
                        v10 /* !! */  = ZkmStringPool.a("r", (Object)v14, (long)8841370748998028823L, (long)var3_2);
                    }
                    
                    v11 = var11_7;
lbl72:
                    // 2 sources

                    if (var3_2 > 0L) {
                        if (v11 != null) break block40;
                    }
                    ** GOTO lbl92
                
                    {
                        if (!v10 /* !! */ ) break block41;
                        return this.B.a();
                    }
                }
                v17 = new Object[2];
                v17[1] = var2_3;
                v17[0] = var9_6;
                v10 /* !! */  = ZkmStringPool.a("r", (Object)v17, (long)8725213623150889908L, (long)var3_2);
            }
            
            v11 = var11_7;
lbl92:
            // 2 sources

            if (v11 != null) return v10 /* !! */ ;
        
            {
                if (v10 /* !! */  == false) return true;
                return false;
            }
        }
        v2 /* !! */  = (CallSite)false;
        return (boolean)v2 /* !! */ ;
    }

    static {
        G = 134570826683173L;
        J = new HashMap(13);
        x = new BackTrack();
    }

    private static String b(byte[] byArray) {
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

