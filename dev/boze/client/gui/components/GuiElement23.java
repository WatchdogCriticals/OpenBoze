/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.GuiElement36;
import dev.boze.client.gui.popups.HuePopup;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class GuiElement23
extends GuiElement36 {
    public final IntState5 g;

    public GuiElement23(HuePopup huePopup, String string, double d, double d2, double d3, double d4, IntState5 intState5) {
        this.g = intState5;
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
        block16: {
            IntState5 intState5;
            block18: {
                IntState5 intState52;
                String string;
                CallSite callSite;
                long l;
                long l2;
                block17: {
                    block15: {
                        int n = (Integer)objectArray[0];
                        l2 = (Long)objectArray[1];
                        l = l2 ^ 0x126D4EE39765L;
                        callSite = ZkmStringPool.a("r", (long)6702810565422714226L, (long)l2);
                        
                        if (callSite != false) break block15;
                    
                        {
                            if (n != 0) break block16;
                        }
                        GuiElement23.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    }
                    String string2 = GLFW.glfwGetClipboardString((long)GuiElement23.l.getWindow().handle());
                    
                    string = string2;
                    if (callSite != false) break block17;
                
                    {
                        if (string == null) break block16;
                    }
                    string = string2.trim();
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string;
                objectArray2[0] = l;
                intState5 = HuePopup.a(objectArray2);
                
                intState52 = intState5;
                if (callSite != false) break block18;
            
                {
                    if (intState52 == null) break block16;
                }
                this.g.d = intState5.d;
                this.g.e = intState5.e;
                intState52 = this.g;
            }
            intState52.f = intState5.f;
        }
    }
}

