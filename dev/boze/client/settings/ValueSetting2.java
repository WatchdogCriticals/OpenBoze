/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ValueSetting2
extends OptionBase {
    private int n;
    private final int o;
    public final int p;
    public final int q;
    public final int r;
    public final boolean s;
    private static final long u = 39758903330578L;
    private static final Map B;

    public ValueSetting2(String string, int n, int n2, int n3, int n4, String string2) {
        super(string, string2);
        this.n = n;
        this.o = n;
        this.p = n2;
        this.q = n3;
        this.r = n4;
        this.s = false;
    }

    public ValueSetting2(String string, int n, int n2, int n3, int n4, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = n;
        this.o = n;
        this.p = n2;
        this.q = n3;
        this.r = n4;
        this.s = false;
    }

    public ValueSetting2(int n, short s, String string, int n2, char c, int n3, int n4, int n5, String string2, OptionBase optionBase) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)c << 48 >>> 48) ^ u;
        long l2 = l ^ 0x1FCF3D794AA2L;
        super(string, string2, optionBase, l2);
        this.n = n2;
        this.o = n2;
        this.p = n3;
        this.q = n4;
        this.r = n5;
        this.s = false;
    }

    public ValueSetting2(String string, int n, int n2, int n3, int n4, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase, long l) {
        long l2 = (l = u ^ l) ^ 0x3BEAC2894A09L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = n;
        this.o = n;
        this.p = n2;
        this.q = n3;
        this.r = n4;
        this.s = false;
    }

    @Override
    public Integer a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public Integer b(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Integer c(Object[] objectArray) {
        ValueSetting2 valueSetting2;
        block5: {
            block6: {
                Integer n = (Integer)objectArray[0];
                long l = (Long)objectArray[1];
                l = u ^ l;
                this.n = n;
                CallSite callSite = ZkmStringPool.a("r", (long)-6985795037543160331L, (long)l);
                
                valueSetting2 = this;
                if (callSite == false) break block5;
            
                {
                    if (valueSetting2.h == null) break block6;
                }
                this.h.accept(this.n);
            }
            valueSetting2 = this;
        }
        return valueSetting2.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rF.g>";
        literalArgumentBuilder.then(ValueSetting2.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ValueSetting2.a(objectArray3).executes(commandContext -> {
            long l = u ^ 0x32C1391A0316L;
            long l2 = l ^ 0x34A5D97298FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (Integer)commandContext.getArgument("value", Integer.class);
            this.c(objectArray);
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putInt("Value", this.n);
        return compoundTag;
    }

    public Integer d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.n = compoundTag.getIntOr("Value", this.n);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x623BC5FDB34L;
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
        long l = u ^ 0x12C273C6D386L;
        B = new HashMap(13);
        ZkmStringPool.a("r", (Object)new Module[2], (long)-7847192727673694129L, (long)l);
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

