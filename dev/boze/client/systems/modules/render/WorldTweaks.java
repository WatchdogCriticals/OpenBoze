/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.game.ClientboundSetTimePacket
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.animal.Animal
 *  net.minecraft.world.entity.monster.Enemy
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class WorldTweaks
extends Module {
    public static final WorldTweaks x;
    public final ToggleOption y;
    public final ClientColorBindingImpl z;
    public final ToggleOption A;
    public final ClientColorBindingImpl B;
    public final ToggleOption C;
    public final ClientColorBindingImpl D;
    public final ToggleOption E;
    public final ClientColorBindingImpl F;
    public final ToggleOption G;
    public final ClientColorBindingImpl H;
    public final ValueSetting9 I;
    public final ValueSetting9 J;
    public final ValueSetting9 K;
    private final ToggleOption L;
    private final ValueSetting2 M;
    public final ToggleOption N;
    public final ClientColorBindingImpl O;
    public final ToggleOption P;
    public final ClientColorBindingImpl Q;
    public final ClientColorBindingImpl R;
    public final ToggleOption S;
    public final ValueSetting9 T;
    public final ValueSetting2 U;
    public final ClientColorBindingImpl V;
    public final ToggleOption W;
    public final ClientColorBindingImpl X;
    public final ToggleOption Y;
    public final ClientColorBindingImpl Z;
    public final ToggleOption aa;
    public final ClientColorBindingImpl ab;
    public final ToggleOption ac;
    public final ClientColorBindingImpl ad;
    public final ToggleOption ae;
    public final ClientColorBindingImpl af;
    public final ToggleOption ag;
    public final ClientColorBindingImpl ah;
    private final ToggleOption ai;
    private final ClientColorBindingImpl aj;
    public final ToggleOption ak;
    public final ValueSetting9 al;
    public final ValueSetting9 am;
    public final ValueSetting9 an;
    public final ValueSetting9 ao;
    public final ValueSetting9 ap;
    public final ValueSetting9 aq;
    public final ValueSetting9 ar;
    public final ValueSetting9 as;
    public final ValueSetting9 at;
    public final ValueSetting9 au;
    public final ValueSetting9 av;
    public final ValueSetting9 aw;
    public final Random ax;
    private boolean ay;
    private int az;
    private boolean aA;
    private int aB;
    private boolean aC;
    private int aD;
    private boolean aE;
    private int aF;
    private final LongState16 aG;
    private long aH;
    private long aI;
    private static final long bb;
    private static final Map fb;

    public WorldTweaks() {
        long l;
        long l2 = l = bb ^ 0x536B8A2CB985L;
        long l3 = l2 ^ 0x37B4245A79EL;
        long l4 = l2 ^ 0x617BDB60F8F6L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x1F4D05BFFADL;
        long l6 = l2 ^ 0x2AC608A5FEA0L;
        int n4 = (int)(l6 >>> 32);
        int n5 = (int)(l6 << 32 >>> 48);
        int n6 = (int)(l6 << 48 >>> 48);
        super("WorldTweaks", "Change tint and more for various world renders", HudGraphMode.Render, l5);
        this.y = new ToggleOption("Players", false, "Tint players");
        this.z = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for players", (OptionBase)this.y);
        this.A = new ToggleOption("Friends", false, "Tint friends");
        this.B = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for friends", (OptionBase)this.A);
        this.C = new ToggleOption("Animals", false, "Tint animals");
        this.D = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for animals", (OptionBase)this.C);
        this.E = new ToggleOption("Monsters", false, "Tint monsters");
        this.F = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for monsters", (OptionBase)this.E);
        this.G = new ToggleOption("Crystals", false, "Tint end crystals");
        this.H = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Color for end crystals", (OptionBase)this.G);
        this.I = new ValueSetting9("Scale", 1.0f, -5.0f, 5.0f, n, 0.1f, "Scale for crystals", (short)n2, this.G, n3);
        this.J = new ValueSetting9("Spin", 1.0f, -5.0f, 5.0f, n, 0.1f, "Spin multiplier for crystals", (short)n2, this.G, n3);
        this.K = new ValueSetting9("Bounce", 1.0f, -5.0f, 5.0f, n, 0.1f, "Bounce multiplier for crystals", (short)n2, this.G, n3);
        this.L = new ToggleOption("TimeChanger", false, "Change time");
        this.M = new ValueSetting2(n4, (short)n5, "Time", 0, (char)n6, -24000, 24000, 1, "Time", this.L);
        this.N = new ToggleOption("Fog", false, "Tint fog", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x2CEB7DBFAFC7L;
                    long l2 = l ^ 0xA3922C3D14AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3187008650283020390L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("r", (Object)objectArray, (long)3341312312244154673L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.O = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Fog tint color", (OptionBase)this.N);
        this.P = new ToggleOption("Sky", false, "Tint the sky");
        this.Q = new ClientColorBindingImpl(l3, "Overworld", ISO88591CryptoHelper3.j, "Overworld sky color", (OptionBase)this.P);
        this.R = new ClientColorBindingImpl(l3, "End", ISO88591CryptoHelper3.j, "End sky color", (OptionBase)this.P);
        this.S = new ToggleOption("Stars", false, "Tint and/or bloom the night-sky stars");
        this.T = new ValueSetting9("Scale", 1.0f, 0.1f, 5.0f, n, 0.1f, "Star size multiplier", (short)n2, this.S, n3);
        this.U = new ValueSetting2(n4, (short)n5, "Bloom", 0, (char)n6, 0, 6, 1, "Star bloom blur passes\nSet to 0 to disable bloom\n", this.S);
        this.V = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.a, "Star tint color", (OptionBase)this.S);
        this.W = new ToggleOption("Lightning", false, "Tint lightning");
        this.X = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Lightning tint color", (OptionBase)this.W);
        this.Y = new ToggleOption("Blocks", false, "Tint blocks");
        this.Z = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Block tint color", (OptionBase)this.Y);
        this.aa = new ToggleOption("Water", false, "Tint water");
        this.ab = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Water tint color", (OptionBase)this.aa);
        this.ac = new ToggleOption("Lava", false, "Tint lava");
        this.ad = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Lava tint color", (OptionBase)this.ac);
        this.ae = new ToggleOption("Grass", false, "Tint grass");
        this.af = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Grass tint color", (OptionBase)this.ae);
        this.ag = new ToggleOption("Foliage", false, "Tint foliage (leaves)\nWorks on leaves with dynamic color (i.e. Oak)\nWon't work on static colored leaves (i.e. Spruce)\n");
        this.ah = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Foliage tint color", (OptionBase)this.ag);
        this.ai = new ToggleOption("Screen", false, "Tint the screen");
        this.aj = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.j, "Screen tint color", (OptionBase)this.ai);
        this.ak = new ToggleOption("PopParticles", false, "Tint totem pop particles");
        this.al = new ValueSetting9("YellowR", 0.8f, 0.0f, 1.0f, n, 0.1f, "Redness for yellow particles", (short)n2, this.ak, n3);
        this.am = new ValueSetting9("YellowRRand", 0.25f, 0.0f, 1.0f, n, 0.05f, "Randomness for redness of yellow particles", (short)n2, this.ak, n3);
        this.an = new ValueSetting9("YellowG", 0.9f, 0.0f, 1.0f, n, 0.1f, "Greenness for yellow particles", (short)n2, this.ak, n3);
        this.ao = new ValueSetting9("YellowGRand", 0.33f, 0.0f, 1.0f, n, 0.05f, "Randomness for greenness of yellow particles", (short)n2, this.ak, n3);
        this.ap = new ValueSetting9("YellowB", 0.2f, 0.0f, 1.0f, n, 0.1f, "Blueness for yellow particles", (short)n2, this.ak, n3);
        this.aq = new ValueSetting9("YellowBRand", 1.0f, 0.0f, 1.0f, n, 0.05f, "Randomness for blueness of yellow particles", (short)n2, this.ak, n3);
        this.ar = new ValueSetting9("GreenR", 0.3f, 0.0f, 1.0f, n, 0.1f, "Redness for green particles", (short)n2, this.ak, n3);
        this.as = new ValueSetting9("GreenRRand", 0.66f, 0.0f, 1.0f, n, 0.05f, "Randomness for redness of green particles", (short)n2, this.ak, n3);
        this.at = new ValueSetting9("GreenG", 0.7f, 0.0f, 1.0f, n, 0.1f, "Greenness for green particles", (short)n2, this.ak, n3);
        this.au = new ValueSetting9("GreenGRand", 0.42f, 0.0f, 1.0f, n, 0.05f, "Randomness for greenness of green particles", (short)n2, this.ak, n3);
        this.av = new ValueSetting9("GreenB", 0.2f, 0.0f, 1.0f, n, 0.1f, "Blueness for green particles", (short)n2, this.ak, n3);
        this.aw = new ValueSetting9("GreenBRand", 1.0f, 0.0f, 1.0f, n, 0.05f, "Randomness for blueness of green particles", (short)n2, this.ak, n3);
        this.ax = new Random();
        this.aG = new LongState16();
        this.L.f(new Object[]{bl -> {
            block14: {
                Object object;
                CallSite callSite;
                long l;
                block13: {
                    l = bb ^ 0x13E85886059BL;
                    callSite = ZkmStringPool.a("r", (long)-8880118990776135848L, (long)l);
                    
                    if (WorldTweaks.l.level == null) return;
                
                    {
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8871858628510438019L, (long)l);
                        if (callSite == false) break block13;
                        if (object == false) return;
                    }
                    object = bl;
                }
                
                if (object == false) break block14;
            
                {
                    this.aH = WorldTweaks.l.level.getGameTime();
                    this.aI = WorldTweaks.l.level.getOverworldClockTime();
                    if (callSite != false) return;
                }
            }
            WorldTweaks.l.level.setTimeFromServer(this.aH);
        }});
        this.O.o = true;
        this.O.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.Q.o = true;
        this.R.o = true;
        this.X.o = true;
        this.X.h(new Object[]{ALLSimpleMode.STATIC});
        this.Z.o = true;
        this.Z.h(new Object[]{ALLSimpleMode.STATIC});
        this.ab.o = true;
        this.ab.h(new Object[]{ALLSimpleMode.STATIC});
        this.ad.o = true;
        this.ad.h(new Object[]{ALLSimpleMode.STATIC});
        this.af.o = true;
        this.af.h(new Object[]{ALLSimpleMode.STATIC});
        this.ah.o = true;
        this.ah.h(new Object[]{ALLSimpleMode.STATIC});
        this.z.o = true;
        this.z.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.B.o = true;
        this.B.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.D.o = true;
        this.D.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.F.o = true;
        this.F.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.H.o = true;
        this.H.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.V.o = true;
        this.V.h(new Object[]{ALLSimpleMode.SIMPLE});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        var4_2 = (LivingEntity)var1_1[0];
                        var2_3 = (Long)var1_1[1];
                        var5_4 = (var2_3 = WorldTweaks.bb ^ var2_3) ^ 100258798131905L;
                        var7_5 = ZkmStringPool.a("r", (long)8519629620776938087L, (long)var2_3);
                        
                        v0 = var4_2 instanceof Player;
                        if (var7_5 != false) break block22;
                    
                        {
                            if (!v0) break block23;
                            v5 = new Object[2];
                            v5[1] = var5_4;
                            v5[0] = var4_2;
                            if (ZkmStringPool.a("r", (Object)v5, (long)8541009835112301090L, (long)var2_3) == false) return this.y.a();
                        }
                        return this.A.a();
                    }
                    v0 = var4_2 instanceof Animal;
                }
                
                v6 = var7_5;
                if (var2_3 >= 0L) {
                    if (v6 != false) break block24;
                }
                ** GOTO lbl50
            
                {
                    if (!v0) break block25;
                    return this.C.a();
                }
            }
            v0 = var4_2 instanceof Enemy;
        }
        
        v6 = var7_5;
lbl50:
        // 2 sources

        if (v6 != false) return v0;
    
        {
            if (v0 == false) return false;
            return this.E.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public StringState9 a(Object[] objectArray) {
        boolean bl;
        long l;
        block17: {
            LivingEntity livingEntity;
            block18: {
                CallSite callSite;
                block15: {
                    block16: {
                        livingEntity = (LivingEntity)objectArray[0];
                        l = (Long)objectArray[1];
                        long l2 = (l = bb ^ l) ^ 0x3D5D13D9E4F9L;
                        callSite = ZkmStringPool.a("r", (long)-3844267747663691459L, (long)l);
                        
                        bl = livingEntity instanceof Player;
                        if (callSite == false) break block15;
                    
                        {
                            if (!bl) break block16;
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l2;
                            objectArray2[0] = livingEntity;
                            if (ZkmStringPool.a("r", (Object)objectArray2, (long)-3981281837901595622L, (long)l) == false) return this.z.a(new Object[0]);
                            return this.B.a(new Object[0]);
                        }
                    }
                    bl = livingEntity instanceof Animal;
                }
                
                if (l < 0L || callSite == false) break block17;
            
                {
                    if (!bl) break block18;
                    return this.D.a(new Object[0]);
                }
            }
            bl = livingEntity instanceof Enemy;
        }
        
        if (!bl) return this.z.a(new Object[0]);
        return this.F.a(new Object[0]);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Minecraft minecraft;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)-474428359885655311L, (long)l);
                
                minecraft = WorldTweaks.l;
                if (l <= 0L || callSite == false) break block7;
            
                {
                    if (minecraft.levelRenderer == null) break block8;
                }
                WorldTweaks.l.levelExtractor.allChanged();
            }
            minecraft = WorldTweaks.l;
        }
        
        if (minecraft.level == null) return;
        this.aH = WorldTweaks.l.level.getGameTime();
        this.aI = WorldTweaks.l.level.getOverworldClockTime();
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        Minecraft minecraft;
        long l;
        block10: {
            block11: {
                l = bb ^ 0x51D92DBC8664L;
                CallSite callSite = ZkmStringPool.a("r", (long)403628833874663877L, (long)l);
                
                minecraft = WorldTweaks.l;
                if (callSite != false) break block10;
            
                {
                    if (minecraft.levelRenderer == null) break block11;
                }
                WorldTweaks.l.levelExtractor.allChanged();
            }
            minecraft = WorldTweaks.l;
        }
        
        if (minecraft.level == null) return;
    
        {
            if (this.L.a() == false) return;
        }
        WorldTweaks.l.level.setTimeFromServer(this.aH);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        boolean bl;
        long l;
        long l2;
        long l3;
        block62: {
            boolean bl2;
            block60: {
                block61: {
                    boolean bl3;
                    CallSite callSite;
                    block59: {
                        boolean bl4;
                        block57: {
                            block58: {
                                boolean bl5;
                                block56: {
                                    boolean bl6;
                                    block54: {
                                        block55: {
                                            boolean bl7;
                                            block53: {
                                                boolean bl8;
                                                block51: {
                                                    block52: {
                                                        boolean bl9;
                                                        block50: {
                                                            long l4 = l3 = bb ^ 0x5D7D44D694D4L;
                                                            l2 = l4 ^ 0x46FDCB01AF1BL;
                                                            l = l4 ^ 0xD48862263E0L;
                                                            long l5 = l4 ^ 0x67F5DF854555L;
                                                            callSite = ZkmStringPool.a("r", (long)1669136636184513397L, (long)l3);
                                                            
                                                            if (WorldTweaks.l.levelRenderer == null) return;
                                                        
                                                            {
                                                                Object[] objectArray = new Object[2];
                                                                objectArray[1] = 1000.0;
                                                                objectArray[0] = l5;
                                                                bl9 = this.aG.a(objectArray);
                                                                if (callSite != false) break block50;
                                                            }
                                                            if (!bl9) {
                                                                return;
                                                            }
                                                            bl9 = false;
                                                        }
                                                        bl = bl9;
                                                        
                                                        bl8 = this.ay;
                                                        if (callSite != false) break block51;
                                                    
                                                        {
                                                            if (bl8 != this.Y.a()) break block52;
                                                            Object[] objectArray = new Object[1];
                                                            objectArray[0] = l2;
                                                            Object[] objectArray2 = new Object[2];
                                                            objectArray2[1] = Float.valueOf(this.Z.a((Object[])new Object[0]).c);
                                                            objectArray2[0] = l;
                                                            if (this.az == this.Z.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2)) break block53;
                                                        }
                                                    }
                                                    bl8 = true;
                                                }
                                                bl = bl8;
                                            }
                                            
                                            bl6 = this.aA;
                                            if (callSite != false) break block54;
                                            bl7 = this.ac.a();
                                        
                                            
                                            if (bl6 != bl7) break block55;
                                        
                                            {
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l2;
                                                Object[] objectArray3 = new Object[2];
                                                objectArray3[1] = Float.valueOf(this.ad.a((Object[])new Object[0]).c);
                                                objectArray3[0] = l;
                                                if (this.aB == this.ad.a((Object[])new Object[0]).b.a(objectArray).f(objectArray3)) break block56;
                                            }
                                        }
                                        bl6 = true;
                                    }
                                    bl = bl6;
                                }
                                
                                bl4 = this.aC;
                                if (callSite != false) break block57;
                                bl5 = this.aa.a();
                            
                                
                                if (bl4 != bl5) break block58;
                            
                                {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l2;
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = Float.valueOf(this.ab.a((Object[])new Object[0]).c);
                                    objectArray4[0] = l;
                                    if (this.aD == this.ab.a((Object[])new Object[0]).b.a(objectArray).f(objectArray4)) break block59;
                                }
                            }
                            bl4 = true;
                        }
                        bl = bl4;
                    }
                    
                    bl2 = this.aE;
                    if (callSite != false) break block60;
                    bl3 = this.ae.a();
                
                    
                    if (bl2 != bl3) break block61;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = Float.valueOf(this.af.a((Object[])new Object[0]).c);
                        objectArray5[0] = l;
                        if (this.aF == this.af.a((Object[])new Object[0]).b.a(objectArray).f(objectArray5)) break block62;
                    }
                }
                bl2 = true;
            }
            bl = bl2;
        }
        
        if (bl) {
            WorldTweaks.l.levelExtractor.allChanged();
            this.aG.a(new Object[0]);
        }
    
        this.ay = this.Y.a();
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = Float.valueOf(this.Z.a((Object[])new Object[0]).c);
        objectArray6[0] = l;
        this.az = this.Z.a((Object[])new Object[0]).b.a(objectArray).f(objectArray6);
        this.aA = this.ac.a();
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = Float.valueOf(this.ad.a((Object[])new Object[0]).c);
        objectArray8[0] = l;
        this.aB = this.ad.a((Object[])new Object[0]).b.a(objectArray7).f(objectArray8);
        this.aC = this.aa.a();
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l2;
        Object[] objectArray10 = new Object[2];
        objectArray10[1] = Float.valueOf(this.ab.a((Object[])new Object[0]).c);
        objectArray10[0] = l;
        this.aD = this.ab.a((Object[])new Object[0]).b.a(objectArray9).f(objectArray10);
        this.aE = this.ae.a();
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l2;
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = Float.valueOf(this.af.a((Object[])new Object[0]).c);
        objectArray12[0] = l;
        this.aF = this.af.a((Object[])new Object[0]).b.a(objectArray11).f(objectArray12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=-190)
    private void a(GuiHelper guiHelper) {
        block6: {
            long l;
            block5: {
                long l2;
                long l3 = l2 = bb ^ 0x7E8D523C626BL;
                l = l3 ^ 0x491FAEAD354CL;
                long l4 = l3 ^ 0x2E6D560BFDB4L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2075288929930778456L, (long)l2);
                
                if (callSite == false) break block5;
            
                {
                    if (!this.ai.a().booleanValue()) break block6;
                }
                FloatState5.c(new Object[0]);
                Object[] objectArray = new Object[6];
                objectArray[5] = this.aj.a(new Object[0]);
                objectArray[4] = (double)WorldTweaks.l.getWindow().getGuiScaledHeight();
                objectArray[3] = (double)WorldTweaks.l.getWindow().getGuiScaledWidth();
                objectArray[2] = 0.0;
                objectArray[1] = l4;
                objectArray[0] = 0.0;
                FloatState5.g(objectArray);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            FloatState5.d(objectArray);
        }
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l = bb ^ 0x784E5B44275FL;
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
        
        if (this.L.a().booleanValue()) {
            WorldTweaks.l.level.setTimeFromServer((long)this.M.a(new Object[0]).intValue());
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
        boolean bl;
        long l;
        block11: {
            CallSite callSite;
            block10: {
                l = bb ^ 0x6083246E2B68L;
                long l2 = l ^ 0x19962C2C6094L;
                callSite = ZkmStringPool.a("r", (long)-6183431598818549333L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                bl = ClientComponent80.a(objectArray);
                if (callSite == false) break block10;
                if (!bl) {
                    return;
                }
            
                bl = moduleState10.c instanceof ClientboundSetTimePacket;
            }
            
            if (callSite == false) break block11;
        
            {
                if (!bl) return;
            }
            this.aH = (long)ZkmStringPool.a("\u00fd", (Object)((ClientboundSetTimePacket)moduleState10.c), (long)-6180326256170924238L, (long)l);
            this.aI = WorldTweaks.l.level.getOverworldClockTime();
            bl = this.L.a();
        }
        
        if (!bl) return;
        moduleState10.b(new Object[]{true});
        return;
    
    }

    static {
        bb = 41060034971620L;
        fb = new HashMap(13);
        x = new WorldTweaks();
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

