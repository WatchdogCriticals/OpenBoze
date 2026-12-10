/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.settings;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.BindOption;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.ClientAccessor8;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BindOptionSubclass
extends BindOption
implements ClientAccessor8 {
    private final KeybindSetting a;
    private static final long e = 65467330345845L;

    public BindOptionSubclass(ClientModule clientModule, KeybindSetting keybindSetting) {
        super((BaseModule)clientModule, keybindSetting.a, keybindSetting.b, keybindSetting.a(new Object[0]).a(new Object[0]), keybindSetting.a(new Object[0]).c(new Object[0]));
        this.a = keybindSetting;
    }

    @Override
    public Bind getValue() {
        boolean bl;
        Bind bind;
        Bind bind2;
        long l = e ^ 0x1E8F1C314998L;
        ClientComponent113 clientComponent113 = this.a.a(new Object[0]);
        
        Bind bind3;
        bind2 = bind3;
        bind = bind3;
        bl = !clientComponent113.c(new Object[0]);
    
        bind2(bl, clientComponent113.a(new Object[0]));
        return bind;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Bind setValue(Bind bind) {
        Bind bind2;
        block7: {
            boolean bl;
            ClientComponent113 clientComponent113;
            ClientComponent113 clientComponent1132;
            long l = e ^ 0x522003B444E8L;
            CallSite callSite = ZkmStringPool.a("r", (long)8962371672004300742L, (long)l);
            
            ClientComponent113 clientComponent1133;
            clientComponent1132 = clientComponent1133;
            clientComponent113 = clientComponent1133;
            bl = !bind.isButton();
        
            clientComponent1132(bl, bind.getBind());
            ClientComponent113 clientComponent1134 = clientComponent113;
            
            this.a.c(new Object[]{clientComponent1134});
            bind2 = this.getValue();
            if (callSite == null) break block7;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)8907597386243416086L, (long)l) == false ? 1 : 0) != 0, (long)8881548276732885440L, (long)l);
            }
        }
        return bind2;
    }

    @Override
    public Bind reset() {
        this.a.b(new Object[0]);
        return this.getValue();
    }

    @Override
    public void setBind(Bind bind) {
        boolean bl;
        ClientComponent113 clientComponent113;
        ClientComponent113 clientComponent1132;
        long l = e ^ 0x135688A8A04L;
        CallSite callSite = ZkmStringPool.a("r", (long)-5580823499906629334L, (long)l);
        
        ClientComponent113 clientComponent1133;
        clientComponent1132 = clientComponent1133;
        clientComponent113 = clientComponent1133;
        bl = !bind.isButton();
    
        clientComponent1132(bl, bind.getBind());
        ClientComponent113 clientComponent1134 = clientComponent113;
        
        this.a.c(new Object[]{clientComponent1134});
        if (ZkmStringPool.a("r", (long)-5454474592888273159L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"b004R", (long)-5436199447498680979L, (long)l);
        }
    
    }

    @Override
    public void setBind(int n, boolean bl) {
        boolean bl2;
        ClientComponent113 clientComponent113;
        ClientComponent113 clientComponent1132;
        long l = e ^ 0x71F2925E9B4CL;
        
        ClientComponent113 clientComponent1133;
        clientComponent1132 = clientComponent1133;
        clientComponent113 = clientComponent1133;
        bl2 = !bl;
    
        clientComponent1132(bl2, n);
        ClientComponent113 clientComponent1134 = clientComponent113;
        this.a.c(new Object[]{clientComponent1134});
    }

    @Override
    public int getBind() {
        return this.a.a(new Object[0]).a(new Object[0]);
    }

    @Override
    public boolean isButton() {
        boolean bl;
        block2: {
            block3: {
                long l = e ^ 0x637BAE208350L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4911020540157507458L, (long)l);
                
                bl = this.a.a(new Object[0]).c(new Object[0]);
                if (callSite != null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isParent() {
        long l = e ^ 0x1D2B4D8B4BCFL;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public KeybindSetting a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Bind)object);
    }

    @Override
    public Object getValue() {
        return this.getValue();
    }

    @Override
    public OptionBase a(Object[] objectArray) {
        return this.a(new Object[0]);
    }
}

