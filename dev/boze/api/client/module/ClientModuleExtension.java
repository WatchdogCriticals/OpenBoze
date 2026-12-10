/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package dev.boze.api.client.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.Option;
import dev.boze.api.utility.config.Serializable;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.List;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientModuleExtension
implements Serializable {
    public final ClientModule parent;
    private static final long a = 120575031175461L;

    public ClientModuleExtension(ClientModule clientModule) {
        this.parent = clientModule;
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public final void enable() {
        BozeInstance.INSTANCE.subscribe(this);
        this.onEnable();
    }

    public final void disable() {
        this.onDisable();
        BozeInstance.INSTANCE.unsubscribe(this);
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        block4: {
            long l = a ^ 0x490D12271C4BL;
            JsonObject jsonObject2 = new JsonObject();
            CallSite callSite = ZkmStringPool.a("r", (long)-1111740548970313108L, (long)l);
            List list = this.parent.getExtensionOptions(this);
            for (Option option : list) {
                
                jsonObject = jsonObject2;
                if (callSite != null) {
                    jsonObject.add(option.name, (JsonElement)option.toJson());
                    continue;
                }
                break block4;
            
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ClientModuleExtension fromJson(JsonObject jsonObject) {
        long l = a ^ 0x3271A00A00B0L;
        List list = this.parent.getExtensionOptions(this);
        CallSite callSite = ZkmStringPool.a("r", (long)-1411536943722326377L, (long)l);
        for (Option option : list) {
            block6: {
                Object object;
                
                object = jsonObject;
                if (callSite == null) break block6;
            
                {
                    if (!object.has(option.name)) break block6;
                }
                object = option.fromJson(jsonObject.get(option.name).getAsJsonObject());
            }
            if (callSite != null) continue;
        }
        return this;
    }

    @Override
    public Object fromJson(JsonObject jsonObject) {
        return this.fromJson(jsonObject);
    }
}

