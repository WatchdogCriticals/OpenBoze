/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.Option;
import dev.boze.api.utility.input.Bind;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BindOption
extends Option {
    private Bind bindInstance;
    private final Bind defaultBindInstance;
    private static final Map i = new HashMap(13);

    public BindOption(BaseModule baseModule, String string, String string2) {
        this(baseModule, string, string2, -1, false);
    }

    public BindOption(BaseModule baseModule, String string, String string2, int n, boolean bl) {
        super(baseModule, string, string2);
        this.bindInstance = new Bind(bl, n);
        this.defaultBindInstance = new Bind(bl, n);
    }

    public BindOption(BaseModule baseModule, String string, String string2, int n, boolean bl, Option option) {
        super(baseModule, string, string2, option);
        this.bindInstance = new Bind(bl, n);
        this.defaultBindInstance = new Bind(bl, n);
    }

    public BindOption(BaseModule baseModule, String string, String string2, int n, boolean bl, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, n, bl, booleanSupplier, null);
    }

    public BindOption(BaseModule baseModule, String string, String string2, int n, boolean bl, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        this.bindInstance = new Bind(bl, n);
        this.defaultBindInstance = new Bind(bl, n);
    }

    @Override
    public Bind getValue() {
        return this.bindInstance;
    }

    public Bind setValue(Bind bind) {
        this.bindInstance = new Bind(bind.isButton(), bind.getBind());
        return this.bindInstance;
    }

    @Override
    public Bind reset() {
        this.bindInstance = new Bind(this.defaultBindInstance.isButton(), this.defaultBindInstance.getBind());
        return this.bindInstance;
    }

    public int getBind() {
        return this.bindInstance.getBind();
    }

    public boolean isButton() {
        return this.bindInstance.isButton();
    }

    public void setBind(Bind bind) {
        this.bindInstance = new Bind(bind.isButton(), bind.getBind());
    }

    public void setBind(int n, boolean bl) {
        this.bindInstance = new Bind(bl, n);
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("bind", (Number)this.bindInstance.getBind());
        jsonObject.addProperty("isButton", Boolean.valueOf(this.bindInstance.isButton()));
        return jsonObject;
    }

    @Override
    public Bind fromJson(JsonObject jsonObject) {
        int n = jsonObject.get("bind").getAsInt();
        boolean bl = jsonObject.get("isButton").getAsBoolean();
        this.bindInstance = new Bind(bl, n);
        return this.bindInstance;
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

