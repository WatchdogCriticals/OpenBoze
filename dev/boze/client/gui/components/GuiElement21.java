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
import dev.boze.client.gui.popups.HSBPopup;
import dev.boze.client.gui.popups.StaticPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class GuiElement21
extends GuiElement36 {
    public final String g;
    public final ClientComponent33 h;
    private static final Map n = new HashMap(13);

    public GuiElement21(StaticPopup staticPopup, String string, double d, double d2, double d3, double d4, String string2, ClientComponent33 clientComponent33) {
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
            long l2;
            block5: {
                int n = (Integer)objectArray[0];
                long l3 = (Long)objectArray[1];
                long l4 = l3;
                l2 = l4 ^ 0x4E0E7053510FL;
                l = l4 ^ 0x19C6D8400815L;
                CallSite callSite = ZkmStringPool.a("r", (long)6755873232217521921L, (long)l3);
                
                if (callSite == false) break block5;
            
                {
                    if (n != 0) break block6;
                }
                GuiElement21.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            }
            ISO88591CryptoHelper2 iSO88591CryptoHelper2 = new ISO88591CryptoHelper2();
            iSO88591CryptoHelper2.d.add(new IntState5(149, 123, 211));
            iSO88591CryptoHelper2.d.add(new IntState5(123, 148, 211));
            iSO88591CryptoHelper2.g = 0.1f;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new HSBPopup(l, this.g, iSO88591CryptoHelper2, this.h);
            objectArray2[0] = l2;
            ClickGuiScreen.j.d(objectArray2);
        }
    }
}

