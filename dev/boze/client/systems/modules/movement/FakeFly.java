/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundSoundEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundSoundPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket$Action
 *  net.minecraft.resources.Identifier
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FakeFly
extends Module {
    public static final FakeFly x;
    private static final int y;
    private boolean z;
    private int A;
    private int B;
    private final LongState16 C;
    private static final long D;
    private static final Map G;

    public FakeFly() {
        long l = D ^ 0x2BF9AE761715L;
        long l2 = l ^ 0x3FF27F0FC7E0L;
        super("FakeFly", "Glide with the Elytra in your inventory instead of on your chest\nTake off normally with the Elytra on, this takes it off and keeps the glide alive\nDo NOT eat or use items while this is active\n", HudGraphMode.Movement, l2);
        this.z = false;
        this.A = 0;
        this.B = 0;
        this.C = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block14: {
            block15: {
                block13: {
                    var1_1 = (Long)var0[0];
                    var3_2 = (var1_1 = FakeFly.D ^ var1_1) ^ 46798934682068L;
                    var5_3 = ZkmStringPool.a("r", (long)7179571982750452818L, (long)var1_1);
                    
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)FakeFly.x, (Object)new Object[0], (long)7157226928179661518L, (long)var1_1);
                    if (var5_3 == null) break block13;
                
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v0 /* !! */  = (CallSite)FakeFly.x.z;
                }
                
                v3 = var5_3;
                if (var1_1 >= 0L) {
                    if (v3 == null) break block15;
                }
                ** GOTO lbl37
            
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v6 = new Object[1];
                v6[0] = var3_2;
                v0 /* !! */  = (CallSite)ClientComponent80.a(v6);
            }
            
            v3 = var5_3;
lbl37:
            // 2 sources

            if (v3 == null) return (boolean)v0 /* !! */ ;
            if (v0 /* !! */  == false) break block14;
        
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = false;
        this.A = 0;
        this.B = 0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = 0L;
        this.C.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            FakeFly fakeFly;
            block6: {
                long l = D ^ 0x174DA6B210B9L;
                long l2 = l ^ 0x261A0C187769L;
                CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l);
                
                fakeFly = this;
                if (callSite == null) break block5;
            
                {
                    if (!fakeFly.z) break block6;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)561084080226157433L, (long)l);
            }
            this.z = false;
            fakeFly = this;
        }
        fakeFly.A = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block18: {
            LocalPlayer localPlayer;
            LocalPlayer localPlayer2;
            CallSite callSite2;
            long l3;
            long l4;
            long l5;
            block16: {
                block17: {
                    l5 = (Long)objectArray[0];
                    long l6 = l5 = D ^ l5;
                    long l7 = l6 ^ 0x6D1AAA24ABC8L;
                    l2 = l6 ^ 0x2EDFDD8DADCBL;
                    l = l6 ^ 0x5E4E46EF105DL;
                    l4 = l6 ^ 0x37F3954A2D68L;
                    l3 = l6 ^ 0x332EB6482FF5L;
                    callSite2 = ZkmStringPool.a("r", (long)7043261650278026830L, (long)l5);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    if (!ClientComponent80.a(objectArray2)) {
                        return;
                    }
                
                    localPlayer2 = FakeFly.l.player;
                    
                    localPlayer = localPlayer2;
                    if (callSite2 == null) break block16;
                
                    {
                        if (!localPlayer.getItemBySlot(EquipmentSlot.CHEST).is((Object)Items.ELYTRA)) break block17;
                        return;
                    }
                }
                localPlayer = localPlayer2;
            }
            
            if (localPlayer.containerMenu != localPlayer2.inventoryMenu) {
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[0];
                objectArray3[2] = "Container open, elytra left in inventory";
                objectArray3[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)6979212015443882683L, (long)l5);
                objectArray3[0] = l4;
                ChatImpl.g(objectArray3);
                return;
            }
        
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            callSite = ZkmStringPool.a("r", (Object)objectArray4, (long)7116970136347181315L, (long)l5);
            
            if (callSite2 == null) return;
        
            {
                if (callSite != -1) break block18;
            }
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = new Object[0];
            objectArray5[2] = "No elytra to put back on";
            objectArray5[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)6979212015443882683L, (long)l5);
            objectArray5[0] = l4;
            ChatImpl.g(objectArray5);
            return;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = (int)callSite;
        objectArray6[0] = l2;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = y;
        objectArray7[0] = l;
        ClientComponent120.a(new Object[0]).b(objectArray6).e(objectArray7);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        Object object;
        LocalPlayer localPlayer;
        long l;
        long l2;
        block67: {
            block68: {
                CallSite callSite;
                long l3;
                block65: {
                    int n;
                    block66: {
                        block63: {
                            int n2;
                            block64: {
                                long l4;
                                block61: {
                                    long l5;
                                    block62: {
                                        FakeFly fakeFly;
                                        CallSite callSite2;
                                        int n3;
                                        block60: {
                                            long l6 = l2 = D ^ 0x591AFF633E74L;
                                            long l7 = l6 ^ 0x669B7C2FE355L;
                                            l5 = l6 ^ 0x77194636438L;
                                            l3 = l6 ^ 0xE47168ABF6L;
                                            l4 = l6 ^ 0x3C608E6DB2C5L;
                                            l = l6 ^ 0x60E2D4FAD128L;
                                            callSite = ZkmStringPool.a("r", (long)2964418204601894611L, (long)l2);
                                            
                                            n3 = this.B--;
                                            if (callSite == null) break block60;
                                        
                                            {
                                                if (n3 > 0) {
                                                    // empty if block
                                                }
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l7;
                                            n3 = ClientComponent80.a(objectArray) ? 1 : 0;
                                        }
                                        
                                        if (n3 == 0) {
                                            this.z = false;
                                            this.A = 0;
                                            return;
                                        }
                                    
                                        localPlayer = FakeFly.l.player;
                                        n = localPlayer.getItemBySlot(EquipmentSlot.CHEST).is((Object)Items.ELYTRA);
                                        n2 = localPlayer.isFallFlying();
                                        
                                        object = this.z;
                                        if (callSite == null) break block61;
                                    
                                        {
                                            if (object != 0) break block62;
                                            if (n2 == 0) return;
                                        }
                                        
                                        
                                        if (n == 0) return;
                                    
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = localPlayer;
                                        objectArray[0] = l5;
                                        callSite2 = ZkmStringPool.a("r", (Object)objectArray, (long)3027641998759733735L, (long)l2);
                                    
                                        
                                        
                                        if (callSite2 == false) return;
                                    
                                    
                                        {
                                            fakeFly = this;
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l3;
                                        
                                        if (ZkmStringPool.a("\u00fd", (Object)fakeFly, (Object)objectArray, (long)2978268940424490677L, (long)l2) == false) return;
                                        this.z = true;
                                        this.A = 0;
                                        FakeFly fakeFly2 = this;
                                    
                                        fakeFly2.B = 2;
                                        return;
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = localPlayer;
                                    objectArray[0] = l5;
                                    object = ZkmStringPool.a("r", (Object)objectArray, (long)3027641998759733735L, (long)l2);
                                }
                                
                                if (callSite == null) break block63;
                            
                                {
                                    if (object != 0) break block64;
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = localPlayer;
                                objectArray[0] = l4;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3128513538989309576L, (long)l2);
                                return;
                            }
                            object = n2;
                        }
                        
                        if (callSite == null) break block65;
                    
                        {
                            if (object == 0) break block66;
                            this.A = 0;
                            if (n == 0) return;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2978268940424490677L, (long)l2);
                        return;
                    }
                    object = n;
                }
                
                if (callSite == null) break block67;
            
                {
                    if (object == 0) break block68;
                    this.A = this.A + 1;
                    if (this.A < 2) return;
                }
                this.A = 0;
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2978268940424490677L, (long)l2);
                return;
            }
            
            this.A = 0;
            object = this.B;
        
        }
        if (object > 0) {
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = localPlayer;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3072218983555701815L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        long l2;
        LocalPlayer localPlayer;
        block11: {
            long l3;
            long l4;
            long l5;
            block12: {
                localPlayer = (LocalPlayer)objectArray[0];
                l5 = (Long)objectArray[1];
                long l6 = l5 = D ^ l5;
                long l7 = l6 ^ 0x20FD6666EE39L;
                l2 = l6 ^ 0x7DA49262C313L;
                l = l6 ^ 0x3266AEE8E7AL;
                l4 = l6 ^ 0x26705CBE2547L;
                l3 = l6 ^ 0x56E1C7DC98D1L;
                long l8 = l6 ^ 0x3F5C1479A5E4L;
                long l9 = l6 ^ 0x3B81377BA779L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-1643046916146624830L, (long)l5);
                
                if (localPlayer.containerMenu != localPlayer.inventoryMenu) {
                    return;
                }
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l9;
                callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-1564853474897032817L, (long)l5);
                
                object = callSite;
                if (callSite2 == null) break block11;
            
                {
                    if (object != -1) break block12;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[0];
                objectArray3[2] = "No elytra in inventory, disabling";
                objectArray3[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-1704844497762371017L, (long)l5);
                objectArray3[0] = l8;
                ChatImpl.g(objectArray3);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l7;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1546701758583080653L, (long)l5);
                return;
            }
            
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = (int)callSite;
            objectArray5[0] = l4;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = y;
            objectArray6[0] = l3;
            ClientComponent120.a(new Object[0]).b(objectArray5).e(objectArray6);
            object = localPlayer.getItemBySlot(EquipmentSlot.CHEST).is((Object)Items.ELYTRA);
        
        }
        if (object == false) {
            return;
        }
        localPlayer.connection.send((Packet)new ServerboundPlayerCommandPacket((Entity)localPlayer, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
        localPlayer.startFallFlying();
        this.B = 2;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l;
        objectArray7[0] = y;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = (int)callSite;
        objectArray8[0] = l2;
        ClientComponent120.a(new Object[0]).d(objectArray7).b(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        LocalPlayer localPlayer;
        long l;
        long l2;
        long l3;
        block19: {
            int n;
            CallSite callSite3;
            long l4;
            long l5;
            block17: {
                block18: {
                    l3 = (Long)objectArray[0];
                    long l6 = l3 = D ^ l3;
                    long l7 = l6 ^ 0x60E0823904D7L;
                    l2 = l6 ^ 0x1DA237F0B9CDL;
                    l = l6 ^ 0x6320CF7CF4A4L;
                    long l8 = l6 ^ 0x380BEAF9F05AL;
                    l5 = l6 ^ 0x462E1D94C3E7L;
                    l4 = l6 ^ 0x216AE47294E9L;
                    localPlayer = FakeFly.l.player;
                    callSite2 = ZkmStringPool.a("r", (long)-7787610450374034404L, (long)l3);
                    
                    if (localPlayer.containerMenu != localPlayer.inventoryMenu) {
                        return false;
                    }
                
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l7;
                    callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-8050630114594340292L, (long)l3);
                    
                    callSite3 = callSite;
                    n = -1;
                    if (callSite2 == null) break block17;
                    if (callSite3 != n) break block18;
                
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l8;
                    callSite = ZkmStringPool.a("r", (Object)objectArray3, (long)-8029111740528199811L, (long)l3);
                }
                
                callSite3 = callSite;
                n = -1;
            
            }
            
            if (callSite3 != n) break block19;
        
            {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = 3000.0;
                objectArray4[0] = l5;
                boolean bl = this.C.a(objectArray4);
                if (callSite2 == null) return bl;
                if (!bl) return false;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l4;
            objectArray5[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)-7887688674860973847L, (long)l3)), "No slot for elytra", GuiIcon.WARNING, YellowRedMode.Yellow);
            ClientComponent145.a(objectArray5);
            this.C.a(new Object[0]);
            return false;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = y;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = (int)callSite;
        objectArray7[0] = l2;
        ClientComponent120.a(new Object[0]).d(objectArray6).b(objectArray7);
        boolean bl = localPlayer.getItemBySlot(EquipmentSlot.CHEST).is((Object)Items.ELYTRA);
        
        if (callSite2 == null) return bl;
        if (bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block10: {
            boolean bl;
            LocalPlayer localPlayer;
            block9: {
                long l = (Long)objectArray[0];
                localPlayer = (LocalPlayer)objectArray[1];
                l = D ^ l;
                this.z = false;
                CallSite callSite = ZkmStringPool.a("r", (long)-8439775342615272145L, (long)l);
                
                this.A = 0;
                bl = localPlayer.onGround();
                if (callSite == null) break block9;
            
                {
                    if (!bl) break block10;
                    bl = localPlayer.isFallFlying();
                }
            }
            if (bl) {
                localPlayer.stopFallFlying();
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
    private static boolean c(Object[] var0) {
        block63: {
            block62: {
                block61: {
                    block60: {
                        block59: {
                            block58: {
                                block57: {
                                    block56: {
                                        block55: {
                                            var1_1 = (Long)var0[0];
                                            var3_2 = (LocalPlayer)var0[1];
                                            var1_1 = FakeFly.D ^ var1_1;
                                            var4_3 = ZkmStringPool.a("r", (long)6639113011285865426L, (long)var1_1);
                                            
                                            v0 = var3_2.isAlive();
                                            if (var4_3 == null) break block55;
                                        
                                            {
                                                if (v0 == false) return false;
                                            }
                                            v0 = var3_2.onGround();
                                        }
                                        
                                        v3 = var4_3;
                                        if (var1_1 >= 0L) {
                                            if (v3 == null) break block56;
                                        }
                                        ** GOTO lbl34
                                    
                                        {
                                            if (v0 != false) return false;
                                        }
                                        v0 = var3_2.isPassenger();
                                    }
                                    
                                    v3 = var4_3;
lbl34:
                                    // 2 sources

                                    if (var1_1 > 0L) {
                                        if (v3 == null) break block57;
                                    }
                                    ** GOTO lbl48
                                
                                    {
                                        if (v0 != false) return false;
                                    }
                                    v0 = var3_2.onClimbable();
                                }
                                
                                v3 = var4_3;
lbl48:
                                // 2 sources

                                if (var1_1 >= 0L) {
                                    if (v3 == null) break block58;
                                }
                                ** GOTO lbl62
                            
                                {
                                    if (v0 != false) return false;
                                }
                                v0 = var3_2.isInWater();
                            }
                            
                            v3 = var4_3;
lbl62:
                            // 2 sources

                            if (var1_1 >= 0L) {
                                if (v3 == null) break block59;
                            }
                            ** GOTO lbl76
                        
                            {
                                if (v0 != false) return false;
                            }
                            v0 = var3_2.isUnderWater();
                        }
                        
                        v3 = var4_3;
lbl76:
                        // 2 sources

                        if (var1_1 > 0L) {
                            if (v3 == null) break block60;
                        }
                        ** GOTO lbl90
                    
                        {
                            if (v0 != false) return false;
                        }
                        v0 = var3_2.isInLava();
                    }
                    
                    v3 = var4_3;
lbl90:
                    // 2 sources

                    if (var1_1 > 0L) {
                        if (v3 == null) break block61;
                    }
                    ** GOTO lbl104
                
                    {
                        if (v0 != false) return false;
                    }
                    v0 = var3_2.getAbilities().flying;
                }
                
                v3 = var4_3;
lbl104:
                // 2 sources

                if (var1_1 > 0L) {
                    if (v3 == null) break block62;
                }
                ** GOTO lbl118
            
                {
                    if (v0 != false) return false;
                }
                v0 = var3_2.isSpectator();
            }
            
            v3 = var4_3;
lbl118:
            // 2 sources

            if (var1_1 >= 0L) {
                if (v3 == null) break block63;
            }
            ** GOTO lbl132
        
            {
                if (v0 != false) return false;
            }
            v0 = var3_2.hasEffect(MobEffects.LEVITATION);
        }
        
        v3 = var4_3;
lbl132:
        // 2 sources

        if (v3 == null) return v0;
        if (v0 != false) return false;
        return true;
    
    }

    private static int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = D ^ l) ^ 0x5065246725C2L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 35;
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = itemStack -> {
            int n;
            CallSite callSite;
            long l;
            block10: {
                l = D ^ 0x4C3BBD9AB3ADL;
                callSite = ZkmStringPool.a("r", (long)-6558736909197718774L, (long)l);
                
                n = itemStack.is((Object)Items.ELYTRA);
                if (callSite == null) break block10;
            
                {
                    if (n == 0) return 0 != 0;
                }
                n = itemStack.getDamageValue();
            }
            
            if (callSite == null) return n != 0;
        
            {
                if (n >= itemStack.getMaxDamage() - 10) return 0 != 0;
            }
            return 1 != 0;
        };
        return ClientComponent118.e(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int b(Object[] objectArray) {
        CallSite callSite;
        ItemStack itemStack;
        CallSite callSite2;
        int n;
        long l;
        block26: {
            int n2;
            block22: {
                l = (Long)objectArray[0];
                l = D ^ l;
                n = 0;
                callSite2 = ZkmStringPool.a("r", (long)8254959893001149823L, (long)l);
                while (n <= 0) {
                    CallSite callSite3;
                    block20: {
                        block21: {
                            block23: {
                                itemStack = FakeFly.l.player.getInventory().getItem(n);
                                
                                callSite3 = callSite2;
                                if (l <= 0L) break block20;
                                if (callSite3 == null) break block21;
                            
                                {
                                    n2 = itemStack.isEmpty() ? 1 : 0;
                                    if (callSite2 == null) break block22;
                                    if (n2 == 0) break block23;
                                    return n;
                                }
                            }
                            ++n;
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) continue;
                }
                if (l < 0L) break block26;
                n2 = 0;
            }
            n = n2;
        }
        do {
            block24: {
                block25: {
                    if (n > 0) return -1;
                    itemStack = FakeFly.l.player.getInventory().getItem(n);
                    
                    callSite = callSite2;
                    if (l < 0L) continue;
                    if (callSite == null) break block24;
                
                    {
                        int n3 = itemStack.isEmpty() ? 1 : 0;
                        if (callSite2 == null) return n3;
                        if (n3 == 0) break block25;
                        return n;
                    }
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite != null);
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        CallSite callSite;
        boolean bl;
        Packet packet;
        long l;
        long l2;
        block24: {
            CallSite callSite2;
            boolean bl2;
            long l3 = l2 = D ^ 0x1BF7FE26A91FL;
            long l4 = l3 ^ 0x24767D6A743EL;
            l = l3 ^ 0x42D10A5F06CEL;
            CallSite callSite3 = ZkmStringPool.a("r", (long)-4735262004426911304L, (long)l2);
            
            bl2 = this.z;
        
            {
                if (!bl2) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (!ClientComponent80.a(objectArray)) {
                return;
            }
            packet = moduleState10.c;
            
            if (!(packet instanceof ClientboundSoundPacket)) break block24;
        
            ClientboundSoundPacket clientboundSoundPacket = (ClientboundSoundPacket)packet;
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = ((SoundEvent)ZkmStringPool.a("\u00fd", (Object)clientboundSoundPacket, (long)-4652360417099434600L, (long)l2).value()).location();
            objectArray2[0] = l;
            callSite2 = ZkmStringPool.a("r", (Object)objectArray2, (long)-4690335129231702520L, (long)l2);
        
            {
                if (callSite2 == false) return;
            }
            
            double d = FakeFly.l.player.distanceToSqr((double)ZkmStringPool.a("\u00fd", (Object)clientboundSoundPacket, (long)-4896855177359376039L, (long)l2), (double)ZkmStringPool.a("\u00fd", (Object)clientboundSoundPacket, (long)-4841811678443273984L, (long)l2), (double)ZkmStringPool.a("\u00fd", (Object)clientboundSoundPacket, (long)-4683643215301732112L, (long)l2)) - 9.0;
            if ((d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) >= 0) return;
            moduleState10.a(new Object[0]);
            return;
        
        }
        packet = moduleState10.c;
        
        bl = packet instanceof ClientboundSoundEntityPacket;
    
        if (!bl) return;
        ClientboundSoundEntityPacket clientboundSoundEntityPacket = (ClientboundSoundEntityPacket)packet;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = ((SoundEvent)ZkmStringPool.a("\u00fd", (Object)clientboundSoundEntityPacket, (long)-4718319835824619754L, (long)l2).value()).location();
        objectArray[0] = l;
        callSite = ZkmStringPool.a("r", (Object)objectArray, (long)-4690335129231702520L, (long)l2);
    
        {
            if (callSite == false) return;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)clientboundSoundEntityPacket, (long)-4755022002635307208L, (long)l2) != FakeFly.l.player.getId()) return;
        moduleState10.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        Identifier identifier = (Identifier)objectArray[1];
        l = D ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6215009996650330545L, (long)l);
        
        bl = SoundEvents.ARMOR_EQUIP_ELYTRA.is(identifier);
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (SoundEvents.ARMOR_EQUIP_GENERIC.is(identifier)) return true;
        }
        if (SoundEvents.ARMOR_EQUIP_DIAMOND.is(identifier)) return true;
        if (!SoundEvents.ARMOR_EQUIP_NETHERITE.is(identifier)) return false;
        return true;
    }

    static {
        D = 109730035011897L;
        G = new HashMap(13);
        x = new FakeFly();
        y = EquipmentSlot.CHEST.getIndex();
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

