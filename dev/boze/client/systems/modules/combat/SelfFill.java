/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Rot
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BurrowWebMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.enums.VanillaPacketMode2;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent36;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BlockHelper4;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.state.BooleanState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SelfFill
extends Module {
    public static final SelfFill x;
    private ModeOption y;
    private final ModeOption z;
    private ModeOption A;
    private ToggleOption B;
    private ToggleOption C;
    private ToggleOption D;
    private final ToggleOption E;
    private final ModeOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final SliderOption I;
    private final ToggleOption J;
    private final SliderOption K;
    private final SliderOption L;
    private BlockPos M;
    private boolean N;
    private EndCrystal O;
    private BlockHelper4 P;
    private boolean Q;
    private static final long R;
    private static final Map U;

    public SelfFill() {
        long l;
        long l2 = l = R ^ 0x72B7D7208568L;
        long l3 = l2 ^ 0x417E2110F71FL;
        long l4 = l2 ^ 0x3B157C9D8B0L;
        super("SelfFill", "Places a block in your feet", HudGraphMode.Combat, l4);
        this.y = new ModeOption("Type", BurrowWebMode.Burrow, "Type of SelfFill");
        this.z = new ModeOption("Place", VanillaPacketMode2.Vanilla, "Place mode");
        this.A = new ModeOption("Mode", NCPGrimMode4.NCP, "Mode to use for placing", () -> {
            boolean bl;
            long l = R ^ 0x5718E7B11D48L;
            
            bl = this.y.a() == BurrowWebMode.Web;
        
            return bl;
        });
        this.B = new ToggleOption("Rotate", true, "Rotate");
        this.C = new ToggleOption("Swing", true, "Swing", () -> {
            boolean bl;
            long l = R ^ 0x638BE1B92E93L;
            
            bl = this.y.a() == BurrowWebMode.Burrow;
        
            return bl;
        });
        this.D = new ToggleOption("OnlyEChests", false, "Only use E-Chests", () -> {
            boolean bl;
            long l = R ^ 0x45D92EF7931L;
            
            bl = this.y.a() == BurrowWebMode.Burrow;
        
            return bl;
        });
        this.E = new ToggleOption("AttackCrystals", true, "Attack crystals in the way", () -> {
            boolean bl;
            long l = R ^ 0x255551D52746L;
            
            bl = this.y.a() == BurrowWebMode.Burrow;
        
            return bl;
        });
        this.F = new ModeOption("Swap", SilentAltMode.Silent, "Auto Swap mode");
        this.G = new ToggleOption("Await", false, "When in block, wait till mined instead of disabling instantly");
        this.H = new ToggleOption("CustomOffset", false, "Custom SelfFill offset", () -> {
            boolean bl;
            long l = R ^ 0xF7616AFB946L;
            
            bl = this.y.a() == BurrowWebMode.Burrow;
        
            return bl;
        });
        this.I = new SliderOption("Offset", -9.0, -30.0, 30.0, 0.1, "SelfFill offset", () -> {
            SelfFill selfFill;
            CallSite callSite;
            long l;
            block7: {
                l = R ^ 0x363EE75518E5L;
                callSite = ZkmStringPool.a("r", (long)-9106927540137120819L, (long)l);
                
                selfFill = this;
                if (callSite != null) break block7;
            
                {
                    if (selfFill.y.a() != BurrowWebMode.Burrow) return false;
                }
                selfFill = this;
            }
            
            boolean bl = selfFill.H.a();
            if (callSite != null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.J = new ToggleOption("Proximity", false, "Only self fill when a target is nearby");
        this.K = new SliderOption("Horizontal", 4.0, 0.5, 8.0, 0.5, "Horizontal proximity radius", l3, this.J);
        this.L = new SliderOption("Vertical", 2.0, 0.5, 8.0, 0.5, "Vertical proximity radius", l3, this.J);
        this.M = null;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.M = null;
        this.N = false;
        this.P = null;
        this.O = null;
        this.Q = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(ClientComponent5 clientComponent5) {
        float f;
        BlockHelper4 blockHelper4;
        long l;
        long l2;
        long l3;
        block91: {
            BlockPos blockPos;
            long l4;
            block90: {
                block89: {
                    boolean bl;
                    long l5;
                    long l6;
                    block85: {
                        EndCrystal endCrystal;
                        boolean bl2;
                        Object object;
                        block87: {
                            double d;
                            long l7;
                            block88: {
                                double d2;
                                block86: {
                                    Object e;
                                    List list;
                                    SelfFill selfFill;
                                    CallSite callSite;
                                    long l8 = l3 = R ^ 0x28F61F644E3FL;
                                    l4 = l8 ^ 0x373280C9D34EL;
                                    long l9 = l8 ^ 0x1A501768CB30L;
                                    l6 = l8 ^ 0x12BAC91539DL;
                                    long l10 = l8 ^ 0x46CB27EA7B3FL;
                                    l7 = l8 ^ 0x4D05A911E09BL;
                                    l5 = l8 ^ 0x62F20253B541L;
                                    l2 = l8 ^ 0x6BC9D3F57724L;
                                    l = l8 ^ 0x6FEA983269A0L;
                                    CallSite callSite2 = ZkmStringPool.a("r", (long)-2934183737059508969L, (long)l3);
                                    
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = true;
                                    objectArray[1] = l6;
                                    objectArray[0] = (NCPGrimMode4)this.A.a();
                                    if (clientComponent5.b(objectArray)) {
                                        return;
                                    }
                                
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l9;
                                    
                                    if (ZkmStringPool.a("r", (Object)objectArray, (long)-2986755276988903970L, (long)l3) != false) {
                                        return;
                                    }
                                
                                    
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l10;
                                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3161730967639250889L, (long)l3);
                                
                                    if (callSite == false) {
                                        return;
                                    }
                                    
                                    
                                    if (this.y.a() != BurrowWebMode.Burrow) break block85;
                                
                                    selfFill = this;
                                
                                    
                                    if (!selfFill.E.a().booleanValue()) {
                                        return;
                                    }
                                
                                    BlockPos blockPos2 = BlockPos.containing((double)SelfFill.l.player.getX(), (double)SelfFill.l.player.getY(), (double)SelfFill.l.player.getZ());
                                    List list2 = SelfFill.l.level.getEntities((Entity)null, new AABB(blockPos2), entity -> entity instanceof EndCrystal);
                                    
                                    list = list2;
                                
                                    {
                                        if (list.isEmpty()) break block86;
                                    }
                                    Object e2 = list2.get(0);
                                    
                                    e = e2;
                                
                                    {
                                        if (!(e instanceof EndCrystal)) break block86;
                                    }
                                    object = (EndCrystal)e2;
                                    this.O = object;
                                }
                                
                                if (this.O == null) break block87;
                            
                                object = (IEndCrystalEntity)this.O;
                                
                                d2 = System.currentTimeMillis() - object.getLastAttackTime();
                            
                                {
                                    if (!(d2 < ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2936803882898439592L, (long)l3))).c.a)) break block88;
                                }
                                this.O = null;
                                break block87;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = this.O.position();
                            objectArray[1] = l7;
                            objectArray[0] = SelfFill.l.player;
                            double d3 = ClientComponent91.c(objectArray);
                            
                            double d4 = d3 - (double)(SelfFill.l.player.getHealth() + SelfFill.l.player.getAbsorptionAmount());
                            d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        
                            {
                                if (d < 0) break block87;
                            }
                            this.Q = true;
                            this.O = null;
                        }
                        
                        bl2 = this.B.a();
                    
                        if (!bl2) return;
                        
                        endCrystal = this.O;
                    
                        {
                            if (endCrystal == null) return;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l2;
                        objectArray[0] = this.O.position();
                        object = ClientComponent102.a(objectArray);
                        clientComponent5.b(new Object[]{true});
                        clientComponent5.e = (float)object[0];
                        clientComponent5.f = (float)object[1];
                        return;
                    }
                    
                    Object[] objectArray = new Object[3];
                    objectArray[2] = (boolean)this.B.a();
                    objectArray[1] = l6;
                    objectArray[0] = (NCPGrimMode4)this.A.a();
                    if (clientComponent5.b(objectArray)) {
                        return;
                    }
                
                    blockPos = BlockPos.containing((double)SelfFill.l.player.getX(), (double)SelfFill.l.player.getY(), (double)SelfFill.l.player.getZ());
                    
                    BooleanState4.a = true;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l5;
                    objectArray[0] = blockPos;
                    bl = ClientComponent36.b(objectArray);
                
                    {
                        if (!bl) break block89;
                        if (SelfFill.l.player.onGround()) break block90;
                    }
                }
                BooleanState4.a = false;
                if (this.G.a() != false) return;
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2882843355899640764L, (long)l3);
                return;
            }
            BooleanState4.a = false;
            blockHelper4 = BlockHelper4.a(new Object[]{blockPos});
            
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            if (blockHelper4.a(objectArray) != null) break block91;
        
        
            {
                if (this.G.a() != false) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2882843355899640764L, (long)l3);
            return;
        }
        this.P = blockHelper4;
        if (this.B.a() == false) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = blockHelper4.a(objectArray).getLocation();
        float[] fArray = ClientComponent102.a(objectArray3);
        
        clientComponent5.b(new Object[]{true});
        clientComponent5.e = fArray[0];
        clientComponent5.f = fArray[1];
        float f2 = ((ClientPlayerEntityAccessor)SelfFill.l.player).getLastPitchClient() - 0.0f;
        f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
    
        {
            if (f >= 0) return;
            float f3 = clientComponent5.f - 0.0f;
            if ((f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1)) <= 0) return;
        }
        clientComponent5.f = 0.0f;
        this.P = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=150)
    public void a(ClientComponent8 var1_1) {
        block44: {
            block43: {
                block42: {
                    block41: {
                        v0 = var2_2 = SelfFill.R ^ 57998280630426L;
                        var4_3 = v0 ^ 120718613805674L;
                        var6_4 = v0 ^ 22216701554395L;
                        var8_5 = v0 ^ 47808778845675L;
                        var10_6 = v0 ^ 99518660220314L;
                        var12_7 = v0 ^ 109681727964127L;
                        var14_8 = v0 ^ 58111634765366L;
                        var16_9 = v0 ^ 106744392633299L;
                        var18_10 = v0 ^ 127145019705093L;
                        var27_11 = ZkmStringPool.a("r", (long)-5052278855103376462L, (long)var2_2);
                        
                        if (this.y.a() == BurrowWebMode.Burrow) {
                            return;
                        }
                    
                        
                        v2 = new Object[2];
                        v2[1] = var4_3;
                        v2[0] = SequentialVanillaMode.Sequential;
                        v3 /* !! */  = var1_1.a(v2);
                        if (var27_11 != null) break block41;
                        if (v3 /* !! */  != 0) {
                            return;
                        }
                    
                        v5 = new Object[1];
                        v5[0] = var10_6;
                        v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-4991578116002625902L, (long)var2_2);
                    }
                    
                    if (var27_11 != null) break block42;
                    if (v3 /* !! */  == 0) {
                        return;
                    }
                
                    v7 = new Object[1];
                    v7[0] = var6_4;
                    v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-5125098893381274985L, (long)var2_2);
                }
                var28_12 = v3 /* !! */ ;
                
                if (var27_11 != null) return;
            
                {
                    if (var28_12 != -1) break block43;
                }
                v10 = new Object[4];
                v10[3] = new Object[0];
                v10[2] = "No webs in hotbar";
                v10[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-4934494452598609435L, (long)var2_2);
                v10[0] = var14_8;
                ChatImpl.g(v10);
                v11 = new Object[1];
                v11[0] = var8_5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-5090464558966920479L, (long)var2_2);
                return;
            }
            
            v12 = this.P;
        
            {
                if (v12 == null) return;
            }
            
            v15 = new Object[1];
            v15[0] = var18_10;
            if (this.P.a(v15) == null) return;
        
            {
                v19 = var1_1;
                v20 = this;
                v21 = this.Q != false ? VanillaPacketMode2.Packet : (VanillaPacketMode2)this.z.a();
            }
            
            v22 = (SilentAltMode)this.F.a();
            v23 = 200;
            v24 = var28_12;
            v25 = new Object[1];
            v25[0] = var18_10;
            v26 = this.P.a(v25);
            v27 = var28_12 == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        
            var20_13 = v27;
            var21_14 = v26;
            var22_15 = v24;
            var23_16 = v23;
            var24_17 = v22;
            var25_18 = v21;
            var26_19 = v20;
            
            v29 = new Object[8];
            v29[7] = var20_13;
            v29[6] = var21_14;
            v29[5] = var22_15;
            v29[4] = var23_16;
            v29[3] = var24_17;
            v29[2] = var25_18;
            v29[1] = var26_19;
            v29[0] = var12_7;
            v19.c(v29);
            v30 = this;
        
            {
                if (v30.z.a() != VanillaPacketMode2.Vanilla) break block44;
                ** if (this.Q) goto lbl148
            }
lbl-1000:
            // 1 sources

            {
                v35 = new Object[2];
                v35[1] = var16_9;
                v35[0] = this.P.a(new Object[0]);
                ClientComponent36.a(v35);
            }
        }
        ((ClientPlayerInteractionManagerAccessor)SelfFill.l.gameMode).callEnsureHasSentCarriedItem();
        this.P = null;
        v36 = new Object[1];
        v36[0] = var8_5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)-5090464558966920479L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void b(ClientComponent5 clientComponent5) {
        boolean bl;
        long l;
        long l2;
        block121: {
            block120: {
                int n;
                boolean bl2;
                block119: {
                    float f;
                    float f2;
                    float f3;
                    Direction direction;
                    BlockPos blockPos;
                    long l3;
                    block118: {
                        boolean bl3;
                        int n2;
                        BlockPos blockPos2;
                        CallSite callSite;
                        block116: {
                            block117: {
                                block115: {
                                    EndCrystal endCrystal;
                                    block114: {
                                        block113: {
                                            block112: {
                                                SelfFill selfFill;
                                                boolean bl4;
                                                block111: {
                                                    BlockPos blockPos3;
                                                    block110: {
                                                        long l4 = l2 = R ^ 0x7971485F2955L;
                                                        long l5 = l4 ^ 0x59FA342FA714L;
                                                        l = l4 ^ 0x66B5D7F2B424L;
                                                        long l6 = l4 ^ 0x4BD74053AC5AL;
                                                        long l7 = l4 ^ 0x50ACFBAA34F7L;
                                                        long l8 = l4 ^ 0x174C70D11C55L;
                                                        l3 = l4 ^ 0x2F9FB6671497L;
                                                        CallSite callSite2 = ZkmStringPool.a("r", (long)-5751660873711248771L, (long)l2);
                                                        
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[2] = (boolean)this.B.a();
                                                        objectArray[1] = l7;
                                                        objectArray[0] = (NCPGrimMode4)this.A.a();
                                                        if (clientComponent5.b(objectArray)) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        if (this.y.a() == BurrowWebMode.Web) {
                                                            return;
                                                        }
                                                    
                                                        
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l6;
                                                        if (ZkmStringPool.a("r", (Object)objectArray, (long)-5627607956608062796L, (long)l2) != false) {
                                                            return;
                                                        }
                                                    
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l8;
                                                        
                                                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5515475879524184227L, (long)l2) == false) {
                                                            return;
                                                        }
                                                    
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l5;
                                                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5687852285632709800L, (long)l2);
                                                        
                                                        
                                                        if (callSite != -1) break block110;
                                                    
                                                        Object[] objectArray3 = new Object[1];
                                                        objectArray3[0] = l;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5722873657811098834L, (long)l2);
                                                        return;
                                                    
                                                    }
                                                    blockPos2 = BlockPos.containing((double)SelfFill.l.player.getX(), (double)SelfFill.l.player.getY(), (double)SelfFill.l.player.getZ());
                                                    
                                                    blockPos3 = this.M;
                                                
                                                    {
                                                        if (blockPos3 != null) break block111;
                                                    }
                                                    this.M = blockPos2;
                                                    break block112;
                                                }
                                                
                                                bl4 = this.M.equals((Object)blockPos2);
                                            
                                                {
                                                    if (bl4) break block112;
                                                    selfFill = this;
                                                }
                                                if (selfFill.G.a().booleanValue() && !SelfFill.l.player.onGround()) {
                                                    
                                                    if (!this.N) {
                                                        this.M = blockPos2;
                                                        return;
                                                    }
                                                
                                                }
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
                                                return;
                                            }
                                            
                                            
                                            if (!SelfFill.l.level.getBlockState(blockPos2).canBeReplaced()) break block113;
                                        
                                        
                                            {
                                                if (SelfFill.l.player.onGround()) break block114;
                                            }
                                        }
                                        if (this.G.a().booleanValue()) {
                                            return;
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
                                        return;
                                    }
                                    
                                    endCrystal = this.O;
                                
                                    {
                                        if (endCrystal == null) break block115;
                                    }
                                    SelfFill.l.player.connection.send((Packet)new ServerboundAttackPacket(this.O.getId()));
                                    SelfFill.l.player.swing(InteractionHand.MAIN_HAND);
                                    IEndCrystalEntity iEndCrystalEntity = (IEndCrystalEntity)this.O;
                                    iEndCrystalEntity.setLastAttackTime(System.currentTimeMillis());
                                    this.O = null;
                                    return;
                                }
                                blockPos = blockPos2.below();
                                direction = Direction.UP;
                                
                                
                                if (!this.B.a().booleanValue()) break block116;
                            
                            
                                {
                                    ClientPlayerEntityAccessor clientPlayerEntityAccessor = (ClientPlayerEntityAccessor)SelfFill.l.player;
                                    if (!(clientPlayerEntityAccessor.getLastPitchClient() < 0.0f)) break block117;
                                }
                                SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Rot(SelfFill.l.player.getYRot(), 0.0f, true, SelfFill.l.player.horizontalCollision));
                            }
                            SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.PosRot(SelfFill.l.player.getX(), SelfFill.l.player.getY(), SelfFill.l.player.getZ(), SelfFill.l.player.getYRot(), 90.0f, true, SelfFill.l.player.horizontalCollision));
                            ((ClientPlayerEntityAccessor)SelfFill.l.player).setLastYClient(SelfFill.l.player.getY() + 1.16);
                            ((ClientPlayerEntityAccessor)SelfFill.l.player).setLastPitchClient(90.0f);
                        }
                        SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 0.42, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                        SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 0.75, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                        SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 1.01, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                        SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 1.16, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                        f3 = (float)(0.5 + (double)blockPos2.getX());
                        f2 = (float)((double)blockPos2.getY());
                        f = (float)(0.5 + (double)blockPos2.getZ());
                        
                        n2 = SelfFill.l.player.getInventory().getSelectedSlot();
                    
                        {
                            bl2 = n2 != callSite;
                        }
                        n = SelfFill.l.player.getInventory().getSelectedSlot();
                        
                        bl3 = bl2;
                    
                        {
                            if (!bl3) break block118;
                        }
                        SelfFill.l.player.getInventory().setSelectedSlot((int)callSite);
                        ((ClientPlayerInteractionManagerAccessor)SelfFill.l.gameMode).callEnsureHasSentCarriedItem();
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new BlockHitResult(new Vec3((double)f3, (double)f2, (double)f), direction, blockPos, false);
                    objectArray[1] = InteractionHand.MAIN_HAND;
                    objectArray[0] = l3;
                    ClientComponent140.a(objectArray);
                    
                    
                    if (!this.C.a().booleanValue()) break block119;
                
                    SelfFill.l.player.swing(InteractionHand.MAIN_HAND);
                
                }
                this.N = true;
                
                
                if (!bl2) break block120;
            
                SelfFill.l.player.getInventory().setSelectedSlot(n);
            
            }
            
            
            if (!this.H.a().booleanValue()) break block121;
        
            SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + this.I.a(new Object[0]), SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
            return;
        
        }
        
        bl = SelfFill.l.level.noCollision(SelfFill.l.player.getBoundingBox().move(0.0, 2.34, 0.0));
    
        if (bl) {
            SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 2.34, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
            return;
        }
        double d = 9.0;
        while (true) {
            block122: {
                Minecraft minecraft;
                if (!(d < 16.0)) {
                    SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() + 2.34, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
                    return;
                }
                
                
                minecraft = SelfFill.l;
            
            
                {
                    if (!minecraft.level.noCollision(SelfFill.l.player.getBoundingBox().move(0.0, -d, 0.0))) break block122;
                }
                SelfFill.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(SelfFill.l.player.getX(), SelfFill.l.player.getY() - d, SelfFill.l.player.getZ(), false, SelfFill.l.player.horizontalCollision));
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5722873657811098834L, (long)l2);
                return;
            }
            d += 1.0;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block52: {
            block53: {
                block51: {
                    block50: {
                        block49: {
                            block47: {
                                block48: {
                                    block56: {
                                        var2_2 = (Long)var1_1[0];
                                        var4_3 = (var2_2 = SelfFill.R ^ var2_2) ^ 91514058783421L;
                                        var7_4 /* !! */  = -1;
                                        var8_5 = SelfFill.l.player.getMainHandItem();
                                        var6_6 = ZkmStringPool.a("r", (long)-8417894199406321283L, (long)var2_2);
                                        
                                        v0 = var8_5;
                                        if (var6_6 != null) break block47;
                                    
                                        {
                                            if (v0 == ItemStack.EMPTY) break block48;
                                            v5 = var8_5;
                                        }
                                        if (!(v5.getItem() instanceof BlockItem)) break block48;
                                        var9_7 = ((BlockItem)var8_5.getItem()).getBlock();
                                        v6 = new Object[2];
                                        v6[1] = var9_7;
                                        v6[0] = var4_3;
                                        v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-8480153570050843040L, (long)var2_2);
                                        if (var2_2 < 0L) break block56;
                                        if (v7 /* !! */  == false) break block48;
                                        v7 /* !! */  = (CallSite)SelfFill.l.player.getInventory().getSelectedSlot();
                                    }
                                    var7_4 /* !! */  = (int)v7 /* !! */ ;
                                }
                                v0 = SelfFill.l.player.getOffhandItem();
                            }
                            var9_7 = v0;
                            
                            v8 = var9_7;
                            if (var2_2 <= 0L || var6_6 != null) break block49;
                        
                            {
                                if (v8 == ItemStack.EMPTY) break block50;
                            }
                            v8 = var9_7;
                        }
                        
                        v11 /* !! */  = v8.getItem() instanceof BlockItem;
                        if (var6_6 != null) break block51;
                        if (v11 /* !! */  == 0) break block50;
                    
                        var10_8 = ((BlockItem)var9_7.getItem()).getBlock();
                        
                        v13 = new Object[2];
                        v13[1] = var10_8;
                        v13[0] = var4_3;
                        v11 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-8480153570050843040L, (long)var2_2);
                        v14 = var6_6;
                        if (var2_2 >= 0L) {
                            if (v14 != null) break block51;
                            if (v11 /* !! */  == 0) break block50;
                        }
                        ** GOTO lbl81
                    
                        var7_4 /* !! */  = 0;
                    }
                    v11 /* !! */  = var7_4 /* !! */ ;
                }
                
                v14 = var6_6;
lbl81:
                // 2 sources

                if (v14 != null) break block52;
                if (v11 /* !! */  != -1) break block53;
            
                var10_9 = 0;
                while (var10_9 < 0) {
                    block55: {
                        block54: {
                            var11_10 = SelfFill.l.player.getInventory().getItem(var10_9);
                            
                            if (var6_6 != null) break block54;
                        
                            {
                                if (var11_10 == ItemStack.EMPTY) ** GOTO lbl125
                                v21 = var11_10.getItem();
                            }
                            if (!(v21 instanceof BlockItem)) ** GOTO lbl125
                            var12_11 = ((BlockItem)var11_10.getItem()).getBlock();
                            
                            v22 = var6_6;
                            if (var2_2 <= 0L) break block55;
                            if (v22 != null) break block54;
                            v23 = new Object[2];
                            v23[1] = var12_11;
                            v23[0] = var4_3;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-8480153570050843040L, (long)var2_2) != false) {
                            }
                            ** GOTO lbl125
                        
                            var7_4 /* !! */  = var10_9;
                            
                            if (var2_2 >= 0L) {
                                break;
                            }
                            break block54;
lbl125:
                            // 3 sources

                            ++var10_9;
                        
                        }
                        v22 = var6_6;
                    }
                    if (v22 == null) continue;
                }
            }
            v11 /* !! */  = var7_4 /* !! */ ;
        }
        return v11 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block32: {
            block33: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = SelfFill.R ^ var2_2;
                var4_3 = v0 ^ 134768716835835L;
                var6_4 = v0 ^ 129580027878883L;
                var8_5 = ZkmStringPool.a("r", (long)3489427028702009916L, (long)var2_2);
                
                v1 = this;
                if (var8_5 != null) break block32;
            
                {
                    if (v1.J.a().booleanValue()) break block33;
                    return true;
                }
            }
            v1 = this;
        }
        var9_6 = v1.K.a(new Object[0]);
        var11_7 = this.L.a(new Object[0]);
        var13_8 = SelfFill.l.player.position();
        var14_9 = SelfFill.l.level.players().iterator();
        while (var14_9.hasNext() != false) {
            block41: {
                block42: {
                    block40: {
                        block39: {
                            block37: {
                                block38: {
                                    block35: {
                                        block36: {
                                            block34: {
                                                var15_10 = (Player)var14_9.next();
                                                
                                                v4 = var15_10;
                                                if (var2_2 <= 0L || var8_5 != null) break block34;
                                            
                                                {
                                                    if (v4 == SelfFill.l.player) continue;
                                                }
                                                v4 = var15_10;
                                            }
                                            
                                            v7 /* !! */  = v4 instanceof RemotePlayerSubclass;
                                            v8 = var8_5;
                                            if (var2_2 > 0L) {
                                                if (v8 != null) break block35;
                                                if (!v7 /* !! */ ) break block36;
                                            }
                                            ** GOTO lbl60
                                        
                                            if (var2_2 >= 0L) continue;
                                        }
                                        v10 = new Object[2];
                                        v10[1] = var15_10;
                                        v10[0] = var4_3;
                                        v7 /* !! */  = ZkmStringPool.a("r", (Object)v10, (long)3625482131478162916L, (long)var2_2);
                                    }
                                    
                                    v8 = var8_5;
lbl60:
                                    // 2 sources

                                    if (v8 != null) break block37;
                                    if (v7 /* !! */ ) break block38;
                                
                                    if (var2_2 >= 0L) continue;
                                }
                                
                                v12 = var15_10;
                                if (var8_5 != null) break block39;
                                v13 = new Object[2];
                                v13[1] = var6_4;
                                v13[0] = v12;
                                v7 /* !! */  = ZkmStringPool.a("r", (Object)v13, (long)3577526906116424960L, (long)var2_2);
                            
                            }
                            if (v7 /* !! */ ) continue;
                            v12 = var15_10;
                        }
                        var16_11 = Math.abs(v12.getX() - var13_8.x);
                        var18_12 = Math.abs(var15_10.getZ() - var13_8.z);
                        var20_13 = Math.abs(var15_10.getY() - var13_8.y);
                        
                        v15 = var16_11 == var9_6 ? 0 : (var16_11 < var9_6 ? -1 : 1);
                        v16 = var8_5;
                        if (var2_2 >= 0L) {
                            if (v16 != null) break block40;
                        }
                        ** GOTO lbl102
                    
                        {
                            if (v15 > 0) break block41;
                        }
                        v15 = var18_12 == var9_6 ? 0 : (var18_12 < var9_6 ? -1 : 1);
                    }
                    
                    v16 = var8_5;
lbl102:
                    // 2 sources

                    if (var2_2 >= 0L) {
                        if (v16 != null) break block42;
                    }
                    ** GOTO lbl116
                
                    {
                        if (v15 > 0) break block41;
                    }
                    v15 = var20_13 == var11_7 ? 0 : (var20_13 < var11_7 ? -1 : 1);
                }
                
                v16 = var8_5;
lbl116:
                // 2 sources

                if (v16 != null) return (boolean)v15;
                if (v15 > 0) break block41;
            
                v15 = (double)true;
                return (boolean)v15;
            }
            if (var8_5 != null) break;
        }
        return false;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block37: {
            block36: {
                block35: {
                    block34: {
                        block32: {
                            block33: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (Block)var1_1[1];
                                var2_2 = SelfFill.R ^ var2_2;
                                var5_4 = ZkmStringPool.a("r", (long)3280014888838432724L, (long)var2_2);
                                
                                v0 = this;
                                if (var5_4 != null) break block32;
                            
                                {
                                    if (v0.y.a() != BurrowWebMode.Web) break block33;
                                    if (var4_3 != Blocks.COBWEB) return false;
                                }
                                return true;
                            }
                            v0 = this;
                        }
                        
                        if (!v0.D.a().booleanValue()) break block34;
                    
                        {
                            if (var4_3 != Blocks.ENDER_CHEST) return false;
                        }
                        return true;
                    }
                    
                    v6 = var4_3;
                    v7 = Blocks.OBSIDIAN;
                    v8 = var5_4;
                    if (var2_2 > 0L) {
                        if (v8 != null) break block35;
                    }
                    ** GOTO lbl54
                
                    {
                        if (v6 == v7) return true;
                    }
                    v6 = var4_3;
                    v7 = Blocks.CRYING_OBSIDIAN;
                }
                
                v8 = var5_4;
lbl54:
                // 2 sources

                if (var2_2 > 0L) {
                    if (v8 != null) break block36;
                }
                ** GOTO lbl70
            
                {
                    if (v6 == v7) return true;
                }
                v6 = var4_3;
                v7 = Blocks.NETHERITE_BLOCK;
            }
            
            if (var2_2 < 0L) break block37;
            v8 = var5_4;
lbl70:
            // 2 sources

            if (v8 != null) break block37;
        
            {
                if (v6 == v7) return true;
            }
            v6 = var4_3;
            v7 = Blocks.ENDER_CHEST;
        }
        
        if (v6 != v7) return false;
        return true;
    
    }

    static {
        R = 7429527084052L;
        U = new HashMap(13);
        x = new SelfFill();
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

