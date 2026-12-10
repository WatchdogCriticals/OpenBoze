/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.settings.OptionBase;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class KeybindSetting
extends OptionBase {
    private final ClientComponent113 n;
    private final ClientComponent113 o;
    private static final long p = 9185400122833L;
    private static final Map s = new HashMap(13);

    public KeybindSetting(String string, ClientComponent113 clientComponent113, String string2) {
        super(string, string2);
        this.n = clientComponent113;
        this.o = clientComponent113;
    }

    public KeybindSetting(String string, ClientComponent113 clientComponent113, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = clientComponent113;
        this.o = clientComponent113;
    }

    public KeybindSetting(long l, String string, ClientComponent113 clientComponent113, String string2, OptionBase optionBase) {
        long l2 = (l = p ^ l) ^ 0x1FEA0BC32F84L;
        super(string, string2, optionBase, l2);
        this.n = clientComponent113;
        this.o = clientComponent113;
    }

    public KeybindSetting(String string, ClientComponent113 clientComponent113, long l, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        long l2 = (l = p ^ l) ^ 0x76648A934A00L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = clientComponent113;
        this.o = clientComponent113;
    }

    @Override
    public ClientComponent113 a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public ClientComponent113 b(Object[] objectArray) {
        return this.n.c(new Object[]{this.o});
    }

    @Override
    public ClientComponent113 c(Object[] objectArray) {
        ClientComponent113 clientComponent113 = (ClientComponent113)objectArray[0];
        return this.n.c(new Object[]{clientComponent113});
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x79DE10368D2FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        compoundTag.put("Keybind", (Tag)this.n.e(objectArray2));
        return compoundTag;
    }

    public ClientComponent113 d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getCompound("Keybind").ifPresent(this.n::a);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x760FD2F684C9L;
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

