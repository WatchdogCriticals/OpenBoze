/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.option;

import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.utility.config.Serializable;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.function.BooleanSupplier;

public abstract class Option
implements Serializable {
    public final BaseModule owner;
    public final String name;
    public final String description;
    private BooleanSupplier visibility = () -> true;
    private Option parent;
    private final ArrayList children = new ArrayList();
    private static final long d = 138000592202597L;

    public Option(BaseModule baseModule, String string, String string2) {
        this(baseModule, string, string2, () -> true, null);
    }

    public Option(BaseModule baseModule, String string, String string2, Option option) {
        this(baseModule, string, string2, () -> true, option);
    }

    public Option(BaseModule baseModule, String string, String string2, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, booleanSupplier, null);
    }

    public Option(BaseModule baseModule, String string, String string2, BooleanSupplier booleanSupplier, Option option) {
        this.owner = baseModule;
        this.name = string;
        this.description = string2;
        this.visibility = booleanSupplier;
        this.parent = option;
        if (option != null) {
            option.children.add(this);
        }
        if (baseModule instanceof AddonModule) {
            AddonModule addonModule = (AddonModule)baseModule;
            addonModule.options.add(this);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String getFullName() {
        Option option;
        block5: {
            long l = d ^ 0x59BDE262CABL;
            CallSite callSite = ZkmStringPool.a("r", (long)-4413684557646429501L, (long)l);
            
            option = this.parent;
            if (callSite != false) return option.name;
        
            if (option == null) break block5;
            return this.parent.getFullName() + "." + this.name;
        }
        option = this;
        return option.name;
    }

    public abstract Object getValue();

    public abstract Object setValue(Object var1);

    public abstract Object reset();

    public Option getParent() {
        return this.parent;
    }

    public void setParent(Option option) {
        this.parent = option;
    }

    public boolean isParent() {
        boolean bl;
        block2: {
            block3: {
                long l = d ^ 0x5B2345359BDFL;
                CallSite callSite = ZkmStringPool.a("r", (long)8408263183817436322L, (long)l);
                
                bl = this.children.isEmpty();
                if (callSite == false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    public void setVisibility(BooleanSupplier booleanSupplier) {
        this.visibility = booleanSupplier;
    }

    public boolean isVisible() {
        return this.visibility.getAsBoolean();
    }

    static {
        long l = d ^ 0x59C6F682C7FFL;
        if (ZkmStringPool.a("r", (long)2922875966786744450L, (long)l) == false) {
            ZkmStringPool.a("r", (int)63, (long)2986268483880142616L, (long)l);
        }
    }
}

