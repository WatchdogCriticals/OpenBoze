/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MediaSetting
extends OptionBase {
    private HashMap n = new HashMap();
    private static final long o = 83291052453577L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public MediaSetting(String string, String string2) {
        super(string, string2);
    }

    @Override
    public HashMap a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public HashMap b(Object[] objectArray) {
        this.n.clear();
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
        objectArray3[1] = PlayerArgument2.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.word();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        literalArgumentBuilder.then(MediaSetting.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(MediaSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"}).then(MediaSetting.a(objectArray3).then(MediaSetting.a(objectArray4).executes(commandContext -> {
            long l = o ^ 0x1FD3511CA10FL;
            long l2 = l ^ 0x719587ABA852L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l2;
            GameProfile gameProfile = PlayerArgument2.a(objectArray).getProfile();
            this.n.put(gameProfile.name().toLowerCase(Locale.ROOT), StringArgumentType.getString((CommandContext)commandContext, (String)"name"));
            return 1;
        })))));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l2;
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = StringArgumentType.string();
        objectArray6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>";
        literalArgumentBuilder.then(MediaSetting.a(new Object[]{((String)this.a(objectArray5)).toLowerCase(Locale.ROOT)}).then(MediaSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"}).then(MediaSetting.a(objectArray6).executes(commandContext -> {
            this.n.remove(StringArgumentType.getString((CommandContext)commandContext, (String)"player").toLowerCase(Locale.ROOT));
            return 1;
        }))));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(MediaSetting.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(MediaSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rN.g>"}).executes(commandContext -> {
            long l = o ^ 0x12E2E0724580L;
            long l2 = l ^ 0x5A0B8E16891DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Protected Names: " + this.n.size();
            ChatImpl.c(objectArray);
            this.n.forEach((string, string2) -> {
                long l = o ^ 0x34824EC7F975L;
                long l2 = l ^ 0x44E3A0AE337EL;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{string, string2};
                objectArray[2] = " - (highlight)%s(default) - %s";
                objectArray[1] = "Media";
                objectArray[0] = l2;
                ChatImpl.d(objectArray);
            });
            return 1;
        })));
        return true;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        ListTag listTag;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        ListTag listTag2 = listTag = new ListTag();
        this.n.forEach((string, string2) -> {
            String string3 = string + ":" + string2;
            listTag2.add((Object)StringTag.valueOf((String)string3));
        });
        compoundTag.put("Names", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public HashMap c(Object[] objectArray) {
        Optional optional;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-2856595621283700061L, (long)l);
        
        optional = compoundTag.getList("Names");
    
        {
            if (!optional.isPresent()) return this.n;
        }
        ListTag listTag = (ListTag)compoundTag.getList("Names").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            String[] stringArray;
            Object t;
            boolean bl;
            Tag tag;
            block28: {
                HashMap hashMap;
                tag = (Tag)iterator.next();
                
                hashMap = this.n;
            
                {
                    if (hashMap.size() < (int)s) break block28;
                    return this.n;
                }
            }
            
            
            if (!(tag instanceof StringTag)) continue;
        
        
            {
                bl = tag.asString().isPresent();
            }
            
            if (!bl) continue;
            t = tag.asString().get();
        
            String[] stringArray2 = ((String)t).split(":");
            
            stringArray = stringArray2;
        
            {
                if (stringArray.length != 2) continue;
            }
            this.n.put(stringArray2[0], stringArray2[1]);
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x3857ECF612B8L;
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = o ^ 0xC9E671B62D5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7634150360228329868L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                s = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

