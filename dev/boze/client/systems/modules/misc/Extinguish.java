/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MouseMode;
import dev.boze.client.enums.VanillaPacketMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent124;
import dev.boze.client.gui.components.ClientComponent130;
import dev.boze.client.gui.components.ClientComponent131;
import dev.boze.client.gui.components.ClientComponent151;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent86;
import dev.boze.client.gui.components.ClientComponent95;
import dev.boze.client.gui.components.ModeComponent3;
import dev.boze.client.gui.components.SlotComponent3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState21;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Extinguish
extends Module {
    public static final Extinguish x;
    public static boolean y;
    private final ClientComponent130 z;
    private final ModeComponent3 A;
    private final SlotComponent3 B;
    private HitResult[] C;
    private BlockHitResult D;
    private ClientComponent11 E;
    private final LongState16 F;
    private final LongState16 G;
    private int H;
    private Entity I;
    private static final long J;
    private static final Map M;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = J ^ l;
            
            if (!y) return;
        
            if (Extinguish.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>" + Extinguish.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>" + string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String a(Object[] objectArray) {
        HitResult hitResult;
        HitResult hitResult2;
        block11: {
            CallSite callSite;
            long l;
            block9: {
                block10: {
                    hitResult2 = (HitResult)objectArray[0];
                    l = (Long)objectArray[1];
                    l = J ^ l;
                    callSite = ZkmStringPool.a("r", (long)1694445962977564076L, (long)l);
                    
                    hitResult = hitResult2;
                    if (callSite == null) break block9;
                
                    if (hitResult != null) break block10;
                    return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>";
                }
                hitResult = hitResult2;
            }
            
            if (callSite == null) return hitResult.getType().toString();
            if (!(hitResult instanceof BlockHitResult)) break block11;
        
            BlockHitResult blockHitResult = (BlockHitResult)hitResult2;
            
            if (hitResult2.getType() != HitResult.Type.BLOCK) break block11;
        
            String string = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>", blockHitResult.getLocation().x, blockHitResult.getLocation().y, blockHitResult.getLocation().z);
            String string2 = String.valueOf(blockHitResult.getDirection());
            String string3 = blockHitResult.getBlockPos().toShortString();
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mu.a>" + string;
        }
        hitResult = hitResult2;
        return hitResult.getType().toString();
    }

    private Extinguish() {
        long l = J ^ 0x3A7440971135L;
        long l2 = l ^ 0x772CB141C122L;
        super("Extinguish", "Automatically places water at feet when on fire", HudGraphMode.Misc, l2);
        this.z = new ClientComponent130();
        this.A = new ModeComponent3();
        this.B = new SlotComponent3(this, 250);
        this.C = null;
        this.D = null;
        this.F = new LongState16();
        this.G = new LongState16();
        this.H = 0;
        this.I = null;
        Bootstrap.d.subscribe(this.z);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{this.z.a(new Object[0])}, (long)357359220499740949L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block46: {
            block45: {
                block44: {
                    block42: {
                        block43: {
                            block40: {
                                block41: {
                                    block39: {
                                        block38: {
                                            block37: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = Extinguish.J ^ var2_2;
                                                var4_3 = v0 ^ 38351157343916L;
                                                var6_4 = v0 ^ 44940704100191L;
                                                var8_5 = v0 ^ 69621601327937L;
                                                var10_6 = v0 ^ 95057580887347L;
                                                var12_7 = ZkmStringPool.a("r", (long)-8892214535937145161L, (long)var2_2);
                                                
                                                v1 = this.A.c.a();
                                                if (var12_7 == null) break block37;
                                            
                                                {
                                                    if (!v1) break block38;
                                                }
                                                v1 = this.A.a();
                                            }
                                            
                                            if (var12_7 == null) break block39;
                                            if (!v1) break block38;
                                        
                                            v1 = true;
                                            break block39;
                                        }
                                        v1 = false;
                                    }
                                    
                                    v5 = new Object[2];
                                    v5[1] = var6_4;
                                    v5[0] = v1;
                                    v6 /* !! */  = ZkmStringPool.a("r", (Object)v5, (long)-8863426780013651590L, (long)var2_2);
                                    if (var12_7 == null) break block40;
                                
                                    {
                                        if (v6 /* !! */  == false) break block41;
                                        return false;
                                    }
                                }
                                v9 = new Object[1];
                                v9[0] = var4_3;
                                v10 = new Object[3];
                                v10[2] = this.A.a(v9);
                                v10[1] = LongState21.a;
                                v10[0] = var10_6;
                                v6 /* !! */  = (CallSite)ClientComponent118.h(v10);
                            }
                            var13_8 = v6 /* !! */ ;
                            
                            v11 /* !! */  = var13_8;
                            if (var2_2 < 0L || var12_7 == null) break block42;
                        
                            {
                                if (v11 /* !! */  != -1) break block43;
                                return false;
                            }
                        }
                        
                        v11 /* !! */  = (CallSite)Extinguish.l.player.isOnFire();
                    
                    }
                    
                    if (v11 /* !! */  != false) {
                        v15 = Extinguish.l.player;
                    }
                    ** GOTO lbl120
                
                    var14_9 = v15.blockPosition();
                    v17 = new Object[3];
                    v17[2] = var14_9;
                    v17[1] = null;
                    v17[0] = var8_5;
                    var15_10 = this.A.a(v17);
                    
                    v18 = var12_7;
                    if (var2_2 > 0L) {
                        if (v18 == null) break block44;
                    }
                    ** GOTO lbl108
                
                    {
                        if (var15_10 == null) ** GOTO lbl111
                    }
                    this.C = new HitResult[]{var15_10};
                }
                
                v18 = var12_7;
lbl108:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v18 != null) break block45;
                }
                ** GOTO lbl119
lbl111:
                // 2 sources

                this.C = null;
            
            }
            
            if (var2_2 <= 0L) break block46;
            v18 = var12_7;
lbl119:
            // 2 sources

            if (v18 != null) break block46;
lbl120:
            // 2 sources

            this.C = null;
        
        }
        
        if (this.C == null) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        ClientComponent11 clientComponent11;
        GhostRotations ghostRotations;
        long l;
        long l2;
        long l3;
        long l4;
        block39: {
            block37: {
                Extinguish extinguish;
                block38: {
                    CallSite callSite;
                    block35: {
                        block36: {
                            long l5;
                            block33: {
                                block34: {
                                    l4 = (Long)objectArray[0];
                                    long l6 = l4 = J ^ l4;
                                    l3 = l6 ^ 0xEAA069D6ED3L;
                                    l2 = l6 ^ 0x72F63091B941L;
                                    l5 = l6 ^ 0x38D504945D5AL;
                                    l = l6 ^ 0x588B202DCE41L;
                                    callSite = ZkmStringPool.a("r", (long)-4028043579617211850L, (long)l4);
                                    
                                    if (callSite == null) break block33;
                                
                                    {
                                        if (Extinguish.l.level.dimension() != Level.NETHER) break block34;
                                    }
                                    this.E = null;
                                    return false;
                                }
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.A.h;
                                objectArray2[1] = this.A.g;
                                objectArray2[0] = this.A.e;
                                ClientComponent95.a.a(objectArray2);
                            }
                            
                            extinguish = this;
                            if (callSite == null) break block35;
                        
                            {
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l5;
                                if (ZkmStringPool.a("\u00fd", (Object)extinguish, (Object)objectArray3, (long)-3831469521958004693L, (long)l4) != false) break block36;
                            }
                            this.E = null;
                            return false;
                        }
                        extinguish = this;
                    }
                    
                    if (callSite == null) break block37;
                
                    {
                        if (extinguish.C == null) break block38;
                        if (this.C.length != 0 && this.C[0] instanceof BlockHitResult) break block39;
                    }
                }
                extinguish = this;
            }
            extinguish.E = null;
            return false;
        }
        
        this.D = (BlockHitResult)this.C[0];
        ghostRotations = GhostRotations.x;
    
        {
            clientComponent11 = ghostRotations.O == null ? new ClientComponent11((Entity)Extinguish.l.player) : GhostRotations.x.O;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = this.D.getLocation();
        objectArray4[0] = Extinguish.l.player.getEyePosition();
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray4);
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = this.A.f.a();
        objectArray5[1] = l3;
        objectArray5[0] = clientComponent112;
        this.E = clientComponent11.e(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = this.D;
        String string = String.valueOf(Extinguish.l.level.getBlockState(Extinguish.l.player.blockPosition().below()).getBlock());
        String string2 = String.valueOf(Extinguish.l.level.getBlockState(Extinguish.l.player.blockPosition()).getBlock());
        String string3 = Extinguish.l.player.blockPosition().toShortString();
        String string4 = String.format("%.1f/%.1f", Float.valueOf(this.E.a(new Object[0])), Float.valueOf(this.E.b(new Object[0])));
        String string5 = String.format("%.1f/%.1f", Float.valueOf(clientComponent112.a(new Object[0])), Float.valueOf(clientComponent112.b(new Object[0])));
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray6, (long)-4019788042755117563L, (long)l4);
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = "calc target=" + (String)((Object)callSite) + " targetRot=" + string5 + " rot=" + string4 + " feet=" + string3 + " feetBlock=" + string2 + " belowBlock=" + string;
        objectArray7[0] = l2;
        ZkmStringPool.a("r", (Object)objectArray7, (long)-3883997487247346465L, (long)l4);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        Extinguish extinguish;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4902002927470577193L, (long)l2);
                
                extinguish = this;
                if (callSite == null) break block5;
            
                if (extinguish.I == null) break block6;
                return ZkmStringPool.a("\u00fd", (Object)this.I.getName(), (long)-5157826982340674212L, (long)l2);
            }
            extinguish = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block5: {
            long l;
            block6: {
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x6DC56EF633CEL;
                long l5 = l3 ^ 0x3D997572FDFCL;
                l = l3 ^ 0x670AA43A382FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l2);
                
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (ClientComponent80.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l2);
                return;
            }
            this.C = null;
            this.A.g.e(new Object[0]);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            this.A.c(objectArray4);
            this.I = null;
        }
    }

    @Override
    public void l() {
        long l;
        long l2 = l = J ^ 0x4E1E861D105BL;
        long l3 = l2 ^ 0x2203EF32C679L;
        long l4 = l2 ^ 0x65DB81FF0AB3L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = this;
        ClientComponent124.a(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.A.c(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder2 var1_1) {
        block35: {
            block34: {
                v0 = var2_2 = Extinguish.J ^ 48401437526888L;
                var4_3 = v0 ^ 6424378493469L;
                var6_4 = v0 ^ 8522584527232L;
                var8_5 = v0 ^ 10215152930006L;
                var10_6 = v0 ^ 1258635410697L;
                var12_7 = ZkmStringPool.a("r", (long)-7096852765608845395L, (long)var2_2);
                
                v1 = this;
            
                {
                    if (!v1.A.a()) break block34;
                    return;
                }
            }
            
            if (this.E != null) {
            }
            ** GOTO lbl97
        
            v5 = new Object[2];
            v5[1] = var4_3;
            v5[0] = LongState21.a;
            var13_8 = ClientComponent118.i(v5);
            
            v6 = var13_8;
            v7 = -1;
        
            {
                if (v6 == v7) break block35;
                v11 = Extinguish.l.player.getInventory().getSelectedSlot();
            }
            
            if (v11 != var13_8) {
            }
            ** GOTO lbl84
        
            {
                v16 = new Object[2];
                v16[1] = this.A.i.d(new Object[0]) * 50.0;
                v16[0] = var8_5;
                v17 = this.F.a(v16);
                if (!v17) break block35;
            }
            v18 = new Object[4];
            v18[3] = var13_8;
            v18[2] = var10_6;
            v18[1] = 250;
            v18[0] = this;
            v19 = ClientComponent124.a(v18);
            
            if (!v19) break block35;
            this.F.a(new Object[0]);
            v20 = this;
        
            
            v20.A.i.e(new Object[0]);
            break block35;
lbl84:
            // 1 sources

            v22 = new Object[4];
            v22[3] = var13_8;
            v22[2] = var10_6;
            v22[1] = 250;
            v22[0] = this;
            ClientComponent124.a(v22);
        
        }
        
        return;
lbl97:
        // 1 sources

        v24 = new Object[2];
        v24[1] = var6_4;
        v24[0] = this;
        ClientComponent124.a(v24);
        v25 = this;
    
        v25.F.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(BooleanState2 booleanState2) {
        Object object;
        long l;
        int n;
        block13: {
            ModeComponent3 modeComponent3;
            CallSite callSite;
            long l2;
            long l3;
            block12: {
                long l4 = l3 = J ^ 0x347E621BE50EL;
                l2 = l4 ^ 0x4B528CB62A26L;
                long l5 = l4 ^ 0x20A3DE7FADE1L;
                n = (int)(l5 >>> 32);
                l = l5 << 32 >>> 32;
                callSite = ZkmStringPool.a("r", (long)-872305823634378293L, (long)l3);
                
                modeComponent3 = this.A;
                if (callSite == null) break block12;
            
                {
                    if (modeComponent3.a()) return;
                }
                modeComponent3 = this.A;
            }
            
            if (modeComponent3.d.a() == MouseMode.Mouse) return;
        
            {
                object = booleanState2.a(new Object[0]);
                if (callSite == null) break block13;
            }
            if (object) {
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1003717405091206681L, (long)l3);
        }
        if (!object) {
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = n;
        objectArray[0] = clientComponent11 -> {
            boolean bl;
            BlockHitResult blockHitResult;
            long l;
            block14: {
                BlockHitResult blockHitResult2;
                block15: {
                    CallSite callSite;
                    block12: {
                        block13: {
                            long l2 = l = J ^ 0x3555D9A0117DL;
                            long l3 = l2 ^ 0x6DE013FD11CDL;
                            long l4 = l2 ^ 0x3BDD034470F5L;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l3;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = clientComponent11;
                            objectArray2[1] = l4;
                            objectArray2[0] = (double)ZkmStringPool.a("r", (Object)objectArray, (long)294644626190267478L, (long)l);
                            blockHitResult2 = ClientComponent151.a(objectArray2);
                            callSite = ZkmStringPool.a("r", (long)547173413890770360L, (long)l);
                            
                            blockHitResult = blockHitResult2;
                            if (callSite == null) break block12;
                        
                            if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                            return false;
                        }
                        blockHitResult = blockHitResult2;
                    }
                    
                    if (callSite == null) break block14;
                
                    if (blockHitResult.getBlockPos().equals((Object)this.D.getBlockPos())) break block15;
                    return false;
                }
                blockHitResult = blockHitResult2;
            }
            
            bl = blockHitResult.getDirection() == this.D.getDirection();
        
            return bl;
        };
        booleanState2.a(new Object[]{this.E.c(objectArray)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ModuleState4 moduleState4) {
        ModeComponent3 modeComponent3;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block41: {
            Screen screen;
            boolean bl2;
            long l8 = l7 = J ^ 0x182E4E764A7CL;
            long l9 = l8 ^ 0x7EFCED9597BFL;
            l6 = l8 ^ 0x6702A0DB8554L;
            l5 = l8 ^ 0x365D03CECFCL;
            l4 = l8 ^ 0x73F475DA5E60L;
            l3 = l8 ^ 0x409B842B4ACCL;
            l2 = l8 ^ 0x16A694922BF4L;
            l = l8 ^ 0x4394D8780C34L;
            CallSite callSite = ZkmStringPool.a("r", (long)6671764168668421817L, (long)l7);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l9;
            bl2 = ClientComponent80.a(objectArray);
        
            {
                if (!bl2) return;
            }
            if (moduleState4.a(new Object[0])) {
                return;
            }
            
            screen = Extinguish.l.gui.screen();
        
            {
                if (screen == null) break block41;
            }
            
            if (!(Extinguish.l.gui.screen() instanceof ClickGuiScreen)) {
                return;
            }
        
        }
        
        bl = this.A.a();
    
        
        if (bl) return;
    
        {
            modeComponent3 = this.A;
        }
        
        if (modeComponent3.d.a() == MouseMode.Normal) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6728439444577502869L, (long)l7) == false) {
            return;
        }
    
        ClientComponent11 clientComponent11 = new ClientComponent11((Entity)Extinguish.l.player);
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        ClientComponent11 clientComponent112 = this.E.b(objectArray);
        ClientComponent11 clientComponent113 = clientComponent112.h(new Object[]{clientComponent11});
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = clientComponent113;
        objectArray2[0] = l4;
        Pair[] pairArray = ClientComponent11.a(objectArray2);
        Pair pair = pairArray[0];
        Pair[] pairArray2 = pairArray;
        int n = pairArray2.length;
        int n2 = 0;
        while (true) {
            block42: {
                BlockHitResult blockHitResult;
                Pair pair2;
                block43: {
                    BlockHitResult blockHitResult2;
                    if (n2 >= n) {
                        moduleState4.e += ((Double)pair.getSecond()).doubleValue();
                        moduleState4.b(new Object[]{true});
                        return;
                    }
                    pair2 = pairArray2[n2];
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = pair2;
                    objectArray4[1] = clientComponent11;
                    objectArray4[0] = l;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = ClientComponent11.l(objectArray4);
                    objectArray5[1] = l2;
                    objectArray5[0] = (double)ZkmStringPool.a("r", (Object)objectArray3, (long)6852196881567199063L, (long)l7);
                    blockHitResult = ClientComponent151.a(objectArray5);
                    
                    
                    blockHitResult2 = blockHitResult;
                
                
                    {
                        if (blockHitResult2.getType() == HitResult.Type.MISS) break block42;
                    }
                    
                    
                    if (blockHitResult.getBlockPos() == this.D.getBlockPos()) break block43;
                    break block42;
                
                
                }
                if (blockHitResult.getDirection() == this.D.getDirection()) {
                    pair = pair2;
                }
            }
            ++n2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=78)
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        block24: {
            CallSite callSite;
            long l2;
            block22: {
                long l3;
                block23: {
                    block21: {
                        block20: {
                            long l4;
                            block19: {
                                long l5 = l2 = J ^ 0x41C8316EE0EL;
                                long l6 = l5 ^ 0x4879A6BE2C5L;
                                l4 = l5 ^ 0xAE4FA25E6CEL;
                                long l7 = l5 ^ 0x119F41DC7E63L;
                                l3 = l5 ^ 0x797ACA426DA7L;
                                l = l5 ^ 0x771D552DF7FL;
                                callSite = ZkmStringPool.a("r", (long)-512071034249561397L, (long)l2);
                                
                                object = this.A.b();
                                if (callSite == null) break block19;
                                if (object != 0) {
                                    return;
                                }
                            
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l6;
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = this.A.d(new Object[0]);
                                objectArray2[1] = l7;
                                objectArray2[0] = this.A.a((Object[])objectArray).interactMode;
                                object = clientComponent5.b(objectArray2);
                            }
                            
                            if (callSite == null) break block20;
                            if (object != 0) {
                                return;
                            }
                        
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l4;
                            object = ZkmStringPool.a("r", (Object)objectArray, (long)-327925690093494240L, (long)l2);
                        }
                        
                        if (callSite == null) break block21;
                        if (object != 0) {
                            return;
                        }
                    
                        object = this.H;
                    }
                    
                    if (callSite == null) break block22;
                
                    {
                        if (object <= 0) break block23;
                    }
                    --this.H;
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-419218036396709674L, (long)l2);
            }
            
            if (callSite == null) break block24;
            if (object == 0) {
                return;
            }
        
            
            object = this.A.d(new Object[0]);
        
        }
        if (object == 0) return;
        HitResult hitResult = this.C[0];
        Vec3 vec3 = hitResult.getLocation();
        Object[] objectArray = new Object[2];
        objectArray[1] = vec3;
        objectArray[0] = l;
        clientComponent5.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=76)
    public void a(ClientComponent8 var1_1) {
        block168: {
            block173: {
                block172: {
                    block171: {
                        block170: {
                            block169: {
                                block167: {
                                    block182: {
                                        block166: {
                                            v0 = var2_2 = Extinguish.J ^ 96030275183550L;
                                            var4_3 = v0 ^ 139106856297163L;
                                            var6_4 = v0 ^ 5963900297976L;
                                            var8_5 = v0 ^ 63651019185587L;
                                            var10_6 = v0 ^ 16699295207663L;
                                            var12_7 = v0 ^ 125455902630912L;
                                            var14_8 = v0 ^ 13945024009310L;
                                            var16_9 = v0 ^ 96541520801653L;
                                            var18_10 = v0 ^ 55312523790176L;
                                            var20_11 = v0 ^ 62056690425491L;
                                            var22_12 = v0 ^ 105637793088524L;
                                            var24_13 = v0 ^ 31441104482308L;
                                            var26_14 = v0 ^ 8849423592781L;
                                            var28_15 = v0 ^ 125135281747559L;
                                            var30_16 = v0 ^ 83641886849390L;
                                            var32_17 = v0 ^ 58700971529258L;
                                            var34_18 = v0 ^ 81839118988044L;
                                            var36_19 = v0 ^ 18711641741189L;
                                            var38_20 = v0 ^ 59854986388463L;
                                            var40_21 = v0 ^ 65196049528220L;
                                            var42_22 = v0 ^ 17467634983694L;
                                            var44_23 = v0 ^ 113734403934774L;
                                            var46_24 = v0 ^ 19830067636062L;
                                            var48_25 = v0 ^ 81821683653957L;
                                            var50_26 = v0 ^ 8956277876957L;
                                            var52_27 = v0 ^ 77908309622015L;
                                            var58_28 = ZkmStringPool.a("r", (long)-5380515876805019781L, (long)var2_2);
                                            
                                            v1 = this.A.c.a();
                                        
                                            {
                                                if (!v1) break block166;
                                            }
                                            
                                            if (!this.A.a()) break block166;
                                        
                                            v5 = true;
                                            break block182;
                                        }
                                        v5 = false;
                                    }
                                    
                                    v6 = new Object[2];
                                    v6[1] = var20_11;
                                    v6[0] = v5;
                                    v7 = ZkmStringPool.a("r", (Object)v6, (long)-5390007334727374666L, (long)var2_2);
                                
                                    {
                                        if (v7 != false) return;
                                    }
                                    v10 = new Object[1];
                                    v10[0] = var16_9;
                                    v11 = new Object[3];
                                    v11[2] = this.A.d(new Object[0]);
                                    v11[1] = this.A.a((Object[])v10).type;
                                    v11[0] = var26_14;
                                    if (var1_1.b(v11)) {
                                        return;
                                    }
                                    
                                    v12 = this;
                                
                                    {
                                        if (v12.C != null) break block167;
                                        return;
                                    }
                                }
                                
                                v15 = this.A;
                            
                                {
                                    if (!v15.b()) break block168;
                                }
                                
                                v18 = new Object[1];
                                v18[0] = var46_24;
                                this.A.a(v18);
                                v19 = this;
                            
                                {
                                    if (v19.D == null) break block169;
                                    if (this.E != null) break block170;
                                }
                            }
                            
                            v24 = this.A;
                        
                            {
                                v27 = new Object[1];
                                v27[0] = var8_5;
                                if (v24.e(v27) != false) return;
                            }
                            v28 = new Object[1];
                            v28[0] = var40_21;
                            this.A.c(v28);
                            return;
                        }
                        v29 = new Object[2];
                        v29[1] = var4_3;
                        v29[0] = LongState21.a;
                        var59_29 = ClientComponent118.i(v29);
                        
                        v30 = var59_29;
                    
                        {
                            if (v30 == -1) break block171;
                            if (Extinguish.l.player.getInventory().getSelectedSlot() == var59_29) break block172;
                        }
                    }
                    v36 = new Object[1];
                    v36[0] = var8_5;
                    
                    if (!this.A.e(v36)) {
                        v37 = new Object[1];
                        v37[0] = var40_21;
                        this.A.c(v37);
                    }
                
                    this.C = null;
                    this.D = null;
                    this.G.a(new Object[0]);
                    return;
                }
                
                v39 = GhostRotations.x;
            
                {
                    var60_31 = v39.O == null ? new ClientComponent11((Entity)Extinguish.l.player) : GhostRotations.x.O;
                }
                v42 = new Object[1];
                v42[0] = var42_22;
                v43 = new Object[4];
                v43[3] = true;
                v43[2] = var60_31;
                v43[1] = var32_17;
                v43[0] = (double)ZkmStringPool.a("r", (Object)v42, (long)-5272118969575356779L, (long)var2_2);
                var61_33 = ClientComponent151.b(v43);
                v44 = new Object[3];
                v44[2] = var14_8;
                v44[1] = var61_33;
                v44[0] = this.D;
                var62_35 = ClientComponent36.a(v44);
                v45 = new Object[2];
                v45[1] = var34_18;
                v45[0] = this.D;
                v46 = new Object[2];
                v46[1] = var34_18;
                v46[0] = var61_33;
                v47 = new Object[2];
                v47[1] = var34_18;
                v47[0] = Extinguish.l.hitResult;
                v48 = new Object[1];
                v49 = new Object[1];
                v49[0] = var42_22;
                v48[0] = (double)ZkmStringPool.a("r", (Object)v49, (long)-5272118969575356779L, (long)var2_2);
                var68_38 = String.format("%.2f", v48);
                var69_39 = String.format("%.1f/%.1f", new Object[]{Float.valueOf(var60_31.a(new Object[0])), Float.valueOf(var60_31.b(new Object[0]))});
                var70_40 = ZkmStringPool.a("r", (Object)v47, (long)-5369474967957695672L, (long)var2_2);
                var71_41 = ZkmStringPool.a("r", (Object)v46, (long)-5369474967957695672L, (long)var2_2);
                var72_42 = ZkmStringPool.a("r", (Object)v45, (long)-5369474967957695672L, (long)var2_2);
                var73_43 = var62_35;
                
                v50 = new Object[2];
                v50[1] = "place gate: same=" + var73_43 + " | want=" + (String)var72_42 + " | ourRaycast(COLLIDER)=" + (String)var71_41 + " | vanillaTarget(mc.hitResult)=" + (String)var70_40 + " | rot=" + var69_39 + " | reach=" + var68_38;
                v50[0] = var22_12;
                ZkmStringPool.a("r", (Object)v50, (long)-5236465665527985774L, (long)var2_2);
                if (var62_35) {
                }
                ** GOTO lbl-1000
            
                v52 = new Object[2];
                v52[1] = this.A.j.d(new Object[0]) * 50.0;
                v52[0] = var12_7;
                var63_44 = this.G.a(v52);
                
                v53 = var63_44;
            
                {
                    if (!v53) ** GOTO lbl-1000
                    v59 = new Object[2];
                    v59[1] = var6_4;
                    v59[0] = this.D;
                    v60 = this.A.c(v59);
                }
                if (v60) {
                    ((KeyBindingAccessor)Extinguish.l.options.keyUse).setClickCount(1);
                    v61 = new Object[1];
                    v61[0] = var10_6;
                    this.A.b(v61);
                    this.G.a(new Object[0]);
                    this.A.j.e(new Object[0]);
                    v62 = new Object[2];
                    v62[1] = this.D;
                    v62[0] = var28_15;
                    this.z.a(v62);
                    v63 = new Object[2];
                    v63[1] = var34_18;
                    v63[0] = Extinguish.l.hitResult;
                    v64 = new Object[2];
                    v64[1] = "  PRESSED keyUse (vanilla will place vs mc.hitResult=" + (String)ZkmStringPool.a("r", (Object)v63, (long)-5369474967957695672L, (long)var2_2) + ")";
                    v64[0] = var22_12;
                    ZkmStringPool.a("r", (Object)v64, (long)-5236465665527985774L, (long)var2_2);
                } else lbl-1000:
                // 2 sources

                {
                    v65 = new Object[2];
                    v65[1] = "  same but gated: timer=" + var63_44 + " (sneakReady evaluated only if timer)";
                    v65[0] = var22_12;
                    ZkmStringPool.a("r", (Object)v65, (long)-5236465665527985774L, (long)var2_2);
                }
                
                break block173;
            
lbl-1000:
                // 1 sources

                {
                    v68 = this;
                }
                v69 = new Object[1];
                v69[0] = var8_5;
                
                if (!v68.A.e(v69)) {
                    v70 = new Object[1];
                    v70[0] = var40_21;
                    this.A.c(v70);
                }
            
                this.G.a(new Object[0]);
            }
            this.C = null;
            this.D = null;
            return;
        }
        v72 = new Object[2];
        v72[1] = true;
        v72[0] = var38_20;
        var59_30 = ClientComponent154.a.a(v72);
        for (var60_32 = 0; var60_32 < this.C.length; ++var60_32) {
            block181: {
                block180: {
                    block179: {
                        block178: {
                            block184: {
                                block177: {
                                    block176: {
                                        block183: {
                                            block175: {
                                                block174: {
                                                    var61_34 = this.C[var60_32];
                                                    
                                                    
                                                    v73 = var61_34.getType();
                                                    v74 = HitResult.Type.BLOCK;
                                                
                                                    if (v73 == v74) {
                                                    }
                                                    ** GOTO lbl-1000
                                                
                                                    v77 = new Object[1];
                                                    v77[0] = var18_10;
                                                    v78 = new Object[3];
                                                    v78[2] = this.A.a(v77);
                                                    v78[1] = LongState21.a;
                                                    v78[0] = var52_27;
                                                    var62_36 = ClientComponent118.h(v78);
                                                    
                                                    
                                                    if (var62_36 != -1) break block174;
                                                
                                                    this.C = null;
                                                    break;
                                                
                                                }
                                                var63_45 = (BlockHitResult)var61_34;
                                                var64_46 = var63_45.getBlockPos();
                                                var65_47 = Extinguish.l.level.getBlockState(var64_46).isAir();
                                                
                                                if (!var65_47) {
                                                    var64_46.relative(var63_45.getDirection());
                                                }
                                            
                                                
                                                v82 = this.B;
                                                v83 = new Object[1];
                                                v83[0] = var18_10;
                                                v84 = this.A.a(v83);
                                                v85 = var62_36;
                                                v86 = this.A.v.a();
                                            
                                                {
                                                    if (!v86) break block175;
                                                }
                                                
                                                if (!this.A.v.e(new Object[0])) break block175;
                                            
                                                v90 = true;
                                                break block183;
                                            }
                                            v90 = false;
                                        }
                                        
                                        v91 = new Object[4];
                                        v91[3] = v90;
                                        v91[2] = v85;
                                        v91[1] = var24_13;
                                        v91[0] = v84;
                                        v92 = v82.b(v91);
                                    
                                        {
                                            if (v92) break block176;
                                        }
                                        this.C = null;
                                        break;
                                    }
                                    
                                    
                                    if (!var59_30.containsKey(var64_46)) break block177;
                                
                                    v97 = var64_46.equals((Object)((ClientPlayerInteractionManagerAccessor)Extinguish.l.gameMode).getDestroyBlockPos());
                                
                                    
                                    if (v97) break block177;
                                
                                    v100 = true;
                                    break block184;
                                }
                                v100 = false;
                            }
                            var66_48 = v100;
                            var67_49 = new AABB(var64_46);
                            
                            if (Extinguish.l.level.getEntitiesOfClass(EndCrystal.class, var67_49, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).isEmpty()) break block178;
                        
                            var66_48 = true;
                        }
                        
                        
                        if (var60_32 <= 0) break block179;
                    
                    
                        {
                            v106 = new Object[2];
                            v106[1] = var61_34.getLocation();
                            v106[0] = var50_26;
                            if (this.A.b(v106)) break block179;
                        }
                        v107 = new Object[1];
                        v107[0] = var36_19;
                        this.B.a(v107);
                        this.C = null;
                        return;
                    }
                    
                    if (Extinguish.l.level.getBlockState(var63_45.getBlockPos()).isAir()) {
                    }
                    ** GOTO lbl-1000
                
                    {
                        v111 = var63_45;
                        v112 = var62_36 == -2;
                    }
                    
                    v113 = new Object[3];
                    v113[2] = var44_23;
                    v113[1] = v112;
                    v113[0] = v111;
                    ZkmStringPool.a("r", (Object)v113, (long)-5201125023713870488L, (long)var2_2);
                    ClientComponent131.a.put(var64_46, System.currentTimeMillis());
                
lbl-1000:
                    // 1 sources

                    {
                        v116 = var1_1;
                        v117 = this;
                        v118 = VanillaPacketMode.Packet;
                        var54_50 = var62_36 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                        var55_51 = var63_45;
                        var56_52 = false;
                        var57_53 = this.A.w.a();
                    }
                    v119 = new Object[7];
                    v119[6] = var54_50;
                    v119[5] = var55_51;
                    v119[4] = var56_52;
                    v119[3] = var57_53;
                    v119[2] = var30_16;
                    v119[1] = v118;
                    v119[0] = v117;
                    v116.e(v119);
                    
                    v120 = new Object[2];
                    v120[1] = var63_45;
                    v120[0] = var28_15;
                    this.z.a(v120);
                    v121 = this;
                
                    {
                        v121.H = this.A.b(new Object[0]);
                        if (!var66_48) break block180;
                    }
                    ClientComponent131.a.remove(var64_46);
                }
                
                continue;
            
lbl-1000:
                // 1 sources

                {
                    if (var61_34.getType() != HitResult.Type.ENTITY) continue;
                }
                var62_37 = ((EntityHitResult)var61_34).getEntity();
                
                
                if (var60_32 <= 0) break block181;
            
            
                {
                    v130 = new Object[2];
                    v130[1] = var61_34.getLocation();
                    v130[0] = var50_26;
                    if (this.A.b(v130)) break block181;
                }
                v131 = new Object[1];
                v131[0] = var36_19;
                this.B.a(v131);
                this.C = null;
                return;
            }
            Extinguish.l.player.connection.send((Packet)new ServerboundAttackPacket(var62_37.getId()));
            Extinguish.l.player.swing(InteractionHand.MAIN_HAND);
            v132 = new Object[2];
            v132[1] = var62_37.position();
            v132[0] = var48_25;
            ClientComponent86.b(v132);
        }
        v133 = new Object[1];
        v133[0] = var36_19;
        this.B.a(v133);
        this.C = null;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        J = 64457316045275L;
        M = new HashMap(13);
        x = new Extinguish();
        y = false;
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

