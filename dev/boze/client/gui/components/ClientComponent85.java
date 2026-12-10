/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundDamageEventPacket
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.animal.golem.IronGolem
 *  net.minecraft.world.entity.animal.wolf.Wolf
 *  net.minecraft.world.entity.monster.EnderMan
 *  net.minecraft.world.entity.monster.zombie.ZombifiedPiglin
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.ModuleState10;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;

public class ClientComponent85
implements MinecraftAccessor {
    private static final Identifier a;
    private static final Int2LongOpenHashMap b;
    private static final long c;
    private static final long d;

    public static boolean a(Object[] objectArray) {
        EnderMan enderMan = (EnderMan)objectArray[0];
        return enderMan.isCreepy();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        AttributeInstance attributeInstance;
        CallSite callSite;
        long l;
        block14: {
            ZombifiedPiglin zombifiedPiglin;
            block12: {
                ZombifiedPiglin zombifiedPiglin2;
                block13: {
                    zombifiedPiglin2 = (ZombifiedPiglin)objectArray[0];
                    l = (Long)objectArray[1];
                    l = c ^ l;
                    callSite = ZkmStringPool.a("r", (long)3531735636830475428L, (long)l);
                    
                    zombifiedPiglin = zombifiedPiglin2;
                    if (callSite == null) break block12;
                
                    if (!zombifiedPiglin.isAggressive()) break block13;
                    return true;
                }
                zombifiedPiglin = zombifiedPiglin2;
            }
            AttributeInstance attributeInstance2 = zombifiedPiglin.getAttribute(Attributes.MOVEMENT_SPEED);
            
            attributeInstance = attributeInstance2;
            if (callSite == null) break block14;
            if (attributeInstance == null) return false;
        
            attributeInstance = attributeInstance2;
        }
        
        bl = attributeInstance.hasModifier(a);
        if (callSite == null) return bl;
    
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        IronGolem ironGolem;
        block19: {
            boolean bl2;
            CallSite callSite;
            long l2;
            block17: {
                block18: {
                    l2 = (Long)objectArray[0];
                    ironGolem = (IronGolem)objectArray[1];
                    l = (l2 = c ^ l2) ^ 0x1920A1ED1821L;
                    callSite = ZkmStringPool.a("r", (long)-7999456969592801957L, (long)l2);
                    
                    bl = ironGolem.isPlayerCreated();
                    if (callSite == null) break block17;
                
                    {
                        if (!bl) break block18;
                        return false;
                    }
                }
                bl = ironGolem.isAggressive();
            }
            
            if (callSite == null) return bl;
        
            {
                if (!bl) break block19;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = ironGolem.getId();
                objectArray2[0] = l;
                bl2 = ClientComponent85.e(objectArray2);
            }
            if (bl2) {
                return true;
            }
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ironGolem.getId();
        objectArray3[0] = l;
        bl = ClientComponent85.e(objectArray3);
        return bl;
    }

    public static boolean d(Object[] objectArray) {
        Wolf wolf = (Wolf)objectArray[0];
        return wolf.isAngry();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean e(Object[] objectArray) {
        long l;
        block9: {
            CallSite callSite;
            long l2;
            block7: {
                long l3;
                block8: {
                    l2 = (Long)objectArray[0];
                    int n = (Integer)objectArray[1];
                    l2 = c ^ l2;
                    l3 = b.get(n);
                    callSite = ZkmStringPool.a("r", (long)9083313884895058857L, (long)l2);
                    
                    long l4 = l3 - 0L;
                    l = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                    if (callSite == null) break block7;
                
                    if (l != false) break block8;
                    return false;
                }
                long l5 = System.currentTimeMillis() - l3 - d;
                l = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
            }
            
            if (callSite == null) return (boolean)l;
            if (l >= 0) break block9;
        
            l = 1;
            return (boolean)l;
        }
        l = 0;
        return (boolean)l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ModuleState10 moduleState10) {
        ClientboundDamageEventPacket clientboundDamageEventPacket;
        Packet packet;
        Packet packet2;
        long l;
        block10: {
            l = c ^ 0x36CCCD1A3EC0L;
            long l2 = l ^ 0x223FDB97040BL;
            CallSite callSite = ZkmStringPool.a("r", (long)-3708043563503212243L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (!ClientComponent80.a(objectArray)) {
                return;
            }
        
            packet2 = moduleState10.c;
            
            packet = packet2;
            if (callSite == null) break block10;
        
            {
                if (!(packet instanceof ClientboundDamageEventPacket)) return;
            }
            packet = packet2;
        }
        if (ZkmStringPool.a("\u00fd", (Object)(clientboundDamageEventPacket = (ClientboundDamageEventPacket)packet), (long)-3706929613600673757L, (long)l) != ClientComponent85.l.player.getId()) return;
        packet2 = ClientComponent85.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)clientboundDamageEventPacket, (long)-3540250460794919916L, (long)l));
        
        if (!(packet2 instanceof IronGolem)) return;
        b.put(packet2.getId(), System.currentTimeMillis());
        return;
    
    }

    @EventHandler
    public static void a(SingletonHolder singletonHolder) {
        b.clear();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 79981250344659L;
        long l = c ^ 0xC8208223712L;
        String string = "attacking";
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1515870046447952750L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Identifier.withDefaultNamespace((String)string);
                b = new Int2LongOpenHashMap();
                b.defaultReturnValue(0L);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

