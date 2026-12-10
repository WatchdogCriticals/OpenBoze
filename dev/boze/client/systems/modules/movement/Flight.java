/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.SectionPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.LiquidBlock
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AirJumpMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.StrongStrictMode3;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.LongState16;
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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class Flight
extends Module {
    public static final Flight x;
    private final ModeOption y;
    private final SliderOption z;
    private final SliderOption A;
    private final SliderOption B;
    private final SliderOption C;
    private final ModeOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ValueSetting2 G;
    public final ToggleOption H;
    private LongState16 I;
    private Vec3 J;
    private boolean K;
    private static final long L;
    private static final Map O;
    private static final long P;

    public Flight() {
        long l = L ^ 0x67F7D3E451C8L;
        long l2 = l ^ 0x6D8634CE4CB2L;
        super("Flight", "Fly", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", AirJumpMode.Normal, "Flight mode");
        this.z = new SliderOption("Speed", 1.0, 0.1, 50.0, 0.1, "Horizontal speed", () -> {
            boolean bl;
            long l = L ^ 0x3203C76212F4L;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.A = new SliderOption("UpSpeed", 1.0, 0.1, 10.0, 0.1, "Up speed", () -> {
            boolean bl;
            long l = L ^ 0x25E71598E1FL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.B = new SliderOption("DownSpeed", 1.0, 0.1, 10.0, 0.1, "Down speed", () -> {
            boolean bl;
            long l = L ^ 0x3FF754B36A8EL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.C = new SliderOption("AccelSpeed", 0.5, 0.05, 1.0, 0.05, "Acceleration speed", () -> {
            boolean bl;
            long l = L ^ 0x570937E13E2BL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.D = new ModeOption("AntiKick", StrongStrictMode3.Strong, "Anti Kick Mode", () -> {
            boolean bl;
            long l = L ^ 0x33FF9EBF0C1BL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.E = new ToggleOption("InLiquid", true, "Fly in liquids", () -> {
            boolean bl;
            long l = L ^ 0x185A9B0AF86FL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.F = new ToggleOption("AvoidUnloaded", true, "Avoid flying into unloaded chunks", () -> {
            boolean bl;
            long l = L ^ 0x750C242D563EL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.G = new ValueSetting2("Ticks", 5, 1, (int)P, 1, "Amount of ticks to simulate\nHigher value = less chance of rubber-banding", () -> {
            Flight flight;
            CallSite callSite;
            long l;
            block7: {
                l = L ^ 0x7BED481D626L;
                callSite = ZkmStringPool.a("r", (long)936461169052246798L, (long)l);
                
                flight = this;
                if (callSite == null) break block7;
            
                {
                    if (flight.y.a() != AirJumpMode.Normal) return false;
                }
                flight = this;
            }
            
            boolean bl = flight.F.a();
            if (callSite == null) return bl;
            if (!bl) return false;
            return true;
        
        });
        this.H = new ToggleOption("NoClip", false, "NoClip mode - lets you fly through blocks\nThis won't work on most servers\n", () -> {
            boolean bl;
            long l = L ^ 0x4990B8C096ADL;
            
            bl = this.y.a() == AirJumpMode.Normal;
        
            return bl;
        });
        this.I = new LongState16();
        this.J = null;
        this.K = false;
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = L ^ l;
        
        bl = this.y.a() == AirJumpMode.Normal;
    
        return bl;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.J = null;
        this.K = false;
        this.I.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l = L ^ 0x93790E1DD36L;
        long l2 = l ^ 0x28CC25FECD98L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (!ClientComponent80.a(objectArray)) return;
    
        {
            if (this.y.a() != AirJumpMode.Normal) return;
        }
        Flight.l.player.setDeltaMovement(Vec3.ZERO);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        block14: {
            LocalPlayer localPlayer;
            boolean bl;
            long l;
            block13: {
                l = L ^ 0x446FFE6F4EF1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7770475544040113191L, (long)l);
                
                if (this.y.a() != AirJumpMode.AirJump) {
                    return;
                }
            
                
                bl = Flight.l.options.keyJump.isDown();
                if (callSite == null) break block13;
            
                {
                    if (!bl) break block14;
                    bl = Flight.l.player.onGround();
                }
            }
            
            if (bl) break block14;
            localPlayer = Flight.l.player;
        
            localPlayer.setOnGround(true);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(ModuleState17 var1_1) {
        block79: {
            block78: {
                block77: {
                    block76: {
                        block75: {
                            block80: {
                                block74: {
                                    block73: {
                                        v0 = var2_2 = Flight.L ^ 100163330248234L;
                                        var4_3 = v0 ^ 78309624293262L;
                                        var6_4 = v0 ^ 128963807747654L;
                                        var8_5 = v0 ^ 81560435234459L;
                                        var10_6 = v0 ^ 63218457675001L;
                                        var12_7 = v0 ^ 68603527034744L;
                                        var14_8 = ZkmStringPool.a("r", (long)-3102233714508711166L, (long)var2_2);
                                        
                                        if (this.y.a() != AirJumpMode.Normal) {
                                            return;
                                        }
                                    
                                        
                                        if (var1_1.f) {
                                            return;
                                        }
                                    
                                        
                                        
                                        if (this.E.a().booleanValue()) break block73;
                                    
                                    
                                        {
                                            v6 = new Object[2];
                                            v6[1] = LiquidBlock.class;
                                            v6[0] = var6_4;
                                            if (!ClientComponent94.o(v6)) break block73;
                                        }
                                        return;
                                    }
                                    v7 = new Object[1];
                                    v7[0] = var12_7;
                                    if (BaritoneBlockHelper.c(v7) != false) return;
                                    v8 = new Object[1];
                                    v8[0] = var8_5;
                                    v9 = new Object[2];
                                    v9[1] = var4_3;
                                    v9[0] = ClientComponent94.a(v8) * this.z.a(new Object[0]);
                                    var15_9 = ClientComponent94.a(v9);
                                    
                                    v10 = Flight.l.options.keyJump.isDown();
                                
                                    {
                                        if (!v10) break block74;
                                    }
                                    v13 = 0.4 * this.A.a(new Object[0]);
                                    break block80;
                                }
                                
                                v13 = Flight.l.options.keyShift.isDown() != false ? -0.4 * this.B.a(new Object[0]) : 0.0;
                            
                            }
                            var16_10 = v13;
                            
                            v15 = this;
                        
                            {
                                if (v15.D.a() == StrongStrictMode3.Off) break block75;
                            }
                            
                            v18 = new Object[2];
                            v18[1] = 1000.0;
                            v18[0] = var10_6;
                            v19 = this.I.a(v18);
                        
                            {
                                if (!v19) break block75;
                            }
                            
                            if (Flight.l.level.getBlockCollisions((Entity)Flight.l.player, Flight.l.player.getBoundingBox().move(var15_9.x, -0.1, var15_9.z)).iterator().hasNext()) break block75;
                        
                            {
                                this.I.a(new Object[0]);
                                if (this.D.a() != StrongStrictMode3.Strict) ** GOTO lbl-1000
                            }
                            var16_10 -= 0.0313;
                            
                            break block75;
                        
lbl-1000:
                            // 1 sources

                            {
                                ** if (this.D.a() != StrongStrictMode3.Toggle) goto lbl113
                            }
lbl112:
                            // 1 sources

                            return;
lbl113:
                            // 1 sources

                            this.K = true;
                        }
                        var18_11 = new Vec3(Flight.l.player.getDeltaMovement().x, Flight.l.player.getY() - Flight.l.player.yo, Flight.l.player.getDeltaMovement().z);
                        var19_12 = new Vector3d(var15_9.x, var16_10, var15_9.z);
                        
                        if (!this.F.a().booleanValue()) break block76;
                    
                        var20_13 = SectionPos.posToSectionCoord((double)(Flight.l.player.getX() + var19_12.x * (double)this.G.a(new Object[0]).intValue()));
                        var21_14 = SectionPos.posToSectionCoord((double)(Flight.l.player.getZ() + var19_12.z * (double)this.G.a(new Object[0]).intValue()));
                        var22_15 = Flight.l.level.getChunkSource().hasChunk(var20_13, var21_14);
                        
                        v27 = var22_15;
                    
                        {
                            if (v27) break block76;
                        }
                        var19_12.x = 0.0;
                        var19_12.z = 0.0;
                    }
                    
                    
                    if (Flight.l.player.onGround()) break block77;
                
                
                    {
                        if (Flight.l.level.noCollision(Flight.l.player.getBoundingBox().setMaxY(Flight.l.player.getBoundingBox().minY).setMinY(Flight.l.player.getBoundingBox().minY - 0.3))) break block78;
                    }
                }
                
                
                if (!(this.C.a(new Object[0]) < 1.0)) break block79;
            
                cfr_temp_0 = var18_11.subtract(var19_12.x, 0.0, var19_12.z).length() - 0.5;
                v35 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
            
                
                if (v35 <= 0) ** GOTO lbl193
                var19_12.set(var18_11.x + (var19_12.x - var18_11.x) * this.C.a(new Object[0]), var19_12.y, var18_11.z + (var19_12.z - var18_11.z) * this.C.a(new Object[0]));
            
            }
            
            
            if (!(this.C.a(new Object[0]) < 1.0)) break block79;
        
            cfr_temp_1 = var18_11.subtract(var19_12.x, var19_12.y, var19_12.z).length() - 0.5;
            v40 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        
            
            if (v40 > 0) {
                var19_12.set(var18_11.x + (var19_12.x - var18_11.x) * this.C.a(new Object[0]), var18_11.y + (var19_12.y - var18_11.y) * this.C.a(new Object[0]), var18_11.z + (var19_12.z - var18_11.z) * this.C.a(new Object[0]));
            }
        
        }
        var1_1.e = new Vec3(var19_12.x, var19_12.y, var19_12.z);
        var1_1.f = true;
        Flight.l.player.setDeltaMovement(var1_1.e);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState20 moduleState20) {
        block12: {
            Flight flight;
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = L ^ 0xACAC48A1C59L;
                        callSite = ZkmStringPool.a("r", (long)-4142758548351899279L, (long)l);
                        
                        flight = this;
                        if (callSite == null) break block10;
                    
                        {
                            if (flight.y.a() == AirJumpMode.Normal) break block11;
                            return;
                        }
                    }
                    flight = this;
                }
                
                if (callSite == null) break block12;
            
                {
                    if (!flight.K) break block13;
                }
                moduleState20.e -= 0.0313;
                this.K = false;
            }
            flight = this;
        }
        flight.J = Flight.l.player.position();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        L = 138223683755190L;
        O = new HashMap(13);
        long l = L ^ 0x7BBC3FC84DC3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2100699521276437284L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                P = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Flight();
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

