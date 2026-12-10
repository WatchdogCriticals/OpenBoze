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
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ToggleOption
extends Option {
    private boolean value;
    private final boolean defaultValue;
    private static final Map j = new HashMap(13);

    public ToggleOption(BaseModule baseModule, String string, String string2) {
        this(baseModule, string, string2, false);
    }

    public ToggleOption(BaseModule baseModule, String string, String string2, boolean bl) {
        super(baseModule, string, string2);
        this.value = bl;
        this.defaultValue = bl;
    }

    public ToggleOption(BaseModule baseModule, String string, String string2, boolean bl, Option option) {
        super(baseModule, string, string2, option);
        this.value = bl;
        this.defaultValue = bl;
    }

    public ToggleOption(BaseModule baseModule, String string, String string2, boolean bl, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, bl, booleanSupplier, null);
    }

    public ToggleOption(BaseModule baseModule, String string, String string2, boolean bl, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        this.value = bl;
        this.defaultValue = bl;
    }

    @Override
    public Boolean getValue() {
        return this.value;
    }

    public Boolean setValue(Boolean bl) {
        this.value = bl;
        return this.value;
    }

    @Override
    public Boolean reset() {
        this.value = this.defaultValue;
        return this.value;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("value", this.getValue());
        return jsonObject;
    }

    @Override
    public Boolean fromJson(JsonObject jsonObject) {
        return this.setValue(jsonObject.get("value").getAsBoolean());
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Boolean)object);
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

