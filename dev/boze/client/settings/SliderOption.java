/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SliderOption
extends OptionBase {
    private double n;
    private final double o;
    public final double p;
    public final double q;
    public final double r;
    public final boolean s;
    private static final long u = 12538490195556L;
    private static final Map B;

    public SliderOption(String string, double d, double d2, double d3, double d4, String string2) {
        super(string, string2);
        this.n = d;
        this.o = d;
        this.p = d2;
        this.q = d3;
        this.r = d4;
        this.s = false;
    }

    public SliderOption(String string, double d, double d2, double d3, double d4, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = d;
        this.o = d;
        this.p = d2;
        this.q = d3;
        this.r = d4;
        this.s = false;
    }

    public SliderOption(String string, double d, double d2, double d3, double d4, String string2, long l, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x597CDC502D76L;
        super(string, string2, optionBase, l2);
        this.n = d;
        this.o = d;
        this.p = d2;
        this.q = d3;
        this.r = d4;
        this.s = false;
    }

    public SliderOption(String string, double d, double d2, double d3, double d4, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase, long l) {
        long l2 = (l = u ^ l) ^ 0x38B414B5A4DFL;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = d;
        this.o = d;
        this.p = d2;
        this.q = d3;
        this.r = d4;
        this.s = false;
    }

    @Override
    public Double a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public Double b(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    @Override
    public Double c(Object[] objectArray) {
        Double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        l = u ^ l;
        
        this.n = d;
        if (this.h != null) {
            this.h.accept(this.n);
        }
    
        return this.n;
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
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rw.g>";
        literalArgumentBuilder.then(SliderOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(SliderOption.a(objectArray3).executes(commandContext -> {
            long l = u ^ 0x2A77F8D38AC2L;
            long l2 = l ^ 0xC101DE46FB8L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (Double)commandContext.getArgument("value", Double.class);
            this.c(objectArray);
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putDouble("Value", this.n);
        return compoundTag;
    }

    public Double d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.n = compoundTag.getDoubleOr("Value", this.n);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x63222FE95DF2L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a(new Object[0]);
    }

    static {
        long l = u ^ 0x3EFC544FAE30L;
        B = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-6582945607271039237L, (long)l);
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

