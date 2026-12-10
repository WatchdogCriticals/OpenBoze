/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.RandomSmartMode;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.FilesSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BlockHelper;
import dev.boze.client.utils.BlockHelper3;
import dev.boze.client.utils.EntityHelper2;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.UuidHelper;
import dev.boze.client.utils.UuidHelper2;
import dev.boze.client.utils.access.ClientAccessor22;
import dev.boze.client.utils.data.DataRecord11;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.StringState2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import org.meteordev.starscript.Script;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Spammer
extends Module {
    public static final Set x;
    public static final Spammer y;
    private final ValueSetting2 z;
    private final ToggleOption A;
    private final FilesSetting B;
    private final RangeSliderOption C;
    private final ModeOption D;
    private final ValueSetting4 E;
    private final RangeSliderOption F;
    private final ValueSetting2 G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final SliderOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final Value0Setting P;
    private final ToggleOption Q;
    private final Value0Setting R;
    private final ArrayList S;
    private int T;
    private final ArrayDeque U;
    private final LongState16 V;
    private final LongState16 W;
    private final Random X;
    private final Map Y;
    private final Map Z;
    private final HashMap aa;
    private double ab;
    private Double ac;
    private Double ad;
    private int ae;
    private final ArrayDeque af;
    private static final long bb;
    private static final Map fb;

    public Spammer() {
        long l;
        long l2 = l = bb ^ 0xDA8BDE4DE80L;
        long l3 = l2 ^ 0x4444C5BD5BBDL;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x777AF7CE6293L;
        long l6 = l2 ^ 0x695D464ECD73L;
        long l7 = l2 ^ 0x3FDE73C5D25FL;
        long l8 = l2 ^ 0x204E037DBEACL;
        long l9 = l2 ^ 0x13CEEAF775FFL;
        long l10 = l2 ^ 0x620B214E65BCL;
        super("Spammer", "Spams messages in chat", HudGraphMode.Misc, l10);
        this.z = new ValueSetting2("TicksExisted", 100, 0, 1000, 1, "Minimum player age (in ticks) before the spammer will send any messages\nApplies to both the file spammer and every per-event trigger");
        this.A = new ToggleOption("File", true, "Toggle for the file spammer (Files list below)\nExists so you can use event-only spammer\n");
        this.B = new FilesSetting("Files", new ArrayList(), "Spammer files", this.A::a);
        this.C = new RangeSliderOption("Delay", new double[]{5.0, 10.0}, 0.1, 100.0, 0.1, "Delay range (seconds) for sending messages\nNew value picked each fire", this.A::a);
        this.D = new ModeOption("Random", RandomSmartMode.Off, "Line selection order (applies to cyclic AND per-event spammers)\n - Off: Sequential, in file order\n - Random: Random with replacement (lines can repeat back-to-back)\n - Smart: Random without replacement - sends every line once before reshuffling");
        this.E = new ValueSetting4("Events", "Per-event spammer triggers");
        this.F = new RangeSliderOption("Cooldown", new double[]{5.0, 10.0}, 0.0, l5, 100.0, 0.1, "Cooldown range (seconds) between event-triggered messages\nNew value picked each fire", this.E);
        this.G = new ValueSetting2("Queue", 0, 0, 50, 1, "Hold up to N events fired during cooldown and send them as it clears\nSet to 0 to disable queueing", () -> {
            double d;
            block2: {
                block3: {
                    long l = bb ^ 0x76B384780735L;
                    long l2 = l ^ 0x3E12FB0CFC73L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8859867235311368411L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    double d2 = this.F.c(objectArray) - 0.0;
                    d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                    if (callSite == null) break block2;
                    if (d <= 0) break block3;
                
                    d = 1.0;
                    break block2;
                }
                d = 0.0;
            }
            return (boolean)d;
        }, this.E, l7);
        this.H = new ToggleOption("PlayerJoin", false, l8, "Send a line from PlayerJoin.txt when a player joins the server", (OptionBase)this.E);
        this.I = new ToggleOption("PlayerLeave", false, l8, "Send a line from PlayerLeave.txt when a player leaves the server", (OptionBase)this.E);
        this.J = new ToggleOption("BlockMined", false, l8, "Send a line from BlockMined.txt when you mine a block", (OptionBase)this.E);
        this.K = new ToggleOption("BlockPlaced", false, l8, "Send a line from BlockPlaced.txt when you place a block", (OptionBase)this.E);
        this.L = new SliderOption("Chance", 1.0, 0.0, 1.0, 0.01, "Probability per block to fire BlockMined / BlockPlaced\n(1.0 = always, 0.5 = 50%, 0.0 = never)", () -> {
            boolean bl;
            long l = bb ^ 0x5450F65F53BDL;
            CallSite callSite = ZkmStringPool.a("r", (long)3349746477382265939L, (long)l);
            
            bl = this.J.a();
            if (callSite == null) return bl;
        
            {
                if (bl) return true;
                if (this.K.a() == false) return false;
            }
            return true;
        }, this.E, l9);
        this.M = new ToggleOption("TargetKilled", false, l8, "Send a line from TargetKilled.txt when a target dies", (OptionBase)this.E);
        this.N = new ToggleOption("FriendAdded", false, l8, "Send a line from FriendAdded.txt when you friend a player", (OptionBase)this.E);
        this.O = new ToggleOption("BlocksWalked", false, l8, "Send a line from BlocksWalked.txt after walking blocks", (OptionBase)this.E);
        ToggleOption toggleOption = this.O;
        String string = "Random blocks-walked threshold range\nNew value picked each fire";
        int n2 = 1;
        int n3 = 10000;
        int n4 = 1;
        int[] nArray = new int[]{100, 200};
        String string2 = "Range";
        this.P = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.Q = new ToggleOption("BlockCount", false, l8, "Send a line from BlockCount.txt after placing blocks", (OptionBase)this.E);
        toggleOption = this.Q;
        string = "Random blocks-placed threshold range\nNew value picked each fire";
        n2 = 1;
        n3 = 10000;
        n4 = 1;
        nArray = new int[]{100, 200};
        string2 = "Range";
        this.R = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.S = new ArrayList();
        this.T = 0;
        this.U = new ArrayDeque();
        this.V = new LongState16();
        this.W = new LongState16();
        this.X = new Random();
        this.Y = new HashMap();
        this.Z = new HashMap();
        this.aa = new HashMap();
        this.ab = 0.0;
        this.ac = null;
        this.ad = null;
        this.ae = 0;
        this.af = new ArrayDeque();
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        ZkmStringPool.a("r", (Object)objectArray, (long)-6695928881831959478L, (long)l);
        this.Q.f(new Object[]{bl -> {
            long l = bb ^ 0x19637065909AL;
            
            if (!bl.booleanValue()) {
                this.ae = 0;
            }
        
        }});
    }

    @Override
    public void l() {
        this.af.clear();
        this.ae = 0;
        this.ab = 0.0;
        this.ac = null;
        this.ad = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block97: {
            block98: {
                block94: {
                    block92: {
                        v0 = var2_2 = Spammer.bb ^ 134484635309899L;
                        var4_3 = v0 ^ 121521007934415L;
                        var6_4 = v0 ^ 91934511687105L;
                        var8_5 = v0 ^ 52268570389974L;
                        var10_6 = v0 ^ 140680181731535L;
                        var12_7 = v0 ^ 40398649241288L;
                        var14_8 = v0 ^ 44149747807777L;
                        var16_9 = v0 ^ 138420242643934L;
                        var18_10 = v0 ^ 110573213411075L;
                        var23_11 = ZkmStringPool.a("r", (long)3065436960992094373L, (long)var2_2);
                        try {
                            if (!this.A.a().booleanValue()) {
                                return;
                            }
                        }
                        catch (Throwable v1) {
                            throw ZkmStringPool.a("r", (Object)v1, (long)2978824649742158535L, (long)var2_2);
                        }
                        v2 = Spammer.l.player;
                        {
                            catch (Throwable v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)2978824649742158535L, (long)var2_2);
                            }
                            ** try [egrp 2[TRYBLOCK] [4 : 107->132)] { 
lbl24:
                            // 1 sources

                            if (v2 == null) return;
                            v4 = Spammer.l.player;
                        }
lbl27:
                        // 1 sources

                        catch (Throwable v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)2978824649742158535L, (long)var2_2);
                        }
                        v6 = v4.tickCount;
                        {
                            catch (Throwable v7) {
                                throw ZkmStringPool.a("r", (Object)v7, (long)2978824649742158535L, (long)var2_2);
                            }
                            ** try [egrp 4[TRYBLOCK] [8 : 145->176)] { 
lbl35:
                            // 1 sources

                            if (v6 < this.z.a(new Object[0])) {
                                return;
                            }
                        }
lbl38:
                        // 1 sources

                        catch (Throwable v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)2978824649742158535L, (long)var2_2);
                        }
                        v9 = new Object[2];
                        v9[1] = this.C.d(new Object[0]) * 1000.0;
                        v9[0] = var16_9;
                        try {
                            if (this.V.a(v9) == false) return;
                            v10 = this.B.a(new Object[0]).isEmpty();
                        }
                        catch (Throwable v11) {
                            throw ZkmStringPool.a("r", (Object)v11, (long)2978824649742158535L, (long)var2_2);
                        }
                        try {
                            if (v10 != false) return;
                            v12 = this.B.i(new Object[0]);
                        }
                        catch (Throwable v13) {
                            throw ZkmStringPool.a("r", (Object)v13, (long)2978824649742158535L, (long)var2_2);
                        }
                        try {
                            if (v12) break block92;
                        }
                        catch (Throwable v14) {
                            throw ZkmStringPool.a("r", (Object)v14, (long)2978824649742158535L, (long)var2_2);
                        }
                        for (String var25_13 : this.B.a(new Object[0])) {
                            block99: {
                                block93: {
                                    v15 = new Object[4];
                                    v15[3] = var8_5;
                                    v15[2] = ".txt";
                                    v15[1] = var25_13 /* !! */ ;
                                    v15[0] = GETFileHelper.c;
                                    var26_14 = FileHelper3.a(v15);
                                    try {
                                        try {
                                            v16 = var26_14;
                                        }
                                        catch (Throwable v17) {
                                            throw ZkmStringPool.a("r", (Object)v17, (long)2978824649742158535L, (long)var2_2);
                                        }
                                        if (v16 == null) break block93;
                                    }
                                    catch (Throwable v18) {
                                        throw ZkmStringPool.a("r", (Object)v18, (long)2978824649742158535L, (long)var2_2);
                                    }
                                    try {
                                        if (!var26_14.exists()) break block93;
                                        v19 = var26_14;
                                    }
                                    catch (Throwable v20) {
                                        throw ZkmStringPool.a("r", (Object)v20, (long)2978824649742158535L, (long)var2_2);
                                    }
                                    v21 = v19.lastModified();
                                    break block99;
                                }
                                v21 = 0L;
                            }
                            var27_15 = v21;
                            var29_18 = (Long)this.aa.get(var25_13 /* !! */ );
                            if (var29_18 != null) {
                            }
                            ** GOTO lbl101
                            {
                                catch (Throwable v22) {
                                    throw ZkmStringPool.a("r", (Object)v22, (long)2978824649742158535L, (long)var2_2);
                                }
                                ** try [egrp 12[TRYBLOCK] [26 : 522->569)] { 
lbl100:
                                // 1 sources

                                if (var29_18 == var27_15) continue;
lbl101:
                                // 2 sources

                                this.B.h(new Object[]{true});
                            }
lbl103:
                            // 1 sources

                            catch (Throwable v23) {
                                throw ZkmStringPool.a("r", (Object)v23, (long)2978824649742158535L, (long)var2_2);
                            }
                            try {
                                break;
                            }
                            catch (Throwable v24) {
                                throw ZkmStringPool.a("r", (Object)v24, (long)2978824649742158535L, (long)var2_2);
                            }
                        }
                    }
                    try {
                        if (!this.B.i(new Object[0])) break block94;
                    }
                    catch (Throwable v25) {
                        throw ZkmStringPool.a("r", (Object)v25, (long)2978824649742158535L, (long)var2_2);
                    }
                    this.T = 0;
                    this.S.clear();
                    this.U.clear();
                    this.aa.clear();
                    for (String var25_13 : this.B.a(new Object[0])) {
                        block100: {
                            block95: {
                                v26 = new Object[4];
                                v26[3] = var8_5;
                                v26[2] = ".txt";
                                v26[1] = var25_13 /* !! */ ;
                                v26[0] = GETFileHelper.c;
                                var26_14 = FileHelper3.a(v26);
                                v27 = this;
                                {
                                    catch (Throwable v28) {
                                        throw ZkmStringPool.a("r", (Object)v28, (long)2978824649742158535L, (long)var2_2);
                                    }
                                    ** try [egrp 16[TRYBLOCK] [32 : 730->756)] { 
lbl133:
                                    // 1 sources

                                    v29 = v27.aa;
                                    v30 /* !! */  = var25_13 /* !! */ ;
                                    if (var26_14 == null) break block95;
                                }
lbl137:
                                // 1 sources

                                catch (Throwable v31) {
                                    throw ZkmStringPool.a("r", (Object)v31, (long)2978824649742158535L, (long)var2_2);
                                }
                                try {
                                    if (!var26_14.exists()) break block95;
                                    v32 = var26_14;
                                }
                                catch (Throwable v33) {
                                    throw ZkmStringPool.a("r", (Object)v33, (long)2978824649742158535L, (long)var2_2);
                                }
                                v34 = v32.lastModified();
                                break block100;
                            }
                            v34 = 0L;
                        }
                        try {
                            v29.put(v30 /* !! */ , v34);
                            if (var26_14 == null) continue;
                        }
                        catch (Throwable v35) {
                            throw ZkmStringPool.a("r", (Object)v35, (long)2978824649742158535L, (long)var2_2);
                        }
                        if (!var26_14.exists()) continue;
                        try {
                            block96: {
                                var27_16 = new BufferedReader(new FileReader((File)var26_14));
                                var29_19 = 1;
lbl162:
                                // 2 sources

                                while ((var28_21 = var27_16.readLine()) != null) {
                                    v36 = new Object[2];
                                    v36[1] = var28_21;
                                    v36[0] = var4_3;
                                    var30_23 = PlayerComponent2.a(v36);
                                    ** GOTO lbl177
                                }
                                break block96;
                                {
                                    catch (Throwable var28_22) {
                                        try {
                                            var27_16.close();
                                            throw var28_22;
                                        }
                                        catch (Throwable var29_20) {
                                            var28_22.addSuppressed(var29_20);
                                        }
                                        throw var28_22;
                                    }
lbl177:
                                    // 1 sources

                                    try {
                                        this.S.add(new DataRecord11(var28_21, var30_23, var25_13 /* !! */ , var29_19));
                                        ++var29_19;
                                        ** GOTO lbl162
                                    }
                                    catch (Throwable v37) {}
                                    {
                                        throw ZkmStringPool.a("r", (Object)v37, (long)2978824649742158535L, (long)var2_2);
                                    }
                                }
                            }
                            var27_16.close();
                        }
                        catch (Exception var27_17) {}
                    }
                    this.B.h(new Object[]{false});
                }
                try {
                    v38 = this.S.isEmpty();
                }
                catch (Throwable v39) {
                    throw ZkmStringPool.a("r", (Object)v39, (long)2978824649742158535L, (long)var2_2);
                }
                if (v38 != false) return;
                var25_13 /* !! */  = (RandomSmartMode)this.D.a();
                try {
                    if (var25_13 /* !! */  == RandomSmartMode.Random) {
                    }
                    ** GOTO lbl-1000
                }
                catch (Throwable v40) {
                    throw ZkmStringPool.a("r", (Object)v40, (long)2978824649742158535L, (long)var2_2);
                }
                var24_12 = (DataRecord11)this.S.get(this.X.nextInt(this.S.size()));
                try {
                    break block97;
                }
                catch (Throwable v41) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v41, (long)2978824649742158535L, (long)var2_2);
                    }
                    catch (Throwable v42) {
                        throw ZkmStringPool.a("r", (Object)v42, (long)2978824649742158535L, (long)var2_2);
                    }
                }
lbl-1000:
                // 1 sources

                {
                    v43 /* !! */  = var25_13 /* !! */ ;
                }
                try {
                    if (v43 /* !! */  == RandomSmartMode.Smart) {
                        v44 = new Object[3];
                        v44[2] = this.S.size();
                        v44[1] = var14_8;
                        v44[0] = this.U;
                        v45 = this.S.get((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)3099092795982381444L, (long)var2_2));
                    }
                    ** GOTO lbl-1000
                }
                catch (Throwable v46) {
                    throw ZkmStringPool.a("r", (Object)v46, (long)2978824649742158535L, (long)var2_2);
                }
                var24_12 = (DataRecord11)v45;
                try {
                    break block97;
                }
                catch (Throwable v47) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v47, (long)2978824649742158535L, (long)var2_2);
                    }
                    catch (Throwable v48) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v48, (long)2978824649742158535L, (long)var2_2);
                        }
                        catch (Throwable v49) {
                            throw ZkmStringPool.a("r", (Object)v49, (long)2978824649742158535L, (long)var2_2);
                        }
                    }
                }
lbl-1000:
                // 1 sources

                {
                    if (this.T < this.S.size()) break block98;
                }
                this.T = 0;
            }
            var24_12 = (DataRecord11)this.S.get(this.T);
            ++this.T;
        }
        try {
            this.V.a(new Object[0]);
            this.C.e(new Object[0]);
            if (ZkmStringPool.a("\u00fd", (Object)var24_12, (long)2904575589544471014L, (long)var2_2) == null) {
                return;
            }
        }
        catch (Throwable v50) {
            throw ZkmStringPool.a("r", (Object)v50, (long)2978824649742158535L, (long)var2_2);
        }
        v51 = new Object[5];
        v51[4] = (int)ZkmStringPool.a("\u00fd", (Object)var24_12, (long)3072518717197852051L, (long)var2_2);
        v51[3] = ZkmStringPool.a("\u00fd", (Object)var24_12, (long)2980516622325806326L, (long)var2_2);
        v51[2] = var10_6;
        v51[1] = "";
        v51[0] = ZkmStringPool.a("\u00fd", (Object)var24_12, (long)2904575589544471014L, (long)var2_2);
        var26_14 = PlayerComponent2.j(v51);
        try {
            if (var26_14 == null) return;
        }
        catch (Throwable v52) {
            throw ZkmStringPool.a("r", (Object)v52, (long)2978824649742158535L, (long)var2_2);
        }
        try {
            if (var26_14.isBlank()) {
                return;
            }
        }
        catch (Throwable v53) {
            throw ZkmStringPool.a("r", (Object)v53, (long)2978824649742158535L, (long)var2_2);
        }
        try {
            v54 = new Object[2];
            v54[1] = var26_14;
            v54[0] = var12_7;
            v55 = ChatImpl.a(v54);
        }
        catch (Throwable v56) {
            throw ZkmStringPool.a("r", (Object)v56, (long)2978824649742158535L, (long)var2_2);
        }
        try {
            if (!v55) {
            }
            ** GOTO lbl307
        }
        catch (Throwable v57) {
            try {
                throw ZkmStringPool.a("r", (Object)v57, (long)2978824649742158535L, (long)var2_2);
            }
            catch (Throwable v58) {
                throw ZkmStringPool.a("r", (Object)v58, (long)2978824649742158535L, (long)var2_2);
            }
        }
        {
            v59 = new Object[4];
            v59[0] = (int)ZkmStringPool.a("\u00fd", (Object)var24_12, (long)3072518717197852051L, (long)var2_2);
            v59[1] = ZkmStringPool.a("\u00fd", (Object)var24_12, (long)2980516622325806326L, (long)var2_2);
            v59[2] = var26_14.length();
            v59[3] = var26_14.startsWith("/") != false ? 32500 : 256;
            var20_24 = v59;
            var21_25 = "Skipped line %d of '%s' - too long (%d chars, max %d)";
            var22_26 = "Spammer";
        }
        try {
            v60 = new Object[4];
            v60[3] = var20_24;
            v60[2] = var21_25;
            v60[1] = var22_26;
            v60[0] = var18_10;
            ChatImpl.g(v60);
            return;
lbl307:
            // 1 sources

            v61 = var26_14;
        }
        catch (Throwable v62) {
            throw ZkmStringPool.a("r", (Object)v62, (long)2978824649742158535L, (long)var2_2);
        }
        v63 = new Object[2];
        v63[1] = var6_4;
        v63[0] = v61;
        ChatImpl.b(v63);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(PlayerHelper2 var1_1) {
        block29: {
            block28: {
                block27: {
                    block26: {
                        var2_2 = Spammer.bb ^ 13823412853409L;
                        var4_3 = var2_2 ^ 27801582345176L;
                        var6_4 = ZkmStringPool.a("r", (long)-6385848712161139377L, (long)var2_2);
                        
                        v0 = this;
                        if (var6_4 == null) break block26;
                    
                        {
                            if (v0.O.a().booleanValue()) break block27;
                        }
                        this.ac = null;
                        this.ad = null;
                        v0 = this;
                    }
                    v0.ab = 0.0;
                    return;
                }
                
                v3 = Spammer.l.player;
            
                {
                    if (v3 == null) ** GOTO lbl37
                }
                
                
                if (Spammer.l.player.tickCount >= this.z.a(new Object[0])) break block28;
            
lbl37:
                // 2 sources

                this.ac = null;
                this.ad = null;
                return;
            
            }
            var7_5 = Spammer.l.player.getX();
            var9_6 = Spammer.l.player.getZ();
            
            v8 = this;
        
            {
                if (v8.ac != null) break block29;
            }
            this.ac = var7_5;
            this.ad = var9_6;
            return;
        }
        var11_7 = var7_5 - this.ac;
        var13_8 = var9_6 - this.ad;
        var15_9 = var11_7 * var11_7 + var13_8 * var13_8;
        
        this.ac = var7_5;
        this.ad = var9_6;
        if (var15_9 > 64.0) {
            return;
        }
    
        this.ab += Math.sqrt(var15_9);
        
        
        if (!(this.ab >= (double)this.P.f(new Object[0]))) return;
    
        v13 = (int)this.ab;
    
        var18_11 = var17_10 = v13;
        v15 = new Object[3];
        v15[2] = var4_3;
        v15[1] = (ClientAccessor22)LambdaMetafactory.metafactory(null, null, null, (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;, lambda$onPlayerTickBlocksWalked$0(int org.meteordev.starscript.Script java.lang.String int ), (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;)((int)var18_11);
        v15[0] = "BlocksWalked";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-6499019215179777882L, (long)var2_2);
        this.ab = 0.0;
        this.P.g(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void c(PlayerHelper2 playerHelper2) {
        String string;
        long l;
        block26: {
            int n;
            CallSite callSite;
            long l2;
            block24: {
                long l3;
                block25: {
                    LocalPlayer localPlayer;
                    block23: {
                        int n2;
                        block22: {
                            long l4 = l2 = bb ^ 0x9EA0DF4D2DDL;
                            l = l4 ^ 0x202702F7E057L;
                            l3 = l4 ^ 0xE5E507AFE48L;
                            callSite = ZkmStringPool.a("r", (long)-5828523136356192973L, (long)l2);
                            
                            n2 = this.af.isEmpty();
                            if (callSite == null) break block22;
                            if (n2 != 0) {
                                return;
                            }
                        
                            
                            n2 = this.G.a(new Object[0]);
                        
                        }
                        if (n2 <= 0) {
                            this.af.clear();
                            return;
                        }
                        
                        localPlayer = Spammer.l.player;
                        if (callSite == null) break block23;
                    
                        {
                            if (localPlayer == null) return;
                        }
                        localPlayer = Spammer.l.player;
                    }
                    
                    n = localPlayer.tickCount;
                    if (callSite == null) break block24;
                
                    {
                        if (n >= this.z.a(new Object[0])) break block25;
                        return;
                    }
                }
                
                Object[] objectArray = new Object[2];
                objectArray[1] = this.F.d(new Object[0]) * 1000.0;
                objectArray[0] = l3;
                n = this.W.a(objectArray) ? 1 : 0;
            
            }
            if (n == 0) {
                return;
            }
            String string2 = (String)this.af.pollFirst();
            
            string = string2;
            if (callSite == null) break block26;
            if (string == null) {
                return;
            }
        
            this.W.a(new Object[0]);
            this.F.e(new Object[0]);
            string = string2;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = string;
        ChatImpl.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(BlockHelper blockHelper) {
        int n;
        int n3;
        int n4;
        int n5;
        long l;
        long l2;
        block16: {
            LocalPlayer localPlayer;
            CallSite callSite;
            block15: {
                l2 = bb ^ 0x7963D5F525F9L;
                l = l2 ^ 0x6CB859196480L;
                callSite = ZkmStringPool.a("r", (long)6357004181405309463L, (long)l2);
                
                if (!this.Q.a().booleanValue()) {
                    return;
                }
            
                
                localPlayer = Spammer.l.player;
                if (callSite == null) break block15;
            
                {
                    if (localPlayer == null) return;
                }
                localPlayer = Spammer.l.player;
            }
            
            n5 = localPlayer.tickCount;
            n4 = this.z.a(new Object[0]);
            if (callSite == null) break block16;
            if (n5 < n4) {
                return;
            }
        
            
            n5 = ++this.ae;
            n4 = this.R.f(new Object[0]);
        
        }
        
        if (n5 < n4) return;
        n3 = this.ae;
    
        int n6 = n = n3;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n2) -> {
            long l = bb ^ 0x3AF6C3D8DC51L;
            long l2 = l ^ 0x81E519CA752L;
            Object[] objectArray = new Object[5];
            objectArray[4] = n6;
            objectArray[3] = n2;
            objectArray[2] = string;
            objectArray[1] = script;
            objectArray[0] = l2;
            return PlayerComponent2.h(objectArray);
        };
        objectArray[0] = "BlockCount";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6527595493787994110L, (long)l2);
        this.ae = 0;
        this.R.g(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(UuidHelper uuidHelper) {
        Spammer spammer;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = bb ^ 0x568A5C5E83D8L;
                l = l2 ^ 0x4351D0B2C2A1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-136882090326246346L, (long)l2);
                
                spammer = this;
                if (callSite == null) break block5;
            
                if (spammer.H.a().booleanValue()) break block6;
                return;
            }
            spammer = this;
        }
        UuidHelper uuidHelper2 = uuidHelper;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x6FFB9B5A6688L;
            long l2 = l ^ 0x3F045A6053E3L;
            Object[] objectArray = new Object[6];
            objectArray[5] = uuidHelper2.a(new Object[0]).toString();
            objectArray[4] = uuidHelper2.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l2;
            objectArray[1] = string;
            objectArray[0] = script;
            return PlayerComponent2.d(objectArray);
        };
        objectArray[0] = "PlayerJoin";
        ZkmStringPool.a("\u00fd", (Object)spammer, (Object)objectArray, (long)-236577047042383393L, (long)l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(UuidHelper2 uuidHelper2) {
        Spammer spammer;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = bb ^ 0x1521D9082DDDL;
                l = l2 ^ 0xFA55E46CA4L;
                CallSite callSite = ZkmStringPool.a("r", (long)5772754755091370547L, (long)l2);
                
                spammer = this;
                if (callSite == null) break block5;
            
                if (spammer.I.a().booleanValue()) break block6;
                return;
            }
            spammer = this;
        }
        UuidHelper2 uuidHelper22 = uuidHelper2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x332DF29A9F5FL;
            long l2 = l ^ 0x63D233A0AA34L;
            Object[] objectArray = new Object[6];
            objectArray[5] = uuidHelper22.a(new Object[0]).toString();
            objectArray[4] = uuidHelper22.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l2;
            objectArray[1] = string;
            objectArray[0] = script;
            return PlayerComponent2.d(objectArray);
        };
        objectArray[0] = "PlayerLeave";
        ZkmStringPool.a("\u00fd", (Object)spammer, (Object)objectArray, (long)5959038314594013146L, (long)l2);
    }

    @EventHandler
    private void a(BlockHelper3 blockHelper3) {
        Object object;
        long l;
        long l2;
        block5: {
            long l3;
            block6: {
                long l4 = l2 = bb ^ 0x25D23116BA2CL;
                l = l4 ^ 0x3009BDFAFB55L;
                l3 = l4 ^ 0xCD1C9D2FB5AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4040360884672559678L, (long)l2);
                
                object = this.J.a();
                if (callSite == null) break block5;
                if (object) break block6;
            
                return;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4257347019551740589L, (long)l2);
        
        }
        if (!object) {
            return;
        }
        BlockHelper3 blockHelper32 = blockHelper3;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x788053C1898L;
            long l2 = l ^ 0x54882FB78C65L;
            Object[] objectArray = new Object[6];
            objectArray[5] = blockHelper32.a(new Object[0]);
            objectArray[4] = blockHelper32.a(new Object[0]);
            objectArray[3] = l2;
            objectArray[2] = n;
            objectArray[1] = string;
            objectArray[0] = script;
            return PlayerComponent2.e(objectArray);
        };
        objectArray[0] = "BlockMined";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4232274011904600021L, (long)l2);
    }

    @EventHandler
    private void b(BlockHelper blockHelper) {
        Object object;
        long l;
        long l2;
        block5: {
            long l3;
            block6: {
                long l4 = l2 = bb ^ 0x18C2B028C828L;
                l = l4 ^ 0xD193CC48951L;
                l3 = l4 ^ 0x31C148EC895EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5338458539490019386L, (long)l2);
                
                object = this.K.a();
                if (callSite == null) break block5;
                if (object) break block6;
            
                return;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5265024204193751209L, (long)l2);
        
        }
        if (!object) {
            return;
        }
        BlockHelper blockHelper2 = blockHelper;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x16BF0C4EC112L;
            long l2 = l ^ 0x45BF26C555EFL;
            Object[] objectArray = new Object[6];
            objectArray[5] = blockHelper2.a(new Object[0]);
            objectArray[4] = blockHelper2.a(new Object[0]);
            objectArray[3] = l2;
            objectArray[2] = n;
            objectArray[1] = string;
            objectArray[0] = script;
            return PlayerComponent2.e(objectArray);
        };
        objectArray[0] = "BlockPlaced";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5239995181306910161L, (long)l2);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] var1_1) {
        block16: {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = Spammer.bb ^ var2_2;
                            var5_3 = this.L.a(new Object[0]);
                            var4_4 = ZkmStringPool.a("r", (long)5064251170507588712L, (long)var2_2);
                            
                            cfr_temp_0 = var5_3 - 1.0;
                            v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            if (var4_4 == null) break block12;
                        
                            if (v0 < 0) break block13;
                            return true;
                        }
                        cfr_temp_1 = var5_3 - 0.0;
                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    }
                    
                    v3 = var4_4;
                    if (var2_2 < 0L) ** GOTO lbl40
                    if (v3 == null) break block14;
                
                    if (v0 > 0) break block15;
                    return false;
                }
                cfr_temp_2 = this.X.nextDouble() - var5_3;
                v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            }
            
            v3 = var4_4;
lbl40:
            // 2 sources

            if (v3 == null) return (boolean)v0;
            if (v0 >= 0) break block16;
        
            v0 = (double)true;
            return (boolean)v0;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper2 var1_1) {
        block24: {
            block22: {
                block23: {
                    block20: {
                        block21: {
                            var2_2 = Spammer.bb ^ 129332782109090L;
                            var4_3 = var2_2 ^ 106082175635675L;
                            var6_4 = ZkmStringPool.a("r", (long)7810246003971993164L, (long)var2_2);
                            
                            if (!this.M.a().booleanValue()) {
                                return;
                            }
                        
                            
                            v1 /* !! */  = Spammer.l.player;
                            if (var6_4 == null) break block20;
                        
                            {
                                if (v1 /* !! */  == null) break block21;
                                ** if (var1_1.a((Object[])new Object[0]) != Spammer.l.player) goto lbl29
                            }
lbl28:
                            // 1 sources

                            return;
                        }
                        v1 /* !! */  = ClientComponent138.b.get(var1_1.a(new Object[0]).getScoreboardName());
                    }
                    var7_5 = (Integer)v1 /* !! */ ;
                    
                    v6 = var7_5;
                    if (var6_4 == null) break block22;
                
                    {
                        if (v6 != null) break block23;
                    }
                    v9 = 0;
                    break block24;
                }
                v6 = var7_5;
            }
            v9 = v6;
        }
        var10_7 = var8_6 = v9;
        var9_8 = var1_1;
        v10 = new Object[3];
        v10[2] = var4_3;
        v10[1] = (ClientAccessor22)LambdaMetafactory.metafactory(null, null, null, (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;, lambda$onTargetDeath$0(dev.boze.client.utils.EntityHelper2 int org.meteordev.starscript.Script java.lang.String int ), (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;)((EntityHelper2)var9_8, (int)var10_7);
        v10[0] = "TargetKilled";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)7984215041313387429L, (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(StringState2 stringState2) {
        Spammer spammer;
        long l;
        long l2;
        block5: {
            block6: {
                l2 = bb ^ 0xB0D69252089L;
                l = l2 ^ 0x1ED6E5C961F0L;
                CallSite callSite = ZkmStringPool.a("r", (long)6721886266386161511L, (long)l2);
                
                spammer = this;
                if (callSite == null) break block5;
            
                if (spammer.N.a().booleanValue()) break block6;
                return;
            }
            spammer = this;
        }
        StringState2 stringState22 = stringState2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0xED3C15FC2EDL;
            long l2 = l ^ 0x5E2C0065F786L;
            Object[] objectArray = new Object[6];
            objectArray[5] = "";
            objectArray[4] = stringState22.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l2;
            objectArray[1] = string;
            objectArray[0] = script;
            return PlayerComponent2.d(objectArray);
        };
        objectArray[0] = "FriendAdded";
        ZkmStringPool.a("\u00fd", (Object)spammer, (Object)objectArray, (long)6910456878262420110L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block75: {
            block74: {
                block76: {
                    block72: {
                        block70: {
                            block69: {
                                block68: {
                                    var5_2 = (String)var1_1[0];
                                    var2_3 = (ClientAccessor22)var1_1[1];
                                    var3_4 = (Long)var1_1[2];
                                    v0 = var3_4 = Spammer.bb ^ var3_4;
                                    var6_5 = v0 ^ 27946120501005L;
                                    var8_6 = v0 ^ 40073353365763L;
                                    var10_7 = v0 ^ 97198859960596L;
                                    var12_8 = v0 ^ 91609189597706L;
                                    var14_9 = v0 ^ 105312801495779L;
                                    var16_10 = v0 ^ 11042888554268L;
                                    var18_11 = v0 ^ 21439185685441L;
                                    var23_12 = ZkmStringPool.a("r", (long)5064554258496357479L, (long)var3_4);
                                    v1 = Spammer.l.player;
                                    {
                                        catch (Throwable v2) {
                                            throw ZkmStringPool.a("r", (Object)v2, (long)5013806918240069125L, (long)var3_4);
                                        }
                                        ** try [egrp 1[TRYBLOCK] [3 : 101->126)] { 
lbl21:
                                        // 1 sources

                                        if (v1 == null) return;
                                        v3 = Spammer.l.player;
                                    }
lbl24:
                                    // 1 sources

                                    catch (Throwable v4) {
                                        throw ZkmStringPool.a("r", (Object)v4, (long)5013806918240069125L, (long)var3_4);
                                    }
                                    v5 = v3.tickCount;
                                    {
                                        catch (Throwable v6) {
                                            throw ZkmStringPool.a("r", (Object)v6, (long)5013806918240069125L, (long)var3_4);
                                        }
                                        ** try [egrp 3[TRYBLOCK] [7 : 139->170)] { 
lbl32:
                                        // 1 sources

                                        if (v5 < this.z.a(new Object[0])) {
                                            return;
                                        }
                                    }
lbl35:
                                    // 1 sources

                                    catch (Throwable v7) {
                                        throw ZkmStringPool.a("r", (Object)v7, (long)5013806918240069125L, (long)var3_4);
                                    }
                                    v8 = new Object[2];
                                    v8[1] = this.F.d(new Object[0]) * 1000.0;
                                    v8[0] = var16_10;
                                    var24_13 = this.W.a(v8);
                                    var25_14 = this.G.a(new Object[0]);
                                    try {
                                        if (var24_13) break block68;
                                    }
                                    catch (Throwable v9) {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)5013806918240069125L, (long)var3_4);
                                    }
                                    try {
                                        if (var25_14 <= 0) break block68;
                                        v10 = this.af.size();
                                    }
                                    catch (Throwable v11) {
                                        throw ZkmStringPool.a("r", (Object)v11, (long)5013806918240069125L, (long)var3_4);
                                    }
                                    try {
                                        if (v10 >= var25_14) break block68;
                                        v12 = true;
                                        break block69;
                                    }
                                    catch (Throwable v13) {
                                        throw ZkmStringPool.a("r", (Object)v13, (long)5013806918240069125L, (long)var3_4);
                                    }
                                }
                                v12 = false;
                            }
                            var26_15 = v12;
                            try {
                                if (var24_13) break block70;
                            }
                            catch (Throwable v14) {
                                throw ZkmStringPool.a("r", (Object)v14, (long)5013806918240069125L, (long)var3_4);
                            }
                            if (!var26_15) {
                                return;
                            }
                        }
                        v15 = new Object[4];
                        v15[3] = var10_7;
                        v15[2] = ".txt";
                        v15[1] = var5_2;
                        v15[0] = GETFileHelper.c;
                        var27_16 = FileHelper3.a(v15);
                        try {
                            if (var27_16 == null) return;
                        }
                        catch (Throwable v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)5013806918240069125L, (long)var3_4);
                        }
                        try {
                            if (!var27_16.exists()) {
                                return;
                            }
                        }
                        catch (Throwable v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)5013806918240069125L, (long)var3_4);
                        }
                        var28_17 = new ArrayList<String>();
                        try {
                            var29_18 = new BufferedReader(new FileReader(var27_16));
                            try {
                                while ((var30_21 /* !! */  = var29_18.readLine()) != null) {
                                    try {
                                        try {
                                            v18 = var30_21 /* !! */ .isBlank();
                                        }
                                        catch (Throwable v19) {
                                            throw ZkmStringPool.a("r", (Object)v19, (long)5013806918240069125L, (long)var3_4);
                                        }
                                        if (v18) continue;
                                    }
                                    catch (Throwable v20) {
                                        throw ZkmStringPool.a("r", (Object)v20, (long)5013806918240069125L, (long)var3_4);
                                    }
                                    var28_17.add(var30_21 /* !! */ );
                                }
                            }
                            finally {
                                var29_18.close();
                            }
                        }
                        catch (Exception var29_19) {
                            return;
                        }
                        if (var28_17.isEmpty()) {
                            return;
                        }
                        var30_21 /* !! */  = (RandomSmartMode)this.D.a();
                        try {
                            if (var30_21 /* !! */  != RandomSmartMode.Random) break block72;
                        }
                        catch (Throwable v21) {
                            throw ZkmStringPool.a("r", (Object)v21, (long)5013806918240069125L, (long)var3_4);
                        }
                        var29_20 /* !! */  = this.X.nextInt(var28_17.size());
                        break block76;
                    }
                    try {
                        v22 /* !! */  = var30_21 /* !! */ ;
                        v23 = RandomSmartMode.Smart;
                    }
                    catch (Throwable v24) {
                        throw ZkmStringPool.a("r", (Object)v24, (long)5013806918240069125L, (long)var3_4);
                    }
                    if (v22 /* !! */  == v23) {
                        v25 = new Object[3];
                        v25[2] = var28_17.size();
                        v25[1] = var14_9;
                        v25[0] = this.Z.computeIfAbsent(var5_2, (Function<String, ArrayDeque>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$sendEventLine$0(java.lang.String ), (Ljava/lang/String;)Ljava/util/ArrayDeque;)());
                        var29_20 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)5170211077641203014L, (long)var3_4);
                    } else {
                        block73: {
                            var31_24 = this.Y.getOrDefault(var5_2, 0);
                            try {
                                if (var31_24 < var28_17.size()) break block73;
                            }
                            catch (Throwable v26) {
                                throw ZkmStringPool.a("r", (Object)v26, (long)5013806918240069125L, (long)var3_4);
                            }
                            var31_24 = 0;
                        }
                        var29_20 /* !! */  = var31_24;
                        this.Y.put(var5_2, var29_20 /* !! */  + 1);
                    }
                }
                var31_25 = (String)var28_17.get(var29_20 /* !! */ );
                try {
                    try {
                        if (!var24_13) break block74;
                    }
                    catch (Throwable v27) {
                        throw ZkmStringPool.a("r", (Object)v27, (long)5013806918240069125L, (long)var3_4);
                    }
                    this.W.a(new Object[0]);
                }
                catch (Throwable v28) {
                    throw ZkmStringPool.a("r", (Object)v28, (long)5013806918240069125L, (long)var3_4);
                }
                this.F.e(new Object[0]);
            }
            v29 = new Object[2];
            v29[1] = var31_25;
            v29[0] = var6_5;
            var32_26 = PlayerComponent2.a(v29);
            try {
                if (var32_26 == null) {
                    return;
                }
            }
            catch (Throwable v30) {
                throw ZkmStringPool.a("r", (Object)v30, (long)5013806918240069125L, (long)var3_4);
            }
            var33_27 = ZkmStringPool.a("\u00fd", (Object)var2_3, (Object)var32_26, (Object)var5_2, (int)(var29_20 /* !! */  + 1), (long)4794585586970693541L, (long)var3_4);
            try {
                if (var33_27 == null) return;
            }
            catch (Throwable v31) {
                throw ZkmStringPool.a("r", (Object)v31, (long)5013806918240069125L, (long)var3_4);
            }
            try {
                if (var33_27.isBlank()) {
                    return;
                }
            }
            catch (Throwable v32) {
                throw ZkmStringPool.a("r", (Object)v32, (long)5013806918240069125L, (long)var3_4);
            }
            v33 = new Object[2];
            v33[1] = var33_27;
            v33[0] = var12_8;
            try {
                try {
                    if (ChatImpl.a(v33)) break block75;
                }
                catch (Throwable v34) {
                    throw ZkmStringPool.a("r", (Object)v34, (long)5013806918240069125L, (long)var3_4);
                }
            }
            catch (Throwable v35) {
                try {
                    throw ZkmStringPool.a("r", (Object)v35, (long)5013806918240069125L, (long)var3_4);
                }
                catch (Throwable v36) {
                    throw ZkmStringPool.a("r", (Object)v36, (long)5013806918240069125L, (long)var3_4);
                }
            }
            {
                v37 = new Object[4];
                v37[0] = var29_20 /* !! */  + 1;
                v37[1] = var5_2;
                v37[2] = var33_27.length();
                v37[3] = var33_27.startsWith("/") != false ? 32500 : 256;
                var20_28 = v37;
                var21_29 = "Skipped line %d of '%s.txt' - too long (%d chars, max %d)";
                var22_30 = "Spammer";
            }
            v38 = new Object[4];
            v38[3] = var20_28;
            v38[2] = var21_29;
            v38[1] = var22_30;
            v38[0] = var18_11;
            ChatImpl.g(v38);
            return;
        }
        try {
            if (var24_13) {
                v39 = new Object[2];
                v39[1] = var8_6;
                v39[0] = var33_27;
                ChatImpl.b(v39);
                return;
            }
        }
        catch (Throwable v40) {
            try {
                throw ZkmStringPool.a("r", (Object)v40, (long)5013806918240069125L, (long)var3_4);
            }
            catch (Throwable v41) {
                throw ZkmStringPool.a("r", (Object)v41, (long)5013806918240069125L, (long)var3_4);
            }
        }
        this.af.addLast(var33_27);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] var1_1) {
        block35: {
            block36: {
                block34: {
                    block37: {
                        block32: {
                            block33: {
                                block30: {
                                    block31: {
                                        var4_2 = (ArrayDeque)var1_1[0];
                                        var2_3 = (Long)var1_1[1];
                                        var5_4 = (Integer)var1_1[2];
                                        var6_5 = (var2_3 = Spammer.bb ^ var2_3) ^ 9401046999594L;
                                        var8_6 = ZkmStringPool.a("r", (long)-6459376898721913740L, (long)var2_3);
                                        
                                        v0 = var5_4;
                                        if (var8_6 == null) break block30;
                                    
                                        {
                                            if (v0 > 0) break block31;
                                            return 0;
                                        }
                                    }
                                    
                                    v0 = (int)var4_2.isEmpty();
                                
                                }
                                
                                if (v0 != 0) {
                                    v4 = new Object[3];
                                    v4[2] = var5_4;
                                    v4[1] = var6_5;
                                    v4[0] = var4_2;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6606154375642968007L, (long)var2_3);
                                }
                            
                                var9_7 = (Integer)var4_2.pollLast();
                                
                                v6 = var9_7;
                                if (var8_6 == null) break block32;
                            
                                {
                                    if (v6 == null) break block33;
                                    v11 = var9_7;
                                    v12 = var8_6;
                                    if (var2_3 < 0L) ** GOTO lbl75
                                    if (v12 == null) break block34;
                                }
                                if (v11 < var5_4) break block37;
                            }
                            var4_2.clear();
                            v13 = new Object[3];
                            v13[2] = var5_4;
                            v13[1] = var6_5;
                            v13[0] = var4_2;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-6606154375642968007L, (long)var2_3);
                            v6 = (Integer)var4_2.pollLast();
                        }
                        var9_7 = v6;
                    }
                    v11 = var9_7;
                }
                
                v12 = var8_6;
lbl75:
                // 2 sources

                if (v12 == null) break block35;
            
                {
                    if (v11 != null) break block36;
                }
                return 0;
            }
            v11 = var9_7;
        }
        v16 = v11;
        return v16;
    }

    private void b(Object[] objectArray) {
        block6: {
            ArrayDeque arrayDeque = (ArrayDeque)objectArray[0];
            long l = (Long)objectArray[1];
            int n = (Integer)objectArray[2];
            l = bb ^ l;
            ArrayList<Integer> arrayList = new ArrayList<Integer>(n);
            int n2 = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)-107595978716955474L, (long)l);
            block2: while (n2 < n) {
                
                arrayList.add(n2);
                ++n2;
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            
            }
            Collections.shuffle(arrayList, this.X);
            arrayDeque.addAll(arrayList);
        }
    }

    /*
     * Exception decompiling
     */
    private static String a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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
     * Unable to fully structure code
     */
    private static void c(Object[] var0) {
        block15: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = Spammer.bb ^ var1_1) ^ 123008819001048L;
            if (GETFileHelper.c == null) ** GOTO lbl12
            {
                catch (Throwable v0) {
                    throw ZkmStringPool.a("r", (Object)v0, (long)1666032784652514447L, (long)var1_1);
                }
            }
            try {
                if (GETFileHelper.c.exists()) break block15;
lbl12:
                // 2 sources

                GETFileHelper.c.mkdirs();
            }
            catch (Throwable v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)1666032784652514447L, (long)var1_1);
            }
        }
        for (String var6_4 : Spammer.x) {
            var7_5 = new File(GETFileHelper.c, var6_4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mX.c>");
            try {
                if (var7_5.exists()) {
                    continue;
                }
            }
            catch (Throwable v2) {
                throw ZkmStringPool.a("r", (Object)v2, (long)1666032784652514447L, (long)var1_1);
            }
            try {
                var8_6 = new FileWriter(var7_5);
                try {
                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var6_4;
                    var8_6.write((String)ZkmStringPool.a("r", (Object)v3, (long)1488256071833425408L, (long)var1_1));
                    var8_6.write("\n");
                }
                finally {
                    var8_6.close();
                }
            }
            catch (Exception var8_7) {
                // empty catch block
            }
            if (var1_1 >= 0L) continue;
        }
    }

    private static /* synthetic */ ArrayDeque lambda$sendEventLine$0(String string) {
        return new ArrayDeque();
    }

    private static /* synthetic */ String lambda$onTargetDeath$0(EntityHelper2 entityHelper2, int n, Script script, String string, int n2) {
        long l = bb ^ 0x4951ADAB3191L;
        long l2 = l ^ 0x48D869C25F9EL;
        int n3 = (int)(l2 >>> 32);
        int n4 = (int)(l2 << 32 >>> 48);
        int n5 = (int)(l2 << 48 >>> 48);
        Object[] objectArray = new Object[8];
        objectArray[7] = n5;
        objectArray[6] = n;
        objectArray[5] = entityHelper2.a(new Object[0]);
        objectArray[4] = (int)((short)n4);
        objectArray[3] = n2;
        objectArray[2] = string;
        objectArray[1] = n3;
        objectArray[0] = script;
        return PlayerComponent2.f(objectArray);
    }

    private static /* synthetic */ String lambda$onPlayerTickBlocksWalked$0(int n, Script script, String string, int n2) {
        long l = bb ^ 0x40A8DA9BDAA2L;
        long l2 = l ^ 0x91858EDE9F5L;
        Object[] objectArray = new Object[5];
        objectArray[4] = n;
        objectArray[3] = n2;
        objectArray[2] = string;
        objectArray[1] = script;
        objectArray[0] = l2;
        return PlayerComponent2.g(objectArray);
    }

    static {
        bb = 26821233048304L;
        fb = new HashMap(13);
        x = Set.of("PlayerJoin", "PlayerLeave", "BlockMined", "BlockPlaced", "TargetKilled", "FriendAdded", "BlocksWalked", "BlockCount");
        y = new Spammer();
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

