/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class BlockComponent4
implements ClientAccessor2 {
    public final ToggleOption a;
    public final ToggleOption b;
    public final ToggleOption c;
    public final ToggleOption d;
    public final ToggleOption e;
    public final ToggleOption f;
    public final ValueSetting2 g;
    public final ToggleOption h;
    public final ToggleOption i;
    public final ToggleOption j;
    public final ToggleOption k;
    public final ToggleOption l;
    public final ToggleOption m;
    public final ValueSetting7 n;
    private static final long o = 49422518501055L;
    private static final Map r = new HashMap(13);

    public BlockComponent4() {
        long l = o ^ 0x153C617A84A9L;
        long l2 = l ^ 0x78CECB830275L;
        this.a = new ToggleOption("Fog", true, "Don't render fog");
        this.b = new ToggleOption("Weather", true, "Don't render weather");
        this.c = new ToggleOption("WorldBorder", false, "Don't render world border");
        this.d = new ToggleOption("Signs", false, "Don't render signs");
        this.e = new ToggleOption("AllBlockEntities", false, "Don't render all block entities");
        this.f = new ToggleOption("CustomBlockEntities", false, "Don't render custom block entities\nUse '.set norender blockentities add <block entity>' to add block entities to the list\nUse '.set norender blockentities del <block entity>' to remove block entities from the list\nUse '.set norender blockentities list' to list all block entities in the list", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = o ^ 0x3FA14D3FDB9AL;
                    CallSite callSite = ZkmStringPool.a("r", (long)7163995063793926053L, (long)l);
                    
                    bl = this.e.a();
                    if (callSite == false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.g = new ValueSetting2("BlockEntityRange", 250, 0, 500, 5, "Maximum distance to hide block entities", () -> {
            boolean bl;
            long l = o ^ 0x4FFF01430D5AL;
            CallSite callSite = ZkmStringPool.a("r", (long)-5404971462186512746L, (long)l);
            
            bl = this.e.a();
            if (callSite != false) return bl;
        
            {
                if (bl) return true;
                if (this.f.a() == false) return false;
            }
            return true;
        });
        this.h = new ToggleOption("Inverse", false, "Only render block entities within range instead of hiding them within range", () -> {
            boolean bl;
            long l = o ^ 0x7BF4F701C9D3L;
            CallSite callSite = ZkmStringPool.a("r", (long)8152319998068043244L, (long)l);
            
            bl = this.e.a();
            if (callSite == false) return bl;
        
            {
                if (bl) return true;
                if (this.f.a() == false) return false;
            }
            return true;
        });
        this.i = new ToggleOption("ItemFrames", false, "Don't render item frames");
        this.j = new ToggleOption("EnchantGlint", false, "Don't render enchant glint");
        this.k = new ToggleOption("Blindness", true, "Don't render blindness overlay");
        this.l = new ToggleOption("Darkness", true, "Don't render darkness");
        this.m = new ToggleOption("Underwater", false, "See underwater as if you were in air\nRemoves water fog, tint, overlay and FOV change\nWater surfaces are only drawn from their air side");
        this.n = new ValueSetting7("World", "World rendering settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m}, l2);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.n.a(new Object[0]);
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

