/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.Holder
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket
 *  net.minecraft.network.protocol.game.ClientboundOpenScreenPacket
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.network.protocol.game.ServerboundInteractPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.npc.villager.AbstractVillager
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.entity.npc.villager.VillagerProfession
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.SpawnEggItem
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent11;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent99;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.VectorHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord2;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent109
implements MinecraftAccessor {
    private static final Map a;
    private static final Map b;
    private static final LongState16 c;
    private static volatile UUID d;
    private static volatile int e;
    private static volatile int f;
    private static volatile long g;
    private static boolean h;
    private static volatile int i;
    private static AbstractVillager j;
    private static long k;
    private static long m;
    private static volatile long n;
    private static volatile long o;
    private static final long p;
    private static final Map s;

    public static DataRecord2 a(Object[] objectArray) {
        UUID uUID = (UUID)objectArray[0];
        return (DataRecord2)a.get(uUID);
    }

    public static void a(Object[] objectArray) {
        a.clear();
        b.clear();
        d = null;
        j = null;
        ClientComponent109.b(new Object[0]);
    }

    private static void b(Object[] objectArray) {
        e = -1;
        f = -1;
        i = -1;
        n = 0L;
        o = 0L;
        k = 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        CallSite callSite;
        AbstractVillager abstractVillager;
        long l;
        block14: {
            block15: {
                l = (Long)objectArray[0];
                abstractVillager = (AbstractVillager)objectArray[1];
                l = p ^ l;
                callSite = ZkmStringPool.a("r", (long)979019504236390449L, (long)l);
                
                bl2 = abstractVillager.isBaby();
                if (callSite == null) break block14;
            
                {
                    if (!bl2) break block15;
                    return false;
                }
            }
            bl2 = abstractVillager instanceof Villager;
        }
        
        if (callSite == null) return bl2;
        if (!bl2) return true;
    
        Villager villager = (Villager)abstractVillager;
        Holder holder = villager.getVillagerData().profession();
        
        bl = holder.is(VillagerProfession.NONE);
    
        {
            if (bl) return false;
        }
        
        if (holder.is(VillagerProfession.NITWIT)) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        int n;
        AbstractVillager abstractVillager;
        CallSite callSite;
        DataRecord2 dataRecord2;
        long l;
        block13: {
            l = (Long)objectArray[0];
            AbstractVillager abstractVillager2 = (AbstractVillager)objectArray[1];
            l = p ^ l;
            dataRecord2 = (DataRecord2)a.get(abstractVillager2.getUUID());
            callSite = ZkmStringPool.a("r", (long)7082831358125410284L, (long)l);
            
            if (dataRecord2 == null) {
                return true;
            }
        
            
            abstractVillager = abstractVillager2;
            if (callSite == null) break block13;
        
            {
                if (!(abstractVillager instanceof Villager)) return 0 != 0;
            }
            abstractVillager = abstractVillager2;
        }
        Villager villager = (Villager)abstractVillager;
        
        n = villager.getVillagerData().level();
        if (callSite == null) return n != 0;
    
        {
            if (n == dataRecord2.bK()) return 0 != 0;
        }
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        block30: {
            block29: {
                block27: {
                    block28: {
                        block26: {
                            var1_1 = (Long)var0[0];
                            var1_1 = ClientComponent109.p ^ var1_1;
                            var3_2 = ZkmStringPool.a("r", (long)-2308306542740915632L, (long)var1_1);
                            
                            if (ClientComponent109.e == -1) return;
                        
                            {
                                if (ClientComponent109.l.player != null) break block26;
                                return;
                            }
                        }
                        var4_3 = System.currentTimeMillis();
                        
                        cfr_temp_0 = ClientComponent109.n - 0L;
                        v2 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                        v3 = var3_2;
                        if (var1_1 > 0L) {
                            if (v3 == null) break block27;
                        }
                        ** GOTO lbl62
                    
                        {
                            if (v2 == false) ** GOTO lbl54
                            cfr_temp_1 = var4_3 - ClientComponent109.n - ClientComponent109.o;
                            v2 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
                            if (var1_1 <= 0L || var3_2 == null) break block28;
                        }
                        if (v2 < 0) return;
                        v2 = ClientComponent109.f;
                    }
                    
                    if (var1_1 >= 0L) {
                        if (v2 != -1) {
                            ClientComponent109.l.player.connection.send((Packet)new ServerboundContainerClosePacket(ClientComponent109.f));
                        }
                    }
                    ** GOTO lbl51
                
                    
                    ClientComponent109.c.a(new Object[0]);
                    v2 = 0;
lbl51:
                    // 2 sources

                    if (var1_1 <= 0L) break block27;
                    ClientComponent109.b(new Object[v2]);
                    if (var3_2 != null) return;
lbl54:
                    // 2 sources

                    v2 = (cfr_temp_2 = var4_3 - ClientComponent109.g - 0L) == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
                
                }
                
                if (var1_1 <= 0L) break block29;
                v3 = var3_2;
lbl62:
                // 2 sources

                if (v3 == null) break block29;
                if (v2 <= 0) return;
            
                v2 = ClientComponent109.f;
            }
            
            if (var1_1 <= 0L) break block30;
            if (v2 != -1) {
                ClientComponent109.l.player.connection.send((Packet)new ServerboundContainerClosePacket(ClientComponent109.f));
            }
        
            v2 = 0;
        }
        ClientComponent109.b(new Object[v2]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static long a(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        block5: {
            n3 = (Integer)objectArray[0];
            n2 = (Integer)objectArray[1];
            long l = (Long)objectArray[2];
            l = p ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)7614319590053579788L, (long)l);
            
            n = n2;
            if (callSite == null) return (long)n + (long)(Math.random() * (double)(n2 - n3 + 1));
        
            if (n > n3) break block5;
            return Math.max(n3, 0);
        }
        n = n3;
        return (long)n + (long)(Math.random() * (double)(n2 - n3 + 1));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(Object[] var0) {
        block55: {
            block56: {
                block53: {
                    block54: {
                        block51: {
                            block52: {
                                block49: {
                                    block50: {
                                        block47: {
                                            block48: {
                                                block45: {
                                                    block46: {
                                                        block44: {
                                                            var1_1 = (Long)var0[0];
                                                            v0 = var1_1 = ClientComponent109.p ^ var1_1;
                                                            var3_2 = v0 ^ 56361618054022L;
                                                            var5_3 = v0 ^ 23366935217125L;
                                                            var7_4 = v0 ^ 133229856612629L;
                                                            var9_5 = ZkmStringPool.a("r", (long)-5482716312998783410L, (long)var1_1);
                                                            
                                                            v1 = ClientComponent109.l;
                                                            if (var9_5 == null) break block44;
                                                        
                                                            {
                                                                if (v1.player == null) return false;
                                                            }
                                                            v1 = ClientComponent109.l;
                                                        }
                                                        
                                                        if (var9_5 == null) break block45;
                                                    
                                                        {
                                                            if (v1.level != null) break block46;
                                                            return false;
                                                        }
                                                    }
                                                    v1 = ClientComponent109.l;
                                                }
                                                
                                                if (var9_5 == null) break block47;
                                            
                                                {
                                                    if (v1.gui.screen() == null) break block48;
                                                    return false;
                                                }
                                            }
                                            v1 = ClientComponent109.l;
                                        }
                                        
                                        v8 /* !! */  = v1.player.isSpectator();
                                        if (var9_5 == null) break block49;
                                    
                                        {
                                            if (v8 /* !! */  == 0) break block50;
                                            return false;
                                        }
                                    }
                                    v8 /* !! */  = ClientComponent109.l.player.isShiftKeyDown();
                                }
                                
                                if (var9_5 == null) break block51;
                            
                                {
                                    if (v8 /* !! */  == 0) break block52;
                                    return false;
                                }
                            }
                            v13 = new Object[2];
                            v13[1] = var3_2;
                            v13[0] = false;
                            v8 /* !! */  = (int)ZkmStringPool.a("r", (Object)v13, (long)-5753397104607810141L, (long)var1_1);
                        }
                        
                        if (var9_5 == null) break block53;
                    
                        {
                            if (v8 /* !! */  == 0) break block54;
                            return false;
                        }
                    }
                    v8 /* !! */  = ClientComponent109.e;
                }
                
                if (var9_5 == null) break block55;
            
                {
                    if (v8 /* !! */  == -1) break block56;
                    return false;
                }
            }
            v18 = new Object[2];
            v18[1] = ClientComponent109.l.player.getMainHandItem();
            v18[0] = var5_3;
            v8 /* !! */  = (int)ClientComponent109.d(v18);
        }
        
        if (var9_5 == null) return (boolean)v8 /* !! */ ;
    
        {
            if (v8 /* !! */  == 0) return (boolean)0;
            v22 = new Object[2];
            v22[1] = ClientComponent109.l.player.getOffhandItem();
            v22[0] = var5_3;
            ** if (ClientComponent109.d((Object[])v22)) goto lbl127
        }
lbl126:
        // 1 sources

        return (boolean)0;
lbl127:
        // 1 sources

        v23 = new Object[2];
        v23[1] = 500.0;
        v23[0] = var7_4;
        return ClientComponent109.c.a(v23);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        Item item;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            ItemStack itemStack = (ItemStack)objectArray[1];
            l = p ^ l;
            callSite = ZkmStringPool.a("r", (long)-1793821753836338500L, (long)l);
            
            item = itemStack.getItem();
            if (callSite == null) break block7;
        
            {
                if (item == Items.NAME_TAG) return false;
            }
            item = itemStack.getItem();
        }
        
        boolean bl = item instanceof SpawnEggItem;
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    
    }

    public static void d(Object[] objectArray) {
        AbstractVillager abstractVillager;
        AbstractVillager abstractVillager2;
        long l;
        long l2;
        boolean bl;
        ClientComponent5 clientComponent5;
        block10: {
            block11: {
                boolean bl2;
                CallSite callSite;
                long l3;
                block8: {
                    long l4;
                    block9: {
                        clientComponent5 = (ClientComponent5)objectArray[0];
                        NCPGrimMode4 nCPGrimMode4 = (NCPGrimMode4)((Object)objectArray[1]);
                        bl = (Boolean)objectArray[2];
                        l2 = (Long)objectArray[3];
                        long l5 = l2 = p ^ l2;
                        long l6 = l5 ^ 0x185BF5957DCBL;
                        l3 = l5 ^ 0x459DF3CBCB8BL;
                        l4 = l5 ^ 0x2EEDDB749C1AL;
                        l = l5 ^ 0xEB5611BDCD7L;
                        callSite = ZkmStringPool.a("r", (long)-512236958922269373L, (long)l2);
                        
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = bl;
                        objectArray2[1] = l6;
                        objectArray2[0] = nCPGrimMode4;
                        bl2 = clientComponent5.b(objectArray2);
                        if (callSite == null) break block8;
                        if (!bl2) break block9;
                    
                        return;
                    }
                    j = null;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    bl2 = ClientComponent109.c(objectArray3);
                }
                if (!bl2) {
                    return;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l3;
                abstractVillager2 = ClientComponent109.a(objectArray4);
                
                abstractVillager = abstractVillager2;
                if (callSite == null) break block10;
                if (abstractVillager != null) break block11;
            
                return;
            }
            abstractVillager = abstractVillager2;
        }
        
        j = abstractVillager;
        if (bl) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = ClientComponent109.a(new Object[]{abstractVillager2});
            objectArray5[0] = l;
            clientComponent5.c(objectArray5);
        }
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void e(Object[] objectArray) {
        Minecraft minecraft;
        AbstractVillager abstractVillager;
        ClientComponent8 clientComponent8;
        block17: {
            block19: {
                AbstractVillager abstractVillager2;
                CallSite callSite;
                long l;
                block16: {
                    SequentialVanillaMode sequentialVanillaMode;
                    ClientComponent8 clientComponent82;
                    l = (Long)objectArray[0];
                    clientComponent8 = (ClientComponent8)objectArray[1];
                    NCPGrimMode4 nCPGrimMode4 = (NCPGrimMode4)((Object)objectArray[2]);
                    boolean bl = (Boolean)objectArray[3];
                    long l2 = (l = p ^ l) ^ 0x230D5B57F755L;
                    callSite = ZkmStringPool.a("r", (long)-5988561837063681725L, (long)l);
                    
                    clientComponent82 = clientComponent8;
                    sequentialVanillaMode = nCPGrimMode4 == NCPGrimMode4.NCP ? SequentialVanillaMode.Sequential : SequentialVanillaMode.Vanilla;
                
                    
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = bl;
                    objectArray2[1] = sequentialVanillaMode;
                    objectArray2[0] = l2;
                    if (clientComponent82.b(objectArray2)) {
                        return;
                    }
                
                    abstractVillager = j;
                    
                    j = null;
                    abstractVillager2 = abstractVillager;
                    if (callSite == null) break block16;
                    if (abstractVillager2 == null) return;
                
                    abstractVillager2 = abstractVillager;
                }
                if (!abstractVillager2.isAlive()) return;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)-5933165602203062747L, (long)l);
                    }
                }
                minecraft = ClientComponent109.l;
                if (callSite == null) break block17;
                
                if (minecraft.gui.screen() == null) break block19;
                return;
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-5933165602203062747L, (long)l);
                }
            
            }
            ClientComponent109.h(new Object[]{abstractVillager});
            minecraft = l;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = abstractVillager.getBoundingBox();
        objectArray3[0] = minecraft.player.getEyePosition();
        Vec3 vec3 = ClientComponent99.a(objectArray3);
        Vec3 vec32 = vec3.subtract(abstractVillager.getX(), abstractVillager.getY(), abstractVillager.getZ());
        h = true;
        try {
            ClientComponent109.l.player.connection.send((Packet)new ServerboundInteractPacket(abstractVillager.getId(), InteractionHand.MAIN_HAND, vec32, false));
        }
        finally {
            h = false;
        }
        clientComponent8.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        ClientComponent11 clientComponent112;
        ClientComponent11 clientComponent113;
        AbstractVillager abstractVillager;
        long l;
        int n;
        double d;
        BooleanState2 booleanState2;
        block15: {
            GhostRotations ghostRotations;
            block13: {
                block14: {
                    boolean bl;
                    CallSite callSite;
                    long l2;
                    long l3;
                    block12: {
                        l3 = (Long)objectArray[0];
                        booleanState2 = (BooleanState2)objectArray[1];
                        d = (Double)objectArray[2];
                        long l4 = l3 = p ^ l3;
                        l2 = l4 ^ 0xC2D04360681L;
                        long l5 = l4 ^ 0x675D2C895110L;
                        long l6 = l4 ^ 0x50B57CC66843L;
                        n = (int)(l6 >>> 32);
                        l = l6 << 32 >>> 32;
                        callSite = ZkmStringPool.a("r", (long)3886151846760370249L, (long)l3);
                        
                        bl = booleanState2.a(new Object[0]);
                        if (callSite == null) break block12;
                        if (bl) {
                            return;
                        }
                    
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        bl = ClientComponent109.c(objectArray2);
                    }
                    if (!bl) {
                        return;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l2;
                    abstractVillager = ClientComponent109.a(objectArray3);
                    
                    j = abstractVillager;
                    if (abstractVillager == null) {
                        return;
                    }
                
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = ClientComponent109.a(new Object[]{abstractVillager});
                    objectArray4[0] = ClientComponent109.l.player.getEyePosition();
                    clientComponent113 = VectorHelper.a(objectArray4);
                    
                    ghostRotations = GhostRotations.x;
                    if (callSite == null) break block13;
                
                    {
                        if (ghostRotations.O != null) break block14;
                    }
                    clientComponent112 = new ClientComponent11((Entity)ClientComponent109.l.player);
                    break block15;
                }
                ghostRotations = GhostRotations.x;
            }
            clientComponent112 = ghostRotations.O;
        }
        ClientComponent11 clientComponent114 = clientComponent112;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = d;
        objectArray5[0] = clientComponent113;
        ClientComponent11 clientComponent115 = clientComponent114.f(objectArray5);
        AbstractVillager abstractVillager2 = abstractVillager;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = n;
        objectArray6[0] = clientComponent11 -> {
            long l = p ^ 0x2AE213C79B5AL;
            long l2 = l ^ 0x10429727F74BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = abstractVillager2;
            objectArray[1] = l2;
            objectArray[0] = clientComponent11;
            return ClientComponent109.e(objectArray);
        };
        booleanState2.a(new Object[]{clientComponent115.c(objectArray6)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] var0) {
        block35: {
            block34: {
                block33: {
                    var2_1 = (ClientComponent8)var0[0];
                    var3_2 = (Long)var0[1];
                    var1_3 = (Integer)var0[2];
                    var5_4 = (Integer)var0[3];
                    v0 = var3_2 = ClientComponent109.p ^ var3_2;
                    var6_5 = v0 ^ 116870109814253L;
                    var8_6 = v0 ^ 122690260666287L;
                    var10_7 = ZkmStringPool.a("r", (long)-2066753892480219402L, (long)var3_2);
                    
                    if (var2_1.b != SequentialVanillaMode.Vanilla) {
                        return;
                    }
                
                    var11_8 = ClientComponent109.j;
                    
                    if (var10_7 == null) return;
                
                    {
                        if (var11_8 == null) ** GOTO lbl40
                        v6 = var11_8.isAlive();
                    }
                    if (!v6) ** GOTO lbl40
                    v7 = new Object[1];
                    v7[0] = var8_6;
                    
                    if (ClientComponent109.c(v7)) break block33;
lbl40:
                    // 3 sources

                    ClientComponent109.k = 0L;
                    return;
                
                }
                var13_9 = ClientComponent109.l.hitResult;
                
                if (var13_9 instanceof EntityHitResult) {
                }
                ** GOTO lbl59
            
                var12_11 = (EntityHitResult)var13_9;
                
                
                if (var12_11.getEntity() == var11_8) break block34;
            
lbl59:
                // 2 sources

                ClientComponent109.k = 0L;
                return;
            
            }
            var13_10 = System.currentTimeMillis();
            
            cfr_temp_0 = ClientComponent109.k - 0L;
            v12 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
        
            {
                if (v12 != false) break block35;
            }
            ClientComponent109.k = var13_10;
            v15 = new Object[3];
            v15[2] = var6_5;
            v15[1] = var5_4;
            v15[0] = var1_3;
            ClientComponent109.m = ClientComponent109.a(v15);
        }
        
        if (var13_10 - ClientComponent109.k < ClientComponent109.m) {
            return;
        }
    
        ClientComponent109.j = null;
        ClientComponent109.k = 0L;
        ClientComponent109.h(new Object[]{var11_8});
        ClientComponent109.i = var11_8.getId();
        ((KeyBindingAccessor)ClientComponent109.l.options.keyUse).setClickCount(1);
    }

    private static void h(Object[] objectArray) {
        AbstractVillager abstractVillager = (AbstractVillager)objectArray[0];
        b.put(abstractVillager.getUUID(), System.currentTimeMillis());
        d = abstractVillager.getUUID();
        e = abstractVillager.getId();
        g = System.currentTimeMillis();
        c.a(new Object[0]);
    }

    private static Vec3 a(Object[] objectArray) {
        AbstractVillager abstractVillager = (AbstractVillager)objectArray[0];
        return abstractVillager.position().add(0.0, Mth.clamp((double)((double)abstractVillager.getBbHeight() * 0.5), (double)0.2, (double)1.6), 0.0);
    }

    private static boolean e(Object[] objectArray) {
        ClientComponent11 clientComponent11 = (ClientComponent11)objectArray[0];
        long l = (Long)objectArray[1];
        Entity entity = (Entity)objectArray[2];
        long l2 = (l = p ^ l) ^ 0x776BD0E7C610L;
        Vec3 vec3 = ClientComponent109.l.player.getEyePosition();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Vec3 vec32 = clientComponent11.a(new Object[0]).scale((double)ZkmStringPool.a("r", (Object)objectArray2, (long)7666122608847879373L, (long)l));
        return entity.getBoundingBox().inflate((double)entity.getPickRadius()).clip(vec3, vec3.add(vec32)).isPresent();
    }

    private static AbstractVillager a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = p ^ l;
        long l3 = l2 ^ 0x43A387673EF9L;
        long l4 = l2 ^ 0x2B36D4475124L;
        long l5 = l2 ^ 0x404011614AE0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        CallSite callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-1831910828862771139L, (long)l);
        Vec3 vec3 = ClientComponent109.l.player.getEyePosition();
        AbstractVillager abstractVillager = null;
        CallSite callSite2 = ZkmStringPool.a("r", (long)-1983815844785258017L, (long)l);
        double d = Double.MAX_VALUE;
        for (Entity entity : ClientComponent109.l.level.entitiesForRendering()) {
            double d2;
            AbstractVillager abstractVillager2;
            block20: {
                boolean bl;
                
                if (!(entity instanceof AbstractVillager)) continue;
            
                abstractVillager2 = (AbstractVillager)entity;
                
                if (!abstractVillager2.isAlive()) continue;
            
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = abstractVillager2;
                objectArray3[0] = l3;
                
                if (!ClientComponent109.a(objectArray3)) continue;
            
                
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = abstractVillager2;
                objectArray4[0] = l4;
                bl = ClientComponent109.b(objectArray4);
            
                if (!bl) continue;
                Long l6 = (Long)b.get(abstractVillager2.getUUID());
                
                if (l6 == null) break block20;
            
                if (System.currentTimeMillis() - l6 < 10000L) {
                    continue;
                }
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = abstractVillager2.getBoundingBox();
            objectArray5[0] = vec3;
            double d3 = ClientComponent99.a(objectArray5).distanceTo(vec3);
            
            if (d3 > callSite) {
                continue;
            }
        
            
            d2 = d3 == d ? 0 : (d3 < d ? -1 : 1);
        
            if (d2 >= 0) continue;
            abstractVillager = abstractVillager2;
            d = d3;
        }
        return abstractVillager;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void i(Object[] objectArray) {
        Entity entity;
        ServerboundInteractPacket serverboundInteractPacket;
        Packet packet;
        long l;
        block23: {
            CallSite callSite;
            Packet packet2;
            l = (Long)objectArray[0];
            ModuleState11 moduleState11 = (ModuleState11)objectArray[1];
            l = p ^ l;
            CallSite callSite2 = ZkmStringPool.a("r", (long)-7231797021816979964L, (long)l);
            
            if (h) {
                return;
            }
        
            packet = moduleState11.c;
            
            packet2 = packet;
        
            {
                if (!(packet2 instanceof ServerboundInteractPacket)) return;
            }
            serverboundInteractPacket = (ServerboundInteractPacket)packet;
            
        
            
            callSite = ZkmStringPool.a("\u00fd", (Object)serverboundInteractPacket, (long)-7460485823700975729L, (long)l);
        
            {
                if (callSite != i) break block23;
            }
            i = -1;
            return;
        }
        
        if (ClientComponent109.l.level == null) {
            return;
        }
    
        Entity entity2 = ClientComponent109.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)serverboundInteractPacket, (long)-7460485823700975729L, (long)l));
        
        entity = entity2;
    
        {
            if (!(entity instanceof AbstractVillager)) return;
        }
        packet = (AbstractVillager)entity2;
        ClientComponent109.b(new Object[0]);
        j = null;
        d = packet.getUUID();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        int n4;
        boolean bl;
        Object object;
        long l;
        int n5;
        long l2;
        int n6;
        ModuleState10 moduleState10;
        block24: {
            ClientboundOpenScreenPacket clientboundOpenScreenPacket;
            block25: {
                moduleState10 = (ModuleState10)objectArray[0];
                n6 = (Integer)objectArray[1];
                l2 = (Long)objectArray[2];
                n5 = (Integer)objectArray[3];
                l = (l2 = p ^ l2) ^ 0x28508803EA15L;
                object = moduleState10.c;
                CallSite callSite = ZkmStringPool.a("r", (long)6100451505216499982L, (long)l2);
                
                if (!(object instanceof ClientboundOpenScreenPacket)) break block24;
            
                clientboundOpenScreenPacket = (ClientboundOpenScreenPacket)object;
                
                if (e == -1) return;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)clientboundOpenScreenPacket, (long)6243435654241613426L, (long)l2) == MenuType.MERCHANT) break block25;
                    return;
                }
            }
            f = (int)ZkmStringPool.a("\u00fd", (Object)clientboundOpenScreenPacket, (long)6111567788360123701L, (long)l2);
            moduleState10.b(new Object[]{true});
            return;
        }
        object = moduleState10.c;
        
        bl = object instanceof ClientboundMerchantOffersPacket;
    
        if (!bl) return;
        ClientboundMerchantOffersPacket clientboundMerchantOffersPacket = (ClientboundMerchantOffersPacket)object;
        object = d;
        
        if (object == null) {
            return;
        }
    
        a.put(object, new DataRecord2(ZkmStringPool.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6143947519910201126L, (long)l2).copy(), (int)ZkmStringPool.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6244757214966231649L, (long)l2), System.currentTimeMillis()));
        
        n4 = f;
        n3 = -1;
    
        {
            if (n4 == n3) return;
        }
        
        
        if (ZkmStringPool.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6140534867151562052L, (long)l2) != f) return;
    
        moduleState10.b(new Object[]{true});
        n2 = n6;
        n = n5;
    
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = n;
        objectArray2[0] = n2;
        o = ClientComponent109.a(objectArray2);
        ClientComponent109.n = System.currentTimeMillis();
    }

    static {
        p = 139986449979159L;
        s = new HashMap(13);
        a = new ConcurrentHashMap();
        b = new HashMap();
        c = new LongState16();
        d = null;
        e = -1;
        f = -1;
        g = 0L;
        h = false;
        i = -1;
        j = null;
        k = 0L;
        m = 0L;
        n = 0L;
        o = 0L;
    }
}

