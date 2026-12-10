/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.entity.Relative
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.OnlyFacingMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.HitResult;

public class JumpReset
extends Module {
    public static final JumpReset x;
    private final SliderOption y;
    private final Value0Setting z;
    private final ModeOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private static final long G;
    private static final Map J;

    private JumpReset() {
        long l = G ^ 0x460DB65DB8B1L;
        long l2 = l ^ 0x54F418F2BBF3L;
        super("JumpReset", "Jumps when hit to minimize velocity", HudGraphMode.Legit, l2);
        this.y = new SliderOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance to jump");
        this.z = new Value0Setting("Delay", new int[]{1, 4}, 0, 10, 1, "Tick delay for jump");
        this.A = new ModeOption("Entities", OnlyFacingMode.On, "Jump reset from player/mob attacks");
        this.B = new ToggleOption("Explosions", false, "Jump reset from explosions (crystals, TNT, beds, anchors)");
        this.C = new ToggleOption("Projectiles", false, "Jump reset from projectiles (arrows, tridents)");
        this.D = new ToggleOption("OnlyOnce", false, "Disable after jumping once");
        this.E = new ToggleOption("DisableOnDeath", false, "Disable on death");
        this.F = new ToggleOption("DisableOnTP", false, "Disable when you teleport/chorus");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        HitResult hitResult;
        long l;
        block50: {
            OnlyFacingMode onlyFacingMode;
            Enum enum_;
            block48: {
                block49: {
                    DamageSource damageSource;
                    block47: {
                        boolean bl;
                        DamageSource damageSource2;
                        block46: {
                            block51: {
                                boolean bl2;
                                block45: {
                                    DamageSource damageSource3;
                                    CallSite callSite;
                                    block43: {
                                        block44: {
                                            l = (Long)objectArray[0];
                                            damageSource2 = (DamageSource)objectArray[1];
                                            l = G ^ l;
                                            callSite = ZkmStringPool.a("r", (long)2535663182869156128L, (long)l);
                                            
                                            damageSource3 = damageSource2;
                                            if (callSite == false) break block43;
                                        
                                            {
                                                if (damageSource3 != null) break block44;
                                                return false;
                                            }
                                        }
                                        damageSource3 = damageSource2;
                                    }
                                    
                                    bl2 = damageSource3.is(DamageTypeTags.IS_EXPLOSION);
                                    if (callSite == false) return bl2;
                                
                                    {
                                        if (bl2) break block45;
                                        bl = damageSource2.is(DamageTypes.BAD_RESPAWN_POINT);
                                        if (l <= 0L) break block46;
                                    }
                                    if (!bl) break block51;
                                }
                                bl2 = this.B.a();
                                return bl2;
                            }
                            
                            damageSource = damageSource2;
                            if (l < 0L) break block47;
                            bl = damageSource.is(DamageTypeTags.IS_PROJECTILE);
                        
                        }
                        
                        if (l < 0L) return bl;
                        if (bl) {
                            bl = this.C.a();
                            return bl;
                        }
                    
                        damageSource = damageSource2;
                    }
                    
                    if (damageSource.getEntity() == null) return false;
                
                    {
                        enum_ = this.A.a();
                        onlyFacingMode = OnlyFacingMode.Off;
                        if (l <= 0L) break block48;
                        if (enum_ != onlyFacingMode) break block49;
                        return false;
                    }
                }
                enum_ = this.A.a();
                onlyFacingMode = OnlyFacingMode.OnlyFacing;
            }
            
            if (enum_ != onlyFacingMode) return true;
        
            {
                hitResult = JumpReset.l.hitResult;
                if (l <= 0L) break block50;
                if (hitResult == null) return false;
            }
            hitResult = JumpReset.l.hitResult;
        }
        
        if (hitResult.getType() == HitResult.Type.ENTITY) return true;
        return false;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(BooleanState booleanState) {
        Object object;
        block39: {
            boolean bl;
            CallSite callSite;
            long l;
            long l2;
            block38: {
                int n;
                int n2;
                long l3;
                block37: {
                    block36: {
                        block35: {
                            long l4 = l2 = G ^ 0x1F8AD21094F8L;
                            l = l4 ^ 0x63B163FB5713L;
                            l3 = l4 ^ 0x67B1A496B282L;
                            callSite = ZkmStringPool.a("r", (long)5997808122497966380L, (long)l2);
                            
                            n2 = JumpReset.l.player.onGround();
                            if (callSite == false) break block35;
                        
                            {
                                if (n2 == 0) return;
                            }
                            n2 = booleanState.f;
                        }
                        
                        if (callSite == false) break block36;
                    
                        {
                            if (n2 != 0) return;
                        }
                        n2 = JumpReset.l.player.hurtTime;
                    }
                    
                    n = 11;
                    if (callSite == false) break block37;
                
                    {
                        if (n2 >= n) return;
                        n2 = JumpReset.l.player.hurtTime;
                    }
                    n = this.z.f(new Object[0]);
                }
                
                if (n2 <= n) return;
                Object[] objectArray = new Object[2];
                objectArray[1] = JumpReset.l.player.getLastDamageSource();
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)5868989470881703305L, (long)l2);
            
                
                if (callSite == false) break block38;
                if (object == false) {
                    return;
                }
            
                double d = Math.random() - this.y.a(new Object[0]);
                object = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            }
            
            if (callSite == false) return;
        
            {
                if (object > 0) break block39;
                booleanState.f = true;
                bl = this.D.a();
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6026733010780635161L, (long)l2);
            }
        }
        object = this.z.g(new Object[0]);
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
                l2 = G ^ 0x50E3E16249AL;
                l = l2 ^ 0x79358FFDE771L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2063101416591388338L, (long)l2);
                
                bl = moduleState12.d instanceof DeathScreen;
                if (callSite == false) break block9;
            
                {
                    if (!bl) break block10;
                    bl = this.E.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2035245247973953413L, (long)l2);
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
                        long l4 = l2 = G ^ 0x28172A1935FAL;
                        l = l4 ^ 0x542C9BF2F611L;
                        l3 = l4 ^ 0x1164D6833B6CL;
                        Packet packet2 = moduleState10.c;
                        callSite = ZkmStringPool.a("r", (long)-991274430410260434L, (long)l2);
                        
                        packet = packet2;
                        if (callSite == false) break block22;
                    
                        {
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    
                    n = this.F.a().booleanValue();
                    if (callSite == false) break block23;
                
                    {
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    n = ClientComponent80.a(objectArray) ? 1 : 0;
                }
                
                if (callSite == false) break block24;
            
                {
                    if (n == 0) return;
                }
                n = ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-929832191773868409L, (long)l2).contains(Relative.X) ? 1 : 0;
            }
            
            if (callSite == false) break block25;
        
            {
                if (n == 0) return;
            }
            double d = JumpReset.l.player.position().distanceTo(ZkmStringPool.a("\u00fd", (Object)clientboundPlayerPositionPacket, (long)-1022831751695139741L, (long)l2).position()) - Options.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (n <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-963358948294205157L, (long)l2);
        return;
    
    }

    static {
        G = 111321191596686L;
        J = new HashMap(13);
        x = new JumpReset();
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

