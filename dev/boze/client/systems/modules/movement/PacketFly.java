/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.SectionPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FactorFastMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SlowFastMode;
import dev.boze.client.enums.TickSpeedMode;
import dev.boze.client.enums.UpPreserveMode;
import dev.boze.client.enums.WorldStrictMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PacketHelper6;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper17;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState19;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketFly
extends Module {
    public static final PacketFly x;
    private final SliderOption y;
    private final ModeOption z;
    private final SliderOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private final ModeOption D;
    private final ModeOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ModeOption H;
    private final ToggleOption I;
    private int J;
    private ServerboundAcceptTeleportationPacket K;
    private ServerboundMovePlayerPacket.Pos L;
    private final ArrayList M;
    private final ConcurrentHashMap N;
    private int O;
    private int P;
    private int Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private double W;
    private double X;
    private double Y;
    private final Random Z;
    private static final long ab;
    private static final Map db;
    private static final long lb;

    public PacketFly() {
        long l = ab ^ 0x61462D9B3E0AL;
        long l2 = l ^ 0x53E2DEEEC402L;
        super("PacketFly", "Fly using packets", HudGraphMode.Movement, l2);
        this.y = new SliderOption("Speed", 1.0, 0.1, 10.0, 0.1, "Speed");
        this.z = new ModeOption("Mode", FactorFastMode.Factor, "Mode for packet flying");
        this.A = new SliderOption("Factor", 1.0, 0.1, 10.0, 0.1, "Factor for packetfly", () -> {
            FactorFastMode factorFastMode;
            Enum enum_;
            long l;
            block7: {
                l = ab ^ 0x143FB1753321L;
                CallSite callSite = ZkmStringPool.a("r", (long)1048161328673677691L, (long)l);
                
                enum_ = this.z.a();
                factorFastMode = FactorFastMode.Factor;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == factorFastMode) return true;
                }
                enum_ = this.z.a();
                factorFastMode = FactorFastMode.Slow;
            }
            
            if (enum_ != factorFastMode) return false;
            return true;
        
        });
        this.B = new ToggleOption("Thrust", false, "Thrust forwards");
        this.C = new ModeOption("Bounds", WorldStrictMode.World, "Bounds mode");
        this.D = new ModeOption("Type", UpPreserveMode.Down, "Type of bounds packets to send");
        this.E = new ModeOption("Limit", TickSpeedMode.Off, "Limit for packets");
        this.F = new ToggleOption("Conceal", false, "Conceal packet flying");
        this.G = new ToggleOption("AntiKick", true, "Slowly go down to not get kicked");
        this.H = new ModeOption("Phase", SlowFastMode.Off, "Phase");
        this.I = new ToggleOption("Constrict", false, "Constrict flight");
        this.J = 0;
        this.K = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new ConcurrentHashMap();
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = false;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = 0.0;
        this.X = 0.0;
        this.Y = 0.0;
        this.Z = new Random();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        Object object;
        long l;
        long l2;
        block11: {
            long l3 = l2 = ab ^ 0x71133C934D8DL;
            long l4 = l3 ^ 0x683D9DD3BA51L;
            l = l3 ^ 0x386186577463L;
            CallSite callSite = ZkmStringPool.a("r", (long)8081625969556922327L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            object = ClientComponent80.a(objectArray);
            if (callSite == null) return;
        
            {
                if (!object) break block11;
                if (!(PacketFly.l.gui.screen() instanceof LevelLoadingScreen)) return;
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8342654726784106915L, (long)l2);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(PlayerHelper3 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [168[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        boolean bl;
        Vec3 vec3;
        long l;
        block35: {
            boolean bl2;
            block36: {
                ServerboundMovePlayerPacket.Pos pos;
                CallSite callSite;
                CallSite callSite2;
                block37: {
                    PacketFly packetFly;
                    block33: {
                        block34: {
                            long l2;
                            double d;
                            double d2;
                            double d3;
                            block32: {
                                block31: {
                                    PacketFly packetFly2;
                                    d3 = (Double)objectArray[0];
                                    d2 = (Double)objectArray[1];
                                    d = (Double)objectArray[2];
                                    l = (Long)objectArray[3];
                                    bl2 = (Boolean)objectArray[4];
                                    l2 = (l = ab ^ l) ^ 0x3C07240795FAL;
                                    callSite2 = ZkmStringPool.a("r", (long)4034851692979181582L, (long)l);
                                    
                                    packetFly2 = this;
                                    if (callSite2 == null) break block31;
                                
                                    {
                                        if (packetFly2.K == null) break block32;
                                    }
                                    PacketFly.l.player.connection.send((Packet)this.K);
                                    packetFly2 = this;
                                }
                                packetFly2.K = null;
                            }
                            vec3 = new Vec3(PacketFly.l.player.getX() + d3, PacketFly.l.player.getY() + d2, PacketFly.l.player.getZ() + d);
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = d;
                            objectArray2[2] = d2;
                            objectArray2[1] = l2;
                            objectArray2[0] = d3;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)3888400087460591910L, (long)l);
                            pos = new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, PacketFly.l.player.onGround(), PacketFly.l.player.horizontalCollision);
                            
                            this.M.add(pos);
                            PacketFly.l.player.connection.send((Packet)pos);
                            packetFly = this;
                            if (callSite2 == null) break block33;
                        
                            {
                                if (packetFly.E.a() == TickSpeedMode.Tick) break block34;
                                packetFly = this;
                                if (l < 0L) break block33;
                            }
                            if (packetFly.E.a() != TickSpeedMode.Both) break block37;
                        }
                        packetFly = this;
                    }
                    
                    if (packetFly.S == 0) {
                        return;
                    }
                
                }
                ServerboundMovePlayerPacket.Pos pos2 = new ServerboundMovePlayerPacket.Pos(((Vec3)callSite).x, ((Vec3)callSite).y, ((Vec3)callSite).z, PacketFly.l.player.onGround(), PacketFly.l.player.horizontalCollision);
                
                this.M.add(pos2);
                PacketFly.l.player.connection.send((Packet)pos2);
                bl = this.I.a();
                if (l < 0L || callSite2 == null) break block35;
                if (!bl) break block36;
            
                int n = 0;
                block24: while (n <= 0) {
                    pos = new ServerboundMovePlayerPacket.Pos(vec3.x, vec3.y, vec3.z, PacketFly.l.player.onGround(), PacketFly.l.player.horizontalCollision);
                    
                    this.M.add(pos);
                    PacketFly.l.player.connection.send((Packet)pos);
                    ++n;
                    do {
                        CallSite callSite3 = callSite2;
                        if (l > 0L) {
                            if (callSite3 == null) return;
                            callSite3 = callSite2;
                        }
                        if (callSite3 != null) continue block24;
                    } while (l < 0L);
                    break;
                
                }
            }
            bl = bl2;
        }
        
        if (!bl) return;
        ++this.J;
        this.N.put(this.J, new VectorHelper17(vec3.x, vec3.y, vec3.z, System.currentTimeMillis()));
        this.K = new ServerboundAcceptTeleportationPacket(this.J);
        return;
    
    }

    /*
     * Exception decompiling
     */
    private Vec3 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        int n;
        int n2;
        block9: {
            int n3;
            int n4;
            int n5;
            Random random;
            long l = (Long)objectArray[0];
            l = ab ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1998556498433832013L, (long)l);
            
            random = this.Z;
            n5 = this.C.a() != WorldStrictMode.Normal ? 0 : 0;
        
            
            n4 = random.nextInt(n5);
            n3 = this.C.a() != WorldStrictMode.Normal ? 5 : 0;
        
            n2 = n4 + n3;
            
            n = this.Z.nextBoolean();
            if (callSite == null) return n;
        
            if (n == 0) break block9;
            return n2;
        }
        n = -n2;
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double b(Object[] objectArray) {
        int n;
        int n2;
        block5: {
            long l = (Long)objectArray[0];
            l = ab ^ l;
            n2 = this.Z.nextInt(0);
            n2 += 70;
            CallSite callSite = ZkmStringPool.a("r", (long)-2858719689376942173L, (long)l);
            
            n = this.Z.nextBoolean();
            if (callSite == null) return n;
        
            if (n == 0) break block5;
            return n2;
        }
        n = -n2;
        return n;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] var1_1) {
        block31: {
            block32: {
                block29: {
                    block30: {
                        block27: {
                            block28: {
                                block25: {
                                    block26: {
                                        var2_2 = (Long)var1_1[0];
                                        var2_2 = PacketFly.ab ^ var2_2;
                                        var4_3 = ZkmStringPool.a("r", (long)-5102608446464862497L, (long)var2_2);
                                        
                                        v0 = PacketFly.l.options.keyJump.isDown();
                                        if (var4_3 == null) break block25;
                                    
                                        if (!v0) break block26;
                                        return true;
                                    }
                                    v0 = PacketFly.l.options.keyUp.isDown();
                                }
                                
                                v3 = var4_3;
                                if (var2_2 <= 0L) ** GOTO lbl36
                                if (v3 == null) break block27;
                            
                                if (!v0) break block28;
                                return true;
                            }
                            v0 = PacketFly.l.options.keyDown.isDown();
                        }
                        
                        v3 = var4_3;
lbl36:
                        // 2 sources

                        if (var2_2 <= 0L) ** GOTO lbl51
                        if (v3 == null) break block29;
                    
                        if (!v0) break block30;
                        return true;
                    }
                    v0 = PacketFly.l.options.keyLeft.isDown();
                }
                
                v3 = var4_3;
lbl51:
                // 2 sources

                if (var2_2 < 0L) ** GOTO lbl66
                if (v3 == null) break block31;
            
                if (!v0) break block32;
                return true;
            }
            v0 = PacketFly.l.options.keyRight.isDown();
        }
        
        v3 = var4_3;
lbl66:
        // 2 sources

        if (v3 == null) return v0;
    
        if (v0 == false) return false;
        return true;
    }

    private boolean b(Object[] objectArray) {
        return PacketFly.l.level.getBlockCollisions((Entity)PacketFly.l.player, PacketFly.l.player.getBoundingBox()).iterator().hasNext();
    }

    private void b(Object[] objectArray) {
        this.N.forEach((n, vectorHelper17) -> {
            long l = ab ^ 0x795B7E3E5796L;
            
            if (System.currentTimeMillis() - vectorHelper17.a > TimeUnit.SECONDS.toMillis(lb)) {
                this.N.remove(n);
            }
        
        });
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
            boolean bl;
            long l;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x6DC56EF633CEL;
                long l5 = l3 ^ 0x3D997572FDFCL;
                l = l3 ^ 0x47EF06A5263FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-452416080885410232L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                bl = ClientComponent80.a(objectArray2);
                if (callSite == null) break block5;
            
                {
                    if (bl) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l2);
                return;
            }
            this.M.clear();
            this.N.clear();
            this.J = 0;
            this.P = 0;
            this.Q = 0;
            this.O = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.W = 0.0;
            this.X = 0.0;
            this.Y = 0.0;
            this.V = false;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l;
            this.L = new ServerboundMovePlayerPacket.Pos((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-354738897063983093L, (long)l2), 1.0, (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-354738897063983093L, (long)l2), PacketFly.l.player.onGround(), PacketFly.l.player.horizontalCollision);
            bl = this.M.add(this.L);
        }
        PacketFly.l.player.connection.send((Packet)this.L);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block6: {
            LocalPlayer localPlayer;
            block5: {
                long l = ab ^ 0x31E284BE3A44L;
                CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l);
                
                localPlayer = PacketFly.l.player;
                if (callSite == null) break block5;
            
                {
                    if (localPlayer == null) break block6;
                }
                localPlayer = PacketFly.l.player;
            }
            localPlayer.setDeltaMovement(Vec3.ZERO);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
        long l;
        long l2;
        block49: {
            boolean bl;
            block50: {
                boolean bl2;
                l2 = ab ^ 0x2B43A6F31B2AL;
                l = l2 ^ 0x7565E7955143L;
                CallSite callSite = ZkmStringPool.a("r", (long)2774479401472182640L, (long)l2);
                
                bl2 = moduleState10.c instanceof ClientboundPlayerPositionPacket;
            
                {
                    if (!bl2) return;
                }
                boolean bl3 = PacketFly.l.gui.screen() instanceof LevelLoadingScreen;
                
                if (bl3) {
                    this.J = 0;
                    return;
                }
            
                clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)moduleState10.c;
                
                
                if (!PacketFly.l.player.isAlive()) break block49;
            
            
                {
                    if (this.J > 0) break block50;
                }
                this.J = (int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2728770531346527506L, (long)l2);
                break block49;
            }
            
            
            if (this.z.a() == FactorFastMode.Setback) break block49;
        
        
            {
                boolean bl4 = PacketFly.l.level.hasChunk(SectionPos.posToSectionCoord((double)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().x), SectionPos.posToSectionCoord((double)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().z));
                if (!bl4) break block49;
            }
            boolean bl5 = this.N.containsKey((int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2728770531346527506L, (long)l2));
            if (!bl5) break block49;
            Vec3 vec3 = (Vec3)this.N.get((int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2728770531346527506L, (long)l2));
            
            
            if (vec3.x != ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().x) break block49;
        
        
            {
                double d = vec3.y - ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().y;
                if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) != false) break block49;
            }
            
            
            double d = vec3.z - ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().z;
            if ((d == 0.0 ? 0 : (d > 0.0 ? 1 : -1)) != false) break block49;
        
            this.N.remove((int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2728770531346527506L, (long)l2));
            moduleState10.a(new Object[0]);
            bl = this.F.a();
        
            
            if (!bl) return;
            PacketFly.l.player.setPos(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().x, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().y, ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2761842337931373561L, (long)l2).position().z);
            return;
        
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = clientboundPlayerPositionPacket;
        PacketHelper6.a(objectArray);
        this.J = (int)ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)2728770531346527506L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        PacketFly packetFly;
        long l;
        block59: {
            FactorFastMode factorFastMode;
            Enum enum_;
            block54: {
                double d;
                double d2;
                Vec3 vec3;
                Vec3 vec32;
                int n;
                long l2;
                block56: {
                    block55: {
                        l = ab ^ 0x1563DC66E102L;
                        l2 = l ^ 0x392FBB50D092L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2546556407072246952L, (long)l);
                        
                        if (this.z.a() != FactorFastMode.Slow) break block54;
                    
                        double d3 = this.A.a(new Object[0]);
                        n = (int)Math.floor(d3);
                        double d4 = d3 - (double)n;
                        
                        if (!(Math.random() < d4)) break block55;
                    
                        ++n;
                    }
                    
                    
                    if (!this.B.a().booleanValue()) break block56;
                
                
                    {
                        if (this.S != 1) break block56;
                    }
                    ++n;
                }
                for (int i = 1; i <= n; ++i) {
                    block58: {
                        block57: {
                            PacketFly packetFly2;
                            
                            
                            packetFly2 = this;
                        
                        
                            {
                                if (packetFly2.F.a().booleanValue()) break block57;
                            }
                            PacketFly.l.player.setDeltaMovement(this.W, this.X, this.Y);
                        }
                        Object[] objectArray = new Object[5];
                        objectArray[4] = true;
                        objectArray[3] = l2;
                        objectArray[2] = this.Y;
                        objectArray[1] = this.X;
                        objectArray[0] = this.W;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2588767256789470811L, (long)l);
                        
                        
                        if (this.E.a() == TickSpeedMode.Tick) break block58;
                    
                    
                        {
                            if (this.E.a() != TickSpeedMode.Both) continue;
                        }
                    }
                    
                    if (this.S != 0) continue;
                    break;
                
                }
                this.W = PacketFly.l.player.getDeltaMovement().x();
                this.X = PacketFly.l.player.getDeltaMovement().y();
                
                Vec3 vec33;
                this.Y = PacketFly.l.player.getDeltaMovement().z();
                ModuleState17 moduleState172 = moduleState17;
                vec32 = vec33;
                vec3 = vec33;
                d2 = 0.0;
                d = PacketFly.l.options.keyJump.isDown() ? 0.05 : 0.0;
            
                vec32(d2, d, 0.0);
                moduleState172.e = vec3;
                return;
            }
            
            enum_ = this.z.a();
            factorFastMode = FactorFastMode.Setback;
        
            
            if (enum_ == factorFastMode) break block59;
        
            {
                if (this.J > 0) break block59;
            }
            return;
        }
        
        moduleState17.e = this.F.a() != false ? Vec3.ZERO : new Vec3(this.W, this.X, this.Y);
    
        
        packetFly = this;
    
        {
            if (packetFly.H.a() == SlowFastMode.Off) return;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2502889700832448786L, (long)l) == false) return;
        PacketFly.l.player.noPhysics = true;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 var1_1) {
        block17: {
            var2_2 = PacketFly.ab ^ 45302009505107L;
            var4_3 = ZkmStringPool.a("r", (long)1799729151746209545L, (long)var2_2);
            
            v0 = var1_1.c instanceof ServerboundMovePlayerPacket;
        
            {
                if (v0 == false) return;
                v4 = var1_1.c instanceof ServerboundMovePlayerPacket.Pos;
            }
            if (!v4) ** GOTO lbl38
            var5_4 = (ServerboundMovePlayerPacket)var1_1.c;
            
            v5 = this.M.contains(var5_4);
        
            {
                if (!v5) ** GOTO lbl31
            }
            this.M.remove(var5_4);
            
            break block17;
lbl31:
            // 1 sources

            var1_1.a(new Object[0]);
        
        }
        
        return;
lbl38:
        // 1 sources

        v9 = var1_1;
    
        v9.a(new Object[0]);
    }

    @EventHandler
    public void a(ModuleState19 moduleState19) {
        moduleState19.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        ab = 76294218726340L;
        db = new HashMap(13);
        long l = ab ^ 0x3A806AAAB8C2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6559245422434767145L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                lb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new PacketFly();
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

