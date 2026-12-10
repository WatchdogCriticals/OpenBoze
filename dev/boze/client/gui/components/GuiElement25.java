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
import dev.boze.client.gui.components.GuiElement36;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.access.ClientAccessor11;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class GuiElement25
extends GuiElement36 {
    public final ClientAccessor11 g;
    public final IntState5 h;

    public GuiElement25(HuePopup huePopup, String string, double d, double d2, double d3, double d4, ClientAccessor11 clientAccessor11, IntState5 intState5) {
        this.g = clientAccessor11;
        this.h = intState5;
        Objects.requireNonNull(huePopup);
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
            block5: {
                int n = (Integer)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = l2 ^ 0x42D2878E2C06L;
                CallSite callSite = ZkmStringPool.a("r", (long)6702810565422714226L, (long)l2);
                
                if (callSite != false) break block5;
            
                {
                    if (n != 0) break block6;
                }
                GuiElement25.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                this.g.a(this.h);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ClickGuiScreen.j.c(objectArray2);
        }
    }
}

