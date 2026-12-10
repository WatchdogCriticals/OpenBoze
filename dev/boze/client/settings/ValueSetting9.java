/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.FloatArgumentType;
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
public class ValueSetting9
extends OptionBase {
    private float n;
    private final float o;
    public final float p;
    public final float q;
    public final float r;
    public final boolean s;
    private static final long u = 83959397637147L;
    private static final Map B;

    public ValueSetting9(String string, float f, float f2, float f3, float f4, String string2) {
        super(string, string2);
        this.n = f;
        this.o = f;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = false;
    }

    public ValueSetting9(String string, float f, float f2, float f3, float f4, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = f;
        this.o = f;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = false;
    }

    public ValueSetting9(String string, float f, float f2, float f3, int n, float f4, String string2, short s, OptionBase optionBase, int n2) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ u;
        long l2 = l ^ 0x3C07ABE157FDL;
        super(string, string2, optionBase, l2);
        this.n = f;
        this.o = f;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = false;
    }

    public ValueSetting9(String string, float f, float f2, float f3, float f4, String string2, BooleanSupplier booleanSupplier, long l, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x656EB128FAB3L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = f;
        this.o = f;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = false;
    }

    @Override
    public Float a(Object[] objectArray) {
        return Float.valueOf(this.n);
    }

    @Override
    public Float b(Object[] objectArray) {
        this.n = this.o;
        return Float.valueOf(this.n);
    }

    @Override
    public Float c(Object[] objectArray) {
        Float f = (Float)objectArray[0];
        this.n = f.floatValue();
        return Float.valueOf(this.n);
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = FloatArgumentType.floatArg();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rz.g>";
        literalArgumentBuilder.then(ValueSetting9.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ValueSetting9.a(objectArray3).executes(commandContext -> {
            this.c(new Object[]{(Float)commandContext.getArgument("value", Float.class)});
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putFloat("Value", this.n);
        return compoundTag;
    }

    public Float d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.n = compoundTag.getFloatOr("Value", this.n);
        return Float.valueOf(this.n);
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x2A75E9C5339DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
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
        long l = u ^ 0x4BEEF4D50C2L;
        B = new HashMap(13);
        ZkmStringPool.a("r", null, (long)596114688206593616L, (long)l);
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

