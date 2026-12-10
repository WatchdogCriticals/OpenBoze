/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.entity.EntityTypeTest
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AutoCrystalMode;
import dev.boze.client.enums.BomberMode;
import dev.boze.client.enums.BomberSurroundPPMode;
import dev.boze.client.enums.CombinedMaxSelfDmgMode;
import dev.boze.client.enums.DistanceHealthMode3;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.SmartAlwaysMode;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.ClientAccessor27;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord23;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PlayerComponent1
implements MinecraftAccessor,
ClientAccessor2 {
    public static final ClientAccessor27 a;
    public final ToggleOption b;
    private final ModeOption c;
    private final ToggleOption d;
    public final KeybindSetting e;
    public final KeybindSetting f;
    private final ModeOption g;
    private final ToggleOption h;
    public final ToggleOption i;
    private final ToggleOption j;
    public final ToggleOption k;
    public final KeybindSetting m;
    public final ToggleOption n;
    public final ModeOption o;
    private final ModeOption p;
    private final ModeOption q;
    private final ValueSetting9 r;
    private final ValueSetting9 s;
    private final OptionBase[] t;
    public DataRecord23 u;
    public DataRecord23 v;
    private DataRecord23 w;
    private BlockPos x;
    public int y;
    public int z;
    public boolean A;
    private final ArrayList B;
    private static final long D;
    private static final Map G;

    public PlayerComponent1() {
        long l;
        long l2 = l = D ^ 0x6AB667D3E982L;
        long l3 = l2 ^ 0x2AC94ACA5154L;
        long l4 = l2 ^ 0x1F1C38790A93L;
        long l5 = l2 ^ 0x735C0187D82BL;
        long l6 = l2 ^ 0x5A3D47C31F6BL;
        long l7 = l2 ^ 0x3E2474AD59D7L;
        long l8 = l2 ^ 0x2450CCACD952L;
        long l9 = l2 ^ 0x6E4A7CFD288EL;
        this.b = new ToggleOption("AutoSelect", false, "Automatically selects blocks to mine");
        this.c = new ModeOption("Mode", SmartAlwaysMode.Smart, "Automatically selects blocks to mine\n - Smart: Selects a block when no good block is selected\n - Always: Always selects a block\n - Bind: Selects a block when you press the select bind (SelectBind)\n", l3, (OptionBase)this.b);
        this.d = new ToggleOption("Sticky", false, "Special option for AutoSelect Always with DoubleMine\nOnly select twice, then keep last mined position until player moves\n", l9, () -> {
            Object object;
            long l = D ^ 0x35A85424038L;
            long l2 = l ^ 0x226EDD4F730L;
            int n = (int)(l2 >>> 48);
            long l3 = l2 << 16 >>> 16;
            CallSite callSite = ZkmStringPool.a("r", (long)-6219310248170392874L, (long)l);
            
            if (this.c.a() != SmartAlwaysMode.Always) return false;
        
            {
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = (int)((char)n);
                object = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.D, (Object)objectArray, (long)-6279116836469326252L, (long)l);
                if (callSite == null) return object;
            }
            if (!object) return false;
            return 1;
        }, this.b);
        this.e = new KeybindSetting(l4, "Bind", ClientComponent113.a(new Object[0]), "The bind to toggle auto select (optional)", (OptionBase)this.b);
        this.f = new KeybindSetting("SelectBind", ClientComponent113.a(new Object[0]), l8, "The key to press to auto select a block", () -> {
            boolean bl;
            long l = D ^ 0x1578540273E2L;
            
            bl = this.c.a() == SmartAlwaysMode.Bind;
        
            return bl;
        }, this.b);
        this.g = new ModeOption("Sorting", DistanceHealthMode3.Distance, "How to sort the players", l3, (OptionBase)this.b);
        this.h = new ToggleOption("OnlySurrounded", false, l6, "Only auto selects blocks around players that are completely surrounded", (OptionBase)this.b);
        this.i = new ToggleOption("AntiBurrow", true, l6, "Auto select burrowed players' burrows\nIf they're burrowed in Bedrock, mines the block underneath if possible", (OptionBase)this.b);
        this.j = new ToggleOption("AvoidShared", false, l6, "Don't auto select blocks besides you", (OptionBase)this.b);
        this.k = new ToggleOption("CrystalBomber", false, "Bomb players with crystals from above\nThis will only work when:\n - AutoCrystal is enabled\n - Target is surrounded, regardless of OnlySurrounded\n");
        this.m = new KeybindSetting(l4, "Bind", ClientComponent113.a(new Object[0]), "The bind to toggle crystal bomber (optional)", (OptionBase)this.k);
        this.n = new ToggleOption("AirPlace", false, l6, "Air place obsidian", (OptionBase)this.k);
        this.o = new ModeOption("Priority", BomberSurroundPPMode.SurroundPP, "What to prioritise when both surround is minable and head is bombable\n - Bomber: Always bomb\n - SurroundPP: Only mine out pre-placeable Surrounds, bomb otherwise\n - Surround: Always mine surround\n", l3, (OptionBase)this.k);
        this.p = new ModeOption("Safety", AutoCrystalMode.Custom, "Which safety settings to use for bombing\n - Off: No safety checks (will bomb even if it kills you)\n - AutoCrystal: Use AutoCrystal's safety settings\n - Custom: Use custom safety settings\n", l3, (OptionBase)this.k);
        this.q = new ModeOption(l7, "Mode", CombinedMaxSelfDmgMode.Balance, "Safety mode for placing and breaking crystals\n - MaxSelfDmg: Don't place/break if self damage is above max self damage\n - Balance: Don't place/break if self damage is above target damage * balance\n - Combined: Use both\n", () -> {
            boolean bl;
            long l = D ^ 0x127F64CDF63FL;
            
            bl = this.p.a() == AutoCrystalMode.Custom;
        
            return bl;
        }, this.k);
        this.r = new ValueSetting9("MaxSelfDmg", 12.0f, 0.0f, 20.0f, 0.1f, "Maximum amount of self damage for placing/breaking crystals", () -> {
            Enum enum_;
            long l;
            block7: {
                l = D ^ 0x7174ECB63276L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2594389590585442152L, (long)l);
                
                enum_ = this.p.a();
                if (callSite == null) break block7;
            
                {
                    if (enum_ != AutoCrystalMode.Custom) return false;
                }
                enum_ = this.q.a();
            }
            
            if (enum_ == CombinedMaxSelfDmgMode.Balance) return false;
            return true;
        
        }, l5, this.k);
        this.s = new ValueSetting9("Balance", 1.0f, 0.0f, 1.0f, 0.05f, "Balance between self and target damage", () -> {
            Enum enum_;
            long l;
            block7: {
                l = D ^ 0x2ACE0C50CB47L;
                CallSite callSite = ZkmStringPool.a("r", (long)2508430033937889705L, (long)l);
                
                enum_ = this.p.a();
                if (callSite == null) break block7;
            
                {
                    if (enum_ != AutoCrystalMode.Custom) return false;
                }
                enum_ = this.q.a();
            }
            
            if (enum_ == CombinedMaxSelfDmgMode.MaxSelfDmg) return false;
            return true;
        
        }, l5, this.k);
        this.t = new OptionBase[]{this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s};
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = -1;
        this.z = 0;
        this.A = false;
        this.B = new ArrayList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l2 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l2 = D ^ l2) ^ 0x7A5A3E7589D7L;
            CallSite callSite = ZkmStringPool.a("r", (long)7944047823216489816L, (long)l2);
            
            if (!AutoMine.y) return;
        
            {
                localPlayer = PlayerComponent1.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = PlayerComponent1.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.AutoSelect @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private CombinedMaxSelfDmgMode a(Object[] objectArray) {
        Enum enum_;
        block5: {
            long l = (Long)objectArray[0];
            l = D ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)1201775758747552715L, (long)l);
            
            enum_ = this.p.a();
            if (callSite == null) return (CombinedMaxSelfDmgMode)enum_;
        
            if (enum_ != AutoCrystalMode.Custom) break block5;
            return (CombinedMaxSelfDmgMode)this.q.a();
        }
        enum_ = AutoCrystal.x.D.m.a();
        return (CombinedMaxSelfDmgMode)enum_;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        PlayerComponent1 playerComponent1;
        long l = (Long)objectArray[0];
        l = D ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-1028360358736155940L, (long)l);
        
        playerComponent1 = this;
        if (callSite == null) return playerComponent1.r.a(new Object[0]).floatValue();
    
        {
            if (playerComponent1.p.a() != AutoCrystalMode.Custom) return AutoCrystal.x.D.n.a(new Object[0]).floatValue();
        }
        playerComponent1 = this;
        return playerComponent1.r.a(new Object[0]).floatValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float b(Object[] objectArray) {
        PlayerComponent1 playerComponent1;
        long l = (Long)objectArray[0];
        l = D ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)3193515507967653687L, (long)l);
        
        playerComponent1 = this;
        if (callSite == null) return playerComponent1.s.a(new Object[0]).floatValue();
    
        {
            if (playerComponent1.p.a() != AutoCrystalMode.Custom) return AutoCrystal.x.D.o.a(new Object[0]).floatValue();
        }
        playerComponent1 = this;
        return playerComponent1.s.a(new Object[0]).floatValue();
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.t;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = D ^ l;
        this.x = null;
        this.y = -1;
        this.z = 0;
        this.v = null;
        this.w = null;
        this.B.clear();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7152018364270360425L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Entity entity;
        long l;
        block16: {
            int n;
            PlayerComponent1 playerComponent1;
            CallSite callSite;
            block15: {
                l = (Long)objectArray[0];
                l = D ^ l;
                callSite = ZkmStringPool.a("r", (long)866338445656184675L, (long)l);
                
                playerComponent1 = this;
                if (callSite == null) break block15;
            
                {
                    if (playerComponent1.x == null) return 1 != 0;
                }
                playerComponent1 = this;
            }
            
            n = playerComponent1.y;
            if (callSite == null) return n != 0;
        
            {
                if (n != -1) break block16;
            }
            return 1 != 0;
        }
        Entity entity2 = PlayerComponent1.l.level.getEntity(this.y);
        
        entity = entity2;
    
        {
            if (entity != null) return BlockPos.containing((Position)entity2.position()).equals((Object)this.x);
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    public int a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [41[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    public BlockHelper5 a(Object[] objectArray) {
        DataRecord23 dataRecord23;
        long l = (Long)objectArray[0];
        l = D ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)3167898765712289936L, (long)l);
        
        dataRecord23 = this.u;
        if (callSite == null) return ZkmStringPool.a("\u00fd", (Object)dataRecord23, (Object)((Object)BomberMode.Bomber), blockPos -> blockPos.equals((Object)this.u), (long)2965297122318559145L, (long)l);
    
        {
            if (dataRecord23 == null) return null;
        }
        dataRecord23 = this.u;
        return ZkmStringPool.a("\u00fd", (Object)dataRecord23, (Object)((Object)BomberMode.Bomber), blockPos -> blockPos.equals((Object)this.u), (long)2965297122318559145L, (long)l);
    }

    public void c(Object[] objectArray) {
        this.u = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHelper5 b(Object[] var1_1) {
        block199: {
            block198: {
                block188: {
                    block208: {
                        block196: {
                            block197: {
                                block195: {
                                    block194: {
                                        block192: {
                                            block207: {
                                                block193: {
                                                    block191: {
                                                        block190: {
                                                            block189: {
                                                                block206: {
                                                                    block204: {
                                                                        block205: {
                                                                            block187: {
                                                                                block186: {
                                                                                    block184: {
                                                                                        block185: {
                                                                                            block183: {
                                                                                                block178: {
                                                                                                    block180: {
                                                                                                        block179: {
                                                                                                            block202: {
                                                                                                                block203: {
                                                                                                                    block182: {
                                                                                                                        block181: {
                                                                                                                            block176: {
                                                                                                                                block177: {
                                                                                                                                    block200: {
                                                                                                                                        block201: {
                                                                                                                                            block175: {
                                                                                                                                                block174: {
                                                                                                                                                    block172: {
                                                                                                                                                        block173: {
                                                                                                                                                            var2_2 = (Long)var1_1[0];
                                                                                                                                                            v0 = var2_2 = PlayerComponent1.D ^ var2_2;
                                                                                                                                                            var4_3 = v0 ^ 130897832016578L;
                                                                                                                                                            var6_4 = v0 ^ 134313119708500L;
                                                                                                                                                            var8_5 = v0 ^ 44725935827530L;
                                                                                                                                                            var10_6 = v0 ^ 78969031125842L;
                                                                                                                                                            v1 = v0 ^ 16503610582601L;
                                                                                                                                                            var12_7 = (int)(v1 >>> 48);
                                                                                                                                                            var13_8 = v1 << 16 >>> 16;
                                                                                                                                                            var15_9 = v0 ^ 136464216977538L;
                                                                                                                                                            var17_10 = ZkmStringPool.a("r", (long)-519709031416781905L, (long)var2_2);
                                                                                                                                                            
                                                                                                                                                            v2 = this.b.a();
                                                                                                                                                            if (var17_10 == null) break block172;
                                                                                                                                                        
                                                                                                                                                            {
                                                                                                                                                                if (v2) break block173;
                                                                                                                                                            }
                                                                                                                                                            this.v = null;
                                                                                                                                                            this.z = 0;
                                                                                                                                                            return null;
                                                                                                                                                        }
                                                                                                                                                        
                                                                                                                                                        v2 = this.A;
                                                                                                                                                    
                                                                                                                                                    }
                                                                                                                                                    
                                                                                                                                                    if (!v2) break block174;
                                                                                                                                                
                                                                                                                                                    {
                                                                                                                                                        v9 = this;
                                                                                                                                                        v10 = var17_10;
                                                                                                                                                        if (var2_2 <= 0L) ** GOTO lbl60
                                                                                                                                                        if (v10 == null) break block175;
                                                                                                                                                        if (v9.c.a() != SmartAlwaysMode.Bind) break block174;
                                                                                                                                                    }
                                                                                                                                                    v11 = new Object[1];
                                                                                                                                                    v11[0] = var6_4;
                                                                                                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-442939124285321419L, (long)var2_2);
                                                                                                                                                }
                                                                                                                                                v9 = this;
                                                                                                                                            }
                                                                                                                                            
                                                                                                                                            v10 = var17_10;
lbl60:
                                                                                                                                            // 2 sources

                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                if (v10 == null) break block176;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl115
                                                                                                                                        
                                                                                                                                            {
                                                                                                                                                if (v9.v != null) break block177;
                                                                                                                                                v18 = this;
                                                                                                                                            }
                                                                                                                                            if (var17_10 == null || var2_2 <= 0L) break block200;
                                                                                                                                            if (v18.c.a() == SmartAlwaysMode.Always) break block201;
                                                                                                                                            v18 = this;
                                                                                                                                            if (var2_2 <= 0L) break block200;
                                                                                                                                            if (v18.c.a() != SmartAlwaysMode.Smart) return null;
                                                                                                                                        }
                                                                                                                                        v19 = new Object[1];
                                                                                                                                        v19[0] = var6_4;
                                                                                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-442939124285321419L, (long)var2_2);
                                                                                                                                        v18 = this;
                                                                                                                                    }
                                                                                                                                    
                                                                                                                                    v20 = v18.v;
                                                                                                                                    v21 = var17_10;
                                                                                                                                    if (var2_2 >= 0L) {
                                                                                                                                        if (v21 == null) break block178;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl177
                                                                                                                                
                                                                                                                                    {
                                                                                                                                        if (v20 == null) {
                                                                                                                                            return null;
                                                                                                                                        }
                                                                                                                                        break block179;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v9 = this;
                                                                                                                            }
                                                                                                                            
                                                                                                                            v10 = var17_10;
lbl115:
                                                                                                                            // 2 sources

                                                                                                                            if (v10 == null) break block180;
                                                                                                                        
                                                                                                                            {
                                                                                                                                if (v9.c.a() != SmartAlwaysMode.Always) break block179;
                                                                                                                                v29 = new Object[2];
                                                                                                                                v29[1] = var13_8;
                                                                                                                                v29[0] = (int)((char)var12_7);
                                                                                                                                v30 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AutoMine.x.D, (Object)v29, (long)-457935988608569555L, (long)var2_2);
                                                                                                                                if (var2_2 < 0L || var17_10 == null) break block181;
                                                                                                                            }
                                                                                                                            if (v30 /* !! */  == false) break block179;
                                                                                                                            v31 = this;
                                                                                                                            v32 = var17_10;
                                                                                                                            if (var2_2 <= 0L) break block202;
                                                                                                                            if (v32 == null) break block203;
                                                                                                                            v30 /* !! */  = (CallSite)v31.d.a();
                                                                                                                        }
                                                                                                                        
                                                                                                                        if (v30 /* !! */  == false) break block182;
                                                                                                                    
                                                                                                                        {
                                                                                                                            v9 = this;
                                                                                                                            if (var17_10 == null) break block180;
                                                                                                                            if (v9.z >= 2) break block179;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v31 = this;
                                                                                                                }
                                                                                                                v36 = new Object[2];
                                                                                                                v36[1] = true;
                                                                                                                v32 = v36;
                                                                                                                v36[0] = var15_9;
                                                                                                            }
                                                                                                            ZkmStringPool.a("\u00fd", (Object)v31, (Object)v32, (long)-302735350475077960L, (long)var2_2);
                                                                                                        }
                                                                                                        v9 = this;
                                                                                                    }
                                                                                                    v20 = v9.v;
                                                                                                }
                                                                                                
                                                                                                if (var2_2 <= 0L) break block183;
                                                                                                v21 = var17_10;
lbl177:
                                                                                                // 2 sources

                                                                                                if (v21 == null) break block183;
                                                                                            
                                                                                                {
                                                                                                    if (v20 == null) break block184;
                                                                                                }
                                                                                                v20 = this.v;
                                                                                            }
                                                                                            
                                                                                            v39 = v20.f;
                                                                                            if (var2_2 <= 0L || var17_10 == null) break block185;
                                                                                        
                                                                                            {
                                                                                                if (v39 == null) break block184;
                                                                                            }
                                                                                            v39 = this.v.f;
                                                                                        }
                                                                                        
                                                                                        v42 = new Object[2];
                                                                                        v42[1] = v39;
                                                                                        v42[0] = var8_5;
                                                                                        v43 /* !! */  = ZkmStringPool.a("r", (Object)v42, (long)-553535221697673591L, (long)var2_2);
                                                                                        if (var17_10 == null) break block186;
                                                                                        if (!v43 /* !! */ ) break block184;
                                                                                    
                                                                                        v43 /* !! */  = true;
                                                                                        break block186;
                                                                                    }
                                                                                    v43 /* !! */  = false;
                                                                                }
                                                                                var18_11 = v43 /* !! */ ;
                                                                                v45 = new Object[2];
                                                                                v45[1] = var10_6;
                                                                                v45[0] = false;
                                                                                var19_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)-509247460479922770L, (long)var2_2);
                                                                                
                                                                                v46 /* !! */  = var18_11;
                                                                                if (var2_2 < 0L || var17_10 == null) break block187;
                                                                                if (v46 /* !! */ ) {
                                                                                }
                                                                                ** GOTO lbl-1000
                                                                            
                                                                                v46 /* !! */  = var19_12;
                                                                            }
                                                                            
                                                                            if (!v46 /* !! */ ) break block188;
                                                                        
lbl-1000:
                                                                            // 2 sources

                                                                            {
                                                                                v55 = this.c.a();
                                                                                v56 = SmartAlwaysMode.Always;
                                                                                v57 = var17_10;
                                                                                if (var2_2 <= 0L) ** GOTO lbl289
                                                                                if (v57 == null) break block189;
                                                                                if (v55 != v56) ** GOTO lbl279
                                                                            }
                                                                            v58 = this;
                                                                            v59 = var17_10;
                                                                            if (var2_2 <= 0L) ** GOTO lbl277
                                                                            if (v59 == null || var2_2 < 0L) break block204;
                                                                            if (!v58.d.a().booleanValue()) break block205;
                                                                            v60 = this;
                                                                            if (var17_10 == null || var2_2 <= 0L) break block206;
                                                                            if (v60.z >= 2) ** GOTO lbl279
                                                                        }
                                                                        v58 = this;
                                                                    }
                                                                    
                                                                    v61 = new Object[1];
                                                                    v59 = v61;
                                                                    v61[0] = var6_4;
lbl277:
                                                                    // 2 sources

                                                                    ZkmStringPool.a("\u00fd", (Object)v58, (Object)v59, (long)-442939124285321419L, (long)var2_2);
                                                                    if (var2_2 < 0L || var17_10 != null) break block188;
lbl279:
                                                                    // 3 sources

                                                                    v60 = this;
                                                                
                                                                }
                                                                v55 = v60.c.a();
                                                                v56 = SmartAlwaysMode.Smart;
                                                            }
                                                            
                                                            v57 = var17_10;
lbl289:
                                                            // 2 sources

                                                            if (var2_2 > 0L) {
                                                                if (v57 == null) break block190;
                                                            }
                                                            ** GOTO lbl305
                                                        
                                                            {
                                                                if (v55 == v56) break block191;
                                                            }
                                                            v55 = this.c.a();
                                                            v56 = SmartAlwaysMode.Always;
                                                        }
                                                        
                                                        if (var2_2 <= 0L) break block192;
                                                        v57 = var17_10;
lbl305:
                                                        // 2 sources

                                                        if (v57 == null) break block192;
                                                    
                                                        {
                                                            if (v55 != v56) break block193;
                                                            v73 = this;
                                                        }
                                                        if (var17_10 == null || var2_2 < 0L) break block207;
                                                        if (!v73.d.a().booleanValue()) break block193;
                                                        v73 = this;
                                                        if (var2_2 <= 0L) break block207;
                                                        if (v73.z <= 1) break block193;
                                                    }
                                                    if (var19_12 == false) break block193;
                                                    v74 = new Object[1];
                                                    v74[0] = var6_4;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v74, (long)-442939124285321419L, (long)var2_2);
                                                    if (var2_2 < 0L || var17_10 != null) break block188;
                                                }
                                                v73 = this;
                                            }
                                            v55 = v73.c.a();
                                            v56 = SmartAlwaysMode.Smart;
                                        }
                                        
                                        if (v55 != v56) return null;
                                    
                                        {
                                            if (var18_11 != false) return null;
                                            v79 = this;
                                            if (var2_2 < 0L || var17_10 == null) break block194;
                                        }
                                        if (v79.x != null) return null;
                                        v79 = this;
                                    }
                                    
                                    v80 = v79.v;
                                    if (var2_2 <= 0L || var17_10 == null) break block195;
                                
                                    {
                                        if (v80 == null) break block196;
                                    }
                                    v80 = this.v;
                                }
                                
                                v83 = v80.f;
                                if (var17_10 == null) break block197;
                            
                                {
                                    if (v83 == null) break block196;
                                }
                                v83 = this.v.f;
                            }
                            v86 = v83.toShortString();
                            break block208;
                        }
                        v86 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.b>";
                    }
                    
                    v87 = new Object[2];
                    v87[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.b>" + v86 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.b>";
                    v87[0] = var4_3;
                    ZkmStringPool.a("r", (Object)v87, (long)-434847084322798356L, (long)var2_2);
                    this.v = null;
                    v88 = new Object[1];
                    v88[0] = var6_4;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v88, (long)-442939124285321419L, (long)var2_2);
                    if (var2_2 > 0L && var17_10 == null) {
                        return null;
                    }
                
                }
                
                v90 = this.v;
                v91 = var17_10;
                if (var2_2 > 0L) {
                    if (v91 == null) break block198;
                }
                ** GOTO lbl434
            
                {
                    if (v90 == null) return null;
                }
                v90 = this.v;
            }
            
            v91 = var17_10;
lbl434:
            // 2 sources

            if (v91 == null) return ZkmStringPool.a("\u00fd", (Object)v90, (Function<BlockPos, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, contains(java.lang.Object ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Boolean;)((ArrayList)this.B), (long)-495332576077182009L, (long)var2_2);
        
            {
                if (v90.f != null) break block199;
                return null;
            }
        }
        this.B.add(this.v.f);
        v90 = this.v;
        return ZkmStringPool.a("\u00fd", (Object)v90, (Function<BlockPos, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, contains(java.lang.Object ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Boolean;)((ArrayList)this.B), (long)-495332576077182009L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHelper5 c(Object[] var1_1) {
        block51: {
            block50: {
                block49: {
                    block53: {
                        block48: {
                            block46: {
                                block47: {
                                    block45: {
                                        block52: {
                                            block43: {
                                                block44: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var4_3 = (var2_2 = PlayerComponent1.D ^ var2_2) ^ 140271751145265L;
                                                    var6_4 = ZkmStringPool.a("r", (long)-7985286406360643000L, (long)var2_2);
                                                    
                                                    v0 = this;
                                                    if (var6_4 == null) break block43;
                                                
                                                    {
                                                        if (!v0.b.a().booleanValue()) break block44;
                                                        v4 = this.i.a();
                                                        if (var2_2 <= 0L) break block45;
                                                    }
                                                    if (v4) break block52;
                                                }
                                                v0 = this;
                                            }
                                            v0.w = null;
                                            return null;
                                        }
                                        
                                        v5 = this;
                                        v6 = var6_4;
                                        if (var2_2 >= 0L) {
                                            if (v6 == null) break block46;
                                            v4 = v5.A;
                                        }
                                        ** GOTO lbl68
                                    
                                    }
                                    
                                    if (!v4) break block47;
                                
                                    {
                                        v12 = this.c.a();
                                        v13 = SmartAlwaysMode.Bind;
                                        if (var2_2 < 0L) break block48;
                                        if (v12 != v13) break block47;
                                    }
                                    v14 = new Object[1];
                                    v14[0] = var4_3;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-7971187475833740622L, (long)var2_2);
                                    break block53;
                                }
                                v5 = this;
                            }
                            
                            if (var2_2 <= 0L) break block49;
                            v6 = var6_4;
lbl68:
                            // 2 sources

                            if (v6 == null) break block49;
                            v12 = v5.c.a();
                            v13 = SmartAlwaysMode.Bind;
                        
                        }
                        
                        if (v12 != v13) {
                            v16 = new Object[1];
                            v16[0] = var4_3;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-7971187475833740622L, (long)var2_2);
                        }
                    
                    }
                    v5 = this;
                }
                
                v18 = v5.w;
                v19 = var6_4;
                if (var2_2 >= 0L) {
                    if (v19 == null) break block50;
                }
                ** GOTO lbl104
            
                {
                    if (v18 == null) return null;
                }
                v18 = this.w;
            }
            
            v19 = var6_4;
lbl104:
            // 2 sources

            if (v19 == null) return ZkmStringPool.a("\u00fd", (Object)v18, (Function<BlockPos, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, contains(java.lang.Object ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Boolean;)((ArrayList)this.B), (long)-8014376998540090848L, (long)var2_2);
        
            {
                if (v18.f != null) break block51;
                return null;
            }
        }
        this.B.add(this.w.f);
        v18 = this.w;
        return ZkmStringPool.a("\u00fd", (Object)v18, (Function<BlockPos, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, contains(java.lang.Object ), (Lnet/minecraft/core/BlockPos;)Ljava/lang/Boolean;)((ArrayList)this.B), (long)-8014376998540090848L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        boolean bl;
        block33: {
            long l;
            long l2;
            block30: {
                block31: {
                    boolean bl2;
                    boolean bl3;
                    boolean bl4;
                    block32: {
                        block29: {
                            Entity entity;
                            block28: {
                                Entity entity2;
                                block27: {
                                    int n;
                                    PlayerComponent1 playerComponent1;
                                    bl4 = (Boolean)objectArray[0];
                                    l2 = (Long)objectArray[1];
                                    l = (l2 = D ^ l2) ^ 0x2DD2F021F2FAL;
                                    CallSite callSite = ZkmStringPool.a("r", (long)9200534873427911880L, (long)l2);
                                    
                                    playerComponent1 = this;
                                
                                    {
                                        if (playerComponent1.x == null) return false;
                                    }
                                    
                                    n = this.y;
                                
                                    {
                                        if (n != -1) break block27;
                                    }
                                    return false;
                                }
                                entity = PlayerComponent1.l.level.getEntity(this.y);
                                
                                entity2 = entity;
                            
                                {
                                    if (entity2 != null) break block28;
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8969741033788658392L, (long)l2);
                                this.w = null;
                                this.v = null;
                                this.B.clear();
                                return true;
                            }
                            BlockPos blockPos = BlockPos.containing((Position)entity.position());
                            
                            if (blockPos.equals((Object)this.x)) break block29;
                        
                            bl3 = true;
                            break block32;
                        }
                        bl3 = false;
                    }
                    bl = bl3;
                    
                    bl2 = bl;
                
                    {
                        if (!bl2) return bl;
                        if (l2 < 0L) break block30;
                        if (!bl4) break block31;
                    }
                    this.w = null;
                    if (l2 <= 0L) break block33;
                    break block30;
                }
                this.v = null;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8969741033788658392L, (long)l2);
        }
        this.B.clear();
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        block10: {
            block11: {
                l2 = (Long)objectArray[0];
                l = (l2 = D ^ l2) ^ 0x628BC2541FE7L;
                callSite = ZkmStringPool.a("r", (long)-7067120997098043766L, (long)l2);
                
                object = this.k.a();
                if (callSite == null) break block10;
            
                {
                    if (object) break block11;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.c>";
                objectArray2[0] = l;
                ZkmStringPool.a("r", (Object)objectArray2, (long)-7146639317681561143L, (long)l2);
                return false;
            }
            object = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-7003383481603868845L, (long)l2);
        }
        
        if (callSite == null) return object;
    
        {
            if (object) return true;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.c>";
        objectArray3[0] = l;
        ZkmStringPool.a("r", (Object)objectArray3, (long)-7146639317681561143L, (long)l2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        CallSite callSite;
        AABB aABB;
        long l;
        long l2;
        long l3;
        Player player;
        long l4;
        block23: {
            Object object;
            CallSite callSite2;
            block21: {
                block22: {
                    l4 = (Long)objectArray[0];
                    player = (Player)objectArray[1];
                    long l5 = l4 = D ^ l4;
                    l3 = l5 ^ 0x1B7555ABE40L;
                    l2 = l5 ^ 0x377583D6C0ABL;
                    l = l5 ^ 0x7C709FC4E771L;
                    long l6 = l5 ^ 0x6635C7964D92L;
                    callSite2 = ZkmStringPool.a("r", (long)4344823387509155629L, (long)l4);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4518787532363152808L, (long)l4);
                    if (callSite2 == null) break block21;
                
                    {
                        if (object != false) break block22;
                        return false;
                    }
                }
                object = PlayerComponent1.l.level.noCollision(player.getBoundingBox());
            }
            
            if (callSite2 == null) return (boolean)object;
        
            {
                if (object != false) break block23;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l4)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
            objectArray3[0] = l3;
            ZkmStringPool.a("r", (Object)objectArray3, (long)4428562748280832110L, (long)l4);
            object = false;
            return (boolean)object;
        }
        BlockPos blockPos = BlockPos.containing((double)player.getX(), (double)player.getY(), (double)player.getZ());
        BlockPos blockPos2 = blockPos.above(2);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = blockPos2;
        if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)objectArray4, (long)4355214233235381421L, (long)l4) == false) {
            block24: {
                boolean bl;
                aABB = new AABB(blockPos2.above());
                
                bl = PlayerComponent1.l.level.getEntities(EntityTypeTest.forClass(EndCrystal.class), aABB, endCrystal -> true).isEmpty();
            
                {
                    if (!bl) break block24;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l4)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + blockPos2.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
                objectArray5[0] = l3;
                ZkmStringPool.a("r", (Object)objectArray5, (long)4428562748280832110L, (long)l4);
                return false;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + blockPos2.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
            objectArray6[0] = l3;
            ZkmStringPool.a("r", (Object)objectArray6, (long)4428562748280832110L, (long)l4);
        }
        aABB = new Vec3((double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 1.0, (double)blockPos2.getZ() + 0.5);
        Object[] objectArray7 = new Object[5];
        objectArray7[4] = player;
        objectArray7[3] = aABB;
        objectArray7[2] = l2;
        objectArray7[1] = blockPos;
        objectArray7[0] = blockPos2;
        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)4394725478619590905L, (long)l4);
        
        callSite = callSite3;
    
        {
            if (callSite != false) return (boolean)callSite3;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>" + (String)((Object)ZkmStringPool.a("\u00fd", (Object)player.getName(), (long)4419333835005704291L, (long)l4)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.d>";
        objectArray8[0] = l3;
        ZkmStringPool.a("r", (Object)objectArray8, (long)4428562748280832110L, (long)l4);
        return (boolean)callSite3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        double d;
        double d2;
        long l;
        long l2;
        BlockPos blockPos;
        block21: {
            AutoCrystal autoCrystal;
            ClientAccessor27 clientAccessor27;
            long l3;
            long l4;
            long l5;
            long l6;
            long l7;
            LivingEntity livingEntity;
            Vec3 vec3;
            block20: {
                double d3;
                long l8;
                block19: {
                    double d4;
                    blockPos = (BlockPos)objectArray[0];
                    BlockPos blockPos2 = (BlockPos)objectArray[1];
                    l2 = (Long)objectArray[2];
                    vec3 = (Vec3)objectArray[3];
                    livingEntity = (LivingEntity)objectArray[4];
                    long l9 = l2 = D ^ l2;
                    l7 = l9 ^ 0x29EEB23CD56FL;
                    l = l9 ^ 0x33CB861492DEL;
                    l6 = l9 ^ 0x4E030C4EEC4DL;
                    l5 = l9 ^ 0x7BC35E80D0B1L;
                    l4 = l9 ^ 0x606A55E450DCL;
                    l8 = l9 ^ 0x591FA7EC0D5AL;
                    l3 = l9 ^ 0x1330A33D849BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)1213117177218255795L, (long)l2);
                    
                    if (livingEntity == null) {
                        return false;
                    }
                
                    
                    if (l2 <= 0L) return true;
                    if (this.p.a() == AutoCrystalMode.Off) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>";
                        objectArray2[0] = l;
                        ZkmStringPool.a("r", (Object)objectArray2, (long)1291222646851153136L, (long)l2);
                        return true;
                    }
                
                    BlockPos blockPos4 = blockPos2;
                    BlockPos blockPos5 = blockPos;
                    clientAccessor27 = (dataRecord, blockPos3) -> {
                        float f;
                        BlockState blockState;
                        long l;
                        block13: {
                            CallSite callSite;
                            block12: {
                                l = D ^ 0x7DB6BFAF3201L;
                                blockState = PlayerComponent1.l.level.getBlockState(blockPos3);
                                callSite = ZkmStringPool.a("r", (long)-2627308684397117201L, (long)l);
                                
                                float f2 = blockState.getBlock().getExplosionResistance() - 600.0f;
                                f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                                if (callSite == null) break block12;
                            
                                {
                                    if (f < 0) return null;
                                }
                                f = (float)blockPos3.equals((Object)blockPos5);
                            }
                            
                            if (callSite == null) break block13;
                        
                            {
                                if (f != false) return null;
                            }
                            f = (float)blockPos3.equals((Object)blockPos4);
                        }
                        
                        if (f == false) return blockState.getCollisionShape((BlockGetter)PlayerComponent1.l.level, blockPos3).clip(dataRecord.bD(), dataRecord.bE(), blockPos3);
                        return null;
                    
                    };
                    autoCrystal = AutoCrystal.x;
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l4;
                    objectArray3[1] = PlaceFullMode.Break;
                    objectArray3[0] = PlayerComponent1.l.player;
                    Object[] objectArray4 = new Object[5];
                    objectArray4[4] = clientAccessor27;
                    objectArray4[3] = l7;
                    objectArray4[2] = vec3;
                    objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)autoCrystal.af, (Object)objectArray3, (long)1426778620708324175L, (long)l2);
                    objectArray4[0] = PlayerComponent1.l.player;
                    d2 = ClientComponent91.a(objectArray4);
                    
                    double d5 = d2 + 2.0 - (double)(PlayerComponent1.l.player.getHealth() + PlayerComponent1.l.player.getAbsorptionAmount());
                    d4 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                    if (callSite == null) return (boolean)d4;
                
                    {
                        if (d4 < 0) break block19;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d2) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", Float.valueOf(PlayerComponent1.l.player.getHealth() + PlayerComponent1.l.player.getAbsorptionAmount())) + ")";
                    objectArray5[0] = l;
                    ZkmStringPool.a("r", (Object)objectArray5, (long)1291222646851153136L, (long)l2);
                    d4 = 0.0;
                    return (boolean)d4;
                }
                
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l6;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)1331108423383273390L, (long)l2) == CombinedMaxSelfDmgMode.Balance) break block20;
            
                {
                    d3 = d2;
                }
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l8;
                if (d3 > (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)1288558139487057717L, (long)l2)) {
                    Object[] objectArray8 = new Object[1];
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l8;
                    objectArray8[0] = Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)1288558139487057717L, (long)l2));
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l6;
                    String string = String.valueOf(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)1331108423383273390L, (long)l2));
                    String string2 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", objectArray8);
                    String string3 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d2);
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string + ")";
                    objectArray11[0] = l;
                    ZkmStringPool.a("r", (Object)objectArray11, (long)1291222646851153136L, (long)l2);
                    return false;
                }
            }
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = l4;
            objectArray12[1] = PlaceFullMode.Break;
            objectArray12[0] = livingEntity;
            Object[] objectArray13 = new Object[5];
            objectArray13[4] = clientAccessor27;
            objectArray13[3] = l7;
            objectArray13[2] = vec3;
            objectArray13[1] = ZkmStringPool.a("\u00fd", (Object)autoCrystal.af, (Object)objectArray12, (long)1426778620708324175L, (long)l2);
            objectArray13[0] = livingEntity;
            d = ClientComponent91.a(objectArray13);
            
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = d;
            objectArray14[1] = l3;
            objectArray14[0] = d2;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)1377732211969523166L, (long)l2) != false) break block21;
        
            Object[] objectArray15 = new Object[1];
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l5;
            objectArray15[0] = Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)1320928351745174962L, (long)l2));
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = l6;
            String string = String.valueOf(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)1331108423383273390L, (long)l2));
            String string4 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", objectArray15);
            String string5 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d);
            String string6 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d2);
            Object[] objectArray18 = new Object[2];
            objectArray18[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string6 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string + ")";
            objectArray18[0] = l;
            ZkmStringPool.a("r", (Object)objectArray18, (long)1291222646851153136L, (long)l2);
            return false;
        }
        String string = blockPos.toShortString();
        String string7 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d);
        String string8 = String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>", d2);
        Object[] objectArray19 = new Object[2];
        objectArray19[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string8 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string7 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oE.e>" + string;
        objectArray19[0] = l;
        ZkmStringPool.a("r", (Object)objectArray19, (long)1291222646851153136L, (long)l2);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        int n;
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l2 = l = D ^ l;
        long l3 = l2 ^ 0x583AFFEB84E3L;
        long l4 = l2 ^ 0x6DFAAD25B81FL;
        CallSite callSite = ZkmStringPool.a("r", (long)8681758779817173789L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8851572416396076800L, (long)l) == CombinedMaxSelfDmgMode.MaxSelfDmg) return 1 != 0;
    
        {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            double d3 = d - d2 * (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8861667275739366684L, (long)l);
            n = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
            if (callSite == null) return n != 0;
        }
        if (n > 0) return 0 != 0;
        return 1 != 0;
    }

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = D ^ l) ^ 0x33C687C69E3L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = false;
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2113022840047673383L, (long)l);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        var3_2 = (Long)var1_1[0];
        var2_3 = (Boolean)var1_1[1];
        v0 = var3_2 = PlayerComponent1.D ^ var3_2;
        var5_4 = v0 ^ 11713964454912L;
        var7_5 = v0 ^ 13930583735092L;
        var9_6 = v0 ^ 27420092701930L;
        var11_7 = v0 ^ 5165188288531L;
        var14_8 = BlockPos.containing((Position)PlayerComponent1.l.player.position());
        var15_9 = new HashSet<BlockPos>(Arrays.asList(new BlockPos[]{var14_8.north(), var14_8.south(), var14_8.east(), var14_8.west()}));
        var16_10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7292681663498451682L, (long)var3_2).iterator();
        var13_11 = ZkmStringPool.a("r", (long)7241478653633281816L, (long)var3_2);
        block109: while (true) {
            v1 /* !! */  = var16_10.hasNext();
            block110: while (v1 /* !! */ ) {
                block173: {
                    block169: {
                        block160: {
                            block174: {
                                block151: {
                                    block140: {
                                        block139: {
                                            block138: {
                                                var17_12 = (AbstractClientPlayer)var16_10.next();
                                                var18_13 = var17_12.blockPosition();
                                                
                                                v2 = this.h.a();
                                                if (var3_2 < 0L) break block138;
                                                v3 = var13_11;
lbl23:
                                                // 4 sources

                                                while (true) {
                                                    if (v3 == null) break;
                                                    if (!v2) break block139;
                                                    ** GOTO lbl30
                                                    break;
                                                }
                                            
                                            }
                                            
                                            if (!v2 && var13_11 != null) continue block109;
                                        
                                        }
                                        v8 = new Object[2];
                                        v8[1] = var9_6;
                                        v8[0] = var17_12.position();
                                        var19_14 = ClientComponent94.a(v8);
                                        var20_15 = null;
                                        var21_16 = 1.7976931348623157E308;
                                        for (BlockPos var24_18 : var19_14) {
                                            block150: {
                                                block149: {
                                                    block148: {
                                                        block147: {
                                                            block146: {
                                                                block144: {
                                                                    block145: {
                                                                        block143: {
                                                                            block141: {
                                                                                block142: {
                                                                                    
                                                                                    v9 = new Object[3];
                                                                                    v9[2] = var15_9;
                                                                                    v9[1] = var24_18;
                                                                                    v9[0] = var11_7;
                                                                                    v10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)7283043562652076883L, (long)var3_2);
                                                                                    v3 = var13_11;
                                                                                    if (var3_2 < 0L) ** GOTO lbl23
                                                                                    if (var3_2 > 0L) {
                                                                                        if (v3 == null) break block140;
                                                                                        v11 = var13_11;
                                                                                    }
                                                                                    if (v11 == null) break block141;
                                                                                    ** GOTO lbl71
                                                                                
                                                                                    if (var3_2 > 0L) continue;
                                                                                }
                                                                                v14 = var2_3;
                                                                            }
                                                                            
                                                                            if (!v14 || this.v == null) break block143;
                                                                            ** GOTO lbl85
                                                                        
                                                                        }
                                                                        v20 = var24_18;
                                                                    }
                                                                    v16 = v20.below();
                                                                }
                                                                var25_19 = v16;
                                                                var26_21 = PlayerComponent1.l.level.getBlockState(var25_19).getBlock();
                                                                
                                                                v21 = var26_21;
                                                                v22 = Blocks.OBSIDIAN;
                                                                if (var13_11 == null) break block146;
                                                                if (v21 == v22) break block147;
                                                                ** GOTO lbl118
                                                            
                                                            }
                                                            if (v21 != v22) continue;
                                                        }
                                                        var27_22 = Direction.getNearest((int)(var24_18.getX() - var18_13.getX()), (int)(var24_18.getY() - var18_13.getY()), (int)(var24_18.getZ() - var18_13.getZ()), null);
                                                        
                                                        if (var27_22 == null) {
                                                            continue;
                                                        }
                                                    
                                                        var28_25 = var24_18.relative(var27_22);
                                                        
                                                        if (!PlayerComponent1.l.level.isEmptyBlock(var28_25)) {
                                                            continue;
                                                        }
                                                    
                                                        var29_26 = var28_25.below();
                                                        var30_27 = PlayerComponent1.l.level.getBlockState(var29_26).getBlock();
                                                        
                                                        v27 = var30_27;
                                                        v28 = Blocks.OBSIDIAN;
                                                        if (var13_11 == null) break block148;
                                                        if (v27 == v28) break block149;
                                                        ** GOTO lbl151
                                                    
                                                    }
                                                    if (v27 != v28) continue;
                                                }
                                                var31_28 = ClientComponent102.a(new Object[]{PlayerComponent1.l.player}).distanceToSqr((double)var24_18.getX() + 0.5, (double)var24_18.getY() + 0.5, (double)var24_18.getZ() + 0.5);
                                                
                                                v31 = var31_28;
                                                if (var13_11 == null || !(v31 < var21_16)) break block150;
                                            
                                                var20_15 = new DataRecord23(var24_18, false);
                                                v31 = var21_16 = var31_28;
                                            }
                                            if (var13_11 != null) continue;
                                        }
                                        
                                        if (var3_2 > 0L && var20_15 != null) {
                                            this.v = var20_15;
                                            this.x = BlockPos.containing((Position)var17_12.position());
                                            this.y = var17_12.getId();
                                            return;
                                        }
                                    
                                        
                                        v34 = this;
                                        if (var3_2 < 0L || var13_11 == null) break block151;
                                        v35 = new Object[2];
                                        v35[1] = var17_12;
                                        v35[0] = var5_4;
                                        v36 = ZkmStringPool.a("\u00fd", (Object)v34, (Object)v35, (long)7241965870252910998L, (long)var3_2);
                                    
                                    }
                                    if (v36 == false) break block174;
                                    v34 = this;
                                }
                                
                                if (v34.o.a() == BomberSurroundPPMode.SurroundPP) {
                                    continue block109;
                                }
                            
                            }
                            var23_17 = var19_14.iterator();
                            while (var23_17.hasNext()) {
                                block159: {
                                    block158: {
                                        block157: {
                                            block155: {
                                                block156: {
                                                    block154: {
                                                        block152: {
                                                            block153: {
                                                                var24_18 = (BlockPos)var23_17.next();
                                                                
                                                                block175: {
                                                                    v39 = new Object[3];
                                                                    v39[2] = var15_9;
                                                                    v39[1] = var24_18;
                                                                    v39[0] = var11_7;
                                                                    v10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v39, (long)7283043562652076883L, (long)var3_2);
                                                                    v3 = var13_11;
                                                                    if (var3_2 < 0L) ** GOTO lbl23
                                                                    if (var3_2 < 0L) break block175;
                                                                    if (v3 == null) ** GOTO lbl301
                                                                    v40 = var13_11;
                                                                }
                                                                if (v40 == null) break block152;
                                                                ** GOTO lbl222
                                                            
                                                                if (var3_2 >= 0L) continue;
                                                            }
                                                            v43 = var2_3;
                                                        }
                                                        
                                                        if (!v43 || this.v == null) break block154;
                                                        ** GOTO lbl236
                                                    
                                                    }
                                                    v49 = var24_18;
                                                }
                                                v45 = v49.below();
                                            }
                                            var25_19 = v45;
                                            var26_21 = PlayerComponent1.l.level.getBlockState(var25_19).getBlock();
                                            
                                            v50 = var26_21;
                                            v51 = Blocks.OBSIDIAN;
                                            if (var13_11 == null) break block157;
                                            if (v50 == v51) break block158;
                                            ** GOTO lbl269
                                        
                                        }
                                        if (v50 != v51) continue;
                                    }
                                    var27_23 = ClientComponent102.a(new Object[]{PlayerComponent1.l.player}).distanceToSqr((double)var24_18.getX() + 0.5, (double)var24_18.getY() + 0.5, (double)var24_18.getZ() + 0.5);
                                    
                                    v54 = var27_23;
                                    if (var13_11 == null || !(v54 < var21_16)) break block159;
                                
                                    var20_15 = new DataRecord23(var24_18, false);
                                    v54 = var21_16 = var27_23;
                                }
                                if (var13_11 != null) continue;
                            }
                            
                            if (var3_2 > 0L) {
                                if (var20_15 == null) break block160;
                                this.v = var20_15;
                                this.x = BlockPos.containing((Position)var17_12.position());
                                this.y = var17_12.getId();
                            }
                            return;
                        
                        }
                        var23_17 = var19_14.iterator();
                        while (true) {
                            block168: {
                                block167: {
                                    block166: {
                                        block164: {
                                            block165: {
                                                block163: {
                                                    block161: {
                                                        block162: {
                                                            v57 = var23_17.hasNext();
lbl301:
                                                            // 2 sources

                                                            if (!v57) break;
                                                            var24_18 = (BlockPos)var23_17.next();
                                                            
                                                            block176: {
                                                                v58 = new Object[3];
                                                                v58[2] = var15_9;
                                                                v58[1] = var24_18;
                                                                v58[0] = var11_7;
                                                                v59 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)7283043562652076883L, (long)var3_2);
                                                                v60 = var13_11;
                                                                if (var3_2 < 0L) break block176;
                                                                if (v60 == null) ** GOTO lbl400
                                                                v60 = var13_11;
                                                            }
                                                            if (v60 == null) break block161;
                                                            ** GOTO lbl320
                                                        
                                                            if (var3_2 >= 0L) continue;
                                                        }
                                                        v63 = var2_3;
                                                    }
                                                    
                                                    if (!v63 || this.v == null) break block163;
                                                    ** GOTO lbl334
                                                
                                                }
                                                v69 = var24_18;
                                            }
                                            v65 = v69.below();
                                        }
                                        var25_19 = v65;
                                        var26_21 = PlayerComponent1.l.level.getBlockState(var25_19).getBlock();
                                        
                                        v70 = var26_21;
                                        v71 = Blocks.OBSIDIAN;
                                        if (var13_11 == null) break block166;
                                        if (v70 == v71) break block167;
                                        ** GOTO lbl367
                                    
                                    }
                                    if (v70 != v71) continue;
                                }
                                var27_24 = ClientComponent102.a(new Object[]{PlayerComponent1.l.player}).distanceToSqr((double)var24_18.getX() + 0.5, (double)var24_18.getY() + 0.5, (double)var24_18.getZ() + 0.5);
                                
                                v74 = var27_24;
                                if (var13_11 == null || !(v74 < var21_16)) break block168;
                            
                                var20_15 = new DataRecord23(var24_18, false);
                                v74 = var21_16 = var27_24;
                            }
                            if (var13_11 == null) break;
                        }
                        
                        if (var3_2 >= 0L) {
                            if (var20_15 == null) break block169;
                            this.v = var20_15;
                            this.x = BlockPos.containing((Position)var17_12.position());
                            this.y = var17_12.getId();
                        }
                        return;
                    
                    }
                    var23_17 = var19_14.iterator();
                    while (true) {
                        block172: {
                            block170: {
                                block171: {
                                    v59 /* !! */  = var23_17.hasNext();
lbl400:
                                    // 2 sources

                                    if (!v59 /* !! */ ) break;
                                    var24_18 = (BlockPos)var23_17.next();
                                    v77 = new Object[3];
                                    v77[2] = var15_9;
                                    v77[1] = var24_18;
                                    v77[0] = var11_7;
                                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v77, (long)7283043562652076883L, (long)var3_2);
                                    if (var13_11 == null) continue block110;
                                    
                                    v3 = var13_11;
                                    if (var3_2 > 0L) ** break;
                                    ** continue;
                                    if (v3 == null) break block170;
                                    if (v1 /* !! */ ) break block171;
                                
                                    if (var3_2 >= 0L) continue;
                                }
                                v79 = var2_3;
                            }
                            
                            if (!v79 || this.v == null) break block172;
                            ** GOTO lbl434
                        
                        }
                        var25_20 = ClientComponent102.a(new Object[]{PlayerComponent1.l.player}).distanceToSqr((double)var24_18.getX() + 0.5, (double)var24_18.getY() + 0.5, (double)var24_18.getZ() + 0.5);
                        
                        if (!(var25_20 < var21_16)) continue;
                    
                        var20_15 = new DataRecord23(var24_18, false);
                        var21_16 = var25_20;
                    }
                    
                    if (var3_2 >= 0L) {
                        if (var20_15 == null) break block173;
                        this.v = var20_15;
                        this.x = BlockPos.containing((Position)var17_12.position());
                        this.y = var17_12.getId();
                    }
                    return;
                
                }
                if (var13_11 == null) break block109;
                continue block109;
            }
            break;
        }
    }

    /*
     * Exception decompiling
     */
    private void f(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    private List a(Object[] objectArray) {
        return PlayerComponent1.l.level.players().stream().filter(abstractClientPlayer -> {
            Object object;
            CallSite callSite;
            long l;
            block25: {
                long l2;
                block24: {
                    block23: {
                        AbstractClientPlayer abstractClientPlayer2;
                        long l3;
                        block22: {
                            long l4 = l = D ^ 0x490C19E42FE4L;
                            l2 = l4 ^ 0x58AA388C9D2AL;
                            l3 = l4 ^ 0x57E2427AEB32L;
                            callSite = ZkmStringPool.a("r", (long)-4148703587956089590L, (long)l);
                            
                            abstractClientPlayer2 = abstractClientPlayer;
                            if (callSite == null) break block22;
                        
                            {
                                if (abstractClientPlayer2 == PlayerComponent1.l.player) return false;
                            }
                            abstractClientPlayer2 = abstractClientPlayer;
                        }
                        
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l3;
                        objectArray[0] = abstractClientPlayer2;
                        object = ZkmStringPool.a("r", (Object)objectArray, (long)-4074403080340622383L, (long)l);
                        if (callSite == null) break block23;
                    
                        {
                            if (object != false) return false;
                        }
                        object = abstractClientPlayer instanceof RemotePlayerSubclass;
                    }
                    
                    if (callSite == null) break block24;
                
                    {
                        if (object != false) return false;
                    }
                    double d = (double)abstractClientPlayer.distanceTo((Entity)PlayerComponent1.l.player) - (AutoMine.x.D.j.a(new Object[0]) + 2.5);
                    object = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                }
                
                if (callSite == null) break block25;
            
                {
                    if (object > 0) return false;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = abstractClientPlayer;
                objectArray[0] = l2;
                object = ZkmStringPool.a("r", (Object)objectArray, (long)-4287023383348323531L, (long)l);
            }
            
            if (callSite == null) return (boolean)object;
            if (object == 0) return false;
            return 1 != 0;
        
        }).filter(abstractClientPlayer -> {
            boolean bl;
            long l = D ^ 0x2493EE64220BL;
            
            bl = PlayerComponent1.l.level.getBlockState(BlockPos.containing((Position)abstractClientPlayer.position())).getBlock() != Blocks.BEDROCK;
        
            return bl;
        }).sorted(Comparator.comparingDouble(abstractClientPlayer -> {
            long l = D ^ 0x6BF67D4FB0F3L;
            
            if (this.g.a() == DistanceHealthMode3.Distance) {
                return abstractClientPlayer.distanceTo((Entity)PlayerComponent1.l.player);
            }
        
            return abstractClientPlayer.getHealth();
        })).toList();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        Object object;
        long l;
        BlockPos blockPos;
        long l2;
        block12: {
            boolean bl;
            l2 = (Long)objectArray[0];
            blockPos = (BlockPos)objectArray[1];
            Set set = (Set)objectArray[2];
            l = (l2 = D ^ l2) ^ 0x5002019F8ADBL;
            CallSite callSite = ZkmStringPool.a("r", (long)1754406918820774718L, (long)l2);
            
            object = this.j.a();
            if (callSite == null) return object;
        
            {
                if (!object) break block12;
                bl = set.contains(blockPos);
            }
            if (bl) {
                return false;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = blockPos;
        objectArray2[0] = l;
        object = ZkmStringPool.a("r", (Object)objectArray2, (long)1783436488828053016L, (long)l2);
        return object;
    }

    private static /* synthetic */ boolean lambda$updateBomber$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        D = 5537565043765L;
        long l = D ^ 0x4083D696CD04L;
        G = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[5], (long)2601303791143481276L, (long)l);
        a = (dataRecord, blockPos) -> {
            float f;
            BlockState blockState;
            long l;
            block7: {
                block8: {
                    l = D ^ 0x5070FF48E2DL;
                    blockState = PlayerComponent1.l.level.getBlockState(blockPos);
                    CallSite callSite = ZkmStringPool.a("r", (long)7468538398054923459L, (long)l);
                    
                    float f2 = blockState.getBlock().getExplosionResistance() - 600.0f;
                    f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                    if (callSite == null) break block7;
                
                    if (f >= 0) break block8;
                    return null;
                }
                f = (float)blockPos.equals((Object)AutoMine.x.B.v);
            }
            
            if (f == false) return blockState.getCollisionShape((BlockGetter)PlayerComponent1.l.level, blockPos).clip(dataRecord.bD(), dataRecord.bE(), blockPos);
            return null;
        
        };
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

