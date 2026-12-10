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
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeOption
extends Option {
    private Enum value;
    private final Enum defaultValue;
    private static final long c = 3292010990041L;
    private static final Map i = new HashMap(13);

    public ModeOption(BaseModule baseModule, String string, String string2, Enum enum_) {
        this(baseModule, string, string2, enum_, () -> true, null);
    }

    public ModeOption(BaseModule baseModule, String string, String string2, Enum enum_, Option option) {
        super(baseModule, string, string2, option);
        this.value = enum_;
        this.defaultValue = enum_;
    }

    public ModeOption(BaseModule baseModule, String string, String string2, Enum enum_, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, enum_, booleanSupplier, null);
    }

    public ModeOption(BaseModule baseModule, String string, String string2, Enum enum_, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        this.value = enum_;
        this.defaultValue = enum_;
    }

    public Class getEnumClass() {
        return this.value.getClass();
    }

    public List getModes() {
        return Arrays.stream((Enum[])this.getEnumClass().getEnumConstants()).map(Enum::name).collect(Collectors.toList());
    }

    public String getModeName() {
        return this.value.name();
    }

    public String getValueName() {
        return this.value.name();
    }

    @Override
    public Enum getValue() {
        return this.value;
    }

    public Enum setValue(Enum enum_) {
        this.value = enum_;
        return this.value;
    }

    @Override
    public Enum reset() {
        this.value = this.defaultValue;
        return this.value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setValueByName(String string) {
        long l = c ^ 0x1E13843BC94L;
        Enum[] enumArray = (Enum[])this.getEnumClass().getEnumConstants();
        int n = enumArray.length;
        int n2 = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-1060875408263911083L, (long)l);
        do {
            block8: {
                if (n2 >= n) return;
                Enum enum_ = enumArray[n2];
                
                if (callSite == false) continue;
            
                {
                    if (!enum_.name().equalsIgnoreCase(string)) break block8;
                }
                this.value = enum_;
                return;
            }
            ++n2;
        } while (callSite != false);
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mode", this.value.name());
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Enum fromJson(JsonObject jsonObject) {
        block6: {
            String string;
            JsonObject jsonObject2;
            block5: {
                long l = c ^ 0x66838318F48CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5089239045295300275L, (long)l);
                
                jsonObject2 = jsonObject;
                string = "mode";
                if (callSite == false) break block5;
            
                {
                    if (!jsonObject2.has(string)) break block6;
                }
                jsonObject2 = jsonObject;
                string = "mode";
            }
            String string2 = jsonObject2.get(string).getAsString();
            this.setValueByName(string2);
        }
        return this.value;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Enum)object);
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

