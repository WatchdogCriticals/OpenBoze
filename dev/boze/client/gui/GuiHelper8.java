/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper9;
import dev.boze.client.gui.components.GuiIcon;
import java.lang.invoke.CallSite;

public class GuiHelper8 {
    private static final long a = 29860045801986L;

    public static void a(Object[] objectArray) {
        GuiIcon guiIcon = (GuiIcon)((Object)objectArray[0]);
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x58FA2C52E616L;
        long l4 = l2 ^ 0x79D0921417C2L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        double d3 = GuiHelper9.b(objectArray2);
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2962037761608211923L, (long)l);
        objectArray3[2] = l4;
        objectArray3[1] = d2 - d3 * 0.5;
        objectArray3[0] = d;
        guiIcon.a(objectArray3);
    }

    public static void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        double d3 = (Double)objectArray[2];
        GuiIcon[] guiIconArray = (GuiIcon[])objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x3E0B4085EA90L;
        long l4 = l2 ^ 0x235AFD54764CL;
        CallSite callSite = ZkmStringPool.a("r", (long)-1477843219544467802L, (long)l);
        for (int i = 0; i < guiIconArray.length; ++i) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = i;
            objectArray2[2] = d2;
            objectArray2[1] = d;
            objectArray2[0] = l3;
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l4;
            objectArray3[2] = d3;
            objectArray3[1] = GuiHelper9.c(objectArray2);
            objectArray3[0] = guiIconArray[i];
            GuiHelper8.a(objectArray3);
            if (callSite != false) continue;
        }
    }
}

