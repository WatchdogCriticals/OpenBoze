/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl13;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IncomingOutgoingMode;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.TeamS2CPacketPacketHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketListOption
extends OptionBase
implements MinecraftAccessor {
    private final IncomingOutgoingMode n;
    private List o = new ArrayList();
    private List p = new ArrayList();
    private static final long q = 17652193360980L;
    private static final Map t = new HashMap(13);

    public PacketListOption(String string, String string2, IncomingOutgoingMode incomingOutgoingMode) {
        super(string, string2);
        this.n = incomingOutgoingMode;
    }

    public PacketListOption(String string, String string2, IncomingOutgoingMode incomingOutgoingMode, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = incomingOutgoingMode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        PacketListOption packetListOption;
        boolean bl;
        CallSite callSite;
        long l;
        String string;
        long l2;
        block16: {
            block17: {
                l2 = (Long)objectArray[0];
                string = (String)objectArray[1];
                l = (l2 = q ^ l2) ^ 0x275079F67B39L;
                callSite = ZkmStringPool.a("r", (long)-8810216650979131290L, (long)l2);
                
                bl = this.p.size();
                if (callSite != false) break block16;
            
                {
                    if (bl < 65535 != 0) break block17;
                    return false;
                }
            }
            bl = this.p.contains(string);
        }
        
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
            packetListOption = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l;
        if (packetListOption.a(objectArray2) == null) return false;
        this.p.add(string);
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.p.remove(string);
    }

    public void h(Object[] objectArray) {
        this.o.clear();
        this.p.forEach(string -> {
            long l = q ^ 0x27513CECA3B7L;
            long l2 = l ^ 0x4ED50513A780L;
            Object[] objectArray = new Object[2];
            objectArray[1] = string;
            objectArray[0] = l2;
            Class clazz = this.a(objectArray);
            
            if (clazz != null) {
                this.o.add(clazz);
            }
        
        });
    }

    @Override
    public List a(Object[] objectArray) {
        return new ArrayList(this.p);
    }

    @Override
    public Class a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = q ^ l) ^ 0x45DE45588BA1L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return TeamS2CPacketPacketHelper.a(objectArray2);
    }

    @Override
    public List b(Object[] objectArray) {
        return this.o;
    }

    @Override
    public List c(Object[] objectArray) {
        this.o.clear();
        this.p.clear();
        return this.p;
    }

    public List d(Object[] objectArray) {
        return this.p;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l2 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl13.a(new Object[]{this.n});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>";
        literalArgumentBuilder.then(PacketListOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(PacketListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"}).then(PacketListOption.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = q ^ 0x30384B5B8848L;
            long l3 = l2 ^ 0x55770DFA63DBL;
            long l4 = l2 ^ 0x231C68119648L;
            long l5 = l2 ^ 0x6EE1F3E40B12L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "packet";
                objectArray[0] = commandContext;
                String string = ArgumentTypeImpl13.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + string;
                ChatImpl.c(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l5;
                this.h(objectArray3);
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Packet not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = ArgumentTypeImpl13.a(new Object[]{this.n});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>";
        literalArgumentBuilder.then(PacketListOption.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(PacketListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"}).then(PacketListOption.a(objectArray5).executes(commandContext -> {
            long l;
            long l2 = l = q ^ 0x4B9373B67EBDL;
            long l3 = l2 ^ 0x2EDC3517952EL;
            long l4 = l2 ^ 0x58B750FC60BDL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "packet";
                objectArray[0] = commandContext;
                String string = ArgumentTypeImpl13.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + string;
                ChatImpl.c(objectArray2);
                this.i(new Object[]{string});
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Packet not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l2;
        literalArgumentBuilder.then(PacketListOption.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(PacketListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"}).executes(commandContext -> {
            long l;
            long l2 = l = q ^ 0x261B4D08F260L;
            long l3 = l2 ^ 0x353F6E42EC60L;
            long l4 = l2 ^ 0x28D6AE38A285L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Packets: " + this.b(new Object[0]).size();
            ChatImpl.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = this.a(new Object[0]);
            ChatImpl.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l2;
        literalArgumentBuilder.then(PacketListOption.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)}).then(PacketListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"}).executes(commandContext -> {
            long l = q ^ 0x79FCE00BAB4EL;
            long l2 = l ^ 0x6AD8C341B54EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all packets...";
            ChatImpl.c(objectArray);
            this.c(new Object[0]);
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
        this.p.forEach(string -> {
            boolean bl;
            long l = q ^ 0x48C2CE457442L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8290521327105296886L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Packets", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List e(Object[] objectArray) {
        block16: {
            Optional optional;
            CompoundTag compoundTag = (CompoundTag)objectArray[0];
            long l = (Long)objectArray[1];
            l = q ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)21830391090824592L, (long)l);
            
            optional = compoundTag.getList("Packets");
        
            {
                if (!optional.isPresent()) break block16;
            }
            ListTag listTag = (ListTag)compoundTag.getList("Packets").get();
            this.p.clear();
            for (Tag tag : listTag) {
                boolean bl;
                List list;
                
                list = this.p;
            
                {
                    if (list.size() >= 65535) break;
                }
                
                bl = tag instanceof StringTag;
            
                if (!bl) continue;
                tag.asString().ifPresent(this.p::add);
            }
            this.h(new Object[0]);
        }
        return this.p;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x4A23B89E1A36L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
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
        return this.d(new Object[0]);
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

