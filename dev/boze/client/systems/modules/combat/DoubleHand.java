/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.core.Vec3i
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.AnarchyGhostMode2;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.ClientComponent92;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.Vec3i;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class DoubleHand
extends Module {
    public static final DoubleHand x;
    private final ModeOption y;
    public final ClientColorBindingImpl z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ValueSetting9 D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ValueSetting9 I;
    private final ValueSetting9 J;
    private final RangeSliderOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    public final LongState16 N;
    private final LongState16 O;
    private boolean P;
    private int Q;
    private float R;
    private float S;
    private float T;
    private float U;
    private static final long V;
    private static final Map Y;

    private AnarchyGhostMode2 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = V ^ l) ^ 0x387BA56BB5BBL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)6169223757336690844L, (long)l) != false) {
            return AnarchyGhostMode2.Ghost;
        }
    
        return (AnarchyGhostMode2)this.y.a();
    }

    private boolean a() {
        boolean bl;
        long l = V ^ 0x251B4F839EC5L;
        long l2 = l ^ 0x47B0F585CD7FL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6698039692305141048L, (long)l) == AnarchyGhostMode2.Anarchy;
    
        return bl;
    }

    private boolean b() {
        boolean bl;
        long l = V ^ 0x7EF2A81F9A50L;
        long l2 = l ^ 0x1C591219C9EAL;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6368490598395840941L, (long)l) == AnarchyGhostMode2.Ghost;
    
        return bl;
    }

    private DoubleHand() {
        long l;
        long l2 = l = V ^ 0x89AA0581870L;
        long l3 = l2 ^ 0x7C9CC1C4F1CDL;
        long l4 = l2 ^ 0xAAED8C91D38L;
        super("DoubleHand", "Silent swaps to Totem in HotBar when not using other items", HudGraphMode.Combat, l4);
        this.y = new ModeOption("Mode", AnarchyGhostMode2.Anarchy, "The mode to use\n - Anarchy: 2b2t DoubleHand to prevent totem fails\n - Ghost: HotbarTotem, for legit servers\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = V ^ 0x1EE7BAF9E1DAL;
                    long l2 = l ^ 0x31C48FBEC35FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)2320174373328325218L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)2556203926040950392L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.l, "Second selected slot color", this::a);
        this.A = new ToggleOption("MultiTask", false, "Allow multi tasking\nPatched by default, few servers allow this\n");
        this.B = new ToggleOption("InInventory", true, "Double hand while in inventory", this::a);
        this.C = new ToggleOption("HoldingSword", true, "Double hand while holding sword\n");
        this.D = new ValueSetting9("Health", 12.0f, 1.0f, 36.0f, 0.5f, "Health at which to start double handing\n", this::a);
        this.E = new ToggleOption("Predict", false, "Predicts nearby explosive damage\nSubtracts the worst single hit from your health");
        this.F = new ToggleOption("Crystals", true, "Predict damage from nearby end crystals", l3, this.E::a, this.E);
        this.G = new ToggleOption("Beds", false, "Predict damage from nearby beds (non-overworld only)", l3, this.E::a, this.E);
        this.H = new ToggleOption("Anchors", false, "Predict damage from nearby charged respawn anchors (non-nether only)", l3, this.E::a, this.E);
        this.I = new ValueSetting9("OnceHealth", 6.0f, 1.0f, 20.0f, 0.1f, "Health to swap to a totem once\nWhen you reach this health, it will swap to a totem once\n", this::b);
        this.J = new ValueSetting9("StayHealth", 0.0f, 0.0f, 20.0f, 0.1f, "Health to swap to totem permanently\nWhen you reach this health, it will swap to a totem permanently\nYou won't be able to use other items until your health is above this value\nSetting this to 0 will disable this feature\n", this::b);
        this.K = new RangeSliderOption("Delay", new double[]{0.75, 2.5}, 0.0, 20.0, 0.25, "Delay in ticks between swaps", this::b);
        this.L = new ToggleOption("SwapBack", false, "Swap back once health goes above once health\nOr Offhand has Totem if IgnoreOffhand disabled\n", this::b);
        this.M = new ToggleOption("IgnoreOffhand", false, "Still swaps even when holding a totem in Offhand", this::b);
        this.N = new LongState16();
        this.O = new LongState16();
        this.P = false;
        this.Q = -1;
        this.p = true;
        this.z.o = true;
        this.z.h(new Object[]{ALLSimpleMode.SIMPLE});
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.z}}, (long)-2814778546699885297L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        long l;
        long l2;
        block15: {
            Object object;
            long l3;
            long l4;
            block14: {
                long l5 = l2 = V ^ 0x153A7C259B1AL;
                l4 = l5 ^ 0x65FA756F7958L;
                l3 = l5 ^ 0x47ED8168EFFCL;
                long l6 = l5 ^ 0x5C6C49A692D6L;
                l = l5 ^ 0x1C948A32A094L;
                CallSite callSite = ZkmStringPool.a("r", (long)6553548422776844450L, (long)l2);
                
                if (clientComponent8.b == SequentialVanillaMode.Vanilla) return;
            
                {
                    object = ZkmStringPool.a("\u00fd", (Object)this, (long)6426229106686883460L, (long)l2);
                    if (callSite != null) break block14;
                }
                if (object != false) {
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l6;
                object = PacketComponent2.c(objectArray);
            }
            
            if (object == false) break block15;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                if (PacketComponent2.a(objectArray) == this) break block15;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                if (PacketComponent2.l(objectArray2)) break block15;
                return;
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6463410173642149011L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block12: {
            long l;
            long l2;
            block13: {
                block11: {
                    CallSite callSite;
                    block10: {
                        l2 = (Long)objectArray[0];
                        l = (l2 = V ^ l2) ^ 0x60A286F99D59L;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)7439838451922652527L, (long)l2);
                        
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7263455014086528337L, (long)l2);
                        if (callSite2 != null) break block10;
                    
                        {
                            if (callSite == false) break block11;
                            if (l2 < 0L) break block12;
                            callSite = ZkmStringPool.a("\u00fd", (Object)this, (long)7269919640163437385L, (long)l2);
                        }
                    }
                    if (callSite == false) break block13;
                }
                return;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7241745839035330910L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block21: {
            block20: {
                block19: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = DoubleHand.V ^ var2_2;
                    var4_3 = v0 ^ 39871124116447L;
                    var6_4 = v0 ^ 70106499444469L;
                    var8_5 = v0 ^ 27619375843459L;
                    var10_6 = ZkmStringPool.a("r", (long)2797160053968669825L, (long)var2_2);
                    
                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)2675954302458727615L, (long)var2_2);
                    if (var10_6 != null) break block19;
                
                    {
                        if (v1 /* !! */  == false) return;
                    }
                    v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (long)2670052926977772199L, (long)var2_2);
                }
                
                v4 = var10_6;
                if (var2_2 >= 0L) {
                    if (v4 != null) break block20;
                }
                ** GOTO lbl38
            
                {
                    if (v1 /* !! */  != false) return;
                }
                v1 /* !! */  = (CallSite)this.A.a();
            }
            
            if (var2_2 <= 0L) break block21;
            v4 = var10_6;
lbl38:
            // 2 sources

            if (v4 != null) break block21;
            if (v1 /* !! */  != false) {
                return;
            }
        
            v8 = new Object[1];
            v8[0] = var6_4;
            v1 /* !! */  = (CallSite)PacketComponent2.c(v8);
        }
        
        if (v1 /* !! */  == false) return;
    
        {
            v11 = new Object[1];
            v11[0] = var4_3;
            if (PacketComponent2.a(v11) != this) return;
        }
        v12 = new Object[2];
        v12[1] = var8_5;
        v12[0] = this;
        PacketComponent2.i(v12);
        ((ClientPlayerInteractionManagerAccessor)DoubleHand.l.gameMode).callEnsureHasSentCarriedItem();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] var1_1) {
        block105: {
            block103: {
                block104: {
                    block107: {
                        block102: {
                            block100: {
                                block101: {
                                    block98: {
                                        block106: {
                                            block99: {
                                                block97: {
                                                    block96: {
                                                        block95: {
                                                            block93: {
                                                                block94: {
                                                                    block92: {
                                                                        block91: {
                                                                            var2_2 = (Long)var1_1[0];
                                                                            v0 = var2_2 = DoubleHand.V ^ var2_2;
                                                                            v1 = v0 ^ 61434883202877L;
                                                                            var4_3 = (int)(v1 >>> 32);
                                                                            var5_4 = (int)(v1 << 32 >>> 48);
                                                                            var6_5 = (int)(v1 << 48 >>> 48);
                                                                            var7_6 = v0 ^ 101254625204088L;
                                                                            var9_7 = v0 ^ 19447706556477L;
                                                                            var11_8 = v0 ^ 51170801388524L;
                                                                            var13_9 = v0 ^ 58325282518726L;
                                                                            var15_10 = v0 ^ 35637335115959L;
                                                                            var17_11 = v0 ^ 25858147534430L;
                                                                            var19_12 = v0 ^ 24732125130219L;
                                                                            var21_13 = v0 ^ 21817265098928L;
                                                                            var23_14 = ZkmStringPool.a("r", (long)4531334768955430066L, (long)var2_2);
                                                                            
                                                                            v2 /* !! */  = ClientComponent62.a;
                                                                            if (var23_14 != null) break block91;
                                                                            if (v2 /* !! */ ) {
                                                                                return;
                                                                            }
                                                                        
                                                                            v4 = new Object[2];
                                                                            v4[1] = var7_6;
                                                                            v4[0] = (boolean)this.A.a();
                                                                            v2 /* !! */  = ZkmStringPool.a("r", (Object)v4, (long)4384742993447985501L, (long)var2_2);
                                                                        }
                                                                        
                                                                        v5 = var23_14;
                                                                        if (var2_2 > 0L) {
                                                                            if (v5 != null) break block92;
                                                                        }
                                                                        ** GOTO lbl49
                                                                    
                                                                        {
                                                                            if (v2 /* !! */  != false) return;
                                                                        }
                                                                        v2 /* !! */  = this.A.a();
                                                                    }
                                                                    
                                                                    v5 = var23_14;
lbl49:
                                                                    // 2 sources

                                                                    if (v5 != null) break block93;
                                                                
                                                                    {
                                                                        if (v2 /* !! */ ) break block94;
                                                                        v2 /* !! */  = DoubleHand.l.gameMode.isDestroying();
                                                                        if (var23_14 != null) break block93;
                                                                    }
                                                                    if (v2 /* !! */  != false) return;
                                                                }
                                                                v12 = new Object[2];
                                                                v12[1] = 150.0;
                                                                v12[0] = var19_12;
                                                                v2 /* !! */  = this.N.a(v12);
                                                            }
                                                            if (!v2 /* !! */ ) {
                                                                return;
                                                            }
                                                            
                                                            v13 = DoubleHand.l;
                                                            if (var2_2 <= 0L || var23_14 != null) break block95;
                                                        
                                                            {
                                                                if (v13.player.inventoryMenu != DoubleHand.l.player.containerMenu) break block96;
                                                            }
                                                            v13 = DoubleHand.l;
                                                        }
                                                        
                                                        v16 = v13.gui.screen() instanceof InventoryScreen;
                                                        v17 = var23_14;
                                                        if (var2_2 >= 0L) {
                                                            if (v17 != null) break block97;
                                                        }
                                                        ** GOTO lbl115
                                                    
                                                        {
                                                            if (v16 != 0) break block96;
                                                            v16 = DoubleHand.l.player.isCreative();
                                                            if (var23_14 != null) break block98;
                                                        }
                                                        if (v16 == 0) break block106;
                                                    }
                                                    v16 = this.B.a().booleanValue();
                                                }
                                                
                                                v17 = var23_14;
lbl115:
                                                // 2 sources

                                                if (var2_2 >= 0L) {
                                                    if (v17 != null) break block99;
                                                }
                                                ** GOTO lbl129
                                            
                                                {
                                                    if (v16 == 0) return;
                                                }
                                                v16 = DoubleHand.l.gui.screen() instanceof InventoryScreen;
                                            }
                                            
                                            v17 = var23_14;
lbl129:
                                            // 2 sources

                                            if (v17 != null) break block98;
                                            if (v16 == 0) {
                                                return;
                                            }
                                        
                                        }
                                        v25 = new Object[4];
                                        v25[3] = (int)((char)var6_5);
                                        v25[2] = var5_4;
                                        v25[1] = var4_3;
                                        v25[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$swap$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                                        v16 = ClientComponent118.c(v25);
                                    }
                                    var24_15 /* !! */  = v16;
                                    
                                    v26 = new Object[1];
                                    v26[0] = var9_7;
                                    cfr_temp_0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)4370655590875723660L, (long)var2_2) - this.D.a(new Object[0]).floatValue();
                                    v27 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                    if (var23_14 != null) break block100;
                                
                                    {
                                        if (v27 /* !! */  > 0) break block101;
                                        if (this.C.a().booleanValue()) break block102;
                                    }
                                    v33 /* !! */  = DoubleHand.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                    v34 = var23_14;
                                    if (var2_2 < 0L) ** GOTO lbl185
                                    if (v34 != null) break block107;
                                    if (v33 /* !! */  == 0) break block102;
                                }
                                v27 /* !! */  = (reference)-1;
                            }
                            var24_15 /* !! */  = v27 /* !! */ ;
                        }
                        v35 = new Object[1];
                        v35[0] = var13_9;
                        v33 /* !! */  = PacketComponent2.c(v35);
                    }
                    
                    v34 = var23_14;
lbl185:
                    // 2 sources

                    if (var2_2 > 0L) {
                        if (v34 != null) break block103;
                    }
                    ** GOTO lbl239
                
                    {
                        if (v33 /* !! */  == 0) break block104;
                        v42 = new Object[1];
                        v42[0] = var11_8;
                        if (PacketComponent2.a(v42) != this) break block104;
                    }
                    if (var2_2 <= 0L) return;
                    v43 = new Object[1];
                    v43[0] = var15_10;
                    v44 = PacketComponent2.b(v43);
                    if (var23_14 != null) return;
                    if (var2_2 <= 0L) return;
                    if (v44 != var24_15 /* !! */ ) {
                        v45 = new Object[2];
                        v45[1] = var21_13;
                        v45[0] = this;
                        PacketComponent2.i(v45);
                    } else {
                        v46 = new Object[5];
                        v46[4] = var24_15 /* !! */ ;
                        v46[3] = var17_11;
                        v46[2] = SilentAltMode.Silent;
                        v46[1] = 2;
                        v46[0] = this;
                        v44 = (int)PacketComponent2.f(v46);
                        return;
                    }
                }
                v33 /* !! */  = var24_15 /* !! */ ;
            }
            
            v34 = var23_14;
lbl239:
            // 2 sources

            if (v34 != null) return;
        
            {
                if (v33 /* !! */  != -1) break block105;
                return;
            }
        }
        v49 = new Object[5];
        v49[4] = var24_15 /* !! */ ;
        v49[3] = var17_11;
        v49[2] = SilentAltMode.Silent;
        v49[1] = 2;
        v49[0] = this;
        v33 /* !! */  = (int)PacketComponent2.f(v49);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.P = false;
        this.Q = -1;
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
        block128: {
            block127: {
                block124: {
                    block126: {
                        block125: {
                            block130: {
                                block123: {
                                    block122: {
                                        block121: {
                                            block120: {
                                                v0 = var2_2 = DoubleHand.V ^ 84714597174216L;
                                                var4_3 = v0 ^ 36155015900415L;
                                                var6_4 = v0 ^ 43085481204009L;
                                                var8_5 = ZkmStringPool.a("r", (long)729787267193905264L, (long)var2_2);
                                                
                                                if (ZkmStringPool.a("\u00fd", (Object)this, (long)829998165329684189L, (long)var2_2) != false) return;
                                            
                                                
                                                if (ClientComponent62.a) {
                                                    return;
                                                }
                                            
                                                
                                                
                                                if (this.A.a().booleanValue()) break block120;
                                            
                                            
                                                {
                                                    if (DoubleHand.l.player.isUsingItem() != false) return;
                                                }
                                                v7 = DoubleHand.l.gameMode.isDestroying();
                                                
                                                if (v7) {
                                                    return;
                                                }
                                            
                                            }
                                            
                                            
                                            if (this.C.a().booleanValue()) break block121;
                                        
                                        
                                            {
                                                v12 = DoubleHand.l.player.getMainHandItem().is(ItemTags.SWORDS);
                                            }
                                            if (v12) {
                                                return;
                                            }
                                        }
                                        
                                        
                                        if (this.Q == -1) break block122;
                                    
                                    
                                        {
                                            if (DoubleHand.l.player.getMainHandItem().getItem() == Items.TOTEM_OF_UNDYING) break block122;
                                        }
                                        this.Q = DoubleHand.l.player.getInventory().getSelectedSlot();
                                    }
                                    
                                    v16 = new Object[2];
                                    v16[1] = this.K.d(new Object[0]) * 50.0;
                                    v16[0] = var6_4;
                                    v17 = this.O.a(v16);
                                
                                    if (!v17) {
                                        return;
                                    }
                                    v19 = new Object[1];
                                    v19[0] = var4_3;
                                    var9_6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)605031886539834190L, (long)var2_2);
                                    
                                    if (this.M.a().booleanValue()) break block123;
                                
                                    {
                                        if (DoubleHand.l.player.getOffhandItem().getItem() != Items.TOTEM_OF_UNDYING) break block123;
                                    }
                                    v22 = true;
                                    break block130;
                                }
                                v22 = false;
                            }
                            var10_7 = v22;
                            
                            if (DoubleHand.l.player.getMainHandItem().getItem() != Items.TOTEM_OF_UNDYING) break block124;
                        
                            {
                                cfr_temp_0 = var9_6 - this.I.a(new Object[0]).floatValue();
                                if ((cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1)) > 0) break block125;
                            }
                            if (var10_7 == false) return;
                        }
                        v29 = this.L.a();
                        
                        if (!v29) break block126;
                    
                        {
                            if (this.Q == -1) break block126;
                        }
                        ((KeyBindingAccessor)DoubleHand.l.options.keyHotbarSlots[this.Q]).setClickCount(1);
                        this.Q = -1;
                        this.O.a(new Object[0]);
                        this.K.e(new Object[0]);
                    }
                    this.P = false;
                    return;
                }
                
                if (!(var9_6 > this.I.a(new Object[0]).floatValue())) {
                }
                ** GOTO lbl159
            
                
                
                if (!var10_7) break block127;
            
lbl159:
                // 2 sources

                this.Q = -1;
            
            }
            
            if (var10_7) {
                return;
            }
        
            var11_8 = false;
            
            cfr_temp_1 = (double)this.J.a(new Object[0]).floatValue() - 0.0;
            v37 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        
            {
                if (v37 <= 0) ** GOTO lbl189
                cfr_temp_2 = var9_6 - this.J.a(new Object[0]).floatValue();
                if ((cfr_temp_2 == 0 ? 0 : (cfr_temp_2 < 0 ? -1 : 1)) > 0) ** GOTO lbl189
            }
            var11_8 = true;
            
            break block128;
lbl189:
            // 2 sources

            v41 = (cfr_temp_3 = var9_6 - this.I.a(new Object[0]).floatValue()) == 0 ? 0 : (cfr_temp_3 < 0 ? -1 : 1);
        
            
            
            if (v41 > 0) ** GOTO lbl208
        
        
            {
                if (this.P) ** GOTO lbl208
            }
            var11_8 = true;
            
            break block128;
lbl208:
            // 2 sources

            v46 = (cfr_temp_4 = var9_6 - this.I.a(new Object[0]).floatValue()) == 0 ? 0 : (cfr_temp_4 > 0 ? 1 : -1);
        
            
            
            if (v46 <= 0) break block128;
        
        
            {
                v52 = this.P;
                if (!v52) break block128;
            }
            this.P = false;
        }
        
        if (!var11_8) {
            return;
        }
    
        var12_9 = 0;
        while (var12_9 < 9) {
            block129: {
                
                if (DoubleHand.l.player.getInventory().getItem(var12_9).getItem() == Items.TOTEM_OF_UNDYING) {
                }
                ** GOTO lbl261
            
                {
                    v57 = this;
                    if (!v57.L.a().booleanValue()) break block129;
                }
                this.Q = DoubleHand.l.player.getInventory().getSelectedSlot();
            }
            ((KeyBindingAccessor)DoubleHand.l.options.keyHotbarSlots[var12_9]).setClickCount(1);
            this.P = true;
            this.O.a(new Object[0]);
            
            this.K.e(new Object[0]);
            return;
lbl261:
            // 1 sources

            ++var12_9;
        
        }
    }

    public void d(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        float f2 = ((Float)objectArray[1]).floatValue();
        float f3 = ((Float)objectArray[2]).floatValue();
        float f4 = ((Float)objectArray[3]).floatValue();
        this.R = f;
        this.S = f2;
        this.T = f3;
        this.U = f4;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(GuiHelper guiHelper) {
        long l;
        long l2;
        block5: {
            long l3;
            long l4 = l3 = V ^ 0x24D249453528L;
            l2 = l4 ^ 0x43EB9732216FL;
            long l5 = l4 ^ 0x7605B40841CEL;
            l = l4 ^ 0x7EF147DCE448L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            if (PacketComponent2.a(objectArray) != x) return;
        
            if (!DoubleHand.l.gui.hud.isHidden()) break block5;
            return;
        }
        FloatState5.c(new Object[0]);
        StringState9 stringState9 = this.z.a(new Object[0]);
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(stringState9.c);
        objectArray[5] = stringState9.b;
        objectArray[4] = (double)this.U;
        objectArray[3] = l;
        objectArray[2] = (double)this.T;
        objectArray[1] = (double)this.S;
        objectArray[0] = (double)this.R;
        FloatState5.j(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        FloatState5.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        float f;
        block37: {
            double d;
            block36: {
                boolean bl;
                long l;
                int n;
                int n2;
                int n3;
                long l2;
                long l3;
                block35: {
                    boolean bl2;
                    long l4;
                    long l5;
                    long l6;
                    block34: {
                        l3 = (Long)objectArray[0];
                        long l7 = l3 = V ^ l3;
                        long l8 = l7 ^ 0xEDFBDBED587L;
                        l2 = l7 ^ 0x5E9202FCB28L;
                        l6 = l7 ^ 0x14AA33C36F56L;
                        long l9 = l7 ^ 0x218E80C71B8DL;
                        n3 = (int)(l9 >>> 32);
                        n2 = (int)(l9 << 32 >>> 40);
                        n = (int)(l9 << 56 >>> 56);
                        l = l7 ^ 0x33290E6C5EC5L;
                        l5 = l7 ^ 0x16630E4770D6L;
                        l4 = l7 ^ 0x2E1443600264L;
                        f = DoubleHand.l.player.getHealth() + DoubleHand.l.player.getAbsorptionAmount();
                        CallSite callSite = ZkmStringPool.a("r", (long)-2135853332055865333L, (long)l3);
                        if (!this.E.a().booleanValue()) break block37;
                        d = 0.0;
                        
                        if (!this.F.a().booleanValue()) break block34;
                    
                        for (Entity entity : DoubleHand.l.level.entitiesForRendering()) {
                            float f2;
                            float f3;
                            boolean bl3;
                            
                            
                            bl3 = entity instanceof EndCrystal;
                        
                        
                            {
                                if (!bl3) continue;
                                float f4 = entity.distanceTo((Entity)DoubleHand.l.player) - 6.0f;
                                f3 = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                            }
                            
                            if (f3 >= 0) continue;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = entity.position();
                            objectArray2[1] = l8;
                            objectArray2[0] = DoubleHand.l.player;
                            f2 = ClientComponent91.c(objectArray2);
                        
                            d = Math.max((double)f2, d);
                        }
                    }
                    
                    
                    if (!this.G.a().booleanValue()) break block35;
                
                
                    {
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        bl2 = ClientComponent92.a(objectArray3);
                    }
                    if (bl2) {
                        Object[] objectArray4 = new Object[3];
                        objectArray4[2] = l6;
                        objectArray4[1] = 6;
                        objectArray4[0] = DoubleHand.l.player.blockPosition();
                        for (Entity entity : ClientComponent92.a(objectArray4)) {
                            Object[] objectArray5 = new Object[3];
                            objectArray5[2] = l4;
                            objectArray5[1] = Vec3.atCenterOf((Vec3i)entity);
                            objectArray5[0] = DoubleHand.l.player;
                            d = Math.max((double)ClientComponent91.d(objectArray5), d);
                            
                        
                        }
                    }
                }
                
                
                if (!this.H.a().booleanValue()) break block36;
            
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                bl = ClientComponent92.b(objectArray6);
            
                if (bl) {
                    Object[] objectArray7 = new Object[5];
                    objectArray7[4] = (int)((byte)n);
                    objectArray7[3] = n2;
                    objectArray7[2] = n3;
                    objectArray7[1] = 6;
                    objectArray7[0] = DoubleHand.l.player.blockPosition();
                    for (Entity entity : ClientComponent92.b(objectArray7)) {
                        Object[] objectArray8 = new Object[3];
                        objectArray8[2] = Vec3.atCenterOf((Vec3i)entity);
                        objectArray8[1] = l;
                        objectArray8[0] = DoubleHand.l.player;
                        d = Math.max((double)ClientComponent91.e(objectArray8), d);
                        
                    
                    }
                }
            }
            f -= (float)d;
        }
        return f;
    }

    private static /* synthetic */ boolean lambda$swap$0(ItemStack itemStack) {
        boolean bl;
        long l = V ^ 0x41B1989CE3C8L;
        
        bl = itemStack.getItem() == Items.TOTEM_OF_UNDYING;
    
        return bl;
    }

    static {
        V = 129687244948612L;
        Y = new HashMap(13);
        x = new DoubleHand();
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

