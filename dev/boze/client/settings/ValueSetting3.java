/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.settings.OptionBase;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ValueSetting3
extends OptionBase {
    private String n = "";
    private final String o;
    private static final long p = 71306465762839L;
    private static final Map s = new HashMap(13);

    public ValueSetting3(String string, String string2) {
        super(string, string2);
        this.o = "";
    }

    public ValueSetting3(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.o = "";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ClientComponent103 a(Object[] objectArray) {
        ClientComponent103 clientComponent103;
        ClientComponent103 clientComponent1032;
        long l = (Long)objectArray[0];
        l = p ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-2504359587705317149L, (long)l);
        
        if (this.n.isEmpty()) {
            return null;
        }
    
        Iterator iterator = ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2412682176592171444L, (long)l))).a.iterator();
        while (true) {
            if (!iterator.hasNext()) return null;
            clientComponent1032 = (ClientComponent103)iterator.next();
            
            clientComponent103 = clientComponent1032;
            if (callSite != false) return clientComponent103;
            continue;
        
            {
                if (!clientComponent103.a.equals(this.n)) continue;
            }
            break;
        }
        clientComponent103 = clientComponent1032;
        return clientComponent103;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        ValueSetting3 valueSetting3;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                long l2 = (l = p ^ l) ^ 0x39C9197229BDL;
                CallSite callSite = ZkmStringPool.a("r", (long)2923171894690845289L, (long)l);
                
                valueSetting3 = this;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    if (valueSetting3.a(objectArray2) != null) break block6;
                }
                this.n = "";
            }
            valueSetting3 = this;
        }
        return valueSetting3.n;
    }

    @Override
    public String c(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String d(Object[] objectArray) {
        ValueSetting3 valueSetting3;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                int n = (Integer)objectArray[1];
                String string = (String)objectArray[2];
                long l2 = (l << 16 | (long)n << 48 >>> 48) ^ p;
                long l3 = l2 ^ 0x175D06CEB54L;
                this.n = string;
                CallSite callSite = ZkmStringPool.a("r", (long)-1551479192318979968L, (long)l2);
                
                valueSetting3 = this;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (valueSetting3.a(objectArray2) != null) break block6;
                }
                this.n = "";
            }
            valueSetting3 = this;
        }
        return valueSetting3.n;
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
        long l2 = l ^ 0x3851BF1E4D1CL;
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
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x37BDE5D5923BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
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

