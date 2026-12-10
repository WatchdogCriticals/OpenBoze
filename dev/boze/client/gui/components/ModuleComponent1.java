/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode3;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.CollectionHolder;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ModuleComponent1
implements MinecraftAccessor {
    private static final long bb = 12865085177496L;

    public abstract NCPGrimMode3 a(Object[] var1);

    /*
     * WARNING - void declaration
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x18EB76AD4B1FL;
        CallSite callSite = ZkmStringPool.a("r", (long)6618898224683965413L, (long)l);
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        bl = this.a(objectArray2) == NCPGrimMode3.Ghost;
    
        
        if (ZkmStringPool.a("r", (long)6512814694936904170L, (long)l) != false) {
            void var6_5;
            ZkmStringPool.a("r", (int)(++var6_5), (long)6503008715040550175L, (long)l);
        }
    
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x13C804ED675BL;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        CallSite callSite = ZkmStringPool.a("r", (long)8282735440415519436L, (long)l);
        Field[] fieldArray = this.getClass().getDeclaredFields();
        int n = fieldArray.length;
        int n2 = 0;
        while (true) {
            block18: {
                if (n2 >= n) {
                    return arrayList;
                }
                Field field = fieldArray[n2];
                try {
                    Object object;
                    boolean bl;
                    Object object2;
                    block17: {
                        try {
                            if (!OptionBase.class.isAssignableFrom(field.getType())) break block17;
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)8346498008723976506L, (long)l);
                        }
                        field.setAccessible(true);
                        object2 = (OptionBase)field.get(this);
                        try {
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = true;
                            objectArray2[0] = this;
                            ((OptionBase)object2).g(objectArray2);
                            arrayList.add(object2);
                            break block18;
                        }
                        catch (Exception exception) {
                            try {
                                throw ZkmStringPool.a("r", (Object)exception, (long)8346498008723976506L, (long)l);
                            }
                            catch (Exception exception2) {
                                throw ZkmStringPool.a("r", (Object)exception2, (long)8346498008723976506L, (long)l);
                            }
                        }
                    }
                    try {
                        bl = ClientAccessor2.class.isAssignableFrom(field.getType());
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)8346498008723976506L, (long)l);
                    }
                    try {
                        if (!bl) break block18;
                        field.setAccessible(true);
                        object = field.get(this);
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)8346498008723976506L, (long)l);
                    }
                    object2 = (ClientAccessor2)object;
                    for (OptionBase optionBase : object2.a(new Object[0])) {
                        try {
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = true;
                            objectArray3[0] = this;
                            optionBase.g(objectArray3);
                            arrayList.add(optionBase);
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)8346498008723976506L, (long)l);
                        }
                    }
                }
                catch (Exception exception) {
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l2;
                    objectArray4[0] = exception;
                    CollectionHolder.a(objectArray4);
                    Bootstrap.a.error("Unable to register a setting for a module, this can lead to instability and crashes");
                }
            }
            ++n2;
        }
    }

    static {
        long l = bb ^ 0x50034F4BE914L;
        if (ZkmStringPool.a("r", (long)1248944711503228111L, (long)l) == false) {
            ZkmStringPool.a("r", (int)1, (long)1428326316511700210L, (long)l);
        }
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

