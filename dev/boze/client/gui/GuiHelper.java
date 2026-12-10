/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GuiHelper {
    private static final GuiHelper a;
    public GuiGraphicsExtractor b;
    public int c;
    public int d;
    public float e;
    private static final long f;

    public static GuiHelper a(Object[] objectArray) {
        GuiHelper guiHelper;
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        l = GuiHelper.f ^ l;
        GuiHelper.a.b = guiGraphicsExtractor;
        GuiHelper.a.c = n;
        GuiHelper.a.d = n2;
        CallSite callSite = ZkmStringPool.a("r", (long)-8765163133233514050L, (long)l);
        
        GuiHelper.a.e = f;
        guiHelper = a;
        if (ZkmStringPool.a("r", (long)-8857786563125479514L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new Module[4], (long)-8859035835042633720L, (long)l);
        }
    
        return guiHelper;
    }

    static {
        f = 2768570438841L;
        a = new GuiHelper();
    }
}

