/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RangeSliderOption
extends OptionBase {
    private final double[] n;
    private final double[] o;
    private double p;
    public final double q;
    public final double r;
    public final double s;
    public final boolean t;
    private static final long u = 111470198441722L;
    private static final Map B = new HashMap(13);

    public RangeSliderOption(String string, double[] dArray, double d, double d2, double d3, String string2) {
        super(string, string2);
        this.n = dArray;
        this.o = (double[])dArray.clone();
        this.q = d;
        this.r = d2;
        this.s = d3;
        this.t = false;
        this.e(new Object[0]);
    }

    public RangeSliderOption(String string, double[] dArray, double d, double d2, double d3, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = dArray;
        this.o = (double[])dArray.clone();
        this.q = d;
        this.r = d2;
        this.s = d3;
        this.t = false;
        this.e(new Object[0]);
    }

    public RangeSliderOption(String string, double[] dArray, double d, long l, double d2, double d3, String string2, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x60C489DCCD68L;
        super(string, string2, optionBase, l2);
        this.n = dArray;
        this.o = (double[])dArray.clone();
        this.q = d;
        this.r = d2;
        this.s = d3;
        this.t = false;
        this.e(new Object[0]);
    }

    public RangeSliderOption(String string, double[] dArray, double d, char c, double d2, double d3, String string2, char c2, BooleanSupplier booleanSupplier, OptionBase optionBase, int n) {
        long l = ((long)c << 48 | (long)c2 << 48 >>> 16 | (long)n << 32 >>> 32) ^ u;
        long l2 = l ^ 0x5A18B507CA4CL;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = dArray;
        this.o = (double[])dArray.clone();
        this.q = d;
        this.r = d2;
        this.s = d3;
        this.t = false;
        this.e(new Object[0]);
    }

    public double[] a() {
        return this.n;
    }

    public double[] b(Object[] objectArray) {
        this.n[0] = this.o[0];
        this.n[1] = this.o[1];
        return this.n;
    }

    public double a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        double d = (Double)objectArray[1];
        this.n[n] = d;
        return this.n[n];
    }

    public int a(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = u ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-5023801090242084966L, (long)l);
                
                double d2 = this.n[0] - this.n[1];
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (callSite != false) break block2;
                if (d >= 0) break block3;
            
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public int b(Object[] objectArray) {
        double d;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = u ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-79113763897590981L, (long)l);
                
                double d2 = this.n[0] - this.n[1];
                d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite != false) break block2;
                if (d <= 0) break block3;
            
                d = 0.0;
                break block2;
            }
            d = 1.0;
        }
        return (int)d;
    }

    public double b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = u ^ l) ^ 0x3D42D427463FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.n[this.a(objectArray2)];
    }

    public double c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = u ^ l) ^ 0x32CD0BF879B1L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.n[this.b(objectArray2)];
    }

    public double d(Object[] objectArray) {
        return this.p;
    }

    public double e(Object[] objectArray) {
        double d = this.p;
        double d2 = Math.min(this.n[0], this.n[1]);
        double d3 = Math.max(this.n[0], this.n[1]);
        this.p = Math.random() * (d3 - d2) + d2;
        return d;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = DoubleArgumentType.doubleArg();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rv.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = DoubleArgumentType.doubleArg();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rv.g>";
        literalArgumentBuilder.then(RangeSliderOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(RangeSliderOption.a(objectArray3).then(RangeSliderOption.a(objectArray4).executes(commandContext -> {
            Object[] objectArray = new Object[2];
            objectArray[1] = DoubleArgumentType.getDouble((CommandContext)commandContext, (String)"firstvalue");
            objectArray[0] = 0;
            this.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = DoubleArgumentType.getDouble((CommandContext)commandContext, (String)"secondvalue");
            objectArray2[0] = 1;
            this.a(objectArray2);
            return 1;
        }))));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putDouble("Value0", this.n[0]);
        compoundTag.putDouble("Value1", this.n[1]);
        return compoundTag;
    }

    public double[] a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.n[0] = compoundTag.getDoubleOr("Value0", this.n[0]);
        this.n[1] = compoundTag.getDoubleOr("Value1", this.n[1]);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x4FADE6490491L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.a(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a();
    }

    private static String b(byte[] byArray) {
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

