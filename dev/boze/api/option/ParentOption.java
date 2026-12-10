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
import java.util.function.BooleanSupplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ParentOption
extends Option {
    public ParentOption(BaseModule baseModule, String string, String string2) {
        super(baseModule, string, string2, () -> true, null);
    }

    public ParentOption(BaseModule baseModule, String string, String string2, BooleanSupplier booleanSupplier) {
        super(baseModule, string, string2, booleanSupplier, null);
    }

    @Override
    public Boolean getValue() {
        return false;
    }

    public Boolean setValue(Boolean bl) {
        return false;
    }

    @Override
    public Boolean reset() {
        return false;
    }

    @Override
    public JsonObject toJson() {
        return new JsonObject();
    }

    @Override
    public Boolean fromJson(JsonObject jsonObject) {
        return false;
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
}

