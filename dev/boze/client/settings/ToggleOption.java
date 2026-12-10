/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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
public class ToggleOption
extends OptionBase {
    private boolean n;
    private final boolean o;
    private static int[] p;
    private static final long r;
    private static final Map u;

    public ToggleOption(String string, boolean bl, String string2) {
        super(string, string2);
        this.n = bl;
        this.o = bl;
    }

    public ToggleOption(String string, boolean bl, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = bl;
        this.o = bl;
    }

    public ToggleOption(String string, boolean bl, long l, String string2, OptionBase optionBase) {
        long l2 = (l = r ^ l) ^ 0x4019860E36EBL;
        super(string, string2, optionBase, l2);
        this.n = bl;
        this.o = bl;
    }

    public ToggleOption(String string, boolean bl, String string2, long l, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        long l2 = (l = r ^ l) ^ 0x26ACC8B5B74BL;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = bl;
        this.o = bl;
    }

    public Boolean a() {
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean b(Object[] var1_1) {
        block12: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = ToggleOption.r ^ var2_2;
            var4_3 = v0 ^ 128516238676299L;
            var6_4 = v0 ^ 33201230448017L;
            var8_5 = ZkmStringPool.a("r", (long)-481564671386729559L, (long)var2_2);
            
            v1 = new Object[1];
            v1[0] = var6_4;
            v2 = this.i(v1);
            if (var8_5 == false) return v2;
        
            {
                if (!v2) break block12;
                v7 = new Object[2];
                v7[1] = var4_3;
                v7[0] = true;
                ** if (ModeModuleHelper.b((Object[])v7)) goto lbl33
            }
lbl32:
            // 1 sources

            return this.n;
        }
        v2 = this.n = this.o;
        return v2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = r ^ l;
        
        if (Options.x == null) return false;
    
        if (this != ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)2019388080370347151L, (long)l)) return false;
        return true;
    }

    @Override
    public Boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Boolean bl = (Boolean)objectArray[1];
        
        this.n = bl;
        if (this.h != null) {
            this.h.accept(this.n);
        }
    
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = BoolArgumentType.bool();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rr.g>";
        literalArgumentBuilder.then(ToggleOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ToggleOption.a(objectArray3).executes(commandContext -> {
            String string;
            String string2;
            int n;
            long l;
            long l2 = l = r ^ 0x2BD86F3351CAL;
            long l3 = l2 ^ 0x3D36806900CBL;
            long l4 = l2 ^ 0x3A79E23A52D8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-5301381986075446352L, (long)l);
            Object[] objectArray = new Object[2];
            objectArray[1] = (Boolean)commandContext.getArgument("value", Boolean.class);
            objectArray[0] = l3;
            this.a(objectArray);
            CallSite callSite2 = callSite;
            
            n = Options.x.H.a().booleanValue();
            if (callSite2 != false) return n;
        
            {
                if (n == 0) return 1;
                string2 = this.a;
                string = this.a() != false ? "on" : "off";
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l4;
            objectArray2[1] = new Object[0];
            objectArray2[0] = string2 + " is now (highlight)" + string;
            ChatImpl.c(objectArray2);
            return 1;
        })));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        literalArgumentBuilder.then(ToggleOption.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(ToggleOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rr.g>"}).executes(commandContext -> {
            String string;
            String string2;
            int n;
            boolean bl;
            ToggleOption toggleOption;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block10: {
                block11: {
                    long l4 = l3 = r ^ 0x342B91F927AEL;
                    l2 = l4 ^ 0x22C57EA376AFL;
                    l = l4 ^ 0x258A1CF024BCL;
                    callSite = ZkmStringPool.a("r", (long)-4608964898618407468L, (long)l3);
                    
                    toggleOption = this;
                    bl = this.a();
                    if (callSite != false) break block10;
                    if (bl) break block11;
                
                    bl = true;
                    break block10;
                }
                bl = false;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = bl;
            objectArray[0] = l2;
            toggleOption.a(objectArray);
            n = Options.x.H.a().booleanValue();
            if (callSite != false) return n;
        
            {
                if (n == 0) return 1;
                string2 = this.a;
                string = this.a() != false ? "on" : "off";
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = string2 + " is now (highlight)" + string;
            ChatImpl.c(objectArray);
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putBoolean("Value", this.n);
        return compoundTag;
    }

    @Override
    public Boolean c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.n = compoundTag.getBooleanOr("Value", this.n);
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x4B800CC07604L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.c(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x10E354791D58L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a();
    }

    public static void b(int[] nArray) {
        p = nArray;
    }

    public static int[] a() {
        return p;
    }

    static {
        r = 20376783806790L;
        long l = r ^ 0x58A83630644EL;
        u = new HashMap(13);
        ZkmStringPool.a("r", (Object)new int[4], (long)-9178217911983810059L, (long)l);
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

