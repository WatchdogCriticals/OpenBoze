/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ConfigArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MigratedConfigSetting
extends OptionBase {
    private static final long n = 4593426835177L;
    private static final Map q = new HashMap(13);

    public MigratedConfigSetting(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
    }

    @Override
    public String b(Object[] objectArray) {
        return "";
    }

    @Override
    public String c(Object[] objectArray) {
        return "";
    }

    private void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x47720710564AL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - Legacy";
        objectArray2[0] = l2;
        ChatImpl.d(objectArray2);
    }

    private void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = n ^ l) ^ 0x120CF22F55CAL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - Legacy";
        objectArray2[0] = l2;
        ChatImpl.i(objectArray2);
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        literalArgumentBuilder.then(MigratedConfigSetting.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(MigratedConfigSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"}).executes(commandContext -> {
            long l = n ^ 0x74A8E11A9D60L;
            long l2 = l ^ 0x87BBDFB2FE8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4653046839012194923L, (long)l);
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = "Legacy Configs: " + MainProfileTaskHelper.a.size();
            this.h(objectArray);
            CallSite callSite2 = callSite;
            for (String string : MainProfileTaskHelper.a) {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = " - (highlight)" + string;
                this.h(objectArray2);
                if (callSite2 != false) continue;
            }
            return 1;
        })));
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = ConfigArgument.a(new Object[0]);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>";
        literalArgumentBuilder.then(MigratedConfigSetting.a(new Object[]{((String)this.a(objectArray3)).toLowerCase(Locale.ROOT)}).then(MigratedConfigSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"}).then(MigratedConfigSetting.a(objectArray4).executes(commandContext -> {
            String string;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            block5: {
                int n;
                long l6 = l5 = n ^ 0xD2974594FBFL;
                l4 = l6 ^ 0x54ECD4BC8ADL;
                long l7 = l6 ^ 0x420DF469A946L;
                l3 = l6 ^ 0x389001FC3C3L;
                l2 = l6 ^ 0x92F1EA276BCL;
                l = l6 ^ 0x71FA28B8FD37L;
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string = ConfigArgument.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)8050049643169294954L, (long)l5);
                
                n = MainProfileTaskHelper.a.contains(string);
                if (callSite != false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l7;
                objectArray2[0] = "Config (highlight)" + string + "(default) doesn't exist";
                this.i(objectArray2);
                return 1;
            }
            String string2 = "v2.main." + string;
            String string3 = "v2.visuals." + string;
            String string4 = "v2.binds." + string;
            String string5 = "v2.client." + string;
            Configs.x.y.d(new Object[]{string2});
            Configs.x.z.d(new Object[]{string3});
            Configs.x.A.d(new Object[]{string4});
            Configs.x.B.d(new Object[]{string5});
            Object[] objectArray = new Object[3];
            objectArray[2] = ConfigProfileMode.PROFILE;
            objectArray[1] = string;
            objectArray[0] = l3;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = true;
            objectArray3[1] = l2;
            objectArray3[0] = GETFileHelper.a(objectArray);
            ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)7801157450402724133L, (long)l5), (Object)objectArray3, (long)7831431278885914805L, (long)l5);
            Object[] objectArray4 = new Object[6];
            objectArray4[5] = string5;
            objectArray4[4] = string4;
            objectArray4[3] = l4;
            objectArray4[2] = string3;
            objectArray4[1] = string2;
            objectArray4[0] = false;
            MainProfileTaskHelper.f(objectArray4);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = "Migrated config " + string;
            this.h(objectArray5);
            return 1;
        }))));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l2;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = ConfigArgument.a(new Object[0]);
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>";
        literalArgumentBuilder.then(MigratedConfigSetting.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)}).then(MigratedConfigSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rK.g>"}).then(MigratedConfigSetting.a(objectArray6).executes(commandContext -> {
            String string;
            long l;
            long l2;
            block5: {
                int n;
                long l3;
                long l4 = l3 = n ^ 0x7A05014A15FDL;
                l2 = l4 ^ 0x8C132B9CDF7L;
                long l5 = l4 ^ 0x3521817AF304L;
                l = l4 ^ 0x6D65DABA775L;
                Object[] objectArray = new Object[2];
                objectArray[1] = "config";
                objectArray[0] = commandContext;
                string = ConfigArgument.a(objectArray);
                CallSite callSite = ZkmStringPool.a("r", (long)3888280294424244264L, (long)l3);
                
                n = MainProfileTaskHelper.a.contains(string);
                if (callSite != false) return n;
            
                {
                    if (n != 0) break block5;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l5;
                objectArray2[0] = "Config (highlight)" + string + "(default) doesn't exist";
                this.i(objectArray2);
                return 1;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = ConfigProfileMode.PROFILE;
            objectArray[1] = string;
            objectArray[0] = l2;
            GETFileHelper.g(objectArray);
            MainProfileTaskHelper.a.remove(string);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = "Deleted config (highlight)" + string;
            this.h(objectArray3);
            return 1;
        }))));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return compoundTag;
    }

    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        return "";
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return this.d(new Object[]{compoundTag});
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

