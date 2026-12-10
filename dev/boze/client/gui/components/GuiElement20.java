/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.GuiElement36;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.gui.popups.StaticPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class GuiElement20
extends GuiElement36 {
    public final String g;
    public final ClientComponent33 h;
    private static final Map n = new HashMap(13);

    public GuiElement20(StaticPopup staticPopup, String string, double d, double d2, double d3, double d4, String string2, ClientComponent33 clientComponent33) {
        this.g = string2;
        this.h = clientComponent33;
        Objects.requireNonNull(staticPopup);
        super(string, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            long l;
            int n;
            int n2;
            int n3;
            block5: {
                int n4 = (Integer)objectArray[0];
                long l2 = (Long)objectArray[1];
                long l3 = l2;
                long l4 = l3 ^ 0x64EC4A79988DL;
                n3 = (int)(l4 >>> 48);
                n2 = (int)(l4 << 16 >>> 32);
                n = (int)(l4 << 48 >>> 48);
                l = l3 ^ 0x4E0E7053510FL;
                CallSite callSite = ZkmStringPool.a("r", (long)6702810565422714226L, (long)l2);
                
                if (callSite != false) break block5;
            
                {
                    if (n4 != 0) break block6;
                }
                GuiElement20.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            }
            IntState5 intState5 = new IntState5(149, 123, 211);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new HuePopup((char)n3, this.g, n2, (short)n, intState5, this.h);
            objectArray2[0] = l;
            ClickGuiScreen.j.d(objectArray2);
        }
    }
}

