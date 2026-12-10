/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Position
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CancelBoostMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.StrictStepMode;
import dev.boze.client.gui.components.ClientComponent81;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FastFall
extends Module {
    public static final FastFall x;
    private final ModeOption y;
    private final ValueSetting9 z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ValueSetting9 C;
    private final ValueSetting2 D;
    private final SliderOption E;
    private final ValueSetting2 F;
    private final SliderOption G;
    private boolean H;
    private boolean I;
    private static final long J;
    private static final Map M;

    public FastFall() {
        long l = J ^ 0x2F1E944D6637L;
        long l2 = l ^ 0x49DA5B9BDEDCL;
        super("FastFall", "Makes you fall faster", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", StrictStepMode.Step, "Mode for FastFall\n- Normal: Normal acceleration/tick shift fast fall\n- Strict: Strict tick-shift-only fast fall\n- Step: Reverse Step\n");
        this.z = new ValueSetting9("Height", 2.0f, 1.0f, 5.0f, 0.5f, "Downwards step height", () -> {
            boolean bl;
            long l = J ^ 0x794F8AF7F323L;
            
            bl = this.y.a() == StrictStepMode.Step;
        
            return bl;
        });
        this.A = new ToggleOption("Accelerate", true, "Accelerate downwards", () -> {
            boolean bl;
            long l = J ^ 0x4F19B6C7F43L;
            
            bl = this.y.a() == StrictStepMode.Normal;
        
            return bl;
        });
        this.B = new ModeOption("Horizontal", CancelBoostMode.Cancel, "How to handle horizontal movement", () -> {
            boolean bl;
            long l = J ^ 0x4DE4346DB176L;
            
            bl = this.y.a() == StrictStepMode.Normal;
        
            return bl;
        });
        this.C = new ValueSetting9("Multiplier", 1.0f, 1.0f, 50.0f, 0.5f, "Base fall speed multiplier", () -> {
            boolean bl;
            long l = J ^ 0x72E279662992L;
            
            bl = this.y.a() == StrictStepMode.Normal;
        
            return bl;
        });
        this.D = new ValueSetting2("ShiftTicks", 0, 0, 10, 1, "Amount of ticks to shift per tick", () -> {
            boolean bl;
            long l = J ^ 0x470ED215C1CBL;
            
            bl = this.y.a() == StrictStepMode.Normal;
        
            return bl;
        });
        this.E = new SliderOption("ShiftHeight", 3.0, 0.5, 50.0, 0.5, "Max height to shift ticks at", () -> {
            FastFall fastFall;
            CallSite callSite;
            long l;
            block7: {
                l = J ^ 0x4BD8BA962572L;
                callSite = ZkmStringPool.a("r", (long)6502030919202059723L, (long)l);
                
                fastFall = this;
                if (callSite == null) break block7;
            
                {
                    if (fastFall.y.a() != StrictStepMode.Normal) return 0 != 0;
                }
                fastFall = this;
            }
            
            int n = fastFall.D.a(new Object[0]);
            if (callSite == null) return n != 0;
            if (n <= 0) return 0 != 0;
            return 1 != 0;
        
        });
        this.F = new ValueSetting2("Ticks", 1, 1, 10, 1, "Amount of ticks to shift per tick", () -> {
            boolean bl;
            long l = J ^ 0x19E366324E95L;
            
            bl = this.y.a() == StrictStepMode.Strict;
        
            return bl;
        });
        this.G = new SliderOption("MaxHeight", 3.0, 0.5, 50.0, 0.5, "Max height to shift ticks at", () -> {
            boolean bl;
            long l = J ^ 0x13A7ACA5C5B2L;
            
            bl = this.y.a() == StrictStepMode.Strict;
        
            return bl;
        });
        this.I = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.H = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState20 moduleState20) {
        block39: {
            boolean bl;
            long l;
            block38: {
                FastFall fastFall;
                l = J ^ 0x7E14B8968F01L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1132392076401074248L, (long)l);
                
                if (FastFall.l.player == null) {
                    return;
                }
            
                
                fastFall = this;
            
                {
                    if (fastFall.y.a() == StrictStepMode.Step) break block38;
                    return;
                }
            }
            
            
            if (!this.I) break block39;
        
        
            {
                if (FastFall.l.player.onGround()) break block39;
            }
            
            
            double d = FastFall.l.player.getDeltaMovement().y - 0.0;
            if ((d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) > 0) break block39;
        
            bl = FastFall.l.player.isUnderWater();
        
            if (bl) break block39;
            double d = (double)this.z.a(new Object[0]).floatValue() + 0.01;
            double d2 = Double.NEGATIVE_INFINITY;
            for (VoxelShape voxelShape : FastFall.l.level.getBlockCollisions((Entity)FastFall.l.player, FastFall.l.player.getBoundingBox().move(0.0, -d, 0.0))) {
                double d3;
                double d4 = voxelShape.max(Direction.Axis.Y);
                
                d3 = d4;
            
                {
                    double d5 = d2;
                    if (!(d3 > d5)) continue;
                }
                d2 = d4;
            }
            double d6 = FastFall.l.player.getY() - d2;
            
            
            if (!(d2 > Double.NEGATIVE_INFINITY)) break block39;
        
        
            {
                if (!(d6 > 0.6)) break block39;
            }
            FastFall.l.player.setDeltaMovement(FastFall.l.player.getDeltaMovement().x, -3.0, FastFall.l.player.getDeltaMovement().z);
        }
        this.I = FastFall.l.player.onGround();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        int n;
        long l;
        block17: {
            double d;
            block18: {
                Minecraft minecraft;
                CallSite callSite;
                block15: {
                    block16: {
                        l = J ^ 0xA1CC6AFB313L;
                        callSite = ZkmStringPool.a("r", (long)-3721491238782983254L, (long)l);
                        
                        if (this.y.a() != StrictStepMode.Normal) {
                            return;
                        }
                    
                        
                        minecraft = FastFall.l;
                        if (callSite == null) break block15;
                    
                        {
                            if (minecraft.level.getBlockState(BlockPos.containing((Position)FastFall.l.player.position())).getBlock() == Blocks.AIR) break block16;
                        }
                        this.H = false;
                        return;
                    }
                    minecraft = FastFall.l;
                }
                
                n = minecraft.player.onGround();
                if (callSite == null) break block17;
            
                {
                    if (n == 0) break block18;
                }
                FastFall.l.player.setDeltaMovement(FastFall.l.player.getDeltaMovement().x, -0.0784 * (double)this.C.a(new Object[0]).floatValue(), FastFall.l.player.getDeltaMovement().z);
                this.H = true;
            }
            n = (d = FastFall.l.player.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        this.H = false;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        block38: {
            double d;
            boolean bl;
            long l;
            block37: {
                FastFall fastFall;
                l = J ^ 0x4427E0B3FF7FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-9207937828615295034L, (long)l);
                
                if (ClientComponent81.p) {
                    return;
                }
            
                
                fastFall = this;
            
                {
                    if (fastFall.y.a() != StrictStepMode.Step) break block37;
                    return;
                }
            }
            
            bl = this.H;
        
            {
                if (!bl) return;
            }
            
            if (FastFall.l.player.onGround()) return;
        
            {
                d = this.y.a() == StrictStepMode.Normal ? this.E.a(new Object[0]) : this.G.a(new Object[0]);
            }
            
            if (FastFall.l.level.noCollision(FastFall.l.player.getBoundingBox().setMinY(Math.max((double)FastFall.l.level.getMinY(), FastFall.l.player.getY() - d)))) {
                return;
            }
        
            
            if (!(moduleState17.e.y < 0.0)) return;
            if (this.y.a() != StrictStepMode.Normal) break block38;
        
            for (int i = 0; i < this.D.a(new Object[0]); ++i) {
                
                ClientComponent81.p = true;
            
                {
                    Vec3 vec3;
                    vec3(this.B.a() == CancelBoostMode.Boost ? moduleState17.e.x : 0.0, moduleState17.e.y, this.B.a() == CancelBoostMode.Boost ? moduleState17.e.z : 0.0);
                    FastFall.l.player.move(moduleState17.d, vec3);
                }
                ClientComponent81.p = false;
                ((IClientPlayerEntity)FastFall.l.player).sendMovementPackets(FastFall.l.player.onGround());
                
                if (!this.A.a().booleanValue()) continue;
                moduleState17.e = moduleState17.e.subtract(0.0, 0.08, 0.0);
                FastFall.l.player.setDeltaMovement(FastFall.l.player.getDeltaMovement().x, FastFall.l.player.getDeltaMovement().y - 0.08, FastFall.l.player.getDeltaMovement().z);
                continue;
            
            }
            
            if (this.B.a() != CancelBoostMode.Cancel) return;
            moduleState17.e = moduleState17.e.subtract(moduleState17.e.x, 0.0, moduleState17.e.z);
            return;
        
        }
        int n = 0;
        while (n < this.F.a(new Object[0])) {
            ClientComponent81.p = true;
            FastFall.l.player.aiStep();
            ClientComponent81.p = false;
            ((IClientPlayerEntity)FastFall.l.player).sendMovementPackets(FastFall.l.player.onGround());
            ++n;
        }
    }

    static {
        J = 18707223771431L;
        M = new HashMap(13);
        x = new FastFall();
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

