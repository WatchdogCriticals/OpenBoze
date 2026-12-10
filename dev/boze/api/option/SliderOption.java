/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.util.Mth
 */
package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.Option;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SliderOption
extends Option {
    private double value;
    private final double defaultValue;
    public final double min;
    public final double max;
    public final double step;
    private static final Map i = new HashMap(13);

    public SliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4) {
        super(baseModule, string, string2);
        this.value = d;
        this.min = d2;
        this.max = d3;
        this.step = d4;
        this.defaultValue = d;
    }

    public SliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, Option option) {
        super(baseModule, string, string2, option);
        this.value = d;
        this.min = d2;
        this.max = d3;
        this.step = d4;
        this.defaultValue = d;
    }

    public SliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, d, d2, d3, d4, booleanSupplier, null);
    }

    public SliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        this.value = d;
        this.min = d2;
        this.max = d3;
        this.step = d4;
        this.defaultValue = d;
    }

    @Override
    public Double getValue() {
        return this.value;
    }

    public Double setValue(Double d) {
        this.value = Mth.clamp((double)d, (double)this.min, (double)this.max);
        return this.value;
    }

    @Override
    public Double reset() {
        this.value = this.defaultValue;
        return this.value;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("value", (Number)this.value);
        return jsonObject;
    }

    @Override
    public Double fromJson(JsonObject jsonObject) {
        this.value = jsonObject.get("value").getAsDouble();
        return this.value;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Double)object);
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

