/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.settings.ToggleOption;
import java.lang.invoke.CallSite;

public class GuiHelper6 {
    public GuiIcon a;
    public Runnable b;
    public ToggleOption c;
    public double d;
    public double e;
    public double f;
    private static final long g = 61260162768753L;

    public GuiHelper6(GuiIcon guiIcon, Runnable runnable, ToggleOption toggleOption) {
        this.a = guiIcon;
        this.b = runnable;
        this.c = toggleOption;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        ToggleOption toggleOption;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = g ^ l;
            callSite = ZkmStringPool.a("r", (long)-5136130535994151128L, (long)l);
            
            toggleOption = this.c;
            if (callSite == null) break block7;
        
            {
                if (toggleOption == null) return false;
            }
            toggleOption = this.c;
        }
        
        boolean bl = toggleOption.a();
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }
}

