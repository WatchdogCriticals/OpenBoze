/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.player.RemotePlayer
 *  net.minecraft.core.SectionPos
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.enums.SpawnToggleMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.instances.impl.OtherClientPlayerEntityImpl;
import dev.boze.client.mixin.PlayerEntityAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.BackTrack;
import dev.boze.client.systems.modules.combat.Criticals;
import dev.boze.client.utils.EntityHelper13;
import dev.boze.client.utils.PacketHelper8;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.data.SingletonHolder6;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FakePlayer
extends Module {
    public static final FakePlayer x;
    public final ModeOption y;
    public final ToggleOption z;
    public final ToggleOption A;
    private final KeybindSetting B;
    public final List C;
    public final LongState16 D;
    public OtherClientPlayerEntityImpl E;
    public int F;
    private static final long G;
    private static final Map J;

    public FakePlayer() {
        long l;
        long l2 = l = G ^ 0x4AADB5BC9F70L;
        long l3 = l2 ^ 0x2A2698FEACB9L;
        long l4 = l2 ^ 0x2D42C5776251L;
        super("FakePlayer", "Spawns a fake player", HudGraphMode.Misc, l4);
        this.y = new ModeOption("Command", SpawnToggleMode.Spawn, "Mode to use for .fakeplayer command\n - Spawn: Spawns fakeplayer at current location\n - Toggle: Toggles module on/off\n");
        this.z = new ToggleOption("Move", false, "Move the player along path");
        this.A = new ToggleOption("Loop", true, "Loop the path");
        this.B = new KeybindSetting(l3, "Record", ClientComponent113.a(new Object[0]), "Bind to record path", (OptionBase)this.z);
        this.C = new ArrayList();
        this.D = new LongState16();
        this.E = null;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Vec3 vec3;
        long l;
        long l2;
        block14: {
            Object e;
            boolean bl;
            long l3;
            block12: {
                block13: {
                    l2 = (Long)objectArray[0];
                    long l4 = l2;
                    long l5 = l4 ^ 0x2A7E026F71B0L;
                    l = l4 ^ 0x4EA90723DB18L;
                    l3 = l4 ^ 0x76D0E59DC888L;
                    long l6 = l4 ^ 0x6AFAE32E60B6L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    bl = ClientComponent80.b(objectArray2);
                    if (callSite == null) break block12;
                
                    {
                        if (bl) break block13;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-551922844744527074L, (long)l2);
                    return;
                }
                
                bl = this.C.isEmpty();
            
            }
            
            if (bl) break block14;
            e = this.C.getFirst();
        
            vec3 = ((EntityHelper13)e).a(new Object[0]);
            int n = SectionPos.blockToSectionCoord((int)((int)vec3.x));
            int n2 = SectionPos.blockToSectionCoord((int)((int)vec3.z));
            
            if (!FakePlayer.l.level.getChunkSource().hasChunk(n, n2)) {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-413704704673456907L, (long)l2);
            }
        
        }
        vec3 = new GameProfile(new UUID(1L, 1L), "FakePlayer");
        this.F = 0;
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = PacketHelper8::new;
        objectArray5[1] = l;
        objectArray5[0] = vec3;
        this.E = (OtherClientPlayerEntityImpl)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-376805827942203509L, (long)l2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void l() {
        block5: {
            long l = G ^ 0x64A907003D6DL;
            long l2 = l ^ 0x28CC25FECD98L;
            CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l);
            
            if (callSite == null) return;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ClientComponent80.a(objectArray)) break block5;
            return;
        }
        FakePlayer.l.level.removeEntity(this.E.getId(), Entity.RemovalReason.DISCARDED);
        this.E = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        long l = G ^ 0x1A5589327F7EL;
        long l2 = l ^ 0x4C4239EF35CFL;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = keyRepeatState.d;
        objectArray[1] = true;
        objectArray[0] = l2;
        if (!this.B.a(new Object[0]).b(objectArray)) return;
    
        {
            if (keyRepeatState.g != PressRepeatMode.Press) return;
            if (FakePlayer.l.gui.screen() != null) return;
        }
        this.C.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState moduleState) {
        long l = G ^ 0x4FC018A4EBA2L;
        long l2 = l ^ 0x19D7A879A113L;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = moduleState.d;
        objectArray[1] = false;
        objectArray[0] = l2;
        if (!this.B.a(new Object[0]).b(objectArray)) return;
    
        {
            if (moduleState.f != PressRepeatMode.Press) return;
            if (FakePlayer.l.gui.screen() != null) return;
        }
        this.C.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        double d;
        long l;
        long l2;
        long l3;
        block18: {
            Object object;
            block17: {
                long l4 = l3 = G ^ 0x7295D1AC2439L;
                long l5 = l4 ^ 0x3EF0F352D4CCL;
                l2 = l4 ^ 0x6EACE8D61AFEL;
                l = l4 ^ 0x25E578392F8AL;
                CallSite callSite = ZkmStringPool.a("r", (long)2298417069486398922L, (long)l3);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                object = ClientComponent80.a(objectArray);
                if (callSite == null) return;
            
                {
                    if (!object) break block17;
                    if (this.E != null) break block18;
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2107802233786809335L, (long)l3);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = false;
            object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2115080528141102910L, (long)l3);
            return;
        }
        
        double d2 = (double)FakePlayer.l.player.distanceTo((Entity)this.E) - (double)ClientComponent153.a(new Object[0]) * 16.0;
        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
    
        {
            if (d <= 0) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2107802233786809335L, (long)l3);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)2115080528141102910L, (long)l3);
    }

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        long l = G ^ 0x3CBA0A7C35B7L;
        long l2 = l ^ 0x6BCAA3E93E04L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)922715488393570937L, (long)l);
    }

    @EventHandler
    private void a(SingletonHolder6 singletonHolder6) {
        long l = G ^ 0x58A0DB85E561L;
        long l2 = l ^ 0xFD07210EED2L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2587246776380884305L, (long)l);
    }

    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = G ^ l) ^ 0x5316103ABBF4L;
        this.C.clear();
        this.F = 0;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = false;
        objectArray2[0] = l2;
        this.z.a(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        EntityHelper13 entityHelper13;
        block49: {
            long l;
            long l2;
            block48: {
                long l3;
                block47: {
                    CallSite callSite;
                    boolean bl;
                    block46: {
                        boolean bl2;
                        long l4 = l2 = G ^ 0x4ED7084427DEL;
                        l3 = l4 ^ 0x5A99939BAB74L;
                        long l5 = l4 ^ 0x733A77D56B8AL;
                        l = l4 ^ 0x19A7A1D12C6DL;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)2018354148252474925L, (long)l2);
                        
                        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                            return;
                        }
                    
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        bl2 = this.B.a(new Object[0]).d(objectArray);
                    
                        {
                            if (!bl2 || FakePlayer.l.gui.screen() != null) break block46;
                        }
                        this.C.add(new EntityHelper13((Player)FakePlayer.l.player));
                        return;
                    }
                    
                    
                    if (this.z.a() == false) return;
                
                    bl = this.C.isEmpty();
                
                    
                    
                    if (bl) return;
                
                    callSite = ZkmStringPool.a("\u00fd", (Object)BackTrack.x, (Object)new Object[0], (long)2138290469754909745L, (long)l2);
                
                    
                    
                    if (callSite == false) break block47;
                
                
                    {
                        if (BackTrack.x.F >= 0) return;
                    }
                }
                
                if (this.F < this.C.size()) break block48;
            
                {
                    this.F = 0;
                    if (this.A.a().booleanValue()) break block48;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = false;
                objectArray[0] = l3;
                this.z.a(objectArray);
                return;
            }
            entityHelper13 = (EntityHelper13)this.C.get(this.F);
            int n = SectionPos.blockToSectionCoord((int)((int)entityHelper13.a((Object[])new Object[0]).x));
            int n2 = SectionPos.blockToSectionCoord((int)((int)entityHelper13.a((Object[])new Object[0]).z));
            
            
            if (FakePlayer.l.level.getChunkSource().hasChunk(n, n2)) break block49;
        
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2208829473615984656L, (long)l2);
            return;
        
        }
        this.E.b = entityHelper13;
        ++this.F;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 var1_1) {
        block61: {
            var2_2 = FakePlayer.G ^ 15284636328434L;
            var6_3 = var1_1.c;
            var4_4 = ZkmStringPool.a("r", (long)-7336678980124944383L, (long)var2_2);
            
            v0 = var6_3;
        
            {
                if (v0 instanceof ServerboundAttackPacket == false) return;
            }
            var5_5 = (ServerboundAttackPacket)var6_3;
            
            v3 = this.E.getId();
        
            {
                if (v3 != ZkmStringPool.a("\u00fd", (Object)var5_5, (long)-7426840035192648104L, (long)var2_2)) return;
                var1_1.a(new Object[0]);
            }
            
            if (ZkmStringPool.a("\u00fd", (Object)Criticals.x, (Object)new Object[0], (long)-7241514508998561251L, (long)var2_2) != false) break block61;
        
            {
                if (FakePlayer.l.player.isSprinting()) ** GOTO lbl-1000
            }
            cfr_temp_0 = FakePlayer.l.player.fallDistance - 0.0;
            if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) ** GOTO lbl-1000
            if (FakePlayer.l.player.onGround()) ** GOTO lbl-1000
            if (FakePlayer.l.player.isSuppressingSlidingDownLadder()) ** GOTO lbl-1000
            if (FakePlayer.l.player.isUnderWater()) ** GOTO lbl-1000
            if (FakePlayer.l.player.isHandsBusy()) ** GOTO lbl-1000
        }
        FakePlayer.l.level.playSound((Entity)FakePlayer.l.player, FakePlayer.l.player.getX(), FakePlayer.l.player.getY(), FakePlayer.l.player.getZ(), SoundEvents.PLAYER_ATTACK_CRIT, FakePlayer.l.player.getSoundSource(), 1.0f, 1.0f);
        
        return;
    
lbl-1000:
        // 6 sources

        {
            v22 = (cfr_temp_1 = (double)FakePlayer.l.player.getAttackStrengthScale(0.5f) - 0.9) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
        }
        
        if (v22 > 0) {
            FakePlayer.l.level.playSound((Entity)FakePlayer.l.player, FakePlayer.l.player.getX(), FakePlayer.l.player.getY(), FakePlayer.l.player.getZ(), SoundEvents.PLAYER_ATTACK_STRONG, FakePlayer.l.player.getSoundSource(), 1.0f, 1.0f);
            return;
        }
    
        FakePlayer.l.level.playSound((Entity)FakePlayer.l.player, FakePlayer.l.player.getX(), FakePlayer.l.player.getY(), FakePlayer.l.player.getZ(), SoundEvents.PLAYER_ATTACK_WEAK, FakePlayer.l.player.getSoundSource(), 1.0f, 1.0f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private RemotePlayer a(Object[] objectArray) {
        GameProfile gameProfile = (GameProfile)objectArray[0];
        long l = (Long)objectArray[1];
        BiFunction biFunction = (BiFunction)objectArray[2];
        long l2 = l = G ^ l;
        long l3 = l2 ^ 0x33444BA5D43BL;
        long l4 = l2 ^ 0x2BB0DEC9EEB8L;
        long l5 = l2 ^ 0x23FC3D51282FL;
        CallSite callSite = ZkmStringPool.a("r", (long)2239014216081694013L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (!ClientComponent80.a(objectArray2)) {
            return null;
        }
    
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = biFunction;
        objectArray3[1] = gameProfile;
        objectArray3[0] = l5;
        CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray3, (long)2262434652618166454L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l4;
        int n = ClientComponent88.a(objectArray4);
        block4: while (FakePlayer.l.level.getEntity(n) != null) {
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l4;
            n = ClientComponent88.a(objectArray5);
            
            do {
                CallSite callSite3 = callSite;
                if (l >= 0L) {
                    if (callSite3 == null) return callSite2;
                    callSite3 = callSite;
                }
                if (callSite3 != null) continue block4;
            } while (l <= 0L);
            break;
        
        }
        callSite2.setId(n);
        FakePlayer.l.level.addEntity((Entity)callSite2);
        return callSite2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static RemotePlayer b(Object[] var0) {
        var1_1 = (Long)var0[0];
        var4_2 = (GameProfile)var0[1];
        var3_3 = (BiFunction)var0[2];
        var1_1 = FakePlayer.G ^ var1_1;
        v0 = ZkmStringPool.a("r", (long)851356547982838271L, (long)var1_1);
        var6_4 = (RemotePlayer)var3_3.apply(FakePlayer.l.level, var4_2);
        ((PlayerEntityAccessor)var6_4).setInventory(FakePlayer.l.player.getInventory());
        ((PlayerEntityAccessor)var6_4).setInventoryMenu(FakePlayer.l.player.inventoryMenu);
        var7_5 = EquipmentSlot.VALUES.iterator();
        var5_6 = v0;
        block7: while (var7_5.hasNext()) {
            v1 /* !! */  = var7_5.next();
lbl14:
            // 2 sources

            while (true) {
                var8_7 = (EquipmentSlot)v1 /* !! */ ;
                var9_8 = FakePlayer.l.player.getItemBySlot(var8_7);
                
                v2 = var9_8.isEmpty();
            
                {
                    if (v2) continue block7;
                }
                var6_4.setItemSlot(var8_7, var9_8.copy());
                continue block7;
                break;
            }
        }
        var6_4.absSnapTo(FakePlayer.l.player.getX(), FakePlayer.l.player.getY(), FakePlayer.l.player.getZ(), FakePlayer.l.player.getYRot(), FakePlayer.l.player.getXRot());
        var6_4.setYHeadRot(FakePlayer.l.player.getYHeadRot());
        var6_4.yHeadRotO = FakePlayer.l.player.getYHeadRot();
        var6_4.setYRot(FakePlayer.l.player.getYRot());
        var6_4.yRotO = FakePlayer.l.player.getYRot();
        var6_4.setYBodyRot(FakePlayer.l.player.yBodyRot);
        var6_4.yBodyRotO = FakePlayer.l.player.yBodyRot;
        var6_4.setXRot(FakePlayer.l.player.getXRot());
        var6_4.xRotO = FakePlayer.l.player.getXRot();
        var6_4.setOnGround(FakePlayer.l.player.onGround());
        var6_4.setShiftKeyDown(FakePlayer.l.player.isShiftKeyDown());
        var6_4.setPose(FakePlayer.l.player.getPose());
        var6_4.swimAmount = FakePlayer.l.player.swimAmount;
        var6_4.swimAmountO = FakePlayer.l.player.swimAmountO;
        var6_4.setHealth(FakePlayer.l.player.getHealth());
        var6_4.setAbsorptionAmount(FakePlayer.l.player.getAbsorptionAmount());
        v1 /* !! */  = FakePlayer.l.player.getActiveEffectsMap().values().iterator();
        ** while (var1_1 < 0L)
lbl46:
        // 1 sources

        var7_5 = v1 /* !! */ ;
        while (true) {
            if (!var7_5.hasNext()) {
                return var6_4;
            }
            var8_7 = (MobEffectInstance)var7_5.next();
            
            if (var1_1 < 0L) continue;
            var6_4.addEffect((MobEffectInstance)var8_7);
        
        }
    }

    public JsonObject c(Object[] objectArray) {
        JsonObject jsonObject;
        block4: {
            JsonObject jsonObject2;
            block5: {
                long l = (Long)objectArray[0];
                l = G ^ l;
                jsonObject2 = new JsonObject();
                JsonArray jsonArray = new JsonArray();
                CallSite callSite = ZkmStringPool.a("r", (long)7514698421249124966L, (long)l);
                for (EntityHelper13 entityHelper13 : this.C) {
                    JsonObject jsonObject3 = new JsonObject();
                    
                    jsonObject3.addProperty("x", (Number)entityHelper13.a((Object[])new Object[0]).x);
                    jsonObject3.addProperty("y", (Number)entityHelper13.a((Object[])new Object[0]).y);
                    jsonObject3.addProperty("z", (Number)entityHelper13.a((Object[])new Object[0]).z);
                    jsonObject3.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.c>", (Number)Float.valueOf(entityHelper13.a(new Object[0])));
                    jsonObject3.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.c>", (Number)Float.valueOf(entityHelper13.b(new Object[0])));
                    jsonObject = jsonObject3;
                    if (l <= 0L) break block4;
                    jsonObject.addProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.c>", (Number)Float.valueOf(entityHelper13.c(new Object[0])));
                    jsonArray.add((JsonElement)jsonObject3);
                    if (callSite != null) {
                        continue;
                    }
                    break block5;
                
                }
                jsonObject2.add("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.c>", (JsonElement)jsonArray);
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        l = G ^ l;
        this.C.clear();
        JsonArray jsonArray = jsonObject.getAsJsonArray("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.b>");
        CallSite callSite = ZkmStringPool.a("r", (long)8824144260935465050L, (long)l);
        for (int i = 0; i < jsonArray.size(); ++i) {
            JsonObject jsonObject2 = jsonArray.get(i).getAsJsonObject();
            Vec3 vec3 = new Vec3(jsonObject2.get("x").getAsDouble(), jsonObject2.get("y").getAsDouble(), jsonObject2.get("z").getAsDouble());
            float f = jsonObject2.get("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.b>").getAsFloat();
            float f2 = jsonObject2.get("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.b>").getAsFloat();
            float f3 = jsonObject2.get("<UNRESOLVED_ZKM_STRING:dev/boze/client/mw.b>").getAsFloat();
            EntityHelper13 entityHelper13 = new EntityHelper13(vec3, f, f2, f3);
            this.C.add(entityHelper13);
            if (callSite != null) continue;
        }
    }

    static {
        G = 17764562517229L;
        J = new HashMap(13);
        x = new FakePlayer();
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

