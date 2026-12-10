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
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

public class ColorsElement
extends GuiElement36 {
    public final IntState5 g;
    private static final Map k = new HashMap(13);

    public ColorsElement(HuePopup huePopup, String string, double d, double d2, double d3, double d4, IntState5 intState5) {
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
        block6: {
            long l;
            block5: {
                int n = (Integer)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = l2 ^ 0x4B33C9F9BCE3L;
                CallSite callSite = ZkmStringPool.a("r", (long)6755873232217521921L, (long)l2);
                
                if (callSite == false) break block5;
            
                {
                    if (n != 0) break block6;
                }
                ColorsElement.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
            }
            String string = String.format("#%02X%02X%02X", this.g.d, this.g.e, this.g.f);
            GLFW.glfwSetClipboardString((long)ColorsElement.l.getWindow().handle(), (CharSequence)string);
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[]{string};
            objectArray2[2] = "(highlight)%s(default) copied to clipboard";
            objectArray2[1] = "Colors";
            objectArray2[0] = l;
            ChatImpl.d(objectArray2);
        }
    }

    private static String a(byte[] byArray) {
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

