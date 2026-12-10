/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.api.addon;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.event.EventModuleToggle;
import dev.boze.api.option.BindOption;
import dev.boze.api.option.Option;
import dev.boze.api.utility.config.Serializable;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class AddonModule
implements Serializable,
BaseModule {
    private final String name;
    private String description;
    private String title;
    private boolean state;
    private final BindOption bind;
    public final ArrayList options;
    private boolean visible;
    private boolean notify;
    private boolean onlyWhileHolding;
    private static int[] b;
    private static final long a;
    private static final Map e;

    public AddonModule(String string, String string2) {
        long l = a ^ 0x298862B16EF5L;
        this.options = new ArrayList();
        this.visible = true;
        this.notify = false;
        this.onlyWhileHolding = false;
        this.name = string;
        this.description = string2;
        this.title = string;
        CallSite callSite = ZkmStringPool.a("r", (long)-8802267238821925411L, (long)l);
        
        this.state = false;
        this.bind = new BindOption(this, "Bind", "Keybind for " + string);
        if (ZkmStringPool.a("r", (long)-8828990419274801423L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new int[3], (long)-8657805665281071847L, (long)l);
        }
    
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    @Override
    public void setTitle(String string) {
        this.title = string;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public void setDescription(String string) {
        this.description = string;
    }

    @Override
    public boolean getState() {
        return this.state;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean setState(boolean bl) {
        block13: {
            block12: {
                boolean bl2;
                long l;
                block11: {
                    boolean bl3;
                    l = a ^ 0x51BF82C86F52L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8899279290251809670L, (long)l);
                    
                    bl3 = bl;
                
                    {
                        if (bl3 != this.state) break block11;
                        return false;
                    }
                }
                
                bl2 = this.state = bl;
            
                
                if (!bl2) break block12;
                this.onEnable();
                BozeInstance.INSTANCE.subscribe(this);
                break block13;
            
            }
            BozeInstance.INSTANCE.unsubscribe(this);
            this.onDisable();
        }
        BozeInstance.INSTANCE.post(EventModuleToggle.get(this));
        return true;
    }

    @Override
    public void onEnable() {
    }

    @Override
    public void onDisable() {
    }

    @Override
    public Bind getBind() {
        return this.bind.getValue();
    }

    @Override
    public void setBind(Bind bind) {
        this.bind.setBind(bind);
    }

    @Override
    public String getArrayListInfo() {
        return "";
    }

    @Override
    public boolean isVisible() {
        return this.visible;
    }

    @Override
    public void setVisible(boolean bl) {
        this.visible = bl;
    }

    @Override
    public boolean shouldNotify() {
        return this.notify;
    }

    @Override
    public void setNotify(boolean bl) {
        this.notify = bl;
    }

    @Override
    public boolean isOnlyWhileHolding() {
        return this.onlyWhileHolding;
    }

    @Override
    public void setOnlyWhileHolding(boolean bl) {
        this.onlyWhileHolding = bl;
    }

    @Override
    public List getOptions() {
        return this.options;
    }

    public BindOption getBindOption() {
        return this.bind;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        block4: {
            long l = a ^ 0x5FDB34CC1AE1L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1023330012624283191L, (long)l);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("title", this.title);
            jsonObject2.addProperty("state", Boolean.valueOf(this.state));
            jsonObject2.addProperty("visible", Boolean.valueOf(this.visible));
            CallSite callSite2 = callSite;
            jsonObject2.addProperty("notify", Boolean.valueOf(this.notify));
            jsonObject2.addProperty("onlyWhileHolding", Boolean.valueOf(this.onlyWhileHolding));
            for (Option option : this.options) {
                
                jsonObject = jsonObject2;
                if (callSite2 == null) {
                    jsonObject.add(option.name, (JsonElement)option.toJson());
                    continue;
                }
                break block4;
            
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    @Override
    public AddonModule fromJson(JsonObject jsonObject) {
        long l = a ^ 0x74232514FE21L;
        CallSite callSite = ZkmStringPool.a("r", (long)1516672105017539849L, (long)l);
        this.title = jsonObject.get("title").getAsString();
        this.setState(jsonObject.get("state").getAsBoolean());
        this.visible = jsonObject.get("visible").getAsBoolean();
        CallSite callSite2 = callSite;
        this.notify = jsonObject.get("notify").getAsBoolean();
        this.onlyWhileHolding = jsonObject.get("onlyWhileHolding").getAsBoolean();
        for (Option option : this.options) {
            option.fromJson(jsonObject.get(option.name).getAsJsonObject());
            if (callSite2 == null) continue;
        }
        return this;
    }

    @Override
    public Object fromJson(JsonObject jsonObject) {
        return this.fromJson(jsonObject);
    }

    public static void b(int[] nArray) {
        b = nArray;
    }

    public static int[] b() {
        return b;
    }

    static {
        a = 135788227325839L;
        long l = a ^ 0x2DCADE27383CL;
        e = new HashMap(13);
        ZkmStringPool.a("r", null, (long)-3382115509849230384L, (long)l);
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

