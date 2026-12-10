/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.graph.FromZero;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class CrystalSpeed
extends FromZero {
    public static final CrystalSpeed U;
    private final ToggleOption V;
    private static final long W;
    private static final Map ab;

    public CrystalSpeed() {
        long l;
        long l2 = l = W ^ 0x60C955DBAC2FL;
        long l3 = l2 ^ 0x33901F4C69ECL;
        long l4 = l2 ^ 0x6C79D649DBBFL;
        super("CrystalSpeed", l4, "Graphs your crystal place speed");
        this.V = new ToggleOption("OnlyWhenAC", true, "Only graph when AutoCrystal is enabled");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l3;
        this.K.a(objectArray);
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2 = l = W ^ 0x54EBA04BDB32L;
        long l3 = l2 ^ 0x460F458BAD8DL;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x28A4D3E0ADDFL;
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-6329273878042410572L, (long)l) != false) {
            Object[] objectArray = new Object[3];
            objectArray[2] = n3;
            objectArray[1] = (int)((short)n2);
            objectArray[0] = n;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = (double)ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)objectArray, (long)-6084219495222462732L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6186528215342317856L, (long)l);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        CrystalSpeed crystalSpeed;
        long l;
        GuiGraphicsExtractor guiGraphicsExtractor;
        long l2;
        block18: {
            block19: {
                boolean bl;
                l2 = (Long)objectArray[0];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                l = l2 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8960940766659596656L, (long)l2);
                
                crystalSpeed = this;
                if (callSite != null) break block18;
            
                {
                    if (!crystalSpeed.V.a().booleanValue()) break block19;
                    if (ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-9153350769590687387L, (long)l2) != false) break block19;
                }
                
                
                if (!(CrystalSpeed.l.gui.screen() instanceof ClickGuiScreen)) return;
            
                bl = ClickGuiScreen.j.k;
            
                if (!bl) {
                    return;
                }
            }
            crystalSpeed = this;
        }
        
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l;
        super.b(objectArray2);
        if (ZkmStringPool.a("r", (long)-9050990776155940372L, (long)l2) == false) return;
        ZkmStringPool.a("r", (Object)"agtt2b", (long)-9143800709396919552L, (long)l2);
        return;
    
    }

    static {
        W = 95932175119748L;
        ab = new HashMap(13);
        U = new CrystalSpeed();
    }

    private static String d(byte[] byArray) {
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

