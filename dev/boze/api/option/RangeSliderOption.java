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
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RangeSliderOption
extends Option {
    private final double[] value;
    private final double[] defaultValue;
    public final double min;
    public final double max;
    public final double step;
    private static final long a = 74069158221293L;
    private static final Map f = new HashMap(13);

    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, double d5) {
        super(baseModule, string, string2);
        this.min = d3;
        this.max = d4;
        this.step = d5;
        this.value = new double[]{Mth.clamp((double)d, (double)d3, (double)d4), Mth.clamp((double)d2, (double)d3, (double)d4)};
        this.defaultValue = (double[])this.value.clone();
    }

    /*
     * WARNING - void declaration
     */
    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, double d5, Option option) {
        long l = a ^ 0x240254561DBDL;
        CallSite callSite = ZkmStringPool.a("r", (long)5557844367088029021L, (long)l);
        super(baseModule, string, string2, option);
        this.min = d3;
        this.max = d4;
        CallSite callSite2 = callSite;
        
        this.step = d5;
        this.value = new double[]{Mth.clamp((double)d, (double)d3, (double)d4), Mth.clamp((double)d2, (double)d3, (double)d4)};
        this.defaultValue = (double[])this.value.clone();
        if (ZkmStringPool.a("r", (long)5499786118066575323L, (long)l) != false) {
            void var17_12;
            ZkmStringPool.a("r", (int)(++var17_12), (long)5601097253961966546L, (long)l);
        }
    
    }

    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, double d5, BooleanSupplier booleanSupplier) {
        this(baseModule, string, string2, d, d2, d3, d4, d5, booleanSupplier, null);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RangeSliderOption(BaseModule baseModule, String string, String string2, double d, double d2, double d3, double d4, double d5, BooleanSupplier booleanSupplier, Option option) {
        block5: {
            long l = a ^ 0x7D74273E3862L;
            super(baseModule, string, string2, booleanSupplier, option);
            this.min = d3;
            this.max = d4;
            this.step = d5;
            this.value = new double[]{Mth.clamp((double)d, (double)d3, (double)d4), Mth.clamp((double)d2, (double)d3, (double)d4)};
            CallSite callSite = ZkmStringPool.a("r", (long)7565545408845850754L, (long)l);
            
            this.defaultValue = (double[])this.value.clone();
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)7544607823545604615L, (long)l) == false ? 1 : 0) != 0, (long)7589636960345025490L, (long)l);
            }
        }
    }

    public double[] getValue() {
        return this.value;
    }

    public double[] setValue(double[] dArray) {
        this.set(0, dArray[0]);
        this.set(1, dArray[1]);
        return this.value;
    }

    public double set(int n, double d) {
        this.value[n] = Mth.clamp((double)d, (double)this.min, (double)this.max);
        return this.value[n];
    }

    public int minIndex() {
        double d;
        block2: {
            block3: {
                long l = a ^ 0x771A2EE87403L;
                CallSite callSite = ZkmStringPool.a("r", (long)2730364685578190326L, (long)l);
                
                double d2 = this.value[0] - this.value[1];
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (callSite == false) break block2;
                if (d > 0) break block3;
            
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public int maxIndex() {
        double d;
        block2: {
            block3: {
                long l = a ^ 0xBE995791CFBL;
                CallSite callSite = ZkmStringPool.a("r", (long)5556396049548563726L, (long)l);
                
                double d2 = this.value[0] - this.value[1];
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite == false) break block2;
                if (d <= 0) break block3;
            
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public double getMin() {
        return this.value[this.minIndex()];
    }

    public double getMax() {
        return this.value[this.maxIndex()];
    }

    public double[] reset() {
        this.value[0] = this.defaultValue[0];
        this.value[1] = this.defaultValue[1];
        return this.value;
    }

    @Override
    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("value0", (Number)this.value[0]);
        jsonObject.addProperty("value1", (Number)this.value[1]);
        return jsonObject;
    }

    public double[] fromJson(JsonObject jsonObject) {
        this.value[0] = jsonObject.get("value0").getAsDouble();
        this.value[1] = jsonObject.get("value1").getAsDouble();
        return this.value;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((double[])object);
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

