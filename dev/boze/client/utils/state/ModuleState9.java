/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.chat.GuiMessageTag
 *  net.minecraft.network.chat.Component
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.ModuleHelper;
import java.lang.invoke.CallSite;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModuleState9
extends ModuleHelper {
    private static final ModuleState9 c;
    private Component d;
    private GuiMessageTag e;
    private boolean f;
    private static final long h;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ModuleState9 a(Object[] objectArray) {
        ModuleState9 moduleState9;
        block5: {
            Component component = (Component)objectArray[0];
            long l = (Long)objectArray[1];
            GuiMessageTag guiMessageTag = (GuiMessageTag)objectArray[2];
            l = h ^ l;
            c.b(new Object[]{false});
            ModuleState9.c.d = component;
            CallSite callSite = ZkmStringPool.a("r", (long)4013720745433645811L, (long)l);
            
            ModuleState9.c.e = guiMessageTag;
            ModuleState9.c.f = false;
            moduleState9 = c;
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3794797299864421917L, (long)l) == false ? (byte)1 : 0) != 0, (long)3839826952565045192L, (long)l);
            }
        }
        return moduleState9;
    }

    public Component a(Object[] objectArray) {
        return this.d;
    }

    public GuiMessageTag a(Object[] objectArray) {
        return this.e;
    }

    /*
     * WARNING - void declaration
     */
    public void c(Object[] objectArray) {
        Component component = (Component)objectArray[0];
        long l = (Long)objectArray[1];
        l = h ^ l;
        this.d = component;
        CallSite callSite = ZkmStringPool.a("r", (long)-8979421068926978526L, (long)l);
        
        this.f = true;
        if (ZkmStringPool.a("r", (long)-9189315945564900660L, (long)l) == false) {
            void var5_5;
            ZkmStringPool.a("r", (int)(++var5_5), (long)-9193032872223268174L, (long)l);
        }
    
    }

    public boolean b(Object[] objectArray) {
        return this.f;
    }

    static {
        h = 17961984619440L;
        long l = h ^ 0x373477D7E4C3L;
        c = new ModuleState9();
        ZkmStringPool.a("r", (int)36, (long)-7900165838224576379L, (long)l);
    }
}

