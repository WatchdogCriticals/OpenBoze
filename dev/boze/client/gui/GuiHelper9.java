/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiHelper9 {
    private static final long a = 76950984564772L;

    public static double a(Object[] objectArray) {
        return GuiHelper4.a * 4.0;
    }

    public static double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = a ^ l) ^ 0xEEC0F9079DFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return GuiIcon.DELETE.a(objectArray2);
    }

    public static void a(Object[] objectArray) {
        Minecraft.getInstance().getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        double d;
        block18: {
            CallSite callSite;
            long l;
            block20: {
                double d2;
                double d3;
                double d4;
                block19: {
                    block17: {
                        double d5 = (Double)objectArray[0];
                        d4 = (Double)objectArray[1];
                        double d6 = (Double)objectArray[2];
                        d3 = (Double)objectArray[3];
                        double d7 = (Double)objectArray[4];
                        l = (Long)objectArray[5];
                        d2 = (Double)objectArray[6];
                        l = a ^ l;
                        callSite = ZkmStringPool.a("r", (long)3811623890325260606L, (long)l);
                        
                        d = d5 == d6 ? 0 : (d5 > d6 ? 1 : -1);
                        if (callSite == false) break block17;
                    
                        {
                            if (d < 0) break block18;
                        }
                        double d8 = d5 - (d6 + d7);
                        d = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                    }
                    
                    if (callSite == false) break block19;
                
                    {
                        if (d > 0) break block18;
                    }
                    d = d4 == d3 ? 0 : (d4 > d3 ? 1 : -1);
                }
                
                if (callSite == false) break block20;
            
                {
                    if (d < 0) break block18;
                }
                double d9 = d4 - (d3 + d2);
                d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
            }
            
            if (callSite == false) return (boolean)d;
            if (d > 0) break block18;
        
            d = 1.0;
            return (boolean)d;
        }
        d = 0.0;
        return (boolean)d;
    }

    public static double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        int n = (Integer)objectArray[3];
        long l2 = (l = a ^ l) ^ 0x1B7F48F690ECL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        return d + d2 - GuiHelper4.a * 4.0 - GuiHelper9.b(objectArray2) - (double)n * (GuiHelper9.b(objectArray3) + GuiHelper9.a(new Object[0]));
    }

    public static double d(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        return d + d2 * 0.5;
    }

    public static boolean b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[3];
        double d4 = (Double)objectArray[4];
        long l2 = l = a ^ l;
        long l3 = l2 ^ 0x66154D653582L;
        long l4 = l2 ^ 0x7DB17C799066L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        double d5 = GuiHelper9.b(objectArray2);
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = d5;
        objectArray3[5] = l4;
        objectArray3[4] = d5;
        objectArray3[3] = d4 - d5 * 0.5;
        objectArray3[2] = d3;
        objectArray3[1] = d2;
        objectArray3[0] = d;
        return GuiHelper9.a(objectArray3);
    }

    static {
        long l = a ^ 0x6B6A547E007CL;
        if (ZkmStringPool.a("r", (long)-6525753410567382860L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)-6466813094926538041L, (long)l);
        }
    }
}

