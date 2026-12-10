/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.FriendArgument;
import dev.boze.client.command.arguments.PlayerArgument2;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.state.StringState20;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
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
public class FriendsSetting
extends OptionBase {
    private ArrayList n;
    private static final long o = 87479005477289L;
    private static final Map r = new HashMap(13);
    private static final long s;

    public FriendsSetting(String string, ArrayList arrayList, String string2) {
        super(string, string2);
        this.n = arrayList;
    }

    @Override
    public ArrayList a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public ArrayList b(Object[] objectArray) {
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
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>";
        literalArgumentBuilder.then(FriendsSetting.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(FriendsSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"}).then(FriendsSetting.a(objectArray3).executes(FriendsSetting::lambda$build$0))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = FriendArgument.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>";
        literalArgumentBuilder.then(FriendsSetting.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(FriendsSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"}).then(FriendsSetting.a(objectArray5).executes(FriendsSetting::lambda$build$1))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(FriendsSetting.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(FriendsSetting.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rC.g>"}).executes(commandContext -> {
            long l = o ^ 0x45281956960L;
            long l2 = l ^ 0x48F49162729DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Friends: " + ((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7727884819267812051L, (long)l))).size();
            ChatImpl.c(objectArray);
            ((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-7727884819267812051L, (long)l))).forEach(stringState20 -> {
                long l = o ^ 0x5AEA5D4E5DD0L;
                long l2 = l ^ 0x2EC4CDB440BBL;
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[]{stringState20.a()};
                objectArray[2] = " - (highlight)%s";
                objectArray[1] = "Friends";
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
        this.n.forEach(stringState20 -> {
            boolean bl;
            long l = o ^ 0x4AA8A5797F1L;
            CallSite callSite = ZkmStringPool.a("r", (long)7546281859689983332L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)stringState20.a()));
            if (callSite != false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)stringState20.a()));
        });
        compoundTag.put("Friends", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ArrayList c(Object[] objectArray) {
        Optional optional;
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)8654697991710162374L, (long)l);
        
        optional = compoundTag.getList("Friends");
    
        {
            if (!optional.isPresent()) return this.n;
        }
        ListTag listTag = (ListTag)compoundTag.getList("Friends").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Tag tag;
            block16: {
                ArrayList arrayList;
                tag = (Tag)iterator.next();
                
                arrayList = this.n;
            
                {
                    if (arrayList.size() < (int)s) break block16;
                    return this.n;
                }
            }
            
            bl = tag instanceof StringTag;
        
            if (!bl) continue;
            tag.asString().ifPresent(string -> this.n.add(new StringState20((String)string)));
        }
        return this.n;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x32F9834E679DL;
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$1(CommandContext var0) {
        v0 = var1_1 = FriendsSetting.o ^ 129660802943289L;
        var3_2 = v0 ^ 87000854374231L;
        var5_3 = v0 ^ 1939494655058L;
        var7_4 = ZkmStringPool.a("r", (long)3923116969402168236L, (long)var1_1);
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = "player";
                v1[0] = var0;
                var8_5 = FriendArgument.a(v1);
                if (var7_4 != false) break block9;
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)3816523079596668461L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 62->151)] { 
lbl17:
                    // 1 sources

                    if (ZkmStringPool.a("r", (Object)new Object[]{var8_5}, (long)3903712913175444822L, (long)var1_1) != false) {
                        v3 = new Object[4];
                        v3[3] = new Object[]{var8_5.a()};
                        v3[2] = "Unfriended (highlight)%s";
                        v3[1] = "Friends";
                        v3[0] = var5_3;
                        ChatImpl.d(v3);
                    }
                    ** GOTO lbl33
                }
lbl27:
                // 1 sources

                catch (Exception v4) {
                    throw ZkmStringPool.a("r", (Object)v4, (long)3816523079596668461L, (long)var1_1);
                }
            }
            try {
                if (var7_4 == false) return 1;
lbl33:
                // 2 sources

                v5 = new Object[3];
                v5[2] = new Object[0];
                v5[1] = var3_2;
                v5[0] = "That person is already unfriended.";
                ChatImpl.h(v5);
                return 1;
            }
            catch (Exception v6) {
                throw ZkmStringPool.a("r", (Object)v6, (long)3816523079596668461L, (long)var1_1);
            }
        }
        catch (Exception var8_6) {
            v7 = new Object[3];
            v7[2] = new Object[0];
            v7[1] = var3_2;
            v7[0] = "That person is already unfriended.";
            ChatImpl.h(v7);
        }
        return 1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ int lambda$build$0(CommandContext var0) {
        v0 = var1_1 = FriendsSetting.o ^ 84018359076572L;
        var3_2 = v0 ^ 101400905518562L;
        var5_3 = v0 ^ 130461668894898L;
        var7_4 = v0 ^ 42209400740065L;
        var9_5 = v0 ^ 61867335130039L;
        var11_6 = ZkmStringPool.a("r", (long)8904036398883684713L, (long)var1_1);
        try {
            block9: {
                v1 = new Object[2];
                v1[1] = var0;
                v1[0] = var7_4;
                var12_7 = PlayerArgument2.a(v1).getProfile();
                var13_9 = new StringState20(var12_7.name());
                if (var11_6 == false) break block9;
                {
                    catch (Exception v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)8868214397216700872L, (long)var1_1);
                    }
                    ** try [egrp 2[TRYBLOCK] [6 : 96->195)] { 
lbl21:
                    // 1 sources

                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var13_9;
                    if (ZkmStringPool.a("r", (Object)v3, (long)8761491357637796728L, (long)var1_1) != false) {
                        v4 = new Object[4];
                        v4[3] = new Object[]{var13_9.a()};
                        v4[2] = "Friended (highlight)%s";
                        v4[1] = "Friends";
                        v4[0] = var9_5;
                        ChatImpl.d(v4);
                    }
                    ** GOTO lbl41
                }
lbl35:
                // 1 sources

                catch (Exception v5) {
                    throw ZkmStringPool.a("r", (Object)v5, (long)8868214397216700872L, (long)var1_1);
                }
            }
            try {
                if (var11_6 != false) return 1;
lbl41:
                // 2 sources

                v6 = new Object[3];
                v6[2] = new Object[0];
                v6[1] = var5_3;
                v6[0] = "That person is already friended.";
                ChatImpl.h(v6);
                return 1;
            }
            catch (Exception v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)8868214397216700872L, (long)var1_1);
            }
        }
        catch (Exception var12_8) {
            v8 = new Object[3];
            v8[2] = new Object[0];
            v8[1] = var5_3;
            v8[0] = "Error friending player";
            ChatImpl.h(v8);
        }
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = o ^ 0x7342A5915D91L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4764855001878169610L;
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

