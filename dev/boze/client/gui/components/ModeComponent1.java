/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge
 *  net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CrosshairElevatorMode;
import dev.boze.client.enums.PearlWindMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent10;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.BozePearlCatchTaskHelper;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.EntityHelper7;
import dev.boze.client.utils.PacketHelper2;
import dev.boze.client.utils.VectorHelper11;
import dev.boze.client.utils.access.ClientAccessor16;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData41;
import dev.boze.client.utils.data.CollectionHolder2;
import dev.boze.client.utils.data.DataRecord4;
import dev.boze.client.utils.data.DataRecord5;
import dev.boze.client.utils.state.DoubleState7;
import dev.boze.client.utils.state.LongState22;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ModeComponent1
implements MinecraftAccessor {
    private final ClientAccessor16 a;
    private static final LongState22 b;
    private final PacketHelper2 c = new PacketHelper2();
    private final BozePearlCatchTaskHelper d = new BozePearlCatchTaskHelper();
    private final Set e = new HashSet();
    private DataRecord5 f;
    private Vec3 g;
    private int h = 1;
    private int i;
    private ClientLevel j;
    private boolean k;
    private final Set m = new HashSet();
    private final Set n = new HashSet();
    private PearlWindMode o;
    private int p;
    private int q = -1;
    private LongState22 r;
    private LongState22 s;
    private String t;
    private String u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;
    private int A = -1;
    private Vec3 B;
    private long C;
    private double D = -1.0;
    private int E = -1;
    private double F = -1.0;
    private int G = -1;
    private double H;
    private double I;
    private int J = -1;
    private int K = -1;
    private DataRecord4 L;
    private Vec3 M;
    private Vec3 N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S = -1;
    private Vec3 T;
    private Vec3 U;
    private Vec3 V;
    private Vec3 W;
    private Vec3 X;
    private Vec3 Y;
    private LongState22 Z;
    private List aa;
    private int ab = -1;
    private int ac = -1;
    private boolean ad;
    private int ae = -1;
    private int af;
    private Vec3 ag;
    private volatile Vec3 ah;
    private volatile int ai = -1;
    private double aj;
    private boolean ak;
    private boolean al;
    private DataRecord4 am;
    private int an;
    private Vec3 ao;
    private Vec3 ap;
    private int aq = -1;
    private int ar;
    private int as;
    private int at = -1;
    private Vec3 au;
    private Vec3 av;
    private LongState22 aw;
    private Vec3 ax;
    private int ay = -1;
    private List az;
    private int aA = -1;
    private int aB = -1;
    private double aC;
    private int aD;
    private Vec3 aE;
    private Vec3 aF;
    private Vec3 aG;
    private int aH = -1;
    private static final long bb;
    private static final Map eb;

    public ModeComponent1(ClientAccessor16 clientAccessor16) {
        this.a = clientAccessor16;
    }

    public static double a(Object[] objectArray) {
        double d;
        block15: {
            long l = (Long)objectArray[0];
            long l2 = (l = bb ^ l) ^ 0x3BEDA803D7A0L;
            Vec3 vec3 = new Vec3(0.0, 1.5, 0.0);
            double d2 = 0.0;
            double d3 = 1.0;
            while (d3 <= 32.0) {
                double d4;
                double d5;
                block19: {
                    int n;
                    block16: {
                        int n2 = Math.min(0, Math.max(0, (int)Math.ceil(d3) + 0));
                        int n3 = Math.min(n2 - 1, Math.min(0, Math.max(4, (int)Math.ceil(d3 / 3.0))));
                        d = 0.0;
                        if (l <= 0L) break block15;
                        double d6 = d;
                        int n4 = 0;
                        block8: while (true) {
                            int n5 = n4;
                            int n6 = n3;
                            block9: while (n5 <= n6) {
                                n = 1;
                                if (l < 0L) break block16;
                                int n7 = n;
                                do {
                                    block18: {
                                        block17: {
                                            try {
                                                if (n7 > n2) break;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3637862823749248250L, (long)l);
                                                }
                                                catch (RuntimeException runtimeException2) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3637862823749248250L, (long)l);
                                                }
                                            }
                                            n5 = n7;
                                            n6 = n4;
                                            if (l <= 0L) continue block9;
                                            if (n5 > n6) break block17;
                                            break block18;
                                        }
                                        Object[] objectArray2 = new Object[4];
                                        objectArray2[3] = n7;
                                        objectArray2[2] = l2;
                                        objectArray2[1] = vec3;
                                        objectArray2[0] = Vec3.ZERO;
                                        double d7 = ((Vec3)ZkmStringPool.a("r", (Object)objectArray2, (long)3679355650861274316L, (long)l)).y;
                                        Object[] objectArray3 = new Object[4];
                                        objectArray3[3] = n7 - 1;
                                        objectArray3[2] = l2;
                                        objectArray3[1] = vec3;
                                        objectArray3[0] = Vec3.ZERO;
                                        double d8 = ((Vec3)ZkmStringPool.a("r", (Object)objectArray3, (long)3679355650861274316L, (long)l)).y;
                                        double d9 = 1.5 * (double)(n7 - n4);
                                        double d10 = 1.5 * (double)(n7 - 1 - n4);
                                        try {
                                            if (l <= 0L) continue;
                                            if (!(d10 < d8) || !(d9 >= d7)) break block18;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)3637862823749248250L, (long)l);
                                        }
                                        d6 = Math.max(d6, d7);
                                        if (l >= 0L) break;
                                    }
                                    ++n7;
                                } while (l >= 0L);
                                ++n4;
                                if (l > 0L) continue block8;
                            }
                            break;
                        }
                        d5 = d6;
                        d4 = d3;
                        if (l <= 0L) break block19;
                        double d11 = d5 - d4;
                        n = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                    }
                    if (n >= 0) {
                        d2 = d3;
                    }
                    d5 = d3;
                    d4 = 0.5;
                }
                d3 = d5 + d4;
                if (l >= 0L) continue;
            }
            d = d2 + 1.62 + -0.1;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        ModeComponent1 modeComponent1;
        LongState22 longState22;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                longState22 = (LongState22)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4407403719141061957L, (long)l);
                try {
                    modeComponent1 = this;
                    if (callSite != false) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4501504006867544319L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-4501504006867544319L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-4501504006867544319L, (long)l);
                        }
                    }
                }
                {
                    modeComponent1.s = longState22;
                    if (longState22 != null) break block8;
                }
                ((ClientComponent10)((Object)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-4479887496948036129L, (long)l))).b(new Object[0]);
                return;
            }
            modeComponent1 = this;
        }
        ((ClientComponent10)((Object)ZkmStringPool.a("\u00fd", (Object)modeComponent1.a, (Object)new Object[0], (long)-4479887496948036129L, (long)l))).a(new Object[]{ZkmStringPool.a("\u00fd", (Object)longState22, (long)-4477192843605738497L, (long)l)});
    }

    public boolean a(Object[] objectArray) {
        return this.ad;
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        try {
            bl = this.o != null;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8396013047789724163L, (long)l);
        }
        return bl;
    }

    public boolean c(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        try {
            bl = this.o == PearlWindMode.Watch;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)3810723332303970916L, (long)l);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        DataRecord4 dataRecord4;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6772191051994240405L, (long)l);
            try {
                dataRecord4 = this.L;
                if (callSite != false) break block7;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)6821009215512315951L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6821009215512315951L, (long)l);
                }
            }
            {
                if (dataRecord4 != null) return true;
            }
            dataRecord4 = this.am;
        }
        try {
            if (dataRecord4 == null) return false;
            return true;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6821009215512315951L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String a(Object[] objectArray) {
        PearlWindMode pearlWindMode;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8560603781658590884L, (long)l);
                try {
                    pearlWindMode = this.o;
                    if (callSite != false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8475756456054170394L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8475756456054170394L, (long)l);
                    }
                }
                if (pearlWindMode != null) break block6;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
            }
            pearlWindMode = this.o;
        }
        String string = pearlWindMode.name();
        return string;
    }

    public int a(Object[] objectArray) {
        return this.p;
    }

    public boolean e(Object[] objectArray) {
        return this.k;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean f(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        block5: {
            boolean bl;
            l10 = (Long)objectArray[0];
            long l11 = l10 = bb ^ l10;
            long l12 = l11 ^ 0x34820A278F6BL;
            long l13 = l11 ^ 0x7B09938CEF1FL;
            l9 = l11 ^ 0x6C1310C7DA73L;
            l8 = l11 ^ 0x473C05FE3E0L;
            l7 = l11 ^ 0x57DEF6B0E644L;
            l6 = l11 ^ 0x4DAF1FB56A4CL;
            l5 = l11 ^ 0xD02D166BFCCL;
            l4 = l11 ^ 0x2199872B1EEL;
            l3 = l11 ^ 0x3462A7B7F012L;
            l2 = l11 ^ 0x1D9D7468BE6EL;
            l = l11 ^ 0x441B8DA6820CL;
            CallSite callSite = ZkmStringPool.a("r", (long)2730531566789160330L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            ZkmStringPool.a("\u00fd", (Object)this.d, (Object)objectArray2, (long)2823688594754532163L, (long)l10);
            this.e.clear();
            this.f = null;
            CallSite callSite2 = callSite;
            try {
                this.g = null;
                this.h = 1;
                this.i = 0;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                bl = ClientComponent80.a(objectArray3);
                if (callSite2 != false) return bl;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)2789552953424375856L, (long)l10);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2789552953424375856L, (long)l10);
                }
            }
            if (bl) break block5;
            return false;
        }
        this.o = PearlWindMode.Pearl;
        this.j = ModeComponent1.l.level;
        this.k = false;
        this.p = 0;
        this.q = ModeComponent1.l.player.getInventory().getSelectedSlot();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l8;
        this.r = new LongState22(GhostRotations.x.d(objectArray4), GhostRotations.x.c(objectArray5));
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = null;
        objectArray6[0] = l7;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)2377141301926458880L, (long)l10);
        this.t = null;
        this.u = null;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = -1;
        this.B = null;
        this.C = System.nanoTime();
        this.D = -1.0;
        this.E = -1;
        this.F = -1.0;
        this.G = -1;
        this.H = 0.0;
        this.I = 0.0;
        this.J = -1;
        this.K = -1;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)2676258029016986654L, (long)l10);
        this.L = null;
        this.O = 1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.T = null;
        this.U = null;
        this.V = null;
        this.S = -1;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.ab = -1;
        this.ac = -1;
        this.ad = false;
        this.aq = -1;
        this.ae = -1;
        this.af = 0;
        this.ag = null;
        this.ah = null;
        this.ai = -1;
        this.aj = 0.0;
        this.ak = false;
        this.al = false;
        this.am = null;
        this.ar = 0;
        this.as = 0;
        this.at = -1;
        this.au = null;
        this.av = null;
        this.aw = null;
        this.ax = null;
        this.ay = -1;
        this.az = null;
        this.aA = -1;
        this.aB = -1;
        this.aC = 0.0;
        this.aD = -1;
        this.aE = null;
        this.aF = null;
        this.aG = null;
        this.aH = -1;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = ModeComponent1.l.player.onGround();
        objectArray8[0] = ModeComponent1.l.player.position();
        ZkmStringPool.a("\u00fd", (Object)this.c, (Object)objectArray8, (long)2628148676253592269L, (long)l10);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l6;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)2748539913918052456L, (long)l10);
        Object[] objectArray10 = new Object[8];
        objectArray10[0] = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)2858653729973102291L, (long)l10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l9;
        objectArray10[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)2743635050990712621L, (long)l10);
        objectArray10[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2702173466153820467L, (long)l10);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l4;
        objectArray10[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)2778070815100526682L, (long)l10);
        objectArray10[4] = 4.0;
        objectArray10[5] = (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)2599940812941919013L, (long)l10);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l3;
        objectArray10[6] = ClientComponent11.b(objectArray13);
        objectArray10[7] = DoubleState7.a;
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = objectArray10;
        objectArray14[1] = "start: mode %s, ray %s, window %.1f to %.1f, offset %.1f, extrapolate %s, mouse count %.3f deg, frame %.1f ms";
        objectArray14[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)2685010756057253815L, (long)l10);
        return true;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x6F43F5AD852EL;
        long l4 = l2 ^ 0xC1F093AEC01L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this.d, (Object)objectArray2, (long)3272597477062113542L, (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = null;
        objectArray3[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)3078235267353967685L, (long)l);
        this.o = null;
        this.j = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        String string;
        ModeComponent1 modeComponent1;
        boolean bl;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block5: {
            block6: {
                int n;
                block7: {
                    int n2;
                    Object[] objectArray3;
                    l5 = (Long)objectArray[0];
                    long l6 = l5 = bb ^ l5;
                    long l7 = l6 ^ 0x78BACC232D10L;
                    l4 = l6 ^ 0x43FAA2763F7FL;
                    l3 = l6 ^ 0x48B276838B83L;
                    l2 = l6 ^ 0x755DF8DB83E4L;
                    l = l6 ^ 0x3044A47FAA1CL;
                    bl = this.ad;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6361512638464228221L, (long)l5);
                    try {
                        modeComponent1 = this;
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.c>";
                        Object[] objectArray4 = new Object[2];
                        objectArray3 = objectArray4;
                        objectArray2 = objectArray4;
                        n2 = 0;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l7;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6432156893124104883L, (long)l5);
                        if (callSite == false) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6483717428603719549L, (long)l5);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6483717428603719549L, (long)l5);
                        }
                    }
                    {
                        objectArray3[n2] = object;
                        objectArray3 = objectArray2;
                        objectArray2 = objectArray2;
                        n2 = 1;
                        n = bl;
                        if (l5 < 0L) break block6;
                        if (n == false) break block7;
                    }
                    object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.c>";
                    break block5;
                }
                n = 13183;
            }
            object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.c>";
        }
        objectArray3[n2] = object;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = objectArray2;
        objectArray6[1] = string;
        objectArray6[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray6, (long)-6489583747603249404L, (long)l5);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6380851891272302854L, (long)l5);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6350838409078705860L, (long)l5);
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = bl;
        objectArray9[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray9, (long)-6445648644330957844L, (long)l5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var2_2 = ModeComponent1.bb ^ var2_2;
        this.m.clear();
        v0 = ZkmStringPool.a("r", (long)-6440760521077887245L, (long)var2_2);
        this.n.clear();
        var4_3 = v0;
        for (Entity var6_5 : ModeComponent1.l.level.entitiesForRendering()) {
            block14: {
                block12: {
                    block13: {
                        try {
                            v1 = var6_5 instanceof ThrownEnderpearl;
                            v2 = var4_3;
                            if (var2_2 > 0L) {
                                if (v2 != false) break block12;
                            }
                            ** GOTO lbl29
                        }
                        catch (RuntimeException v3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-6498867771177176247L, (long)var2_2);
                            }
                            catch (RuntimeException v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-6498867771177176247L, (long)var2_2);
                            }
                        }
                        {
                            if (!v1) break block13;
                        }
                        this.m.add(var6_5.getId());
                    }
                    v1 = var6_5 instanceof WindCharge;
                }
                try {
                    v2 = var4_3;
lbl29:
                    // 2 sources

                    if (v2 != false) break block14;
                }
                catch (RuntimeException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-6498867771177176247L, (long)var2_2);
                    }
                    catch (RuntimeException v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-6498867771177176247L, (long)var2_2);
                    }
                }
                {
                    if (!v1) break block14;
                }
                v1 = this.n.add(var6_5.getId());
            }
            if (var4_3 == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        long l;
        long l2;
        block11: {
            l2 = (Long)objectArray[0];
            long l3 = l2 = bb ^ l2;
            long l4 = l3 ^ 0x464CD5797131L;
            long l5 = l3 ^ 0x2E36CFFC1FE8L;
            l = l3 ^ 0x257F5B948F54L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3092953965528769155L, (long)l2);
            try {
                if (callSite != false) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3008071815748615993L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-3008071815748615993L, (long)l2);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-3008071815748615993L, (long)l2);
                    }
                }
            }
            {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (ClientComponent80.a(objectArray2) && (l2 < 0L || ModeComponent1.l.level == this.j)) break block11;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3092177327010110338L, (long)l2);
            return;
        }
        try {
            if (l2 <= 0L) return;
            if (ClientComponent81.s) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-3008071815748615993L, (long)l2);
        }
        ++this.p;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-3080659499825878889L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block49: {
            block50: {
                block55: {
                    block51: {
                        block52: {
                            block54: {
                                block47: {
                                    block48: {
                                        block53: {
                                            block45: {
                                                block46: {
                                                    block44: {
                                                        block43: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = ModeComponent1.bb ^ var2_2;
                                                            var4_3 = v0 ^ 27805481628093L;
                                                            var6_4 = v0 ^ 102961160205667L;
                                                            var8_5 = v0 ^ 88749140718329L;
                                                            var10_6 = v0 ^ 36048408920346L;
                                                            var12_7 = v0 ^ 134230802536594L;
                                                            var14_8 = v0 ^ 6073809446156L;
                                                            var16_9 = v0 ^ 94201111160031L;
                                                            var19_10 = this.ah;
                                                            var18_11 = ZkmStringPool.a("r", (long)6571567925009322844L, (long)var2_2);
                                                            try {
                                                                if (var19_10 == null) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (RuntimeException v1) {
                                                                throw ZkmStringPool.a("r", (Object)v1, (long)6368184887894937318L, (long)var2_2);
                                                            }
                                                            var20_12 = this.ai;
                                                            try {
                                                                this.ah = null;
                                                                this.ai = -1;
                                                                v2 = this;
                                                                if (var2_2 <= 0L || var18_11 != false) break block43;
                                                            }
                                                            catch (RuntimeException v3) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v3, (long)6368184887894937318L, (long)var2_2);
                                                                }
                                                                catch (RuntimeException v4) {
                                                                    throw ZkmStringPool.a("r", (Object)v4, (long)6368184887894937318L, (long)var2_2);
                                                                }
                                                            }
                                                            {
                                                                if (v2.ad) ** GOTO lbl37
                                                            }
                                                            v2 = this;
                                                        }
                                                        try {
                                                            if (v2.W != null) break block44;
lbl37:
                                                            // 2 sources

                                                            return;
                                                        }
                                                        catch (RuntimeException v5) {
                                                            throw ZkmStringPool.a("r", (Object)v5, (long)6368184887894937318L, (long)var2_2);
                                                        }
                                                    }
                                                    var21_13 = Math.max(0, this.p - this.R);
                                                    v6 = new Object[3];
                                                    v6[2] = var21_13;
                                                    v6[1] = var19_10;
                                                    v6[0] = var14_8;
                                                    var22_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)6446789861277506503L, (long)var2_2);
                                                    try {
                                                        v7 = this.ag;
                                                        if (var18_11 != false) break block45;
                                                    }
                                                    catch (RuntimeException v8) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v8, (long)6368184887894937318L, (long)var2_2);
                                                        }
                                                        catch (RuntimeException v9) {
                                                            throw ZkmStringPool.a("r", (Object)v9, (long)6368184887894937318L, (long)var2_2);
                                                        }
                                                    }
                                                    {
                                                        if (v7 != null) break block46;
                                                    }
                                                    v10 = NaN;
                                                    break block53;
                                                }
                                                v7 = var19_10;
                                            }
                                            v10 = v7.distanceTo(this.ag);
                                        }
                                        var24_15 = v10;
                                        try {
                                            v11 = this.ax;
                                            if (var18_11 != false) break block47;
                                        }
                                        catch (RuntimeException v12) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v12, (long)6368184887894937318L, (long)var2_2);
                                            }
                                            catch (RuntimeException v13) {
                                                throw ZkmStringPool.a("r", (Object)v13, (long)6368184887894937318L, (long)var2_2);
                                            }
                                        }
                                        {
                                            if (v11 != null) break block48;
                                        }
                                        v14 = NaN;
                                        break block54;
                                    }
                                    v11 = var19_10;
                                }
                                v14 = v11.distanceTo(this.ax);
                            }
                            var26_16 = v14;
                            var28_17 = var19_10.distanceTo(ModeComponent1.l.player.position());
                            try {
                                v15 = new Object[]{};
                                v15[0] = var20_12;
                                v16 = new Object[2];
                                v16[1] = var19_10;
                                v16[0] = var8_5;
                                v15[1] = ZkmStringPool.a("r", (Object)v16, (long)6347532219668618908L, (long)var2_2);
                                v15[2] = var21_13;
                                v15[3] = (double)var22_14;
                                v15[4] = var24_15;
                                v15[5] = var26_16;
                                v15[0] = var28_17;
                                v15[0] = 2.0;
                                v17 = new Object[3];
                                v17[2] = v15;
                                v17[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>";
                                v17[0] = var10_6;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)6599249846708222305L, (long)var2_2);
                                cfr_temp_0 = var22_14 - 2.0;
                                v18 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                if (var2_2 < 0L || var18_11 != false) break block49;
                            }
                            catch (RuntimeException v19) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v19, (long)6368184887894937318L, (long)var2_2);
                                }
                                catch (RuntimeException v20) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v20, (long)6368184887894937318L, (long)var2_2);
                                    }
                                    catch (RuntimeException v21) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v21, (long)6368184887894937318L, (long)var2_2);
                                        }
                                        catch (RuntimeException v22) {
                                            throw ZkmStringPool.a("r", (Object)v22, (long)6368184887894937318L, (long)var2_2);
                                        }
                                    }
                                }
                            }
                            {
                                if (v18 /* !! */  > 0) break block50;
                                this.ad = true;
                                this.aq = this.p;
                                v23 = new Object[1];
                                v23[0] = var4_3;
                                ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v23, (long)6483472739340848533L, (long)var2_2);
                                v24 = new Object[2];
                                v24[1] = null;
                                v24[0] = var12_7;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)6785623506555046102L, (long)var2_2);
                                v25 = this;
                                v26 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>";
                                v27 = new Object[]{};
                                v27[0] = var21_13;
                                v27[1] = this.ay;
                                v28 = v27;
                                v29 = v27;
                                v30 = 2;
                                v31 = this.at;
                                v32 /* !! */  = var18_11;
                                if (var2_2 <= 0L) ** GOTO lbl149
                                if (v32 /* !! */  != false) ** GOTO lbl148
                            }
                            if (v31 < 0) {
                                v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>";
                            } else {
                                v31 = this.at;
lbl148:
                                // 2 sources

                                v32 /* !! */  = (CallSite)11392;
lbl149:
                                // 2 sources

                                v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>" + v31;
                            }
                            try {
                                v28[v30] = v33;
                                v34 = v29;
                                v35 = v29;
                                v36 = 3;
                                v37 = this;
                                v38 = new Object[2];
                                v38[1] = var16_9;
                                v39 = v38;
                                v38[0] = var19_10;
                                v40 = 6482624120277601296L;
                                v41 = var2_2;
                                if (var2_2 < 0L) break block51;
                                v34[v36] = (double)ZkmStringPool.a("\u00fd", (Object)v37, (Object)v39, (long)v40, (long)v41);
                                v34 = v35;
                                v35 = v35;
                                v36 = 4;
                                v42 = this;
                            }
                            catch (RuntimeException v43) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v43, (long)6368184887894937318L, (long)var2_2);
                                }
                                catch (RuntimeException v44) {
                                    throw ZkmStringPool.a("r", (Object)v44, (long)6368184887894937318L, (long)var2_2);
                                }
                            }
                            {
                                if (v42.ax != null) break block52;
                            }
                            v45 /* !! */  = (CallSite)NaN;
                            break block55;
                        }
                        v37 = this;
                        v46 = new Object[2];
                        v46[1] = var16_9;
                        v39 = v46;
                        v46[0] = this.ax;
                        v40 = 6482624120277601296L;
                        v41 = var2_2;
                    }
                    v45 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v37, (Object)v39, (long)v40, (long)v41);
                }
                v34[v36] = (double)v45 /* !! */ ;
                v35[5] = var26_16;
                v47 = new Object[3];
                v47[2] = v35;
                v47[1] = v26;
                v47[0] = var10_6;
                ZkmStringPool.a("\u00fd", (Object)v25, (Object)v47, (long)6599249846708222305L, (long)var2_2);
                return;
            }
            cfr_temp_1 = var28_17 - 2.0;
            v18 /* !! */  = (reference)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
        }
        try {
            if (v18 /* !! */  > 0) {
                v48 = new Object[2];
                v48[1] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>", new Object[]{var28_17});
                v48[0] = var6_4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v48, (long)6479346502162599131L, (long)var2_2);
                return;
            }
        }
        catch (RuntimeException v49) {
            throw ZkmStringPool.a("r", (Object)v49, (long)6368184887894937318L, (long)var2_2);
        }
        v50 = new Object[3];
        v50[2] = new Object[]{var28_17};
        v50[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.f>";
        v50[0] = var10_6;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v50, (long)6599249846708222305L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double b(Object[] objectArray) {
        long l;
        int n;
        Vec3 vec3;
        long l2;
        block23: {
            Vec3 vec32;
            block21: {
                block22: {
                    ModeComponent1 modeComponent1;
                    CallSite callSite;
                    block19: {
                        block20: {
                            l2 = (Long)objectArray[0];
                            vec3 = (Vec3)objectArray[1];
                            n = (Integer)objectArray[2];
                            l = (l2 = bb ^ l2) ^ 0x29927A55E5A0L;
                            callSite = ZkmStringPool.a("r", (long)9172634214247446309L, (long)l2);
                            try {
                                modeComponent1 = this;
                                if (callSite != false) break block19;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)8942194373008108191L, (long)l2);
                                }
                                catch (RuntimeException runtimeException2) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)8942194373008108191L, (long)l2);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)8942194373008108191L, (long)l2);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)8942194373008108191L, (long)l2);
                                        }
                                    }
                                }
                            }
                            {
                                if (modeComponent1.aa == null) break block20;
                                modeComponent1 = this;
                                if (l2 < 0L) break block19;
                            }
                            if (!modeComponent1.aa.isEmpty()) break block23;
                        }
                        modeComponent1 = this;
                    }
                    try {
                        vec32 = modeComponent1.W;
                        if (callSite != false) break block21;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)8942194373008108191L, (long)l2);
                        }
                        catch (RuntimeException runtimeException5) {
                            throw ZkmStringPool.a("r", (Object)runtimeException5, (long)8942194373008108191L, (long)l2);
                        }
                    }
                    {
                        if (vec32 != null) break block22;
                    }
                    return Double.MAX_VALUE;
                }
                vec32 = vec3;
            }
            double d = vec32.distanceTo(this.W);
            return d;
        }
        double d = Double.MAX_VALUE;
        int n2 = Math.max(1, n - 2);
        int n3 = Math.min(this.aa.size() - 1, n + 2);
        int n4 = n2;
        while (true) {
            if (n4 <= n3) {
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = vec3;
                objectArray2[2] = l;
                objectArray2[1] = (Vec3)this.aa.get(n4);
                objectArray2[0] = (Vec3)this.aa.get(n4 - 1);
                d = Math.min(d, (double)ZkmStringPool.a("r", (Object)objectArray2, (long)9062271200798534815L, (long)l2));
                ++n4;
                continue;
            }
            if (l2 >= 0L) break;
        }
        return d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static double c(Object[] objectArray) {
        double d;
        double d2;
        Vec3 vec3;
        Vec3 vec32;
        Vec3 vec33;
        block5: {
            double d3;
            block6: {
                vec33 = (Vec3)objectArray[0];
                Vec3 vec34 = (Vec3)objectArray[1];
                long l = (Long)objectArray[2];
                vec32 = (Vec3)objectArray[3];
                l = bb ^ l;
                vec3 = vec34.subtract(vec33);
                CallSite callSite = ZkmStringPool.a("r", (long)-7386445645255034294L, (long)l);
                d3 = vec3.lengthSqr();
                try {
                    d2 = d3;
                    d = 1.0E-9;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7436434202911191478L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7436434202911191478L, (long)l);
                    }
                }
                if (!(d2 < d)) break block6;
                return vec32.distanceTo(vec33);
            }
            d2 = 0.0;
            d = Math.min(1.0, vec32.subtract(vec33).dot(vec3) / d3);
        }
        double d4 = Math.max(d2, d);
        return vec32.distanceTo(vec33.add(vec3.scale(d4)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        block22: {
            block21: {
                block20: {
                    block19: {
                        block18: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (ModuleState10)var1_1[1];
                            var3_2 = ModeComponent1.bb ^ var3_2;
                            var5_4 = ZkmStringPool.a("r", (long)-6878139277698209563L, (long)var3_2);
                            try {
                                v0 = this;
                                if (var5_4 != false) break block18;
                            }
                            catch (RuntimeException v1) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v1, (long)-6640205139970362017L, (long)var3_2);
                                }
                                catch (RuntimeException v2) {
                                    throw ZkmStringPool.a("r", (Object)v2, (long)-6640205139970362017L, (long)var3_2);
                                }
                            }
                            {
                                if (v0.o == null) ** GOTO lbl31
                            }
                            v0 = this;
                        }
                        try {
                            if (var3_2 < 0L || var5_4 != false) break block19;
                        }
                        catch (RuntimeException v3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-6640205139970362017L, (long)var3_2);
                            }
                            catch (RuntimeException v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-6640205139970362017L, (long)var3_2);
                            }
                        }
                        {
                            if (v0.ad) ** GOTO lbl31
                        }
                        v0 = this;
                    }
                    try {
                        if (v0.W != null) break block20;
lbl31:
                        // 3 sources

                        return;
                    }
                    catch (RuntimeException v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-6640205139970362017L, (long)var3_2);
                    }
                }
                var7_5 = var2_3.c;
                try {
                    v6 = var7_5;
                    if (var5_4 != false) break block21;
                }
                catch (RuntimeException v7) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-6640205139970362017L, (long)var3_2);
                    }
                    catch (RuntimeException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-6640205139970362017L, (long)var3_2);
                    }
                }
                {
                    if (!(v6 instanceof ClientboundPlayerPositionPacket)) break block22;
                }
                v6 = var7_5;
            }
            var6_6 = (ClientboundPlayerPositionPacket)v6;
            this.ah = ZkmStringPool.a("\u00fd", (Object)var6_6, (long)-6858284423756894849L, (long)var3_2).position();
            this.ai = (int)ZkmStringPool.a("\u00fd", (Object)var6_6, (long)-6676313728878759020L, (long)var3_2);
        }
    }

    public void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ModuleState11 moduleState11 = (ModuleState11)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x31A2E10CB4C2L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = moduleState11.c;
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.c, (Object)objectArray2, (long)5926528019454180629L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        block90: {
            block91: {
                block92: {
                    block89: {
                        block88: {
                            block87: {
                                block79: {
                                    block80: {
                                        block85: {
                                            block86: {
                                                block83: {
                                                    block84: {
                                                        block82: {
                                                            block81: {
                                                                block78: {
                                                                    var3_2 = (Long)var1_1[0];
                                                                    var2_3 = (EntityHelper5)var1_1[1];
                                                                    v0 = var3_2 = ModeComponent1.bb ^ var3_2;
                                                                    var5_4 = v0 ^ 64504289841493L;
                                                                    var7_5 = v0 ^ 94379719566784L;
                                                                    var9_6 = v0 ^ 32792637400033L;
                                                                    var11_7 = v0 ^ 139294245520499L;
                                                                    var13_8 = v0 ^ 108740332053971L;
                                                                    var15_9 = v0 ^ 7225498148180L;
                                                                    var17_10 = v0 ^ 3480132084210L;
                                                                    var19_11 = v0 ^ 74229561699894L;
                                                                    var21_12 = ZkmStringPool.a("r", (long)-298708899415280716L, (long)var3_2);
                                                                    try {
                                                                        v1 = this.o;
                                                                        if (var21_12 != false) break block78;
                                                                    }
                                                                    catch (RuntimeException v2) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v2, (long)-538050923152298482L, (long)var3_2);
                                                                        }
                                                                        catch (RuntimeException v3) {
                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)-538050923152298482L, (long)var3_2);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v1 == null) return;
                                                                    }
                                                                    v1 = this.o;
                                                                }
                                                                try {
                                                                    if (v1 == PearlWindMode.Pearl) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (RuntimeException v4) {
                                                                    throw ZkmStringPool.a("r", (Object)v4, (long)-538050923152298482L, (long)var3_2);
                                                                }
                                                                var23_13 = var2_3.b;
                                                                try {
                                                                    v5 = var23_13 instanceof ThrownEnderpearl;
                                                                    if (var21_12 != false) break block79;
                                                                    if (v5 == 0) break block80;
                                                                }
                                                                catch (RuntimeException v6) {
                                                                    throw ZkmStringPool.a("r", (Object)v6, (long)-538050923152298482L, (long)var3_2);
                                                                }
                                                                var22_15 = (ThrownEnderpearl)var23_13;
                                                                try {
                                                                    v5 = this.ab;
                                                                    v7 /* !! */  = var21_12;
                                                                    if (var3_2 >= 0L) {
                                                                        if (v7 /* !! */  != false) break block79;
                                                                    }
                                                                    ** GOTO lbl61
                                                                }
                                                                catch (RuntimeException v8) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v8, (long)-538050923152298482L, (long)var3_2);
                                                                    }
                                                                    catch (RuntimeException v9) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v9, (long)-538050923152298482L, (long)var3_2);
                                                                        }
                                                                        catch (RuntimeException v10) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v10, (long)-538050923152298482L, (long)var3_2);
                                                                            }
                                                                            catch (RuntimeException v11) {
                                                                                throw ZkmStringPool.a("r", (Object)v11, (long)-538050923152298482L, (long)var3_2);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    v7 /* !! */  = (CallSite)-1;
lbl61:
                                                                    // 2 sources

                                                                    if (v5 != v7 /* !! */ ) break block80;
                                                                    v12 = this;
                                                                    if (var3_2 < 0L) break block81;
                                                                }
                                                                if (v12.W == null) break block80;
                                                                v12 = this;
                                                            }
                                                            try {
                                                                if (v12.m.contains(var22_15.getId()) != false) return;
                                                            }
                                                            catch (RuntimeException v13) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v13, (long)-538050923152298482L, (long)var3_2);
                                                                }
                                                                catch (RuntimeException v14) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v14, (long)-538050923152298482L, (long)var3_2);
                                                                    }
                                                                    catch (RuntimeException v15) {
                                                                        throw ZkmStringPool.a("r", (Object)v15, (long)-538050923152298482L, (long)var3_2);
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                v16 = var22_15;
                                                                if (var3_2 <= 0L) break block82;
                                                                if (v16.getOwner() != ModeComponent1.l.player) return;
                                                            }
                                                            v16 = var22_15;
                                                        }
                                                        try {
                                                            if (v16.position().distanceToSqr(this.W) > 4.0) {
                                                                return;
                                                            }
                                                        }
                                                        catch (RuntimeException v17) {
                                                            throw ZkmStringPool.a("r", (Object)v17, (long)-538050923152298482L, (long)var3_2);
                                                        }
                                                        try {
                                                            this.ab = var22_15.getId();
                                                            this.ac = this.p;
                                                            if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-462194816129976083L, (long)var3_2) == CrosshairElevatorMode.Elevator) {
                                                                return;
                                                            }
                                                        }
                                                        catch (RuntimeException v18) {
                                                            throw ZkmStringPool.a("r", (Object)v18, (long)-538050923152298482L, (long)var3_2);
                                                        }
                                                        var23_14 = Math.max(0, var22_15.tickCount);
                                                        v19 = new Object[3];
                                                        v19[2] = var23_14;
                                                        v19[1] = var11_7;
                                                        v19[0] = var22_15.getDeltaMovement();
                                                        var24_16 = ZkmStringPool.a("r", (Object)v19, (long)-356069472779087808L, (long)var3_2);
                                                        v20 = new Object[4];
                                                        v20[3] = var23_14;
                                                        v20[2] = var15_9;
                                                        v20[1] = var24_16;
                                                        v20[0] = Vec3.ZERO;
                                                        var25_18 = var22_15.position().subtract((Vec3)ZkmStringPool.a("r", (Object)v20, (long)-433595676422939080L, (long)var3_2));
                                                        var26_19 = var24_16.subtract(this.Y);
                                                        var27_20 = ZkmStringPool.a("r", (Object)new Object[]{var26_19}, (long)-494376783940308527L, (long)var3_2);
                                                        try {
                                                            v21 = new Object[]{};
                                                            v21[0] = this.p - this.R;
                                                            v21[1] = var27_20;
                                                            v21[2] = var26_19.length();
                                                            v21[3] = (double)ZkmStringPool.a("\u00fd", (Object)var27_20, (Object)this.Z, (long)-317478942338005112L, (long)var3_2);
                                                            v21[4] = this.Z;
                                                            v21[5] = var25_18.distanceTo(this.W);
                                                            v22 = new Object[3];
                                                            v22[2] = v21;
                                                            v22[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                                                            v22[0] = var17_10;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-325071548693440119L, (long)var3_2);
                                                            v23 = this.am;
                                                        }
                                                        catch (RuntimeException v24) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v24, (long)-538050923152298482L, (long)var3_2);
                                                            }
                                                            catch (RuntimeException v25) {
                                                                throw ZkmStringPool.a("r", (Object)v25, (long)-538050923152298482L, (long)var3_2);
                                                            }
                                                        }
                                                        {
                                                            var28_21 = v23 != null ? ZkmStringPool.a("\u00fd", (Object)this.am, (long)-358700119217328337L, (long)var3_2) : ZkmStringPool.a("\u00fd", (Object)this.L, (long)-358700119217328337L, (long)var3_2);
                                                        }
                                                        try {
                                                            v26 = new Object[]{};
                                                            v26[0] = this.ab;
                                                            v26[1] = var23_14;
                                                            v26[2] = this.p - this.R;
                                                            v26[3] = var24_16;
                                                            v26[4] = (int)var28_21;
                                                            v27 = new Object[4];
                                                            v27[3] = (int)var28_21;
                                                            v27[2] = var15_9;
                                                            v27[1] = var24_16;
                                                            v27[0] = var25_18;
                                                            v28 = new Object[4];
                                                            v28[3] = (int)var28_21;
                                                            v28[2] = var15_9;
                                                            v28[1] = this.X;
                                                            v28[0] = this.W;
                                                            v26[5] = ZkmStringPool.a("r", (Object)v27, (long)-433595676422939080L, (long)var3_2).distanceTo((Vec3)ZkmStringPool.a("r", (Object)v28, (long)-433595676422939080L, (long)var3_2));
                                                            v29 = new Object[3];
                                                            v29[2] = v26;
                                                            v29[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                                                            v29[0] = var17_10;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-325071548693440119L, (long)var3_2);
                                                            v30 = this;
                                                            v31 = var21_12;
                                                            if (var3_2 >= 0L) {
                                                                if (v31 != false) break block83;
                                                            }
                                                            ** GOTO lbl219
                                                        }
                                                        catch (RuntimeException v32) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v32, (long)-538050923152298482L, (long)var3_2);
                                                            }
                                                            catch (RuntimeException v33) {
                                                                throw ZkmStringPool.a("r", (Object)v33, (long)-538050923152298482L, (long)var3_2);
                                                            }
                                                        }
                                                        {
                                                            if (ZkmStringPool.a("\u00fd", (Object)v30.a, (Object)new Object[0], (long)-420287991536263909L, (long)var3_2) == false) break block84;
                                                        }
                                                        v34 = new Object[2];
                                                        v35 = new Object[4];
                                                        v35[3] = (int)var28_21;
                                                        v35[2] = var15_9;
                                                        v35[1] = var24_16;
                                                        v35[0] = var25_18;
                                                        v36 = new Object[4];
                                                        v36[3] = (int)var28_21;
                                                        v36[2] = var15_9;
                                                        v36[1] = this.X;
                                                        v36[0] = this.W;
                                                        v34[0] = ZkmStringPool.a("r", (Object)v35, (long)-433595676422939080L, (long)var3_2).distanceTo((Vec3)ZkmStringPool.a("r", (Object)v36, (long)-433595676422939080L, (long)var3_2));
                                                        v34[1] = (int)var28_21;
                                                        v37 = new Object[3];
                                                        v37[2] = v34;
                                                        v37[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
                                                        v37[0] = var17_10;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-325071548693440119L, (long)var3_2);
                                                        v38 = new Object[1];
                                                        v38[0] = var7_5;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)-321576105463508554L, (long)var3_2);
                                                        return;
                                                    }
                                                    this.X = var24_16;
                                                    this.W = var25_18;
                                                    this.ak = true;
                                                    this.al = true;
                                                    v39 = new Object[1];
                                                    v39[0] = var19_11;
                                                    v40 = new Object[4];
                                                    v40[3] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)-399151382188832858L, (long)var3_2);
                                                    v40[2] = var9_6;
                                                    v40[1] = this.X;
                                                    v40[0] = this.W;
                                                    this.aa = ZkmStringPool.a("r", (Object)v40, (long)-89845037401025935L, (long)var3_2);
                                                    v30 = this;
                                                }
                                                try {
                                                    v31 = var21_12;
lbl219:
                                                    // 2 sources

                                                    if (v31 != false) break block85;
                                                }
                                                catch (RuntimeException v41) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v41, (long)-538050923152298482L, (long)var3_2);
                                                    }
                                                    catch (RuntimeException v42) {
                                                        throw ZkmStringPool.a("r", (Object)v42, (long)-538050923152298482L, (long)var3_2);
                                                    }
                                                }
                                                {
                                                    if (v30.o != PearlWindMode.Wind) break block86;
                                                }
                                                v43 = new Object[1];
                                                v43[0] = var5_4;
                                                ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v43, (long)-499389417861567107L, (long)var3_2);
                                                this.i = this.p;
                                                v44 = new Object[1];
                                                v44[0] = var13_8;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-447850187891589234L, (long)var3_2);
                                            }
                                            v30 = this;
                                        }
                                        v45 = new Object[1];
                                        v45[0] = var7_5;
                                        ZkmStringPool.a("\u00fd", (Object)v30, (Object)v45, (long)-321576105463508554L, (long)var3_2);
                                        return;
                                    }
                                    var23_13 = var2_3.b;
                                    try {
                                        v5 = var23_13 instanceof WindCharge;
                                    }
                                    catch (RuntimeException v46) {
                                        throw ZkmStringPool.a("r", (Object)v46, (long)-538050923152298482L, (long)var3_2);
                                    }
                                }
                                if (v5 == 0) return;
                                var22_15 = (WindCharge)var23_13;
                                try {
                                    v47 = this.at;
                                    v48 = var21_12;
                                    if (var3_2 > 0L) {
                                        if (v48 != false) break block87;
                                    }
                                    ** GOTO lbl272
                                }
                                catch (RuntimeException v49) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v49, (long)-538050923152298482L, (long)var3_2);
                                    }
                                    catch (RuntimeException v50) {
                                        throw ZkmStringPool.a("r", (Object)v50, (long)-538050923152298482L, (long)var3_2);
                                    }
                                }
                                {
                                    if (v47 < 0) return;
                                }
                                v47 = this.aA;
                            }
                            try {
                                if (var3_2 <= 0L) break block88;
                                v48 = var21_12;
lbl272:
                                // 2 sources

                                if (v48 != false) break block88;
                            }
                            catch (RuntimeException v51) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v51, (long)-538050923152298482L, (long)var3_2);
                                }
                                catch (RuntimeException v52) {
                                    throw ZkmStringPool.a("r", (Object)v52, (long)-538050923152298482L, (long)var3_2);
                                }
                            }
                            {
                                if (v47 != -1) return;
                            }
                            v47 = (int)this.n.contains(var22_15.getId());
                        }
                        try {
                            if (v47 != 0) return;
                        }
                        catch (RuntimeException v53) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v53, (long)-538050923152298482L, (long)var3_2);
                            }
                            catch (RuntimeException v54) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v54, (long)-538050923152298482L, (long)var3_2);
                                }
                                catch (RuntimeException v55) {
                                    throw ZkmStringPool.a("r", (Object)v55, (long)-538050923152298482L, (long)var3_2);
                                }
                            }
                        }
                        {
                            v56 = var22_15;
                            if (var3_2 < 0L || var21_12 != false) break block89;
                            if (v56.getOwner() != ModeComponent1.l.player) return;
                        }
                        v56 = var22_15;
                    }
                    try {
                        v57 = v56.position();
                        if (var3_2 <= 0L) break block90;
                        v58 = this.au;
                        if (var21_12 != false) break block91;
                    }
                    catch (RuntimeException v59) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v59, (long)-538050923152298482L, (long)var3_2);
                        }
                        catch (RuntimeException v60) {
                            throw ZkmStringPool.a("r", (Object)v60, (long)-538050923152298482L, (long)var3_2);
                        }
                    }
                    {
                        if (!(v57.distanceToSqr(v58) > 4.0)) break block92;
                        return;
                    }
                }
                this.aA = var22_15.getId();
                this.aB = this.p;
                this.aF = var22_15.getDeltaMovement();
                this.aE = var22_15.position().subtract(this.aF.scale((double)var22_15.tickCount));
                v61 = var22_15.getDeltaMovement();
                v58 = this.av;
            }
            v57 = v61.subtract(v58);
        }
        var23_13 = v57;
        var24_17 = ZkmStringPool.a("r", (Object)new Object[]{var23_13}, (long)-494376783940308527L, (long)var3_2);
        v62 = new Object[]{};
        v62[0] = this.p - this.at;
        v62[1] = var24_17;
        v62[2] = var23_13.length();
        v62[3] = (double)ZkmStringPool.a("\u00fd", (Object)var24_17, (Object)this.aw, (long)-317478942338005112L, (long)var3_2);
        v62[4] = this.aw;
        v62[5] = var22_15.position().distanceTo(this.au);
        v63 = new Object[3];
        v63[2] = v62;
        v63[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
        v63[0] = var17_10;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v63, (long)-325071548693440119L, (long)var3_2);
        v64 = new Object[3];
        v64[2] = new Object[]{this.aA, var22_15.tickCount, this.aF, this.aD};
        v64[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.i>";
        v64[0] = var17_10;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v64, (long)-325071548693440119L, (long)var3_2);
        v65 = new Object[1];
        v65[0] = var7_5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v65, (long)-321576105463508554L, (long)var3_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void j(Object[] var1_1) {
        block35: {
            block32: {
                block33: {
                    block34: {
                        block30: {
                            block31: {
                                block29: {
                                    block28: {
                                        block27: {
                                            var2_2 = (EntityHelper7)var1_1[0];
                                            var3_3 = (Long)var1_1[1];
                                            v0 = var3_3 = ModeComponent1.bb ^ var3_3;
                                            var5_4 = v0 ^ 111032451698275L;
                                            var7_5 = v0 ^ 22563213147520L;
                                            var9_6 = v0 ^ 54745525328278L;
                                            var11_7 = ZkmStringPool.a("r", (long)7469451401532157894L, (long)var3_3);
                                            try {
                                                v1 = this;
                                                if (var11_7 != false) break block27;
                                            }
                                            catch (RuntimeException v2) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v2, (long)7276236063824884348L, (long)var3_3);
                                                }
                                                catch (RuntimeException v3) {
                                                    throw ZkmStringPool.a("r", (Object)v3, (long)7276236063824884348L, (long)var3_3);
                                                }
                                            }
                                            {
                                                if (v1.o == null) return;
                                            }
                                            v1 = this;
                                        }
                                        try {
                                            v4 = v1.ad;
                                            v5 /* !! */  = var11_7;
                                            if (var3_3 > 0L) {
                                                if (v5 /* !! */  != false) break block28;
                                            }
                                            ** GOTO lbl39
                                        }
                                        catch (RuntimeException v6) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v6, (long)7276236063824884348L, (long)var3_3);
                                            }
                                            catch (RuntimeException v7) {
                                                throw ZkmStringPool.a("r", (Object)v7, (long)7276236063824884348L, (long)var3_3);
                                            }
                                        }
                                        {
                                            if (v4 != 0) return;
                                        }
                                        v4 = this.ab;
                                    }
                                    try {
                                        v5 /* !! */  = (CallSite)-1;
lbl39:
                                        // 2 sources

                                        if (v4 == v5 /* !! */ ) return;
                                    }
                                    catch (RuntimeException v8) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v8, (long)7276236063824884348L, (long)var3_3);
                                        }
                                        catch (RuntimeException v9) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v9, (long)7276236063824884348L, (long)var3_3);
                                            }
                                            catch (RuntimeException v10) {
                                                throw ZkmStringPool.a("r", (Object)v10, (long)7276236063824884348L, (long)var3_3);
                                            }
                                        }
                                    }
                                    {
                                        v11 = var2_2.b;
                                        if (var3_3 < 0L || var11_7 != false) break block29;
                                        if (v11 == null) return;
                                    }
                                    v11 = var2_2.b;
                                }
                                try {
                                    v12 = v11.getId();
                                    if (var3_3 <= 0L) break block30;
                                    v13 = this.ab;
                                    if (var11_7 != false) break block31;
                                    if (v12 != v13) {
                                        return;
                                    }
                                }
                                catch (RuntimeException v14) {
                                    throw ZkmStringPool.a("r", (Object)v14, (long)7276236063824884348L, (long)var3_3);
                                }
                                this.ae = this.p;
                                ++this.af;
                                this.ag = var2_2.b.position();
                                v15 = this.p;
                                v13 = this.R;
                            }
                            v12 = v15 - v13;
                        }
                        var12_8 = v12;
                        try {
                            v16 = this;
                            v17 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
                            v18 = new Object[]{};
                            v18[0] = var12_8;
                            v18[1] = this.af;
                            v18[2] = var2_2.c;
                            v18[3] = var2_2.d;
                            v18[4] = var2_2.b.tickCount;
                            v19 = new Object[2];
                            v19[1] = this.ag;
                            v19[0] = var5_4;
                            v18[5] = ZkmStringPool.a("r", (Object)v19, (long)7245379893341970950L, (long)var3_3);
                            v20 = new Object[3];
                            v20[2] = var12_8;
                            v20[1] = this.ag;
                            v20[0] = var9_6;
                            v18[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)7344717283788269405L, (long)var3_3);
                            v21 = v18;
                            v22 = v18;
                            v23 = 0;
                            v24 = this.at;
                            v25 /* !! */  = var11_7;
                            if (var3_3 < 0L) break block32;
                            if (v25 /* !! */  != false) break block33;
                        }
                        catch (RuntimeException v26) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v26, (long)7276236063824884348L, (long)var3_3);
                            }
                            catch (RuntimeException v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)7276236063824884348L, (long)var3_3);
                            }
                        }
                        {
                            if (v24 >= 0) break block34;
                        }
                        v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
                        break block35;
                    }
                    v24 = this.at;
                }
                v25 /* !! */  = (CallSite)23754;
            }
            v28 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>" + v24;
        }
        v21[v23] = v28;
        v29 = new Object[3];
        v29[2] = v22;
        v29[1] = v17;
        v29[0] = var7_5;
        ZkmStringPool.a("\u00fd", (Object)v16, (Object)v29, (long)7426165894986728955L, (long)var3_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        Minecraft minecraft;
        int n;
        block40: {
            int n2;
            int n3;
            block38: {
                CallSite callSite;
                long l;
                block39: {
                    long l2;
                    long l3;
                    int n4;
                    int n5;
                    int n6;
                    block35: {
                        ModeComponent1 modeComponent1;
                        block36: {
                            block37: {
                                int n7;
                                long l4;
                                block34: {
                                    ModeComponent1 modeComponent12;
                                    block33: {
                                        PearlWindMode pearlWindMode;
                                        long l5;
                                        block32: {
                                            l = (Long)objectArray[0];
                                            long l6 = l = bb ^ l;
                                            long l7 = l6 ^ 0x474F5CB849F0L;
                                            n6 = (int)(l7 >>> 32);
                                            n5 = (int)(l7 << 32 >>> 48);
                                            n4 = (int)(l7 << 48 >>> 48);
                                            l3 = l6 ^ 0x4D095CC70F82L;
                                            l2 = l6 ^ 0x4E1C8E3CF48BL;
                                            l4 = l6 ^ 0x7A69257B7F9DL;
                                            l5 = l6 ^ 0x56EFFA8B6BCL;
                                            callSite = ZkmStringPool.a("r", (long)-6079695098961206322L, (long)l);
                                            try {
                                                pearlWindMode = this.o;
                                                if (callSite != false) break block32;
                                                if (pearlWindMode == null) {
                                                    return;
                                                }
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                            }
                                            try {
                                                pearlWindMode = this.o;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                            }
                                        }
                                        try {
                                            if (pearlWindMode == PearlWindMode.Watch) {
                                                Object[] objectArray2 = new Object[1];
                                                objectArray2[0] = l5;
                                                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-6169748426735430955L, (long)l);
                                                return;
                                            }
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                        }
                                        modeComponent12 = this;
                                        try {
                                            if (callSite != false) break block33;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                            }
                                            catch (RuntimeException runtimeException2) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6272909706519445900L, (long)l);
                                            }
                                        }
                                        {
                                            if (modeComponent12.s == null) return;
                                        }
                                        modeComponent12 = this;
                                    }
                                    try {
                                        n7 = modeComponent12.ad;
                                        if (callSite != false) break block34;
                                        if (n7 != 0) {
                                            return;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                    }
                                    Object[] objectArray3 = new Object[4];
                                    objectArray3[3] = (int)((char)n4);
                                    objectArray3[2] = n5;
                                    objectArray3[1] = n6;
                                    objectArray3[0] = itemStack -> {
                                        boolean bl;
                                        long l = bb ^ 0x265A41802960L;
                                        try {
                                            bl = itemStack.getItem() == Items.WIND_CHARGE;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)3288796734588418850L, (long)l);
                                        }
                                        return bl;
                                    };
                                    n7 = ClientComponent118.c(objectArray3);
                                }
                                n = n7;
                                try {
                                    if (n != -1) break block35;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException3) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-6272909706519445900L, (long)l);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-6272909706519445900L, (long)l);
                                        }
                                    }
                                }
                                {
                                    modeComponent1 = this;
                                    if (callSite != false) break block36;
                                    if (modeComponent1.o == PearlWindMode.Pearl) break block37;
                                }
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = "wind waiting: no wind charges in the hotbar";
                                objectArray4[0] = l4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6123316479583748291L, (long)l);
                                return;
                            }
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = "No wind charges found";
                            objectArray5[0] = l2;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6290157226905746032L, (long)l);
                            modeComponent1 = this;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray6, (long)-6078335165263390003L, (long)l);
                        return;
                    }
                    if (this.o == PearlWindMode.Pearl) {
                        Object[] objectArray7 = new Object[4];
                        objectArray7[3] = (int)((char)n4);
                        objectArray7[2] = n5;
                        objectArray7[1] = n6;
                        objectArray7[0] = itemStack -> {
                            boolean bl;
                            long l = bb ^ 0x1E337E1D00F2L;
                            try {
                                bl = itemStack.getItem() == Items.ENDER_PEARL;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)303464512139711152L, (long)l);
                            }
                            return bl;
                        };
                        n = ClientComponent118.c(objectArray7);
                        try {
                            n3 = n;
                            n2 = -1;
                            if (callSite != false) break block38;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                            }
                            catch (RuntimeException runtimeException5) {
                                throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-6272909706519445900L, (long)l);
                            }
                        }
                        {
                            if (n3 != n2) break block39;
                        }
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = "No pearls found";
                        objectArray8[0] = l2;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6290157226905746032L, (long)l);
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-6078335165263390003L, (long)l);
                        return;
                    }
                }
                try {
                    minecraft = ModeComponent1.l;
                    if (callSite != false) break block40;
                    n3 = minecraft.player.getInventory().getSelectedSlot();
                    n2 = n;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6272909706519445900L, (long)l);
                }
            }
            if (n3 == n2) return;
            minecraft = l;
        }
        ((KeyBindingAccessor)minecraft.options.keyHotbarSlots[n]).setClickCount(1);
    }

    /*
     * Exception decompiling
     */
    public void l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [24[CATCHBLOCK], 25[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void m(Object[] var1_1) {
        block119: {
            block118: {
                block117: {
                    block116: {
                        block115: {
                            block114: {
                                block110: {
                                    block112: {
                                        block113: {
                                            block109: {
                                                block108: {
                                                    var4_2 = (ClientComponent8)var1_1[0];
                                                    var2_3 = (Long)var1_1[1];
                                                    v0 = var2_3 = ModeComponent1.bb ^ var2_3;
                                                    var5_4 = v0 ^ 114942979376992L;
                                                    var7_5 = v0 ^ 49080463709321L;
                                                    var9_6 = v0 ^ 124152382385966L;
                                                    var11_7 = v0 ^ 9155174887841L;
                                                    var13_8 = v0 ^ 122671785212894L;
                                                    var15_9 = v0 ^ 112719524166562L;
                                                    var17_10 = v0 ^ 8425975530646L;
                                                    var19_11 = v0 ^ 56976297994790L;
                                                    var21_12 = v0 ^ 35762496489536L;
                                                    var23_13 = v0 ^ 45317886523972L;
                                                    var25_14 = v0 ^ 131282917914515L;
                                                    var27_15 = v0 ^ 57483962314494L;
                                                    var29_16 = v0 ^ 42906602193784L;
                                                    var31_17 = v0 ^ 23031390700025L;
                                                    var33_18 = v0 ^ 400440244695L;
                                                    var35_19 = v0 ^ 9137898885691L;
                                                    var37_20 = v0 ^ 45522478353670L;
                                                    var39_21 = v0 ^ 56366646438920L;
                                                    var41_22 = v0 ^ 116134945125760L;
                                                    var43_23 = v0 ^ 115366448791384L;
                                                    var45_24 = v0 ^ 114204290838227L;
                                                    var47_25 = v0 ^ 136562886620420L;
                                                    var49_26 = v0 ^ 136490693761811L;
                                                    var51_27 = v0 ^ 21589866936902L;
                                                    var53_28 = ZkmStringPool.a("r", (long)-1348696625312248196L, (long)var2_3);
                                                    try {
                                                        v1 = this;
                                                    }
                                                    catch (RuntimeException v2) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v2, (long)-1370748791065363844L, (long)var2_3);
                                                        }
                                                        catch (RuntimeException v3) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v3, (long)-1370748791065363844L, (long)var2_3);
                                                            }
                                                            catch (RuntimeException v4) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v4, (long)-1370748791065363844L, (long)var2_3);
                                                                }
                                                                catch (RuntimeException v5) {
                                                                    throw ZkmStringPool.a("r", (Object)v5, (long)-1370748791065363844L, (long)var2_3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    {
                                                        if (v1.p <= 100) break block108;
                                                        v6 = this;
                                                        v7 = this.u == null ? "Could not throw the pearl" : "Could not throw the pearl: " + this.u;
                                                    }
                                                    v8 = new Object[2];
                                                    v8[1] = v7;
                                                    v8[0] = var31_17;
                                                    ZkmStringPool.a("\u00fd", (Object)v6, (Object)v8, (long)-1337276591776991167L, (long)var2_3);
                                                    return;
                                                }
                                                try {
                                                    try {
                                                        if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1303898783513006945L, (long)var2_3) != CrosshairElevatorMode.Elevator) break block109;
                                                    }
                                                    catch (RuntimeException v9) {
                                                        throw ZkmStringPool.a("r", (Object)v9, (long)-1370748791065363844L, (long)var2_3);
                                                    }
                                                    v10 = this;
                                                }
                                                catch (RuntimeException v11) {
                                                    throw ZkmStringPool.a("r", (Object)v11, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                                v12 = new Object[2];
                                                v12[1] = var4_2;
                                                v12[0] = var35_19;
                                                ZkmStringPool.a("\u00fd", (Object)v10, (Object)v12, (long)-1284158468381996588L, (long)var2_3);
                                                return;
                                            }
                                            var54_29 = ModeComponent1.l.player.getEyePosition();
                                            v13 = new Object[1];
                                            v13[0] = var7_5;
                                            var55_30 = ZkmStringPool.a("\u00fd", (Object)this.c, (Object)v13, (long)-1179491071087780832L, (long)var2_3);
                                            try {
                                                v14 = new Object[3];
                                                v14[2] = var19_11;
                                                v14[1] = var55_30;
                                                v14[0] = var54_29;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-1307450593736032894L, (long)var2_3);
                                                v15 = this;
                                            }
                                            catch (RuntimeException v16) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v16, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                                catch (RuntimeException v17) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v17, (long)-1370748791065363844L, (long)var2_3);
                                                    }
                                                    catch (RuntimeException v18) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v18, (long)-1370748791065363844L, (long)var2_3);
                                                        }
                                                        catch (RuntimeException v19) {
                                                            throw ZkmStringPool.a("r", (Object)v19, (long)-1370748791065363844L, (long)var2_3);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (v15.L == null) ** GOTO lbl118
                                                cfr_temp_0 = var54_29.distanceToSqr(this.M) - 0.0025000000000000005;
                                                if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) > 0) ** GOTO lbl118
                                            }
                                            try {
                                                try {
                                                    if (var55_30.distanceToSqr(this.N) > 1.0E-4) ** GOTO lbl118
                                                }
                                                catch (RuntimeException v20) {
                                                    throw ZkmStringPool.a("r", (Object)v20, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                            }
                                            catch (RuntimeException v21) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v21, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                                catch (RuntimeException v22) {
                                                    throw ZkmStringPool.a("r", (Object)v22, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                            }
                                            {
                                                v23 = this;
                                            }
                                            v24 = new Object[2];
                                            v24[1] = var27_15;
                                            v24[0] = var54_29;
                                            try {
                                                if (ZkmStringPool.a("\u00fd", (Object)v23, (Object)v24, (long)-1294658317717486348L, (long)var2_3) == false) break block110;
lbl118:
                                                // 4 sources

                                                this.L = null;
                                                v25 = new Object[2];
                                                v25[1] = null;
                                                v25[0] = var39_21;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)-1535399859446825908L, (long)var2_3);
                                                v26 = this;
                                            }
                                            catch (RuntimeException v27) {
                                                throw ZkmStringPool.a("r", (Object)v27, (long)-1370748791065363844L, (long)var2_3);
                                            }
                                            v28 = new Object[1];
                                            v28[0] = var15_9;
                                            v29 = new Object[10];
                                            v29[9] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v28, (long)-1386593895119148522L, (long)var2_3);
                                            v29[8] = 1;
                                            v29[7] = var55_30;
                                            v29[6] = var54_29;
                                            v29[5] = 0;
                                            v29[4] = null;
                                            v29[3] = null;
                                            v29[2] = var55_30;
                                            v29[1] = var54_29.add(0.0, -0.1, 0.0);
                                            v29[0] = var43_23;
                                            var56_31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v26, (Object)v29, (long)-1191579223629915706L, (long)var2_3);
                                            v30 = new Object[3];
                                            v30[2] = true;
                                            v30[1] = var56_31 /* !! */ ;
                                            v30[0] = var9_6;
                                            var57_32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)-1298485954327465076L, (long)var2_3);
                                            try {
                                                try {
                                                    if (var57_32 == null) {
                                                        return;
                                                    }
                                                }
                                                catch (RuntimeException v31) {
                                                    throw ZkmStringPool.a("r", (Object)v31, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                            }
                                            catch (RuntimeException v32) {
                                                throw ZkmStringPool.a("r", (Object)v32, (long)-1370748791065363844L, (long)var2_3);
                                            }
                                            this.L = ZkmStringPool.a("\u00fd", (Object)var57_32, (long)-1166357401400421783L, (long)var2_3);
                                            this.O = (int)ZkmStringPool.a("\u00fd", (Object)var57_32, (long)-1268457136781072272L, (long)var2_3);
                                            this.M = var54_29;
                                            this.N = var55_30;
                                            v33 = new Object[2];
                                            v33[1] = var54_29;
                                            v33[0] = var37_20;
                                            this.V = ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-1308283501513158904L, (long)var2_3);
                                            try {
                                                v34 = this;
                                            }
                                            catch (RuntimeException v35) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v35, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                                catch (RuntimeException v36) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v36, (long)-1370748791065363844L, (long)var2_3);
                                                    }
                                                    catch (RuntimeException v37) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v37, (long)-1370748791065363844L, (long)var2_3);
                                                        }
                                                        catch (RuntimeException v38) {
                                                            throw ZkmStringPool.a("r", (Object)v38, (long)-1370748791065363844L, (long)var2_3);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (v34.L != null) break block112;
                                                ** if (ZkmStringPool.a("\u00fd", (Object)var57_32, (long)-1222943834041294205L, (long)var2_3) == false) goto lbl192
                                            }
lbl-1000:
                                            // 1 sources

                                            {
                                                v39 = new Object[2];
                                                v39[1] = "Terrain is in the way of the catch";
                                                v39[0] = var31_17;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)-1337276591776991167L, (long)var2_3);
                                                return;
                                            }
lbl192:
                                            // 1 sources

                                            ++this.P;
                                            try {
                                                if (this.P < 10) return;
                                            }
                                            catch (RuntimeException v40) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v40, (long)-1370748791065363844L, (long)var2_3);
                                                }
                                                catch (RuntimeException v41) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v41, (long)-1370748791065363844L, (long)var2_3);
                                                    }
                                                    catch (RuntimeException v42) {
                                                        throw ZkmStringPool.a("r", (Object)v42, (long)-1370748791065363844L, (long)var2_3);
                                                    }
                                                }
                                            }
                                            {
                                                if (ZkmStringPool.a("\u00fd", (Object)var57_32, (long)-1268204680207666710L, (long)var2_3) == null) break block113;
                                            }
                                            v43 = new Object[2];
                                            v43[1] = var5_4;
                                            v43[0] = (double)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var57_32, (long)-1268204680207666710L, (long)var2_3), (long)-1272230211562938424L, (long)var2_3);
                                            v44 = new Object[2];
                                            v44[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v43, (long)-1209036637381894993L, (long)var2_3);
                                            v44[0] = var31_17;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-1337276591776991167L, (long)var2_3);
                                            return;
                                        }
                                        v45 = new Object[2];
                                        v45[1] = "No catch possible for this crosshair";
                                        v45[0] = var31_17;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)-1337276591776991167L, (long)var2_3);
                                        return;
                                    }
                                    this.P = 0;
                                    this.Q = 0;
                                    this.A = this.p;
                                    v46 = new Object[3];
                                    v46[2] = new Object[]{ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)var2_3), ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)var2_3), (Object)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)var2_3), (long)-1158977477005421574L, (long)var2_3), this.O, (int)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1400279376196052134L, (long)var2_3), (int)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1272230211562938424L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1314577688609884394L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1221223838591231886L, (long)var2_3), (double)(ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1331716575326700235L, (long)var2_3) * 100.0)};
                                    v46[1] = "pearl plan: throw at %s, then wind at %s (turn %.1f deg, lead %dt, wind in %dt), catch t=%d at %.1fb (off %.2f, clearance %.2f, %.0f%%)";
                                    v46[0] = var41_22;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v46, (long)-1220625498138898949L, (long)var2_3);
                                }
                                v47 = new Object[2];
                                v47[1] = ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)var2_3);
                                v47[0] = var39_21;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)-1535399859446825908L, (long)var2_3);
                                var56_31 /* !! */  = ModeComponent1.l.player.getMainHandItem();
                                try {
                                    try {
                                        if (var56_31 /* !! */ .getItem() != Items.ENDER_PEARL) break block114;
                                    }
                                    catch (RuntimeException v48) {
                                        throw ZkmStringPool.a("r", (Object)v48, (long)-1370748791065363844L, (long)var2_3);
                                    }
                                }
                                catch (RuntimeException v49) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v49, (long)-1370748791065363844L, (long)var2_3);
                                    }
                                    catch (RuntimeException v50) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v50, (long)-1370748791065363844L, (long)var2_3);
                                        }
                                        catch (RuntimeException v51) {
                                            throw ZkmStringPool.a("r", (Object)v51, (long)-1370748791065363844L, (long)var2_3);
                                        }
                                    }
                                }
                                {
                                    if (!ModeComponent1.l.player.getCooldowns().isOnCooldown(var56_31 /* !! */ )) break block115;
                                }
                            }
                            v52 = new Object[3];
                            v52[2] = var45_24;
                            v52[1] = "the hotbar or the pearl cooldown is not ready";
                            v52[0] = "pearl waiting: hotbar selection or cooldown";
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v52, (long)-1317625322374543058L, (long)var2_3);
                            return;
                        }
                        try {
                            v53 = this.J;
                        }
                        catch (RuntimeException v54) {
                            throw ZkmStringPool.a("r", (Object)v54, (long)-1370748791065363844L, (long)var2_3);
                        }
                        try {
                            if (v53 < 0) {
                                this.J = this.p;
                            }
                        }
                        catch (RuntimeException v55) {
                            throw ZkmStringPool.a("r", (Object)v55, (long)-1370748791065363844L, (long)var2_3);
                        }
                        var57_32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1154720880521613009L, (long)var2_3);
                        try {
                            v56 = new Object[2];
                            v56[1] = var13_8;
                            v56[0] = ZkmStringPool.a("\u00fd", (Object)this.s, (long)-1395906855169141118L, (long)var2_3);
                            v57 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)var2_3).a(v56);
                        }
                        catch (RuntimeException v58) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v58, (long)-1370748791065363844L, (long)var2_3);
                            }
                            catch (RuntimeException v59) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v59, (long)-1370748791065363844L, (long)var2_3);
                                }
                                catch (RuntimeException v60) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v60, (long)-1370748791065363844L, (long)var2_3);
                                    }
                                    catch (RuntimeException v61) {
                                        throw ZkmStringPool.a("r", (Object)v61, (long)-1370748791065363844L, (long)var2_3);
                                    }
                                }
                            }
                        }
                        {
                            if (v57) break block116;
                            v62 = this;
                        }
                        if (++v62.Q % 10 == 0) {
                            v63 = new Object[5];
                            v63[0] = var57_32;
                            v63[1] = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)var2_3).c(new Object[]{ZkmStringPool.a("\u00fd", (Object)this.s, (long)-1395906855169141118L, (long)var2_3)});
                            v63[2] = this.s;
                            v64 = new Object[1];
                            v64[0] = var47_25;
                            v63[3] = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-1393493795989102430L, (long)var2_3).b(v64);
                            v63[4] = this.Q;
                            v65 = new Object[3];
                            v65[2] = v63;
                            v65[1] = "body %s is %.3f deg from aim %s (tolerance %.3f) after %d ticks, planning again from here";
                            v65[0] = var41_22;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v65, (long)-1220625498138898949L, (long)var2_3);
                            this.L = null;
                            v66 = new Object[2];
                            v66[1] = null;
                            v66[0] = var39_21;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v66, (long)-1535399859446825908L, (long)var2_3);
                            this.i = this.p;
                            return;
                        }
                        v67 = new Object[3];
                        v67[2] = var45_24;
                        v67[1] = "the aim never reached the planned angle";
                        v67[0] = "pearl waiting: body turning toward held plan";
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v67, (long)-1317625322374543058L, (long)var2_3);
                        return;
                    }
                    try {
                        this.Q = 0;
                        v68 = this.K;
                    }
                    catch (RuntimeException v69) {
                        throw ZkmStringPool.a("r", (Object)v69, (long)-1370748791065363844L, (long)var2_3);
                    }
                    if (v68 < 0) {
                        this.K = this.p;
                    }
                    v70 = new Object[1];
                    v70[0] = var29_16;
                    var58_33 = ClientComponent94.a(v70);
                    try {
                        try {
                            if (var58_33 == null) break block117;
                        }
                        catch (RuntimeException v71) {
                            throw ZkmStringPool.a("r", (Object)v71, (long)-1370748791065363844L, (long)var2_3);
                        }
                        v72 = new Object[3];
                        v72[2] = var45_24;
                        v72[1] = "something else is taking the use click";
                        v72[0] = "pearl click held: " + var58_33;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v72, (long)-1317625322374543058L, (long)var2_3);
                        return;
                    }
                    catch (RuntimeException v73) {
                        throw ZkmStringPool.a("r", (Object)v73, (long)-1370748791065363844L, (long)var2_3);
                    }
                }
                var59_34 = var54_29.add(0.0, -0.1, 0.0);
                v74 = new Object[3];
                v74[2] = var55_30;
                v74[1] = var49_26;
                v74[0] = var57_32;
                var60_35 = ZkmStringPool.a("r", (Object)v74, (long)-1394277102407152836L, (long)var2_3);
                try {
                    v75 = new Object[4];
                    v75[3] = (int)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)var2_3);
                    v75[2] = var25_14;
                    v75[1] = var60_35;
                    v75[0] = var59_34;
                    v76 = new Object[2];
                    v76[1] = var51_27;
                    v76[0] = ZkmStringPool.a("r", (Object)v75, (long)-1534983242832263677L, (long)var2_3);
                    v77 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v76, (long)-1197390919842046149L, (long)var2_3);
                }
                catch (RuntimeException v78) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v78, (long)-1370748791065363844L, (long)var2_3);
                    }
                    catch (RuntimeException v79) {
                        throw ZkmStringPool.a("r", (Object)v79, (long)-1370748791065363844L, (long)var2_3);
                    }
                }
                {
                    if (v77 == false) break block118;
                }
                v80 = new Object[2];
                v80[1] = "Terrain is in the way of the catch";
                v80[0] = var31_17;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v80, (long)-1337276591776991167L, (long)var2_3);
                return;
            }
            try {
                v81 = new Object[4];
                v81[3] = (int)ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1191256450710226083L, (long)var2_3);
                v81[2] = var17_10;
                v81[1] = var60_35;
                v81[0] = var59_34;
                v82 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v81, (long)-1369765027327986589L, (long)var2_3);
            }
            catch (RuntimeException v83) {
                throw ZkmStringPool.a("r", (Object)v83, (long)-1370748791065363844L, (long)var2_3);
            }
            try {
                if (v82 != false) {
                    v84 = new Object[3];
                    v84[2] = var45_24;
                    v84[1] = "an older wind charge is in the path";
                    v84[0] = "pearl click held: an older wind charge crosses the path";
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v84, (long)-1317625322374543058L, (long)var2_3);
                    return;
                }
            }
            catch (RuntimeException v85) {
                throw ZkmStringPool.a("r", (Object)v85, (long)-1370748791065363844L, (long)var2_3);
            }
            v86 = new Object[1];
            v86[0] = var21_12;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v86, (long)-1193560680891351470L, (long)var2_3);
            ((KeyBindingAccessor)ModeComponent1.l.options.keyUse).setClickCount(1);
            var4_2.a(new Object[0]);
            this.R = this.p;
            this.T = var54_29;
            this.U = ModeComponent1.l.player.position();
            this.W = var59_34;
            this.X = var60_35;
            this.Y = var55_30;
            this.Z = var57_32;
            v87 = new Object[1];
            v87[0] = var23_13;
            try {
                v88 = new Object[4];
                v88[3] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v87, (long)-1294917541673020460L, (long)var2_3);
                v88[2] = var25_14;
                v88[1] = var60_35;
                v88[0] = var59_34;
                this.aa = ZkmStringPool.a("r", (Object)v88, (long)-1534983242832263677L, (long)var2_3);
                v89 = new Object[2];
                v89[1] = ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1402872027384772804L, (long)var2_3);
                v89[0] = var39_21;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v89, (long)-1535399859446825908L, (long)var2_3);
                this.am = null;
                this.i = this.p;
                this.as = 0;
                this.o = PearlWindMode.Wind;
                v90 = this;
            }
            catch (RuntimeException v91) {
                try {
                    throw ZkmStringPool.a("r", (Object)v91, (long)-1370748791065363844L, (long)var2_3);
                }
                catch (RuntimeException v92) {
                    throw ZkmStringPool.a("r", (Object)v92, (long)-1370748791065363844L, (long)var2_3);
                }
            }
            {
                if (v90.o != PearlWindMode.Wind) break block119;
            }
            v93 = new Object[1];
            v93[0] = var11_7;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v93, (long)-1316599109342319620L, (long)var2_3);
        }
        v94 = new Object[6];
        v94[0] = var57_32;
        v94[1] = ZkmStringPool.a("\u00fd", (Object)this.L, (long)-1418302171751107772L, (long)var2_3);
        v94[2] = this.p;
        v95 = new Object[2];
        v95[1] = var33_18;
        v95[0] = ModeComponent1.l.hitResult;
        v94[3] = ClientComponent94.b(v95);
        v94[4] = var55_30;
        v94[5] = ModeComponent1.l.player.getKnownMovement();
        v96 = new Object[3];
        v96[2] = v94;
        v96[1] = "pearl thrown at %s (plan %s) on tick %d, crosshair %s, inherited %s (client known %s)";
        v96[0] = var41_22;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v96, (long)-1220625498138898949L, (long)var2_3);
        v97 = new Object[3];
        v97[2] = new Object[]{(double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1427627845601460756L, (long)var2_3), this.p, this.E, this.D, this.G, this.F, this.J, this.K, this.p, this.w, this.x, this.y, this.H, this.I};
        v97[1] = "pearl timeline: thrown %.1f ms / %d ticks after start. first pearl search submitted tick %d (%.1f ms), first plan tick %d (%.1f ms), pearl in hand and off cooldown tick %d, aim settled tick %d, click tick %d. pearl searches: %d submitted, %d cancelled, %d delivered, %.1f ms solving in total, %.1f ms queued in total";
        v97[0] = var41_22;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v97, (long)-1220625498138898949L, (long)var2_3);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ClientData41 a(Object[] var1_1) {
        block215: {
            block226: {
                block227: {
                    block228: {
                        block225: {
                            block223: {
                                block224: {
                                    block221: {
                                        block222: {
                                            block219: {
                                                block220: {
                                                    block218: {
                                                        block216: {
                                                            block217: {
                                                                block214: {
                                                                    block197: {
                                                                        block211: {
                                                                            block207: {
                                                                                block212: {
                                                                                    block213: {
                                                                                        block208: {
                                                                                            block209: {
                                                                                                block210: {
                                                                                                    block206: {
                                                                                                        block204: {
                                                                                                            block205: {
                                                                                                                block203: {
                                                                                                                    block201: {
                                                                                                                        block202: {
                                                                                                                            block199: {
                                                                                                                                block200: {
                                                                                                                                    block198: {
                                                                                                                                        block174: {
                                                                                                                                            block196: {
                                                                                                                                                block194: {
                                                                                                                                                    block195: {
                                                                                                                                                        block175: {
                                                                                                                                                            block193: {
                                                                                                                                                                block190: {
                                                                                                                                                                    block192: {
                                                                                                                                                                        block191: {
                                                                                                                                                                            block188: {
                                                                                                                                                                                block186: {
                                                                                                                                                                                    block187: {
                                                                                                                                                                                        block185: {
                                                                                                                                                                                            block184: {
                                                                                                                                                                                                block183: {
                                                                                                                                                                                                    block182: {
                                                                                                                                                                                                        block181: {
                                                                                                                                                                                                            block180: {
                                                                                                                                                                                                                block179: {
                                                                                                                                                                                                                    block177: {
                                                                                                                                                                                                                        block178: {
                                                                                                                                                                                                                            block176: {
                                                                                                                                                                                                                                block173: {
                                                                                                                                                                                                                                    block172: {
                                                                                                                                                                                                                                        block169: {
                                                                                                                                                                                                                                            block171: {
                                                                                                                                                                                                                                                block170: {
                                                                                                                                                                                                                                                    var3_2 = (Long)var1_1[0];
                                                                                                                                                                                                                                                    var2_3 = (VectorHelper11)var1_1[1];
                                                                                                                                                                                                                                                    var5_4 = ((Boolean)var1_1[2]).booleanValue();
                                                                                                                                                                                                                                                    v0 = var3_2 = ModeComponent1.bb ^ var3_2;
                                                                                                                                                                                                                                                    var6_5 = v0 ^ 137982767541116L;
                                                                                                                                                                                                                                                    var8_6 = v0 ^ 85145663326846L;
                                                                                                                                                                                                                                                    var10_7 = v0 ^ 19457833464449L;
                                                                                                                                                                                                                                                    var12_8 = v0 ^ 4756815400539L;
                                                                                                                                                                                                                                                    var14_9 = v0 ^ 75858896821211L;
                                                                                                                                                                                                                                                    var16_10 = v0 ^ 57728370436152L;
                                                                                                                                                                                                                                                    var18_11 = v0 ^ 93660575174183L;
                                                                                                                                                                                                                                                    var20_12 = v0 ^ 29668225364941L;
                                                                                                                                                                                                                                                    var22_13 = v0 ^ 6486390237826L;
                                                                                                                                                                                                                                                    var24_14 = v0 ^ 61360777712177L;
                                                                                                                                                                                                                                                    var26_15 = v0 ^ 76473378377987L;
                                                                                                                                                                                                                                                    var28_16 = v0 ^ 137064018140345L;
                                                                                                                                                                                                                                                    v1 = new Object[1];
                                                                                                                                                                                                                                                    v1[0] = var22_13;
                                                                                                                                                                                                                                                    var31_17 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-9194661639121382122L, (long)var3_2);
                                                                                                                                                                                                                                                    var30_18 = ZkmStringPool.a("r", (long)-9001751238466756569L, (long)var3_2);
                                                                                                                                                                                                                                                    v2 = this;
                                                                                                                                                                                                                                                    if (var30_18 == false) break block169;
                                                                                                                                                                                                                                                    {
                                                                                                                                                                                                                                                        catch (RuntimeException v3) {
                                                                                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (v2.g != null) {
                                                                                                                                                                                                                                                        break block170;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    ** GOTO lbl45
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                v4 = this;
                                                                                                                                                                                                                                                break block171;
                                                                                                                                                                                                                                                catch (RuntimeException v5) {
                                                                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v5, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                block229: {
                                                                                                                                                                                                                                                    if (!(v4.g.distanceToSqr(ModeComponent1.l.player.getEyePosition()) > 9.0)) break block172;
                                                                                                                                                                                                                                                    break block229;
                                                                                                                                                                                                                                                    catch (RuntimeException v6) {
                                                                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v6, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                v2 = this;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            catch (RuntimeException v7) {
                                                                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v7, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        v8 = new Object[1];
                                                                                                                                                                                                                                        v8[0] = var12_8;
                                                                                                                                                                                                                                        ZkmStringPool.a("\u00fd", (Object)v2, (Object)v8, (long)-9064743837197476737L, (long)var3_2);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    var32_19 = ZkmStringPool.a("\u00fd", (Object)this.d, (Object)new Object[0], (long)-8966690467177186871L, (long)var3_2);
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        v9 = var32_19;
                                                                                                                                                                                                                                        if (var30_18 == false) break block173;
                                                                                                                                                                                                                                        if (v9 == null) break block174;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (RuntimeException v10) {
                                                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v10, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    v9 = var32_19;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                var33_20 = ZkmStringPool.a("\u00fd", (Object)v9, (long)-8998524425624286882L, (long)var3_2);
                                                                                                                                                                                                                                var34_21 = Math.max(0, this.p - ZkmStringPool.a("\u00fd", (Object)var32_19, (long)-9080919694695691842L, (long)var3_2));
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    v11 = var5_4 != false ? ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9050877209752601298L, (long)var3_2) : ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9050877209752601298L, (long)var3_2).add(ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-8998930510922035055L, (long)var3_2).scale(var34_21));
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (RuntimeException v12) {
                                                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v12, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                var35_24 = v11;
                                                                                                                                                                                                                                if (var3_2 <= 0L || var30_18 == false) break block175;
                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                    catch (RuntimeException v13) {
                                                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v13, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                if (ZkmStringPool.a("\u00fd", (Object)var32_19, (long)-8971772926421332414L, (long)var3_2) == var5_4) {
                                                                                                                                                                                                                                    break block176;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                ** GOTO lbl287
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            cfr_temp_0 = var35_24.distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                                                                            v14 /* !! */  = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                            v15 = var30_18;
                                                                                                                                                                                                                            if (var3_2 >= 0L) {
                                                                                                                                                                                                                                if (v15 == false) break block177;
                                                                                                                                                                                                                                break block178;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ** GOTO lbl106
                                                                                                                                                                                                                            catch (RuntimeException v16) {
                                                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v16, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            if (v14 /* !! */  <= 0) {
                                                                                                                                                                                                                                cfr_temp_1 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-8998930510922035055L, (long)var3_2).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2)) - 1.0E-4;
                                                                                                                                                                                                                                v14 /* !! */  = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                                break block177;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ** GOTO lbl287
                                                                                                                                                                                                                            catch (RuntimeException v17) {
                                                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v17, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (RuntimeException v18) {
                                                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v18, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    v15 = var30_18;
lbl106:
                                                                                                                                                                                                                    // 2 sources

                                                                                                                                                                                                                    if (var3_2 <= 0L) ** GOTO lbl120
                                                                                                                                                                                                                    if (v15 == false) break block179;
                                                                                                                                                                                                                    {
                                                                                                                                                                                                                        catch (RuntimeException v19) {
                                                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v19, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (v14 /* !! */  <= 0) {
                                                                                                                                                                                                                            v14 /* !! */  = (double)Objects.equals(ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9016395420510027222L, (long)var3_2), ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9016395420510027222L, (long)var3_2));
                                                                                                                                                                                                                            break block179;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        ** GOTO lbl287
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (RuntimeException v20) {
                                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v20, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v15 = var30_18;
lbl120:
                                                                                                                                                                                                                // 2 sources

                                                                                                                                                                                                                if (var3_2 <= 0L) ** GOTO lbl134
                                                                                                                                                                                                                if (v15 == false) break block180;
                                                                                                                                                                                                                {
                                                                                                                                                                                                                    catch (RuntimeException v21) {
                                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v21, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (v14 /* !! */  != false) {
                                                                                                                                                                                                                        v14 /* !! */  = (double)Objects.equals(ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9137044866404921010L, (long)var3_2), ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9137044866404921010L, (long)var3_2));
                                                                                                                                                                                                                        break block180;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    ** GOTO lbl287
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (RuntimeException v22) {
                                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v22, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v15 = var30_18;
lbl134:
                                                                                                                                                                                                            // 2 sources

                                                                                                                                                                                                            if (var3_2 <= 0L) ** GOTO lbl149
                                                                                                                                                                                                            if (v15 == false) break block181;
                                                                                                                                                                                                            {
                                                                                                                                                                                                                catch (RuntimeException v23) {
                                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v23, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (v14 /* !! */  != false) {
                                                                                                                                                                                                                    cfr_temp_2 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-8942788233451020200L, (long)var3_2).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                                                                    v14 /* !! */  = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                    break block181;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                ** GOTO lbl287
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (RuntimeException v24) {
                                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v24, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v15 = var30_18;
lbl149:
                                                                                                                                                                                                        // 2 sources

                                                                                                                                                                                                        if (var3_2 <= 0L) ** GOTO lbl164
                                                                                                                                                                                                        if (v15 == false) break block182;
                                                                                                                                                                                                        {
                                                                                                                                                                                                            catch (RuntimeException v25) {
                                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            if (v14 /* !! */  <= 0) {
                                                                                                                                                                                                                cfr_temp_3 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9053966980173709345L, (long)var3_2).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9053966980173709345L, (long)var3_2)) - 0.0025000000000000005;
                                                                                                                                                                                                                v14 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                                                                                                                                                                break block182;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            ** GOTO lbl287
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (RuntimeException v26) {
                                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v26, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v15 = var30_18;
lbl164:
                                                                                                                                                                                                    // 2 sources

                                                                                                                                                                                                    if (var3_2 < 0L) ** GOTO lbl179
                                                                                                                                                                                                    if (v15 == false) break block183;
                                                                                                                                                                                                    {
                                                                                                                                                                                                        catch (RuntimeException v27) {
                                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v27, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        if (v14 /* !! */  <= 0) {
                                                                                                                                                                                                            cfr_temp_4 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9039578954939192921L, (long)var3_2) - ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9039578954939192921L, (long)var3_2);
                                                                                                                                                                                                            v14 /* !! */  = cfr_temp_4 == 0 ? 0 : (cfr_temp_4 > 0 ? 1 : -1);
                                                                                                                                                                                                            break block183;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        ** GOTO lbl287
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (RuntimeException v28) {
                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v28, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                v15 = var30_18;
lbl179:
                                                                                                                                                                                                // 2 sources

                                                                                                                                                                                                if (var3_2 < 0L) ** GOTO lbl194
                                                                                                                                                                                                if (v15 == false) break block184;
                                                                                                                                                                                                {
                                                                                                                                                                                                    catch (RuntimeException v29) {
                                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v29, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (v14 /* !! */  == false) {
                                                                                                                                                                                                        cfr_temp_5 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-8864769451580290568L, (long)var3_2) - ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8864769451580290568L, (long)var3_2);
                                                                                                                                                                                                        v14 /* !! */  = cfr_temp_5 == 0 ? 0 : (cfr_temp_5 > 0 ? 1 : -1);
                                                                                                                                                                                                        break block184;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ** GOTO lbl287
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (RuntimeException v30) {
                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v30, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            v15 = var30_18;
lbl194:
                                                                                                                                                                                            // 2 sources

                                                                                                                                                                                            if (var3_2 < 0L) ** GOTO lbl209
                                                                                                                                                                                            if (v15 == false) break block185;
                                                                                                                                                                                            {
                                                                                                                                                                                                catch (RuntimeException v31) {
                                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v31, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                if (v14 /* !! */  == false) {
                                                                                                                                                                                                    cfr_temp_6 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-8975945584783957568L, (long)var3_2) - ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8975945584783957568L, (long)var3_2);
                                                                                                                                                                                                    v14 /* !! */  = cfr_temp_6 == 0 ? 0 : (cfr_temp_6 > 0 ? 1 : -1);
                                                                                                                                                                                                    break block185;
                                                                                                                                                                                                }
                                                                                                                                                                                                ** GOTO lbl287
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (RuntimeException v32) {
                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v32, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v15 = var30_18;
lbl209:
                                                                                                                                                                                        // 2 sources

                                                                                                                                                                                        if (v15 == false) break block186;
                                                                                                                                                                                        {
                                                                                                                                                                                            catch (RuntimeException v33) {
                                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v33, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v14 /* !! */  == false) {
                                                                                                                                                                                            break block187;
                                                                                                                                                                                        }
                                                                                                                                                                                        ** GOTO lbl287
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        v34 = var32_19;
                                                                                                                                                                                        if (var3_2 <= 0L) break block188;
                                                                                                                                                                                        v14 /* !! */  = (double)ZkmStringPool.a("\u00fd", (Object)v34, (long)-9212799899090214366L, (long)var3_2).equals(var31_17);
                                                                                                                                                                                        break block186;
                                                                                                                                                                                        catch (RuntimeException v35) {
                                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v35, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (RuntimeException v36) {
                                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v36, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                if (v14 /* !! */  == false) ** GOTO lbl287
                                                                                                                                                                                v34 = var32_19;
                                                                                                                                                                            }
                                                                                                                                                                            if (ZkmStringPool.a("\u00fd", (Object)v34, (long)-9118668465439188669L, (long)var3_2) != this.f) ** GOTO lbl287
                                                                                                                                                                            {
                                                                                                                                                                                catch (RuntimeException v37) {
                                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v37, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v38 /* !! */  = var5_4;
                                                                                                                                                                            if (var3_2 <= 0L) break block190;
                                                                                                                                                                            if (!v38 /* !! */ ) {
                                                                                                                                                                                break block191;
                                                                                                                                                                            }
                                                                                                                                                                            ** GOTO lbl261
                                                                                                                                                                            catch (RuntimeException v39) {
                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v39, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v38 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9102804287355068006L, (long)var3_2) + var34_21;
                                                                                                                                                                        v40 = var30_18;
                                                                                                                                                                        if (var3_2 >= 0L) {
                                                                                                                                                                            if (v40 == false) break block190;
                                                                                                                                                                            break block192;
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl270
                                                                                                                                                                        catch (RuntimeException v41) {
                                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v41, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        block230: {
                                                                                                                                                                            if (v38 /* !! */  != ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9102804287355068006L, (long)var3_2)) ** GOTO lbl287
                                                                                                                                                                            break block230;
                                                                                                                                                                            catch (RuntimeException v42) {
                                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v42, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v38 /* !! */  = (cfr_temp_7 = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9119003204624244776L, (long)var3_2) - ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9119003204624244776L, (long)var3_2)) == 0 ? 0 : (cfr_temp_7 > 0 ? 1 : -1);
                                                                                                                                                                    }
                                                                                                                                                                    catch (RuntimeException v43) {
                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v43, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (var3_2 < 0L) break block193;
                                                                                                                                                                v40 = var30_18;
lbl270:
                                                                                                                                                                // 2 sources

                                                                                                                                                                if (v40 == false) break block193;
                                                                                                                                                                {
                                                                                                                                                                    catch (RuntimeException v44) {
                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v44, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    if (!v38 /* !! */ ) {
                                                                                                                                                                        v45 = new Object[1];
                                                                                                                                                                        v45[0] = var18_11;
                                                                                                                                                                        cfr_temp_8 = ZkmStringPool.a("\u00fd", (Object)var32_19, (long)-9064152007091456591L, (long)var3_2) - ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v45, (long)-9144025484528846432L, (long)var3_2);
                                                                                                                                                                        v38 /* !! */  = (boolean)(cfr_temp_8 == 0 ? 0 : (cfr_temp_8 > 0 ? 1 : -1));
                                                                                                                                                                        break block193;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl287
                                                                                                                                                                }
                                                                                                                                                                catch (RuntimeException v46) {
                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v46, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                if (!v38 /* !! */ ) break block174;
lbl287:
                                                                                                                                                                // 15 sources

                                                                                                                                                                ++this.x;
                                                                                                                                                            }
                                                                                                                                                            catch (RuntimeException v47) {
                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v47, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            v48 = this;
                                                                                                                                                            v49 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                                            v50 = new Object[]{};
                                                                                                                                                            v51 = v50;
                                                                                                                                                            v52 = v50;
                                                                                                                                                            v53 = 0;
                                                                                                                                                            v54 = var5_4;
                                                                                                                                                            if (var3_2 <= 0L) break block194;
                                                                                                                                                            if (v54 == false) break block195;
                                                                                                                                                            v55 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                                            break block196;
                                                                                                                                                        }
                                                                                                                                                        catch (RuntimeException v56) {
                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v56, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    v54 = 32572;
                                                                                                                                                }
                                                                                                                                                v55 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                            }
                                                                                                                                            v51[v53] = v55;
                                                                                                                                            v52[1] = var34_21;
                                                                                                                                            v52[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                                                                                            v52[3] = this.x;
                                                                                                                                            v52[4] = this.w;
                                                                                                                                            v57 = new Object[7];
                                                                                                                                            v57[6] = var35_24;
                                                                                                                                            v57[5] = var34_21;
                                                                                                                                            v57[4] = var10_7;
                                                                                                                                            v57[3] = var5_4;
                                                                                                                                            v57[2] = var31_17;
                                                                                                                                            v57[1] = var2_3;
                                                                                                                                            v57[0] = var32_19;
                                                                                                                                            v52[5] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)-8944435697681507983L, (long)var3_2);
                                                                                                                                            v58 = new Object[3];
                                                                                                                                            v58[2] = v52;
                                                                                                                                            v58[1] = v49;
                                                                                                                                            v58[0] = var14_9;
                                                                                                                                            ZkmStringPool.a("\u00fd", (Object)v48, (Object)v58, (long)-9127570548889820256L, (long)var3_2);
                                                                                                                                            v59 = new Object[1];
                                                                                                                                            v59[0] = var6_5;
                                                                                                                                            ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v59, (long)-8991286931718023340L, (long)var3_2);
                                                                                                                                            this.i = this.p;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            v60 = new Object[1];
                                                                                                                                            v60[0] = var8_6;
                                                                                                                                            var33_20 = ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v60, (long)-9213489381505424151L, (long)var3_2);
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException var34_22) {
                                                                                                                                            v61 = new Object[3];
                                                                                                                                            v61[2] = new Object[]{var34_22.toString()};
                                                                                                                                            v61[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                            v61[0] = var14_9;
                                                                                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v61, (long)-9127570548889820256L, (long)var3_2);
                                                                                                                                            this.i = this.p + 1;
                                                                                                                                            return null;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (var3_2 < 0L || var33_20 == null) break block197;
                                                                                                                                            if (var3_2 < 0L || var5_4) break block198;
                                                                                                                                            ** GOTO lbl361
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException v62) {
                                                                                                                                            try {
                                                                                                                                                throw ZkmStringPool.a("r", (Object)v62, (long)-9033884001693084633L, (long)var3_2);
lbl361:
                                                                                                                                                // 1 sources

                                                                                                                                                this.h = Math.max(1, this.p - ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-9080919694695691842L, (long)var3_2));
                                                                                                                                            }
                                                                                                                                            catch (RuntimeException v63) {
                                                                                                                                                throw ZkmStringPool.a("r", (Object)v63, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        v64 = this;
                                                                                                                                        v65 /* !! */  = var30_18;
                                                                                                                                        if (var3_2 < 0L) ** GOTO lbl386
                                                                                                                                        if (v65 /* !! */  == false) break block199;
                                                                                                                                        ++v64.y;
                                                                                                                                        if (ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9112073431152706510L, (long)var3_2) == null) break block200;
                                                                                                                                        ** GOTO lbl377
                                                                                                                                    }
                                                                                                                                    catch (RuntimeException v66) {
                                                                                                                                        try {
                                                                                                                                            throw ZkmStringPool.a("r", (Object)v66, (long)-9033884001693084633L, (long)var3_2);
lbl377:
                                                                                                                                            // 1 sources

                                                                                                                                            ++this.z;
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException v67) {
                                                                                                                                            throw ZkmStringPool.a("r", (Object)v67, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v64 = this;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                v65 /* !! */  = (CallSite)8507;
lbl386:
                                                                                                                                // 2 sources

                                                                                                                                v68 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                v69 = new Object[]{};
                                                                                                                                v70 = v69;
                                                                                                                                v71 = v69;
                                                                                                                                v72 = 0;
                                                                                                                                v73 = var5_4;
                                                                                                                                if (var3_2 < 0L) break block201;
                                                                                                                                if (!v73) break block202;
                                                                                                                                v74 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                                break block203;
                                                                                                                            }
                                                                                                                            catch (RuntimeException v75) {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v75, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v73 = 25285 != 0;
                                                                                                                    }
                                                                                                                    v74 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                }
                                                                                                                try {
                                                                                                                    v70[v72] = v74;
                                                                                                                    v71[1] = (double)ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9125015192176859710L, (long)var3_2);
                                                                                                                    v71[2] = this.p - ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-9080919694695691842L, (long)var3_2);
                                                                                                                    v71[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                                                                    v71[4] = (int)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9066441847879092657L, (long)var3_2), (long)-8998524425624286882L, (long)var3_2), (long)-9102804287355068006L, (long)var3_2);
                                                                                                                    v76 = v71;
                                                                                                                    v77 = v71;
                                                                                                                    v78 = 5;
                                                                                                                    v79 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9205738525072980437L, (long)var3_2);
                                                                                                                    if (var3_2 < 0L) break block204;
                                                                                                                    v76[v78] = (int)v79 /* !! */ ;
                                                                                                                    v76 = v77;
                                                                                                                    v77 = v77;
                                                                                                                    v78 = 0;
                                                                                                                    if (ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9112073431152706510L, (long)var3_2) != null) break block205;
                                                                                                                    v80 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                                    break block206;
                                                                                                                }
                                                                                                                catch (RuntimeException v81) {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v81, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                }
                                                                                                            }
                                                                                                            v79 /* !! */  = (CallSite)17497;
                                                                                                        }
                                                                                                        v80 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                                                                                    }
                                                                                                    try {
                                                                                                        v76[v78] = v80;
                                                                                                        v77[0] = this.w;
                                                                                                        v77[0] = this.x;
                                                                                                        v77[0] = this.y;
                                                                                                        v77[0] = this.z;
                                                                                                        v82 = new Object[3];
                                                                                                        v82[2] = v77;
                                                                                                        v82[1] = v68;
                                                                                                        v82[0] = var14_9;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)v64, (Object)v82, (long)-9127570548889820256L, (long)var3_2);
                                                                                                        v83 = new Object[3];
                                                                                                        v83[2] = var24_14;
                                                                                                        v83[1] = var33_20;
                                                                                                        v83[0] = var5_4;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v83, (long)-8999221249763165121L, (long)var3_2);
                                                                                                        v84 /* !! */  = var30_18;
                                                                                                        if (var3_2 >= 0L) {
                                                                                                            if (v84 /* !! */  == false) break block207;
                                                                                                            v84 /* !! */  = (CallSite)var5_4;
                                                                                                        }
                                                                                                        if (v84 /* !! */  == false) break block208;
                                                                                                        ** GOTO lbl456
                                                                                                    }
                                                                                                    catch (RuntimeException v85) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v85, (long)-9033884001693084633L, (long)var3_2);
lbl456:
                                                                                                        // 1 sources

                                                                                                        try {
                                                                                                            this.H += ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9125015192176859710L, (long)var3_2);
                                                                                                            v86 = var33_20;
                                                                                                            v87 = var30_18;
                                                                                                            if (var3_2 <= 0L) ** GOTO lbl481
                                                                                                            if (v87 == false) break block209;
                                                                                                            ** GOTO lbl466
                                                                                                        }
                                                                                                        catch (RuntimeException v88) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v88, (long)-9033884001693084633L, (long)var3_2);
lbl466:
                                                                                                            // 1 sources

                                                                                                            try {
                                                                                                                if (ZkmStringPool.a("\u00fd", (Object)v86, (long)-9097024866303616227L, (long)var3_2) == null) break block210;
                                                                                                                ** GOTO lbl472
                                                                                                            }
                                                                                                            catch (RuntimeException v89) {
                                                                                                                try {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v89, (long)-9033884001693084633L, (long)var3_2);
lbl472:
                                                                                                                    // 1 sources

                                                                                                                    this.I += ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var33_20, (long)-9097024866303616227L, (long)var3_2), (long)-9003123741430565288L, (long)var3_2);
                                                                                                                }
                                                                                                                catch (RuntimeException v90) {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v90, (long)-9033884001693084633L, (long)var3_2);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                v86 = var33_20;
                                                                                            }
                                                                                            try {
                                                                                                v87 = var30_18;
lbl481:
                                                                                                // 2 sources

                                                                                                if (v87 == false) break block211;
                                                                                                if (ZkmStringPool.a("\u00fd", (Object)v86, (long)-9112073431152706510L, (long)var3_2) == null) break block208;
                                                                                                ** GOTO lbl487
                                                                                            }
                                                                                            catch (RuntimeException v91) {
                                                                                                throw ZkmStringPool.a("r", (Object)v91, (long)-9033884001693084633L, (long)var3_2);
lbl487:
                                                                                                // 1 sources

                                                                                                try {
                                                                                                    v92 = this;
                                                                                                    v93 /* !! */  = (int)var30_18;
                                                                                                    if (var3_2 < 0L) break block212;
                                                                                                    if (v93 /* !! */  == 0) break block213;
                                                                                                    ** GOTO lbl496
                                                                                                }
                                                                                                catch (RuntimeException v94) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v94, (long)-9033884001693084633L, (long)var3_2);
lbl496:
                                                                                                    // 1 sources

                                                                                                    try {
                                                                                                        if (v92.G >= 0) break block208;
                                                                                                        ** GOTO lbl502
                                                                                                    }
                                                                                                    catch (RuntimeException v95) {
                                                                                                        try {
                                                                                                            throw ZkmStringPool.a("r", (Object)v95, (long)-9033884001693084633L, (long)var3_2);
lbl502:
                                                                                                            // 1 sources

                                                                                                            this.G = this.p;
                                                                                                            this.F = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                                                                        }
                                                                                                        catch (RuntimeException v96) {
                                                                                                            throw ZkmStringPool.a("r", (Object)v96, (long)-9033884001693084633L, (long)var3_2);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        v92 = this;
                                                                                    }
                                                                                    v93 /* !! */  = this.p + 1;
                                                                                }
                                                                                v92.i = v93 /* !! */ ;
                                                                            }
                                                                            v86 = var33_20;
                                                                        }
                                                                        return v86;
                                                                    }
                                                                    try {
                                                                        v97 = this;
                                                                        if (var30_18 == false) break block214;
                                                                        if (ZkmStringPool.a("\u00fd", (Object)v97.d, (Object)new Object[0], (long)-8966690467177186871L, (long)var3_2) != null) break block215;
                                                                        ** GOTO lbl526
                                                                    }
                                                                    catch (RuntimeException v98) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v98, (long)-9033884001693084633L, (long)var3_2);
lbl526:
                                                                            // 1 sources

                                                                            v97 = this;
                                                                        }
                                                                        catch (RuntimeException v99) {
                                                                            throw ZkmStringPool.a("r", (Object)v99, (long)-9033884001693084633L, (long)var3_2);
                                                                        }
                                                                    }
                                                                }
                                                                if (v97.p < this.i) break block215;
                                                                var34_23 = null;
                                                                try {
                                                                    v100 = var5_4;
                                                                    if (var30_18 == false) break block216;
                                                                    if (!v100) break block217;
                                                                    ** GOTO lbl541
                                                                }
                                                                catch (RuntimeException v101) {
                                                                    throw ZkmStringPool.a("r", (Object)v101, (long)-9033884001693084633L, (long)var3_2);
lbl541:
                                                                    // 1 sources

                                                                    try {
                                                                        v100 = this.P;
                                                                        v102 /* !! */  = var30_18;
                                                                        if (var3_2 <= 0L) ** GOTO lbl574
                                                                        if (v102 /* !! */  == false) break block216;
                                                                        ** GOTO lbl550
                                                                    }
                                                                    catch (RuntimeException v103) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v103, (long)-9033884001693084633L, (long)var3_2);
lbl550:
                                                                            // 1 sources

                                                                            if (v100 < false) break block217;
                                                                        }
                                                                        catch (RuntimeException v104) {
                                                                            throw ZkmStringPool.a("r", (Object)v104, (long)-9033884001693084633L, (long)var3_2);
                                                                        }
                                                                    }
                                                                }
                                                                v105 = new Object[10];
                                                                v105[9] = 64.0;
                                                                v105[8] = 1;
                                                                v105[7] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                                                                v105[6] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                                                                v105[5] = 0;
                                                                v105[4] = null;
                                                                v105[3] = null;
                                                                v105[2] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9217724620792700434L, (long)var3_2);
                                                                v105[1] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2);
                                                                v105[0] = var26_15;
                                                                var34_23 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v105, (long)-9138502504278722659L, (long)var3_2);
                                                                break block219;
                                                            }
                                                            v100 = var5_4;
                                                        }
                                                        try {
                                                            v102 /* !! */  = var30_18;
lbl574:
                                                            // 2 sources

                                                            if (var3_2 <= 0L) ** GOTO lbl595
                                                            if (v102 /* !! */  == false) break block218;
                                                            if (v100) break block219;
                                                            ** GOTO lbl581
                                                        }
                                                        catch (RuntimeException v106) {
                                                            throw ZkmStringPool.a("r", (Object)v106, (long)-9033884001693084633L, (long)var3_2);
lbl581:
                                                            // 1 sources

                                                            try {
                                                                v107 = this;
                                                                if (var30_18 == false) break block220;
                                                                ** GOTO lbl588
                                                            }
                                                            catch (RuntimeException v108) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v108, (long)-9033884001693084633L, (long)var3_2);
lbl588:
                                                                    // 1 sources

                                                                    v100 = v107.as;
                                                                }
                                                                catch (RuntimeException v109) {
                                                                    throw ZkmStringPool.a("r", (Object)v109, (long)-9033884001693084633L, (long)var3_2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        v102 /* !! */  = (CallSite)false;
lbl595:
                                                        // 2 sources

                                                        if (v100 < v102 /* !! */ ) break block219;
                                                        v107 = this;
                                                    }
                                                    catch (RuntimeException v110) {
                                                        throw ZkmStringPool.a("r", (Object)v110, (long)-9033884001693084633L, (long)var3_2);
                                                    }
                                                }
                                                v111 = new Object[11];
                                                v111[10] = 64.0;
                                                v111[9] = 0.25;
                                                v111[8] = (int)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9135933852901868284L, (long)var3_2);
                                                v111[7] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                                                v111[6] = var28_16;
                                                v111[5] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                                                v111[4] = (int)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9102804287355068006L, (long)var3_2);
                                                v111[3] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9137044866404921010L, (long)var3_2);
                                                v111[2] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9016395420510027222L, (long)var3_2);
                                                v111[1] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9217724620792700434L, (long)var3_2);
                                                v111[0] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8942788233451020200L, (long)var3_2);
                                                var34_23 = ZkmStringPool.a("\u00fd", (Object)v107, (Object)v111, (long)-9143916046809692227L, (long)var3_2);
                                            }
                                            try {
                                                v112 = new Object[1];
                                                v112[0] = var18_11;
                                                v113 = new Object[2];
                                                v113[1] = var20_12;
                                                v113[0] = new CollectionHolder2(var2_3, (VectorHelper11)var34_23, var5_4, this.p, (double)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v112, (long)-9144025484528846432L, (long)var3_2), DoubleState7.a, this.h, this.s, (List)var31_17, this.f, (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-9114672015763763747L, (long)var3_2));
                                                ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v113, (long)-9052235996990859038L, (long)var3_2);
                                                v114 = this;
                                                v115 /* !! */  = var30_18;
                                                if (var3_2 >= 0L) {
                                                    if (v115 /* !! */  == false) break block221;
                                                    v114 = v114;
                                                    v115 /* !! */  = (CallSite)(v114.w + 1);
                                                }
                                                v114.w = (int)v115 /* !! */ ;
                                                if (!var5_4) break block222;
                                                ** GOTO lbl639
                                            }
                                            catch (RuntimeException v116) {
                                                throw ZkmStringPool.a("r", (Object)v116, (long)-9033884001693084633L, (long)var3_2);
lbl639:
                                                // 1 sources

                                                try {
                                                    v117 = this;
                                                    v118 /* !! */  = (int)var30_18;
                                                    if (var3_2 < 0L) ** GOTO lbl664
                                                    if (v118 /* !! */  == 0) break block221;
                                                    ** GOTO lbl648
                                                }
                                                catch (RuntimeException v119) {
                                                    throw ZkmStringPool.a("r", (Object)v119, (long)-9033884001693084633L, (long)var3_2);
lbl648:
                                                    // 1 sources

                                                    try {
                                                        if (v117.E >= 0) break block222;
                                                        ** GOTO lbl654
                                                    }
                                                    catch (RuntimeException v120) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v120, (long)-9033884001693084633L, (long)var3_2);
lbl654:
                                                            // 1 sources

                                                            this.E = this.p;
                                                            this.D = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                                                        }
                                                        catch (RuntimeException v121) {
                                                            throw ZkmStringPool.a("r", (Object)v121, (long)-9033884001693084633L, (long)var3_2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        v117 = this;
                                    }
                                    try {
                                        v118 /* !! */  = 21674;
lbl664:
                                        // 2 sources

                                        v122 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                        v123 = new Object[]{};
                                        v124 = v123;
                                        v125 = v123;
                                        v126 = 0;
                                        v127 = var5_4;
                                        if (var3_2 <= 0L) break block223;
                                        if (!v127) break block224;
                                        v128 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                        break block225;
                                    }
                                    catch (RuntimeException v129) {
                                        throw ZkmStringPool.a("r", (Object)v129, (long)-9033884001693084633L, (long)var3_2);
                                    }
                                }
                                v127 = 25285 != 0;
                            }
                            v128 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                        }
                        try {
                            v124[v126] = v128;
                            v125[1] = this.w;
                            v125[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9049102294372019273L, (long)var3_2);
                            v125[3] = (int)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9063687940088440999L, (long)var3_2);
                            v125[4] = (int)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9047119356319934641L, (long)var3_2);
                            v130 = new Object[2];
                            v130[1] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9050877209752601298L, (long)var3_2);
                            v130[0] = var16_10;
                            v125[5] = ZkmStringPool.a("r", (Object)v130, (long)-9018578258489047971L, (long)var3_2);
                            v131 = new Object[2];
                            v131[1] = ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8998930510922035055L, (long)var3_2);
                            v131[0] = var16_10;
                            v125[0] = ZkmStringPool.a("r", (Object)v131, (long)-9018578258489047971L, (long)var3_2);
                            v132 = v125;
                            v133 = v125;
                            v134 = 0;
                            v135 = var2_3;
                            v136 = -9053966980173709345L;
                            v137 = var3_2;
                            if (var3_2 >= 0L) {
                                v138 = new Object[2];
                                v138[1] = ZkmStringPool.a("\u00fd", (Object)v135, (long)v136, (long)v137);
                                v138[0] = var16_10;
                                v139 = ZkmStringPool.a("r", (Object)v138, (long)-9018578258489047971L, (long)var3_2);
                                if (var30_18 == false) break block226;
                                v132[v134] = v139;
                                v133[0] = (double)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-9039578954939192921L, (long)var3_2);
                                v133[0] = (double)ZkmStringPool.a("\u00fd", (Object)var2_3, (long)-8864769451580290568L, (long)var3_2);
                                v132 = v133;
                                v133 = v133;
                                v134 = 0;
                                v135 = var2_3;
                                v136 = -9135933852901868284L;
                                v137 = var3_2;
                            }
                            v132[v134] = (int)ZkmStringPool.a("\u00fd", (Object)v135, (long)v136, (long)v137);
                            v140 = v133;
                            v141 = v133;
                            v142 = 0;
                            v143 = var31_17.size();
                            if (var3_2 < 0L) break block227;
                            v140[v142] = v143;
                            v140 = v141;
                            v141 = v141;
                            v142 = 0;
                            if (var34_23 != null) break block228;
                            ** GOTO lbl737
                        }
                        catch (RuntimeException v144) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v144, (long)-9033884001693084633L, (long)var3_2);
lbl737:
                                // 1 sources

                                v139 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
                                break block226;
                            }
                            catch (RuntimeException v145) {
                                throw ZkmStringPool.a("r", (Object)v145, (long)-9033884001693084633L, (long)var3_2);
                            }
                        }
                    }
                    v143 = 12861;
                }
                v139 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.a>";
            }
            v140[v142] = v139;
            v146 = new Object[3];
            v146[2] = v141;
            v146[1] = v122;
            v146[0] = var14_9;
            ZkmStringPool.a("\u00fd", (Object)v117, (Object)v146, (long)-9127570548889820256L, (long)var3_2);
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String b(Object[] var1_1) {
        block131: {
            block129: {
                block130: {
                    block127: {
                        block128: {
                            block125: {
                                block126: {
                                    block124: {
                                        block122: {
                                            block123: {
                                                block120: {
                                                    block121: {
                                                        block119: {
                                                            block118: {
                                                                block116: {
                                                                    block117: {
                                                                        block114: {
                                                                            block115: {
                                                                                block112: {
                                                                                    block113: {
                                                                                        block110: {
                                                                                            block111: {
                                                                                                block108: {
                                                                                                    block109: {
                                                                                                        block104: {
                                                                                                            block105: {
                                                                                                                block133: {
                                                                                                                    block106: {
                                                                                                                        block107: {
                                                                                                                            block100: {
                                                                                                                                block101: {
                                                                                                                                    block132: {
                                                                                                                                        block102: {
                                                                                                                                            block103: {
                                                                                                                                                var4_2 = (CollectionHolder2)var1_1[0];
                                                                                                                                                var5_3 = (VectorHelper11)var1_1[1];
                                                                                                                                                var7_4 = (List)var1_1[2];
                                                                                                                                                var6_5 = ((Boolean)var1_1[3]).booleanValue();
                                                                                                                                                var8_6 = (Long)var1_1[4];
                                                                                                                                                var3_7 = (Integer)var1_1[5];
                                                                                                                                                var2_8 = (Vec3)var1_1[6];
                                                                                                                                                v0 = var8_6 = ModeComponent1.bb ^ var8_6;
                                                                                                                                                var10_9 = v0 ^ 25292554497591L;
                                                                                                                                                var12_10 = v0 ^ 132737916345292L;
                                                                                                                                                var14_11 = v0 ^ 27584797179347L;
                                                                                                                                                var17_12 = ZkmStringPool.a("\u00fd", (Object)var4_2, (long)-1086883120123970902L, (long)var8_6);
                                                                                                                                                var18_13 = new StringBuilder();
                                                                                                                                                var16_14 = ZkmStringPool.a("r", (long)-1087875733623614509L, (long)var8_6);
                                                                                                                                                try {
                                                                                                                                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var4_2, (long)-1114200865684980298L, (long)var8_6);
                                                                                                                                                    if (var16_14 == false) break block100;
                                                                                                                                                }
                                                                                                                                                catch (RuntimeException v2) {
                                                                                                                                                    try {
                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v2, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                                    }
                                                                                                                                                    catch (RuntimeException v3) {
                                                                                                                                                        try {
                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                                        }
                                                                                                                                                        catch (RuntimeException v4) {
                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v4, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                {
                                                                                                                                                    if (v1 /* !! */  == var6_5) break block101;
                                                                                                                                                    v5 = var18_13;
                                                                                                                                                    v6 = var6_5;
                                                                                                                                                    if (var8_6 <= 0L) break block102;
                                                                                                                                                    if (v6 == 0) break block103;
                                                                                                                                                }
                                                                                                                                                v7 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                                                                break block132;
                                                                                                                                            }
                                                                                                                                            v6 = 25285;
                                                                                                                                        }
                                                                                                                                        v7 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                                                    }
                                                                                                                                    v8 = new Object[3];
                                                                                                                                    v8[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>" + v7;
                                                                                                                                    v8[1] = v5;
                                                                                                                                    v8[0] = var10_9;
                                                                                                                                    ZkmStringPool.a("r", (Object)v8, (long)-939036426766686554L, (long)var8_6);
                                                                                                                                }
                                                                                                                                v1 /* !! */  = (reference)((cfr_temp_0 = var2_8.distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1040156588421345574L, (long)var8_6)) - 0.0025000000000000005) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                v9 = var16_14;
                                                                                                                                if (var8_6 >= 0L) {
                                                                                                                                    if (v9 == false) break block104;
                                                                                                                                }
                                                                                                                                ** GOTO lbl98
                                                                                                                            }
                                                                                                                            catch (RuntimeException v10) {
                                                                                                                                try {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v10, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                }
                                                                                                                                catch (RuntimeException v11) {
                                                                                                                                    try {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v11, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                    }
                                                                                                                                    catch (RuntimeException v12) {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v12, (long)-1056799566706858029L, (long)var8_6);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            {
                                                                                                                                if (v1 /* !! */  <= 0) break block105;
                                                                                                                                v13 = var18_13;
                                                                                                                                v14 = Locale.ROOT;
                                                                                                                                v15 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                                                v16 = new Object[3];
                                                                                                                                v16[0] = var2_8.distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1040156588421345574L, (long)var8_6));
                                                                                                                                v17 = v16;
                                                                                                                                v18 = v16;
                                                                                                                                v19 = 1;
                                                                                                                                v20 = var6_5;
                                                                                                                                if (var8_6 < 0L) break block106;
                                                                                                                                if (v20 == 0) break block107;
                                                                                                                            }
                                                                                                                            v21 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                                            break block133;
                                                                                                                        }
                                                                                                                        v20 = 30919;
                                                                                                                    }
                                                                                                                    v21 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                                }
                                                                                                                v17[v19] = v21;
                                                                                                                v18[2] = Math.sqrt(0.0025000000000000005);
                                                                                                                v22 = new Object[3];
                                                                                                                v22[2] = String.format(v14, v15, v18);
                                                                                                                v22[1] = v13;
                                                                                                                v22[0] = var10_9;
                                                                                                                ZkmStringPool.a("r", (Object)v22, (long)-939036426766686554L, (long)var8_6);
                                                                                                            }
                                                                                                            v1 /* !! */  = (reference)((cfr_temp_1 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1087289072503217307L, (long)var8_6).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1087289072503217307L, (long)var8_6)) - 1.0E-4) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
                                                                                                        }
                                                                                                        try {
                                                                                                            v9 = var16_14;
lbl98:
                                                                                                            // 2 sources

                                                                                                            if (var8_6 > 0L) {
                                                                                                                if (v9 == false) break block108;
                                                                                                            }
                                                                                                            ** GOTO lbl128
                                                                                                        }
                                                                                                        catch (RuntimeException v23) {
                                                                                                            try {
                                                                                                                throw ZkmStringPool.a("r", (Object)v23, (long)-1056799566706858029L, (long)var8_6);
                                                                                                            }
                                                                                                            catch (RuntimeException v24) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v24, (long)-1056799566706858029L, (long)var8_6);
                                                                                                            }
                                                                                                        }
                                                                                                        {
                                                                                                            if (v1 /* !! */  <= 0) break block109;
                                                                                                        }
                                                                                                        v25 = new Object[3];
                                                                                                        v25[0] = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1087289072503217307L, (long)var8_6).distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1087289072503217307L, (long)var8_6));
                                                                                                        v26 = new Object[2];
                                                                                                        v26[1] = ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1087289072503217307L, (long)var8_6);
                                                                                                        v26[0] = var12_10;
                                                                                                        v25[1] = ZkmStringPool.a("r", (Object)v26, (long)-1070767221440350295L, (long)var8_6);
                                                                                                        v25[2] = Math.sqrt(1.0E-4);
                                                                                                        v27 = new Object[3];
                                                                                                        v27[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", v25);
                                                                                                        v27[1] = var18_13;
                                                                                                        v27[0] = var10_9;
                                                                                                        ZkmStringPool.a("r", (Object)v27, (long)-939036426766686554L, (long)var8_6);
                                                                                                    }
                                                                                                    v1 /* !! */  = (reference)Objects.equals(ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1068733980895612450L, (long)var8_6), ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1068733980895612450L, (long)var8_6));
                                                                                                }
                                                                                                try {
                                                                                                    v9 = var16_14;
lbl128:
                                                                                                    // 2 sources

                                                                                                    if (var8_6 >= 0L) {
                                                                                                        if (v9 == false) break block110;
                                                                                                    }
                                                                                                    ** GOTO lbl149
                                                                                                }
                                                                                                catch (RuntimeException v28) {
                                                                                                    try {
                                                                                                        throw ZkmStringPool.a("r", (Object)v28, (long)-1056799566706858029L, (long)var8_6);
                                                                                                    }
                                                                                                    catch (RuntimeException v29) {
                                                                                                        throw ZkmStringPool.a("r", (Object)v29, (long)-1056799566706858029L, (long)var8_6);
                                                                                                    }
                                                                                                }
                                                                                                {
                                                                                                    if (v1 /* !! */  != false) break block111;
                                                                                                }
                                                                                                v30 = new Object[3];
                                                                                                v30[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                                v30[1] = var18_13;
                                                                                                v30[0] = var10_9;
                                                                                                ZkmStringPool.a("r", (Object)v30, (long)-939036426766686554L, (long)var8_6);
                                                                                            }
                                                                                            v1 /* !! */  = (reference)Objects.equals(ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-952794844018138438L, (long)var8_6), ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-952794844018138438L, (long)var8_6));
                                                                                        }
                                                                                        try {
                                                                                            v9 = var16_14;
lbl149:
                                                                                            // 2 sources

                                                                                            if (var8_6 > 0L) {
                                                                                                if (v9 == false) break block112;
                                                                                            }
                                                                                            ** GOTO lbl170
                                                                                        }
                                                                                        catch (RuntimeException v31) {
                                                                                            try {
                                                                                                throw ZkmStringPool.a("r", (Object)v31, (long)-1056799566706858029L, (long)var8_6);
                                                                                            }
                                                                                            catch (RuntimeException v32) {
                                                                                                throw ZkmStringPool.a("r", (Object)v32, (long)-1056799566706858029L, (long)var8_6);
                                                                                            }
                                                                                        }
                                                                                        {
                                                                                            if (v1 /* !! */  != false) break block113;
                                                                                        }
                                                                                        v33 = new Object[3];
                                                                                        v33[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                                                        v33[1] = var18_13;
                                                                                        v33[0] = var10_9;
                                                                                        ZkmStringPool.a("r", (Object)v33, (long)-939036426766686554L, (long)var8_6);
                                                                                    }
                                                                                    v1 /* !! */  = (reference)((cfr_temp_2 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1148249395951397972L, (long)var8_6).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1148249395951397972L, (long)var8_6)) - 0.0025000000000000005) == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1));
                                                                                }
                                                                                try {
                                                                                    v9 = var16_14;
lbl170:
                                                                                    // 2 sources

                                                                                    if (var8_6 >= 0L) {
                                                                                        if (v9 == false) break block114;
                                                                                    }
                                                                                    ** GOTO lbl191
                                                                                }
                                                                                catch (RuntimeException v34) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v34, (long)-1056799566706858029L, (long)var8_6);
                                                                                    }
                                                                                    catch (RuntimeException v35) {
                                                                                        throw ZkmStringPool.a("r", (Object)v35, (long)-1056799566706858029L, (long)var8_6);
                                                                                    }
                                                                                }
                                                                                {
                                                                                    if (v1 /* !! */  <= 0) break block115;
                                                                                }
                                                                                v36 = new Object[3];
                                                                                v36[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", new Object[]{ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1148249395951397972L, (long)var8_6).distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1148249395951397972L, (long)var8_6))});
                                                                                v36[1] = var18_13;
                                                                                v36[0] = var10_9;
                                                                                ZkmStringPool.a("r", (Object)v36, (long)-939036426766686554L, (long)var8_6);
                                                                            }
                                                                            v1 /* !! */  = (reference)((cfr_temp_3 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1032004663358501845L, (long)var8_6).distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1032004663358501845L, (long)var8_6)) - 0.0025000000000000005) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1));
                                                                        }
                                                                        try {
                                                                            v9 = var16_14;
lbl191:
                                                                            // 2 sources

                                                                            if (var8_6 >= 0L) {
                                                                                if (v9 == false) break block116;
                                                                            }
                                                                            ** GOTO lbl221
                                                                        }
                                                                        catch (RuntimeException v37) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v37, (long)-1056799566706858029L, (long)var8_6);
                                                                            }
                                                                            catch (RuntimeException v38) {
                                                                                throw ZkmStringPool.a("r", (Object)v38, (long)-1056799566706858029L, (long)var8_6);
                                                                            }
                                                                        }
                                                                        {
                                                                            if (v1 /* !! */  <= 0) break block117;
                                                                        }
                                                                        v39 = new Object[3];
                                                                        v39[0] = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1032004663358501845L, (long)var8_6).distanceTo((Vec3)ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1032004663358501845L, (long)var8_6));
                                                                        v40 = new Object[2];
                                                                        v40[1] = ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1032004663358501845L, (long)var8_6);
                                                                        v40[0] = var12_10;
                                                                        v39[1] = ZkmStringPool.a("r", (Object)v40, (long)-1070767221440350295L, (long)var8_6);
                                                                        v39[2] = Math.sqrt(0.0025000000000000005);
                                                                        v41 = new Object[3];
                                                                        v41[2] = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>", v39);
                                                                        v41[1] = var18_13;
                                                                        v41[0] = var10_9;
                                                                        ZkmStringPool.a("r", (Object)v41, (long)-939036426766686554L, (long)var8_6);
                                                                    }
                                                                    v1 /* !! */  = (cfr_temp_4 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1046881390242964909L, (long)var8_6) - ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1046881390242964909L, (long)var8_6)) == 0 ? 0 : (cfr_temp_4 > 0 ? 1 : -1);
                                                                }
                                                                try {
                                                                    v9 = var16_14;
lbl221:
                                                                    // 2 sources

                                                                    if (var8_6 > 0L) {
                                                                        if (v9 == false) break block118;
                                                                    }
                                                                    ** GOTO lbl236
                                                                }
                                                                catch (RuntimeException v42) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v42, (long)-1056799566706858029L, (long)var8_6);
                                                                    }
                                                                    catch (RuntimeException v43) {
                                                                        throw ZkmStringPool.a("r", (Object)v43, (long)-1056799566706858029L, (long)var8_6);
                                                                    }
                                                                }
                                                                {
                                                                    if (v1 /* !! */  != false) break block119;
                                                                }
                                                                cfr_temp_5 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-644490701474891252L, (long)var8_6) - ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-644490701474891252L, (long)var8_6);
                                                                v1 /* !! */  = cfr_temp_5 == 0 ? 0 : (cfr_temp_5 > 0 ? 1 : -1);
                                                            }
                                                            try {
                                                                v9 = var16_14;
lbl236:
                                                                // 2 sources

                                                                if (var8_6 >= 0L) {
                                                                    if (v9 == false) break block120;
                                                                }
                                                                ** GOTO lbl259
                                                            }
                                                            catch (RuntimeException v44) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v44, (long)-1056799566706858029L, (long)var8_6);
                                                                }
                                                                catch (RuntimeException v45) {
                                                                    throw ZkmStringPool.a("r", (Object)v45, (long)-1056799566706858029L, (long)var8_6);
                                                                }
                                                            }
                                                            {
                                                                if (v1 /* !! */  == false) break block121;
                                                            }
                                                        }
                                                        v46 = new Object[3];
                                                        v46[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                        v46[1] = var18_13;
                                                        v46[0] = var10_9;
                                                        ZkmStringPool.a("r", (Object)v46, (long)-939036426766686554L, (long)var8_6);
                                                    }
                                                    v1 /* !! */  = (cfr_temp_6 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-1109216786916699596L, (long)var8_6) - ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-1109216786916699596L, (long)var8_6)) == 0 ? 0 : (cfr_temp_6 > 0 ? 1 : -1);
                                                }
                                                try {
                                                    if (var8_6 <= 0L) break block122;
                                                    v9 = var16_14;
lbl259:
                                                    // 2 sources

                                                    if (v9 == false) break block122;
                                                }
                                                catch (RuntimeException v47) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v47, (long)-1056799566706858029L, (long)var8_6);
                                                    }
                                                    catch (RuntimeException v48) {
                                                        throw ZkmStringPool.a("r", (Object)v48, (long)-1056799566706858029L, (long)var8_6);
                                                    }
                                                }
                                                {
                                                    if (v1 /* !! */  == false) break block123;
                                                }
                                                v49 = new Object[3];
                                                v49[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                v49[1] = var18_13;
                                                v49[0] = var10_9;
                                                ZkmStringPool.a("r", (Object)v49, (long)-939036426766686554L, (long)var8_6);
                                            }
                                            try {
                                                v50 = var4_2;
                                                if (var8_6 <= 0L || var16_14 == false) break block124;
                                                v1 /* !! */  = (reference)ZkmStringPool.a("\u00fd", (Object)v50, (long)-877705548426882602L, (long)var8_6).equals(var7_4);
                                            }
                                            catch (RuntimeException v51) {
                                                throw ZkmStringPool.a("r", (Object)v51, (long)-1056799566706858029L, (long)var8_6);
                                            }
                                        }
                                        try {
                                            if (v1 /* !! */  == false) {
                                                v52 = new Object[3];
                                                v52[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                                v52[1] = var18_13;
                                                v52[0] = var10_9;
                                                ZkmStringPool.a("r", (Object)v52, (long)-939036426766686554L, (long)var8_6);
                                            }
                                        }
                                        catch (RuntimeException v53) {
                                            throw ZkmStringPool.a("r", (Object)v53, (long)-1056799566706858029L, (long)var8_6);
                                        }
                                        v50 = var4_2;
                                    }
                                    try {
                                        if (ZkmStringPool.a("\u00fd", (Object)v50, (long)-970605509593158985L, (long)var8_6) != this.f) {
                                            v54 = new Object[3];
                                            v54[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                            v54[1] = var18_13;
                                            v54[0] = var10_9;
                                            ZkmStringPool.a("r", (Object)v54, (long)-939036426766686554L, (long)var8_6);
                                        }
                                    }
                                    catch (RuntimeException v55) {
                                        throw ZkmStringPool.a("r", (Object)v55, (long)-1056799566706858029L, (long)var8_6);
                                    }
                                    try {
                                        v56 /* !! */  = var6_5;
                                        if (var16_14 == false) break block125;
                                    }
                                    catch (RuntimeException v57) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v57, (long)-1056799566706858029L, (long)var8_6);
                                        }
                                        catch (RuntimeException v58) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v58, (long)-1056799566706858029L, (long)var8_6);
                                            }
                                            catch (RuntimeException v59) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v59, (long)-1056799566706858029L, (long)var8_6);
                                                }
                                                catch (RuntimeException v60) {
                                                    throw ZkmStringPool.a("r", (Object)v60, (long)-1056799566706858029L, (long)var8_6);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (v56 /* !! */  != 0) break block126;
                                        v56 /* !! */  = (int)(ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-984006268537204114L, (long)var8_6) + var3_7);
                                        v61 = var16_14;
                                        if (var8_6 < 0L) ** GOTO lbl338
                                        if (v61 == false) break block125;
                                    }
                                    if (v56 /* !! */  != ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-984006268537204114L, (long)var8_6)) {
                                        v62 = new Object[3];
                                        v62[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                                        v62[1] = var18_13;
                                        v62[0] = var10_9;
                                        ZkmStringPool.a("r", (Object)v62, (long)-939036426766686554L, (long)var8_6);
                                    }
                                }
                                v56 /* !! */  = (cfr_temp_7 = ZkmStringPool.a("\u00fd", (Object)var17_12, (long)-970940373123699668L, (long)var8_6) - ZkmStringPool.a("\u00fd", (Object)var5_3, (long)-970940373123699668L, (long)var8_6)) == 0 ? 0 : (cfr_temp_7 > 0 ? 1 : -1);
                            }
                            try {
                                v61 = var16_14;
lbl338:
                                // 2 sources

                                if (var8_6 > 0L) {
                                    if (v61 == false) break block127;
                                }
                                ** GOTO lbl364
                            }
                            catch (RuntimeException v63) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v63, (long)-1056799566706858029L, (long)var8_6);
                                }
                                catch (RuntimeException v64) {
                                    throw ZkmStringPool.a("r", (Object)v64, (long)-1056799566706858029L, (long)var8_6);
                                }
                            }
                            {
                                if (v56 /* !! */  == 0) break block128;
                            }
                            v65 = new Object[3];
                            v65[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                            v65[1] = var18_13;
                            v65[0] = var10_9;
                            ZkmStringPool.a("r", (Object)v65, (long)-939036426766686554L, (long)var8_6);
                        }
                        v66 = new Object[1];
                        v66[0] = var14_11;
                        cfr_temp_8 = ZkmStringPool.a("\u00fd", (Object)var4_2, (long)-1026286354126731707L, (long)var8_6) - ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v66, (long)-941910391593596332L, (long)var8_6);
                        v56 /* !! */  = cfr_temp_8 == 0 ? 0 : (cfr_temp_8 > 0 ? 1 : -1);
                    }
                    try {
                        if (var8_6 < 0L) break block129;
                        v61 = var16_14;
lbl364:
                        // 2 sources

                        if (v61 == false) break block129;
                    }
                    catch (RuntimeException v67) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v67, (long)-1056799566706858029L, (long)var8_6);
                        }
                        catch (RuntimeException v68) {
                            throw ZkmStringPool.a("r", (Object)v68, (long)-1056799566706858029L, (long)var8_6);
                        }
                    }
                    {
                        if (v56 /* !! */  == 0) break block130;
                    }
                    v69 = new Object[3];
                    v69[2] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                    v69[1] = var18_13;
                    v69[0] = var10_9;
                    ZkmStringPool.a("r", (Object)v69, (long)-939036426766686554L, (long)var8_6);
                }
                try {
                    v70 = var18_13;
                    if (var16_14 == false) break block131;
                    v56 /* !! */  = (int)v70.isEmpty();
                }
                catch (RuntimeException v71) {
                    throw ZkmStringPool.a("r", (Object)v71, (long)-1056799566706858029L, (long)var8_6);
                }
            }
            try {
                if (var8_6 <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                if (v56 /* !! */  != 0) {
                    return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.b>";
                }
            }
            catch (RuntimeException v72) {
                throw ZkmStringPool.a("r", (Object)v72, (long)-1056799566706858029L, (long)var8_6);
            }
            v70 = var18_13;
        }
        v73 = v70.toString();
        return v73;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void n(Object[] objectArray) {
        block5: {
            StringBuilder stringBuilder;
            String string;
            StringBuilder stringBuilder2;
            block6: {
                long l = (Long)objectArray[0];
                stringBuilder2 = (StringBuilder)objectArray[1];
                string = (String)objectArray[2];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2280330231887182993L, (long)l);
                try {
                    stringBuilder = stringBuilder2;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)2168259949657213073L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2168259949657213073L, (long)l);
                    }
                }
                {
                    if (stringBuilder.isEmpty()) break block6;
                }
                stringBuilder2.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.n>");
            }
            stringBuilder = stringBuilder2.append(string);
        }
    }

    private static String c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        Vec3 vec3 = (Vec3)objectArray[1];
        return String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.c>", vec3.x, vec3.y, vec3.z);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void o(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        ModeComponent1 modeComponent1;
        int n;
        long l;
        long l2;
        block36: {
            int n2;
            Object[] objectArray3;
            double d;
            Object[] objectArray4;
            double d2;
            ItemStack itemStack2;
            CallSite callSite;
            long l3;
            long l4;
            long l5;
            Vec3 vec3;
            Vec3 vec32;
            block40: {
                ModeComponent1 modeComponent12;
                block34: {
                    block35: {
                        Object object;
                        Object[] objectArray5;
                        block39: {
                            LongState22 longState22;
                            block32: {
                                block33: {
                                    Object object2;
                                    Object[] objectArray6;
                                    block38: {
                                        ModeComponent1 modeComponent13;
                                        block30: {
                                            block31: {
                                                double d3;
                                                block37: {
                                                    Vec3 vec33;
                                                    block28: {
                                                        block29: {
                                                            vec32 = (Vec3)objectArray[0];
                                                            vec3 = (Vec3)objectArray[1];
                                                            l2 = (Long)objectArray[2];
                                                            long l6 = l2 = bb ^ l2;
                                                            long l7 = l6 ^ 0x13F2B02FA6ABL;
                                                            int n3 = (int)(l7 >>> 32);
                                                            int n4 = (int)(l7 << 32 >>> 48);
                                                            int n5 = (int)(l7 << 48 >>> 48);
                                                            l5 = l6 ^ 0x473D293F6655L;
                                                            l4 = l6 ^ 0x77BB41A5AD30L;
                                                            l = l6 ^ 0x7C5E83FDED3L;
                                                            l3 = l6 ^ 0x126E28411E57L;
                                                            callSite = ZkmStringPool.a("r", (long)4970779064545315989L, (long)l2);
                                                            try {
                                                                if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)4938879978429466837L, (long)l2) == false) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                                                            }
                                                            itemStack2 = ModeComponent1.l.player.getMainHandItem();
                                                            Object[] objectArray7 = new Object[4];
                                                            objectArray7[3] = (int)((char)n5);
                                                            objectArray7[2] = n4;
                                                            objectArray7[1] = n3;
                                                            objectArray7[0] = itemStack -> {
                                                                boolean bl;
                                                                long l = bb ^ 0x2A4459FA949AL;
                                                                try {
                                                                    bl = itemStack.getItem() == Items.ENDER_PEARL;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8043944422500350248L, (long)l);
                                                                }
                                                                return bl;
                                                            };
                                                            n = ClientComponent118.c(objectArray7);
                                                            try {
                                                                vec33 = this.B;
                                                                if (callSite != false) break block28;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                                                                }
                                                                catch (RuntimeException runtimeException2) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5163783133314224431L, (long)l2);
                                                                }
                                                            }
                                                            {
                                                                if (vec33 != null) break block29;
                                                            }
                                                            d3 = 0.0;
                                                            break block37;
                                                        }
                                                        vec33 = vec32;
                                                    }
                                                    d3 = vec33.distanceTo(this.B);
                                                }
                                                d2 = d3;
                                                try {
                                                    this.B = vec32;
                                                    modeComponent1 = this;
                                                    string2 = "pearl t=%d/%d: plan %s, aim %s (%.3f deg off, tolerance %.3f, settle %d), eye %s step %.3fb, known movement %s, window %s, hand %s%s, pearl slot %d (selected %d), searches %d/%d/%d/%d sub/cancel/deliver/solve";
                                                    Object[] objectArray8 = new Object[19];
                                                    objectArray8[0] = this.p;
                                                    objectArray8[1] = 100;
                                                    Object[] objectArray9 = objectArray8;
                                                    objectArray6 = objectArray8;
                                                    int n6 = 2;
                                                    modeComponent13 = this;
                                                    if (callSite != false) break block30;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                                                    }
                                                    catch (RuntimeException runtimeException3) {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5163783133314224431L, (long)l2);
                                                    }
                                                }
                                                {
                                                    if (modeComponent13.L != null) break block31;
                                                }
                                                object2 = "none";
                                                break block38;
                                            }
                                            modeComponent13 = this;
                                        }
                                        object2 = "held " + (modeComponent13.p - this.A) + "t";
                                    }
                                    try {
                                        objectArray9[n6] = object2;
                                        Object[] objectArray10 = objectArray6;
                                        objectArray5 = objectArray6;
                                        int n7 = 3;
                                        longState22 = this.s;
                                        if (callSite != false) break block32;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                                        }
                                        catch (RuntimeException runtimeException4) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)5163783133314224431L, (long)l2);
                                        }
                                    }
                                    {
                                        if (longState22 != null) break block33;
                                    }
                                    object = "none";
                                    break block39;
                                }
                                longState22 = this.s;
                            }
                            object = ZkmStringPool.a("\u00fd", (Object)longState22, (long)4987592249288767154L, (long)l2);
                        }
                        try {
                            objectArray10[n7] = object;
                            Object[] objectArray11 = objectArray5;
                            objectArray4 = objectArray5;
                            int n8 = 4;
                            modeComponent12 = this;
                            if (callSite != false) break block34;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                            }
                            catch (RuntimeException runtimeException5) {
                                throw ZkmStringPool.a("r", (Object)runtimeException5, (long)5163783133314224431L, (long)l2);
                            }
                        }
                        {
                            if (modeComponent12.s != null) break block35;
                        }
                        d = 0.0;
                        break block40;
                    }
                    modeComponent12 = this;
                }
                d = ((ClientComponent10)((Object)ZkmStringPool.a("\u00fd", (Object)modeComponent12.a, (Object)new Object[0], (long)5186526763345398769L, (long)l2))).c(new Object[]{ZkmStringPool.a("\u00fd", (Object)this.s, (long)5184716596173995473L, (long)l2)});
            }
            try {
                objectArray11[n8] = d;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l3;
                objectArray4[5] = ((ClientComponent10)((Object)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5186526763345398769L, (long)l2))).b(objectArray12);
                objectArray4[6] = this.Q;
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = vec32;
                objectArray13[0] = l4;
                objectArray4[7] = ZkmStringPool.a("r", (Object)objectArray13, (long)5179088859003470165L, (long)l2);
                objectArray4[8] = d2;
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = vec3;
                objectArray14[0] = l4;
                objectArray4[9] = ZkmStringPool.a("r", (Object)objectArray14, (long)5179088859003470165L, (long)l2);
                Object[] objectArray15 = new Object[2];
                objectArray15[1] = vec32;
                objectArray15[0] = l5;
                Object[] objectArray16 = new Object[2];
                objectArray16[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)5083267983335515227L, (long)l2);
                objectArray16[0] = l4;
                objectArray4[10] = ZkmStringPool.a("r", (Object)objectArray16, (long)5179088859003470165L, (long)l2);
                objectArray3 = objectArray4;
                objectArray2 = objectArray4;
                n2 = 11;
                string = itemStack2.getItem().toString();
                if (callSite != false) break block36;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5163783133314224431L, (long)l2);
                }
                catch (RuntimeException runtimeException6) {
                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)5163783133314224431L, (long)l2);
                }
            }
            {
                objectArray3[n2] = string;
                objectArray3 = objectArray2;
                objectArray2 = objectArray2;
                n2 = 12;
                string = ModeComponent1.l.player.getCooldowns().isOnCooldown(itemStack2) ? " (on cooldown)" : "";
            }
        }
        objectArray3[n2] = string;
        objectArray2[13] = n;
        objectArray2[14] = ModeComponent1.l.player.getInventory().getSelectedSlot();
        objectArray2[15] = this.w;
        objectArray2[16] = this.x;
        objectArray2[17] = this.y;
        objectArray2[18] = this.z;
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = objectArray2;
        objectArray17[1] = string2;
        objectArray17[0] = l;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray17, (long)4925840446564607656L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p(Object[] objectArray) {
        String string;
        Object[] objectArray2;
        String string2;
        ModeComponent1 modeComponent1;
        long l;
        long l2;
        block41: {
            LocalPlayer localPlayer;
            block36: {
                block37: {
                    int n;
                    Object[] objectArray3;
                    Object object;
                    Object[] objectArray4;
                    double d;
                    CallSite callSite;
                    long l3;
                    LongState22 longState22;
                    boolean bl;
                    Vec3 vec3;
                    Vec3 vec32;
                    block40: {
                        LongState22 longState222;
                        block34: {
                            block35: {
                                Object object2;
                                Object[] objectArray5;
                                block39: {
                                    Object object3;
                                    block31: {
                                        DataRecord4 dataRecord4;
                                        block32: {
                                            block33: {
                                                double d2;
                                                int n2;
                                                block38: {
                                                    Vec3 vec33;
                                                    block29: {
                                                        block30: {
                                                            ModeComponent1 modeComponent12;
                                                            block27: {
                                                                block28: {
                                                                    vec32 = (Vec3)objectArray[0];
                                                                    vec3 = (Vec3)objectArray[1];
                                                                    n2 = (Integer)objectArray[2];
                                                                    l2 = (Long)objectArray[3];
                                                                    bl = (Boolean)objectArray[4];
                                                                    longState22 = (LongState22)objectArray[5];
                                                                    long l4 = l2 = bb ^ l2;
                                                                    l3 = l4 ^ 0x235713B77792L;
                                                                    l = l4 ^ 0x5329BA2D0471L;
                                                                    callSite = ZkmStringPool.a("r", (long)-7153601703764967539L, (long)l2);
                                                                    try {
                                                                        modeComponent12 = this;
                                                                        if (callSite == false) break block27;
                                                                    }
                                                                    catch (RuntimeException runtimeException) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
                                                                        }
                                                                        catch (RuntimeException runtimeException2) {
                                                                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7130564306947814515L, (long)l2);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (ZkmStringPool.a("\u00fd", (Object)modeComponent12.a, (Object)new Object[0], (long)-7050321719373786505L, (long)l2) != false) break block28;
                                                                        return;
                                                                    }
                                                                }
                                                                modeComponent12 = this;
                                                            }
                                                            try {
                                                                vec33 = modeComponent12.B;
                                                                if (callSite == false) break block29;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
                                                                }
                                                                catch (RuntimeException runtimeException3) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-7130564306947814515L, (long)l2);
                                                                }
                                                            }
                                                            {
                                                                if (vec33 != null) break block30;
                                                            }
                                                            d2 = 0.0;
                                                            break block38;
                                                        }
                                                        vec33 = vec32;
                                                    }
                                                    d2 = vec33.distanceTo(this.B);
                                                }
                                                d = d2;
                                                try {
                                                    this.B = vec32;
                                                    modeComponent1 = this;
                                                    string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                                                    Object[] objectArray6 = new Object[]{};
                                                    objectArray6[0] = this.p;
                                                    Object[] objectArray7 = objectArray6;
                                                    objectArray5 = objectArray6;
                                                    int n3 = 1;
                                                    object3 = n2;
                                                    if (l2 < 0L) break block31;
                                                    objectArray7[n3] = object3;
                                                    objectArray7 = objectArray5;
                                                    objectArray5 = objectArray5;
                                                    n3 = 2;
                                                    dataRecord4 = this.am;
                                                    if (callSite == false) break block32;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
                                                    }
                                                    catch (RuntimeException runtimeException4) {
                                                        throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-7130564306947814515L, (long)l2);
                                                    }
                                                }
                                                {
                                                    if (dataRecord4 != null) break block33;
                                                }
                                                object2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                                                break block39;
                                            }
                                            dataRecord4 = this.am;
                                        }
                                        object3 = ZkmStringPool.a("\u00fd", (Object)dataRecord4, (long)-7106662731615556949L, (long)l2) - (this.p - this.an);
                                    }
                                    object2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>" + object3 + "t";
                                }
                                try {
                                    objectArray7[n3] = object2;
                                    Object[] objectArray8 = objectArray5;
                                    objectArray4 = objectArray5;
                                    int n4 = 3;
                                    longState222 = this.s;
                                    if (callSite == false) break block34;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
                                    }
                                    catch (RuntimeException runtimeException5) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException5, (long)-7130564306947814515L, (long)l2);
                                    }
                                }
                                {
                                    if (longState222 != null) break block35;
                                }
                                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                                break block40;
                            }
                            longState222 = this.s;
                        }
                        object = ZkmStringPool.a("\u00fd", (Object)longState222, (long)-6947602500362179568L, (long)l2);
                    }
                    try {
                        objectArray8[n4] = object;
                        objectArray4[4] = longState22;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = vec32;
                        objectArray9[0] = l3;
                        objectArray4[5] = ZkmStringPool.a("r", (Object)objectArray9, (long)-7098371147740800009L, (long)l2);
                        objectArray4[0] = d;
                        Object[] objectArray10 = new Object[2];
                        objectArray10[1] = vec3;
                        objectArray10[0] = l3;
                        objectArray4[0] = ZkmStringPool.a("r", (Object)objectArray10, (long)-7098371147740800009L, (long)l2);
                        objectArray4[0] = bl;
                        objectArray3 = objectArray4;
                        objectArray2 = objectArray4;
                        n = 0;
                        localPlayer = ModeComponent1.l.player;
                        if (l2 < 0L || callSite == false) break block36;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
                        }
                        catch (RuntimeException runtimeException6) {
                            throw ZkmStringPool.a("r", (Object)runtimeException6, (long)-7130564306947814515L, (long)l2);
                        }
                    }
                    {
                        objectArray3[n] = localPlayer.getInventory().getSelectedSlot();
                        objectArray3 = objectArray2;
                        objectArray2 = objectArray2;
                        n = 0;
                        if (this.ab != -1) break block37;
                    }
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
                    break block41;
                }
                localPlayer = ModeComponent1.l.level.getEntity(this.ab);
            }
            try {
                string = localPlayer == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.p>";
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7130564306947814515L, (long)l2);
            }
        }
        objectArray3[n] = string;
        objectArray2[0] = this.w;
        objectArray2[0] = this.x;
        objectArray2[0] = this.y;
        objectArray2[0] = this.z;
        Object[] objectArray11 = new Object[3];
        objectArray11[2] = objectArray2;
        objectArray11[1] = string2;
        objectArray11[0] = l;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray11, (long)-6990064746436297718L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        String string;
        ModeComponent1 modeComponent1;
        long l;
        long l2;
        block25: {
            Object object2;
            String string2;
            block20: {
                block21: {
                    block22: {
                        Object object3;
                        Object[] objectArray3;
                        CallSite callSite;
                        block24: {
                            int n;
                            block17: {
                                Object object4;
                                block18: {
                                    block19: {
                                        Object object5;
                                        Object[] objectArray4;
                                        block23: {
                                            ModeComponent1 modeComponent12;
                                            block15: {
                                                block16: {
                                                    l2 = (Long)objectArray[0];
                                                    long l3 = l2 = bb ^ l2;
                                                    long l4 = l3 ^ 0x157592458679L;
                                                    l = l3 ^ 0x2E35FC109416L;
                                                    callSite = ZkmStringPool.a("r", (long)927231601506004970L, (long)l2);
                                                    try {
                                                        modeComponent1 = this;
                                                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                                                        Object[] objectArray5 = new Object[]{};
                                                        objectArray5[0] = this.p;
                                                        Object[] objectArray6 = new Object[1];
                                                        objectArray6[0] = l4;
                                                        objectArray5[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)996719029322728996L, (long)l2);
                                                        objectArray5[2] = this.w;
                                                        objectArray5[3] = this.x;
                                                        objectArray5[4] = this.y;
                                                        objectArray5[5] = this.z;
                                                        Object[] objectArray7 = objectArray5;
                                                        objectArray4 = objectArray5;
                                                        int n2 = 0;
                                                        modeComponent12 = this;
                                                        if (callSite == false) break block15;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)967245423569165290L, (long)l2);
                                                        }
                                                        catch (RuntimeException runtimeException2) {
                                                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)967245423569165290L, (long)l2);
                                                        }
                                                    }
                                                    {
                                                        if (modeComponent12.W != null) break block16;
                                                    }
                                                    object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                                                    break block23;
                                                }
                                                modeComponent12 = this;
                                            }
                                            object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + modeComponent12.R;
                                        }
                                        try {
                                            objectArray7[n2] = object5;
                                            Object[] objectArray8 = objectArray4;
                                            objectArray3 = objectArray4;
                                            int n3 = 0;
                                            n = this.at;
                                            object4 = callSite;
                                            if (l2 < 0L) break block17;
                                            if (object4 == false) break block18;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)967245423569165290L, (long)l2);
                                            }
                                            catch (RuntimeException runtimeException3) {
                                                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)967245423569165290L, (long)l2);
                                            }
                                        }
                                        {
                                            if (n >= 0) break block19;
                                        }
                                        object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                                        break block24;
                                    }
                                    n = this.at;
                                }
                                object4 = 11392;
                            }
                            object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + n;
                        }
                        try {
                            objectArray8[n3] = object3;
                            Object[] objectArray9 = objectArray3;
                            objectArray2 = objectArray3;
                            int n = 0;
                            string2 = this.t;
                            object2 = callSite;
                            if (l2 <= 0L) break block20;
                            if (object2 == false) break block21;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)967245423569165290L, (long)l2);
                            }
                            catch (RuntimeException runtimeException4) {
                                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)967245423569165290L, (long)l2);
                            }
                        }
                        {
                            if (string2 != null) break block22;
                        }
                        object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>";
                        break block25;
                    }
                    string2 = this.t;
                }
                object2 = this.v;
            }
            object = "\"" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.q>" + (int)object2 + "t";
        }
        objectArray9[n] = object;
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = objectArray2;
        objectArray10[1] = string;
        objectArray10[0] = l;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray10, (long)1051925012049783917L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        ClientComponent8 clientComponent8;
        long l7;
        block22: {
            CallSite callSite;
            long l8;
            long l9;
            long l10;
            block23: {
                block21: {
                    boolean bl;
                    l7 = (Long)objectArray[0];
                    clientComponent8 = (ClientComponent8)objectArray[1];
                    long l11 = l7 = bb ^ l7;
                    l6 = l11 ^ 0x22A2C08164DDL;
                    l10 = l11 ^ 0x72C197E6D036L;
                    l5 = l11 ^ 0x796700B447C7L;
                    long l12 = l11 ^ 0x66878EDEBF46L;
                    l4 = l11 ^ 0x3C5BA908E6CEL;
                    l9 = l11 ^ 0x7F17E609634BL;
                    l8 = l11 ^ 0x321A2D017D9DL;
                    l3 = l11 ^ 0x29E7587F885DL;
                    l2 = l11 ^ 0x7542F5C8DB0EL;
                    l = l11 ^ 0x7CF30BA9A90AL;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)9000156501823403144L, (long)l7);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = new LongState22(ModeComponent1.l.player.getYRot(), -90.0);
                    objectArray2[0] = l12;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8790881552282300162L, (long)l7);
                    CallSite callSite3 = callSite2;
                    ItemStack itemStack = ModeComponent1.l.player.getMainHandItem();
                    try {
                        if (callSite3 != false) return;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)9202062371385649458L, (long)l7);
                        }
                        catch (RuntimeException runtimeException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)9202062371385649458L, (long)l7);
                            }
                            catch (RuntimeException runtimeException3) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)9202062371385649458L, (long)l7);
                                }
                                catch (RuntimeException runtimeException4) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)9202062371385649458L, (long)l7);
                                }
                            }
                        }
                    }
                    {
                        if (itemStack.getItem() != Items.ENDER_PEARL) break block21;
                        bl = ModeComponent1.l.player.getCooldowns().isOnCooldown(itemStack);
                    }
                    if (!bl) break block23;
                }
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l8;
                objectArray3[1] = "the hotbar or the pearl cooldown is not ready";
                objectArray3[0] = "pearl waiting: hotbar selection or cooldown";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)9149219892357028448L, (long)l7);
                return;
            }
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l9;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)9180131950326422560L, (long)l7);
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)9202062371385649458L, (long)l7);
            }
            if (callSite == false) {
                Object[] objectArray5 = new Object[3];
                objectArray5[2] = l8;
                objectArray5[1] = "the aim never reached straight up";
                objectArray5[0] = "pearl waiting: body turning up";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)9149219892357028448L, (long)l7);
                return;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l10;
            String string = ClientComponent94.a(objectArray6);
            try {
                try {
                    if (string == null) break block22;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)9202062371385649458L, (long)l7);
                }
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = l8;
                objectArray7[1] = "something else is taking the use click";
                objectArray7[0] = "pearl click held: " + string;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)9149219892357028448L, (long)l7);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)9202062371385649458L, (long)l7);
            }
        }
        Vec3 vec3 = ModeComponent1.l.player.getEyePosition();
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l5;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this.c, (Object)objectArray8, (long)9002641619379277678L, (long)l7);
        CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8986878898136867425L, (long)l7);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)8944653699049221404L, (long)l7);
        ((KeyBindingAccessor)ModeComponent1.l.options.keyUse).setClickCount(1);
        clientComponent8.a(new Object[0]);
        this.R = this.p;
        this.T = vec3;
        this.U = ModeComponent1.l.player.position();
        this.W = vec3.add(0.0, -0.1, 0.0);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = callSite;
        objectArray10[1] = l3;
        objectArray10[0] = callSite4;
        this.X = ZkmStringPool.a("r", (Object)objectArray10, (long)9216860285533493362L, (long)l7);
        this.Y = callSite;
        this.Z = callSite4;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)9027978508986925210L, (long)l7);
        objectArray12[2] = l6;
        objectArray12[1] = this.X;
        objectArray12[0] = this.W;
        this.aa = ZkmStringPool.a("r", (Object)objectArray12, (long)8790165675246146893L, (long)l7);
        this.S = (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)8982365807440398947L, (long)l7);
        this.o = PearlWindMode.Wind;
        Object[] objectArray13 = new Object[3];
        objectArray13[2] = new Object[]{callSite4, this.p, this.S};
        objectArray13[1] = "elevator: pearl thrown at %s on tick %d, charge in %dt";
        objectArray13[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)8953475295349513909L, (long)l7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        ClientComponent8 clientComponent8;
        block25: {
            long l6;
            long l7;
            block24: {
                ModeComponent1 modeComponent1;
                long l8;
                block23: {
                    ModeComponent1 modeComponent12;
                    block22: {
                        clientComponent8 = (ClientComponent8)objectArray[0];
                        l5 = (Long)objectArray[1];
                        long l9 = l5 = bb ^ l5;
                        l7 = l9 ^ 0x597656AECF61L;
                        l6 = l9 ^ 0x3EFD4993B78CL;
                        l4 = l9 ^ 0x2ABB50ABD8FCL;
                        l3 = l9 ^ 0x7067777D8174L;
                        l8 = l9 ^ 0x332B387C04F1L;
                        l2 = l9 ^ 0x71818E4D1AEL;
                        l = l9 ^ 0x397E2BBDBCB4L;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)1971651516140770098L, (long)l5);
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = new LongState22(ModeComponent1.l.player.getYRot(), -90.0);
                        objectArray2[0] = l4;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2181202434509457592L, (long)l5);
                        CallSite callSite3 = callSite2;
                        try {
                            modeComponent12 = this;
                            if (callSite3 != false) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)1733330345486143112L, (long)l5);
                            }
                        }
                        {
                            if (modeComponent12.S <= 0) break block23;
                        }
                        modeComponent12 = this;
                    }
                    --modeComponent12.S;
                    return;
                }
                try {
                    if (ModeComponent1.l.player.getMainHandItem().getItem() != Items.WIND_CHARGE) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = "wind waiting: hotbar selection";
                        objectArray3[0] = l7;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2015852339386699713L, (long)l5);
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
                }
                try {
                    modeComponent1 = this;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)1733330345486143112L, (long)l5);
                    }
                }
                {
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l8;
                    if (ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray4, (long)1791356650920016794L, (long)l5) != false) break block24;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "wind waiting: body turning up";
                objectArray5[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)2015852339386699713L, (long)l5);
                return;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l6;
            String string = ClientComponent94.a(objectArray6);
            try {
                try {
                    if (string == null) break block25;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "wind click held: " + string;
                objectArray7[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)2015852339386699713L, (long)l5);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
            }
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)1989332209856875174L, (long)l5);
        ((KeyBindingAccessor)ModeComponent1.l.options.keyUse).setClickCount(1);
        clientComponent8.a(new Object[0]);
        Object[] objectArray9 = new Object[3];
        objectArray9[2] = new Object[]{this.p, this.p - this.R};
        objectArray9[1] = "elevator: charge thrown on tick %d, %d ticks after the pearl";
        objectArray9[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)2016326664740305167L, (long)l5);
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = null;
        objectArray10[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)2181202434509457592L, (long)l5);
        this.S = -1;
        try {
            ModeComponent1 modeComponent1 = this;
            callSite = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)1872891617639485665L, (long)l5);
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)1733330345486143112L, (long)l5);
            }
            catch (RuntimeException runtimeException4) {
                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)1733330345486143112L, (long)l5);
            }
        }
        {
            modeComponent1.aH = callSite != false ? (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)1857024888230146273L, (long)l5) : -1;
        }
        this.o = PearlWindMode.Watch;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray11, (long)1934657461285308796L, (long)l5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        float f;
        block9: {
            float f2;
            CallSite callSite;
            long l;
            block10: {
                block8: {
                    ClientComponent11 clientComponent11;
                    block7: {
                        l = (Long)objectArray[0];
                        l = bb ^ l;
                        callSite = ZkmStringPool.a("r", (long)2222764165398484662L, (long)l);
                        try {
                            clientComponent11 = GhostRotations.x.O;
                            if (callSite != false) break block7;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)2128628555871832844L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2128628555871832844L, (long)l);
                            }
                        }
                        {
                            if (clientComponent11 == null) break block8;
                        }
                        clientComponent11 = GhostRotations.x.O;
                    }
                    f2 = clientComponent11.b(new Object[0]);
                    break block10;
                }
                f2 = ModeComponent1.l.player.getXRot();
            }
            float f3 = f2;
            try {
                float f4 = f3 - -89.5f;
                f = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                if (callSite != false) return (boolean)f;
                if (f > 0) break block9;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)2128628555871832844L, (long)l);
            }
            f = 1.0f;
            return (boolean)f;
        }
        f = 0.0f;
        return (boolean)f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        block7: {
            Object object;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            long l6;
            block6: {
                l6 = (Long)objectArray[0];
                long l7 = l6 = bb ^ l6;
                l5 = l7 ^ 0x797B0F71A45DL;
                l4 = l7 ^ 0xCCDE785982L;
                l3 = l7 ^ 0x25321A4D1FFAL;
                l2 = l7 ^ 0x335CEFD90B76L;
                l = l7 ^ 0x3D34B8D98F8CL;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6969502351772913550L, (long)l6);
                CallSite callSite2 = ZkmStringPool.a("r", (long)-6954408042395937006L, (long)l6);
                try {
                    object = callSite;
                    if (callSite2 != false) break block6;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7192729208250185048L, (long)l6);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7192729208250185048L, (long)l6);
                    }
                }
                {
                    if (object < 0) break block7;
                }
                object = this.ad;
            }
            if (object == false) {
                Vec3 vec3 = ModeComponent1.l.player.getEyePosition();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this.c, (Object)objectArray2, (long)-6956426695897633548L, (long)l6);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l2;
                Object[] objectArray5 = new Object[10];
                objectArray5[9] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-7199705584955172158L, (long)l6);
                objectArray5[8] = this.h;
                objectArray5[7] = callSite3;
                objectArray5[6] = vec3;
                objectArray5[5] = (int)callSite;
                objectArray5[4] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7010388770035735893L, (long)l6);
                objectArray5[3] = this.X;
                objectArray5[2] = this.Y;
                objectArray5[1] = this.W;
                objectArray5[0] = l;
                CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6943709662132377326L, (long)l6);
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = false;
                objectArray6[1] = callSite4;
                objectArray6[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-7120599758169619624L, (long)l6);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] var1_1) {
        block148: {
            block146: {
                block145: {
                    block144: {
                        block143: {
                            block142: {
                                block141: {
                                    block134: {
                                        block137: {
                                            block138: {
                                                block140: {
                                                    block139: {
                                                        block147: {
                                                            block135: {
                                                                block132: {
                                                                    block133: {
                                                                        block131: {
                                                                            block130: {
                                                                                block129: {
                                                                                    var4_2 = (ClientComponent8)var1_1[0];
                                                                                    var2_3 = (Long)var1_1[1];
                                                                                    v0 = var2_3 = ModeComponent1.bb ^ var2_3;
                                                                                    var5_4 = v0 ^ 52106140977393L;
                                                                                    var7_5 = v0 ^ 45087896684487L;
                                                                                    var9_6 = v0 ^ 67773659834756L;
                                                                                    var11_7 = v0 ^ 107661372150307L;
                                                                                    var13_8 = v0 ^ 89671409632920L;
                                                                                    var15_9 = v0 ^ 97625168783391L;
                                                                                    var17_10 = v0 ^ 35759751444077L;
                                                                                    var19_11 = v0 ^ 131409494918831L;
                                                                                    var21_12 = v0 ^ 15370245680456L;
                                                                                    var23_13 = v0 ^ 17454995511383L;
                                                                                    var25_14 = v0 ^ 54452628747597L;
                                                                                    var27_15 = v0 ^ 40993857917939L;
                                                                                    var29_16 = v0 ^ 74853124314203L;
                                                                                    var31_17 = v0 ^ 59396708761205L;
                                                                                    var33_18 = v0 ^ 6540407684340L;
                                                                                    var35_19 = v0 ^ 19093736948954L;
                                                                                    var37_20 = v0 ^ 62017722871819L;
                                                                                    var39_21 = v0 ^ 132625928276109L;
                                                                                    var41_22 = v0 ^ 37672341049605L;
                                                                                    var43_23 = v0 ^ 93956372383884L;
                                                                                    var45_24 = v0 ^ 130004925271433L;
                                                                                    var47_25 = v0 ^ 134056654357077L;
                                                                                    var49_26 = v0 ^ 119999509341726L;
                                                                                    var51_27 = v0 ^ 2896672900939L;
                                                                                    var63_28 = ZkmStringPool.a("r", (long)5955375416930998987L, (long)var2_3);
                                                                                    try {
                                                                                        v1 = this;
                                                                                    }
                                                                                    catch (RuntimeException v2) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v2, (long)5906205087569610609L, (long)var2_3);
                                                                                        }
                                                                                        catch (RuntimeException v3) {
                                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)5906205087569610609L, (long)var2_3);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (ZkmStringPool.a("\u00fd", (Object)v1.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) != CrosshairElevatorMode.Elevator) break block129;
                                                                                    }
                                                                                    v4 = new Object[2];
                                                                                    v4[1] = var43_23;
                                                                                    v4[0] = var4_2;
                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)5997567861415873688L, (long)var2_3);
                                                                                    return;
                                                                                }
                                                                                var64_29 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5953229093805342123L, (long)var2_3);
                                                                                try {
                                                                                    v5 = this.ad;
                                                                                }
                                                                                catch (RuntimeException v6) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v6, (long)5906205087569610609L, (long)var2_3);
                                                                                    }
                                                                                    catch (RuntimeException v7) {
                                                                                        throw ZkmStringPool.a("r", (Object)v7, (long)5906205087569610609L, (long)var2_3);
                                                                                    }
                                                                                }
                                                                                {
                                                                                    if (!v5) break block130;
                                                                                }
                                                                                v8 = new Object[3];
                                                                                v8[2] = new Object[]{(int)var64_29};
                                                                                v8[1] = "pearl spent before the wind was thrown, on pearl tick %d";
                                                                                v8[0] = var39_21;
                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)5909398443630276854L, (long)var2_3);
                                                                                v9 = new Object[1];
                                                                                v9[0] = var5_4;
                                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)5947247644341149180L, (long)var2_3);
                                                                                return;
                                                                            }
                                                                            v10 = new Object[2];
                                                                            v10[1] = var15_9;
                                                                            v10[0] = (int)var64_29;
                                                                            try {
                                                                                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)5927294641468741149L, (long)var2_3) != false) break block131;
                                                                            }
                                                                            catch (RuntimeException v11) {
                                                                                throw ZkmStringPool.a("r", (Object)v11, (long)5906205087569610609L, (long)var2_3);
                                                                            }
                                                                            try {
                                                                                if (var64_29 <= 20) break block131;
                                                                            }
                                                                            catch (RuntimeException v12) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v12, (long)5906205087569610609L, (long)var2_3);
                                                                                }
                                                                                catch (RuntimeException v13) {
                                                                                    throw ZkmStringPool.a("r", (Object)v13, (long)5906205087569610609L, (long)var2_3);
                                                                                }
                                                                            }
                                                                            {
                                                                                var65_30 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) == CrosshairElevatorMode.Crosshair ? "Range" : "Height";
                                                                            }
                                                                            v14 = new Object[2];
                                                                            v14[1] = String.format(Locale.ROOT, "Pearl will not pass through the %s window again", new Object[]{var65_30});
                                                                            v14[0] = var33_18;
                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)5799540136016233804L, (long)var2_3);
                                                                            return;
                                                                        }
                                                                        var65_31 = ModeComponent1.l.player.getEyePosition();
                                                                        v15 = new Object[1];
                                                                        v15[0] = var9_6;
                                                                        var66_32 = ZkmStringPool.a("\u00fd", (Object)this.c, (Object)v15, (long)5957288269017309485L, (long)var2_3);
                                                                        var67_33 = ModeComponent1.l.player.getMainHandItem();
                                                                        try {
                                                                            v16 = var67_33.getItem() == Items.WIND_CHARGE;
                                                                        }
                                                                        catch (RuntimeException v17) {
                                                                            throw ZkmStringPool.a("r", (Object)v17, (long)5906205087569610609L, (long)var2_3);
                                                                        }
                                                                        var68_34 = v16;
                                                                        var69_35 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5977554864211348514L, (long)var2_3);
                                                                        try {
                                                                            v18 = new Object[6];
                                                                            v18[5] = var69_35;
                                                                            v18[4] = var68_34;
                                                                            v18[3] = var45_24;
                                                                            v18[2] = (int)var64_29;
                                                                            v18[1] = var66_32;
                                                                            v18[0] = var65_31;
                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)5844315216352941968L, (long)var2_3);
                                                                            v19 = this;
                                                                        }
                                                                        catch (RuntimeException v20) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v20, (long)5906205087569610609L, (long)var2_3);
                                                                            }
                                                                            catch (RuntimeException v21) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v21, (long)5906205087569610609L, (long)var2_3);
                                                                                }
                                                                                catch (RuntimeException v22) {
                                                                                    throw ZkmStringPool.a("r", (Object)v22, (long)5906205087569610609L, (long)var2_3);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (!v19.al) break block132;
                                                                            this.al = false;
                                                                            if (this.am == null) break block132;
                                                                        }
                                                                        var70_36 = ZkmStringPool.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an);
                                                                        v23 = new Object[1];
                                                                        v23[0] = var19_11;
                                                                        v24 = new Object[10];
                                                                        v24[9] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)5894302832181581595L, (long)var2_3);
                                                                        v24[8] = 0;
                                                                        v24[7] = var66_32;
                                                                        v24[6] = var65_31.add(var66_32.scale(Math.max(0, (int)var70_36)));
                                                                        v24[5] = (int)(var64_29 + Math.max(0, (int)var70_36));
                                                                        v24[4] = null;
                                                                        v24[3] = this.X;
                                                                        v24[2] = this.Y;
                                                                        v24[1] = this.W;
                                                                        v24[0] = var47_25;
                                                                        var71_38 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)5943546455242056907L, (long)var2_3);
                                                                        try {
                                                                            try {
                                                                                if (var70_36 < 0) break block133;
                                                                            }
                                                                            catch (RuntimeException v25) {
                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)5906205087569610609L, (long)var2_3);
                                                                            }
                                                                        }
                                                                        catch (RuntimeException v26) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v26, (long)5906205087569610609L, (long)var2_3);
                                                                            }
                                                                            catch (RuntimeException v27) {
                                                                                throw ZkmStringPool.a("r", (Object)v27, (long)5906205087569610609L, (long)var2_3);
                                                                            }
                                                                        }
                                                                        {
                                                                            v28 = new Object[3];
                                                                            v28[2] = ZkmStringPool.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3);
                                                                            v28[1] = var7_5;
                                                                            v28[0] = var71_38;
                                                                            if (ZkmStringPool.a("r", (Object)v28, (long)6035757720100887199L, (long)var2_3) != null) ** GOTO lbl176
                                                                        }
                                                                    }
                                                                    v29 = new Object[3];
                                                                    v29[2] = new Object[0];
                                                                    v29[1] = "observed pearl launch invalidated the held wind plan; planning with actual launch";
                                                                    v29[0] = var39_21;
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)5909398443630276854L, (long)var2_3);
                                                                    this.am = null;
                                                                    try {
                                                                        break block132;
lbl176:
                                                                        // 1 sources

                                                                        v30 = new Object[3];
                                                                        v30[2] = new Object[0];
                                                                        v30[1] = "observed pearl launch still intersects the held wind plan; keeping its aim and throw tick";
                                                                        v30[0] = var39_21;
                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)5909398443630276854L, (long)var2_3);
                                                                    }
                                                                    catch (RuntimeException v31) {
                                                                        throw ZkmStringPool.a("r", (Object)v31, (long)5906205087569610609L, (long)var2_3);
                                                                    }
                                                                }
                                                                try {
                                                                    v32 = this.am;
                                                                }
                                                                catch (RuntimeException v33) {
                                                                    throw ZkmStringPool.a("r", (Object)v33, (long)5906205087569610609L, (long)var2_3);
                                                                }
                                                                try {
                                                                    if (v32 != null) {
                                                                    }
                                                                    ** GOTO lbl225
                                                                }
                                                                catch (RuntimeException v34) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v34, (long)5906205087569610609L, (long)var2_3);
                                                                    }
                                                                    catch (RuntimeException v35) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v35, (long)5906205087569610609L, (long)var2_3);
                                                                        }
                                                                        catch (RuntimeException v36) {
                                                                            throw ZkmStringPool.a("r", (Object)v36, (long)5906205087569610609L, (long)var2_3);
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (var65_31.distanceToSqr(this.ao.add(this.ap.scale((double)(this.p - this.an)))) > 0.0025000000000000005) ** GOTO lbl225
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!(var66_32.distanceToSqr(this.ap) > 1.0E-4)) {
                                                                        }
                                                                        ** GOTO lbl225
                                                                    }
                                                                    catch (RuntimeException v37) {
                                                                        throw ZkmStringPool.a("r", (Object)v37, (long)5906205087569610609L, (long)var2_3);
                                                                    }
                                                                    v38 = new Object[2];
                                                                    v38[1] = var27_15;
                                                                    v38[0] = var65_31;
                                                                    v39 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)5982295561917725177L, (long)var2_3);
                                                                }
                                                                catch (RuntimeException v40) {
                                                                    throw ZkmStringPool.a("r", (Object)v40, (long)5906205087569610609L, (long)var2_3);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (v39 == false) break block134;
                                                                    }
                                                                    catch (RuntimeException v41) {
                                                                        throw ZkmStringPool.a("r", (Object)v41, (long)5906205087569610609L, (long)var2_3);
                                                                    }
lbl225:
                                                                    // 4 sources

                                                                    this.am = null;
                                                                    v42 = this;
                                                                }
                                                                catch (RuntimeException v43) {
                                                                    throw ZkmStringPool.a("r", (Object)v43, (long)5906205087569610609L, (long)var2_3);
                                                                }
                                                                try {
                                                                    v44 = this.W;
                                                                    v45 = this.Y;
                                                                    v46 = this.X;
                                                                    v47 = new Object[1];
                                                                    v47[0] = var29_16;
                                                                    v48 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v47, (long)6012125554939735922L, (long)var2_3);
                                                                    v49 = var64_29;
                                                                    v50 = var65_31;
                                                                    v51 = var66_32;
                                                                    v52 = this.h;
                                                                    if (!var68_34) break block135;
                                                                }
                                                                catch (RuntimeException v53) {
                                                                    throw ZkmStringPool.a("r", (Object)v53, (long)5906205087569610609L, (long)var2_3);
                                                                }
                                                                v54 = 0;
                                                                break block147;
                                                            }
                                                            v54 = 1;
                                                        }
                                                        v55 = new Object[1];
                                                        v55[0] = var19_11;
                                                        var53_39 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v55, (long)5894302832181581595L, (long)var2_3);
                                                        var55_40 = Math.max(v52, v54);
                                                        var56_41 = v51;
                                                        var57_42 = v50;
                                                        var58_43 = v49;
                                                        var59_44 = v48;
                                                        var60_45 = v46;
                                                        var61_46 = v45;
                                                        var62_47 = v44;
                                                        v56 = new Object[10];
                                                        v56[9] = (double)var53_39;
                                                        v56[8] = var55_40;
                                                        v56[7] = var56_41;
                                                        v56[6] = var57_42;
                                                        v56[5] = (int)var58_43;
                                                        v56[4] = var59_44;
                                                        v56[3] = var60_45;
                                                        v56[2] = var61_46;
                                                        v56[1] = var62_47;
                                                        v56[0] = var47_25;
                                                        var70_37 = ZkmStringPool.a("\u00fd", (Object)v42, (Object)v56, (long)5943546455242056907L, (long)var2_3);
                                                        v57 = new Object[3];
                                                        v57[2] = false;
                                                        v57[1] = var70_37;
                                                        v57[0] = var11_7;
                                                        var71_38 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)5834352740453289601L, (long)var2_3);
                                                        try {
                                                            try {
                                                                if (var71_38 == null) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (RuntimeException v58) {
                                                                throw ZkmStringPool.a("r", (Object)v58, (long)5906205087569610609L, (long)var2_3);
                                                            }
                                                        }
                                                        catch (RuntimeException v59) {
                                                            throw ZkmStringPool.a("r", (Object)v59, (long)5906205087569610609L, (long)var2_3);
                                                        }
                                                        this.am = ZkmStringPool.a("\u00fd", (Object)var71_38, (long)5971022273250914148L, (long)var2_3);
                                                        this.ar = (int)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6010222979234616701L, (long)var2_3);
                                                        this.an = (int)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)5871492482077877529L, (long)var2_3), (long)5957184543556262632L, (long)var2_3);
                                                        this.ao = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)5871492482077877529L, (long)var2_3), (long)5785135229772749320L, (long)var2_3), (long)5851001927164931704L, (long)var2_3);
                                                        this.ap = var66_32;
                                                        v60 = new Object[2];
                                                        v60[1] = var65_31;
                                                        v60[0] = var37_20;
                                                        this.V = ZkmStringPool.a("\u00fd", (Object)this, (Object)v60, (long)5824590378719539717L, (long)var2_3);
                                                        try {
                                                            v61 = this;
                                                        }
                                                        catch (RuntimeException v62) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v62, (long)5906205087569610609L, (long)var2_3);
                                                            }
                                                            catch (RuntimeException v63) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v63, (long)5906205087569610609L, (long)var2_3);
                                                                }
                                                                catch (RuntimeException v64) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v64, (long)5906205087569610609L, (long)var2_3);
                                                                    }
                                                                    catch (RuntimeException v65) {
                                                                        throw ZkmStringPool.a("r", (Object)v65, (long)5906205087569610609L, (long)var2_3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v61.am != null) break block137;
                                                            v66 = this.as = this.as + 1;
                                                        }
                                                        if (ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3) != null) {
                                                            v67 = new Object[4];
                                                            v67[0] = (double)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)6004758851209192133L, (long)var2_3);
                                                            v67[1] = (int)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)5943308474086032976L, (long)var2_3);
                                                            v67[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5963181448275220082L, (long)var2_3);
                                                            v68 = new Object[1];
                                                            v68[0] = var19_11;
                                                            v67[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v68, (long)5894302832181581595L, (long)var2_3);
                                                            v69 = new Object[3];
                                                            v69[2] = v67;
                                                            v69[1] = "wind diagnostic: best catch ignoring timing is %.1f blocks at t=%d, window is %.1f to %.1f";
                                                            v69[0] = var39_21;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v69, (long)5909398443630276854L, (long)var2_3);
                                                        }
                                                        try {
                                                            v70 = this;
                                                            v71 = var64_29;
                                                        }
                                                        catch (RuntimeException v72) {
                                                            throw ZkmStringPool.a("r", (Object)v72, (long)5906205087569610609L, (long)var2_3);
                                                        }
                                                        try {
                                                            v73 = new Object[2];
                                                            v73[1] = var15_9;
                                                            v73[0] = (int)v71;
                                                            if (ZkmStringPool.a("\u00fd", (Object)v70, (Object)v73, (long)5927294641468741149L, (long)var2_3) != false) break block138;
                                                        }
                                                        catch (RuntimeException v74) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v74, (long)5906205087569610609L, (long)var2_3);
                                                            }
                                                            catch (RuntimeException v75) {
                                                                throw ZkmStringPool.a("r", (Object)v75, (long)5906205087569610609L, (long)var2_3);
                                                            }
                                                        }
                                                        {
                                                            var72_48 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5830630955900277138L, (long)var2_3) == CrosshairElevatorMode.Crosshair ? "Range" : "Height";
                                                        }
                                                        try {
                                                            v76 = this;
                                                            if (ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3) != null) break block139;
                                                            v77 = String.format(Locale.ROOT, "Pearl will not pass through the %s window again", new Object[]{var72_48});
                                                            break block140;
                                                        }
                                                        catch (RuntimeException v78) {
                                                            throw ZkmStringPool.a("r", (Object)v78, (long)5906205087569610609L, (long)var2_3);
                                                        }
                                                    }
                                                    v77 = String.format(Locale.ROOT, "Pearl is past the %s window; it could still be caught at %.0f blocks", new Object[]{var72_48, (double)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var71_38, (long)6011038386839244007L, (long)var2_3), (long)6004758851209192133L, (long)var2_3)});
                                                }
                                                v79 = new Object[2];
                                                v79[1] = v77;
                                                v79[0] = var33_18;
                                                ZkmStringPool.a("\u00fd", (Object)v76, (Object)v79, (long)5799540136016233804L, (long)var2_3);
                                                return;
                                            }
                                            v80 = new Object[2];
                                            v80[1] = "no intercept yet, still tracking the pearl";
                                            v80[0] = var13_8;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v80, (long)5908925011164563000L, (long)var2_3);
                                            return;
                                        }
                                        this.as = 0;
                                        v81 = new Object[3];
                                        v81[2] = new Object[]{(int)var64_29, ZkmStringPool.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3), (int)(ZkmStringPool.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an)), (double)ZkmStringPool.a("\u00fd", (Object)var69_35, (Object)ZkmStringPool.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3), (long)5973863417807138551L, (long)var2_3), this.ar, (int)ZkmStringPool.a("\u00fd", (Object)this.am, (long)5943308474086032976L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.am, (long)6004758851209192133L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.am, (long)5822239035018529307L, (long)var2_3), (double)ZkmStringPool.a("\u00fd", (Object)this.am, (long)5908800103115023743L, (long)var2_3), (double)(ZkmStringPool.a("\u00fd", (Object)this.am, (long)5803411299452272696L, (long)var2_3) * 100.0)};
                                        v81[1] = "wind plan: pearl tick %d, throw %s in %dt (turn %.1f deg, lead %dt), catch t=%d at %.1fb (off %.2f, clearance %.2f, %.0f%%)";
                                        v81[0] = var39_21;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v81, (long)5909398443630276854L, (long)var2_3);
                                    }
                                    v82 = new Object[2];
                                    v82[1] = ZkmStringPool.a("\u00fd", (Object)this.am, (long)5875770700905036337L, (long)var2_3);
                                    v82[0] = var41_22;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v82, (long)6321990609658511681L, (long)var2_3);
                                    var70_36 = ZkmStringPool.a("\u00fd", (Object)this.am, (long)5880615153094288983L, (long)var2_3) - (this.p - this.an);
                                    try {
                                        if (var70_36 > 0) {
                                            return;
                                        }
                                    }
                                    catch (RuntimeException v83) {
                                        throw ZkmStringPool.a("r", (Object)v83, (long)5906205087569610609L, (long)var2_3);
                                    }
                                    try {
                                        try {
                                            if (var70_36 >= 0) break block141;
                                        }
                                        catch (RuntimeException v84) {
                                            throw ZkmStringPool.a("r", (Object)v84, (long)5906205087569610609L, (long)var2_3);
                                        }
                                        v85 = new Object[3];
                                        v85[2] = new Object[]{(int)(-var70_36)};
                                        v85[1] = "throw tick missed by %d, planning again";
                                        v85[0] = var39_21;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v85, (long)5909398443630276854L, (long)var2_3);
                                        this.am = null;
                                        return;
                                    }
                                    catch (RuntimeException v86) {
                                        throw ZkmStringPool.a("r", (Object)v86, (long)5906205087569610609L, (long)var2_3);
                                    }
                                }
                                try {
                                    try {
                                        if (var68_34) break block142;
                                    }
                                    catch (RuntimeException v87) {
                                        throw ZkmStringPool.a("r", (Object)v87, (long)5906205087569610609L, (long)var2_3);
                                    }
                                    v88 = new Object[3];
                                    v88[2] = new Object[0];
                                    v88[1] = "wind not in hand on the throw tick, planning again";
                                    v88[0] = var39_21;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v88, (long)5909398443630276854L, (long)var2_3);
                                    this.am = null;
                                    return;
                                }
                                catch (RuntimeException v89) {
                                    throw ZkmStringPool.a("r", (Object)v89, (long)5906205087569610609L, (long)var2_3);
                                }
                            }
                            try {
                                if (ModeComponent1.l.player.getCooldowns().isOnCooldown(var67_33)) {
                                    v90 = new Object[3];
                                    v90[2] = new Object[0];
                                    v90[1] = "wind on cooldown on the throw tick, planning again";
                                    v90[0] = var39_21;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v90, (long)5909398443630276854L, (long)var2_3);
                                    this.am = null;
                                    return;
                                }
                            }
                            catch (RuntimeException v91) {
                                throw ZkmStringPool.a("r", (Object)v91, (long)5906205087569610609L, (long)var2_3);
                            }
                            v92 = new Object[1];
                            v92[0] = var31_17;
                            var71_38 = ClientComponent94.a(v92);
                            try {
                                try {
                                    if (var71_38 == null) break block143;
                                }
                                catch (RuntimeException v93) {
                                    throw ZkmStringPool.a("r", (Object)v93, (long)5906205087569610609L, (long)var2_3);
                                }
                                v94 = new Object[3];
                                v94[2] = new Object[]{var71_38};
                                v94[1] = "wind click held: %s, planning again";
                                v94[0] = var39_21;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v94, (long)5909398443630276854L, (long)var2_3);
                                this.am = null;
                                return;
                            }
                            catch (RuntimeException v95) {
                                throw ZkmStringPool.a("r", (Object)v95, (long)5906205087569610609L, (long)var2_3);
                            }
                        }
                        v96 = new Object[1];
                        v96[0] = var29_16;
                        v97 = new Object[1];
                        v97[0] = var19_11;
                        v98 = new Object[10];
                        v98[9] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v97, (long)5894302832181581595L, (long)var2_3);
                        v98[8] = 0;
                        v98[7] = var66_32;
                        v98[6] = var65_31;
                        v98[5] = (int)var64_29;
                        v98[4] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v96, (long)6012125554939735922L, (long)var2_3);
                        v98[3] = this.X;
                        v98[2] = this.Y;
                        v98[1] = this.W;
                        v98[0] = var47_25;
                        var72_49 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v98, (long)5943546455242056907L, (long)var2_3);
                        v99 = new Object[3];
                        v99[2] = var69_35;
                        v99[1] = var7_5;
                        v99[0] = var72_49;
                        var73_50 = ZkmStringPool.a("r", (Object)v99, (long)6035757720100887199L, (long)var2_3);
                        try {
                            try {
                                if (var73_50 != null) break block144;
                            }
                            catch (RuntimeException v100) {
                                throw ZkmStringPool.a("r", (Object)v100, (long)5906205087569610609L, (long)var2_3);
                            }
                            v101 = new Object[3];
                            v101[2] = new Object[]{var69_35};
                            v101[1] = "body %s does not make the catch, planning again";
                            v101[0] = var39_21;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v101, (long)5909398443630276854L, (long)var2_3);
                            this.am = null;
                            return;
                        }
                        catch (RuntimeException v102) {
                            throw ZkmStringPool.a("r", (Object)v102, (long)5906205087569610609L, (long)var2_3);
                        }
                    }
                    v103 = new Object[3];
                    v103[2] = var66_32;
                    v103[1] = var49_26;
                    v103[0] = var69_35;
                    var74_51 = ZkmStringPool.a("r", (Object)v103, (long)5884965960518874673L, (long)var2_3);
                    v104 = new Object[4];
                    v104[3] = var17_10;
                    v104[2] = (int)(ZkmStringPool.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3) - var64_29 - true);
                    v104[1] = var74_51;
                    v104[0] = var65_31;
                    var75_52 = ZkmStringPool.a("r", (Object)v104, (long)5849178946373190992L, (long)var2_3);
                    try {
                        v105 = this;
                        v106 = var75_52;
                    }
                    catch (RuntimeException v107) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v107, (long)5906205087569610609L, (long)var2_3);
                        }
                        catch (RuntimeException v108) {
                            throw ZkmStringPool.a("r", (Object)v108, (long)5906205087569610609L, (long)var2_3);
                        }
                    }
                    {
                        v109 = new Object[2];
                        v109[1] = var51_27;
                        v109[0] = v106;
                        if (ZkmStringPool.a("\u00fd", (Object)v105, (Object)v109, (long)5939986558852063798L, (long)var2_3) == false) break block145;
                    }
                    v110 = new Object[3];
                    v110[2] = new Object[0];
                    v110[1] = "wind path blocked by terrain, planning again";
                    v110[0] = var39_21;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v110, (long)5909398443630276854L, (long)var2_3);
                    this.am = null;
                    return;
                }
                v111 = new Object[1];
                v111[0] = var25_14;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v111, (long)5936465463057400671L, (long)var2_3);
                ((KeyBindingAccessor)ModeComponent1.l.options.keyUse).setClickCount(1);
                var4_2.a(new Object[0]);
                this.at = this.p;
                this.aD = (int)var64_29;
                this.aG = var74_51;
                this.au = var65_31;
                this.av = var66_32;
                this.aw = var69_35;
                this.ax = ZkmStringPool.a("\u00fd", (Object)var73_50, (long)5931142649823129114L, (long)var2_3);
                this.ay = (int)ZkmStringPool.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3);
                this.az = var75_52;
                var76_53 = ZkmStringPool.a("\u00fd", (Object)this.am, (long)5803411299452272696L, (long)var2_3);
                try {
                    v112 = this;
                    v113 = "wind thrown at %s on pearl tick %d (%d ticks after the pearl), catch t=%d at %.1fb, crosshair %s, sampled reliability %.0f%%, pearl launch %s, client entity age %d";
                    v114 = new Object[9];
                    v114[0] = var69_35;
                    v114[1] = (int)var64_29;
                    v114[2] = this.p - this.R;
                    v114[3] = (int)ZkmStringPool.a("\u00fd", (Object)var73_50, (long)5819849257516491109L, (long)var2_3);
                    v115 = new Object[2];
                    v115[1] = var21_12;
                    v115[0] = ZkmStringPool.a("\u00fd", (Object)var73_50, (long)5931142649823129114L, (long)var2_3);
                    v114[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v115, (long)5792104230890931591L, (long)var2_3);
                    v116 = v114;
                    v117 = v114;
                    v118 = 5;
                    v119 = new Object[2];
                    v119[1] = var35_19;
                    v119[0] = ModeComponent1.l.hitResult;
                    v120 = ClientComponent94.b(v119);
                }
                catch (RuntimeException v121) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v121, (long)5906205087569610609L, (long)var2_3);
                    }
                    catch (RuntimeException v122) {
                        throw ZkmStringPool.a("r", (Object)v122, (long)5906205087569610609L, (long)var2_3);
                    }
                }
                {
                    v116[v118] = v120;
                    v117[6] = (double)(var76_53 * 100.0);
                    v123 = v117;
                    v124 = v117;
                    v125 = 7;
                    v126 = this.ak != false ? "observed" : "nominal";
                }
                try {
                    v123[v125] = v126;
                    v127 = v124;
                    v128 = v124;
                    v129 = 8;
                    if (this.ab < 0) break block146;
                }
                catch (RuntimeException v130) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v130, (long)5906205087569610609L, (long)var2_3);
                    }
                    catch (RuntimeException v131) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v131, (long)5906205087569610609L, (long)var2_3);
                        }
                        catch (RuntimeException v132) {
                            throw ZkmStringPool.a("r", (Object)v132, (long)5906205087569610609L, (long)var2_3);
                        }
                    }
                }
                {
                    if (ModeComponent1.l.level.getEntity(this.ab) == null) break block146;
                }
                v133 = ModeComponent1.l.level.getEntity((int)this.ab).tickCount;
                break block148;
            }
            v133 = -1;
        }
        try {
            v127[v129] = v133;
            v134 = new Object[3];
            v134[2] = v128;
            v134[1] = v113;
            v134[0] = var39_21;
            ZkmStringPool.a("\u00fd", (Object)v112, (Object)v134, (long)5909398443630276854L, (long)var2_3);
            v135 = new Object[2];
            v135[1] = null;
            v135[0] = var41_22;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v135, (long)6321990609658511681L, (long)var2_3);
            v136 = this;
            v137 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5765964289279990040L, (long)var2_3);
        }
        catch (RuntimeException v138) {
            try {
                throw ZkmStringPool.a("r", (Object)v138, (long)5906205087569610609L, (long)var2_3);
            }
            catch (RuntimeException v139) {
                throw ZkmStringPool.a("r", (Object)v139, (long)5906205087569610609L, (long)var2_3);
            }
        }
        {
            v136.aH = v137 != false ? (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5781622139395127576L, (long)var2_3) : -1;
        }
        this.o = PearlWindMode.Watch;
        v140 = new Object[1];
        v140[0] = var23_13;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v140, (long)5989858207681609861L, (long)var2_3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] var1_1) {
        block189: {
            block191: {
                block192: {
                    block197: {
                        block195: {
                            block196: {
                                block203: {
                                    block193: {
                                        block194: {
                                            block190: {
                                                block188: {
                                                    block187: {
                                                        block186: {
                                                            block183: {
                                                                block184: {
                                                                    block185: {
                                                                        block182: {
                                                                            block180: {
                                                                                block181: {
                                                                                    block201: {
                                                                                        block178: {
                                                                                            block179: {
                                                                                                block202: {
                                                                                                    block175: {
                                                                                                        block177: {
                                                                                                            block176: {
                                                                                                                block172: {
                                                                                                                    block174: {
                                                                                                                        block173: {
                                                                                                                            block170: {
                                                                                                                                block200: {
                                                                                                                                    block171: {
                                                                                                                                        block198: {
                                                                                                                                            block199: {
                                                                                                                                                var2_2 = (ClientComponent8)var1_1[0];
                                                                                                                                                var3_3 = (Long)var1_1[1];
                                                                                                                                                v0 = var3_3 = ModeComponent1.bb ^ var3_3;
                                                                                                                                                var5_4 = v0 ^ 55265017477815L;
                                                                                                                                                var7_5 = v0 ^ 101426486102636L;
                                                                                                                                                var9_6 = v0 ^ 136127688393921L;
                                                                                                                                                var11_7 = v0 ^ 76874180696665L;
                                                                                                                                                var13_8 = v0 ^ 111874954623691L;
                                                                                                                                                var15_9 = v0 ^ 69697877549891L;
                                                                                                                                                var17_10 = v0 ^ 53594218288562L;
                                                                                                                                                var19_11 = v0 ^ 10830706588366L;
                                                                                                                                                var21_12 = v0 ^ 18529054269198L;
                                                                                                                                                var23_13 = v0 ^ 78857076345754L;
                                                                                                                                                var25_14 = v0 ^ 28926629455845L;
                                                                                                                                                v1 = ZkmStringPool.a("r", (long)6981603355747297421L, (long)var3_3);
                                                                                                                                                v2 = new Object[2];
                                                                                                                                                v2[1] = var17_10;
                                                                                                                                                v2[0] = var2_2;
                                                                                                                                                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v2, (long)6977896501641621650L, (long)var3_3);
                                                                                                                                                var27_15 = v1;
                                                                                                                                                try {
                                                                                                                                                    v3 = new Object[1];
                                                                                                                                                    v3[0] = var23_13;
                                                                                                                                                    v4 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v3, (long)6994285756917121846L, (long)var3_3);
                                                                                                                                                    if (var27_15 != false) break block170;
                                                                                                                                                }
                                                                                                                                                catch (RuntimeException v5) {
                                                                                                                                                    try {
                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v5, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                    }
                                                                                                                                                    catch (RuntimeException v6) {
                                                                                                                                                        try {
                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v6, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                        }
                                                                                                                                                        catch (RuntimeException v7) {
                                                                                                                                                            try {
                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v7, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                            }
                                                                                                                                                            catch (RuntimeException v8) {
                                                                                                                                                                try {
                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v8, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                                }
                                                                                                                                                                catch (RuntimeException v9) {
                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v9, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                {
                                                                                                                                                    if (v4 /* !! */  != false) break block171;
                                                                                                                                                    v4 /* !! */  = (CallSite)this.aH;
                                                                                                                                                    v10 = var27_15;
                                                                                                                                                    if (var3_3 <= 0L) ** GOTO lbl60
                                                                                                                                                }
                                                                                                                                                if (v10 != false || var3_3 < 0L) break block198;
                                                                                                                                                if (v4 /* !! */  <= 0) break block199;
                                                                                                                                                v11 = this;
                                                                                                                                                if (var3_3 < 0L) break block200;
                                                                                                                                                --v11.aH;
                                                                                                                                                break block171;
                                                                                                                                            }
                                                                                                                                            v4 /* !! */  = (CallSite)this.aH;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            v10 = var27_15;
lbl60:
                                                                                                                                            // 2 sources

                                                                                                                                            if (v10 != false) break block170;
                                                                                                                                        }
                                                                                                                                        catch (RuntimeException v12) {
                                                                                                                                            try {
                                                                                                                                                throw ZkmStringPool.a("r", (Object)v12, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                            }
                                                                                                                                            catch (RuntimeException v13) {
                                                                                                                                                try {
                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v13, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                }
                                                                                                                                                catch (RuntimeException v14) {
                                                                                                                                                    try {
                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v14, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                    }
                                                                                                                                                    catch (RuntimeException v15) {
                                                                                                                                                        try {
                                                                                                                                                            throw ZkmStringPool.a("r", (Object)v15, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                        }
                                                                                                                                                        catch (RuntimeException v16) {
                                                                                                                                                            try {
                                                                                                                                                                throw ZkmStringPool.a("r", (Object)v16, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                            }
                                                                                                                                                            catch (RuntimeException v17) {
                                                                                                                                                                try {
                                                                                                                                                                    throw ZkmStringPool.a("r", (Object)v17, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                                }
                                                                                                                                                                catch (RuntimeException v18) {
                                                                                                                                                                    try {
                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v18, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                                    }
                                                                                                                                                                    catch (RuntimeException v19) {
                                                                                                                                                                        throw ZkmStringPool.a("r", (Object)v19, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        {
                                                                                                                                            if (v4 /* !! */  != false) break block171;
                                                                                                                                            this.aH = -1;
                                                                                                                                            if (this.q < 0 || this.q > 0) break block171;
                                                                                                                                        }
                                                                                                                                        v4 /* !! */  = (CallSite)ModeComponent1.l.player.getInventory().getSelectedSlot();
                                                                                                                                        v20 = var27_15;
                                                                                                                                        if (var3_3 <= 0L) ** GOTO lbl101
                                                                                                                                        if (v20 != false) break block170;
                                                                                                                                        if (v4 /* !! */  != this.q) {
                                                                                                                                            ((KeyBindingAccessor)ModeComponent1.l.options.keyHotbarSlots[this.q]).setClickCount(1);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v11 = this;
                                                                                                                                }
                                                                                                                                v4 /* !! */  = (CallSite)v11.ab;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                v20 = var27_15;
lbl101:
                                                                                                                                // 2 sources

                                                                                                                                if (v20 != false) break block172;
                                                                                                                            }
                                                                                                                            catch (RuntimeException v21) {
                                                                                                                                try {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v21, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                }
                                                                                                                                catch (RuntimeException v22) {
                                                                                                                                    try {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v22, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                    }
                                                                                                                                    catch (RuntimeException v23) {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v23, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            {
                                                                                                                                if (v4 /* !! */  < 0) break block173;
                                                                                                                                v24 = this;
                                                                                                                                if (var27_15 != false) break block174;
                                                                                                                            }
                                                                                                                            if (v24.aa == null) break block173;
                                                                                                                            var29_16 = ModeComponent1.l.level.getEntity(this.ab);
                                                                                                                            try {
                                                                                                                                if (!(var29_16 instanceof ThrownEnderpearl)) break block173;
                                                                                                                            }
                                                                                                                            catch (RuntimeException v25) {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)7183543894239032631L, (long)var3_3);
                                                                                                                            }
                                                                                                                            var28_18 = (ThrownEnderpearl)var29_16;
                                                                                                                            try {
                                                                                                                                v4 /* !! */  = (CallSite)var28_18.tickCount;
                                                                                                                                v26 = var27_15;
                                                                                                                                if (var3_3 >= 0L) {
                                                                                                                                    if (v26 != false) break block172;
                                                                                                                                }
                                                                                                                                ** GOTO lbl143
                                                                                                                            }
                                                                                                                            catch (RuntimeException v27) {
                                                                                                                                try {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v27, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                }
                                                                                                                                catch (RuntimeException v28) {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v28, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            {
                                                                                                                                if (v4 /* !! */  >= this.aa.size()) break block173;
                                                                                                                            }
                                                                                                                            this.aj = Math.max(this.aj, var28_18.position().distanceTo((Vec3)this.aa.get(var28_18.tickCount)));
                                                                                                                        }
                                                                                                                        v24 = this;
                                                                                                                    }
                                                                                                                    v4 /* !! */  = (CallSite)v24.aA;
                                                                                                                }
                                                                                                                try {
                                                                                                                    v26 = var27_15;
lbl143:
                                                                                                                    // 2 sources

                                                                                                                    if (v26 != false) break block175;
                                                                                                                }
                                                                                                                catch (RuntimeException v29) {
                                                                                                                    try {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v29, (long)7183543894239032631L, (long)var3_3);
                                                                                                                    }
                                                                                                                    catch (RuntimeException v30) {
                                                                                                                        try {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v30, (long)7183543894239032631L, (long)var3_3);
                                                                                                                        }
                                                                                                                        catch (RuntimeException v31) {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v31, (long)7183543894239032631L, (long)var3_3);
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                {
                                                                                                                    if (v4 /* !! */  < 0) break block176;
                                                                                                                    v32 = this;
                                                                                                                    if (var27_15 != false) break block177;
                                                                                                                }
                                                                                                                if (v32.az != null) {
                                                                                                                    var29_16 = ModeComponent1.l.level.getEntity(this.aA);
                                                                                                                    try {
                                                                                                                        if (!(var29_16 instanceof WindCharge)) break block176;
                                                                                                                    }
                                                                                                                    catch (RuntimeException v33) {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v33, (long)7183543894239032631L, (long)var3_3);
                                                                                                                    }
                                                                                                                    var28_18 = (WindCharge)var29_16;
                                                                                                                    try {
                                                                                                                        v34 = var28_18.tickCount;
                                                                                                                        v35 = this.az.size();
                                                                                                                    }
                                                                                                                    catch (RuntimeException v36) {
                                                                                                                        try {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v36, (long)7183543894239032631L, (long)var3_3);
                                                                                                                        }
                                                                                                                        catch (RuntimeException v37) {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v37, (long)7183543894239032631L, (long)var3_3);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    {
                                                                                                                        if (v34 >= v35) break block176;
                                                                                                                    }
                                                                                                                    this.aC = Math.max(this.aC, var28_18.position().distanceTo((Vec3)this.az.get(var28_18.tickCount)));
                                                                                                                }
                                                                                                            }
                                                                                                            v32 = this;
                                                                                                        }
                                                                                                        v4 /* !! */  = (CallSite)(v32.p - this.R);
                                                                                                    }
                                                                                                    var28_19 /* !! */  = v4 /* !! */ ;
                                                                                                    try {
                                                                                                        v38 = new Object[2];
                                                                                                        v38[1] = (int)var28_19 /* !! */ ;
                                                                                                        v38[0] = var25_14;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)7069120168176381411L, (long)var3_3);
                                                                                                        v39 = this;
                                                                                                        if (var27_15 != false) break block178;
                                                                                                    }
                                                                                                    catch (RuntimeException v40) {
                                                                                                        try {
                                                                                                            throw ZkmStringPool.a("r", (Object)v40, (long)7183543894239032631L, (long)var3_3);
                                                                                                        }
                                                                                                        catch (RuntimeException v41) {
                                                                                                            try {
                                                                                                                throw ZkmStringPool.a("r", (Object)v41, (long)7183543894239032631L, (long)var3_3);
                                                                                                            }
                                                                                                            catch (RuntimeException v42) {
                                                                                                                try {
                                                                                                                    throw ZkmStringPool.a("r", (Object)v42, (long)7183543894239032631L, (long)var3_3);
                                                                                                                }
                                                                                                                catch (RuntimeException v43) {
                                                                                                                    try {
                                                                                                                        throw ZkmStringPool.a("r", (Object)v43, (long)7183543894239032631L, (long)var3_3);
                                                                                                                    }
                                                                                                                    catch (RuntimeException v44) {
                                                                                                                        try {
                                                                                                                            throw ZkmStringPool.a("r", (Object)v44, (long)7183543894239032631L, (long)var3_3);
                                                                                                                        }
                                                                                                                        catch (RuntimeException v45) {
                                                                                                                            try {
                                                                                                                                throw ZkmStringPool.a("r", (Object)v45, (long)7183543894239032631L, (long)var3_3);
                                                                                                                            }
                                                                                                                            catch (RuntimeException v46) {
                                                                                                                                try {
                                                                                                                                    throw ZkmStringPool.a("r", (Object)v46, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                }
                                                                                                                                catch (RuntimeException v47) {
                                                                                                                                    try {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v47, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                    }
                                                                                                                                    catch (RuntimeException v48) {
                                                                                                                                        throw ZkmStringPool.a("r", (Object)v48, (long)7183543894239032631L, (long)var3_3);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    {
                                                                                                        if (v39.k) break block179;
                                                                                                        if (this.ad) break block179;
                                                                                                    }
                                                                                                    v49 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)7110219363112657876L, (long)var3_3);
                                                                                                    v50 = CrosshairElevatorMode.Elevator;
                                                                                                    if (var3_3 <= 0L) break block201;
                                                                                                    if (v49 == v50) break block179;
                                                                                                    v51 /* !! */  = var28_19 /* !! */ ;
                                                                                                    if (var3_3 <= 0L) break block202;
                                                                                                    if (v51 /* !! */  <= false) break block179;
                                                                                                    v39 = this;
                                                                                                    v52 = var27_15;
                                                                                                    if (var3_3 <= 0L) ** GOTO lbl257
                                                                                                    if (v52 != false) break block178;
                                                                                                    v53 = new Object[2];
                                                                                                    v53[1] = var11_7;
                                                                                                    v53[0] = (int)var28_19 /* !! */ ;
                                                                                                    v51 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v39, (Object)v53, (long)6919752459001275483L, (long)var3_3);
                                                                                                }
                                                                                                try {
                                                                                                    if (v51 /* !! */  == false) {
                                                                                                        v54 = new Object[3];
                                                                                                        v54[2] = new Object[]{(int)var28_19 /* !! */ };
                                                                                                        v54[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                                                                        v54[0] = var13_8;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)6936805337864209072L, (long)var3_3);
                                                                                                        v55 = new Object[1];
                                                                                                        v55[0] = var5_4;
                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v55, (long)6975727387325607866L, (long)var3_3);
                                                                                                        return;
                                                                                                    }
                                                                                                }
                                                                                                catch (RuntimeException v56) {
                                                                                                    throw ZkmStringPool.a("r", (Object)v56, (long)7183543894239032631L, (long)var3_3);
                                                                                                }
                                                                                            }
                                                                                            v39 = this;
                                                                                        }
                                                                                        try {
                                                                                            v52 = var27_15;
lbl257:
                                                                                            // 2 sources

                                                                                            if (v52 != false) break block180;
                                                                                            v49 = ZkmStringPool.a("\u00fd", (Object)v39.a, (Object)new Object[0], (long)7110219363112657876L, (long)var3_3);
                                                                                            v50 = CrosshairElevatorMode.Elevator;
                                                                                        }
                                                                                        catch (RuntimeException v57) {
                                                                                            throw ZkmStringPool.a("r", (Object)v57, (long)7183543894239032631L, (long)var3_3);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (v49 == v50) break block181;
                                                                                    }
                                                                                    catch (RuntimeException v58) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v58, (long)7183543894239032631L, (long)var3_3);
                                                                                        }
                                                                                        catch (RuntimeException v59) {
                                                                                            try {
                                                                                                throw ZkmStringPool.a("r", (Object)v59, (long)7183543894239032631L, (long)var3_3);
                                                                                            }
                                                                                            catch (RuntimeException v60) {
                                                                                                try {
                                                                                                    throw ZkmStringPool.a("r", (Object)v60, (long)7183543894239032631L, (long)var3_3);
                                                                                                }
                                                                                                catch (RuntimeException v61) {
                                                                                                    try {
                                                                                                        throw ZkmStringPool.a("r", (Object)v61, (long)7183543894239032631L, (long)var3_3);
                                                                                                    }
                                                                                                    catch (RuntimeException v62) {
                                                                                                        try {
                                                                                                            throw ZkmStringPool.a("r", (Object)v62, (long)7183543894239032631L, (long)var3_3);
                                                                                                        }
                                                                                                        catch (RuntimeException v63) {
                                                                                                            try {
                                                                                                                throw ZkmStringPool.a("r", (Object)v63, (long)7183543894239032631L, (long)var3_3);
                                                                                                            }
                                                                                                            catch (RuntimeException v64) {
                                                                                                                throw ZkmStringPool.a("r", (Object)v64, (long)7183543894239032631L, (long)var3_3);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        v65 = this.k;
                                                                                        if (var27_15 != false) break block182;
                                                                                    }
                                                                                    if (v65 != 0 || this.ad) break block181;
                                                                                    v65 = (int)var28_19 /* !! */ ;
                                                                                    v66 = var27_15;
                                                                                    if (var3_3 < 0L) ** GOTO lbl329
                                                                                    if (v66 == false) {
                                                                                        if (v65 > this.ay + 3) {
                                                                                            v67 = new Object[3];
                                                                                            v67[2] = new Object[0];
                                                                                            v67[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                                                            v67[0] = var13_8;
                                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v67, (long)6936805337864209072L, (long)var3_3);
                                                                                            v68 = new Object[1];
                                                                                            v68[0] = var7_5;
                                                                                            ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v68, (long)7073089503709181508L, (long)var3_3);
                                                                                            this.am = null;
                                                                                            v69 = new Object[2];
                                                                                            v69[1] = null;
                                                                                            v69[0] = var15_9;
                                                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v69, (long)7348227344566792967L, (long)var3_3);
                                                                                            this.i = this.p;
                                                                                            this.aA = -1;
                                                                                            this.aB = -1;
                                                                                            this.at = -1;
                                                                                            this.aE = null;
                                                                                            this.aF = null;
                                                                                            this.aG = null;
                                                                                            this.aH = -1;
                                                                                            this.o = PearlWindMode.Wind;
                                                                                            return;
                                                                                        } else {
                                                                                            ** GOTO lbl322
                                                                                        }
                                                                                    }
                                                                                    break block182;
                                                                                }
                                                                                v39 = this;
                                                                            }
                                                                            v65 = v39.k;
                                                                        }
                                                                        try {
                                                                            v66 = var27_15;
lbl329:
                                                                            // 2 sources

                                                                            if (v66 != false) break block183;
                                                                        }
                                                                        catch (RuntimeException v70) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v70, (long)7183543894239032631L, (long)var3_3);
                                                                            }
                                                                            catch (RuntimeException v71) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v71, (long)7183543894239032631L, (long)var3_3);
                                                                                }
                                                                                catch (RuntimeException v72) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v72, (long)7183543894239032631L, (long)var3_3);
                                                                                    }
                                                                                    catch (RuntimeException v73) {
                                                                                        throw ZkmStringPool.a("r", (Object)v73, (long)7183543894239032631L, (long)var3_3);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (v65 != 0) break block184;
                                                                            v65 = this.ad;
                                                                            v74 = var27_15;
                                                                            if (var3_3 <= 0L) ** GOTO lbl352
                                                                            if (v74 != false) break block185;
                                                                        }
                                                                        if (v65 == 0) break block186;
                                                                        v65 = this.p - this.aq;
                                                                    }
                                                                    try {
                                                                        v74 = var27_15;
lbl352:
                                                                        // 2 sources

                                                                        if (var3_3 > 0L) {
                                                                            if (v74 != false) break block183;
                                                                        }
                                                                        ** GOTO lbl370
                                                                    }
                                                                    catch (RuntimeException v75) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v75, (long)7183543894239032631L, (long)var3_3);
                                                                        }
                                                                        catch (RuntimeException v76) {
                                                                            throw ZkmStringPool.a("r", (Object)v76, (long)7183543894239032631L, (long)var3_3);
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v65 < 3) break block186;
                                                                    }
                                                                }
                                                                v77 = new Object[1];
                                                                v77[0] = var19_11;
                                                                v65 = (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)v77, (long)6995594762488430188L, (long)var3_3);
                                                            }
                                                            try {
                                                                v74 = var27_15;
lbl370:
                                                                // 2 sources

                                                                if (v74 != false) break block187;
                                                                if (v65 != 0) break block186;
                                                            }
                                                            catch (RuntimeException v78) {
                                                                throw ZkmStringPool.a("r", (Object)v78, (long)7183543894239032631L, (long)var3_3);
                                                            }
                                                            v65 = 1;
                                                            break block187;
                                                        }
                                                        v65 = 0;
                                                    }
                                                    var29_17 = v65;
                                                    try {
                                                        v79 = var29_17;
                                                        v80 = var27_15;
                                                        if (var3_3 >= 0L) {
                                                            if (v80 != false) break block188;
                                                        }
                                                        ** GOTO lbl399
                                                    }
                                                    catch (RuntimeException v81) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v81, (long)7183543894239032631L, (long)var3_3);
                                                        }
                                                        catch (RuntimeException v82) {
                                                            throw ZkmStringPool.a("r", (Object)v82, (long)7183543894239032631L, (long)var3_3);
                                                        }
                                                    }
                                                    {
                                                        if (v79 == 0) break block189;
                                                    }
                                                    v79 = this.aH;
                                                }
                                                try {
                                                    if (var3_3 < 0L) break block190;
                                                    v80 = var27_15;
lbl399:
                                                    // 2 sources

                                                    if (v80 != false) break block190;
                                                }
                                                catch (RuntimeException v83) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v83, (long)7183543894239032631L, (long)var3_3);
                                                    }
                                                    catch (RuntimeException v84) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v84, (long)7183543894239032631L, (long)var3_3);
                                                        }
                                                        catch (RuntimeException v85) {
                                                            throw ZkmStringPool.a("r", (Object)v85, (long)7183543894239032631L, (long)var3_3);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (v79 >= 0) break block189;
                                                    v86 = this;
                                                    if (var27_15 != false) break block191;
                                                }
                                                v79 = v86.at;
                                            }
                                            try {
                                                if (v79 < 0) break block192;
                                            }
                                            catch (RuntimeException v87) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v87, (long)7183543894239032631L, (long)var3_3);
                                                }
                                                catch (RuntimeException v88) {
                                                    throw ZkmStringPool.a("r", (Object)v88, (long)7183543894239032631L, (long)var3_3);
                                                }
                                            }
                                            {
                                                v89 = new Object[2];
                                                v90 = new Object[2];
                                                v90[1] = var21_12;
                                                v90[0] = ModeComponent1.l.player.position();
                                                v89[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v90, (long)7072812216171411393L, (long)var3_3);
                                                v89[1] = ModeComponent1.l.player.position().distanceTo(this.ax);
                                                v91 = new Object[3];
                                                v91[2] = v89;
                                                v91[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                v91[0] = var13_8;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v91, (long)6936805337864209072L, (long)var3_3);
                                                v92 = this;
                                                v93 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                                v94 = new Object[]{};
                                                v95 = v94;
                                                v96 = v94;
                                                v97 = 0;
                                                v98 = this.ad;
                                                if (var3_3 < 0L) break block193;
                                                if (v98 == 0) break block194;
                                            }
                                            v99 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                            break block203;
                                        }
                                        v98 = 23548;
                                    }
                                    v99 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                }
                                try {
                                    v95[v97] = v99;
                                    v96[1] = this.ac;
                                    v100 = v96;
                                    v101 = v96;
                                    v102 = 2;
                                    v103 = this.aA;
                                    if (var3_3 <= 0L) break block195;
                                    if (v103 < 0) break block196;
                                    v104 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                                    break block197;
                                }
                                catch (RuntimeException v105) {
                                    throw ZkmStringPool.a("r", (Object)v105, (long)7183543894239032631L, (long)var3_3);
                                }
                            }
                            v103 = 29569;
                        }
                        v104 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.v>";
                    }
                    v100[v102] = v104;
                    v101[3] = this.aB;
                    v101[4] = this.aj;
                    v101[5] = this.aC;
                    v106 = new Object[3];
                    v106[2] = v101;
                    v106[1] = v93;
                    v106[0] = var13_8;
                    ZkmStringPool.a("\u00fd", (Object)v92, (Object)v106, (long)6936805337864209072L, (long)var3_3);
                }
                v86 = this;
            }
            v107 = new Object[1];
            v107[0] = var9_6;
            ZkmStringPool.a("\u00fd", (Object)v86, (Object)v107, (long)6982370083661156750L, (long)var3_3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        Object object;
        Object[] objectArray2;
        String string;
        ModeComponent1 modeComponent1;
        long l;
        long l2;
        block61: {
            long l3;
            long l4;
            Object[] objectArray3;
            ModeComponent1 modeComponent12;
            block54: {
                long l5;
                block55: {
                    block56: {
                        Object object2;
                        Object[] objectArray4;
                        CallSite callSite;
                        long l6;
                        long l7;
                        int n;
                        block53: {
                            Vec3 vec3;
                            block52: {
                                Object object3;
                                Object[] objectArray5;
                                block60: {
                                    Vec3 vec32;
                                    block50: {
                                        block51: {
                                            Object object4;
                                            Object[] objectArray6;
                                            block59: {
                                                Object object5;
                                                block47: {
                                                    Entity entity;
                                                    block48: {
                                                        Entity entity2;
                                                        block49: {
                                                            int n2;
                                                            Object[] objectArray7;
                                                            block44: {
                                                                Entity entity3;
                                                                block46: {
                                                                    block45: {
                                                                        block58: {
                                                                            Entity entity4;
                                                                            block42: {
                                                                                block43: {
                                                                                    Vec3 vec33;
                                                                                    block57: {
                                                                                        block41: {
                                                                                            block40: {
                                                                                                Entity entity5;
                                                                                                Entity entity6;
                                                                                                Object object6;
                                                                                                block39: {
                                                                                                    l2 = (Long)objectArray[0];
                                                                                                    n = (Integer)objectArray[1];
                                                                                                    long l8 = l2 = bb ^ l2;
                                                                                                    l7 = l8 ^ 0x22E515BBCC9L;
                                                                                                    l6 = l8 ^ 0x5205B817AFB8L;
                                                                                                    l = l8 ^ 0x227B118DDC5BL;
                                                                                                    l5 = l8 ^ 0x571EDAD2B99EL;
                                                                                                    callSite = ZkmStringPool.a("r", (long)4941359687046358951L, (long)l2);
                                                                                                    try {
                                                                                                        object6 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5044674327583246941L, (long)l2);
                                                                                                        if (callSite == false) break block39;
                                                                                                        if (object6 == false) {
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    catch (RuntimeException runtimeException) {
                                                                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                                                    }
                                                                                                    object6 = this.ab;
                                                                                                }
                                                                                                try {
                                                                                                    entity6 = object6 == -1 ? null : ModeComponent1.l.level.getEntity(this.ab);
                                                                                                }
                                                                                                catch (RuntimeException runtimeException) {
                                                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                                                }
                                                                                                entity3 = entity6;
                                                                                                try {
                                                                                                    entity5 = this.aA == -1 ? null : ModeComponent1.l.level.getEntity(this.aA);
                                                                                                }
                                                                                                catch (RuntimeException runtimeException) {
                                                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                                                }
                                                                                                entity2 = entity5;
                                                                                                try {
                                                                                                    if (this.aa == null) break block40;
                                                                                                }
                                                                                                catch (RuntimeException runtimeException) {
                                                                                                    try {
                                                                                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                                                    }
                                                                                                    catch (RuntimeException runtimeException2) {
                                                                                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4981355951281607591L, (long)l2);
                                                                                                    }
                                                                                                }
                                                                                                {
                                                                                                    if (n < this.aa.size()) break block41;
                                                                                                }
                                                                                            }
                                                                                            vec33 = null;
                                                                                            break block57;
                                                                                        }
                                                                                        vec33 = (Vec3)this.aa.get(n);
                                                                                    }
                                                                                    vec3 = vec33;
                                                                                    try {
                                                                                        modeComponent1 = this;
                                                                                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                                                                        Object[] objectArray8 = new Object[]{};
                                                                                        objectArray8[0] = this.p;
                                                                                        objectArray8[1] = n;
                                                                                        objectArray7 = objectArray8;
                                                                                        objectArray6 = objectArray8;
                                                                                        n2 = 2;
                                                                                        entity4 = entity3;
                                                                                        if (callSite == false) break block42;
                                                                                    }
                                                                                    catch (RuntimeException runtimeException) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                                        }
                                                                                        catch (RuntimeException runtimeException3) {
                                                                                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4981355951281607591L, (long)l2);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (entity4 != null) break block43;
                                                                                    }
                                                                                    object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                                                                    break block58;
                                                                                }
                                                                                entity4 = entity3;
                                                                            }
                                                                            Object[] objectArray9 = new Object[2];
                                                                            objectArray9[1] = entity4.position();
                                                                            objectArray9[0] = l6;
                                                                            object5 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>" + (String)((Object)ZkmStringPool.a("r", (Object)objectArray9, (long)4996730997977891805L, (long)l2));
                                                                        }
                                                                        try {
                                                                            if (l2 < 0L) break block44;
                                                                            objectArray7[n2] = object5;
                                                                            objectArray7 = objectArray6;
                                                                            objectArray6 = objectArray6;
                                                                            n2 = 3;
                                                                            if (entity3 == null) break block45;
                                                                        }
                                                                        catch (RuntimeException runtimeException) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                            }
                                                                            catch (RuntimeException runtimeException4) {
                                                                                throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4981355951281607591L, (long)l2);
                                                                            }
                                                                        }
                                                                        {
                                                                            if (vec3 != null) break block46;
                                                                        }
                                                                    }
                                                                    object5 = "";
                                                                    break block44;
                                                                }
                                                                object5 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>", entity3.position().distanceTo(vec3));
                                                            }
                                                            try {
                                                                if (l2 < 0L) break block47;
                                                                objectArray7[n2] = object5;
                                                                objectArray7 = objectArray6;
                                                                objectArray6 = objectArray6;
                                                                n2 = 4;
                                                                entity = entity2;
                                                                if (callSite == false) break block48;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                                }
                                                                catch (RuntimeException runtimeException5) {
                                                                    throw ZkmStringPool.a("r", (Object)runtimeException5, (long)4981355951281607591L, (long)l2);
                                                                }
                                                            }
                                                            {
                                                                if (entity != null) break block49;
                                                            }
                                                            object4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                                            break block59;
                                                        }
                                                        entity = entity2;
                                                    }
                                                    Object[] objectArray10 = new Object[2];
                                                    objectArray10[1] = entity.position();
                                                    objectArray10[0] = l6;
                                                    object5 = ZkmStringPool.a("r", (Object)objectArray10, (long)4996730997977891805L, (long)l2);
                                                }
                                                object4 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>" + (String)object5;
                                            }
                                            try {
                                                objectArray7[n2] = object4;
                                                Object[] objectArray11 = objectArray6;
                                                objectArray5 = objectArray6;
                                                int n3 = 5;
                                                vec32 = vec3;
                                                if (callSite == false) break block50;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                                }
                                                catch (RuntimeException runtimeException6) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException6, (long)4981355951281607591L, (long)l2);
                                                }
                                            }
                                            {
                                                if (vec32 != null) break block51;
                                            }
                                            object3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.w>";
                                            break block60;
                                        }
                                        vec32 = vec3;
                                    }
                                    Object[] objectArray12 = new Object[2];
                                    objectArray12[1] = vec32;
                                    objectArray12[0] = l6;
                                    object3 = ZkmStringPool.a("r", (Object)objectArray12, (long)4996730997977891805L, (long)l2);
                                }
                                try {
                                    objectArray11[n3] = object3;
                                    Object[] objectArray13 = objectArray5;
                                    objectArray4 = objectArray5;
                                    int n4 = 0;
                                    if (vec3 != null) break block52;
                                    object2 = Double.NaN;
                                    break block53;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                                }
                            }
                            Object[] objectArray14 = new Object[2];
                            objectArray14[1] = l5;
                            objectArray14[0] = vec3;
                            object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)4951684667273154897L, (long)l2);
                        }
                        try {
                            objectArray13[n4] = object2;
                            Object[] objectArray15 = new Object[2];
                            objectArray15[1] = l7;
                            objectArray15[0] = n;
                            objectArray4[0] = (boolean)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)5086712382324474571L, (long)l2);
                            Object[] objectArray16 = new Object[2];
                            objectArray16[1] = ModeComponent1.l.player.position();
                            objectArray16[0] = l6;
                            objectArray4[0] = ZkmStringPool.a("r", (Object)objectArray16, (long)4996730997977891805L, (long)l2);
                            Object[] objectArray17 = objectArray4;
                            objectArray2 = objectArray4;
                            int n5 = 0;
                            modeComponent12 = this;
                            Object[] objectArray18 = new Object[2];
                            objectArray18[1] = l5;
                            objectArray3 = objectArray18;
                            objectArray18[0] = ModeComponent1.l.player.position();
                            l4 = 4951684667273154897L;
                            l3 = l2;
                            if (l2 < 0L) break block54;
                            objectArray17[n5] = (double)ZkmStringPool.a("\u00fd", (Object)modeComponent12, (Object)objectArray3, (long)l4, (long)l3);
                            objectArray2[0] = this.ay;
                            objectArray17 = objectArray2;
                            objectArray2 = objectArray2;
                            n5 = 0;
                            modeComponent12 = this;
                            if (callSite == false) break block55;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4981355951281607591L, (long)l2);
                            }
                            catch (RuntimeException runtimeException7) {
                                throw ZkmStringPool.a("r", (Object)runtimeException7, (long)4981355951281607591L, (long)l2);
                            }
                        }
                        {
                            if (modeComponent12.ax != null) break block56;
                        }
                        object = Double.NaN;
                        break block61;
                    }
                    modeComponent12 = this;
                }
                Object[] objectArray19 = new Object[2];
                objectArray19[1] = l5;
                objectArray3 = objectArray19;
                objectArray19[0] = this.ax;
                l4 = 4951684667273154897L;
                l3 = l2;
            }
            object = ZkmStringPool.a("\u00fd", (Object)modeComponent12, (Object)objectArray3, (long)l4, (long)l3);
        }
        objectArray17[n5] = (double)object;
        Object[] objectArray20 = new Object[3];
        objectArray20[2] = objectArray2;
        objectArray20[1] = string;
        objectArray20[0] = l;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray20, (long)5103770760792384544L, (long)l2);
    }

    private int b(Object[] objectArray) {
        return this.p - this.R;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private LongState22 a(Object[] objectArray) {
        ModeComponent1 modeComponent1;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4221140519453661601L, (long)l);
                try {
                    modeComponent1 = this;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-4262349579375439265L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-4262349579375439265L, (long)l);
                    }
                }
                if (!modeComponent1.ak) break block6;
                return null;
            }
            modeComponent1 = this;
        }
        LongState22 longState22 = modeComponent1.Z;
        return longState22;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        CallSite callSite;
        Object[] objectArray2;
        String string;
        ModeComponent1 modeComponent1;
        ModeComponent1 modeComponent12;
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x2ADD384FCBAAL;
        long l4 = l2 ^ 0xB77CFB8C547L;
        long l5 = l2 ^ 0x7E1204E7A082L;
        long l6 = l2 ^ 0x4BDF6D198A83L;
        CallSite callSite2 = ZkmStringPool.a("r", (long)6741630775220797115L, (long)l);
        try {
            modeComponent12 = this;
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6646606977673595579L, (long)l);
            }
            catch (RuntimeException runtimeException2) {
                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6646606977673595579L, (long)l);
            }
        }
        {
            if (!modeComponent12.ak) return;
        }
        try {
            if (this.aF == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6646606977673595579L, (long)l);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[7];
        objectArray4[6] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6827709593174860563L, (long)l);
        objectArray4[5] = this.aD;
        objectArray4[4] = this.aG;
        objectArray4[3] = this.au;
        objectArray4[2] = this.X;
        objectArray4[1] = l3;
        objectArray4[0] = this.W;
        CallSite callSite3 = ZkmStringPool.a("r", (Object)objectArray4, (long)6683710228809390393L, (long)l);
        try {
            modeComponent1 = this;
            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
            Object[] objectArray5 = new Object[1];
            Object[] objectArray6 = objectArray5;
            objectArray2 = objectArray5;
            int n = 0;
            callSite = callSite3;
        }
        catch (RuntimeException runtimeException) {
            try {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6646606977673595579L, (long)l);
            }
            catch (RuntimeException runtimeException3) {
                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)6646606977673595579L, (long)l);
            }
        }
        {
            objectArray6[n] = callSite == null ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>" + (int)ZkmStringPool.a("\u00fd", (Object)callSite3, (long)6705351837336759471L, (long)l);
        }
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = objectArray2;
        objectArray7[1] = string;
        objectArray7[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray7, (long)6901790049423801660L, (long)l);
        int n = -1;
        while (n <= 1) {
            block20: {
                String string2;
                Object[] objectArray8;
                String string3;
                ModeComponent1 modeComponent13;
                block22: {
                    CallSite callSite4;
                    block21: {
                        int n2;
                        block19: {
                            n2 = this.aD + n;
                            try {
                                if (n2 >= 0) break block19;
                                break block20;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)6646606977673595579L, (long)l);
                            }
                        }
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l6;
                        Object[] objectArray10 = new Object[7];
                        objectArray10[6] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)6827709593174860563L, (long)l);
                        objectArray10[5] = n2;
                        objectArray10[4] = this.aF;
                        objectArray10[3] = this.aE;
                        objectArray10[2] = this.X;
                        objectArray10[1] = l3;
                        objectArray10[0] = this.W;
                        callSite4 = ZkmStringPool.a("r", (Object)objectArray10, (long)6683710228809390393L, (long)l);
                        try {
                            modeComponent13 = this;
                            string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
                            Object[] objectArray11 = new Object[3];
                            objectArray11[0] = n2;
                            Object[] objectArray12 = objectArray11;
                            objectArray8 = objectArray11;
                            int n3 = 1;
                            int n4 = n;
                            if (l >= 0L) {
                                objectArray12[n3] = n4;
                                objectArray12 = objectArray8;
                                objectArray8 = objectArray8;
                                n3 = 2;
                                if (callSite4 != null) break block21;
                                n4 = 24304;
                            }
                            string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>";
                            break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6646606977673595579L, (long)l);
                        }
                    }
                    Object[] objectArray13 = new Object[2];
                    objectArray13[0] = (int)ZkmStringPool.a("\u00fd", (Object)callSite4, (long)6705351837336759471L, (long)l);
                    Object[] objectArray14 = new Object[2];
                    objectArray14[1] = l5;
                    objectArray14[0] = ZkmStringPool.a("\u00fd", (Object)callSite4, (long)6883142043813503952L, (long)l);
                    objectArray13[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)6749703921945905229L, (long)l);
                    string2 = String.format(Locale.ROOT, "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.x>", objectArray13);
                }
                objectArray12[n3] = string2;
                Object[] objectArray15 = new Object[3];
                objectArray15[2] = objectArray8;
                objectArray15[1] = string3;
                objectArray15[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)modeComponent13, (Object)objectArray15, (long)6901790049423801660L, (long)l);
            }
            ++n;
        }
    }

    private VectorHelper11 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        Vec3 vec32 = (Vec3)objectArray[2];
        Vec3 vec33 = (Vec3)objectArray[3];
        LongState22 longState22 = (LongState22)objectArray[4];
        int n = (Integer)objectArray[5];
        Vec3 vec34 = (Vec3)objectArray[6];
        Vec3 vec35 = (Vec3)objectArray[7];
        int n2 = (Integer)objectArray[8];
        double d = (Double)objectArray[9];
        long l2 = (l = bb ^ l) ^ 0x64AE16884CCFL;
        Object[] objectArray2 = new Object[11];
        objectArray2[10] = d;
        objectArray2[9] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1288413812856100178L, (long)l);
        objectArray2[8] = n2;
        objectArray2[7] = vec35;
        objectArray2[6] = l2;
        objectArray2[5] = vec34;
        objectArray2[4] = n;
        objectArray2[3] = longState22;
        objectArray2[2] = vec33;
        objectArray2[1] = vec32;
        objectArray2[0] = vec3;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1255467232956159947L, (long)l);
    }

    private VectorHelper11 b(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        Vec3 vec32 = (Vec3)objectArray[1];
        Vec3 vec33 = (Vec3)objectArray[2];
        LongState22 longState22 = (LongState22)objectArray[3];
        int n = (Integer)objectArray[4];
        Vec3 vec34 = (Vec3)objectArray[5];
        long l = (Long)objectArray[6];
        Vec3 vec35 = (Vec3)objectArray[7];
        int n2 = (Integer)objectArray[8];
        double d = (Double)objectArray[9];
        double d2 = (Double)objectArray[10];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x74712684146L;
        long l4 = l2 ^ 0x4CCC93DA3A8L;
        long l5 = l2 ^ 0x2525C99C7E91L;
        long l6 = l2 ^ 0x648C63451032L;
        long l7 = l2 ^ 0x2C6272816EB8L;
        long l8 = l2 ^ 0x5CBD7E4D89C9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec34;
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d2;
        objectArray4[1] = vec34;
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l3;
        objectArray5[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)6853412901871972956L, (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l8;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l7;
        return new VectorHelper11(vec3, vec32, vec33, longState22, n, vec34, vec35, (Vec3)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6795658422440656031L, (long)l), (LongState22)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)6901820670194667254L, (long)l)), Math.max((int)ZkmStringPool.a("r", (Object)objectArray5, (long)6859309296675749188L, (long)l), n + 40), d, d2, 4.0, 64, n2, ClientComponent11.b(objectArray6), (LongState22)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6660427169651671736L, (long)l)), (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)6902292381362410140L, (long)l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] var1_1) {
        block29: {
            block30: {
                var4_2 = (Integer)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3 = ModeComponent1.bb ^ var2_3;
                var5_4 = v0 ^ 31677454615640L;
                var7_5 = v0 ^ 134509025155057L;
                var9_6 = v0 ^ 67235495270753L;
                var11_7 = v0 ^ 126194525368261L;
                var13_8 = ZkmStringPool.a("r", (long)-301816893732506719L, (long)var2_3);
                try {
                    v1 = this;
                    if (var13_8 != false) break block29;
                }
                catch (RuntimeException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-532256546027360741L, (long)var2_3);
                    }
                    catch (RuntimeException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-532256546027360741L, (long)var2_3);
                    }
                }
                {
                    if (v1.aa != null) break block30;
                    return true;
                }
            }
            v1 = this;
        }
        v4 = new Object[2];
        v4[1] = ModeComponent1.l.player.getEyePosition();
        v4[0] = var9_6;
        var14_9 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)-450606978148541585L, (long)var2_3);
        v5 = new Object[1];
        v5[0] = var5_4;
        v6 = new Object[2];
        v6[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-560652701240301306L, (long)var2_3);
        v6[0] = var7_5;
        var15_10 = ZkmStringPool.a("r", (Object)v6, (long)-379892211456916254L, (long)var2_3);
        var16_11 = Math.max(1, var4_2);
        do {
            block31: {
                block32: {
                    block33: {
                        if (var16_11 >= this.aa.size()) return false;
                        var17_12 = ((Vec3)this.aa.get(var16_11 - 1)).subtract((Vec3)var14_9);
                        var18_13 = ((Vec3)this.aa.get(var16_11)).subtract((Vec3)var14_9);
                        var19_14 = var17_12.dot((Vec3)var15_10);
                        var21_15 = var18_13.dot((Vec3)var15_10);
                        try {
                            v7 = var13_8;
                            if (var2_3 > 0L) {
                                if (v7 != false) break block31;
                            }
                            ** GOTO lbl69
                        }
                        catch (RuntimeException v8) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v8, (long)-532256546027360741L, (long)var2_3);
                            }
                            catch (RuntimeException v9) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v9, (long)-532256546027360741L, (long)var2_3);
                                }
                                catch (RuntimeException v10) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v10, (long)-532256546027360741L, (long)var2_3);
                                    }
                                    catch (RuntimeException v11) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v11, (long)-532256546027360741L, (long)var2_3);
                                        }
                                        catch (RuntimeException v12) {
                                            throw ZkmStringPool.a("r", (Object)v12, (long)-532256546027360741L, (long)var2_3);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            cfr_temp_0 = Math.max(var19_14, var21_15) - ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-312018657972814056L, (long)var2_3);
                            v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
lbl69:
                            // 2 sources

                            if (var13_8 != false) return (boolean)v7;
                            if (v7 < 0) break block32;
                        }
                        v13 = Math.min(var19_14, var21_15);
                        if (var2_3 < 0L) break block33;
                        v14 = new Object[1];
                        v14[0] = var11_7;
                        if (v13 > ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-529524303509864847L, (long)var2_3)) break block32;
                        v13 = Math.min(var17_12.subtract(var15_10.scale(var19_14)).length(), var18_13.subtract(var15_10.scale(var21_15)).length());
                    }
                    var23_16 = v13;
                    try {
                        v15 = var13_8;
                        if (var2_3 < 0L) continue;
                        if (v15 != false) break block31;
                    }
                    catch (RuntimeException v16) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v16, (long)-532256546027360741L, (long)var2_3);
                        }
                        catch (RuntimeException v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-532256546027360741L, (long)var2_3);
                        }
                    }
                    {
                        if (!(var23_16 <= 4.75)) break block32;
                        return true;
                    }
                }
                ++var16_11;
            }
            v15 = var13_8;
        } while (v15 == false);
        return false;
    }

    private double d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        double d = (Double)objectArray[2];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x3DCB5061B2EFL;
        long l4 = l2 ^ 0x5B51F9A66146L;
        long l5 = l2 ^ 0x1C2250C06FD6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = vec3;
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5660752407579778993L, (long)l);
        objectArray4[0] = l4;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5694870255368367576L, (long)l).add(ZkmStringPool.a("r", (Object)objectArray4, (long)5480171629292286549L, (long)l).scale(d)).distanceTo(vec3);
    }

    private int c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x7FB9424CC9E0L;
        long l4 = l2 ^ 0x1C7233619894L;
        long l5 = l2 ^ 0x123811AC4093L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2886630827399278297L, (long)l);
        objectArray3[1] = ModeComponent1.l.player.getEyePosition();
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l3;
        objectArray4[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-2901920940972770566L, (long)l);
        return (int)ZkmStringPool.a("r", (Object)objectArray4, (long)-2911768986280462878L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private LongState22 b(Object[] objectArray) {
        LongState22 longState22;
        block6: {
            ModeComponent1 modeComponent1;
            block5: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-287629401244246218L, (long)l);
                try {
                    modeComponent1 = this;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-166551576232678602L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-166551576232678602L, (long)l);
                    }
                }
                {
                    if (ZkmStringPool.a("\u00fd", (Object)modeComponent1.a, (Object)new Object[0], (long)-239310960572318251L, (long)l) != CrosshairElevatorMode.Crosshair) break block6;
                }
                modeComponent1 = this;
            }
            longState22 = modeComponent1.r;
            return longState22;
        }
        longState22 = b;
        return longState22;
    }

    /*
     * Exception decompiling
     */
    private Vec3 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
    private boolean i(Object[] objectArray) {
        Vec3 vec3;
        CallSite callSite;
        long l;
        long l2;
        Vec3 vec32;
        block7: {
            vec32 = (Vec3)objectArray[0];
            l2 = (Long)objectArray[1];
            l = (l2 = bb ^ l2) ^ 0x40A4FA18A28DL;
            callSite = ZkmStringPool.a("r", (long)-9213302018481076147L, (long)l2);
            try {
                vec3 = this.V;
                if (callSite != false) break block7;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8975261743483791881L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8975261743483791881L, (long)l2);
                }
            }
            {
                if (vec3 == null) return 0 != 0;
            }
            vec3 = this.V;
        }
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = vec32;
            objectArray2[0] = l;
            double d = vec3.distanceToSqr((Vec3)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9055785755523964797L, (long)l2)) - 0.0025000000000000005;
            int n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            if (callSite != false) return n != 0;
            if (n <= 0) return 0 != 0;
            return 1 != 0;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8975261743483791881L, (long)l2);
        }
    }

    private double e(Object[] objectArray) {
        return 0.25;
    }

    private double f(Object[] objectArray) {
        Object object;
        block3: {
            long l;
            long l2;
            block2: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = bb ^ l2;
                long l4 = l3 ^ 0x258A0B4D4BD4L;
                l = l3 ^ 0x314EF85EA524L;
                try {
                    if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7552354083876645304L, (long)l2) != CrosshairElevatorMode.Crosshair) break block2;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    object = Math.min(64.0, (double)(ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray2, (long)-7501319672750571531L, (long)l2) + 16.0));
                    break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7625398789294276437L, (long)l2);
                }
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            object = ZkmStringPool.a("r", (Object)objectArray3, (long)-7687346872896307091L, (long)l2);
        }
        return (double)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double g(Object[] objectArray) {
        ClientAccessor16 clientAccessor16;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                l = (l2 = bb ^ l2) ^ 0x632E3844ED59L;
                CallSite callSite = ZkmStringPool.a("r", (long)3535899909789848102L, (long)l2);
                try {
                    clientAccessor16 = this.a;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3503908914907473446L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3503908914907473446L, (long)l2);
                    }
                }
                if (ZkmStringPool.a("\u00fd", (Object)clientAccessor16, (Object)new Object[0], (long)3584270870241505477L, (long)l2) != CrosshairElevatorMode.Elevator) break block6;
                return 0.0;
            }
            clientAccessor16 = this.a;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        Object object = ZkmStringPool.a("\u00fd", (Object)clientAccessor16, (Object)objectArray2, (long)3560292474314611064L, (long)l2);
        return object;
    }

    private static int d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return Math.min(0, Math.max(0, (int)Math.ceil(d) + 0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        CallSite callSite;
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x27B6F4660EB3L;
        int n = 1;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-7603420076733188785L, (long)l);
        do {
            block12: {
                block13: {
                    boolean bl;
                    if (n >= list.size()) return false;
                    BlockHitResult blockHitResult = ModeComponent1.l.level.clip(new ClipContext((Vec3)list.get(n - 1), (Vec3)list.get(n), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ModeComponent1.l.player));
                    try {
                        callSite = callSite2;
                        if (l <= 0L) continue;
                        if (callSite == false) break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7509381750846340785L, (long)l);
                        }
                        catch (RuntimeException runtimeException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7509381750846340785L, (long)l);
                            }
                            catch (RuntimeException runtimeException3) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-7509381750846340785L, (long)l);
                                }
                                catch (RuntimeException runtimeException4) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)-7509381750846340785L, (long)l);
                                }
                            }
                        }
                    }
                    {
                        if (blockHitResult.getType() != HitResult.Type.BLOCK) break block13;
                        bl = this.e.add(blockHitResult.getBlockPos().immutable());
                        if (callSite2 == false) return bl;
                    }
                    if (!bl) return true;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[]{blockHitResult.getBlockPos(), n};
                    objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.j>";
                    objectArray2[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7765268183616457016L, (long)l);
                    return true;
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite != false);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        block6: {
            ModeComponent1 modeComponent1;
            long l;
            long l2;
            long l3;
            block5: {
                l3 = (Long)objectArray[0];
                long l4 = l3 = bb ^ l3;
                long l5 = l4 ^ 0x7C37F56BB14AL;
                long l6 = l4 ^ 0x1AAD5CAC62E3L;
                long l7 = l4 ^ 0x5DDEF5CA6C73L;
                l2 = l4 ^ 0x1D2634CAD4F5L;
                long l8 = l4 ^ 0x123D7DDEDAD7L;
                long l9 = l4 ^ 0x5D8E966B9B31L;
                l = System.nanoTime();
                Vec3 vec3 = ModeComponent1.l.player.getEyePosition();
                CallSite callSite = ZkmStringPool.a("r", (long)5493550596442189577L, (long)l3);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = vec3;
                objectArray2[0] = l7;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l5;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5560337702591716372L, (long)l3);
                objectArray4[0] = l6;
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l8;
                Vec3 vec32 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5525212710404451965L, (long)l3).add(ZkmStringPool.a("r", (Object)objectArray4, (long)5739902542266626544L, (long)l3).scale((double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)5599276756048415587L, (long)l3)));
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l9;
                CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)5724906231446172321L, (long)l3);
                double d = Math.min(24.0, 0.03 * (double)callSite2 * (double)callSite2 / 8.0);
                try {
                    this.f = ZkmStringPool.a("r", (Object)ModeComponent1.l.level, (Object)new AABB(vec3, vec32).inflate(7.0, d + 3.0, 7.0), (long)5614470582630362012L, (long)l3);
                    this.g = vec3;
                    modeComponent1 = this;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5588803882683472649L, (long)l3);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5588803882683472649L, (long)l3);
                    }
                }
                {
                    if (modeComponent1.f == null) break block6;
                }
                modeComponent1 = this;
            }
            Object[] objectArray7 = new Object[]{};
            objectArray7[0] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5508277474883667766L, (long)l3);
            objectArray7[1] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5634480743495481928L, (long)l3);
            objectArray7[2] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5606189659990741320L, (long)l3);
            objectArray7[3] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5701989946675790091L, (long)l3);
            objectArray7[4] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5531948753119384788L, (long)l3);
            objectArray7[5] = (int)ZkmStringPool.a("\u00fd", (Object)this.f, (long)5669097426985767587L, (long)l3);
            objectArray7[0] = (double)(System.nanoTime() - l) / 1000000.0;
            objectArray7[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5567989212656655513L, (long)l3);
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = objectArray7;
            objectArray8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.y>";
            objectArray8[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray8, (long)5654835762806992014L, (long)l3);
        }
    }

    /*
     * Exception decompiling
     */
    private List a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 1[WHILELOOP]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] var1_1) {
        var6_2 = (Vec3)var1_1[0];
        var4_3 = (Vec3)var1_1[1];
        var2_4 = (Long)var1_1[2];
        var5_5 = (Integer)var1_1[3];
        var7_6 = (var2_4 = ModeComponent1.bb ^ var2_4) ^ 54846365561325L;
        var10_7 = ModeComponent1.l.level.entitiesForRendering().iterator();
        var9_8 = ZkmStringPool.a("r", (long)-6175572804345535963L, (long)var2_4);
        do {
            block15: {
                block14: {
                    if (var10_7.hasNext() == false) return false;
                    var11_9 = (Entity)var10_7.next();
                    try {
                        v0 = var11_9;
                        if (var9_8 != false) break block14;
                    }
                    catch (RuntimeException v1) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-6261897809161683041L, (long)var2_4);
                        }
                        catch (RuntimeException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-6261897809161683041L, (long)var2_4);
                        }
                    }
                    {
                        v3 = v0 instanceof WindCharge;
                    }
                    if (!v3) continue;
                    v0 = var11_9;
                }
                var12_10 = (WindCharge)v0;
                try {
                    v4 /* !! */  = var12_10.isAlive();
                    v5 = var9_8;
                    if (var2_4 >= 0L) {
                        if (v5 != false) break block15;
                    }
                    ** GOTO lbl52
                }
                catch (RuntimeException v6) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-6261897809161683041L, (long)var2_4);
                    }
                    catch (RuntimeException v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-6261897809161683041L, (long)var2_4);
                    }
                }
                {
                    if (!v4 /* !! */ ) continue;
                }
                v8 = new Object[6];
                v8[5] = var5_5;
                v8[4] = var7_6;
                v8[3] = var12_10.getDeltaMovement();
                v8[2] = var12_10.position();
                v8[1] = var4_3;
                v8[0] = var6_2;
                v4 /* !! */  = ZkmStringPool.a("r", (Object)v8, (long)-6158055091172321713L, (long)var2_4);
            }
            try {
                v5 = var9_8;
lbl52:
                // 2 sources

                if (v5 != false) return v4 /* !! */ ;
                if (!v4 /* !! */ ) continue;
                return true;
            }
            catch (RuntimeException v9) {
                throw ZkmStringPool.a("r", (Object)v9, (long)-6261897809161683041L, (long)var2_4);
            }
        } while (var9_8 == false);
        return false;
    }

    private double h(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x49FFF0E7010FL;
        long l4 = l2 ^ 0x2F655920D2A6L;
        long l5 = l2 ^ 0x6816F046DC36L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ModeComponent1.l.player.getEyePosition();
        objectArray2[0] = l5;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-222846372264681928L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-184792281101079471L, (long)l);
        objectArray4[0] = l4;
        return vec3.subtract((Vec3)callSite).dot((Vec3)ZkmStringPool.a("r", (Object)objectArray4, (long)-5331276724354635L, (long)l));
    }

    private LongState22 c(Object[] objectArray) {
        return new LongState22(ModeComponent1.l.player.getYRot(), ModeComponent1.l.player.getXRot());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void z(Object[] var1_1) {
        block28: {
            block29: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = ModeComponent1.bb ^ var2_2;
                var4_3 = v0 ^ 57138769162670L;
                var6_4 = v0 ^ 22016726400771L;
                var8_5 = v0 ^ 88696789309569L;
                var10_6 = v0 ^ 112223767625996L;
                v1 = ZkmStringPool.a("r", (long)6566754631544410959L, (long)var2_2);
                v2 = new Object[1];
                v2[0] = var4_3;
                ZkmStringPool.a("\u00fd", (Object)this.d, (Object)v2, (long)6479209427449941382L, (long)var2_2);
                var12_7 = v1;
                try {
                    this.k = true;
                    v3 = new Object[2];
                    v3[1] = null;
                    v3[0] = var8_5;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)6789257934192904389L, (long)var2_2);
                    v4 = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6449333958999019676L, (long)var2_2);
                }
                catch (RuntimeException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)6373575147721199349L, (long)var2_2);
                    }
                    catch (RuntimeException v6) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v6, (long)6373575147721199349L, (long)var2_2);
                        }
                        catch (RuntimeException v7) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v7, (long)6373575147721199349L, (long)var2_2);
                            }
                            catch (RuntimeException v8) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v8, (long)6373575147721199349L, (long)var2_2);
                                }
                                catch (RuntimeException v9) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)6373575147721199349L, (long)var2_2);
                                    }
                                    catch (RuntimeException v10) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v10, (long)6373575147721199349L, (long)var2_2);
                                        }
                                        catch (RuntimeException v11) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v11, (long)6373575147721199349L, (long)var2_2);
                                            }
                                            catch (RuntimeException v12) {
                                                throw ZkmStringPool.a("r", (Object)v12, (long)6373575147721199349L, (long)var2_2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (v4 == false) ** GOTO lbl-1000
                    if (this.q < 0) ** GOTO lbl-1000
                }
                v13 /* !! */  = this.q;
                if (var2_2 < 0L) break block29;
                if (v13 /* !! */  > 0) ** GOTO lbl-1000
                this.o = PearlWindMode.Watch;
                this.aH = (int)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6464917660331225244L, (long)var2_2);
                return;
lbl-1000:
                // 3 sources

                {
                    v14 = this;
                }
                v15 = new Object[1];
                v15[0] = var10_6;
                v13 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)v14.a, (Object)v15, (long)6545761708627035566L, (long)var2_2);
            }
            try {
                if (var2_2 >= 0L) {
                    if (v13 /* !! */  == 0) break block28;
                }
                ** GOTO lbl73
            }
            catch (RuntimeException v16) {
                try {
                    throw ZkmStringPool.a("r", (Object)v16, (long)6373575147721199349L, (long)var2_2);
                }
                catch (RuntimeException v17) {
                    throw ZkmStringPool.a("r", (Object)v17, (long)6373575147721199349L, (long)var2_2);
                }
            }
            {
                this.o = PearlWindMode.Watch;
                v13 /* !! */  = (int)var12_7;
lbl73:
                // 2 sources

                if (v13 /* !! */  == 0) return;
            }
        }
        v18 = new Object[1];
        v18[0] = var6_4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)6567430576768625228L, (long)var2_2);
    }

    private String d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x53854A5FFDB7L;
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            if (d > ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7698025272995425283L, (long)l)) {
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.d>";
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)7705423930901478505L, (long)l);
        }
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.d>";
    }

    private void A(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = l = bb ^ l;
        long l3 = l2 ^ 0x771ADCB23570L;
        long l4 = l2 ^ 0x3D82DF77300FL;
        long l5 = l2 ^ 0x20E655E3F50CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7795920940669763860L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = new Object[]{string};
        objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.A>";
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8035335335042878839L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)8001073823318253693L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String e(Object[] objectArray) {
        int n;
        long l;
        block11: {
            block12: {
                String string;
                String string2;
                l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5330539562943316375L, (long)l);
                try {
                    n = ModeComponent1.l.player.isUsingItem();
                    if (callSite != false) break block11;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5380483390171651117L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5380483390171651117L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5380483390171651117L, (long)l);
                        }
                    }
                }
                {
                    if (n == 0) break block12;
                    string2 = String.valueOf(ModeComponent1.l.player.getUseItem().getItem());
                    string = ModeComponent1.l.player.getUsedItemHand() == InteractionHand.MAIN_HAND ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
                }
                int n2 = ModeComponent1.l.player.getTicksUsingItem();
                String string3 = string;
                String string4 = string2;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>" + n2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
            }
            n = ModeComponent1.l.gameMode.isDestroying();
        }
        try {
            if (l <= 0L) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
            if (n == 0) return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.e>";
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5380483390171651117L, (long)l);
        }
    }

    private void B(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x123D589059D6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6888344965184621755L, (long)l), (long)6896840236092394966L, (long)l)), string, GuiIcon.WARNING, YellowRedMode.Yellow);
        ClientComponent145.a(objectArray2);
    }

    private void C(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = bb ^ l) ^ 0x7ADB5FC3D433L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = null;
        objectArray2[0] = string;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2929934858549300274L, (long)l);
    }

    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = (String)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = bb ^ l) ^ 0x4DE7C0FFB5FCL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = string2;
        objectArray2[2] = (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$note$0(java.lang.String ), ()Ljava/lang/String;)((String)string);
        objectArray2[1] = string;
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)67781502354173586L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void E(Object[] var1_1) {
        block18: {
            block19: {
                var3_2 = (Long)var1_1[0];
                var2_3 = (String)var1_1[1];
                var6_4 = (Supplier)var1_1[2];
                var5_5 = (String)var1_1[3];
                var7_6 = (var3_2 = ModeComponent1.bb ^ var3_2) ^ 74381400616623L;
                this.u = var5_5;
                var9_7 = ZkmStringPool.a("r", (long)-5303167055226301101L, (long)var3_2);
                try {
                    v0 /* !! */  = var2_3.equals(this.t);
                    if (var9_7 == false) break block18;
                }
                catch (RuntimeException v1) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v1, (long)-5200191898289905325L, (long)var3_2);
                    }
                    catch (RuntimeException v2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-5200191898289905325L, (long)var3_2);
                        }
                        catch (RuntimeException v3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-5200191898289905325L, (long)var3_2);
                            }
                            catch (RuntimeException v4) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v4, (long)-5200191898289905325L, (long)var3_2);
                                }
                                catch (RuntimeException v5) {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)-5200191898289905325L, (long)var3_2);
                                }
                            }
                        }
                    }
                }
                {
                    if (!v0 /* !! */ ) break block19;
                    ++this.v;
                    ** if (this.v % 0 != 0 || ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-5407088879534982999L, (long)var3_2) == false) goto lbl37
                }
lbl-1000:
                // 1 sources

                {
                    v6 = new Object[3];
                    v6[2] = new Object[]{var6_4.get(), this.v};
                    v6[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.E>";
                    v6[0] = var7_6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-5467266962474805548L, (long)var3_2);
                }
lbl37:
                // 2 sources

                return;
            }
            try {
                this.t = var2_3;
                this.v = 1;
                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-5407088879534982999L, (long)var3_2);
            }
            catch (RuntimeException v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)-5200191898289905325L, (long)var3_2);
            }
        }
        if (v0 /* !! */ ) {
            v8 = new Object[3];
            v8[2] = new Object[]{var6_4.get()};
            v8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.E>";
            v8[0] = var7_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-5467266962474805548L, (long)var3_2);
        }
    }

    private double i(Object[] objectArray) {
        return (double)(System.nanoTime() - this.C) / 1000000.0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void F(Object[] objectArray) {
        CallSite callSite;
        String string;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        block25: {
            block26: {
                Object object;
                Object[] objectArray2;
                String string2;
                ModeComponent1 modeComponent1;
                CallSite callSite3;
                block27: {
                    CallSite callSite4;
                    block23: {
                        block24: {
                            String string3;
                            block22: {
                                block20: {
                                    int n;
                                    block21: {
                                        int n2;
                                        block19: {
                                            n2 = ((Boolean)objectArray[0]).booleanValue();
                                            ClientData41 clientData41 = (ClientData41)objectArray[1];
                                            l3 = (Long)objectArray[2];
                                            long l4 = l3 = bb ^ l3;
                                            l2 = l4 ^ 0x2EBB17DBC89FL;
                                            l = l4 ^ 0x3883765F25E7L;
                                            callSite2 = ZkmStringPool.a("\u00fd", (Object)clientData41, (long)5946029485753174105L, (long)l3);
                                            callSite3 = ZkmStringPool.a("r", (long)5960488027528108761L, (long)l3);
                                            try {
                                                if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)5964529878454230681L, (long)l3) == false) return;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5901219748481140579L, (long)l3);
                                                }
                                                catch (RuntimeException runtimeException2) {
                                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5901219748481140579L, (long)l3);
                                                }
                                            }
                                            {
                                                if (callSite2 != null) break block19;
                                                return;
                                            }
                                        }
                                        try {
                                            n = n2;
                                            if (l3 <= 0L) break block20;
                                            if (n == 0) break block21;
                                            string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                                            break block22;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5901219748481140579L, (long)l3);
                                        }
                                    }
                                    n = 25285;
                                }
                                string3 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                            }
                            string = string3;
                            try {
                                modeComponent1 = this;
                                string2 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                                Object[] objectArray3 = new Object[3];
                                objectArray3[0] = string;
                                objectArray3[1] = (double)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5785455282249786652L, (long)l3);
                                Object[] objectArray4 = objectArray3;
                                objectArray2 = objectArray3;
                                int n = 2;
                                callSite4 = ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5789926148954217669L, (long)l3);
                                if (callSite3 != false) break block23;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5901219748481140579L, (long)l3);
                                }
                                catch (RuntimeException runtimeException3) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)5901219748481140579L, (long)l3);
                                }
                            }
                            {
                                if (callSite4 != null) break block24;
                            }
                            object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                            break block27;
                        }
                        callSite4 = ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5789926148954217669L, (long)l3);
                    }
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l;
                    object = ZkmStringPool.a("\u00fd", (Object)callSite4, (Object)objectArray5, (long)5846601775431779132L, (long)l3);
                }
                try {
                    objectArray4[n] = object;
                    Object[] objectArray6 = new Object[3];
                    objectArray6[2] = objectArray2;
                    objectArray6[1] = string2;
                    objectArray6[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)modeComponent1, (Object)objectArray6, (long)5913279874521903332L, (long)l3);
                    callSite = ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5779717793821482335L, (long)l3);
                    if (l3 <= 0L || callSite3 != false) break block25;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)5901219748481140579L, (long)l3);
                    }
                    catch (RuntimeException runtimeException4) {
                        throw ZkmStringPool.a("r", (Object)runtimeException4, (long)5901219748481140579L, (long)l3);
                    }
                }
                {
                    if (callSite == null) break block26;
                }
                Object[] objectArray7 = new Object[3];
                objectArray7[0] = string;
                objectArray7[1] = (double)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5801876089061551566L, (long)l3);
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l;
                objectArray7[2] = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5779717793821482335L, (long)l3), (Object)objectArray8, (long)5846601775431779132L, (long)l3);
                Object[] objectArray9 = new Object[3];
                objectArray9[2] = objectArray7;
                objectArray9[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
                objectArray9[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)5913279874521903332L, (long)l3);
            }
            callSite = ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5941812910217356842L, (long)l3);
        }
        try {
            if (callSite == null) return;
            Object[] objectArray10 = new Object[3];
            objectArray10[0] = string;
            objectArray10[1] = (double)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5792098048147802520L, (long)l3);
            Object[] objectArray11 = new Object[1];
            objectArray11[0] = l;
            objectArray10[2] = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)5941812910217356842L, (long)l3), (Object)objectArray11, (long)5846601775431779132L, (long)l3);
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = objectArray10;
            objectArray12[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.F>";
            objectArray12[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)5913279874521903332L, (long)l3);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5901219748481140579L, (long)l3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void G(Object[] objectArray) {
        Object[] objectArray2;
        String string;
        long l;
        block5: {
            l = (Long)objectArray[0];
            string = (String)objectArray[1];
            objectArray2 = (Object[])objectArray[2];
            l = bb ^ l;
            try {
                if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7265371203253758093L, (long)l) == false) return;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-7489720202137973111L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-7489720202137973111L, (long)l);
                }
            }
            if (ModeComponent1.l.player != null) break block5;
            return;
        }
        String string2 = String.format(Locale.ROOT, string, objectArray2);
        int n = ModeComponent1.l.player.tickCount;
        String string3 = ((Module)((Object)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-7306162014626592328L, (long)l))).c;
        System.out.println("[" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.G>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/o4.G>" + string2);
    }

    private static /* synthetic */ String lambda$onInteract$1() {
        return "run paused: " + ModeComponent1.l.gui.screen().getClass().getSimpleName() + " is open, vanilla input is suppressed";
    }

    private /* synthetic */ String lambda$onInteract$0() {
        long l = bb ^ 0x4D32C97DE42BL;
        long l2 = l ^ 0x40F51A6DAB31L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return "run paused: " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1822913557072290931L, (long)l));
    }

    static {
        bb = 102855777780085L;
        eb = new HashMap(13);
        b = new LongState22(0.0, -90.0);
    }

    private static String a(byte[] byArray) {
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

