/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.TtfGuiHelper;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class TtfSetting
extends OptionBase {
    private String n;
    private final String o;
    private final GuihudMode p;
    private static final long s = 117894724915940L;
    private static final Map A = new HashMap(13);

    public TtfSetting(String string, String string2, String string3) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
        this.p = GuihudMode.WORLD;
    }

    public TtfSetting(String string, String string2, String string3, GuihudMode guihudMode) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
        this.p = guihudMode;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.n = this.o;
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(String string) {
        block16: {
            GuihudMode guihudMode;
            block17: {
                CallSite callSite;
                long l;
                long l2;
                block15: {
                    block14: {
                        l2 = s ^ 0x52BA215565FBL;
                        l = l2 ^ 0x743EF30F7772L;
                        CallSite callSite2 = ZkmStringPool.a("r", (long)8357352198954502403L, (long)l2);
                        guihudMode = TtfGuiHelper.a(new Object[0]);
                        TtfGuiHelper.a(new Object[]{this.p});
                        callSite = callSite2;
                        
                        if (callSite == false) break block14;
                    
                        {
                            if (!string.equals("vanilla")) break block15;
                        }
                        TtfGuiHelper.c(new Object[0]);
                        this.n = string;
                    }
                    if (callSite != false) break block17;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = ".ttf";
                objectArray[1] = string;
                objectArray[0] = GETFileHelper.a;
                File file = FileHelper3.a(objectArray);
                
                if (callSite == false) break block16;
            
                {
                    if (file == null || !file.exists()) break block17;
                }
                this.n = string;
                TtfGuiHelper.b(new Object[]{this.n});
            }
            TtfGuiHelper.a(new Object[]{guihudMode});
        }
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.n);
        return compoundTag;
    }

    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x24C0F735E9E5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x382409F1E311L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.c(objectArray2);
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

