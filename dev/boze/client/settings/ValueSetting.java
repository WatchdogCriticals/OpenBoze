/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.GETFileHelper;
import java.io.File;
import java.io.FileInputStream;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ValueSetting
extends OptionBase {
    private String n;
    private final String o;
    private static final long p = 74580682702799L;
    private static final Map s = new HashMap(13);

    public ValueSetting(String string, String string2, String string3) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
    }

    @Override
    public FileInputStream a(Object[] objectArray) {
        boolean bl;
        File file;
        long l;
        block11: {
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        l = (Long)objectArray[0];
                        l = p ^ l;
                        file = new File(GETFileHelper.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
                        callSite = ZkmStringPool.a("r", (long)5352835267505516721L, (long)l);
                        try {
                            bl = file.exists();
                            if (callSite == false) break block9;
                            if (bl) break block10;
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)5467740744031642888L, (long)l);
                        }
                        file = new File(GETFileHelper.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
                    }
                    bl = file.exists();
                }
                try {
                    if (l <= 0L || callSite == false) break block11;
                    if (bl) break block12;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)5467740744031642888L, (long)l);
                }
                file = new File(GETFileHelper.b, this.b(new Object[0]) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/rD.a>");
            }
            bl = file.exists();
        }
        try {
            if (!bl) {
                this.d(new Object[]{""});
                return null;
            }
        }
        catch (Exception exception) {
            throw ZkmStringPool.a("r", (Object)exception, (long)5467740744031642888L, (long)l);
        }
        try {
            return new FileInputStream(file);
        }
        catch (Exception exception) {
            this.d(new Object[]{""});
            return null;
        }
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.n = string;
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.n);
        return compoundTag;
    }

    public String e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.n = compoundTag.getStringOr("Value", this.n);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x112834F04AB9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.e(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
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

