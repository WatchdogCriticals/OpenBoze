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
import dev.boze.client.gui.popups.HSBPopup2;
import dev.boze.client.gui.popups.StaticPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

public class GuiElement22
extends GuiElement36 {
    public final String g;
    public final ClientComponent33 h;
    private static final Map n = new HashMap(13);

    public GuiElement22(StaticPopup staticPopup, String string, double d, double d2, double d3, double d4, String string2, ClientComponent33 clientComponent33) {
        this.g = string2;
        this.h = clientComponent33;
        Objects.requireNonNull(staticPopup);
        super(string, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public void b(Object[] objectArray) {
        block8: {
            long l;
            long l2;
            block7: {
                int n = (Integer)objectArray[0];
                long l3 = (Long)objectArray[1];
                long l4 = l3;
                l2 = l4 ^ 0x3628FFFA19EFL;
                l = l4 ^ 0x4E0E7053510FL;
                CallSite callSite = ZkmStringPool.a("r", (long)6702810565422714226L, (long)l3);
                if (callSite != false) break block7;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)6697887544853746316L, (long)l3);
                    }
                }
                
                if (n != 0) break block8;
                GuiElement22.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            
            }
            LYr4ZbCryptoHelper lYr4ZbCryptoHelper = new LYr4ZbCryptoHelper(this.g);
            lYr4ZbCryptoHelper.e.add(new IntState5(149, 123, 211));
            lYr4ZbCryptoHelper.e.add(new IntState5(123, 148, 211));
            HashMap hashMap = Colors.x.y;
            synchronized (hashMap) {
                Colors.x.y.put(this.g, lYr4ZbCryptoHelper);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new HSBPopup2(this.g, lYr4ZbCryptoHelper, l2, this.h);
            objectArray2[0] = l;
            ClickGuiScreen.j.d(objectArray2);
        }
    }
}

