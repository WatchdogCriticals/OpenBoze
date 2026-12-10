/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class Octopus
extends Module {
    public static final Octopus x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final KeybindSetting A;
    private final KeybindSetting B;
    private final KeybindSetting C;
    private final KeybindSetting D;
    private final KeybindSetting E;
    private final KeybindSetting F;
    private final KeybindSetting G;
    private final KeybindSetting H;
    private final KeybindSetting I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final KeybindSetting L;
    private final KeybindSetting M;
    private final KeybindSetting N;
    private final KeybindSetting O;
    private final KeybindSetting P;
    private final KeybindSetting Q;
    private final KeybindSetting R;
    private final KeybindSetting S;
    private final KeybindSetting T;
    private final KeybindSetting[] U;
    private final KeybindSetting[] V;
    private static final long W;
    private static final Map Z;

    public Octopus() {
        long l;
        long l2 = l = W ^ 0x55727B4EC8F9L;
        long l3 = l2 ^ 0x12DB7D30D97L;
        long l4 = l2 ^ 0x440CC869186FL;
        long l5 = l2 ^ 0x649EA5AC37FL;
        super("Octopus", "Use items from all 9 hotbar slots", HudGraphMode.Misc, l5);
        this.y = new ToggleOption("LeftClick", true, "Left click");
        this.z = new ToggleOption("MultiTask", false, l4, "Left click while using items", (OptionBase)this.y);
        this.A = new KeybindSetting(l3, "Slot0", ClientComponent113.a(new Object[0]), "Key to left click 0th slot", (OptionBase)this.y);
        this.B = new KeybindSetting(l3, "Slot1", ClientComponent113.a(new Object[0]), "Key to left click 1st slot", (OptionBase)this.y);
        this.C = new KeybindSetting(l3, "Slot2", ClientComponent113.a(new Object[0]), "Key to left click 2nd slot", (OptionBase)this.y);
        this.D = new KeybindSetting(l3, "Slot3", ClientComponent113.a(new Object[0]), "Key to left click 3rd slot", (OptionBase)this.y);
        this.E = new KeybindSetting(l3, "Slot4", ClientComponent113.a(new Object[0]), "Key to left click 4th slot", (OptionBase)this.y);
        this.F = new KeybindSetting(l3, "Slot5", ClientComponent113.a(new Object[0]), "Key to left click 5th slot", (OptionBase)this.y);
        this.G = new KeybindSetting(l3, "Slot6", ClientComponent113.a(new Object[0]), "Key to left click 6th slot", (OptionBase)this.y);
        this.H = new KeybindSetting(l3, "Slot7", ClientComponent113.a(new Object[0]), "Key to left click 7th slot", (OptionBase)this.y);
        this.I = new KeybindSetting(l3, "Slot8", ClientComponent113.a(new Object[0]), "Key to left click 8th slot", (OptionBase)this.y);
        this.J = new ToggleOption("RightClick", true, "Right click");
        this.K = new ToggleOption("MultiTask", false, l4, "Right click while using items", (OptionBase)this.J);
        this.L = new KeybindSetting(l3, "Slot0", ClientComponent113.a(new Object[0]), "Key to right click 0th slot", (OptionBase)this.J);
        this.M = new KeybindSetting(l3, "Slot1", ClientComponent113.a(new Object[0]), "Key to right click 1st slot", (OptionBase)this.J);
        this.N = new KeybindSetting(l3, "Slot2", ClientComponent113.a(new Object[0]), "Key to right click 2nd slot", (OptionBase)this.J);
        this.O = new KeybindSetting(l3, "Slot3", ClientComponent113.a(new Object[0]), "Key to right click 3rd slot", (OptionBase)this.J);
        this.P = new KeybindSetting(l3, "Slot4", ClientComponent113.a(new Object[0]), "Key to right click 4th slot", (OptionBase)this.J);
        this.Q = new KeybindSetting(l3, "Slot5", ClientComponent113.a(new Object[0]), "Key to right click 5th slot", (OptionBase)this.J);
        this.R = new KeybindSetting(l3, "Slot6", ClientComponent113.a(new Object[0]), "Key to right click 6th slot", (OptionBase)this.J);
        this.S = new KeybindSetting(l3, "Slot7", ClientComponent113.a(new Object[0]), "Key to right click 7th slot", (OptionBase)this.J);
        this.T = new KeybindSetting(l3, "Slot8", ClientComponent113.a(new Object[0]), "Key to right click 8th slot", (OptionBase)this.J);
        this.U = new KeybindSetting[]{this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I};
        this.V = new KeybindSetting[]{this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block28: {
            int n;
            int n2;
            long l;
            long l2;
            long l3;
            boolean bl;
            int n3;
            block27: {
                n3 = (Integer)objectArray[0];
                bl = (Boolean)objectArray[1];
                l3 = (Long)objectArray[2];
                long l4 = l3 = W ^ l3;
                l2 = l4 ^ 0x1EF396B29A8EL;
                l = l4 ^ 0xD75DFFF4024L;
                CallSite callSite = ZkmStringPool.a("r", (long)3551571894046061414L, (long)l3);
                
                if (Octopus.l.gui.screen() != null) {
                    return;
                }
            
                
                if (!this.y.a().booleanValue()) break block27;
            
                for (n2 = 0; n2 < 9; ++n2) {
                    boolean bl2;
                    
                    
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = n3;
                    objectArray2[1] = bl;
                    objectArray2[0] = l;
                    bl2 = this.U[n2].a(new Object[0]).b(objectArray2);
                
                
                    {
                        if (!bl2) continue;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l2;
                    objectArray3[0] = (boolean)this.z.a();
                    
                    if (ZkmStringPool.a("r", (Object)objectArray3, (long)3544331127829081259L, (long)l3) != false) {
                        continue;
                    }
                
                    n = Octopus.l.player.getInventory().getSelectedSlot();
                    Octopus.l.player.getInventory().setSelectedSlot(n2);
                    ((ClientPlayerInteractionManagerAccessor)Octopus.l.gameMode).callEnsureHasSentCarriedItem();
                    ((MinecraftClientAccessor)Octopus.l).callStartAttack();
                    Octopus.l.player.getInventory().setSelectedSlot(n);
                }
            }
            
            if (!this.J.a().booleanValue()) break block28;
        
            for (n2 = 0; n2 < 9; ++n2) {
                boolean bl3;
                
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = n3;
                objectArray4[1] = bl;
                objectArray4[0] = l;
                bl3 = this.V[n2].a(new Object[0]).b(objectArray4);
            
                {
                    if (!bl3) continue;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l2;
                objectArray5[0] = (boolean)this.K.a();
                
                if (ZkmStringPool.a("r", (Object)objectArray5, (long)3544331127829081259L, (long)l3) != false) {
                    continue;
                }
            
                n = Octopus.l.player.getInventory().getSelectedSlot();
                Octopus.l.player.getInventory().setSelectedSlot(n2);
                ((ClientPlayerInteractionManagerAccessor)Octopus.l.gameMode).callEnsureHasSentCarriedItem();
                ((MinecraftClientAccessor)Octopus.l).callDoItemUse();
                Octopus.l.player.getInventory().setSelectedSlot(n);
            }
        }
    }

    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        long l = W ^ 0x36F7B01D6EDFL;
        long l2 = l ^ 0x7DBDFD4F58A7L;
        
        if (keyRepeatState.g == PressRepeatMode.Press) {
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = true;
            objectArray[0] = keyRepeatState.d;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6847104024621275613L, (long)l);
        }
    
    }

    @EventHandler
    private void a(ModuleState moduleState) {
        long l = W ^ 0x15377B6F3CE1L;
        long l2 = l ^ 0x5E7D363D0A99L;
        
        if (moduleState.f == PressRepeatMode.Press) {
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = false;
            objectArray[0] = moduleState.d;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-953618623832820707L, (long)l);
        }
    
    }

    static {
        W = 40668033436234L;
        Z = new HashMap(13);
        x = new Octopus();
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

