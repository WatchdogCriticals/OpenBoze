/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AvgLastMode3;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ISO88591PacketHelper;
import dev.boze.client.utils.ItemHelper6;
import dev.boze.client.utils.ModuleHelper5;
import dev.boze.client.utils.PlayerHelper3;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Timer
extends Module {
    public static final Timer x;
    private final ModeOption y;
    private final ValueSetting9 z;
    private final ToggleOption A;
    private final ValueSetting2 B;
    private final ValueSetting2 C;
    private final ValueSetting9 D;
    public final ValueSetting4 E;
    private final ToggleOption F;
    private final ToggleOption G;
    private float H;
    private int I;
    private double J;
    private static final long K;
    private static final Map N;

    public Timer() {
        long l;
        long l2 = l = K ^ 0x5B36B43CF2F1L;
        long l3 = l2 ^ 0x514EB4BA77C7L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x73849DB2AB8CL;
        long l5 = l2 ^ 0x31C1BF81709CL;
        long l6 = l2 ^ 0x1AF3677F7191L;
        int n4 = (int)(l6 >>> 32);
        int n5 = (int)(l6 << 32 >>> 48);
        int n6 = (int)(l6 << 48 >>> 48);
        super("Timer", "Changes game speed", HudGraphMode.Misc, l5);
        this.y = new ModeOption("TPSSync", AvgLastMode3.Off, "Sync speed to tick rate");
        this.z = new ValueSetting9("Speed", 1.1f, 0.2f, 50.0f, 0.1f, "Timer speed", () -> {
            boolean bl;
            long l = K ^ 0x20C8827720ACL;
            
            bl = this.y.a() == AvgLastMode3.Off;
        
            return bl;
        });
        this.A = new ToggleOption("Switch", false, "Timer Switch", () -> {
            boolean bl;
            long l = K ^ 0x283912B9CED9L;
            
            bl = this.y.a() == AvgLastMode3.Off;
        
            return bl;
        });
        this.B = new ValueSetting2(n4, (short)n5, "Active", 5, (char)n6, 1, 20, 1, "Active ticks", this.A);
        this.C = new ValueSetting2(n4, (short)n5, "Inactive", 5, (char)n6, 1, 20, 1, "Inactive ticks", this.A);
        this.D = new ValueSetting9("InactiveSpeed", 0.9f, 0.2f, 50.0f, n, 0.1f, "Inactive speed", (short)n2, this.A, n3);
        this.E = new ValueSetting4("Pause", "Choose when to pause Timer");
        this.F = new ToggleOption("WhileEating", false, l4, "Pause while eating", (OptionBase)this.E);
        this.G = new ToggleOption("WhileMining", false, l4, "Pause while mining", (OptionBase)this.E);
        this.H = 1.0f;
        this.I = 0;
        this.J = 0.0;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        DecimalFormat decimalFormat = new DecimalFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/mZ.b>");
        return decimalFormat.format(this.H);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = K ^ l;
                callSite = ZkmStringPool.a("r", (long)7666996704130115657L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7766665762686255701L, (long)l);
                if (callSite == null) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = AntiCheat.x.T.a();
            }
            
            if (callSite == null) return (boolean)object;
            if (object == false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block21: {
            block22: {
                block19: {
                    block20: {
                        block18: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = Timer.K ^ var2_2;
                            var4_3 = v0 ^ 7525413921441L;
                            var6_4 = v0 ^ 60171991897041L;
                            ClientComponent81.s = false;
                            var8_5 = ZkmStringPool.a("r", (long)-8401818005153134263L, (long)var2_2);
                            
                            if (var8_5 == null) return;
                        
                            {
                                v3 = new Object[1];
                                v3[0] = var4_3;
                                if (ZkmStringPool.a("r", (Object)v3, (long)-8479031574889226144L, (long)var2_2) != false) break block18;
                            }
                            this.J = 0.0;
                            return;
                        }
                        v4 = new Object[1];
                        v4[0] = var6_4;
                        var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-8587811070714893179L, (long)var2_2);
                        
                        cfr_temp_0 = var9_6 - 1.0f;
                        v5 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                        v6 = var8_5;
                        if (var2_2 > 0L) {
                            if (v6 == null) break block19;
                        }
                        ** GOTO lbl51
                    
                        {
                            if (v5 /* !! */  > 0) break block20;
                        }
                        this.J = 0.0;
                        return;
                    }
                    this.J += 1.0 / (double)var9_6;
                    cfr_temp_1 = this.J - 1.0;
                    v5 /* !! */  = (reference)(cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1));
                }
                
                v6 = var8_5;
lbl51:
                // 2 sources

                if (v6 == null) break block21;
            
                {
                    if (v5 /* !! */  < 0) break block22;
                }
                this.J -= 1.0;
                ClientComponent81.s = false;
                return;
            }
            v5 /* !! */  = (reference)true;
        }
        ClientComponent81.s = v5 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        boolean bl;
        block44: {
            long l;
            long l2;
            long l3;
            block45: {
                long l4;
                block47: {
                    long l5;
                    block46: {
                        boolean bl2;
                        CallSite callSite;
                        block42: {
                            block43: {
                                boolean bl3;
                                long l6 = l3 = K ^ 0x2FB9966DF63DL;
                                l4 = l6 ^ 0x59291D176D98L;
                                l2 = l6 ^ 0x47A18DB7EA1AL;
                                l = l6 ^ 0x2D1A40A441F6L;
                                l5 = l6 ^ 0x1875E705450AL;
                                this.H = 1.0f;
                                callSite = ZkmStringPool.a("r", (long)-5571570589147467646L, (long)l3);
                                
                                bl = this.G.a();
                                if (callSite == null) break block42;
                            
                                {
                                    if (!bl) break block43;
                                    bl3 = Timer.l.gameMode.isDestroying();
                                }
                                if (bl3) {
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = this;
                                    objectArray[0] = l4;
                                    ModuleHelper5.b(objectArray);
                                    return;
                                }
                            }
                            bl = this.F.a();
                        }
                        
                        if (callSite == null) break block44;
                    
                        {
                            if (!bl) break block45;
                            bl2 = Timer.l.player.isUsingItem();
                        }
                        if (!bl2) break block46;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = Timer.l.player.getUseItem();
                        objectArray[0] = l5;
                        if (ItemHelper6.a(objectArray)) break block47;
                    }
                    boolean bl4 = Timer.l.options.keyUse.isDown();
                    
                    
                    if (!bl4) break block45;
                
                
                    {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = Timer.l.player.getInventory().getSelectedItem();
                        objectArray[0] = l5;
                        boolean bl5 = ItemHelper6.a(objectArray);
                        if (!bl5) break block45;
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = this;
                objectArray[0] = l4;
                ModuleHelper5.b(objectArray);
                return;
            }
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            this.H = (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5685083915466107570L, (long)l3);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = (double)this.H;
            objectArray2[1] = 5;
            objectArray2[0] = this;
            ModuleHelper5.a(objectArray2);
            bl = this.A.a();
        
        }
        if (bl) {
            ++this.I;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] var1_1) {
        block39: {
            block35: {
                block37: {
                    block38: {
                        block36: {
                            block31: {
                                block33: {
                                    block34: {
                                        block32: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = Timer.K ^ var2_2;
                                            var4_3 = v0 ^ 60124525046373L;
                                            var6_4 = v0 ^ 61110460765528L;
                                            var9_5 = this.z.a(new Object[0]).floatValue();
                                            var8_6 = ZkmStringPool.a("r", (long)1951910767136102713L, (long)var2_2);
                                            
                                            v1 = this;
                                            if (var8_6 == null) break block31;
                                            if (v1.y.a() != AvgLastMode3.Off) {
                                            }
                                            ** GOTO lbl76
                                        
                                            var10_7 = 20.0f;
                                            
                                            v3 = this.y.a();
                                            v4 = AvgLastMode3.Avg;
                                            v5 = var8_6;
                                            if (var2_2 <= 0L) ** GOTO lbl46
                                            if (v5 == null) break block32;
                                            if (v3 == v4) {
                                            }
                                            ** GOTO lbl38
                                        
                                            v7 = new Object[1];
                                            v7[0] = var4_3;
                                            var10_7 = ISO88591PacketHelper.a(v7);
                                            
                                            v8 = var8_6;
                                            if (var2_2 > 0L) {
                                                if (v8 != null) break block33;
                                            }
                                            ** GOTO lbl75
lbl38:
                                            // 2 sources

                                            v3 = this.y.a();
                                            v4 = AvgLastMode3.Min;
                                        
                                        }
                                        
                                        v5 = var8_6;
lbl46:
                                        // 2 sources

                                        if (v5 == null) break block34;
                                        if (v3 == v4) {
                                        }
                                        ** GOTO lbl61
                                    
                                        v11 = new Object[1];
                                        v11[0] = var6_4;
                                        var10_7 = ISO88591PacketHelper.b(v11);
                                        
                                        v8 = var8_6;
                                        if (var2_2 >= 0L) {
                                            if (v8 != null) break block33;
                                        }
                                        ** GOTO lbl75
lbl61:
                                        // 2 sources

                                        v3 = this.y.a();
                                        v4 = AvgLastMode3.Last;
                                    
                                    }
                                    if (v3 == v4) {
                                        var10_7 = ISO88591PacketHelper.d(new Object[0]);
                                    }
                                }
                                v13 = var10_7 /= 20.0f;
                                if (var2_2 < 0L) break block39;
                                var9_5 = v13;
                                
                                v8 = var8_6;
lbl75:
                                // 3 sources

                                if (v8 != null) break block35;
lbl76:
                                // 2 sources

                                v1 = this;
                            
                            }
                            
                            v15 = v1.A.a().booleanValue();
                            if (var2_2 <= 0L || var8_6 == null) break block36;
                        
                            {
                                if (v15 == 0) break block35;
                            }
                            v15 = this.I;
                        }
                        
                        v18 = this.B.a(new Object[0]) + this.C.a(new Object[0]);
                        if (var8_6 == null) break block37;
                    
                        {
                            if (v15 <= v18) break block38;
                        }
                        this.I = 0;
                    }
                    
                    v15 = this.I;
                    v18 = this.B.a(new Object[0]);
                
                }
                if (v15 > v18) {
                    var9_5 = this.D.a(new Object[0]).floatValue();
                }
            }
            v13 = var9_5;
        }
        return v13;
    }

    @Override
    public void l() {
        long l = K ^ 0x69B17C764221L;
        long l2 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l2;
        ModuleHelper5.b(objectArray);
        this.I = 0;
        this.J = 0.0;
        ClientComponent81.s = false;
    }

    static {
        K = 32093489218465L;
        N = new HashMap(13);
        x = new Timer();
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

