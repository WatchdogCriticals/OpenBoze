/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.ModColorMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.TtfSetting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.TtfFileHelper;
import java.util.HashMap;
import java.util.Map;

public class Fonts
extends Module {
    public static final Fonts x;
    public final TtfSetting y;
    public final TtfSetting z;
    public final TtfSetting A;
    public final TtfFileHelper B;
    public final ModeOption C;
    public final ValueSetting9 D;
    public final ValueSetting9 E;
    public final ClientColorBindingImpl F;
    private static final long G;
    private static final Map J;

    public Fonts() {
        long l;
        long l2 = l = G ^ 0x55122767957DL;
        long l3 = l2 ^ 0x66681EB4B5C4L;
        long l4 = l2 ^ 0x16357C5425C3L;
        long l5 = l2 ^ 0x7D1118233993L;
        super("Fonts", "Choose fonts for client", HudGraphMode.Client, l5);
        this.y = new TtfSetting("GuiFont", "lexend", "Font to use for Gui", GuihudMode.GUI);
        this.z = new TtfSetting("HudFont", "lexend", "Font to use HUD", GuihudMode.HUD);
        this.A = new TtfSetting("WorldFont", "lexend", "Font to use for world renders (Nametags/etc.)", GuihudMode.WORLD);
        this.B = new TtfFileHelper("VanillaFont", "vanilla", "Font for Minecraft's text (chat, menus, etc.)\nSet to vanilla to use the default font");
        this.C = new ModeOption("Shadow", ModColorMode.Mod, "Font shadow - toggleable in individual modules\n - Mod: Modify text color for shadow\n - Color: Use custom color for shadow\n");
        this.D = new ValueSetting9("Opacity", 0.25f, 0.0f, 1.0f, 0.01f, "Opacity modifier for shadow", () -> {
            boolean bl;
            long l = G ^ 0x626BD8E8E91BL;
            
            bl = this.C.a() == ModColorMode.Mod;
        
            return bl;
        }, l4, this.C);
        this.E = new ValueSetting9("Lightness", 0.75f, 0.0f, 1.0f, 0.01f, "Lightness modifier for shadow", () -> {
            boolean bl;
            long l = G ^ 0x6482349C90BEL;
            
            bl = this.C.a() == ModColorMode.Mod;
        
            return bl;
        }, l4, this.C);
        this.F = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.q, "Shadow color", () -> {
            boolean bl;
            long l = G ^ 0x3C39D1DDD3A8L;
            
            bl = this.C.a() == ModColorMode.Color;
        
            return bl;
        }, this.C);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-257364790761450037L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.C}}, (long)-268929080978964060L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        this.b = false;
        return false;
    }

    static {
        G = 105297263684898L;
        J = new HashMap(13);
        x = new Fonts();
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

