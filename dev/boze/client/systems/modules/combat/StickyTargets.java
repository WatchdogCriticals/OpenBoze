/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HitCommandMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.EntityHelper7;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState7;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StickyTargets
extends Module {
    public static final StickyTargets x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final SliderOption C;
    private final KeybindSetting D;
    private Entity E;
    private boolean F;
    private static final long G;
    private static final Map J;

    private StickyTargets() {
        long l;
        long l2 = l = G ^ 0x410A08472A3AL;
        long l3 = l2 ^ 0x2252D154CB9EL;
        long l4 = l2 ^ 0x609DA78DE431L;
        super("StickyTargets", "Only attack the last entity you manually attacked", HudGraphMode.Combat, l4);
        this.y = new ModeOption("Mode", HitCommandMode.Hit, "How the sticky target is set\n - Hit: The latest entity you manually attack\n - Command: Set with '.stickytargets <player>' (alias '.stickytarget')\n - Both: Either a manual attack or the command\n");
        this.z = new ToggleOption("CmdEnable", false, "Enable the module when the command sets a target while it is disabled\n", () -> {
            boolean bl;
            long l = G ^ 0x3B7DDE5B628FL;
            
            bl = this.y.a() != HitCommandMode.Hit;
        
            return bl;
        });
        this.A = new ToggleOption("VisualDisable", false, "Disable when the target leaves visual range\nOnly applies while the module was turned on by the command, not when you turned it on yourself\n", () -> {
            StickyTargets stickyTargets;
            long l;
            block7: {
                l = G ^ 0x5B4D192BA659L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5984566723356227934L, (long)l);
                
                stickyTargets = this;
                if (callSite != null) break block7;
            
                {
                    if (stickyTargets.z.a() == false) return false;
                }
                stickyTargets = this;
            }
            
            if (stickyTargets.y.a() == HitCommandMode.Hit) return false;
            return true;
        
        });
        this.B = new ToggleOption("RangeDisable", false, "Disable when the target moves further away than Range\nOnly applies while the module was turned on by the command, not when you turned it on yourself\n", () -> {
            StickyTargets stickyTargets;
            long l;
            block7: {
                l = G ^ 0x6D926070A2L;
                CallSite callSite = ZkmStringPool.a("r", (long)8793796577365938265L, (long)l);
                
                stickyTargets = this;
                if (callSite != null) break block7;
            
                {
                    if (stickyTargets.z.a() == false) return false;
                }
                stickyTargets = this;
            }
            
            if (stickyTargets.y.a() == HitCommandMode.Hit) return false;
            return true;
        
        });
        this.C = new SliderOption("Range", 12.0, 1.0, 64.0, 0.5, "Distance the target can move away before disabling", l3, this.B);
        this.D = new KeybindSetting("Reset", ClientComponent113.a(new Object[0]), "Bind to reset target");
        this.E = null;
        this.F = false;
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        StickyTargets stickyTargets;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l2);
                
                stickyTargets = this;
                if (callSite != null) break block5;
            
                if (stickyTargets.E == null) break block6;
                return ZkmStringPool.a("\u00fd", (Object)this.E.getName(), (long)-5157826982340674212L, (long)l2);
            }
            stickyTargets = this;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return super.b(objectArray2);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.E = null;
        this.F = false;
    }

    @Override
    public void l() {
        this.F = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ModuleState7 moduleState7) {
        block5: {
            StickyTargets stickyTargets;
            block6: {
                long l = G ^ 0x116BC7EFDE8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-629424096770269933L, (long)l);
                
                stickyTargets = this;
                if (callSite != null) break block5;
            
                if (stickyTargets.y.a() != HitCommandMode.Command) break block6;
                return;
            }
            stickyTargets = this;
        }
        stickyTargets.E = moduleState7.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper7 var1_1) {
        block20: {
            block19: {
                block18: {
                    block17: {
                        v0 = var2_2 = StickyTargets.G ^ 127557818797182L;
                        var4_3 = v0 ^ 113961642832342L;
                        var6_4 = v0 ^ 88351968586853L;
                        var8_5 = ZkmStringPool.a("r", (long)5104165022631423109L, (long)var2_2);
                        
                        v1 = var1_1;
                        if (var8_5 != null) break block17;
                    
                        {
                            if (v1.d) ** GOTO lbl20
                        }
                        v1 = var1_1;
                    }
                    
                    if (v1.b == this.E) break block18;
lbl20:
                    // 2 sources

                    return;
                
                }
                
                v5 = new Object[1];
                v5[0] = var6_4;
                v6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)4969819612205465123L, (long)var2_2);
                if (var8_5 != null) break block19;
            
                {
                    if (v6 /* !! */  == false) break block20;
                    v6 /* !! */  = (CallSite)this.A.a();
                }
            }
            if (v6 /* !! */  != false) {
                v10 = new Object[2];
                v10[1] = var4_3;
                v10[0] = "left visual range";
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)5164657089994116082L, (long)var2_2);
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
    private void a(PlayerHelper2 playerHelper2) {
        Object object;
        long l;
        long l2;
        block20: {
            CallSite callSite;
            block19: {
                StickyTargets stickyTargets;
                long l3;
                block17: {
                    block18: {
                        long l4 = l2 = G ^ 0x1BC4BEC98F59L;
                        l = l4 ^ 0x862238EF2F1L;
                        l3 = l4 ^ 0x3F9CEB002F42L;
                        callSite = ZkmStringPool.a("r", (long)-8794741944005120094L, (long)l2);
                        
                        stickyTargets = this;
                        if (callSite != null) break block17;
                    
                        {
                            if (stickyTargets.E != null) break block18;
                            return;
                        }
                    }
                    stickyTargets = this;
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)stickyTargets, (Object)objectArray, (long)-8656139087151530748L, (long)l2);
                if (callSite != null) break block19;
            
                {
                    if (object == false) return;
                }
                object = this.B.a();
            }
            
            if (callSite != null) break block20;
        
            {
                if (object == false) return;
            }
            double d = (double)StickyTargets.l.player.distanceTo(this.E) - this.C.a(new Object[0]);
            object = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        
        if (object <= 0) return;
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = "moved out of range";
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8895766476900890411L, (long)l2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        long l = G ^ 0x3E78FE282549L;
        long l2 = l ^ 0x2E1791F45CD2L;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = keyRepeatState.d;
        objectArray[1] = true;
        objectArray[0] = l2;
        if (!this.D.a(new Object[0]).b(objectArray)) return;
    
        {
            if (keyRepeatState.g != PressRepeatMode.Press) return;
            if (StickyTargets.l.gui.screen() != null) return;
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)3290250479435228371L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState moduleState) {
        long l = G ^ 0x30917744C2B9L;
        long l2 = l ^ 0x20FE1898BB22L;
        
        Object[] objectArray = new Object[3];
        objectArray[2] = moduleState.d;
        objectArray[1] = false;
        objectArray[0] = l2;
        if (!this.D.a(new Object[0]).b(objectArray)) return;
    
        {
            if (moduleState.f != PressRepeatMode.Press) return;
            if (StickyTargets.l.gui.screen() != null) return;
        }
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3865953761467350237L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = G ^ l;
            callSite = ZkmStringPool.a("r", (long)-6523564113687638233L, (long)l);
            
            bl = this.F;
            if (callSite != null) break block7;
        
            {
                if (!bl) return false;
            }
            bl = this.z.a();
        }
        
        if (callSite != null) return bl;
        if (!bl) return false;
        return true;
    
    }

    private void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l = G ^ l;
        long l3 = l2 ^ 0x1FB7864D7F82L;
        long l4 = l2 ^ 0x2807C6B6996AL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = "Disabled, " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this.E.getName(), (long)8722011082013375549L, (long)l)) + " " + string;
        objectArray2[1] = "StickyTargets";
        objectArray2[0] = l4;
        ChatImpl.d(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8657668441683610178L, (long)l);
    }

    public boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = G ^ l;
        
        bl = this.y.a() != HitCommandMode.Hit;
    
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(Object[] objectArray) {
        block12: {
            Object object;
            CallSite callSite;
            long l;
            block10: {
                long l2;
                block11: {
                    l = (Long)objectArray[0];
                    l2 = (l = G ^ l) ^ 0x72042F27D63EL;
                    callSite = ZkmStringPool.a("r", (long)-3352649215866176728L, (long)l);
                    
                    object = this.z.a();
                    if (callSite != null) break block10;
                
                    if (object) break block11;
                    return false;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = true;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3343260677857614850L, (long)l);
            }
            
            if (callSite != null) return object;
        
            if (object) break block12;
            return false;
        }
        this.F = true;
        return true;
    }

    public void b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        this.E = entity;
    }

    public void c(Object[] objectArray) {
        this.E = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Object[] objectArray) {
        StickyTargets stickyTargets;
        Entity entity;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                entity = (Entity)objectArray[1];
                l = G ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6075571022157938176L, (long)l);
                
                stickyTargets = x;
                if (callSite != null) break block7;
            
                if (ZkmStringPool.a("\u00fd", (Object)stickyTargets, (Object)new Object[0], (long)6315075660518620734L, (long)l) != false) break block8;
                return true;
            }
            stickyTargets = x;
        }
        
        if (stickyTargets.E != entity) return false;
        return true;
    
    }

    static {
        G = 94905849417671L;
        J = new HashMap(13);
        x = new StickyTargets();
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

