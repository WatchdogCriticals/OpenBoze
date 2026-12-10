/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.LevelLoadingScreen
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class FastSwim
extends Module {
    public static final FastSwim x;
    private final ValueSetting2 y;
    private final SliderOption z;
    private final SliderOption A;
    private final SliderOption B;
    private final SliderOption C;
    private final SliderOption D;
    private final SliderOption E;
    private final SliderOption F;
    private final SliderOption G;
    private final ToggleOption H;
    private final ValueSetting2 I;
    private final ValueSetting2 J;
    private long K;
    private Vec3 L;
    private int M;
    private int N;
    private static final long O;
    private static final Map R;
    private static final long V;

    public FastSwim() {
        long l;
        long l2 = l = O ^ 0x65B0E6C96820L;
        long l3 = l2 ^ 0x4F11B286671AL;
        long l4 = l2 ^ 0x64236A786617L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        super("FastSwim", "Swim Faster", HudGraphMode.Movement, l3);
        this.y = new ValueSetting2("Acceleration", 1, 0, 20, 1, "Acceleration ticks");
        this.z = new SliderOption("Speed", 1.0, 0.1, 20.0, 0.1, "Horizontal speed");
        this.A = new SliderOption("UpSpeed", 0.1, 0.0, 10.0, 0.1, "Up speed");
        this.B = new SliderOption("DownSpeed", 0.1, 0.0, 10.0, 0.1, "Down speed");
        this.C = new SliderOption("FallSpeed", 1.0, 0.0, 10.0, 0.1, "Down speed");
        this.D = new SliderOption("LavaSpeed", 1.0, 0.1, 20.0, 0.1, "Horizontal speed");
        this.E = new SliderOption("LavaUp", 0.1, 0.0, 10.0, 0.1, "Up speed");
        this.F = new SliderOption("LavaDown", 0.1, 0.0, 10.0, 0.1, "Down speed");
        this.G = new SliderOption("LavaFall", 1.0, 0.0, 10.0, 0.1, "Down speed");
        this.H = new ToggleOption("AntiKick", true, "Anti Kick");
        this.I = new ValueSetting2(n, (short)n2, "Interval", 2, (char)n3, 1, 20, 1, "Anti Kick Interval", this.H);
        this.J = new ValueSetting2(n, (short)n2, "Ticks", 1, (char)n3, 1, 5, 1, "Anti Kick Ticks", this.H);
        this.K = V;
        this.L = null;
        this.M = 0;
        this.N = 0;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.L = null;
        this.K = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=52)
    public void a(ModuleState17 var1_1) {
        block48: {
            block47: {
                block46: {
                    block45: {
                        v0 = var2_2 = FastSwim.O ^ 57627591946833L;
                        var4_3 = v0 ^ 9449962867125L;
                        var6_4 = v0 ^ 6103555225760L;
                        var8_5 = v0 ^ 125094615800131L;
                        var10_6 = ZkmStringPool.a("r", (long)8847859677309900089L, (long)var2_2);
                        
                        if (var1_1.f) {
                            return;
                        }
                    
                        
                        
                        if (!this.H.a().booleanValue()) break block45;
                    
                    
                        {
                            v8 = this.M++;
                            if (v8 < this.I.a(new Object[0])) break block45;
                        }
                        {
                            ++this.N;
                            v9 = this.N;
                        }
                        
                        if (v9 < this.J.a(new Object[0])) return;
                        this.N = 0;
                        v10 = this;
                    
                        v10.M = 0;
                        return;
                    }
                    v12 = new Object[1];
                    v12[0] = var8_5;
                    
                    
                    if (BaritoneBlockHelper.c(v12) != false) return;
                
                    cfr_temp_0 = FastSwim.l.player.getFluidHeight(FluidTags.LAVA) - 0.0;
                    v14 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                
                    
                    if (v14 > 0) {
                    }
                    ** GOTO lbl-1000
                
                    var11_7 = this.D.a(new Object[0]);
                    var13_8 = this.E.a(new Object[0]);
                    var15_9 = this.F.a(new Object[0]);
                    var17_10 = this.G.a(new Object[0]);
                    
                    break block46;
                
lbl-1000:
                    // 1 sources

                    {
                        cfr_temp_1 = FastSwim.l.player.getFluidHeight(FluidTags.WATER) - 0.0;
                        v19 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                    }
                    
                    if (v19 <= 0) return;
                    v20 = this.z.a(new Object[0]);
                
                    var11_7 = v20;
                    var13_8 = this.A.a(new Object[0]);
                    var15_9 = this.B.a(new Object[0]);
                    var17_10 = this.C.a(new Object[0]);
                    
                
                }
                
                v23 = this.y.a(new Object[0]) == 0 ? 1.0 : Mth.clamp((double)((double)(System.currentTimeMillis() - this.K) / (double)(this.y.a(new Object[0]) * 50)), (double)0.0, (double)1.0);
            
                var19_11 = v23;
                v25 = new Object[1];
                v25[0] = var6_4;
                v26 = new Object[2];
                v26[1] = var4_3;
                v26[0] = ClientComponent94.a(v25) * var11_7 * var19_11;
                var21_12 = ClientComponent94.a(v26);
                
                v27 = FastSwim.l.options.keyJump.isDown();
            
                {
                    if (!v27) break block47;
                }
                v30 = 0.4 * var13_8;
                break block48;
            }
            
            v30 = FastSwim.l.options.keyShift.isDown() != false ? -0.4 * var15_9 : -var17_10 * 0.04;
        
        }
        var22_13 = v30;
        var1_1.e = new Vec3(var21_12.x, var22_13, var21_12.z);
        var1_1.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState20 moduleState20) {
        block9: {
            block8: {
                FastSwim fastSwim;
                long l = O ^ 0x6545EF627BC6L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5521773425551942482L, (long)l);
                
                fastSwim = this;
                if (callSite == null) break block8;
            
                {
                    if (fastSwim.L != null && !(FastSwim.l.player.position().distanceTo(this.L) <= 9.0E-4)) break block9;
                }
                fastSwim = this;
            }
            fastSwim.K = System.currentTimeMillis();
        }
        this.L = FastSwim.l.player.position();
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
        long l;
        block13: {
            CallSite callSite;
            block12: {
                l = O ^ 0x72C9E393AA3L;
                long l2 = l ^ 0x6079843384DL;
                callSite = ZkmStringPool.a("r", (long)-991959349078024757L, (long)l);
                
                bl = moduleState10.c instanceof ClientboundPlayerPositionPacket;
                if (callSite == null) break block12;
            
                {
                    if (!bl) return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                bl = ClientComponent80.a(objectArray);
            }
            
            if (callSite == null) break block13;
        
            {
                if (!bl) return;
            }
            bl = FastSwim.l.gui.screen() instanceof LevelLoadingScreen;
        }
        
        if (bl) return;
        this.K = System.currentTimeMillis();
        return;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        O = 102692784754422L;
        R = new HashMap(13);
        long l = O ^ 0x125C9242791CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6650180245118475004L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                V = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new FastSwim();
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

