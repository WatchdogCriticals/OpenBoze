/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AngleClosestMode3;
import dev.boze.client.enums.DistanceFOVMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class CrystalAssist
extends Module {
    public static final CrystalAssist x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ModeOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting2 D;
    private final SliderOption E;
    private final ToggleOption F;
    private final SliderOption G;
    private final RangeSliderOption H;
    private final SliderOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ValueSetting2 L;
    private final ModeOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final Comparator P;
    private final LongState16 Q;
    private final ConcurrentHashMap R;
    private static final long S;
    private static final Map V;
    private static final long Z;

    public CrystalAssist() {
        long l = S ^ 0x2EEA04EFB10FL;
        long l2 = l ^ 0x3756227DABC4L;
        super("CrystalAssist", "Assists in targeting crystals", HudGraphMode.Legit, l2);
        this.y = new ToggleOption("AntiSuicide", true, "Try to avoid aiming at crystals that may kill you");
        this.z = new ToggleOption("OnlyOwn", false, "Only aim at crystals that you placed");
        this.A = new ModeOption("AimPoint", AngleClosestMode3.Closest, "Aim point to use");
        this.B = new ToggleOption("StopOverCrystal", false, "Stop assisting when looking at crystal");
        this.C = new ToggleOption("OnlyWhenClicking", true, "Only assist when clicking attack key");
        this.D = new ValueSetting2("Ticks", 5, 1, 40, 1, "Ticks to assist for after clicking", this.C::a);
        this.E = new SliderOption("Range", 3.0, 1.0, 7.0, 0.1, "Range to target crystals within");
        this.F = new ToggleOption("ThroughWalls", false, "Target through walls");
        this.G = new SliderOption("BoxScale", 0.95, 0.1, 1.0, 0.01, "Scale of the box to target within\nLower value = smaller effective hitbox to aim at\n");
        this.H = new RangeSliderOption("Speed", new double[]{1.0, 2.0}, 0.1, 10.0, 0.1, "Assist speed");
        this.I = new SliderOption("MaxDelta", 5.0, 0.01, 10.0, 0.02, "Max mouse delta change per poll");
        this.J = new ToggleOption("DontResist", false, "Don't resist mouse movement in opposite directions");
        this.K = new ToggleOption("Vertical", true, "Assist vertical rotation");
        this.L = new ValueSetting2("FOV", 180, 1, 180, 1, "Maximum FOV to target within");
        this.M = new ModeOption("Priority", DistanceFOVMode3.Distance, "The priority to target crystals with");
        this.N = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.O = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.P = Comparator.comparing(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        this.Q = new LongState16();
        this.R = new ConcurrentHashMap();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        Object object;
        Packet packet;
        CallSite callSite;
        long l;
        block10: {
            l = S ^ 0x68DB6988E619L;
            callSite = ZkmStringPool.a("r", (long)4265878172909552281L, (long)l);
            if (this.z.a() == false) return;
            Packet packet2 = moduleState11.c;
            
            packet = packet2;
            if (callSite != false) break block10;
        
            {
                if (!(packet instanceof ServerboundUseItemOnPacket)) return;
            }
            packet = packet2;
        }
        ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
        
        object = CrystalAssist.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)4314009382983535665L, (long)l)).getItem();
        if (callSite != false) return;
    
        {
            if (object != Items.END_CRYSTAL) return;
        }
        object = this.R.put(ZkmStringPool.a("\u00fd", (Object)serverboundUseItemOnPacket, (long)4069843763892987069L, (long)l).getBlockPos(), System.currentTimeMillis());
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            boolean bl;
            block6: {
                long l = S ^ 0x699EDBBFFC92L;
                CallSite callSite = ZkmStringPool.a("r", (long)2429816093681571858L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                
                bl = this.z.a();
                if (callSite != false) break block5;
                if (bl) break block6;
            
                return;
            }
            bl = this.R.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l2 = S ^ 0x34B9A21CE42AL;
                        CallSite callSite = ZkmStringPool.a("r", (long)4107333413886345386L, (long)l2);
                        
                        long l3 = System.currentTimeMillis() - (Long)entry.getValue() - Z;
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (callSite != false) break block2;
                        if (l <= 0) break block3;
                    
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState4 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [40[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = S ^ 0x708767CC469AL;
                l = l2 ^ 0x7F95E1A9CF8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7433442983580505401L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.N.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7473681842150667278L, (long)l2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        int n;
        long l;
        long l2;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            CallSite callSite;
            block24: {
                block23: {
                    Packet packet;
                    long l3;
                    block22: {
                        long l4 = l2 = S ^ 0x1474726C4D78L;
                        l = l4 ^ 0x630A4BBA971AL;
                        l3 = l4 ^ 0x264206CB5A67L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)-7839220975556075227L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.O.a().booleanValue();
                    if (callSite == false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite == false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-7920805167420661876L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = CrystalAssist.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-8014968255457256088L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7806355513558269936L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Entity a(Object[] var1_1) {
        block19: {
            block20: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (var2_2 = CrystalAssist.S ^ var2_2) ^ 77525620196658L;
                var7_4 = new ArrayList<E>();
                var6_5 = ZkmStringPool.a("r", (long)5225321541322322222L, (long)var2_2);
                var8_6 = CrystalAssist.l.level.entitiesForRendering().iterator();
                block15: while (true) {
                    v0 /* !! */  = var8_6.hasNext();
                    while (v0 /* !! */ ) {
                        block26: {
                            block24: {
                                block25: {
                                    block22: {
                                        block23: {
                                            block21: {
                                                v1 = (Entity)var8_6.next();
                                                if (var2_2 <= 0L) break block19;
                                                var9_7 = v1;
                                                
                                                v2 = this;
                                                if (var2_2 <= 0L || var6_5 != false) break block20;
                                            
                                                {
                                                    v5 = new Object[2];
                                                    v5[1] = var4_3;
                                                    v5[0] = var9_7;
                                                    v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v2, (Object)v5, (long)5318079024289963455L, (long)var2_2);
                                                    v7 = var6_5;
                                                    if (var2_2 <= 0L) ** GOTO lbl37
                                                    if (v7 != false) break block21;
                                                }
                                                if (v6 /* !! */  == false && var2_2 > 0L) continue block15;
                                                cfr_temp_0 = (double)var9_7.distanceTo((Entity)CrystalAssist.l.player) - (this.E.a(new Object[0]) + 1.0);
                                                v6 /* !! */  = (CallSite)(cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                                            }
                                            
                                            v7 = var6_5;
lbl37:
                                            // 2 sources

                                            if (var2_2 > 0L) {
                                                if (v7 != false) break block22;
                                                if (v6 /* !! */  <= 0) break block23;
                                            }
                                            ** GOTO lbl50
                                        
                                            if (var2_2 > 0L) continue block15;
                                        }
                                        v6 /* !! */  = (CallSite)this.F.a();
                                    }
                                    
                                    v7 = var6_5;
lbl50:
                                    // 2 sources

                                    if (v7 != false) break block24;
                                
                                    {
                                        if (v6 /* !! */  != false) break block25;
                                        v0 /* !! */  = CrystalAssist.l.player.hasLineOfSight(var9_7);
                                        ** if (var2_2 < 0L) goto lbl-1000
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        if (!v0 /* !! */  && var2_2 >= 0L) continue block15;
                                    }
lbl-1000:
                                    // 1 sources

                                    {
                                        break block26;
                                    }
                                }
                                v6 /* !! */  = (CallSite)var7_4.add(var9_7);
                            }
                            v0 /* !! */  = var6_5;
                        }
                        if (var2_2 <= 0L) continue;
                        if (v0 /* !! */ ) break block15;
                        continue block15;
                    }
                    break;
                }
                v2 = var7_4.stream().min(this.P).orElse(null);
            }
            v1 = (Entity)v2;
        }
        return v1;
    }

    private ClientComponent11 a(Object[] objectArray) {
        return new ClientComponent11((Entity)CrystalAssist.l.player);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] var1_1) {
        block16: {
            block15: {
                var2_2 = (Entity)var1_1[0];
                var3_3 = (Long)var1_1[1];
                var5_4 = (var3_3 = CrystalAssist.S ^ var3_3) ^ 51342681383468L;
                var7_5 = ZkmStringPool.a("r", (long)1573525941435230150L, (long)var3_3);
                
                v0 = var2_2 instanceof EndCrystal;
                if (var7_5 == false) return v0;
                if (v0 == false) return false;
            
                var8_6 = (EndCrystal)var2_2;
                
                if (this.y.a().booleanValue()) {
                }
                break block15;
            
                v3 = new Object[3];
                v3[2] = var8_6.position();
                v3[1] = var5_4;
                v3[0] = CrystalAssist.l.player;
                var9_7 = ClientComponent91.c(v3);
                
                cfr_temp_0 = var9_7 - (double)(CrystalAssist.l.player.getHealth() + CrystalAssist.l.player.getAbsorptionAmount());
                v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                v5 = var7_5;
                if (var3_3 < 0L) ** GOTO lbl46
                if (v5 == false) break block16;
            
                if (v4 < 0) break block15;
                return false;
            }
            v4 = this.z.a().booleanValue();
        }
        
        v5 = var7_5;
lbl46:
        // 2 sources

        if (v5 == false) return (boolean)v4;
    
        if (v4 == 0) return (boolean)1;
        return this.R.containsKey(var8_6.blockPosition().below());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        S = 121476508932871L;
        V = new HashMap(13);
        long l = S ^ 0x7FBC3BE35E2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8663037514693201758L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new CrystalAssist();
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

