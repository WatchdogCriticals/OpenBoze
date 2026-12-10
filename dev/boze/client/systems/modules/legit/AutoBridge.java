/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public class AutoBridge
extends Module {
    public static final AutoBridge x;
    private final ToggleOption y;
    private final ValueSetting2 z;
    private final ToggleOption A;
    private final RangeSliderOption B;
    private final RangeSliderOption C;
    private final ToggleOption D;
    private final LongState16 E;
    private static final long F;
    private static final Map I;
    private static final long J;

    private AutoBridge() {
        long l;
        long l2 = l = F ^ 0x4EBE6480C756L;
        long l3 = l2 ^ 0x777DE6583398L;
        long l4 = l2 ^ 0x620C30D834B7L;
        long l5 = l2 ^ 0x493EE82635BAL;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        super("AutoBridge", "Automatically bridges for you", HudGraphMode.Legit, l4);
        this.y = new ToggleOption("AutoSneak", true, "Automatically sneaks at the edge of blocks");
        this.z = new ValueSetting2(n, (short)n2, "Delay", 0, (char)n3, 0, (int)J, 1, "Auto Sneak delay", this.y);
        this.A = new ToggleOption("AutoPlace", true, "Automatically places blocks at the edge of blocks");
        this.B = new RangeSliderOption("PlaceDelay", new double[]{1.5, 3.0}, 0.0, l3, 10.0, 0.1, "Delay to place in ticks", this.A);
        this.C = new RangeSliderOption("PitchRange", new double[]{0.0, 90.0}, -90.0, 90.0, 1.0, "Only auto-bridges while your pitch is within this range");
        this.D = new ToggleOption("OnlyHolding", false, "Only auto-bridges while you are holding a block");
        this.E = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block8: {
            boolean bl;
            long l;
            block9: {
                CallSite callSite;
                long l2;
                block7: {
                    long l3 = l2 = F ^ 0x2FF4239333ADL;
                    l = l3 ^ 0x3E890286C520L;
                    long l4 = l3 ^ 0x28CC25FECD98L;
                    callSite = ZkmStringPool.a("r", (long)553102424614436359L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    bl = ClientComponent80.a(objectArray);
                    if (callSite != false) break block7;
                
                    {
                        if (!bl) break block8;
                    }
                    bl = this.y.a();
                }
                
                if (callSite != false) break block9;
                if (!bl) break block8;
            
                bl = false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l;
            ClientComponent114.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 var1_1) {
        block105: {
            block104: {
                block103: {
                    block102: {
                        block101: {
                            block100: {
                                block99: {
                                    block98: {
                                        block97: {
                                            block94: {
                                                block95: {
                                                    block106: {
                                                        block96: {
                                                            block93: {
                                                                block91: {
                                                                    block92: {
                                                                        block90: {
                                                                            v0 = var2_2 = AutoBridge.F ^ 73855596703779L;
                                                                            var4_3 = v0 ^ 79071234442474L;
                                                                            var6_4 = v0 ^ 90533507548846L;
                                                                            var8_5 = v0 ^ 85654626676472L;
                                                                            var10_6 = v0 ^ 79832421335992L;
                                                                            var12_7 = v0 ^ 130710068197527L;
                                                                            var14_8 = v0 ^ 8307773756523L;
                                                                            var16_9 = ZkmStringPool.a("r", (long)298204486303022473L, (long)var2_2);
                                                                            
                                                                            v1 = new Object[2];
                                                                            v1[1] = var8_5;
                                                                            v1[0] = false;
                                                                            v2 /* !! */  = ZkmStringPool.a("r", (Object)v1, (long)385529962275707101L, (long)var2_2);
                                                                            if (var16_9 != false) break block90;
                                                                        
                                                                            {
                                                                                if (v2 /* !! */  != false) return;
                                                                            }
                                                                            v5 = new Object[2];
                                                                            v5[1] = var4_3;
                                                                            v5[0] = SequentialVanillaMode.Vanilla;
                                                                            v2 /* !! */  = (CallSite)var1_1.a(v5);
                                                                        }
                                                                        if (v2 /* !! */  != false) {
                                                                            return;
                                                                        }
                                                                        var17_10 = AutoBridge.l.player.getXRot();
                                                                        
                                                                        v6 = this.D.a().booleanValue();
                                                                        if (var16_9 != false) break block91;
                                                                    
                                                                        {
                                                                            if (v6 == 0) break block92;
                                                                            v11 = AutoBridge.l.player.getMainHandItem().getItem() instanceof BlockItem;
                                                                        }
                                                                        if (!v11) ** GOTO lbl-1000
                                                                    }
                                                                    v12 = new Object[1];
                                                                    v12[0] = var12_7;
                                                                    cfr_temp_0 = (double)var17_10 - this.C.b(v12);
                                                                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                }
                                                                
                                                                if (var16_9 != false) break block93;
                                                            
                                                                {
                                                                    if (v6 < 0) ** GOTO lbl-1000
                                                                    v16 = new Object[1];
                                                                    v16[0] = var10_6;
                                                                    cfr_temp_1 = (double)var17_10 - this.C.c(v16);
                                                                    ** if ((cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1)) <= 0) goto lbl-1000
                                                                }
lbl-1000:
                                                                // 3 sources

                                                                {
                                                                    v6 = 1;
                                                                    ** GOTO lbl78
                                                                }
lbl-1000:
                                                                // 1 sources

                                                                {
                                                                    v6 = 0;
                                                                }
                                                            }
                                                            var18_11 = v6;
                                                            
                                                            v17 = this.y.a().booleanValue();
                                                            if (var16_9 != false) break block94;
                                                            if (v17 == 0) break block95;
                                                        
                                                            var19_12 = AutoBridge.l.player.position();
                                                            var20_13 = new Vec3(AutoBridge.l.player.getX() - AutoBridge.l.player.xo, AutoBridge.l.player.getY() - AutoBridge.l.player.yo, AutoBridge.l.player.getZ() - AutoBridge.l.player.zo);
                                                            var19_12 = var19_12.add(var20_13.scale((double)this.z.a(new Object[0]).intValue()));
                                                            var21_14 = BlockPos.containing((Position)var19_12).below();
                                                            
                                                            v19 = var18_11;
                                                        
                                                            {
                                                                if (v19 != 0) break block96;
                                                            }
                                                            v22 = AutoBridge.l.player.onGround();
                                                            
                                                            
                                                            if (!v22) break block96;
                                                        
                                                            v24 = AutoBridge.l.level.getBlockState(var21_14).getCollisionShape((BlockGetter)AutoBridge.l.level, var21_14).isEmpty();
                                                        
                                                            
                                                            if (!v24) break block96;
                                                        
                                                            v27 = true;
                                                            break block106;
                                                        }
                                                        v27 = false;
                                                    }
                                                    v28 = new Object[2];
                                                    v28[1] = v27;
                                                    v28[0] = var6_4;
                                                    ClientComponent114.a(v28);
                                                }
                                                v17 = var18_11;
                                            }
                                            
                                            if (var16_9 != false) break block97;
                                            if (v17 != 0) {
                                                return;
                                            }
                                        
                                            v17 = (int)this.A.a().booleanValue();
                                        }
                                        
                                        if (var16_9 != false) break block98;
                                    
                                        {
                                            if (v17 == 0) return;
                                        }
                                        v17 = AutoBridge.l.player.getMainHandItem().getItem() instanceof BlockItem;
                                    }
                                    
                                    if (var16_9 != false) break block99;
                                
                                    {
                                        if (v17 == 0) return;
                                    }
                                    v34 = new Object[2];
                                    v34[1] = this.B.d(new Object[0]) * 50.0;
                                    v34[0] = var14_8;
                                    v17 = (int)this.E.a(v34);
                                }
                                
                                if (v17 == 0) return;
                            
                                {
                                    v38 = AutoBridge.l.hitResult;
                                    if (var16_9 != false) break block100;
                                    if (v38 == null) return;
                                }
                                v38 = AutoBridge.l.hitResult;
                            }
                            
                            if (var16_9 != false) break block101;
                        
                            {
                                if (v38.getType() != HitResult.Type.BLOCK) return;
                            }
                            v38 = AutoBridge.l.hitResult;
                        }
                        var19_12 = (BlockHitResult)v38;
                        var20_13 = var19_12.getBlockPos().offset(0, 0, 0);
                        
                        v41 = var19_12.getDirection();
                        v42 = Direction.UP;
                        if (var16_9 != false) break block102;
                    
                        {
                            if (v41 == v42) return;
                        }
                        v41 = var19_12.getDirection();
                        v42 = Direction.DOWN;
                    }
                    if (v41 == v42) {
                        return;
                    }
                    var21_14 = var20_13.relative(var19_12.getDirection());
                    
                    v45 = AutoBridge.l.level.isUnobstructed(AutoBridge.l.level.getBlockState(var21_14), var21_14, CollisionContext.empty());
                    if (var16_9 != false) break block103;
                    if (v45 == 0) {
                        return;
                    }
                
                    cfr_temp_2 = (double)var20_13.getY() - (Math.floor(AutoBridge.l.player.getY()) - 1.0);
                    v45 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                
                if (var16_9 != false) break block104;
            
                {
                    if (v45 != 0) return;
                    cfr_temp_3 = AutoBridge.l.player.position().distanceTo(AutoBridge.l.hitResult.getLocation()) - 3.0;
                    v45 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                }
            }
            
            if (v45 >= 0) return;
            v50 = AutoBridge.l.player;
        
            var22_15 = v50.getItemInHand(InteractionHand.MAIN_HAND);
            
            if (var16_9 != false) break block105;
        
            {
                if (var22_15.getItem() instanceof BlockItem == false) return;
            }
            ((KeyBindingAccessor)AutoBridge.l.options.keyUse).setClickCount(1);
            this.E.a(new Object[0]);
        }
        this.B.e(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        F = 100558184854061L;
        I = new HashMap(13);
        long l = F ^ 0x66EF0A8FE985L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1647647296805682066L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                J = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AutoBridge();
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

