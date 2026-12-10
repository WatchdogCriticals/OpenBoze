/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.screens.Screen;

public class ClientComponent81
implements MinecraftAccessor {
    public static int a;
    public static float b;
    public static float c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static float g;
    public static float h;
    public static float i;
    public static float j;
    public static float k;
    public static float m;
    public static float n;
    public static float o;
    public static boolean p;
    public static boolean q;
    public static Screen r;
    public static boolean s;
    private static final long t;

    public static boolean a(Object[] objectArray) {
        boolean bl;
        block6: {
            block5: {
                Screen screen;
                long l;
                Object object;
                block4: {
                    object = objectArray[0];
                    l = (Long)objectArray[1];
                    l = t ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)-6107590252447518528L, (long)l);
                    
                    screen = r;
                    if (callSite != null) break block4;
                    if (screen == null) break block5;
                
                    screen = r;
                }
                
                if (screen != object) break block5;
                bl = true;
                break block6;
            
            }
            bl = false;
        }
        return bl;
    }

    static {
        t = 41239819987717L;
        f = false;
        p = false;
        q = false;
        r = null;
        s = false;
    }
}

