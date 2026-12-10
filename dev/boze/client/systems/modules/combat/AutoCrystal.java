/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.TickSpawnMode;
import dev.boze.client.gui.components.ClientComponent39;
import dev.boze.client.gui.components.ClientComponent47;
import dev.boze.client.gui.components.ClientComponent49;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent50;
import dev.boze.client.gui.components.ClientComponent51;
import dev.boze.client.gui.components.ClientComponent52;
import dev.boze.client.gui.components.ClientComponent53;
import dev.boze.client.gui.components.ClientComponent54;
import dev.boze.client.gui.components.ClientComponent56;
import dev.boze.client.gui.components.ClientComponent58;
import dev.boze.client.gui.components.ClientComponent59;
import dev.boze.client.gui.components.ClientComponent60;
import dev.boze.client.gui.components.ClientComponent61;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.gui.components.SlotComponent2;
import dev.boze.client.gui.components.TargetComponent1;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.utils.FOVKeybindHelper;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoCrystal
extends Module
implements ClientAccessor9 {
    public static final AutoCrystal x;
    private final FOVKeybindHelper y;
    public static boolean z;
    public static boolean A;
    public final ClientComponent60 B;
    public final ClientComponent47 C;
    public final ClientComponent62 D;
    public final TargetComponent1 E;
    public final ClientComponent52 F;
    public final ClientComponent58 G;
    public final ClientComponent49 H;
    public final ToggleOption I;
    public final ValueSetting4 J;
    public final ToggleOption K;
    public final ToggleOption L;
    public final ValueSetting2 M;
    public final ToggleOption N;
    public final ToggleOption O;
    public final ToggleOption P;
    public final ToggleOption Q;
    public final ValueSetting2 R;
    public final ValueSetting9 S;
    public final ValueSetting9 T;
    public final ValueSetting9 U;
    public final ToggleOption V;
    public final ValueSetting9 W;
    public final ValueSetting9 X;
    public final ValueSetting9 Y;
    public final ClientComponent56 Z;
    public boolean aa;
    public final ClientComponent53 ab;
    public final ClientComponent51 ac;
    public final ClientComponent50 ad;
    public ClientComponent54 ae;
    public final ClientComponent59 af;
    private ClientComponent61 ag;
    public final ClientComponent39 ah;
    private static final long bb;
    private static final Map fb;

    @Override
    public ModuleComponent1 a(Object[] objectArray) {
        return this.y;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = bb ^ l;
            
            if (!z) return;
        
            if (AutoCrystal.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.a>" + AutoCrystal.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        ClientComponent60 clientComponent60;
        Object object;
        long l;
        block18: {
            ClientComponent60 clientComponent602;
            CallSite callSite;
            long l2;
            block17: {
                l = (Long)objectArray[0];
                l2 = l ^ 0x460BEEF122CEL;
                callSite = ZkmStringPool.a("r", (long)-5960040786601589248L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                if (callSite != false) break block17;
            
                {
                    if (object == false) return false;
                }
                object = this.B.b.a();
            }
            
            if (callSite != false) break block18;
        
            {
                if (object == false) return false;
                clientComponent602 = this.B;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = clientComponent602.d.a(objectArray2);
        }
        
        if (object == false) return false;
        clientComponent60 = this.B;
    
        
        if (clientComponent60.r == null) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        ClientComponent60 clientComponent60;
        CallSite callSite;
        long l;
        block24: {
            Object object;
            block23: {
                ClientComponent60 clientComponent602;
                long l2;
                block22: {
                    l = (Long)objectArray[0];
                    l2 = l ^ 0x4905FFD882D5L;
                    callSite = ZkmStringPool.a("r", (long)960007196126242331L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                    if (callSite != false) break block22;
                
                    {
                        if (object == false) return false;
                    }
                    object = this.B.b.a();
                }
                
                if (callSite != false) break block23;
            
                {
                    if (object == false) return false;
                    clientComponent602 = this.B;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = clientComponent602.d.a(objectArray2);
            }
            
            if (object == false) return false;
            clientComponent60 = this.B;
        
            
            if (callSite != false) break block24;
        
            {
                if (clientComponent60.r == null) return false;
            }
            clientComponent60 = this.B;
        }
        
        boolean bl = clientComponent60.c.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    public AutoCrystal() {
        long l;
        long l2 = l = bb ^ 0x5D42518FBDEFL;
        long l3 = l2 ^ 0x3234A095BAADL;
        long l4 = l2 ^ 0x56322EE8AF2AL;
        long l5 = l2 ^ 0x2D36B0A64C3AL;
        long l6 = l2 ^ 0x1619B992653AL;
        long l7 = l2 ^ 0x1DB2D6DE7E31L;
        int n = (int)(l7 >>> 32);
        int n2 = (int)(l7 << 32 >>> 48);
        int n3 = (int)(l7 << 48 >>> 48);
        long l8 = l2 ^ 0x3F78FFD6A27AL;
        long l9 = l2 ^ 0x4DBC460F99F8L;
        long l10 = l2 ^ 0x87C5656233BL;
        long l11 = l2 ^ 0x69FBCA0CBCD7L;
        int n4 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        long l13 = l2 ^ 0x369D47706FEL;
        int n5 = (int)(l13 >>> 32);
        int n6 = (int)(l13 << 32 >>> 48);
        int n7 = (int)(l13 << 48 >>> 48);
        long l14 = l2 ^ 0x67D905009C0L;
        long l15 = l14 >>> 32;
        int n8 = (int)(l14 << 32 >>> 32);
        long l16 = l2 ^ 0x69A511CE2863L;
        long l17 = l2 ^ 0x17D0279E0448L;
        long l18 = l2 ^ 0x7D3DDDE5796AL;
        long l19 = l2 ^ 0x560F051B7867L;
        int n9 = (int)(l19 >>> 32);
        int n10 = (int)(l19 << 32 >>> 48);
        int n11 = (int)(l19 << 48 >>> 48);
        super("AutoCrystal", "Automatically places and breaks crystals to attack enemies\nGhost mode is experimental, please report any issues to the developers\nAdvanced settings are pre-configured to optimal options, only change if expert\n", HudGraphMode.Combat, l18);
        this.y = new FOVKeybindHelper(this, (byte)n4, l12);
        this.B = new ClientComponent60(this, l5);
        this.C = new ClientComponent47(l4, this);
        this.D = new ClientComponent62(this, l10);
        this.E = new TargetComponent1();
        this.F = new ClientComponent52(this, n5, (short)n6, n7);
        this.G = new ClientComponent58(l17, this);
        this.H = new ClientComponent49(this, l16);
        this.I = new ToggleOption("ProMode", false, "Show advanced options", () -> false);
        this.J = new ValueSetting4("Advanced", "Advanced options\nDon't touch them unless you know what you're doing\n.set autocrystal promode false to hide\n", this.I::a);
        this.K = new ToggleOption("DelaySync", false, l8, "Sync delays to server TPS", (OptionBase)this.J);
        this.L = new ToggleOption("PlaceSync", true, l8, "Sync placements to once a cycle\nFor context; cycle = targeting calculation to damage applied time\nImproves performance and consistency\n", (OptionBase)this.J);
        this.M = new ValueSetting2(n9, (short)n10, "EnemyHitTicks", 0, (char)n11, 0, 20, 0, "Amount of ticks to assume the enemy hit their (new) crystal for\nWhen a crystal spawns, even if you don't hit it, it will be considered dead\n", this.J);
        this.N = new ToggleOption("DontBreak", false, l8, "Don't break crystals", (OptionBase)this.J);
        this.O = new ToggleOption("DontPlace", false, l8, "Don't place crystals", (OptionBase)this.J);
        this.P = new ToggleOption("Protocol", false, l8, "1.12 Placement", (OptionBase)this.J);
        this.Q = new ToggleOption("DamageSync", false, l8, "Sync damage calculations to server damage ticks", (OptionBase)this.J);
        this.R = new ValueSetting2(n9, (short)n10, "ExtraLimit", 0, (char)n11, 0, 3, 1, "Additional attack limit", this.J);
        this.S = new ValueSetting9("TicksExisted", 0.0f, 0.0f, 25.0f, n, 0.1f, "Min ticks to wait after a crystal's spawn before attacking it", (short)n2, this.J, n3);
        this.T = new ValueSetting9("TargetRange", 8.0f, 4.0f, 16.0f, n, 0.5f, "Range from which to select targets", (short)n2, this.J, n3);
        this.U = new ValueSetting9("CrystalRange", 6.0f, 1.0f, 16.0f, n, 0.5f, "Max range from target to place crystals\nTechnical detail: union, not intersection with target range", (short)n2, this.J, n3);
        this.V = new ToggleOption("AutoMinDmg", false, l8, "Automatically choose min damage", (OptionBase)this.J);
        this.W = new ValueSetting9("HoleMinDmg", 1.2f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for players in holes", this.V::a, l6, this.J);
        this.X = new ValueSetting9("StillMinDmg", 6.3f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for still players", this.V::a, l6, this.J);
        this.Y = new ValueSetting9("MovingMinDmg", 7.0f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for moving players", this.V::a, l6, this.J);
        this.Z = new ClientComponent56(l3, this);
        this.aa = false;
        this.ab = new ClientComponent53(this);
        this.ac = new ClientComponent51(this);
        this.ad = new ClientComponent50(this, l9);
        this.ae = new ClientComponent54();
        this.af = new ClientComponent59(this);
        this.ag = new ClientComponent61(this);
        this.ah = new ClientComponent39(l15, n8, this);
        Bootstrap.d.subscribe(this.B);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.B.o}}, (long)-4846556819335921315L, (long)l);
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x1A6011C5E0FL;
        long l4 = l2 ^ 0x7756AC0C3FCCL;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this.y, (Object)objectArray2, (long)-492849481452942200L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (int)((char)n3);
        objectArray3[1] = (int)((short)n2);
        objectArray3[0] = n;
        ZkmStringPool.a("\u00fd", (Object)this.ah, (Object)objectArray3, (long)-556173862413461437L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this.B, (Object)new Object[0], (long)-445752768391799856L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-323365758055885068L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-482056689267899803L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block12: {
            long l;
            block13: {
                block14: {
                    long l2 = l = bb ^ 0x2339FBA104C9L;
                    long l3 = l2 ^ 0x28CC25FECD98L;
                    long l4 = l2 ^ 0x53A5F217B1E2L;
                    long l5 = l2 ^ 0x48243AD9CCC8L;
                    long l6 = l2 ^ 0x634847944258L;
                    long l7 = l2 ^ 0x6EF869312ABEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)554124443487595769L, (long)l);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this.y, (Object)objectArray, (long)316383519198319520L, (long)l);
                    CallSite callSite2 = callSite;
                    
                    ZkmStringPool.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)420358169332885666L, (long)l);
                    if (callSite2 != false) break block12;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l3;
                        if (!ClientComponent80.a(objectArray2)) break block13;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        if (!PacketComponent2.c(objectArray3)) break block14;
                    }
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l4;
                    if (PacketComponent2.a(objectArray4) == this) {
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l7;
                        objectArray5[0] = this;
                        PacketComponent2.i(objectArray5);
                    }
                }
                ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)new Object[0], (long)341460580305882462L, (long)l);
            }
            ZkmStringPool.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)511482877290937395L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        AutoCrystal autoCrystal;
        long l;
        long l2;
        block5: {
            block6: {
                long l3 = l2 = bb ^ 0x19F60BDB4D0EL;
                long l4 = l3 ^ 0x2282CA06E8BEL;
                l = l3 ^ 0x6894B607E3CDL;
                CallSite callSite = ZkmStringPool.a("r", (long)5647663068215380022L, (long)l2);
                
                autoCrystal = this;
                if (callSite == false) break block5;
            
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                if (!autoCrystal.y.a(objectArray)) break block6;
                return;
            }
            autoCrystal = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = renderHelper;
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)autoCrystal.af, (Object)objectArray, (long)5654346720320672422L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        long l2;
        block27: {
            Entity entity;
            long l3;
            Entity entity2;
            block26: {
                Object object;
                CallSite callSite;
                long l4;
                block25: {
                    block24: {
                        long l5;
                        block23: {
                            entity2 = (Entity)objectArray[0];
                            l2 = (Long)objectArray[1];
                            long l6 = l2 = bb ^ l2;
                            l4 = l6 ^ 0x76F94302771EL;
                            l5 = l6 ^ 0x4D1AEA7C3BF8L;
                            l3 = l6 ^ 0x283F35E34CA3L;
                            callSite = ZkmStringPool.a("r", (long)-7119645202008967560L, (long)l2);
                            
                            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7089012212339264509L, (long)l2);
                            if (callSite != false) break block23;
                        
                            {
                                if (object == false) return;
                            }
                            object = this.F.f.a();
                        }
                        
                        if (callSite != false) break block24;
                    
                        {
                            if (object != false) return;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        object = this.y.a(objectArray2);
                    }
                    
                    if (callSite != false) break block25;
                    if (object != false) {
                        return;
                    }
                
                    object = SlotComponent2.a;
                }
                
                if (object != false) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = "AC.onAddEntity";
                    objectArray3[0] = l4;
                    SlotComponent2.b(objectArray3);
                }
            
                l = System.nanoTime();
                
                entity = entity2;
                if (callSite != false) break block26;
            
                {
                    if (!(entity instanceof EndCrystal)) break block27;
                }
                entity = entity2;
            }
            BlockPos blockPos = BlockPos.containing((Position)entity.position()).below();
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = l3;
            objectArray4[2] = entity2.getId();
            objectArray4[1] = entity2.position();
            objectArray4[0] = blockPos;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7167012769025910509L, (long)l2);
        }
        long l7 = System.nanoTime();
        
        if (!A) return;
        System.out.println("[AutoCrystal.Time] (A) " + (float)(l7 - l) / 1000000.0f + " ms");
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
        boolean bl;
        Packet packet;
        long l;
        long l2;
        block27: {
            block28: {
                boolean bl2;
                ClientboundAddEntityPacket clientboundAddEntityPacket;
                long l3 = l2 = bb ^ 0x3229E66F89E4L;
                long l4 = l3 ^ 0x32BE8ECC60B2L;
                long l5 = l3 ^ 0x95D27B22C54L;
                l = l3 ^ 0x5A552948580L;
                long l6 = l3 ^ 0x6C78F82D5B0FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8458406412068920876L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (this.y.a(objectArray)) {
                    return;
                }
            
                packet = moduleState10.c;
                
                bl = packet instanceof ClientboundAddEntityPacket;
                if (callSite != false) break block27;
                if (!bl) break block28;
            
                ClientboundAddEntityPacket clientboundAddEntityPacket2 = (ClientboundAddEntityPacket)packet;
                
                clientboundAddEntityPacket = clientboundAddEntityPacket2;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket, (long)-8365385673211712305L, (long)l2) != EntityTypes.END_CRYSTAL) break block28;
                    bl2 = this.F.f.a();
                }
                if (bl2) {
                    if (SlotComponent2.a) {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "AC.onAddEntityPacket";
                        objectArray[0] = l4;
                        SlotComponent2.b(objectArray);
                    }
                    long l7 = System.nanoTime();
                    Vec3 vec3 = new Vec3((double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)-8634672341033937308L, (long)l2), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)-8378527465095109918L, (long)l2), (double)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)-8378908392525436035L, (long)l2));
                    BlockPos blockPos = BlockPos.containing((Position)vec3).below();
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l6;
                    objectArray[2] = (int)ZkmStringPool.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)-8450369605921596344L, (long)l2);
                    objectArray[1] = vec3;
                    objectArray[0] = blockPos;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8420073668535939393L, (long)l2);
                    long l8 = System.nanoTime();
                    
                    if (!A) return;
                    System.out.println("[AutoCrystal.Time] (B) " + (float)(l8 - l7) / 1000000.0f + " ms");
                    return;
                
                }
            }
            packet = moduleState10.c;
            
            bl = packet instanceof ClientboundExplodePacket;
        
        }
        if (!bl) return;
        ClientboundExplodePacket clientboundExplodePacket = (ClientboundExplodePacket)packet;
        long l9 = System.nanoTime();
        BlockPos blockPos = BlockPos.containing((Position)ZkmStringPool.a("\u00fd", (Object)clientboundExplodePacket, (long)-8628898966688372593L, (long)l2));
        Object[] objectArray = new Object[2];
        objectArray[1] = blockPos;
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this.ah, (Object)objectArray, (long)-8537577399269798388L, (long)l2);
        long l10 = System.nanoTime();
        
        if (!A) return;
        System.out.println("[AutoCrystal.Time] (C) " + (float)(l10 - l9) / 1000000.0f + " ms");
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        long l2;
        block8: {
            BlockPos blockPos;
            ClientComponent39 clientComponent39;
            long l3;
            long l4;
            int n;
            Vec3 vec3;
            BlockPos blockPos2;
            block7: {
                blockPos2 = (BlockPos)objectArray[0];
                vec3 = (Vec3)objectArray[1];
                n = (Integer)objectArray[2];
                l2 = (Long)objectArray[3];
                long l5 = l2 = bb ^ l2;
                l4 = l5 ^ 0x36A0FBA06145L;
                l3 = l5 ^ 0x7E86FB61D6CFL;
                l = System.nanoTime();
                CallSite callSite = ZkmStringPool.a("r", (long)-3108732861440409710L, (long)l2);
                
                clientComponent39 = this.ah;
                blockPos = blockPos2;
                if (callSite != false) break block7;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientComponent39, (Object)new Object[]{blockPos}, (long)-2890038785204183612L, (long)l2) == false) break block8;
                }
                clientComponent39 = this.ah;
                blockPos = blockPos2;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockPos;
            objectArray2[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)clientComponent39, (Object)objectArray2, (long)-3015458640759352712L, (long)l2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l4;
            objectArray3[2] = n;
            objectArray3[1] = vec3;
            objectArray3[0] = blockPos2;
            ZkmStringPool.a("\u00fd", (Object)this.ag, (Object)objectArray3, (long)-3134394464935194833L, (long)l2);
        }
        long l6 = System.nanoTime();
        
        if (l2 < 0L) return;
        if (!A) return;
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.c>" + (float)(l6 - l) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.c>");
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(BooleanState2 booleanState2) {
        block6: {
            FOVKeybindHelper fOVKeybindHelper;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x4B73524EDEA3L;
                long l4 = l3 ^ 0x700793937B13L;
                l = l3 ^ 0x4EA7BE268EDFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2464079061756437605L, (long)l2);
                
                fOVKeybindHelper = this.y;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (!fOVKeybindHelper.a(objectArray)) break block6;
                }
                fOVKeybindHelper = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = booleanState2;
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)fOVKeybindHelper, (Object)objectArray, (long)-2550120238936054118L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        long l;
        long l2;
        long l3;
        block60: {
            long l4;
            block61: {
                String string;
                CallSite callSite;
                long l5;
                long l6;
                long l7;
                block58: {
                    block59: {
                        block57: {
                            long l8;
                            block55: {
                                long l9;
                                block56: {
                                    Object object2;
                                    long l10;
                                    block52: {
                                        long l11;
                                        block53: {
                                            String string2;
                                            int n;
                                            block62: {
                                                block54: {
                                                    Module module;
                                                    block51: {
                                                        long l12 = l3 = bb ^ 0xE8CAE4F0596L;
                                                        l9 = l12 ^ 0x6632E217D74CL;
                                                        long l13 = l12 ^ 0x35F86F92A026L;
                                                        l7 = l12 ^ 0x7E10A7F9B0BDL;
                                                        l6 = l12 ^ 0x3DEC3BC089B4L;
                                                        l10 = l12 ^ 0x7AA4EBE4EF0EL;
                                                        l5 = l12 ^ 0x70F3F03A73E6L;
                                                        l4 = l12 ^ 0x1FB57FC0F275L;
                                                        l11 = l12 ^ 0x666C887D4181L;
                                                        l8 = l12 ^ 0x2734089DD50AL;
                                                        callSite = ZkmStringPool.a("r", (long)499768216434666918L, (long)l3);
                                                        
                                                        Object[] objectArray = new Object[1];
                                                        objectArray[0] = l13;
                                                        object2 = this.y.a(objectArray);
                                                        if (callSite != false) break block51;
                                                        if (object2) {
                                                            return;
                                                        }
                                                    
                                                        object2 = PacketComponent2.b;
                                                    }
                                                    
                                                    if (callSite != false) break block52;
                                                
                                                    {
                                                        if (!object2) break block53;
                                                        if (AutoCrystal.l.player == null) break block53;
                                                    }
                                                    
                                                    n = AutoCrystal.l.player.tickCount;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l7;
                                                    module = PacketComponent2.a(objectArray);
                                                
                                                    {
                                                        if (module == null) break block54;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l7;
                                                    string2 = PacketComponent2.a((Object[])objectArray).c;
                                                    break block62;
                                                }
                                                string2 = "null";
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l5;
                                            int n2 = PacketComponent2.c(new Object[0]);
                                            int n3 = PacketComponent2.b(objectArray);
                                            String string3 = string2;
                                            int n4 = n;
                                            Object[] objectArray2 = new Object[2];
                                            objectArray2[1] = "AC.onRotate START @" + n4 + " swappedMod=" + string3 + " swappedSlot=" + n3 + " stackDepth=" + n2;
                                            objectArray2[0] = l6;
                                            PacketComponent2.b(objectArray2);
                                        }
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = l11;
                                        objectArray[0] = clientComponent5;
                                        object2 = ZkmStringPool.a("\u00fd", (Object)this.C, (Object)objectArray, (long)440726112350399202L, (long)l3);
                                    }
                                    if (object2) {
                                        return;
                                    }
                                    l2 = System.nanoTime();
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l10;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)562526817438681702L, (long)l3);
                                    l = System.nanoTime();
                                    
                                    object = A;
                                    if (callSite != false) break block55;
                                
                                    {
                                        if (!object) break block56;
                                    }
                                    System.out.println("[AutoCrystal.Time] (E) " + (float)(l - l2) / 1000000.0f + " ms");
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = clientComponent5;
                                objectArray[0] = l9;
                                object = ZkmStringPool.a("\u00fd", (Object)this.C, (Object)objectArray, (long)559123015431859312L, (long)l3);
                            }
                            
                            if (callSite != false) break block57;
                            if (object) {
                                return;
                            }
                        
                            l2 = System.nanoTime();
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l8;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)355659413227280172L, (long)l3);
                            l = System.nanoTime();
                            object = A;
                        }
                        
                        if (callSite != false) break block58;
                    
                        {
                            if (!object) break block59;
                        }
                        System.out.println("[AutoCrystal.Time] (F) " + (float)(l - l2) / 1000000.0f + " ms");
                    }
                    object = PacketComponent2.b;
                }
                
                if (callSite != false) break block60;
            
                {
                    if (!object || AutoCrystal.l.player == null) break block61;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l7;
                if (PacketComponent2.a(objectArray) != null) {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l7;
                    string = PacketComponent2.a((Object[])objectArray3).c;
                } else {
                    string = "null";
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                int n = PacketComponent2.c(new Object[0]);
                int n5 = PacketComponent2.b(objectArray4);
                String string4 = string;
                boolean bl = this.aa;
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "AC.onRotate AFTER tickLogic: tickActive=" + bl + " swappedMod=" + string4 + " swappedSlot=" + n5 + " stackDepth=" + n;
                objectArray5[0] = l6;
                PacketComponent2.b(objectArray5);
            }
            l2 = System.nanoTime();
            Object[] objectArray = new Object[2];
            objectArray[1] = clientComponent5;
            objectArray[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this.C, (Object)objectArray, (long)526148222851595144L, (long)l3);
            l = System.nanoTime();
            object = A;
        }
        
        if (!object) return;
        System.out.println("[AutoCrystal.Time] (G) " + (float)(l - l2) / 1000000.0f + " ms");
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(ClientComponent8 clientComponent8) {
        long l;
        long l2;
        block77: {
            String string;
            int n;
            long l3;
            block82: {
                block80: {
                    Module module;
                    block79: {
                        LocalPlayer localPlayer;
                        CallSite callSite;
                        long l4;
                        block78: {
                            boolean bl;
                            block75: {
                                block76: {
                                    boolean bl2;
                                    long l5;
                                    long l6;
                                    long l7;
                                    long l8;
                                    block71: {
                                        String string2;
                                        boolean bl3;
                                        String string3;
                                        int n2;
                                        block81: {
                                            block74: {
                                                Module module2;
                                                block73: {
                                                    LocalPlayer localPlayer2;
                                                    block72: {
                                                        boolean bl4;
                                                        block69: {
                                                            block70: {
                                                                long l9;
                                                                block67: {
                                                                    long l10;
                                                                    block68: {
                                                                        long l11 = l2 = bb ^ 0x2585BDDA9A8FL;
                                                                        long l12 = l11 ^ 0x2512D57973D9L;
                                                                        l8 = l11 ^ 0x103B79305517L;
                                                                        l10 = l11 ^ 0x1EF17C073F3FL;
                                                                        l4 = l11 ^ 0x5519B46C2FA4L;
                                                                        l3 = l11 ^ 0x16E5285516ADL;
                                                                        l7 = l11 ^ 0x5BFAE3AFECFFL;
                                                                        l9 = l11 ^ 0x1F29A0E0E8DL;
                                                                        l6 = l11 ^ 0x1FB73DBC7861L;
                                                                        l5 = l11 ^ 0x1F37177A8225L;
                                                                        callSite = ZkmStringPool.a("r", (long)-7352509560461200705L, (long)l2);
                                                                        
                                                                        bl4 = SlotComponent2.a;
                                                                        if (callSite != false) break block67;
                                                                    
                                                                        {
                                                                            if (!bl4) break block68;
                                                                        }
                                                                        Object[] objectArray = new Object[2];
                                                                        objectArray[1] = "AC.onInteract(" + String.valueOf((Object)clientComponent8.b) + ")";
                                                                        objectArray[0] = l12;
                                                                        SlotComponent2.b(objectArray);
                                                                    }
                                                                    Object[] objectArray = new Object[1];
                                                                    objectArray[0] = l10;
                                                                    bl4 = this.y.a(objectArray);
                                                                }
                                                                
                                                                if (callSite != false) break block69;
                                                            
                                                                {
                                                                    if (!bl4) break block70;
                                                                    if (clientComponent8.b != SequentialVanillaMode.Vanilla) return;
                                                                }
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = clientComponent8;
                                                                objectArray[0] = l9;
                                                                ZkmStringPool.a("\u00fd", (Object)this.y, (Object)objectArray, (long)-7449156430826374668L, (long)l2);
                                                                return;
                                                            }
                                                            bl4 = PacketComponent2.b;
                                                        }
                                                        
                                                        if (!bl4) break block71;
                                                    
                                                        {
                                                            localPlayer2 = AutoCrystal.l.player;
                                                            if (callSite != false) break block72;
                                                            if (localPlayer2 == null) break block71;
                                                        }
                                                        localPlayer2 = AutoCrystal.l.player;
                                                    }
                                                    
                                                    n2 = localPlayer2.tickCount;
                                                    string3 = String.valueOf((Object)clientComponent8.b);
                                                    bl3 = this.aa;
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l4;
                                                    module2 = PacketComponent2.a(objectArray);
                                                    if (callSite != false) break block73;
                                                
                                                    {
                                                        if (module2 == null) break block74;
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l4;
                                                    module2 = PacketComponent2.a(objectArray);
                                                }
                                                string2 = module2.c;
                                                break block81;
                                            }
                                            string2 = "null";
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l7;
                                        CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.l.player.getMainHandItem().getHoverName(), (long)-7249476785780187565L, (long)l2);
                                        int n3 = PacketComponent2.c(new Object[0]);
                                        int n4 = PacketComponent2.b(objectArray);
                                        String string4 = string2;
                                        boolean bl5 = bl3;
                                        String string5 = string3;
                                        int n5 = n2;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = "AC.onInteract START @" + n5 + " type=" + string5 + " tickActive=" + bl5 + " swappedMod=" + string4 + " swappedSlot=" + n4 + " stackDepth=" + n3 + " mainHand=" + (String)((Object)callSite2);
                                        objectArray2[0] = l3;
                                        PacketComponent2.b(objectArray2);
                                    }
                                    l = System.nanoTime();
                                    
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l5;
                                    objectArray[0] = clientComponent8;
                                    ZkmStringPool.a("\u00fd", (Object)this.C, (Object)objectArray, (long)-7438803260592692961L, (long)l2);
                                    bl = this.aa;
                                    if (callSite != false) break block75;
                                
                                    {
                                        if (!bl) break block76;
                                        if (this.C.j.a() != SilentAltMode2.Alt) break block76;
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l4;
                                    
                                    if (PacketComponent2.a(objectArray) != this) break block76;
                                
                                    {
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l8;
                                        if (PacketComponent2.c(objectArray3).getItem() != Items.END_CRYSTAL) break block76;
                                        bl2 = PacketComponent2.b;
                                    }
                                    if (bl2 && AutoCrystal.l.player != null) {
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l7;
                                        Object[] objectArray5 = new Object[2];
                                        objectArray5[1] = "AC.onInteract RE-REQUEST: tickActive=true, slot=" + PacketComponent2.b(objectArray4);
                                        objectArray5[0] = l3;
                                        PacketComponent2.b(objectArray5);
                                    }
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l7;
                                    Object[] objectArray7 = new Object[5];
                                    objectArray7[4] = l6;
                                    objectArray7[3] = PacketComponent2.b(objectArray6);
                                    objectArray7[2] = (SilentAltMode2)this.C.j.a();
                                    objectArray7[1] = 25;
                                    objectArray7[0] = this;
                                    PacketComponent2.e(objectArray7);
                                }
                                bl = PacketComponent2.b;
                            }
                            
                            if (!bl) break block77;
                        
                            {
                                localPlayer = AutoCrystal.l.player;
                                if (callSite != false) break block78;
                                if (localPlayer == null) break block77;
                            }
                            localPlayer = AutoCrystal.l.player;
                        }
                        
                        n = localPlayer.tickCount;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        module = PacketComponent2.a(objectArray);
                        if (callSite != false) break block79;
                    
                        {
                            if (module == null) break block80;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        module = PacketComponent2.a(objectArray);
                    }
                    string = module.c;
                    break block82;
                }
                string = "null";
            }
            int n6 = PacketComponent2.c(new Object[0]);
            String string6 = string;
            int n7 = n;
            Object[] objectArray = new Object[2];
            objectArray[1] = "AC.onInteract END @" + n7 + " swappedMod=" + string6 + " stackDepth=" + n6;
            objectArray[0] = l3;
            PacketComponent2.b(objectArray);
        }
        long l13 = System.nanoTime();
        
        if (!A) return;
        System.out.println("[AutoCrystal.Time] (I) " + (float)(l13 - l) / 1000000.0f + " ms");
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(SingletonHolder2 singletonHolder2) {
        block6: {
            FOVKeybindHelper fOVKeybindHelper;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x604B34B4239EL;
                long l4 = l3 ^ 0x5B3FF569862EL;
                l = l3 ^ 0x2DC175D3EBCDL;
                CallSite callSite = ZkmStringPool.a("r", (long)2371116943335050158L, (long)l2);
                
                fOVKeybindHelper = this.y;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (!fOVKeybindHelper.a(objectArray)) break block6;
                }
                fOVKeybindHelper = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = singletonHolder2;
            ZkmStringPool.a("\u00fd", (Object)fOVKeybindHelper, (Object)objectArray, (long)2446201292222490406L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(ModuleState4 moduleState4) {
        block6: {
            FOVKeybindHelper fOVKeybindHelper;
            long l;
            long l2;
            block5: {
                long l3 = l2 = bb ^ 0x1F0326D0B284L;
                long l4 = l3 ^ 0x2477E70D1734L;
                l = l3 ^ 0x35F01CDA71F8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5621168517261698380L, (long)l2);
                
                fOVKeybindHelper = this.y;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (!fOVKeybindHelper.a(objectArray)) break block6;
                }
                fOVKeybindHelper = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState4;
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)fOVKeybindHelper, (Object)objectArray, (long)-5647239846687159529L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String c(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        String string;
        long l;
        long l2;
        block9: {
            block8: {
                CallSite callSite;
                block7: {
                    int n;
                    Object[] objectArray3;
                    l2 = (Long)objectArray[0];
                    long l3 = l2 = bb ^ l2;
                    long l4 = l3 ^ 0x1DC3744C5F9L;
                    l = l3 ^ 0x7F96F12796B8L;
                    long l5 = l3 ^ 0x767B0F16D115L;
                    long l6 = l3 ^ 0x415C7D64492BL;
                    callSite = ZkmStringPool.a("r", (long)-2544623062248409114L, (long)l2);
                    
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.c>";
                    Object[] objectArray4 = new Object[]{};
                    objectArray3 = objectArray4;
                    objectArray2 = objectArray4;
                    n = 0;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2593903698941381219L, (long)l2);
                    if (callSite != false) break block7;
                
                    {
                        objectArray3[n] = (boolean)object;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l5;
                        objectArray2[1] = ZkmStringPool.a("\u00fd", (Object)this.C, (Object)objectArray5, (long)-2412886133315455375L, (long)l2);
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l6;
                        objectArray2[2] = ZkmStringPool.a("\u00fd", (Object)this.H, (Object)objectArray6, (long)-2557827489659709626L, (long)l2);
                        objectArray2[3] = this.O.a();
                        objectArray3 = objectArray2;
                        objectArray2 = objectArray2;
                        n = 4;
                        if (AutoCrystal.l.player == null) break block8;
                    }
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l4;
                    object = ZkmStringPool.a("r", (Object)objectArray7, (long)-2540834331188274537L, (long)l2);
                }
                
                if (callSite != false) break block9;
                if (object == false) break block8;
            
                object = true;
                break block9;
            }
            object = false;
        }
        objectArray3[n] = (boolean)object;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        objectArray2[5] = (boolean)ZkmStringPool.a("\u00fd", (Object)this.ab, (Object)objectArray8, (long)-2327700206567894457L, (long)l2);
        return string.formatted(objectArray2);
    }

    public boolean c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x1FD036EC05E3L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = blockPos;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.H, (Object)objectArray2, (long)-2316524048309695371L, (long)l);
    }

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x1753535AAA88L;
        long l4 = l2 ^ 0x19EF33586301L;
        long l5 = l2 ^ 0x22D840C94AA3L;
        long l6 = l2 ^ 0x1F7A852B8AD0L;
        long l7 = l2 ^ 0x602995EC6F51L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        ZkmStringPool.a("\u00fd", (Object)this.ae, (Object)objectArray2, (long)-1210841164311373184L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)this.af, (Object)objectArray3, (long)-1316092709051399223L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        ZkmStringPool.a("\u00fd", (Object)this.af, (Object)objectArray4, (long)-1284377477535719836L, (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this.ah, (Object)objectArray5, (long)-1439172272195551589L, (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this.ah, (Object)objectArray6, (long)-1262313015531766870L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        block66: {
            block67: {
                block64: {
                    block65: {
                        block63: {
                            block61: {
                                block62: {
                                    block59: {
                                        block60: {
                                            block57: {
                                                block58: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = AutoCrystal.bb ^ var2_2;
                                                    var4_3 = v0 ^ 40902617825214L;
                                                    var6_4 = v0 ^ 106591249450421L;
                                                    var8_5 = v0 ^ 26533449928062L;
                                                    var10_6 = v0 ^ 45878880360025L;
                                                    var12_7 = v0 ^ 101280654054400L;
                                                    var14_8 = v0 ^ 136886111533285L;
                                                    var16_9 = v0 ^ 130632169568924L;
                                                    var19_10 /* !! */  = false;
                                                    var20_11 /* !! */  = false;
                                                    v1 = ZkmStringPool.a("r", (long)-2977732543227183643L, (long)var2_2);
                                                    v2 = new Object[2];
                                                    v2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                                                    v2[0] = var10_6;
                                                    ZkmStringPool.a("r", (Object)v2, (long)-3053497959020363174L, (long)var2_2);
                                                    var21_12 = System.nanoTime();
                                                    var18_13 = v1;
                                                    v3 = new Object[1];
                                                    v3[0] = var16_9;
                                                    ZkmStringPool.a("\u00fd", (Object)this.D, (Object)v3, (long)-3011603231825584906L, (long)var2_2);
                                                    var23_14 = System.nanoTime();
                                                    
                                                    v4 = AutoCrystal.A;
                                                    if (var18_13 != false) break block57;
                                                
                                                    {
                                                        if (!v4) break block58;
                                                    }
                                                    System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(var23_14 - var21_12) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                                }
                                                
                                                v4 = ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)-2949748524975635268L, (long)var2_2).isEmpty();
                                            
                                            }
                                            if (v4) break block64;
                                            v8 = new Object[2];
                                            v8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                                            v8[0] = var10_6;
                                            ZkmStringPool.a("r", (Object)v8, (long)-3053497959020363174L, (long)var2_2);
                                            var21_12 = System.nanoTime();
                                            v9 = new Object[1];
                                            v9[0] = var4_3;
                                            var19_10 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.F, (Object)v9, (long)-3099448642056853846L, (long)var2_2);
                                            var23_14 = System.nanoTime();
                                            
                                            v10 = AutoCrystal.A;
                                            v11 = var18_13;
                                            if (var2_2 > 0L) {
                                                if (v11 != false) break block59;
                                            }
                                            ** GOTO lbl82
                                        
                                            {
                                                if (!v10) break block60;
                                            }
                                            System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(var23_14 - var21_12) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                        }
                                        var21_12 = System.nanoTime();
                                        v14 = new Object[1];
                                        v14[0] = var12_7;
                                        var20_11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.G, (Object)v14, (long)-2981822867741961473L, (long)var2_2);
                                        var23_14 = System.nanoTime();
                                        v10 = AutoCrystal.A;
                                    }
                                    
                                    v11 = var18_13;
lbl82:
                                    // 2 sources

                                    if (var2_2 > 0L) {
                                        if (v11 != false) break block61;
                                    }
                                    ** GOTO lbl98
                                
                                    {
                                        if (!v10) break block62;
                                    }
                                    System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(var23_14 - var21_12) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                }
                                v10 = var19_10 /* !! */ ;
                            }
                            
                            v11 = var18_13;
lbl98:
                            // 2 sources

                            if (var2_2 >= 0L) {
                                if (v11 != false) break block63;
                                if (v10) break block64;
                            }
                            ** GOTO lbl110
                        
                            v10 = var20_11 /* !! */ ;
                        }
                        
                        if (var2_2 < 0L) break block65;
                        v11 = var18_13;
lbl110:
                        // 2 sources

                        if (v11 != false) break block65;
                        if (v10) break block64;
                    
                        v19 = new Object[2];
                        v19[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                        v19[0] = var10_6;
                        ZkmStringPool.a("r", (Object)v19, (long)-3053497959020363174L, (long)var2_2);
                        var21_12 = System.nanoTime();
                        v20 = this;
                        v21 = var18_13;
                        if (var2_2 <= 0L) ** GOTO lbl144
                        if (v21 != false) break block67;
                        v22 = new Object[1];
                        v22[0] = var6_4;
                        ZkmStringPool.a("\u00fd", (Object)v20.ad, (Object)v22, (long)-2956441859595579718L, (long)var2_2);
                        var23_14 = System.nanoTime();
                        v10 = AutoCrystal.A;
                    }
                    
                    if (v10) {
                        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(var23_14 - var21_12) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                    }
                
                }
                v20 = this;
            }
            
            v21 = var18_13;
lbl144:
            // 2 sources

            if (v21 == false) {
            }
            ** GOTO lbl175
        
            {
                if (v20.C.i.a() == TickSpawnMode.Tick) ** GOTO lbl-1000
                v20 = this;
            }
            if (var18_13 == false && var2_2 > 0L) {
                ** if (v20.ah.k == null) goto lbl-1000
lbl-1000:
                // 1 sources

                {
                    v29 = new Object[2];
                    v29[1] = Long.valueOf((long)var8_5);
                    v29[0] = Boolean.valueOf((boolean)var20_11 /* !! */ );
                    ZkmStringPool.a("\u00fd", (Object)this.ag, (Object)v29, (long)-3168243622126517417L, (long)var2_2);
                    if (var2_2 > 0L) {
                        // empty if block
                    } else {
                        ** GOTO lbl172
                    }
lbl172:
                    // 2 sources

                    ** GOTO lbl176
                }
            }
            ** GOTO lbl175
lbl-1000:
            // 2 sources

            {
                v20 = this;
lbl175:
                // 3 sources

                ZkmStringPool.a("\u00fd", (Object)v20.ag, (Object)new Object[0], (long)-3098367571055439928L, (long)var2_2);
            }
lbl176:
            // 3 sources

            
            v30 = this;
            v31 = var19_10 /* !! */ ;
            if (var18_13 != false) break block66;
        
            {
                v31 = v31 != false || var20_11 /* !! */  != false;
            }
        }
        
        v30.aa = v31;
        if (var2_2 <= 0L) return;
        if (this.aa != false) return;
        v35 = new Object[1];
        v35[0] = var14_8;
        ZkmStringPool.a("r", (Object)v35, (long)-3006756415962006741L, (long)var2_2);
        return;
    
    }

    @EventHandler
    private void a(ModuleState moduleState) {
        long l;
        long l2 = l = bb ^ 0x34C62CFAB7EAL;
        long l3 = l2 ^ 0xFB2ED27125AL;
        long l4 = l2 ^ 0x4FF92B59628CL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        if (this.y.a(objectArray)) {
            return;
        }
    
        
        if (moduleState.f == PressRepeatMode.Press) {
            Object[] objectArray = new Object[2];
            objectArray[1] = moduleState;
            objectArray[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this.ad, (Object)objectArray, (long)-5315935637464541291L, (long)l);
        }
    
    }

    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        long l;
        long l2 = l = bb ^ 0x388EA3CAA93L;
        long l3 = l2 ^ 0x38FC2BE10F23L;
        long l4 = l2 ^ 0xC4BF53A5041L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        if (this.y.a(objectArray)) {
            return;
        }
    
        
        if (keyRepeatState.g == PressRepeatMode.Press) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = keyRepeatState;
            ZkmStringPool.a("\u00fd", (Object)this.ad, (Object)objectArray, (long)-6111384927170381036L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        AutoCrystal autoCrystal;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x61B748E1C30L;
                l = l3 ^ 0x3CF20EADA4FBL;
                long l5 = l3 ^ 0x7193B396C3D0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4973738255527521872L, (long)l2);
                
                autoCrystal = this;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    if (!autoCrystal.y.a(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                return ZkmStringPool.a("\u00fd", (Object)this.y, (Object)objectArray3, (long)-4985147771075739346L, (long)l2);
            }
            autoCrystal = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        return ZkmStringPool.a("\u00fd", (Object)autoCrystal.Z, (Object)objectArray4, (long)-5039930186863887732L, (long)l2);
    }

    public float a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ bb;
        long l2 = l ^ 0x29BE07BC4457L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return (float)ZkmStringPool.a("\u00fd", (Object)this.ah, (Object)objectArray2, (long)151869140304524247L, (long)l);
    }

    public List c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        return ZkmStringPool.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)-4422994743510281934L, (long)l);
    }

    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.C, (long)-3245102826114864094L, (long)l);
    }

    static {
        bb = 96451523839305L;
        fb = new HashMap(13);
        x = new AutoCrystal();
        z = false;
        A = false;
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

