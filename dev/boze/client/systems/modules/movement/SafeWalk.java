/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostGrimMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent114;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent90;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class SafeWalk
extends Module {
    public static final SafeWalk x;
    private final ModeOption y;
    private final ValueSetting2 z;
    private final ValueSetting2 A;
    private static final long B;
    private static final Map E;

    public SafeWalk() {
        long l = B ^ 0xBDE5391BEA3L;
        long l2 = l ^ 0x44387F2B5B78L;
        super("SafeWalk", "Prevents you from falling off edges", HudGraphMode.Movement, l2);
        this.y = new ModeOption("Mode", GhostGrimMode.Grim, "SafeWalk mode\n - Ghost: Sneaks at edges (legit, for ghost mode)\n - Grim: Sneaks at edges (for Grim anticheat)\n - NCP: Movement modification (for NCP servers)\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = B ^ 0x36A95F2167CL;
                    long l2 = l ^ 0x619BF49ED46AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3748608127833824245L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)3768428434938732877L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ValueSetting2("Delay", 1, 0, 10, 1, "Sneak delay\nWorks backwards\nHigher values = sneak earlier\n", () -> {
            boolean bl;
            long l = B ^ 0x39C25C5EC700L;
            long l2 = l ^ 0x6DB4B5FD2AE3L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-2003844410607987025L, (long)l) != GhostGrimMode.NCP;
        
            return bl;
        });
        this.A = new ValueSetting2("MinDrop", 0, 0, 256, 1, "Only protect when the drop ahead is at least this many blocks down\n0 = always protect (off)\nLets you walk off small ledges while still stopping deep/void falls\nSo you can leave SafeWalk on without toggling for normal movement\n");
        this.p = true;
    }

    private GhostGrimMode a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = B ^ l) ^ 0xEA6F6CE0BE2L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-1457958401046610235L, (long)l) != false) {
            return GhostGrimMode.Ghost;
        }
    
        return (GhostGrimMode)this.y.a();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l2 = l = B ^ 0x4CA05B712597L;
        long l3 = l2 ^ 0x28CC25FECD98L;
        long l4 = l2 ^ 0x18D6B2D2C874L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        if (!ClientComponent80.a(objectArray)) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)479526991685547064L, (long)l) == GhostGrimMode.NCP) return;
        }
        SafeWalk.l.options.keyShift.setDown(false);
    }

    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        boolean bl;
        long l;
        block5: {
            long l2;
            block6: {
                long l3;
                long l4 = l3 = B ^ 0x5D36941D3035L;
                l = l4 ^ 0x2F1FCDEAD082L;
                long l5 = l4 ^ 0x9407DBEDDD6L;
                l2 = l4 ^ 0x4913A266DBB7L;
                CallSite callSite = ZkmStringPool.a("r", (long)1318681022333877692L, (long)l3);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1370658706291483034L, (long)l3) == GhostGrimMode.NCP) {
                    return;
                }
            
                
                bl = SafeWalk.l.player.isFallFlying();
                if (callSite == null) break block5;
                if (!bl) break block6;
            
                return;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)this.A.a(new Object[0]);
            objectArray[1] = l2;
            objectArray[0] = (int)this.z.a(new Object[0]);
            bl = ClientComponent90.b(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = bl;
        objectArray[0] = l;
        ClientComponent114.a(objectArray);
    }

    @EventHandler
    public void a(ModuleState17 moduleState17) {
        long l;
        long l2 = l = B ^ 0x4FD7004315D3L;
        long l3 = l2 ^ 0x8F1305C79DDL;
        long l4 = l2 ^ 0x1BA1E9E0F830L;
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3955176650359096444L, (long)l) != GhostGrimMode.NCP) {
            return;
        }
    
        
        if (SafeWalk.l.player.isFallFlying()) {
            return;
        }
    
        Object[] objectArray = new Object[3];
        objectArray[2] = (int)this.A.a(new Object[0]);
        objectArray[1] = l3;
        objectArray[0] = moduleState17.e;
        moduleState17.e = ClientComponent90.b(objectArray);
    }

    static {
        B = 61716499080215L;
        E = new HashMap(13);
        x = new SafeWalk();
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

