/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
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
public class Value0Setting
extends OptionBase {
    private final int[] n;
    private final int[] o;
    private int p;
    public final int q;
    public final int r;
    public final int s;
    public final boolean t;
    private static final long u = 109927820130360L;
    private static final Map B = new HashMap(13);

    public Value0Setting(String string, int[] nArray, int n, int n2, int n3, String string2) {
        super(string, string2);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n2;
        this.s = n3;
        this.t = false;
        this.g(new Object[0]);
    }

    public Value0Setting(String string, int[] nArray, int n, int n2, int n3, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n2;
        this.s = n3;
        this.t = false;
        this.g(new Object[0]);
    }

    public Value0Setting(int n, String string, long l, int[] nArray, int n2, int n3, int n4, String string2, OptionBase optionBase) {
        long l2 = ((long)n << 32 | l << 32 >>> 32) ^ u;
        long l3 = l2 ^ 0x556186904A84L;
        super(string, string2, optionBase, l3);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n2;
        this.r = n3;
        this.s = n4;
        this.t = false;
        this.g(new Object[0]);
    }

    public Value0Setting(String string, int[] nArray, int n, int n2, int n3, long l, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x2A6569FA0E25L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = nArray;
        this.o = (int[])nArray.clone();
        this.q = n;
        this.r = n2;
        this.s = n3;
        this.t = false;
        this.g(new Object[0]);
    }

    public int[] a(Object[] objectArray) {
        return this.n;
    }

    public int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = u ^ l) ^ 0x3C8F38ABCABFL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.n[this.d(objectArray2)];
    }

    public int b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = u ^ l) ^ 0x6EC11FB5C5D4L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.n[this.e(objectArray2)];
    }

    public int[] b(Object[] objectArray) {
        this.n[0] = this.o[0];
        this.n[1] = this.o[1];
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int c(Object[] var1_1) {
        block14: {
            var2_2 = (Integer)var1_1[0];
            var4_3 = (Long)var1_1[1];
            var3_4 = (Integer)var1_1[2];
            var4_3 = Value0Setting.u ^ var4_3;
            var6_5 = ZkmStringPool.a("r", (long)1582949409089310762L, (long)var4_3);
            
            v0 = this.t;
        
            {
                if (v0) break block14;
                if (var3_4 <= this.r) ** GOTO lbl-1000
            }
            var3_4 = this.r;
            
            break block14;
        
lbl-1000:
            // 1 sources

            {
                v6 = var3_4;
            }
            if (v6 < this.q) {
                var3_4 = this.q;
            }
        }
        this.n[var2_2] = var3_4;
        return this.n[var2_2];
    }

    public int d(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = u ^ l;
        
        n = this.n[0] < this.n[1] ? 0 : 1;
    
        return n;
    }

    public int e(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = u ^ l;
        
        n = this.n[0] > this.n[1] ? 0 : 1;
    
        return n;
    }

    public int f(Object[] objectArray) {
        return this.p;
    }

    public int g(Object[] objectArray) {
        int n = this.p;
        int n2 = Math.min(this.n[0], this.n[1]);
        int n3 = Math.max(this.n[0], this.n[1]);
        this.p = (int)(Math.random() * (double)(n3 - n2 + 1) + (double)n2);
        return n;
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
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rE.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rE.g>";
        literalArgumentBuilder.then(Value0Setting.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(Value0Setting.a(objectArray3).then(Value0Setting.a(objectArray4).executes(commandContext -> {
            long l = u ^ 0x5F40BED5E60CL;
            long l2 = l ^ 0x1722A06CF51AL;
            Object[] objectArray = new Object[3];
            objectArray[2] = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"firstvalue");
            objectArray[1] = l2;
            objectArray[0] = 0;
            this.c(objectArray);
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = IntegerArgumentType.getInteger((CommandContext)commandContext, (String)"secondvalue");
            objectArray2[1] = l2;
            objectArray2[0] = 1;
            this.c(objectArray2);
            return 1;
        }))));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putInt("Value0", this.n[0]);
        compoundTag.putInt("Value1", this.n[1]);
        return compoundTag;
    }

    public int[] c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.n[0] = compoundTag.getIntOr("Value0", this.n[0]);
        this.n[1] = compoundTag.getIntOr("Value1", this.n[1]);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x28950F7B9DEL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.c(objectArray2);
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

