/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.item.EndCrystalItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent47;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.Offhand;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.function.Predicate;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent40
implements MinecraftAccessor {
    public static final Predicate a;
    public static final Predicate b;
    private static final long c;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float a(ItemStack itemStack) {
        float f;
        boolean bl;
        CallSite callSite;
        long l;
        long l2;
        block22: {
            block23: {
                block20: {
                    block21: {
                        l2 = c ^ 0x2BEB1F67A5FCL;
                        l = l2 ^ 0x363208053DFEL;
                        callSite = ZkmStringPool.a("r", (long)-4922483975475572506L, (long)l2);
                        
                        bl = itemStack.isEmpty();
                        if (callSite != false) break block20;
                    
                        {
                            if (!bl) break block21;
                            return -1.0f;
                        }
                    }
                    bl = itemStack.is(ItemTags.SPEARS);
                }
                
                if (callSite != false) break block22;
            
                {
                    if (!bl) break block23;
                    return -1.0f;
                }
            }
            
            bl = itemStack.getItem() instanceof EndCrystalItem;
        
        }
        
        if (bl) {
            return -1.0f;
        }
    
        Object[] objectArray = new Object[2];
        objectArray[1] = itemStack;
        objectArray[0] = l;
        float f2 = ClientComponent91.j(objectArray);
        
        f = f2;
        if (callSite != false) return f;
    
        {
            if (!(f > 0.0f)) return -1.0f;
        }
        f = f2;
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Offhand offhand;
        long l;
        block10: {
            l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)81803612483241844L, (long)l);
            
            if (ClientComponent40.l.player.getOffhandItem().getItem() == Items.END_CRYSTAL) return true;
        
            {
                offhand = Offhand.x;
                if (l < 0L || callSite == false) break block10;
                if (ZkmStringPool.a("\u00fd", (Object)offhand, (Object)new Object[0], (long)115601808383813639L, (long)l) == false) return false;
            }
            offhand = Offhand.x;
        }
        
        if (offhand.ai != Items.END_CRYSTAL) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        Object object;
        ClientComponent47 clientComponent47;
        long l;
        long l2;
        block12: {
            block13: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = c ^ l2;
                long l4 = l3 ^ 0x5A5049E60078L;
                long l5 = l3 ^ 0x41D181287D52L;
                long l6 = l3 ^ 0x3491EFAD9FF7L;
                l = l3 ^ 0x670DD2C09B24L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5314893415541247893L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (!PacketComponent2.c(objectArray2)) return;
            
                {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    if (PacketComponent2.a(objectArray3) != AutoCrystal.x) return;
                    clientComponent47 = AutoCrystal.x.C;
                    object = callSite;
                    if (l2 < 0L) break block12;
                    if (object == false) break block13;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                if (ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)objectArray4, (long)-5405108316726097285L, (long)l2) != false) {
                    return;
                }
                clientComponent47 = AutoCrystal.x.C;
            }
            object = false;
        }
        ZkmStringPool.a("\u00fd", (Object)clientComponent47, (Object)new Object[object], (long)-5454034578388510408L, (long)l2);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = AutoCrystal.x;
        PacketComponent2.i(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = c ^ l;
        long l3 = l2 ^ 0x90610B27C6EL;
        long l4 = l2 ^ 0x1287D87C0144L;
        long l5 = l2 ^ 0x345B8B94E732L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        if (!PacketComponent2.c(objectArray2)) return;
    
        {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            if (PacketComponent2.a(objectArray3) != AutoCrystal.x) return;
        }
        ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x.C, (Object)new Object[0], (long)-4010117760211163858L, (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] = AutoCrystal.x;
        PacketComponent2.i(objectArray4);
    }

    static {
        c = 44751149471843L;
        a = itemStack -> itemStack.getItem() instanceof EndCrystalItem;
        b = itemStack -> itemStack.is(ItemTags.SWORDS);
    }
}

