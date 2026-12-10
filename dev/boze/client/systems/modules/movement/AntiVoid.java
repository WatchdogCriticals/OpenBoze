/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.movement;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostAnarchyMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PacketFloatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent101;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.movement.Flight;
import dev.boze.client.utils.LJRPMbCryptoHelper;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.LongState9;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AntiVoid
extends Module {
    public static final AntiVoid x;
    private final ModeOption y;
    private final ValueSetting9 z;
    private final RangeSliderOption A;
    private final ModeOption B;
    private final ValueSetting2 C;
    private final LJRPMbCryptoHelper D;
    public final ClientComponent101 E;
    public final LongState9 F;
    private final LongState16 G;
    private final LongState16 H;
    private final LongState16 I;
    private BlockPos J;
    private boolean K;
    private static final long L;
    private static final Map O;

    private GhostAnarchyMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = L ^ l) ^ 0x3D8123EDE2B9L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)189003475146905502L, (long)l) != false) {
            return GhostAnarchyMode.Ghost;
        }
    
        return (GhostAnarchyMode)this.y.a();
    }

    public AntiVoid() {
        long l = L ^ 0x18D22804DC35L;
        long l2 = l ^ 0x48F6D81D119DL;
        super("AntiVoid", "Tries to prevent you from falling into the void", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", GhostAnarchyMode.Ghost, "Anti void mode\n - Ghost: Use this on legit/pvp servers - be cautious, staff may notice you're using AntiVoid\n - Anarchy: Use this on anarchy servers (like 2b2t)\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = L ^ 0x329168634370L;
                    long l2 = l ^ 0x4FA2D5ACA915L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5294708148095886986L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)5274572281068346418L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ValueSetting9("FallDistance", 0.0f, 0.0f, 3.0f, 0.1f, "Fall distance to activate at\n0 is highly recommended in order to pearl before it's too late", () -> {
            boolean bl;
            long l = L ^ 0x4D2A518800F8L;
            long l2 = l ^ 0x2A7B6D080440L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)649091063794700540L, (long)l) == GhostAnarchyMode.Ghost;
        
            return bl;
        });
        this.A = new RangeSliderOption("AimSpeed", new double[]{2.5, 4.5}, 0.1, 10.0, 0.1, "Aim speed", () -> {
            boolean bl;
            long l = L ^ 0x2C7899A30745L;
            long l2 = l ^ 0x4B29A52303FDL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1062684245550831425L, (long)l) == GhostAnarchyMode.Ghost;
        
            return bl;
        });
        this.B = new ModeOption("Type", PacketFloatMode.Packet, "Anti void type\n - Packet: Sends invalid position packets\n - PacketFloat: \"Floats\" above bedrock using packets\n - Hover: Stops all vertical movement\n - Motion: Adds upwards motion\n - Flight: Toggles flight module", () -> {
            boolean bl;
            long l = L ^ 0x7BDF42FCA7A8L;
            long l2 = l ^ 0x1C8E7E7CA310L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5885573493454948436L, (long)l) == GhostAnarchyMode.Anarchy;
        
            return bl;
        });
        this.C = new ValueSetting2("Offset", 0, 0, 20, 1, "Activates this amount of blocks under void", () -> {
            boolean bl;
            long l = L ^ 0x457DE30AAA41L;
            long l2 = l ^ 0x222CDF8AAEF9L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6648719644827862459L, (long)l) == GhostAnarchyMode.Anarchy;
        
            return bl;
        });
        this.D = new LJRPMbCryptoHelper(this);
        this.E = new ClientComponent101();
        this.F = new LongState9(Vector3d::new);
        this.G = new LongState16();
        this.H = new LongState16();
        this.I = new LongState16();
        this.J = null;
        this.K = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = false;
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
        block51: {
            block50: {
                block49: {
                    var2_2 = AntiVoid.L ^ 40073761743244L;
                    var4_3 = var2_2 ^ 73819126850868L;
                    var6_4 = ZkmStringPool.a("r", (long)7748025211775681654L, (long)var2_2);
                    
                    v0 = new Object[1];
                    v0[0] = var4_3;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v0, (long)7527311279149576584L, (long)var2_2) != GhostAnarchyMode.Ghost) return;
                
                    {
                        cfr_temp_0 = AntiVoid.l.player.fallDistance - (double)this.z.a(new Object[0]).floatValue();
                        if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) < 0) return;
                    }
                    
                    
                    if (this.K != false) return;
                
                    v5 = AntiVoid.l.level.noCollision(AntiVoid.l.player.getBoundingBox().setMinY((double)AntiVoid.l.level.getMinY()));
                
                    
                    
                    if (v5 == false) return;
                
                
                    {
                        v10 = AntiVoid.l.player.isCreative();
                    }
                    
                    if (v10 != false) return;
                    v11 = AntiVoid.l.player;
                
                    var7_5 = v11.getMainHandItem();
                    
                    v13 = var7_5;
                
                    {
                        if (v13.isEmpty()) break block49;
                        if (var7_5.getItem() == Items.ENDER_PEARL) break block50;
                    }
                }
                var7_5 = AntiVoid.l.player.getOffhandItem();
            }
            
            v18 = var7_5.isEmpty();
        
            {
                if (v18) break block51;
                if (var7_5.getItem() == Items.ENDER_PEARL) return;
            }
        }
        var8_6 = 0;
        while (var8_6 < 9) {
            
            v22 = AntiVoid.l;
        
            {
                if (v22.player.getInventory().getItem(var8_6).getItem() != Items.ENDER_PEARL) ** GOTO lbl97
            }
            
            ((KeyBindingAccessor)AntiVoid.l.options.keyHotbarSlots[var8_6]).setClickCount(1);
            return;
lbl97:
            // 1 sources

            ++var8_6;
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(ModuleState4 moduleState4) {
        CallSite callSite;
        CallSite callSite2;
        ClientComponent11 clientComponent11;
        long l;
        long l2;
        long l3;
        block72: {
            ItemStack itemStack;
            CallSite callSite3;
            long l4;
            long l5;
            block71: {
                ItemStack itemStack2;
                block70: {
                    ItemStack itemStack3;
                    block68: {
                        block69: {
                            int n;
                            block67: {
                                block66: {
                                    block65: {
                                        block64: {
                                            AntiVoid antiVoid;
                                            long l6;
                                            block63: {
                                                boolean bl;
                                                long l7;
                                                block62: {
                                                    long l8 = l5 = L ^ 0x30A9DA57A281L;
                                                    long l9 = l8 ^ 0x4B07787B62FDL;
                                                    l3 = l8 ^ 0x66CC90C50F1EL;
                                                    l4 = l8 ^ 0x839CBC29D82L;
                                                    l2 = l8 ^ 0x369E45D219BEL;
                                                    l = l8 ^ 0x460FE034AB22L;
                                                    l7 = l8 ^ 0x57F8E6D7A639L;
                                                    l6 = l8 ^ 0x89AEB6AF880L;
                                                    callSite3 = ZkmStringPool.a("r", (long)-6301776975414704261L, (long)l5);
                                                    
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l9;
                                                    bl = ClientComponent80.a(objectArray);
                                                    if (callSite3 == null) break block62;
                                                
                                                    {
                                                        if (!bl) return;
                                                    }
                                                    bl = moduleState4.a(new Object[0]);
                                                }
                                                
                                                if (bl) return;
                                            
                                                {
                                                    antiVoid = this;
                                                    if (callSite3 == null) break block63;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l7;
                                                    if (ZkmStringPool.a("\u00fd", (Object)antiVoid, (Object)objectArray, (long)-6090145008805825915L, (long)l5) != GhostAnarchyMode.Ghost) return;
                                                }
                                                antiVoid = this;
                                            }
                                            
                                            n = antiVoid.K;
                                            if (callSite3 == null) break block64;
                                        
                                            {
                                                if (n != 0) return;
                                            }
                                            Object[] objectArray = new Object[2];
                                            objectArray[1] = 300.0;
                                            objectArray[0] = l6;
                                            n = this.I.a(objectArray) ? 1 : 0;
                                        }
                                        
                                        if (callSite3 == null) break block65;
                                    
                                        {
                                            if (n == 0) return;
                                        }
                                        n = AntiVoid.l.player.isCreative();
                                    }
                                    
                                    if (callSite3 == null) break block66;
                                    if (n != 0) {
                                        return;
                                    }
                                
                                    double d = AntiVoid.l.player.fallDistance - (double)this.z.a(new Object[0]).floatValue();
                                    n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                }
                                
                                if (callSite3 == null) break block67;
                            
                                {
                                    if (n < 0) return;
                                    n = AntiVoid.l.level.noCollision(AntiVoid.l.player.getBoundingBox().setMinY((double)AntiVoid.l.level.getMinY())) ? 1 : 0;
                                }
                            }
                            if (n == 0) return;
                            itemStack2 = AntiVoid.l.player.getMainHandItem();
                            
                            itemStack3 = itemStack2;
                            if (callSite3 == null) break block68;
                        
                            {
                                if (itemStack3.isEmpty()) break block69;
                                if (itemStack2.getItem() == Items.ENDER_PEARL) break block70;
                            }
                        }
                        itemStack3 = AntiVoid.l.player.getOffhandItem();
                    }
                    itemStack2 = itemStack3;
                }
                itemStack = itemStack2;
                
                if (callSite3 == null) break block71;
            
                {
                    if (itemStack.isEmpty()) return;
                }
                itemStack = itemStack2;
            }
            
            if (itemStack.getItem() != Items.ENDER_PEARL) {
                return;
            }
        
            clientComponent11 = new ClientComponent11((Entity)AntiVoid.l.player);
            
            if (clientComponent11 == null) {
                return;
            }
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6171967424563342125L, (long)l5);
            
            callSite = callSite2;
            if (callSite3 == null) break block72;
            if (callSite == null) {
                return;
            }
        
            callSite = AntiVoid.l.player.getEyePosition();
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = AntiVoid.l.player.getEyePosition().add((Vec3)callSite2);
        objectArray[0] = callSite;
        ClientComponent11 clientComponent112 = VectorHelper.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = this.A.a();
        objectArray2[1] = l3;
        objectArray2[0] = clientComponent112;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        ClientComponent11 clientComponent113 = clientComponent11.e(objectArray2).b(objectArray3);
        ClientComponent11 clientComponent114 = clientComponent113.h(new Object[]{clientComponent11});
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = clientComponent114;
        objectArray4[0] = l;
        Pair[] pairArray = ClientComponent11.a(objectArray4);
        moduleState4.d += ((Double)pairArray[0].getFirst()).doubleValue();
        moduleState4.e += ((Double)pairArray[0].getSecond()).doubleValue();
        moduleState4.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 var1_1) {
        block109: {
            block108: {
                block107: {
                    block106: {
                        block105: {
                            block104: {
                                block103: {
                                    block102: {
                                        v0 = var2_2 = AntiVoid.L ^ 37346608092107L;
                                        var4_3 = v0 ^ 98544388299083L;
                                        var6_4 = v0 ^ 12739242890436L;
                                        var8_5 = v0 ^ 77680184596339L;
                                        var10_6 = v0 ^ 32069297698032L;
                                        var12_7 = v0 ^ 28331188832714L;
                                        var14_8 = v0 ^ 123307045881936L;
                                        var16_9 = ZkmStringPool.a("r", (long)1855912285838734897L, (long)var2_2);
                                        
                                        v1 = this;
                                    
                                        {
                                            if (!v1.K) break block102;
                                            v6 = this;
                                        }
                                        v7 = new Object[2];
                                        v7[1] = 5000.0;
                                        v7[0] = var12_7;
                                        if (v6.H.a(v7)) {
                                            this.K = false;
                                        }
                                    }
                                    
                                    v8 = new Object[1];
                                    v8[0] = var8_5;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)1887399940902749135L, (long)var2_2) != GhostAnarchyMode.Ghost) return;
                                
                                    {
                                        v12 = new Object[2];
                                        v12[1] = var4_3;
                                        v12[0] = SequentialVanillaMode.Vanilla;
                                        if (var1_1.a(v12) != false) return;
                                    }
                                    
                                    
                                    if (this.K != false) return;
                                
                                    v14 = new Object[2];
                                    v14[1] = 300.0;
                                    v14[0] = var12_7;
                                    v15 = this.I.a(v14);
                                
                                    
                                    
                                    if (v15 == false) return;
                                
                                    v18 = AntiVoid.l.player.isCreative();
                                
                                    
                                    if (v18) {
                                        return;
                                    }
                                
                                    
                                    
                                    if (!(AntiVoid.l.player.fallDistance >= (double)this.z.a(new Object[0]).floatValue())) ** GOTO lbl-1000
                                
                                
                                    {
                                        v24 = AntiVoid.l.level.noCollision(AntiVoid.l.player.getBoundingBox().setMinY((double)AntiVoid.l.level.getMinY()));
                                    }
                                    if (!v24) ** GOTO lbl-1000
                                    v25 = new Object[1];
                                    v25[0] = var6_4;
                                    ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v25, (long)2009483967070406693L, (long)var2_2);
                                    var17_10 = AntiVoid.l.player.getMainHandItem();
                                    
                                    v26 = var17_10;
                                
                                    {
                                        if (v26.isEmpty()) break block103;
                                        if (var17_10.getItem() == Items.ENDER_PEARL) break block104;
                                    }
                                }
                                var17_10 = AntiVoid.l.player.getOffhandItem();
                            }
                            
                            
                            if (var17_10.isEmpty() != false) return;
                        
                            v32 = var17_10;
                        
                            
                            if (v32.getItem() != Items.ENDER_PEARL) {
                                return;
                            }
                        
                            
                            v35 = this;
                        
                            {
                                v38 = new Object[5];
                                v38[4] = 0.0;
                                v38[3] = 0.0;
                                v38[2] = var17_10;
                                v38[1] = var10_6;
                                v38[0] = AntiVoid.l.player;
                                if (v35.E.a(v38)) break block105;
                                return;
                            }
                        }
                        v39 = new Object[1];
                        v39[0] = var14_8;
                        ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v39, (long)1809017824239000384L, (long)var2_2);
                        
                        v40 = this.D.d;
                    
                        {
                            if (v40 != null) break block106;
                            if (this.D.e == null) ** GOTO lbl218
                        }
                    }
                    
                    if (this.D.d == null) break block107;
                
                    {
                        if (this.D.d.getDirection() == Direction.UP) break block107;
                        return;
                    }
                }
                v49 = new Object[2];
                v49[1] = Math.random() * 100.0;
                v49[0] = var12_7;
                if (!this.G.a(v49)) break block109;
                var18_12 = AntiVoid.l.options.keyUse;
                
                v50 = (KeyBindingAccessor)var18_12;
            
                {
                    if (v50.getClickCount() != 0) break block108;
                }
                ((KeyBindingAccessor)var18_12).setClickCount(1);
                var1_1.a(new Object[0]);
                this.K = true;
                this.H.a(new Object[0]);
            }
            
            break block109;
lbl218:
            // 1 sources

            v53 = this;
        
            v53.G.a(new Object[0]);
        }
        
        return;
    
lbl-1000:
        // 2 sources

        {
            v57 = AntiVoid.l.player.onGround();
        }
        
        if (v57 == false) return;
        v58 = AntiVoid.l.player;
    
        var17_11 = BlockPos.containing((Position)v58.position()).below();
        
        if (AntiVoid.l.level.getBlockState(var17_11).isAir() != false) return;
        this.J = var17_11;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block6: {
            block5: {
                long l = L ^ 0x675CE2F4665AL;
                CallSite callSite = ZkmStringPool.a("r", (long)7804950152175158176L, (long)l);
                
                if (callSite == null) break block5;
            
                {
                    if (!(moduleState10.c instanceof ClientboundPlayerPositionPacket)) break block6;
                }
                this.K = false;
            }
            this.I.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=200)
    public void a(ModuleState17 moduleState17) {
        block35: {
            long l;
            block34: {
                long l2;
                block33: {
                    block32: {
                        long l3 = l = L ^ 0x169A5F37337AL;
                        l2 = l3 ^ 0x3D68E69F3D34L;
                        long l4 = l3 ^ 0x71CB63B737C2L;
                        CallSite callSite = ZkmStringPool.a("r", (long)4139002710366836352L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4215460863456453502L, (long)l) != GhostAnarchyMode.Anarchy) {
                            return;
                        }
                    
                        int n = AntiVoid.l.level.getMinY() - this.C.a(new Object[0]);
                        
                        if (!(AntiVoid.l.player.position().y + moduleState17.e.y <= (double)n)) return;
                    
                        {
                            if (this.B.a() != PacketFloatMode.Packet) break block32;
                        }
                        AntiVoid.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(AntiVoid.l.player.getX(), 999.0, AntiVoid.l.player.getZ(), true, AntiVoid.l.player.horizontalCollision));
                        AntiVoid.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(AntiVoid.l.player.getX(), 999.0, AntiVoid.l.player.getZ(), false, AntiVoid.l.player.horizontalCollision));
                        AntiVoid.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(Math.random() * 5.8E7 - 2.9E7, 999.0, Math.random() * 5.8E7 - 2.9E7, true, AntiVoid.l.player.horizontalCollision));
                        AntiVoid.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(Math.random() * 5.8E7 - 2.9E7, 999.0, Math.random() * 5.8E7 - 2.9E7, false, AntiVoid.l.player.horizontalCollision));
                        return;
                    }
                    
                    
                    if (this.B.a() != PacketFloatMode.Motion) break block33;
                
                    moduleState17.e = new Vec3(moduleState17.e.x, 0.4, moduleState17.e.z);
                    moduleState17.f = true;
                    return;
                
                }
                
                
                if (this.B.a() != PacketFloatMode.Flight) break block34;
            
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = true;
                ZkmStringPool.a("\u00fd", (Object)Flight.x, (Object)objectArray, (long)4219896269985482996L, (long)l);
                return;
            
            }
            
            
            if (this.B.a() != PacketFloatMode.Hover) break block35;
        
            moduleState17.e = new Vec3(moduleState17.e.x, 0.0, moduleState17.e.z);
            moduleState17.f = true;
            return;
        
        }
        if (this.B.a() != PacketFloatMode.PacketFloat) return;
        int n = 0;
        while (n < 20) {
            AntiVoid.l.player.connection.send((Packet)new ServerboundMovePlayerPacket.Pos(AntiVoid.l.player.getX(), AntiVoid.l.player.getY(), AntiVoid.l.player.getZ(), false, AntiVoid.l.player.horizontalCollision));
            ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Vec3 a(Object[] objectArray) {
        float f;
        float f2;
        long l;
        block8: {
            Vec3 vec3;
            block9: {
                l = (Long)objectArray[0];
                long l2 = (l = L ^ l) ^ 0x4E7E33E4EAB7L;
                CallSite callSite = ZkmStringPool.a("r", (long)4138166908321748637L, (long)l);
                
                if (this.J == null) {
                    return null;
                }
            
                double d = 1.5;
                double d2 = 0.03;
                vec3 = new Vec3((double)this.J.getX() + 0.5, (double)(this.J.getY() + 1), (double)this.J.getZ() + 0.5);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = d2;
                objectArray2[2] = l2;
                objectArray2[1] = d;
                objectArray2[0] = vec3;
                f2 = (float)(-Math.toDegrees((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4184808557795905124L, (long)l)));
                
                f = f2;
                if (callSite == null) break block8;
            
                if (!Float.isNaN(f)) break block9;
                return null;
            }
            f = (float)Math.toDegrees(Math.atan2(vec3.z() - AntiVoid.l.player.getZ(), vec3.x() - AntiVoid.l.player.getX())) - 90.0f;
        }
        float f3 = f;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = Float.valueOf(f3);
        objectArray3[0] = Float.valueOf(f2);
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4129952188295357905L, (long)l);
    }

    private float a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        double d2 = (Double)objectArray[3];
        l = L ^ l;
        double d3 = vec3.y() - (AntiVoid.l.player.getY() + (double)AntiVoid.l.player.getEyeHeight(AntiVoid.l.player.getPose()));
        double d4 = vec3.x() - AntiVoid.l.player.getX();
        double d5 = vec3.z() - AntiVoid.l.player.getZ();
        double d6 = Math.sqrt(d4 * d4 + d5 * d5);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = d3;
        objectArray2[2] = d6;
        objectArray2[1] = d2;
        objectArray2[0] = d;
        return (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2538765102171888677L, (long)l);
    }

    private float b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        double d4 = (Double)objectArray[3];
        double d5 = d2 * (d3 * d3);
        d4 = 2.0 * d4 * (d * d);
        d4 = d2 * (d5 + d4);
        d4 = Math.sqrt(d * d * d * d - d4);
        d = d * d - d4;
        d4 = Math.atan2(d * d + d4, d2 * d3);
        d = Math.atan2(d, d2 * d3);
        return (float)Math.min(d4, d);
    }

    private Vec3 b(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = f * ((float)Math.PI / 180);
        float f4 = -f2 * ((float)Math.PI / 180);
        float f5 = Mth.cos((double)f4);
        float f6 = Mth.sin((double)f4);
        float f7 = Mth.cos((double)f3);
        float f8 = Mth.sin((double)f3);
        return new Vec3((double)(f6 * f7), (double)(-f8), (double)(f5 * f7));
    }

    static {
        L = 43858639588452L;
        O = new HashMap(13);
        x = new AntiVoid();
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

