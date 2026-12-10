/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.option.Option;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.api.render.ColorMaker;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ColorOption
extends Option
implements ClientColorBinding {
    private ColorOption$Value value;
    private final ColorOption$Value defaultValue;
    private final boolean singleOpacity;
    private static final long c = 111614320285424L;
    private static final Map i = new HashMap(13);

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f) {
        this(baseModule, string, string2, clientColor, f, f, true, () -> true, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, Option option) {
        this(baseModule, string, string2, clientColor, f, f, true, () -> true, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2) {
        this(baseModule, string, string2, clientColor, f, f2, false, () -> true, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2, Option option) {
        this(baseModule, string, string2, clientColor, f, f2, false, () -> true, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, clientColor, f, f, true, booleanSupplier, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, BooleanSupplier booleanSupplier, Option option) {
        this(baseModule, string, string2, clientColor, f, f, true, booleanSupplier, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, clientColor, f, f2, false, booleanSupplier, null);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2, BooleanSupplier booleanSupplier, Option option) {
        this(baseModule, string, string2, clientColor, f, f2, false, booleanSupplier, option);
    }

    public ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2, boolean bl) {
        this(baseModule, string, string2, clientColor, f, f2, bl, () -> true, null);
    }

    private ColorOption(BaseModule baseModule, String string, String string2, ClientColor clientColor, float f, float f2, boolean bl, BooleanSupplier booleanSupplier, Option option) {
        super(baseModule, string, string2, booleanSupplier, option);
        Objects.requireNonNull(clientColor, "Default color cannot be null");
        this.singleOpacity = bl;
        this.defaultValue = new ColorOption$Value("_default", clientColor.copy(), f, f2, bl);
        this.value = this.defaultValue.copy();
        if (this.value.color != null) {
            this.value.color.choose(this);
        }
    }

    @Override
    public ColorOption$Value getValue() {
        return this.value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ColorOption$Value setValue(ColorOption$Value colorOption$Value) {
        float f;
        String string;
        long l;
        block43: {
            String string2;
            String string3;
            block42: {
                block41: {
                    block40: {
                        block39: {
                            ColorOption$Value colorOption$Value2;
                            block38: {
                                l = c ^ 0x57E294E5B900L;
                                CallSite callSite = ZkmStringPool.a("r", (long)3168900337328305128L, (long)l);
                                
                                colorOption$Value2 = colorOption$Value;
                                if (callSite == false) return colorOption$Value2;
                            
                                {
                                    if (colorOption$Value2 == null) break block38;
                                    if (colorOption$Value.color != null) break block39;
                                }
                            }
                            colorOption$Value2 = this.value;
                            return colorOption$Value2;
                        }
                        
                        
                        if (this.value == null) break block40;
                    
                    
                        {
                            if (this.value.color == null) break block40;
                        }
                        this.value.color.unchoose(this);
                    }
                    
                    
                    if (colorOption$Value.name != null) break block41;
                
                    string3 = "_default";
                    break block42;
                
                }
                string3 = colorOption$Value.name;
            }
            string = string3;
            
            string2 = string;
        
            {
                if (string2.startsWith("_default")) break block43;
            }
            
            if (ColorMaker.get(string) == null) {
                return this.value;
            }
        
        }
        float f2 = colorOption$Value.fillOpacity;
        
        f = this.singleOpacity ? f2 : colorOption$Value.outlineOpacity;
    
        float f3 = f;
        this.value = new ColorOption$Value(string, colorOption$Value.color.copy(), f2, f3, this.singleOpacity);
        this.value.color.choose(this);
        return this.value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ColorOption$Value reset() {
        block19: {
            block17: {
                block18: {
                    var1_1 = ColorOption.c ^ 11257639525982L;
                    var3_2 = ZkmStringPool.a("r", (long)5522661976778396854L, (long)var1_1);
                    
                    v0 = this.value;
                    if (var3_2 == false) break block17;
                
                    {
                        if (v0 == null) break block18;
                        ** if (this.value.color == null) goto lbl21
                    }
lbl-1000:
                    // 1 sources

                    {
                        this.value.color.unchoose(this);
                    }
                }
                v0 = this.value = this.defaultValue.copy();
            }
            
            if (var3_2 == false) break block19;
            v5 = v0.color;
        
            
            if (v5 != null) {
                this.value.color.choose(this);
            }
        
            v0 = this.value;
        }
        return v0;
    }

    public boolean isSingleOpacity() {
        return this.singleOpacity;
    }

    public ColorOption$Value getDefaultValue() {
        return this.defaultValue.copy();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JsonObject toJson() {
        JsonObject jsonObject;
        block9: {
            String string;
            block10: {
                String string2;
                CallSite callSite;
                long l;
                block11: {
                    ColorOption$Value colorOption$Value;
                    block7: {
                        block8: {
                            l = c ^ 0x4127A628639EL;
                            jsonObject = new JsonObject();
                            callSite = ZkmStringPool.a("r", (long)-1052675919847855754L, (long)l);
                            
                            colorOption$Value = this.value;
                            if (callSite == false) break block7;
                        
                            {
                                if (colorOption$Value.name != null) break block8;
                            }
                            string2 = "_default";
                            break block11;
                        }
                        colorOption$Value = this.value;
                    }
                    string2 = colorOption$Value.name;
                }
                string = string2;
                
                if (callSite == false) break block9;
                if (!string.startsWith("_default")) break block10;
            
                string = "_default";
            }
            jsonObject.addProperty("selection", string);
            jsonObject.addProperty("fillOpacity", (Number)Float.valueOf(this.value.fillOpacity));
            jsonObject.addProperty("outlineOpacity", (Number)Float.valueOf(this.value.outlineOpacity));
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
    public ColorOption$Value fromJson(JsonObject jsonObject) {
        float f;
        ColorOption$Value colorOption$Value;
        block42: {
            ColorOption$Value colorOption$Value2;
            ClientColor clientColor;
            String string;
            float f2;
            float f3;
            String string2;
            CallSite callSite;
            long l;
            block40: {
                block41: {
                    float f4;
                    float f5;
                    block45: {
                        block39: {
                            String string3;
                            JsonObject jsonObject2;
                            block38: {
                                float f6;
                                block44: {
                                    block37: {
                                        String string4;
                                        JsonObject jsonObject3;
                                        block36: {
                                            String string5;
                                            block43: {
                                                block35: {
                                                    String string6;
                                                    JsonObject jsonObject4;
                                                    block34: {
                                                        block32: {
                                                            block33: {
                                                                l = c ^ 0x408B0336CBC7L;
                                                                callSite = ZkmStringPool.a("r", (long)6360820274478454842L, (long)l);
                                                                
                                                                jsonObject4 = jsonObject;
                                                                if (callSite != false) break block32;
                                                            
                                                                {
                                                                    if (jsonObject4 != null) break block33;
                                                                    return this.value;
                                                                }
                                                            }
                                                            jsonObject4 = jsonObject;
                                                        }
                                                        
                                                        string6 = "selection";
                                                        if (callSite != false) break block34;
                                                    
                                                        {
                                                            if (!jsonObject4.has(string6)) break block35;
                                                        }
                                                        jsonObject4 = jsonObject;
                                                        string6 = "selection";
                                                    }
                                                    string5 = jsonObject4.get(string6).getAsString();
                                                    break block43;
                                                }
                                                string5 = "_default";
                                            }
                                            string2 = string5;
                                            
                                            jsonObject3 = jsonObject;
                                            string4 = "fillOpacity";
                                            if (callSite != false) break block36;
                                        
                                            {
                                                if (!jsonObject3.has(string4)) break block37;
                                            }
                                            jsonObject3 = jsonObject;
                                            string4 = "fillOpacity";
                                        }
                                        f6 = jsonObject3.get(string4).getAsFloat();
                                        break block44;
                                    }
                                    f6 = this.value.fillOpacity;
                                }
                                f3 = f6;
                                
                                jsonObject2 = jsonObject;
                                string3 = "outlineOpacity";
                                if (callSite != false) break block38;
                            
                                {
                                    if (!jsonObject2.has(string3)) break block39;
                                }
                                jsonObject2 = jsonObject;
                                string3 = "outlineOpacity";
                            }
                            f5 = jsonObject2.get(string3).getAsFloat();
                            break block45;
                        }
                        f5 = this.value.outlineOpacity;
                    }
                    f2 = f5;
                    
                    string = string2;
                    if (callSite != false) break block40;
                    if (!string.startsWith("_default")) break block41;
                
                    ColorOption$Value colorOption$Value3 = this.reset();
                    
                    ColorOption$Value colorOption$Value4 = colorOption$Value3;
                    f4 = f3;
                
                    {
                        colorOption$Value4.fillOpacity = f4;
                        colorOption$Value3.outlineOpacity = this.singleOpacity ? f3 : f2;
                    }
                    return colorOption$Value3;
                }
                string = string2;
            }
            if ((clientColor = ColorMaker.get(string)) != null) return this.setValue(new ColorOption$Value(string2, clientColor, f3, f2, this.singleOpacity));
            colorOption$Value = this.reset();
            
            colorOption$Value2 = colorOption$Value;
            f = f3;
            if (callSite != false) break block42;
        
            {
                colorOption$Value2.fillOpacity = f;
                colorOption$Value2 = colorOption$Value;
                f = this.singleOpacity ? f3 : f2;
            }
        }
        colorOption$Value2.outlineOpacity = f;
        return colorOption$Value;
    }

    @Override
    public void onClientColorDeleted() {
        this.reset();
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((ColorOption$Value)object);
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

