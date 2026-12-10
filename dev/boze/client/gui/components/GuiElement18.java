/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.BkgXTElement;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.popups.BindPopup2;
import java.util.Objects;

public class GuiElement18
extends BkgXTElement {
    public final AddonModule h;

    public GuiElement18(BindPopup2 bindPopup2, String string, double d, double d2, double d3, double d4, AddonModule addonModule) {
        this.h = addonModule;
        Objects.requireNonNull(bindPopup2);
        super(string, d, d2, d3, d4);
    }

    @Override
    public void c(Object[] objectArray) {
        boolean bl;
        Bind bind;
        Bind bind2;
        AddonModule addonModule;
        ClientComponent113 clientComponent113 = (ClientComponent113)objectArray[0];
        long l = (Long)objectArray[1];
        
        Bind bind3;
        addonModule = this.h;
        bind2 = bind3;
        bind = bind3;
        bl = !clientComponent113.c(new Object[0]);
    
        bind2(bl, clientComponent113.a(new Object[0]));
        addonModule.setBind(bind);
    }

    @Override
    public ClientComponent113 a(Object[] objectArray) {
        boolean bl;
        ClientComponent113 clientComponent113;
        ClientComponent113 clientComponent1132;
        long l = (Long)objectArray[0];
        
        ClientComponent113 clientComponent1133;
        clientComponent1132 = clientComponent1133;
        clientComponent113 = clientComponent1133;
        bl = !this.h.getBind().isButton();
    
        clientComponent1132(bl, this.h.getBind().getBind());
        return clientComponent113;
    }
}

