/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.settings.MigratedConfigSetting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.MainProfileTaskHelper;
import java.util.HashMap;
import java.util.Map;

public class Configs
extends Module {
    public static final Configs x;
    public final CommandOption y;
    public final CommandOption z;
    public final CommandOption A;
    public final CommandOption B;
    public final MigratedConfigSetting C;
    private static final long D;
    private static final Map G;

    public Configs() {
        long l = D ^ 0x69E4D90039CFL;
        long l2 = l ^ 0x16E90C2E807CL;
        super("Configs", "Config system", HudGraphMode.Client, l2);
        this.y = new CommandOption(MainProfileTaskHelper.b, "v2.main.", "Main", "v2.main.default", "Main config\nEverything apart from:\n - Render options and binds\n - Render/Client categories\n");
        this.z = new CommandOption(MainProfileTaskHelper.c, "v2.visuals.", "Visuals", "v2.visuals.default", "Visuals config\n - All modules in Render category\n - All render options in all modules\n - Gui and HUD\n");
        this.A = new CommandOption(MainProfileTaskHelper.d, "v2.binds.", "Binds", "v2.binds.default", "Binds config\nAll binds\n");
        this.B = new CommandOption(MainProfileTaskHelper.e, "v2.client.", "Client", "v2.client.default", "Client config\nAll modules in Client category\nApart from Gui/HUD/Options\n");
        this.C = new MigratedConfigSetting("Legacy", "Legacy (1.0) configs\nSelecting one will migrate it, splitting it into 4 categories\n", MainProfileTaskHelper::a);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)5008781162709330980L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    static {
        D = 9665951135871L;
        G = new HashMap(13);
        x = new Configs();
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

