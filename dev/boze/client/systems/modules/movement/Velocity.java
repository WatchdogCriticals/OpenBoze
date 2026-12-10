/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.Connection
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerActionPacket$Action
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AlwaysInBlocksMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.EntityVelocityUpdateS2CPacketAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState18;
import dev.boze.client.utils.state.ModuleState19;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Velocity
extends Module {
    public static final Velocity x;
    public final ModeOption y;
    private final ModeOption z;
    private final SliderOption A;
    private final ModeOption B;
    public final ModeOption C;
    public final SliderOption D;
    public final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private LongState16 J;
    private int K;
    public boolean L;
    private int M;
    private int N;
    private static final long O;
    private static final Map R;
    private static final long S;

    public Velocity() {
        long l;
        long l2 = l = O ^ 0x49EF388F06F3L;
        long l3 = l2 ^ 0x29D9B8514245L;
        long l4 = l2 ^ 0x6B16CE886DEAL;
        super("Velocity", "Cancels unwanted velocity", HudGraphMode.Movement, l4);
        this.y = new ModeOption("Mode", NCPGrimMode4.NCP, "Velocity mode\n - NCP: Normal velocity for NCP\n - Grim: Grim velocity bypass\nGrim only works InBlocks/InBlocksS on some servers\nSet Knockback/Explosions to that if needed\n");
        this.z = new ModeOption("Knockback", AlwaysInBlocksMode.Always, "Cancel velocity from hits\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.A = new SliderOption("Percentage", 1.0, 0.01, 1.0, 0.01, "Percentage of knockback velocity to cancel", l3, this.z);
        this.B = new ModeOption("Entities", AlwaysInBlocksMode.Always, "Cancel velocity from entity collision\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.C = new ModeOption("Explosions", AlwaysInBlocksMode.Always, "Cancel velocity from explosions\n - Off: Don't cancel\n - Always: Always cancel\n - InBlocks: Cancel when in blocks\n - InBlocksS: Cancel when in blocks and still\n - OnlyStill: Cancel when still\n");
        this.D = new SliderOption("Percentage", 1.0, 0.01, 1.0, 0.01, "Percentage of explosion velocity to cancel", l3, this.C);
        this.E = new ToggleOption("WallPacket", false, "Continues to send Grim velocity bypass packet in walls\nNot needed, if you take velocity in walls, try enable this\nIf this rubber-bands you, disable it\n", () -> {
            boolean bl;
            long l = O ^ 0x401B1DF25474L;
            
            bl = this.y.a() == NCPGrimMode4.Grim;
        
            return bl;
        });
        this.F = new ToggleOption("ModulePrio", true, "Give other modules priority over velocity\nWill reduce velocity's consistency slightly\n", () -> {
            Velocity velocity;
            CallSite callSite;
            long l;
            block7: {
                l = O ^ 0x730F2FBE79ECL;
                callSite = ZkmStringPool.a("r", (long)-3073805421121848665L, (long)l);
                
                velocity = this;
                if (callSite == null) break block7;
            
                {
                    if (velocity.y.a() != NCPGrimMode4.Grim) return false;
                }
                velocity = this;
            }
            
            boolean bl = velocity.E.a();
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.G = new ToggleOption("Blocks", true, "Cancel velocity from being pushed out of blocks");
        this.H = new ToggleOption("InWater", true, "Cancel velocity in water");
        this.I = new ToggleOption("InLava", true, "Cancel velocity in lava");
        this.J = new LongState16();
        this.L = false;
        this.N = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.K = this.N;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return ((NCPGrimMode4)this.y.a()).toString();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        float f;
        float f2;
        double d;
        double d2;
        double d3;
        ServerboundMovePlayerPacket.PosRot posRot;
        ServerboundMovePlayerPacket.PosRot posRot2;
        Connection connection;
        int n;
        long l;
        block28: {
            block29: {
                CallSite callSite;
                block27: {
                    block26: {
                        Velocity velocity;
                        long l2;
                        block25: {
                            l = O ^ 0x69711F7A9D83L;
                            l2 = l ^ 0x6002BB48FB4EL;
                            callSite = ZkmStringPool.a("r", (long)3546791687027711688L, (long)l);
                            
                            velocity = this;
                            if (callSite == null) break block25;
                        
                            {
                                if (velocity.y.a() != NCPGrimMode4.Grim) return;
                            }
                            velocity = this;
                        }
                        
                        n = velocity.L;
                        if (callSite == null) break block26;
                    
                        {
                            if (n == 0) return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        n = ClientComponent80.a(objectArray) ? 1 : 0;
                    }
                    
                    if (callSite == null) break block27;
                
                    {
                        if (n == 0) return;
                    }
                    this.L = false;
                    n = this.E.a().booleanValue() ? 1 : 0;
                }
                
                if (callSite == null) break block28;
            
                {
                    if (n != 0 || Velocity.l.level.noCollision(Velocity.l.player.getBoundingBox())) break block29;
                }
                return;
            }
            n = this.M;
        }
        if (n > 0) return;
        AABB aABB = Velocity.l.player.getBoundingBox();
        BlockPos blockPos = BlockPos.containing((double)aABB.getCenter().x(), (double)aABB.minY, (double)aABB.getCenter().z());
        
        ServerboundMovePlayerPacket.PosRot posRot3;
        connection = Velocity.l.player.connection.getConnection();
        posRot2 = posRot3;
        posRot = posRot3;
        d3 = Velocity.l.player.getX();
        d2 = Velocity.l.player.getY();
        d = Velocity.l.player.getZ();
        f2 = ((ClientPlayerEntityAccessor)Velocity.l.player).getLastYawClient();
        f = this.E.a() != false ? 89.0f : ((ClientPlayerEntityAccessor)Velocity.l.player).getLastPitchClient();
    
        posRot2(d3, d2, d, f2, f, Velocity.l.player.onGround(), Velocity.l.player.horizontalCollision);
        ZkmStringPool.a("\u00fd", (Object)connection, (Object)posRot, null, (long)3725600931281886085L, (long)l);
        Velocity.l.player.connection.send((Packet)new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, blockPos, Direction.DOWN, 0));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=10000)
    public void a(ClientComponent5 clientComponent5) {
        Velocity velocity;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = O ^ 0x2719532D20A2L;
                l = l2 ^ 0x1EF0312A6985L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8351377577804307479L, (long)l2);
                
                velocity = this;
                if (callSite == null) break block5;
            
                if (!velocity.F.a().booleanValue()) break block6;
                return;
            }
            velocity = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = clientComponent5;
        ZkmStringPool.a("\u00fd", (Object)velocity, (Object)objectArray, (long)-8223468746694559751L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=21)
    public void b(ClientComponent5 clientComponent5) {
        boolean bl;
        long l;
        long l2;
        block7: {
            l2 = O ^ 0x7EFA168266C8L;
            l = l2 ^ 0x471374852FEFL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3858551664325646973L, (long)l2);
            
            bl = this.F.a();
            if (callSite == null) break block7;
        
            {
                if (!bl) return;
            }
            bl = clientComponent5.a(new Object[0]);
        }
        
        if (bl) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = clientComponent5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3780200837350870637L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        Object object;
        long l;
        ClientComponent5 clientComponent5;
        block17: {
            Velocity velocity;
            CallSite callSite;
            long l2;
            block16: {
                NCPGrimMode4 nCPGrimMode4;
                Enum enum_;
                block15: {
                    clientComponent5 = (ClientComponent5)objectArray[0];
                    l = (Long)objectArray[1];
                    l2 = (l = O ^ l) ^ 0x79C7D1978A27L;
                    callSite = ZkmStringPool.a("r", (long)5713301672237277369L, (long)l);
                    
                    enum_ = clientComponent5.a(new Object[0]);
                    nCPGrimMode4 = NCPGrimMode4.Grim;
                    if (callSite == null) break block15;
                
                    {
                        if (enum_ != nCPGrimMode4) return;
                        velocity = this;
                        if (l <= 0L) break block16;
                    }
                    enum_ = velocity.y.a();
                    nCPGrimMode4 = NCPGrimMode4.Grim;
                }
                if (enum_ != nCPGrimMode4) return;
                velocity = this;
            }
            
            object = velocity.E.a();
            if (l < 0L || callSite == null) break block17;
        
            {
                if (!object) return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5598757026594648100L, (long)l);
        }
        
        if (!object) return;
        clientComponent5.e = Velocity.l.player.getYRot();
        clientComponent5.f = 89.0f;
        clientComponent5.a(new Object[0]);
        return;
    
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.K = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState19 moduleState19) {
        ModuleState19 moduleState192;
        block29: {
            block28: {
                Object object;
                CallSite callSite;
                long l;
                block27: {
                    Velocity velocity;
                    long l2;
                    block25: {
                        block26: {
                            block24: {
                                long l3 = l = O ^ 0x189278D6A468L;
                                long l4 = l3 ^ 0x11E1DCE4C2A5L;
                                l2 = l3 ^ 0x70C4DF42622AL;
                                callSite = ZkmStringPool.a("r", (long)636078317202859811L, (long)l);
                                
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l4;
                                object = ClientComponent80.a(objectArray);
                                if (callSite == null) break block24;
                                if (object == 0) {
                                    return;
                                }
                            
                                object = Velocity.l.player.tickCount;
                            }
                            
                            if (callSite == null) break block25;
                        
                            {
                                if (object >= 5) break block26;
                                return;
                            }
                        }
                        object = this.G.a();
                    }
                    
                    if (callSite == null) break block27;
                
                    {
                        if (object == 0) return;
                        velocity = this;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)velocity, (Object)objectArray, (long)764955219450507996L, (long)l);
                }
                if (object == 0) return;
                
                if (this.y.a() != NCPGrimMode4.Grim) break block28;
            
                {
                    moduleState192 = moduleState19;
                    if (callSite == null) break block29;
                    if (!moduleState192.d) break block28;
                    return;
                }
            }
            moduleState192 = moduleState19;
        }
        moduleState192.b(new Object[]{true});
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ModuleState18 moduleState18) {
        Object object;
        long l;
        block11: {
            long l2;
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        long l3 = l = O ^ 0x4D82C6A44FF1L;
                        long l4 = l3 ^ 0x44F16296293CL;
                        l2 = l3 ^ 0x1FFBE18CCBD4L;
                        callSite = ZkmStringPool.a("r", (long)-2068673073723831110L, (long)l);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        object = ClientComponent80.a(objectArray);
                        if (callSite == null) break block9;
                        if (object != 0) break block10;
                        return;
                    
                    }
                    object = Velocity.l.player.tickCount;
                }
                
                if (callSite == null) break block11;
            
                if (object >= 5) break block12;
                return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)((Object)((AlwaysInBlocksMode)this.B.a())), (Object)objectArray, (long)-2248066361530776951L, (long)l);
        }
        
        if (object == 0) return;
        moduleState18.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block26: {
            block27: {
                block25: {
                    block23: {
                        block24: {
                            var2_2 = (Long)var1_1[0];
                            var4_3 = (var2_2 = Velocity.O ^ var2_2) ^ 57293372263002L;
                            var6_4 = ZkmStringPool.a("r", (long)-4599045867502391332L, (long)var2_2);
                            
                            v0 = new Object[1];
                            v0[0] = var4_3;
                            v1 = ClientComponent80.a(v0);
                            if (var6_4 == null) break block23;
                        
                            {
                                if (v1) break block24;
                                return false;
                            }
                        }
                        v1 = Velocity.l.player.isInWater();
                    }
                    
                    if (var6_4 == null) return v1;
                
                    {
                        if (v1) break block25;
                        v8 = Velocity.l.player.isUnderWater();
                        v9 = var6_4;
                        if (var2_2 <= 0L) ** GOTO lbl51
                        if (v9 == null) break block26;
                    }
                    if (!v8) break block27;
                }
                v1 = this.H.a();
                return v1;
            }
            v8 = Velocity.l.player.isInLava();
        }
        
        v9 = var6_4;
lbl51:
        // 2 sources

        if (v9 == null) return v8;
    
        {
            if (v8 == false) return true;
            return this.I.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        block57: {
            block58: {
                block56: {
                    block55: {
                        block53: {
                            v0 = var2_2 = Velocity.O ^ 118640466298116L;
                            var4_3 = v0 ^ 108390058288073L;
                            var6_4 = v0 ^ 41353669860988L;
                            var8_5 = v0 ^ 36322907158964L;
                            var10_6 = v0 ^ 63350867296545L;
                            var12_7 = ZkmStringPool.a("r", (long)3008332710645810767L, (long)var2_2);
                            
                            v1 = var1_1.c instanceof ClientboundPlayerPositionPacket;
                        
                            {
                                if (!v1) break block53;
                            }
                            this.N = (int)ZkmStringPool.a("\u00fd", (Object)((ClientboundPlayerPositionPacket)var1_1.c), (long)3089991263218219565L, (long)var2_2);
                        }
                        v4 = new Object[1];
                        v4[0] = var4_3;
                        
                        if (!ClientComponent80.a(v4)) {
                            return;
                        }
                    
                        
                        
                        if (Velocity.l.player.tickCount < 5) {
                            return;
                        }
                    
                    
                        
                        
                        if (this.M <= 0) break block55;
                    
                        --this.M;
                        return;
                    
                    }
                    
                    
                    if (!(var1_1.c instanceof ClientboundSetEntityMotionPacket)) ** GOTO lbl94
                
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)((ClientboundSetEntityMotionPacket)var1_1.c), (long)3159560769941715672L, (long)var2_2) != Velocity.l.player.getId()) ** GOTO lbl94
                    }
                    v15 = new Object[1];
                    v15[0] = var10_6;
                    if (ZkmStringPool.a("\u00fd", (Object)((AlwaysInBlocksMode)this.z.a()), (Object)v15, (long)3042293612391549052L, (long)var2_2) == false) ** GOTO lbl94
                    this.L = true;
                    var13_8 = (EntityVelocityUpdateS2CPacketAccessor)var1_1.c;
                    
                    v16 = this.A.a(new Object[0]);
                    v17 = 1.0;
                
                    {
                        if (v16 != v17) break block56;
                    }
                    var1_1.a(new Object[0]);
                    break block58;
                }
                var14_9 = 1.0 - this.A.a(new Object[0]);
                var13_8.setMovement(var13_8.getMovement().scale(var14_9));
            }
            
            return;
lbl94:
            // 3 sources

            v21 = var1_1.c instanceof ClientboundPlayerPositionPacket;
        
            
            
            if (v21 == false) return;
        
            v24 = new Object[1];
            v24[0] = var4_3;
            v25 = ClientComponent80.a(v24);
        
            
            if (v25 == false) return;
        
            {
                if (this.y.a() != NCPGrimMode4.Grim) break block57;
            }
            this.M = (int)Velocity.S;
        }
        
        v30 = new Object[2];
        v30[1] = 1500.0;
        v30[0] = var8_5;
        if (this.J.a(v30) != false) return;
        v31 = new Object[2];
        v31[1] = var6_4;
        v31[0] = (ClientboundPlayerPositionPacket)var1_1.c;
        PacketHelper6.a(v31);
        return;
    
    }

    /*
     * Exception decompiling
     */
    public boolean b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        O = 93727540161237L;
        R = new HashMap(13);
        long l = O ^ 0x46A991AA7E2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2811381718214010332L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                S = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Velocity();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

