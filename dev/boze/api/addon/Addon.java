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
import dev.boze.api.Globals;
import dev.boze.api.addon.AddonDispatcher;
import dev.boze.api.addon.AddonModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.utility.config.JsonTools;
import dev.boze.api.utility.config.Serializable;
import dev.boze.client.core.ZkmStringPool;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Addon
implements Serializable {
    public final String id;
    public final String name;
    public final String description;
    public final String version;
    public final ArrayList modules = new ArrayList();
    public final ArrayList extensions = new ArrayList();
    public final AddonDispatcher dispatcher;
    private String category = null;
    private static final long a = 32225107757228L;
    private static final Map d = new HashMap(13);

    public Addon(String string, String string2, String string3, String string4) {
        this(string, string2, string3, string4, new AddonDispatcher());
    }

    public Addon(String string, String string2, String string3, String string4, AddonDispatcher addonDispatcher) {
        this.id = string;
        this.name = string2;
        this.description = string3;
        this.version = string4;
        this.dispatcher = addonDispatcher;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void createCategory(String string) {
        block6: {
            block5: {
                Addon addon;
                long l = a ^ 0x5EBBFA90155DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2786881992522682026L, (long)l);
                
                addon = this;
                if (callSite != null) break block5;
            
                {
                    if (addon.category != null) break block6;
                }
                addon = this;
            }
            addon.category = string;
        }
    }

    public String getCategory() {
        return this.category;
    }

    public abstract boolean initialize();

    public void load() {
        JsonTools.loadObject(this, "config", this);
    }

    public void postInitialize() {
    }

    public void shutdown() {
        JsonTools.saveObject(this, "config", this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public File getDir() {
        File file;
        block5: {
            File file2;
            block6: {
                long l = a ^ 0x32784CAEA798L;
                file2 = new File(Globals.getAddonDir(), this.id);
                CallSite callSite = ZkmStringPool.a("r", (long)7752504017501946771L, (long)l);
                
                file = file2;
                if (callSite != null) break block5;
            
                {
                    if (file.exists()) break block6;
                }
                file2.mkdir();
            }
            file = file2;
        }
        return file;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        block12: {
            JsonObject jsonObject2;
            boolean bl;
            CallSite callSite;
            long l;
            block10: {
                block11: {
                    l = a ^ 0x39EA63D83DC2L;
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("id", this.id);
                    jsonObject.addProperty("name", this.name);
                    jsonObject.addProperty("description", this.description);
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-1023330012624283191L, (long)l);
                    jsonObject.addProperty("version", this.version);
                    callSite = callSite2;
                    
                    bl = this.modules.isEmpty();
                    if (callSite != null) break block10;
                    if (bl) break block11;
                
                    jsonObject2 = new JsonObject();
                    for (Serializable serializable : this.modules) {
                        
                        jsonObject2.add(((AddonModule)serializable).getName(), (JsonElement)((AddonModule)serializable).toJson());
                    
                    }
                    jsonObject.add("modules", (JsonElement)jsonObject2);
                }
                bl = this.extensions.isEmpty();
            }
            if (!bl) {
                jsonObject2 = new JsonObject();
                for (Serializable serializable : this.extensions) {
                    
                    jsonObject2.add(((ClientModuleExtension)serializable).parent.getName(), (JsonElement)((ClientModuleExtension)serializable).toJson());
                    if (callSite == null) {
                        continue;
                    }
                    break block12;
                
                }
                jsonObject.add("extensions", (JsonElement)jsonObject2);
            }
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
    public Addon fromJson(JsonObject jsonObject) {
        block28: {
            String string;
            JsonObject jsonObject2;
            boolean bl;
            String string2;
            JsonObject jsonObject3;
            long l;
            block27: {
                boolean bl2;
                boolean bl3;
                l = a ^ 0x42DF2282CB24L;
                CallSite callSite = ZkmStringPool.a("r", (long)516258037822025519L, (long)l);
                
                bl3 = jsonObject.has("modules");
            
                {
                    if (!bl3) break block27;
                    bl2 = jsonObject.get("modules").isJsonObject();
                }
                if (bl2) {
                    jsonObject3 = jsonObject.getAsJsonObject("modules");
                    for (Serializable serializable : this.modules) {
                        boolean bl4;
                        string2 = ((AddonModule)serializable).getName();
                        
                        bl4 = jsonObject3.has(string2);
                    
                        {
                            if (!bl4) continue;
                        }
                        ((AddonModule)serializable).fromJson(jsonObject3.getAsJsonObject(string2));
                    }
                }
            }
            
            
            if (!jsonObject.has("extensions")) break block28;
        
        
            {
                bl = jsonObject.get("extensions").isJsonObject();
            }
            
            if (!bl) break block28;
            jsonObject2 = jsonObject;
            string = "extensions";
        
            jsonObject3 = jsonObject2.getAsJsonObject(string);
            for (Serializable serializable : this.extensions) {
                string2 = ((ClientModuleExtension)serializable).parent.getName();
                
                if (!jsonObject3.has(string2)) continue;
                ((ClientModuleExtension)serializable).fromJson(jsonObject3.getAsJsonObject(string2));
            
            }
        }
        return this;
    }

    @Override
    public Object fromJson(JsonObject jsonObject) {
        return this.fromJson(jsonObject);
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

