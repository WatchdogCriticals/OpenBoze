/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.screens.ConnectScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.ServerData$Type
 *  net.minecraft.client.multiplayer.resolver.ServerAddress
 *  net.minecraft.client.resources.language.I18n
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.resources.language.I18n;

public class AutoReconnect
extends Module {
    public static final AutoReconnect x;
    public final SliderOption y;
    public static Button z;
    public static double A;
    private static final long B;
    private static final Map E;

    public AutoReconnect() {
        long l = B ^ 0x7F5795B15AC1L;
        long l2 = l ^ 0x2DDD8F703A30L;
        super("AutoReconnect", "Automatically reconnect to servers", HudGraphMode.Misc, l2);
        this.y = new SliderOption("Delay", 5.0, 0.0, 300.0, 0.1, "Delay for reconnecting in seconds");
    }

    public static String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = B ^ l;
        Object object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/mn.c>";
        if (ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-4318708512153735795L, (long)l) != false) {
            object = (String)object + " " + String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/mn.c>", A);
        }
        return object;
    }

    public static void a(Object[] objectArray) {
        block2: {
            long l;
            block3: {
                l = (Long)objectArray[0];
                l = B ^ l;
                ServerData serverData = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2428704259767809234L, (long)l))).e.a;
                String string = serverData.ip;
                CallSite callSite = ZkmStringPool.a("r", (long)2562776242980741567L, (long)l);
                
                if (callSite == null) break block2;
                if (!string.contains(":")) break block3;
            
                string = string.substring(0, string.indexOf(":"));
            }
            ConnectScreen.startConnecting((Screen)new TitleScreen(), (Minecraft)Minecraft.getInstance(), (ServerAddress)ServerAddress.parseString((String)((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2428704259767809234L, (long)l))).e.a.ip), (ServerData)new ServerData(I18n.get((String)"<UNRESOLVED_ZKM_STRING:dev/boze/client/mn.a>", (Object[])new Object[0]), ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2428704259767809234L, (long)l))).e.a.ip, ServerData.Type.OTHER), (boolean)false, null);
        }
    }

    static {
        B = 41013858705725L;
        E = new HashMap(13);
        x = new AutoReconnect();
        A = 5.0;
    }

    private static String b(byte[] byArray) {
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

