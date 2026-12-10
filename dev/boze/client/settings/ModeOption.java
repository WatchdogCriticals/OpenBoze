/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl9;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.ModeModuleHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeOption
extends OptionBase {
    public Enum n;
    private final Enum o;
    private static final long q = 42386548574487L;
    private static final Map t;

    public ModeOption(String string, Enum enum_, String string2) {
        super(string, string2);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(String string, Enum enum_, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(String string, Enum enum_, String string2, long l, OptionBase optionBase) {
        long l2 = (l = q ^ l) ^ 0x4E93ED95085L;
        super(string, string2, optionBase, l2);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(long l, String string, Enum enum_, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        long l2 = (l = q ^ l) ^ 0x42C6753BEE43L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = enum_;
        this.o = enum_;
    }

    public Enum a() {
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Enum b(Object[] objectArray) {
        ModeOption modeOption;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                long l2 = l = q ^ l;
                long l3 = l2 ^ 0x8F680C9C6CEL;
                long l4 = l2 ^ 0x155B92B7ACDEL;
                CallSite callSite = ZkmStringPool.a("r", (long)-7226020387356630720L, (long)l);
                
                modeOption = this;
                if (callSite == false) break block5;
            
                {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l3;
                    if (!modeOption.i(objectArray2)) break block6;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = this.o;
                return this.a(objectArray3);
            }
            modeOption = this;
        }
        modeOption.n = this.o;
        return modeOption.n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Enum a(Object[] objectArray) {
        long l;
        Enum enum_;
        block10: {
            enum_ = (Enum)objectArray[0];
            l = (Long)objectArray[1];
            long l2 = l = q ^ l;
            long l3 = l2 ^ 0x3B21F155A307L;
            long l4 = l2 ^ 0x734698EE2D6BL;
            
            if (enum_ == null) {
                return this.n;
            }
        
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l3;
            if (!this.i(objectArray2)) break block10;
        
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = true;
            objectArray3[1] = enum_;
            objectArray3[0] = l4;
            if (ModeModuleHelper.a(objectArray3)) break block10;
            return this.n;
        }
        
        this.n = enum_;
        if (this.h == null) return this.n;
        this.h.accept(this.n);
        return this.n;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = q ^ l;
        
        if (Options.x == null) return false;
    
        if (this != ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-7713168261679136379L, (long)l)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = q ^ l;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)345047255281221908L, (long)l);
        do {
            block9: {
                if (n >= ((Enum[])this.n.getClass().getEnumConstants()).length) return -1;
                Enum enum_ = ((Enum[])this.n.getClass().getEnumConstants())[n];
                
                if (callSite != false) continue;
            
                {
                    boolean bl = enum_.name().equalsIgnoreCase(string);
                    if (!bl) break block9;
                    return n;
                }
            }
            ++n;
        } while (callSite == false);
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string) {
        Enum enum_;
        long l;
        long l2 = l = q ^ 0x3E9CFA813A02L;
        long l3 = l2 ^ 0x2D6E2E404462L;
        long l4 = l2 ^ 0x77FDB518C097L;
        Object[] objectArray = new Object[2];
        objectArray[1] = string;
        objectArray[0] = l3;
        Enum enum_2 = this.c(objectArray);
        CallSite callSite = ZkmStringPool.a("r", (long)-580570623683605239L, (long)l);
        
        enum_ = enum_2;
        if (callSite == false) return;
    
        {
            if (enum_ == null) return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = enum_2;
        enum_ = this.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Enum c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = q ^ l;
        Enum[] enumArray = (Enum[])this.n.getClass().getEnumConstants();
        CallSite callSite = ZkmStringPool.a("r", (long)8683396967312047452L, (long)l);
        int n = enumArray.length;
        int n2 = 0;
        while (n2 < n) {
            block6: {
                block7: {
                    Enum enum_ = enumArray[n2];
                    
                    if (callSite != false) break block6;
                
                    if (!enum_.name().equalsIgnoreCase(string)) break block7;
                    return enum_;
                }
                ++n2;
            }
            if (callSite == false) continue;
        }
        return null;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = new ArgumentTypeImpl9(this);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ry.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = new ArgumentTypeImpl9(this);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ry.g>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = new ArgumentTypeImpl9(this);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ry.g>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)ModeOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ModeOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ry.g>"}).then(ModeOption.a(objectArray3).then(ModeOption.a(objectArray4).executes(commandContext -> {
            long l;
            block7: {
                Enum enum_;
                Enum enum_2;
                long l2;
                block8: {
                    long l3;
                    long l4 = l3 = q ^ 0x4833CC25119L;
                    l2 = l4 ^ 0x4DE2735BAB8CL;
                    l = l4 ^ 0x19AE84187CCCL;
                    enum_2 = (Enum)commandContext.getArgument("mode1", Enum.class);
                    CallSite callSite = ZkmStringPool.a("r", (long)-6994179882850821326L, (long)l3);
                    Enum enum_3 = (Enum)commandContext.getArgument("mode2", Enum.class);
                    
                    enum_ = this.n;
                    if (callSite != false) break block7;
                
                    {
                        if (enum_ != enum_2) break block8;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = enum_3;
                    this.a(objectArray);
                    break block7;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = enum_2;
                enum_ = this.a(objectArray);
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[0];
            objectArray[2] = "Switched " + this.a + " to (highlight)" + this.n.name().toLowerCase(Locale.ROOT);
            objectArray[1] = "Set";
            objectArray[0] = l;
            ChatImpl.d(objectArray);
            return 1;
        }))))).then(ModeOption.a(objectArray5).executes(commandContext -> {
            long l = q ^ 0x56C49235B57CL;
            long l2 = l ^ 0x1FA5DDAC4FE9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = (Enum)commandContext.getArgument("value", Enum.class);
            this.a(objectArray);
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.n.name());
        return compoundTag;
    }

    public Enum d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x19E2F1E2B2CFL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3225FDA57E0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a();
    }

    static {
        long l = q ^ 0x17B883CA1AB3L;
        t = new HashMap(13);
        ZkmStringPool.a("r", (Object)new String[5], (long)-2911636698069776875L, (long)l);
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

