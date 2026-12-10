/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor14;
import dev.boze.client.utils.access.ClientAccessor6;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class OptionBase
implements ClientAccessor6,
ClientAccessor14 {
    public final String a;
    public final String b;
    public boolean c = false;
    private boolean d;
    public ValueSetting7 e = null;
    private BooleanSupplier f = () -> true;
    public OptionBase g;
    public Consumer h = null;
    private final ArrayList i = new ArrayList();
    private boolean j = false;
    private boolean k = false;
    private ModuleComponent1 l = null;
    private static final long v = 85046122845375L;
    private static final Map y;

    public OptionBase(String string, String string2) {
        this.a = string;
        this.b = string2;
        this.g = null;
    }

    public OptionBase(String string, String string2, BooleanSupplier booleanSupplier) {
        this.a = string;
        this.b = string2;
        this.f = booleanSupplier;
        this.g = null;
    }

    public OptionBase(String string, String string2, OptionBase optionBase, long l) {
        this.a = string;
        this.b = string2;
        this.g = optionBase;
        if (optionBase != null) {
            optionBase.a(new Object[]{this});
        }
    }

    public OptionBase(String string, String string2, long l, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        this.a = string;
        this.b = string2;
        this.f = booleanSupplier;
        this.g = optionBase;
        if (optionBase != null) {
            optionBase.a(new Object[]{this});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = v ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-3615612522874009585L, (long)l);
        
        bl = this.i.isEmpty();
        if (callSite != false) return bl;
    
        {
            if (!bl) return true;
            if (!this.j) return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        long l;
        block10: {
            OptionBase optionBase;
            l = (Long)objectArray[0];
            l = v ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)3948410781780669206L, (long)l);
            
            optionBase = this;
        
            if (!optionBase.j) break block10;
            return true;
        }
        for (OptionBase optionBase : this.i) {
            
            boolean bl;
            
            bl = optionBase.e(new Object[0]);
        
            if (!bl) continue;
            return true;
        
        }
        return false;
    }

    public void a(Object[] objectArray) {
        OptionBase optionBase = (OptionBase)objectArray[0];
        this.i.add(optionBase);
    }

    public void b(Object[] objectArray) {
        this.j = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] objectArray) {
        Object object;
        OptionBase optionBase;
        block12: {
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        long l2 = (l = v ^ l) ^ 0x4D5957F114BFL;
                        callSite = ZkmStringPool.a("r", (long)-5298022611773000796L, (long)l);
                        
                        optionBase = this.g;
                        if (callSite != false) break block10;
                    
                        {
                            if (optionBase == null) break block11;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        return this.g.a(objectArray2) + "." + this.a;
                    }
                    optionBase = this;
                }
                
                if (callSite != false) break block12;
            
                {
                    if (!optionBase.k) break block13;
                }
                object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rn.a>" + this.a;
                return object;
            }
            optionBase = this;
        }
        object = optionBase.a;
        return object;
    }

    public boolean c(Object[] objectArray) {
        return this.d;
    }

    public void c(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.d = bl;
    }

    public void d(Object[] objectArray) {
        BooleanSupplier booleanSupplier = (BooleanSupplier)objectArray[0];
        this.f = booleanSupplier;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        ModuleComponent1 moduleComponent1;
        CallSite callSite;
        long l;
        long l2;
        block48: {
            block47: {
                boolean bl;
                block46: {
                    OptionBase optionBase;
                    block44: {
                        block45: {
                            OptionBase optionBase2;
                            long l3;
                            block42: {
                                block43: {
                                    l2 = (Long)objectArray[0];
                                    long l4 = l2 = v ^ l2;
                                    l = l4 ^ 0x6AA327A3F016L;
                                    l3 = l4 ^ 0x4D5957F114BFL;
                                    callSite = ZkmStringPool.a("r", (long)6201045559402861523L, (long)l2);
                                    
                                    optionBase2 = this.g;
                                    if (callSite != false) break block42;
                                
                                    {
                                        if (optionBase2 == null) break block43;
                                        if (!this.g.c(new Object[0])) return false;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l3;
                                    if (!this.g.d(objectArray2)) return false;
                                }
                                optionBase2 = this;
                            }
                            
                            optionBase = optionBase2.e;
                            if (callSite != false) break block44;
                        
                            {
                                if (optionBase == null) break block45;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l3;
                                if (!this.e.d(objectArray3)) return false;
                            }
                        }
                        optionBase = this;
                    }
                    bl = optionBase.f.getAsBoolean();
                    
                    if (callSite != false) break block46;
                
                    {
                        if (!bl) return false;
                        bl = this.k;
                    }
                }
                
                if (!bl) break block47;
            
                {
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l;
                    if (!this.l.a(objectArray4)) return false;
                    return true;
                }
            }
            
            moduleComponent1 = this.l;
            if (callSite != false) break block48;
        
            {
                if (moduleComponent1 == null) return true;
            }
            moduleComponent1 = this.l;
        }
        
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        boolean bl = moduleComponent1.a(objectArray5);
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    
    }

    public boolean e(Object[] objectArray) {
        return this.f.getAsBoolean();
    }

    public void e(Object[] objectArray) {
        this.f = () -> false;
    }

    public boolean f(Object[] objectArray) {
        return this.k;
    }

    public final void f(Object[] objectArray) {
        Consumer consumer = (Consumer)objectArray[0];
        this.h = consumer;
    }

    public abstract Object a(Object[] var1);

    public abstract Object b(Object[] var1);

    public abstract CompoundTag a(Object[] var1);

    public abstract Object c(Object[] var1);

    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        return false;
    }

    public static RequiredArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        ArgumentType argumentType = (ArgumentType)objectArray[1];
        return RequiredArgumentBuilder.argument((String)string, (ArgumentType)argumentType);
    }

    public static LiteralArgumentBuilder a(Object[] objectArray) {
        String string = (String)objectArray[0];
        return LiteralArgumentBuilder.literal((String)string);
    }

    public void g(Object[] objectArray) {
        ModuleComponent1 moduleComponent1 = (ModuleComponent1)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        this.l = moduleComponent1;
        this.k = bl;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x79DE10368D2FL;
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putBoolean("Expanded", this.d);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.a(objectArray2);
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = v ^ 0xB598C54D386L;
        long l2 = l ^ 0x1EF54D5C27F7L;
        this.d = compoundTag.getBooleanOr("Expanded", this.d);
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = compoundTag;
        return this.c(objectArray);
    }

    @Override
    public JsonObject b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("DescriptionSeen", Boolean.valueOf(this.c));
        return jsonObject;
    }

    public OptionBase a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        
        if (jsonObject.has("DescriptionSeen")) {
            this.c = jsonObject.get("DescriptionSeen").getAsBoolean();
        }
    
        return this;
    }

    static {
        long l = v ^ 0x71104597CEE6L;
        y = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-2409337661653447723L, (long)l);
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

