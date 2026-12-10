/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.RespawnAnchorBlock
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnyAnchorMode;
import dev.boze.client.enums.ChargedSneakingMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.OnceMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.VanillaDynamicMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.DoubleState;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState4;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AnchorTrigger
extends Module {
    public static final AnchorTrigger x;
    private final ModeOption y;
    private final ValueSetting9 z;
    private final ToggleOption A;
    private final ModeOption B;
    private final ValueSetting2 C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final SliderOption G;
    private final ToggleOption H;
    private final SliderOption I;
    private final SliderOption J;
    private final ToggleOption K;
    private final ModeOption L;
    private final Value0Setting M;
    private final ToggleOption N;
    private final ValueSetting9 O;
    private final Value0Setting P;
    private final RangeSliderOption Q;
    private KeybindSetting R;
    private final ToggleOption S;
    private final ToggleOption T;
    private float U;
    private final DoubleState V;
    private final LongState16 W;
    private final LongState16 X;
    private final LongState16 Y;
    private final LongState16 Z;
    private boolean aa;
    private LongState16 ab;
    private LongState16 ac;
    private long ad;
    private final ConcurrentHashMap ae;
    private boolean af;
    private ChargedSneakingMode ag;
    private BlockPos ah;
    private final LongState16 ai;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    public AnchorTrigger() {
        long l;
        long l2 = l = bb ^ 0x448A8ED9FE00L;
        long l3 = l2 ^ 0x2FD4E42DA622L;
        long l4 = l2 ^ 0x67B9187C31DL;
        super("AnchorTrigger", "Automatically clicks anchors", HudGraphMode.Legit, l4);
        this.y = new ModeOption("Mode", OnceMode.Normal, "Trigger mode\n - Normal: Default behavior\n - Once: Disables after exploding an anchor\n - OnceAuto: Once + places anchor on enable");
        this.z = new ValueSetting9("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.A = new ToggleOption("AutoSwap", true, "Automatically swap");
        this.B = new ModeOption("DefaultItem", AnyAnchorMode.Any, "Default item to swap back to");
        this.C = new ValueSetting2("Slot", 0, 0, 8, 1, "Default slot to swap back to", () -> {
            boolean bl;
            long l = bb ^ 0x641568A53E4DL;
            
            bl = this.B.a() == AnyAnchorMode.Slot;
        
            return bl;
        });
        this.D = new ToggleOption("Break", true, "Break anchors (right click without glowstone)");
        this.E = new ToggleOption("Glowstone", true, "Glowstone (right click with glowstone)");
        this.F = new ToggleOption("SafeAnchor", false, "Place glowstone block between you and anchor before exploding\nCharges anchor -> sneaks to place protection glowstone -> explodes");
        this.G = new SliderOption("SafeDelay", 2.0, 0.0, 10.0, 0.01, "Sneak delay before/after placing protection (in ticks)", this.F::a);
        this.H = new ToggleOption("OnlyOwn", false, "Only break/glowstone anchors that you placed");
        this.I = new SliderOption("BreakDelay", 10.0, 0.0, 20.0, 0.01, "Delay after breaking to break again");
        this.J = new SliderOption("GlowstoneDelay", 10.0, 0.0, 20.0, 0.01, "Delay after placing glowstone to place again");
        this.K = new ToggleOption("OnlyWhenHolding", false, "Only place when holding right click");
        this.L = new ModeOption("PlaceClicking", VanillaDynamicMode.Normal, "Place (right) click mode");
        this.M = new Value0Setting("CPS", new int[]{4, 8}, 1, 20, 1, "Right clicks per second");
        this.N = new ToggleOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n");
        this.O = new ValueSetting9("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            boolean bl;
            long l = bb ^ 0x5122B02A377FL;
            
            bl = this.L.a() == VanillaDynamicMode.Vanilla;
        
            return bl;
        });
        this.P = new Value0Setting("SwapDelay", new int[]{2, 5}, 0, 20, 1, "Delay after swapping to place");
        this.Q = new RangeSliderOption("ReactionTime", new double[]{1.0, 3.0}, 0.0, 10.0, 0.01, "Reaction time in ticks for target changes");
        this.R = new KeybindSetting("Anchor", ClientComponent113.a(new Object[0]), "Place anchor");
        this.S = new ToggleOption("DisableOnDeath", true, "Disable when you die");
        this.T = new ToggleOption("DisableOnTP", true, "Disable when you get teleported");
        this.U = 0.0f;
        this.V = new DoubleState(this.L, this.M, this.N, this.O, l3);
        this.W = new LongState16();
        this.X = new LongState16();
        this.Y = new LongState16();
        this.Z = new LongState16();
        this.aa = false;
        this.ab = new LongState16();
        this.ac = new LongState16();
        this.ad = 0L;
        this.ae = new ConcurrentHashMap();
        this.af = true;
        this.ag = ChargedSneakingMode.None;
        this.ah = null;
        this.ai = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block7: {
            AnchorTrigger anchorTrigger;
            block8: {
                long l = (Long)objectArray[0];
                long l2 = l ^ 0x7E7D264BDB3AL;
                this.U = 0.0f;
                this.af = true;
                CallSite callSite = ZkmStringPool.a("r", (long)-388376601373636468L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-291456224408277334L, (long)l);
                anchorTrigger = this;
                if (callSite == false) break block7;
            
                {
                    if (anchorTrigger.y.a() != OnceMode.OnceAuto) break block8;
                }
                this.aa = true;
                this.ac.a(new Object[0]);
                return;
            }
            anchorTrigger = this;
        }
        anchorTrigger.aa = false;
    }

    @Override
    public void l() {
        long l = bb ^ 0x41B76895FD51L;
        long l2 = l ^ 0x3B746D43256CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)406114596518727932L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block12: {
            block13: {
                block11: {
                    var2_2 = (Long)var1_1[0];
                    var2_2 = AnchorTrigger.bb ^ var2_2;
                    var4_3 = ZkmStringPool.a("r", (long)-2488380895134535833L, (long)var2_2);
                    
                    v0 = this.ag;
                    v1 = ChargedSneakingMode.Sneaking;
                    if (var4_3 == false) break block11;
                
                    {
                        if (v0 == v1) ** GOTO lbl25
                        if (var2_2 < 0L) break block12;
                        v0 = this.ag;
                    }
                    v1 = ChargedSneakingMode.Unsneaking;
                }
                
                if (v0 != v1) break block13;
lbl25:
                // 2 sources

                AnchorTrigger.l.options.keyShift.setDown(false);
            
            }
            this.ag = ChargedSneakingMode.None;
            this.ah = null;
        }
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            boolean bl;
            block6: {
                long l = bb ^ 0x24C84F5F9DF4L;
                CallSite callSite = ZkmStringPool.a("r", (long)7424296988998803106L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                
                bl = this.H.a();
                if (callSite != false) break block5;
                if (bl) break block6;
            
                return;
            }
            bl = this.ae.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l2 = bb ^ 0xA0800E876B9L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-8339179940374022673L, (long)l2);
                        
                        long l3 = System.currentTimeMillis() - (Long)entry.getValue() - mb;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        block14: {
            AnchorTrigger anchorTrigger;
            int n;
            long l;
            block13: {
                l = bb ^ 0x57A0BFFB0D49L;
                CallSite callSite = ZkmStringPool.a("r", (long)-597547537131237857L, (long)l);
                
                if (keyRepeatState.g != PressRepeatMode.Press) {
                    return;
                }
            
                
                n = this.R.a(new Object[0]).c(new Object[0]);
                if (callSite != false) break block13;
            
                {
                    if (n == 0) break block14;
                    n = this.R.a(new Object[0]).a(new Object[0]);
                }
            }
            
            if (n != keyRepeatState.d) break block14;
            this.aa = true;
            anchorTrigger = this;
        
            anchorTrigger.ac.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState moduleState) {
        block14: {
            AnchorTrigger anchorTrigger;
            int n;
            long l;
            block13: {
                l = bb ^ 0x153C3137C73BL;
                CallSite callSite = ZkmStringPool.a("r", (long)4451622632666612845L, (long)l);
                
                if (moduleState.f != PressRepeatMode.Press) {
                    return;
                }
            
                
                n = this.R.a(new Object[0]).c(new Object[0]);
                if (callSite != false) break block13;
            
                {
                    if (n != 0) break block14;
                    n = this.R.a(new Object[0]).a(new Object[0]);
                }
            }
            
            if (n != moduleState.d) break block14;
            this.aa = true;
            anchorTrigger = this;
        
            anchorTrigger.ac.a(new Object[0]);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=53)
    public void a(ModuleState4 moduleState4) {
        block13: {
            float f;
            CallSite callSite;
            long l;
            block12: {
                l = bb ^ 0xC07A0368869L;
                callSite = ZkmStringPool.a("r", (long)8210692348890743778L, (long)l);
                
                float f2 = this.U - 0.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (callSite == false) break block12;
            
                {
                    if (f <= 0) break block13;
                }
                f = (float)moduleState4.a(new Object[0]);
            }
            if (f == false) {
                double d;
                double d2;
                block16: {
                    double d3;
                    double d4;
                    double d5;
                    block14: {
                        block15: {
                            d2 = (double)(this.U * this.z.a(new Object[0]).floatValue()) * Math.random();
                            d = (double)(this.U * this.z.a(new Object[0]).floatValue()) * Math.random();
                            
                            double d6 = Math.random() - 0.5;
                            d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                            if (callSite == false) break block14;
                            if (d5 <= 0) break block15;
                        
                            d2 *= -1.0;
                        }
                        
                        double d7 = Math.random() - 0.5;
                        d5 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                    
                    }
                    
                    if (d5 <= 0) break block16;
                    d4 = d;
                    d3 = -1.0;
                
                    d = d4 * d3;
                }
                moduleState4.d += d2;
                moduleState4.e += d;
                moduleState4.b(new Object[]{true});
                this.U = 0.0f;
            }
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
    public void a(SingletonHolder2 var1_1) {
        block206: {
            block205: {
                block203: {
                    block204: {
                        block202: {
                            block201: {
                                block200: {
                                    block199: {
                                        block198: {
                                            var2_2 = AnchorTrigger.bb ^ 103928599996488L;
                                            var4_3 = ZkmStringPool.a("r", (long)1284493129241125827L, (long)var2_2);
                                            
                                            if (!this.A.a().booleanValue()) {
                                                return;
                                            }
                                        
                                            
                                            if (!this.aa) break block198;
                                        
                                            var5_4 = Items.RESPAWN_ANCHOR;
                                            
                                            v2 = AnchorTrigger.l.player.getMainHandItem().getItem();
                                            v3 = var5_4;
                                        
                                            {
                                                if (v2 == v3) return;
                                            }
                                            if (AnchorTrigger.l.player.getOffhandItem().getItem() == var5_4) {
                                                return;
                                            }
                                            var6_6 = 0;
                                            while (var6_6 < 9) {
                                                
                                                v6 = AnchorTrigger.l;
                                            
                                                {
                                                    if (v6.player.getInventory().getItem(var6_6).getItem() != var5_4) ** GOTO lbl44
                                                }
                                                
                                                ((KeyBindingAccessor)AnchorTrigger.l.options.keyHotbarSlots[var6_6]).setClickCount(1);
                                                this.W.a(new Object[0]);
                                                this.P.g(new Object[0]);
                                                return;
lbl44:
                                                // 1 sources

                                                ++var6_6;
                                            
                                            }
                                            return;
                                        }
                                        
                                        v10 = this.F.a();
                                    
                                        if (v10) {
                                            
                                            v12 = this.ag;
                                            v13 = ChargedSneakingMode.None;
                                        
                                            {
                                                if (v12 == v13) break block199;
                                            }
                                            
                                            if (this.ag == ChargedSneakingMode.Protected) break block199;
                                            v16 = true;
                                            break block200;
                                        
                                        }
                                    }
                                    v16 = false;
                                }
                                var5_5 = v16;
                                
                                v18 = this.K.a();
                            
                                {
                                    if (!v18) break block201;
                                }
                                
                                if (AnchorTrigger.l.options.keyUse.isDown()) break block201;
                            
                                if (!var5_5) {
                                    return;
                                }
                            }
                            var6_7 = null;
                            
                            v22 = AnchorTrigger.l.hitResult;
                        
                            {
                                if (v22 == null) return;
                            }
                            var8_8 = AnchorTrigger.l.hitResult;
                            
                            v25 = var8_8;
                        
                            {
                                if (v25 instanceof BlockHitResult == false) return;
                            }
                            var7_10 = (BlockHitResult)var8_8;
                            
                            if (AnchorTrigger.l.level.getBlockState(var7_10.getBlockPos()).getBlock() != Blocks.RESPAWN_ANCHOR) return;
                        
                            {
                                v32 = this.H.a();
                                if (!v32) break block202;
                            }
                            if (!this.ae.containsKey(var7_10.getBlockPos())) {
                                return;
                            }
                        }
                        var8_9 = (Integer)AnchorTrigger.l.level.getBlockState(var7_10.getBlockPos()).getValue((Property)RespawnAnchorBlock.CHARGE);
                        
                        v33 = var8_9;
                    
                        {
                            if (v33 != 0) break block203;
                            if (this.E.a().booleanValue()) break block204;
                            return;
                        }
                    }
                    var6_7 = Items.GLOWSTONE;
                    break block205;
                }
                
                
                if (var8_9 <= 0) break block205;
            
                v38 = this.F.a();
            
                
                
                if (!v38) ** GOTO lbl-1000
            
            
                {
                    if (this.ag == ChargedSneakingMode.Charged) ** GOTO lbl-1000
                }
                
                
                if (this.ag == ChargedSneakingMode.Sneaking) ** GOTO lbl-1000
            
            
                {
                    v47 = this.ag;
                }
                if (v47 == ChargedSneakingMode.Unsneaking) lbl-1000:
                // 3 sources

                {
                    var6_7 = Items.GLOWSTONE;
                } else if (!this.D.a().booleanValue()) {
                    return;
                }
            }
            
            v48 = var6_7;
        
            {
                if (v48 == null) ** GOTO lbl238
                if (AnchorTrigger.l.player.getInventory().getSelectedItem().getItem() == var6_7) ** GOTO lbl238
            }
            if (AnchorTrigger.l.player.getOffhandItem().getItem() == var6_7) ** GOTO lbl238
            for (var8_9 = 0; var8_9 < 9; ++var8_9) {
                
                
                v54 = AnchorTrigger.l;
            
            
                {
                    if (v54.player.getInventory().getItem(var8_9).getItem() != var6_7) continue;
                }
                
                ((KeyBindingAccessor)AnchorTrigger.l.options.keyHotbarSlots[var8_9]).setClickCount(1);
                this.W.a(new Object[0]);
                this.P.g(new Object[0]);
                break;
            
            }
            
            return;
lbl238:
            // 3 sources

            v59 = var6_7;
        
            
            
            if (v59 != null) return;
        
            v62 = AnchorTrigger.l.player.getInventory().getSelectedItem().getItem();
        
            
            if (v62 != Items.GLOWSTONE) return;
        
            {
                if (this.B.a() != AnyAnchorMode.Slot) break block206;
            }
            ((KeyBindingAccessor)AnchorTrigger.l.options.keyHotbarSlots[this.C.a(new Object[0])]).setClickCount(1);
            this.W.a(new Object[0]);
            this.P.g(new Object[0]);
            return;
        }
        var8_9 = 0;
        while (var8_9 < 9) {
            block208: {
                block212: {
                    block211: {
                        block210: {
                            block209: {
                                block207: {
                                    
                                    v67 = this.B.a();
                                    v68 = AnyAnchorMode.Any;
                                
                                    {
                                        if (v67 != v68) break block207;
                                        if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() != Items.GLOWSTONE) break block208;
                                    }
                                }
                                
                                
                                if (this.B.a() != AnyAnchorMode.Crystal) break block209;
                            
                            
                                {
                                    if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() == Items.END_CRYSTAL) break block208;
                                }
                            }
                            
                            
                            if (this.B.a() != AnyAnchorMode.Gapple) break block210;
                        
                        
                            {
                                if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() == Items.GOLDEN_APPLE) break block208;
                            }
                            if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() == Items.ENCHANTED_GOLDEN_APPLE) break block208;
                        }
                        
                        
                        if (this.B.a() != AnyAnchorMode.Sword) break block211;
                    
                    
                        {
                            if (AnchorTrigger.l.player.getInventory().getItem(var8_9).is(ItemTags.SWORDS)) break block208;
                        }
                    }
                    
                    
                    if (this.B.a() != AnyAnchorMode.Totem) break block212;
                
                
                    {
                        if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() == Items.TOTEM_OF_UNDYING) break block208;
                    }
                }
                
                if (this.B.a() == AnyAnchorMode.Anchor) {
                }
                ** GOTO lbl381
            
                {
                    if (AnchorTrigger.l.player.getInventory().getItem(var8_9).getItem() != Items.RESPAWN_ANCHOR) ** GOTO lbl381
                }
            }
            ((KeyBindingAccessor)AnchorTrigger.l.options.keyHotbarSlots[var8_9]).setClickCount(1);
            this.W.a(new Object[0]);
            this.P.g(new Object[0]);
            
            return;
lbl381:
            // 2 sources

            ++var8_9;
        
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler(priority=53)
    public void a(ClientComponent8 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [104[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block28: {
            block29: {
                block30: {
                    block27: {
                        var2_2 = AnchorTrigger.bb ^ 133027381771294L;
                        var6_3 = var1_1.c;
                        var4_4 = ZkmStringPool.a("r", (long)496023720940076872L, (long)var2_2);
                        
                        v0 = var6_3;
                        if (var4_4 != false) break block27;
                    
                        {
                            if (!(v0 instanceof ServerboundUseItemOnPacket)) break block28;
                        }
                        v0 = var6_3;
                    }
                    var5_5 = (ServerboundUseItemOnPacket)v0;
                    
                    v3 = this.H.a();
                    if (var4_4 != false) break block29;
                
                    {
                        if (!v3) break block30;
                        ** if (AnchorTrigger.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)436633418386551264L, (long)var2_2)).getItem() != Items.RESPAWN_ANCHOR) goto lbl35
                    }
lbl-1000:
                    // 1 sources

                    {
                        this.ae.put(ZkmStringPool.a("\u00fd", (Object)var5_5, (long)408620566862305644L, (long)var2_2).getBlockPos().relative(ZkmStringPool.a("\u00fd", (Object)var5_5, (long)408620566862305644L, (long)var2_2).getDirection()), System.currentTimeMillis());
                    }
                }
                
                v3 = this.F.a();
            
            }
            if (v3) {
                block31: {
                    
                    if (this.ag != ChargedSneakingMode.None || AnchorTrigger.l.player.getItemInHand((InteractionHand)ZkmStringPool.a("\u00fd", (Object)var5_5, (long)436633418386551264L, (long)var2_2)).getItem() != Items.GLOWSTONE) break block28;
                
                    var6_3 = ZkmStringPool.a("\u00fd", (Object)var5_5, (long)408620566862305644L, (long)var2_2).getBlockPos();
                    
                    if (var4_4 != false) break block31;
                
                    {
                        if (AnchorTrigger.l.level.getBlockState((BlockPos)var6_3).getBlock() != Blocks.RESPAWN_ANCHOR) break block28;
                    }
                    this.ag = ChargedSneakingMode.Charged;
                    this.ah = var6_3;
                }
                this.ai.a(new Object[0]);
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
    public void a(ModuleState12 moduleState12) {
        block10: {
            boolean bl;
            long l;
            long l2;
            block9: {
                l2 = bb ^ 0x34E236FB0DC6L;
                l = l2 ^ 0x18D136E1F072L;
                CallSite callSite = ZkmStringPool.a("r", (long)-632062038052303216L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite != false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.S.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-810020256429250696L, (long)l2);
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
                        long l4 = l2 = bb ^ 0x35BD42CF3610L;
                        l = l4 ^ 0x198E42D5CBA4L;
                        l3 = l4 ^ 0x5CC60FA406D9L;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)-3680435181869189818L, (long)l2);
                        
                        packet = packet2;
                        if (callSite != false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.T.a().booleanValue();
                    if (callSite != false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite != false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3553939139751623886L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite != false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = AnchorTrigger.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-3712260964421254698L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3525127182439555922L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block74: {
            block81: {
                block82: {
                    block83: {
                        block86: {
                            block76: {
                                block77: {
                                    block79: {
                                        block80: {
                                            block85: {
                                                block78: {
                                                    block84: {
                                                        block75: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var4_3 = (var2_2 = AnchorTrigger.bb ^ var2_2) ^ 36258870425670L;
                                                            var6_4 = ZkmStringPool.a("r", (long)3128096473078421881L, (long)var2_2);
                                                            
                                                            if (var6_4 == false) return false;
                                                            if (AnchorTrigger.l.hitResult == null) break block74;
                                                        
                                                            var8_5 = AnchorTrigger.l.hitResult;
                                                            
                                                            if (!(var8_5 instanceof BlockHitResult)) break block74;
                                                        
                                                            var7_6 = (BlockHitResult)var8_5;
                                                            
                                                            
                                                            if (AnchorTrigger.l.level.getBlockState(var7_6.getBlockPos()).getBlock() != Blocks.RESPAWN_ANCHOR) break block74;
                                                        
                                                        
                                                            {
                                                                v8 = this.H.a();
                                                                if (!v8) break block75;
                                                            }
                                                            v9 = this.ae.containsKey(var7_6.getBlockPos());
                                                            v10 = var6_4;
                                                            if (var2_2 <= 0L) ** GOTO lbl56
                                                            if (v10 != false) {
                                                                if (v9 == 0) {
                                                                    this.X.a(new Object[0]);
                                                                    this.Q.e(new Object[0]);
                                                                    return false;
                                                                } else {
                                                                    ** GOTO lbl51
                                                                }
                                                            }
                                                            break block84;
                                                        }
                                                        v9 = (Integer)AnchorTrigger.l.level.getBlockState(var7_6.getBlockPos()).getValue((Property)RespawnAnchorBlock.CHARGE);
                                                    }
                                                    
                                                    v10 = var6_4;
lbl56:
                                                    // 2 sources

                                                    if (var2_2 > 0L) {
                                                        if (v10 == false) break block76;
                                                    }
                                                    ** GOTO lbl130
                                                
                                                    {
                                                        if (v9 != 0) break block77;
                                                        if (!this.E.a().booleanValue()) break block78;
                                                    }
                                                    v16 = AnchorTrigger.l.player.getInventory().getSelectedItem().getItem();
                                                    v17 = Items.GLOWSTONE;
                                                    if (var2_2 < 0L) break block85;
                                                    if (v16 == v17) ** GOTO lbl-1000
                                                }
                                                v16 = AnchorTrigger.l.player.getOffhandItem().getItem();
                                                v17 = Items.GLOWSTONE;
                                            }
                                            
                                            if (v16 != v17) break block79;
                                        
lbl-1000:
                                            // 2 sources

                                            {
                                                v21 = new Object[2];
                                                v21[1] = this.Q.d(new Object[0]) * 50.0;
                                                v21[0] = var4_3;
                                                v22 = this.X.a(v21);
                                                v23 = var6_4;
                                                if (var2_2 <= 0L) ** GOTO lbl115
                                                if (v23 == false) break block80;
                                                if (v22 == false) return false;
                                            }
                                            v24 = new Object[2];
                                            v24[1] = this.J.a(new Object[0]) * 50.0;
                                            v24[0] = var4_3;
                                            v22 = this.Z.a(v24);
                                        }
                                        
                                        v23 = var6_4;
lbl115:
                                        // 2 sources

                                        if (v23 == false) return v22;
                                        if (v22 == false) return false;
                                        return true;
                                    
                                    }
                                    this.X.a(new Object[0]);
                                    this.Q.e(new Object[0]);
                                    return false;
                                }
                                v9 = (Integer)AnchorTrigger.l.level.getBlockState(var7_6.getBlockPos()).getValue((Property)RespawnAnchorBlock.CHARGE);
                            }
                            
                            v10 = var6_4;
lbl130:
                            // 2 sources

                            if (v10 == false) return (boolean)v9;
                        
                            {
                                if (v9 <= 0) break block81;
                                v32 = this.D.a();
                            }
                            if (!v32) break block82;
                            v33 = AnchorTrigger.l.player.getInventory().getSelectedItem().getItem();
                            v34 = Items.GLOWSTONE;
                            if (var2_2 <= 0L) break block86;
                            if (v33 == v34) break block82;
                            v33 = AnchorTrigger.l.player.getOffhandItem().getItem();
                            v34 = Items.GLOWSTONE;
                        }
                        
                        if (v33 == v34) break block82;
                    
                        {
                            v38 = new Object[2];
                            v38[1] = this.Q.d(new Object[0]) * 50.0;
                            v38[0] = var4_3;
                            v39 = this.X.a(v38);
                            v40 = var6_4;
                            if (var2_2 < 0L) ** GOTO lbl190
                            if (v40 == false) break block83;
                            if (v39 == false) return false;
                        }
                        v41 = new Object[2];
                        v41[1] = this.I.a(new Object[0]) * 50.0;
                        v41[0] = var4_3;
                        v39 = this.Y.a(v41);
                    }
                    
                    v40 = var6_4;
lbl190:
                    // 2 sources

                    if (v40 == false) return v39;
                    if (v39 == false) return false;
                    return true;
                
                }
                this.X.a(new Object[0]);
                this.Q.e(new Object[0]);
                return false;
            }
            v43 = new Object[2];
            v43[1] = this.Q.d(new Object[0]) * 50.0;
            v43[0] = var4_3;
            v9 = (int)this.X.a(v43);
            return (boolean)v9;
        }
        this.X.a(new Object[0]);
        this.Q.e(new Object[0]);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block30: {
            block31: {
                block29: {
                    block28: {
                        var2_2 = (Long)var1_1[0];
                        v0 = var2_2 = AnchorTrigger.bb ^ var2_2;
                        var4_3 = v0 ^ 96267005942653L;
                        var6_4 = v0 ^ 106727266377206L;
                        var8_5 = ZkmStringPool.a("r", (long)-8153350683426915127L, (long)var2_2);
                        
                        v1 = new Object[2];
                        v1[1] = (double)this.ad;
                        v1[0] = var6_4;
                        v2 = this.ab.a(v1);
                        if (var8_5 == false) return v2;
                        if (v2) break block28;
                        return false;
                    
                    }
                    
                    v4 = AnchorTrigger.l;
                
                    {
                        if (v4.player.getMainHandItem().getItem() == Items.RESPAWN_ANCHOR) break block29;
                        ** if (AnchorTrigger.l.player.getOffhandItem().getItem() == Items.RESPAWN_ANCHOR) goto lbl39
                    }
lbl38:
                    // 1 sources

                    return false;
                }
                var10_6 = AnchorTrigger.l.hitResult;
                
                if (!(var10_6 instanceof BlockHitResult)) break block30;
            
                var9_7 = (BlockHitResult)var10_6;
                
                v10 = new Object[2];
                v10[1] = var9_7.getBlockPos();
                v10[0] = var4_3;
                v11 = ClientComponent94.e(v10);
            
                {
                    if (!v11) break block31;
                    ** if (AnchorTrigger.l.player.isShiftKeyDown()) goto lbl69
                }
lbl68:
                // 1 sources

                return false;
            }
            v16 = new Object[2];
            v16[1] = this.Q.d(new Object[0]) * 50.0;
            v16[0] = var6_4;
            return this.X.a(v16);
        }
        this.X.a(new Object[0]);
        this.Q.e(new Object[0]);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block53: {
            block54: {
                block46: {
                    block51: {
                        block52: {
                            block50: {
                                block49: {
                                    block55: {
                                        block48: {
                                            block47: {
                                                block45: {
                                                    block43: {
                                                        block44: {
                                                            var7_2 = (KeyMapping)var1_1[0];
                                                            var4_3 = (Integer)var1_1[1];
                                                            var8_4 = (DoubleState)var1_1[2];
                                                            var5_5 = (ClientComponent8)var1_1[3];
                                                            var2_6 = (Integer)var1_1[4];
                                                            var3_7 = (Integer)var1_1[5];
                                                            var6_8 = (Boolean)var1_1[6];
                                                            v0 = var9_9 = ((long)var4_3 << 48 | (long)var2_6 << 32 >>> 16 | (long)var3_7 << 48 >>> 48) ^ AnchorTrigger.bb;
                                                            var11_10 = v0 ^ 101907382737288L;
                                                            var13_11 = v0 ^ 53636313532399L;
                                                            var15_12 = ZkmStringPool.a("r", (long)3447627519275751026L, (long)var9_9);
                                                            
                                                            v1 = var7_2.isDown();
                                                            if (var15_12 != false) break block43;
                                                        
                                                            {
                                                                if (v1 != 0) break block44;
                                                                if (var6_8) ** GOTO lbl115
                                                            }
                                                        }
                                                        v6 = new Object[1];
                                                        v6[0] = var11_10;
                                                        v1 = var8_4.a(v6);
                                                    }
                                                    var16_13 = v1;
                                                    
                                                    v7 = var16_13;
                                                    v8 = var15_12;
                                                    if (var3_7 >= 0) {
                                                        if (v8 != false) break block45;
                                                    }
                                                    ** GOTO lbl55
                                                
                                                    {
                                                        if (v7 <= 0) break block46;
                                                    }
                                                    v7 = ((KeyBindingAccessor)var7_2).getClickCount();
                                                }
                                                
                                                v8 = var15_12;
lbl55:
                                                // 2 sources

                                                if (v8 != false) break block47;
                                            
                                                {
                                                    if (v7 != 0) break block46;
                                                    ((KeyBindingAccessor)var7_2).setClickCount(1);
                                                    var5_5.a(new Object[0]);
                                                    v14 = this;
                                                    if (var15_12 != false) break block48;
                                                }
                                                cfr_temp_0 = v14.z.a(new Object[0]).floatValue() - 0.0f;
                                                v7 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            }
                                            if (v7 <= 0) break block55;
                                            v14 = this;
                                        }
                                        v14.U += 1.0f;
                                    }
                                    
                                    v15 = AnchorTrigger.l.player.getMainHandItem().getItem();
                                    v16 = Items.GLOWSTONE;
                                    if (var3_7 <= 0 || var15_12 != false) break block49;
                                
                                    {
                                        if (v15 == v16) ** GOTO lbl-1000
                                    }
                                    v15 = AnchorTrigger.l.player.getOffhandItem().getItem();
                                    v16 = Items.GLOWSTONE;
                                }
                                
                                if (v15 != v16) break block50;
                            
lbl-1000:
                                // 2 sources

                                {
                                    this.Z.a(new Object[0]);
                                    v21 /* !! */  = var15_12;
                                    if (var3_7 < 0) break block51;
                                    if (v21 /* !! */  == false) break block52;
                                }
                            }
                            this.Y.a(new Object[0]);
                        }
                        v21 /* !! */  = (CallSite)true;
                    }
                    return (boolean)v21 /* !! */ ;
                }
                
                v22 /* !! */  = var15_12;
                if (var4_3 < 0) break block53;
                if (v22 /* !! */  == false) break block54;
lbl115:
                // 2 sources

                v23 = new Object[1];
                v23[0] = var13_11;
                var8_4.a(v23);
            
            }
            v22 /* !! */  = (CallSite)false;
        }
        return (boolean)v22 /* !! */ ;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 58507351424209L;
        fb = new HashMap(13);
        long l = bb ^ 0x2077E4AFF90BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7726160312302061199L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new AnchorTrigger();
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

