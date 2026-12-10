/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.StringTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.settings;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl14;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ParticleListOption
extends OptionBase
implements MinecraftAccessor {
    private List n = new ArrayList();
    private List o = new ArrayList();
    private static final long p = 113669244503622L;
    private static final Map s = new HashMap(13);

    public ParticleListOption(String string, String string2) {
        super(string, string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        String string;
        long l2;
        block13: {
            block14: {
                l2 = (Long)objectArray[0];
                string = (String)objectArray[1];
                l = (l2 = p ^ l2) ^ 0x2A53FF68BBA4L;
                callSite = ZkmStringPool.a("r", (long)852642937325433133L, (long)l2);
                
                bl = this.o.size();
                if (callSite == false) break block13;
            
                {
                    if (bl < 65535 != 0) break block14;
                    return false;
                }
            }
            bl = this.o.contains(string.toUpperCase(Locale.ENGLISH));
        }
        
        if (callSite == false) return bl;
    
        {
            if (bl) return false;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = string;
            if (ParticleListOption.a(objectArray2) == null) return false;
        }
        this.o.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.o.remove(string.toUpperCase(Locale.ENGLISH));
    }

    public void h(Object[] objectArray) {
        this.n.clear();
        this.o.forEach(string -> {
            long l = p ^ 0x1320DAC7EC88L;
            long l2 = l ^ 0x1221753D9E5BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = string;
            ParticleType particleType = ParticleListOption.a(objectArray);
            
            if (particleType != null) {
                this.n.add(particleType);
            }
        
        });
    }

    public static ParticleType a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        Iterator iterator = BuiltInRegistries.PARTICLE_TYPE.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)8518416899881520335L, (long)l);
        while (iterator.hasNext()) {
            ParticleType particleType = (ParticleType)iterator.next();
            
            if (BuiltInRegistries.PARTICLE_TYPE.getKey((Object)particleType).getPath().equalsIgnoreCase(string)) {
                return particleType;
            }
        
            if (callSite != false) continue;
        }
        return null;
    }

    @Override
    public List a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
        this.o.clear();
        return this.o;
    }

    @Override
    public List c(Object[] objectArray) {
        return this.o;
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl14.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>";
        literalArgumentBuilder.then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = p ^ 0x841BB1E5481L;
            long l3 = l2 ^ 0x1A62ABF98500L;
            long l4 = l2 ^ 0x6C09CE127093L;
            long l5 = l2 ^ 0x4472457C5BB0L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "particle";
                objectArray[0] = commandContext;
                ParticleType particleType = ArgumentTypeImpl14.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + BuiltInRegistries.PARTICLE_TYPE.getKey((Object)particleType).getPath();
                ChatImpl.c(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.PARTICLE_TYPE.getKey((Object)particleType).getPath();
                objectArray3[0] = l5;
                this.h(objectArray3);
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Particle not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl14.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>";
        literalArgumentBuilder.then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = p ^ 0x120828EDF0FCL;
            long l3 = l2 ^ 0x2B380A217DL;
            long l4 = l2 ^ 0x76405DE1D4EEL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "particle";
                objectArray[0] = commandContext;
                ParticleType particleType = ArgumentTypeImpl14.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + BuiltInRegistries.PARTICLE_TYPE.getKey((Object)particleType).getPath();
                ChatImpl.c(objectArray2);
                this.i(new Object[]{BuiltInRegistries.PARTICLE_TYPE.getKey((Object)particleType).getPath()});
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Particle not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        }))));
        literalArgumentBuilder.then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).executes(commandContext -> {
            long l = p ^ 0x6E183C18B930L;
            long l2 = l ^ 0xA5049149D22L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Particles: " + this.a(new Object[0]).size();
            ChatImpl.c(objectArray);
            this.a(new Object[0]).forEach(particleType -> {
                long l = p ^ 0x1A9F1C229046L;
                long l2 = l ^ 0x7ED7692EB454L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l2;
                objectArray[1] = new Object[0];
                objectArray[0] = " - (highlight)" + BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath();
                ChatImpl.c(objectArray);
            });
            return 1;
        })));
        literalArgumentBuilder.then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).then(ParticleListOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"}).executes(commandContext -> {
            long l = p ^ 0x403FC35D16BDL;
            long l2 = l ^ 0x2477B65132AFL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all particles...";
            ChatImpl.c(objectArray);
            this.b(new Object[0]);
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
        this.o.forEach(string -> {
            boolean bl;
            long l = p ^ 0x33A7935F6EDEL;
            CallSite callSite = ZkmStringPool.a("r", (long)-6017887937213327740L, (long)l);
            
            bl = listTag2.contains((Object)StringTag.valueOf((String)string));
            if (callSite == false) return;
        
            {
                if (bl) return;
            }
            bl = listTag2.add((Object)StringTag.valueOf((String)string));
        });
        compoundTag.put("Particles", (Tag)listTag);
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List d(Object[] objectArray) {
        block16: {
            Optional optional;
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            l = p ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7795912823307676141L, (long)l);
            
            optional = compoundTag.getList("Particles");
        
            {
                if (!optional.isPresent()) break block16;
            }
            ListTag listTag = (ListTag)compoundTag.getList("Particles").get();
            this.o.clear();
            for (Tag tag : listTag) {
                boolean bl;
                List list;
                
                list = this.o;
            
                {
                    if (list.size() >= 65535) break;
                }
                
                bl = tag instanceof StringTag;
            
                if (!bl) continue;
                tag.asString().ifPresent(this.o::add);
            }
            this.h(new Object[0]);
        }
        return this.o;
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x168769B44C59L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.b(new Object[0]);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.c(new Object[0]);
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

