/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ClientHelper9;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.PacketHelper3;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState15;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraBoost
extends Module {
    public static final ElytraBoost x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ValueSetting2 A;
    private final ToggleOption B;
    public final SliderOption C;
    public final SliderOption D;
    private final ToggleOption E;
    private final ValueSetting9 F;
    private final ValueSetting9 G;
    private final ValueSetting9 H;
    public final PacketHelper3 I;
    private float J;
    private int K;
    private float L;
    private final LongState16 M;
    private int N;
    private final LongState16 O;
    private boolean P;
    private static final long Q;
    private static final Map T;

    public ElytraBoost() {
        long l;
        long l2 = l = Q ^ 0x149EC0DC5509L;
        long l3 = l2 ^ 0x5C9A782E3C4BL;
        long l4 = l2 ^ 0x1EDF5A1DE75BL;
        long l5 = l2 ^ 0x35ED82E3E656L;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        super("ElytraBoost", "ElytraFly alternative for stricter servers", HudGraphMode.Movement, l4);
        this.y = new ToggleOption("AutoTakeoff", false, "Take off automatically");
        this.z = new ToggleOption("UseTimer", true, l3, "Use timer while taking off", (OptionBase)this.y);
        this.A = new ValueSetting2(n, (short)n2, "Delay", 5, (char)n3, 0, 20, 1, "Tick delay for taking off", this.y);
        this.B = new ToggleOption("AutoBoost", false, "Automatically boost even when not holding W");
        this.C = new SliderOption("Factor", 1.0, 0.0, 10.0, 0.1, "Boost factor");
        this.D = new SliderOption("MaxSpeed", 1.8, 0.1, 10.0, 0.1, "Max speed");
        this.E = new ToggleOption("YControl", false, "Control Y level with keys, not mouse\nUseful for AFK flight in Overworld/End\nAutoBoost is highly recommended for this\n");
        this.F = new ValueSetting9("UpSpeed", 1.0f, 0.1f, 3.0f, 0.1f, "Upwards speed", this.E::a);
        this.G = new ValueSetting9("DownSpeed", 1.0f, 0.1f, 3.0f, 0.1f, "Downwards speed", this.E::a);
        this.H = new ValueSetting9("Glide", 0.5f, 0.0f, 5.0f, 0.1f, "Glide speed\nAt higher values, makes you go down over time\nIn exchange for higher cruise speed\n", this.E::a);
        this.I = new PacketHelper3(this);
        this.J = -420.0f;
        this.K = -1;
        this.L = -420.0f;
        this.M = new LongState16();
        this.N = 0;
        this.O = new LongState16();
        this.P = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block18: {
            long l;
            long l2;
            block19: {
                boolean bl;
                block20: {
                    l2 = (Long)objectArray[0];
                    long l3 = l2;
                    long l4 = l3 ^ 0x6DC56EF633CEL;
                    l = l3 ^ 0x381B8E4619D2L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-452416080885410232L, (long)l2);
                    
                    if (callSite == null) break block18;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        if (!ClientComponent80.a(objectArray2)) break block19;
                        bl = ElytraBoost.l.player.onGround();
                        if (l2 <= 0L) break block20;
                    }
                    if (!bl) break block19;
                    if (l2 <= 0L) break block18;
                    bl = this.y.a();
                }
                
                if (bl) {
                    ElytraBoost.l.player.jumpFromGround();
                }
            
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this.I, (Object)objectArray3, (long)-289836012006219540L, (long)l2);
        }
    }

    @Override
    public void l() {
        long l = Q ^ 0x907ED0A721EL;
        long l2 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l2;
        ModuleHelper5.b(objectArray);
        this.N = 0;
        ZkmStringPool.a("\u00fd", (Object)this.I, (Object)new Object[0], (long)323433184692669225L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        block39: {
            block40: {
                block38: {
                    block36: {
                        block37: {
                            block35: {
                                block34: {
                                    v0 = var2_2 = ElytraBoost.Q ^ 10015027557838L;
                                    var4_3 = v0 ^ 34350413274708L;
                                    var6_4 = v0 ^ 44873933408840L;
                                    var8_5 = v0 ^ 107257094140581L;
                                    var10_6 = v0 ^ 137502948876372L;
                                    var12_7 = v0 ^ 35499302484248L;
                                    var14_8 = ZkmStringPool.a("r", (long)-9205651285929562162L, (long)var2_2);
                                    
                                    v1 = new Object[1];
                                    v1[0] = var6_4;
                                    v2 = ClientComponent80.a(v1);
                                    if (var14_8 == null) break block34;
                                    if (!v2) {
                                        return;
                                    }
                                
                                    
                                    v2 = this.I.b;
                                
                                }
                                
                                if (v2) break block35;
                                v5 = this.I;
                            
                                v7 = new Object[1];
                                v7[0] = var10_6;
                                ZkmStringPool.a("\u00fd", (Object)v5, (Object)v7, (long)-9044337752435680918L, (long)var2_2);
                            }
                            
                            v8 = ElytraBoost.l.player;
                            if (var14_8 == null) break block36;
                        
                            {
                                if (v8.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA) break block37;
                                v12 = new Object[1];
                                v12[0] = var8_5;
                                ** if (ZkmStringPool.a("r", (Object)v12, (long)-9076408715867140405L, (long)var2_2) != false) goto lbl55
                            }
lbl54:
                            // 1 sources

                            return;
                        }
                        v8 = ElytraBoost.l.player;
                    }
                    v13 = v8.isFallFlying();
                    
                    if (var14_8 == null) break block38;
                
                    {
                        if (v13 == false) return;
                    }
                    v16 = new Object[2];
                    v16[1] = this;
                    v16[0] = var4_3;
                    ModuleHelper5.b(v16);
                    v13 = this.B.a();
                }
                
                if (var14_8 == null) break block39;
            
                {
                    if (v13) break block40;
                    if (ElytraBoost.l.options.keyUp.isDown() == false) return;
                }
            }
            v13 = ElytraBoost.l.player.isUsingItem();
        }
        
        if (v13 != false) return;
        v21 = new Object[1];
        v21[0] = var12_7;
        ZkmStringPool.a("\u00fd", (Object)this.I, (Object)v21, (long)-8984044491888592546L, (long)var2_2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block9: {
            block8: {
                ElytraBoost elytraBoost;
                long l = Q ^ 0x4B5BE294E7ACL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7900238788063855188L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                
                elytraBoost = this;
                if (callSite == null) break block8;
            
                {
                    if (elytraBoost.J == -420.0f) break block9;
                }
                clientComponent5.f = this.J;
                clientComponent5.a(new Object[0]);
                elytraBoost = this;
            }
            elytraBoost.J = -420.0f;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=35)
    public void a(ModuleState15 var1_1) {
        block53: {
            block52: {
                v0 = var2_2 = ElytraBoost.Q ^ 101795773336217L;
                var4_3 = v0 ^ 13192054843491L;
                var6_4 = v0 ^ 137846507468063L;
                var8_5 = v0 ^ 858351013468L;
                var10_6 = v0 ^ 51222972346371L;
                var12_7 = v0 ^ 123516755360960L;
                var14_8 = v0 ^ 70604194705044L;
                var16_9 = ZkmStringPool.a("r", (long)-4654011292350361447L, (long)var2_2);
                
                v1 = this.E.a();
            
                {
                    if (v1 == false) return;
                }
                v4 = new Object[1];
                v4[0] = var6_4;
                
                
                if (ClientComponent80.a(v4) == false) return;
            
                v6 = ElytraBoost.l.player.isFallFlying();
            
                
                if (!v6) {
                    return;
                }
            
                
                
                if (this.K != ElytraBoost.l.player.tickCount) break block52;
            
            
                {
                    cfr_temp_0 = this.L - -420.0f;
                    v12 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                }
                
                if (v12 != false) {
                    var1_1.e = this.L;
                    var1_1.a(new Object[0]);
                    this.J = this.L;
                    return;
                }
            
            }
            var17_10 = 0.0f;
            var18_11 = 1.7976931348623157E308;
            v14 = new Object[1];
            v14[0] = var10_6;
            var20_12 = ClientComponent107.b(v14);
            for (var21_13 = -10.0f; var21_13 <= 10.0f; var21_13 += 0.1f) {
                var22_15 = ElytraBoost.l.player.getDeltaMovement();
                for (var23_16 = 0; var23_16 < 40; ++var23_16) {
                    v15 = new Object[5];
                    v15[4] = var4_3;
                    v15[3] = var20_12;
                    v15[2] = Float.valueOf(var21_13);
                    v15[1] = Float.valueOf(ElytraBoost.l.player.getYRot());
                    v15[0] = var22_15;
                    var22_15 = ClientHelper9.a(v15);
                    
                    continue;
                
                }
                
                if (!(Math.abs(var22_15.y) < var18_11)) continue;
            
                var17_10 = var21_13;
                var18_11 = Math.abs(var22_15.y);
            }
            var17_10 += this.H.a(new Object[0]).floatValue();
            
            if (ElytraBoost.l.options.keyShift.isDown()) {
            }
            ** GOTO lbl100
        
            var17_10 = 25.0f * this.G.a(new Object[0]).floatValue();
            
            break block53;
lbl100:
            // 1 sources

            v19 = ElytraBoost.l.options.keyUp.isDown();
        
            
            
            if (!v19) ** GOTO lbl119
        
        
            {
                if (!this.B.a().booleanValue()) ** GOTO lbl119
            }
            var17_10 += 5.0f * this.G.a(new Object[0]).floatValue();
            
            break block53;
lbl119:
            // 2 sources

            v24 = ElytraBoost.l.options.keyDown.isDown();
        
            
            if (v24) {
            }
            ** GOTO lbl132
        
            var17_10 -= 5.0f * this.F.a(new Object[0]).floatValue();
            
            break block53;
lbl132:
            // 1 sources

            v27 = ElytraBoost.l.options.keyJump.isDown();
        
            if (v27) {
                var17_10 = -25.0f * this.F.a(new Object[0]).floatValue();
            }
        }
        var21_14 = new ClientComponent11((Entity)ElytraBoost.l.player);
        var22_15 = new ClientComponent11(ElytraBoost.l.player.getYRot(), var17_10);
        v29 = new Object[2];
        v29[1] = 1.0;
        v29[0] = var22_15;
        v30 = new Object[1];
        v30[0] = var8_5;
        var22_15 = var21_14.f(v29).b(v30);
        var23_17 = var22_15.h(new Object[]{var21_14});
        v31 = new Object[2];
        v31[1] = var23_17;
        v31[0] = var12_7;
        var24_18 = ClientComponent11.a(v31);
        var25_19 = var23_17;
        var26_20 = 3.4028234663852886E38;
        var28_21 = var24_18;
        var29_22 = var28_21.length;
        var30_23 = 0;
        while (true) {
            block54: {
                if (var30_23 >= var29_22) {
                    var1_1.e = var25_19.b(new Object[0]);
                    var1_1.a(new Object[0]);
                    this.J = var25_19.b(new Object[0]);
                    this.K = ElytraBoost.l.player.tickCount;
                    this.L = var25_19.b(new Object[0]);
                    return;
                }
                var31_24 = var28_21[var30_23];
                v32 = new Object[3];
                v32[2] = var31_24;
                v32[1] = var21_14;
                v32[0] = var14_8;
                var32_25 = ClientComponent11.l(v32);
                var33_26 = var32_25.a(new Object[0]).distanceTo(var22_15.a(new Object[0]));
                
                if (!(var33_26 < var26_20)) break block54;
            
                var25_19 = var32_25;
                var26_20 = var33_26;
            }
            ++var30_23;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            boolean bl;
            long l;
            block5: {
                long l2 = (Long)objectArray[0];
                l = (l2 = Q ^ l2) ^ 0x56588B2604FBL;
                CallSite callSite = ZkmStringPool.a("r", (long)8128950496045702975L, (long)l2);
                
                bl = this.P;
                if (callSite == null) break block5;
            
                {
                    if (!bl) break block6;
                }
                this.P = false;
                bl = true;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = bl;
            objectArray2[0] = l;
            ClientComponent114.b(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        int n;
        long l;
        block60: {
            block61: {
                CallSite callSite;
                long l2;
                long l3;
                block59: {
                    block57: {
                        long l4;
                        block58: {
                            long l5;
                            block56: {
                                Object object;
                                block55: {
                                    block54: {
                                        block53: {
                                            block52: {
                                                block51: {
                                                    block50: {
                                                        l3 = (Long)objectArray[0];
                                                        long l6 = l3 = Q ^ l3;
                                                        long l7 = l6 ^ 0x11FCBD162B6AL;
                                                        long l8 = l6 ^ 0x2EE3477C2BF9L;
                                                        l5 = l6 ^ 0x522232571318L;
                                                        l = l6 ^ 0x4EF1D16A9528L;
                                                        l4 = l6 ^ 0x52612E07B117L;
                                                        l2 = l6 ^ 0x7610E66903B0L;
                                                        callSite = ZkmStringPool.a("r", (long)-2225677885341528340L, (long)l3);
                                                        
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l7;
                                                        object = ClientComponent80.a(objectArray2);
                                                        if (callSite == null) break block50;
                                                        if (!object) {
                                                            return;
                                                        }
                                                    
                                                        Object[] objectArray3 = new Object[1];
                                                        objectArray3[0] = l8;
                                                        object = ClientComponent114.b(objectArray3);
                                                    }
                                                    
                                                    if (callSite == null) break block51;
                                                    if (object) {
                                                        return;
                                                    }
                                                
                                                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2166890487993808784L, (long)l3);
                                                }
                                                
                                                if (callSite == null) break block52;
                                            
                                                {
                                                    if (!object) return;
                                                }
                                                object = this.y.a();
                                            }
                                            
                                            if (callSite == null) break block53;
                                        
                                            {
                                                if (!object) return;
                                            }
                                            object = ElytraBoost.l.player.isFallFlying();
                                        }
                                        
                                        if (callSite == null) break block54;
                                    
                                        {
                                            if (object) return;
                                        }
                                        object = ElytraBoost.l.player.onGround();
                                    }
                                    
                                    if (callSite == null) break block55;
                                
                                    {
                                        if (object) return;
                                        object = ElytraBoost.l.level.noCollision(ElytraBoost.l.player.getBoundingBox().move(0.0, -1.09, 0.0));
                                    }
                                }
                                if (!object) return;
                                
                                if (ElytraBoost.l.player.getItemBySlot(EquipmentSlot.CHEST).getItem() != Items.ELYTRA) return;
                            
                                {
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = 2500.0;
                                    objectArray4[0] = l4;
                                    n = this.O.a(objectArray4);
                                    if (callSite == null) break block56;
                                }
                                if (n == 0) {
                                    return;
                                }
                                n = this.z.a().booleanValue();
                            }
                            
                            if (callSite == null) break block57;
                        
                            {
                                if (n == 0) break block58;
                            }
                            Object[] objectArray5 = new Object[4];
                            objectArray5[3] = l5;
                            objectArray5[2] = 0.125;
                            objectArray5[1] = 12;
                            objectArray5[0] = this;
                            ModuleHelper5.a(objectArray5);
                        }
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = (double)(this.A.a(new Object[0]) * 50);
                        objectArray6[0] = l4;
                        n = this.M.a(objectArray6) ? 1 : 0;
                    }
                    
                    if (callSite == null) break block59;
                
                    {
                        if (n == 0) return;
                    }
                    n = this.N;
                }
                
                if (callSite == null) break block60;
            
                {
                    if (n < 5) break block61;
                }
                Object[] objectArray7 = new Object[4];
                objectArray7[3] = new Object[0];
                objectArray7[2] = "Failed to takeoff, waiting...";
                objectArray7[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-2271686956052565479L, (long)l3);
                objectArray7[0] = l2;
                ChatImpl.d(objectArray7);
                this.N = 0;
                this.O.a(new Object[0]);
                return;
            }
            n = 0;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = n != 0;
        objectArray8[0] = l;
        ClientComponent114.b(objectArray8);
        this.P = true;
        ++this.N;
        this.M.a(new Object[0]);
    }

    static {
        Q = 138017842557854L;
        T = new HashMap(13);
        x = new ElytraBoost();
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

