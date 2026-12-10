/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.NonNullList
 *  net.minecraft.core.component.DataComponentMap
 *  net.minecraft.core.component.DataComponentType
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.component.ItemContainerContents
 *  net.minecraft.world.item.component.TypedEntityData
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent116;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.Optional;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.TypedEntityData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemComponent3
implements MinecraftAccessor {
    private static final long a = 80259610400874L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        long l;
        block22: {
            block21: {
                TypedEntityData typedEntityData;
                CallSite callSite;
                block20: {
                    Object object;
                    block18: {
                        ItemStack itemStack;
                        block19: {
                            Optional optional;
                            l = (Long)objectArray[0];
                            itemStack = (ItemStack)objectArray[1];
                            l = a ^ l;
                            ItemContainerContents itemContainerContents = (ItemContainerContents)itemStack.get(DataComponents.CONTAINER);
                            callSite = ZkmStringPool.a("r", (long)9191515705993041357L, (long)l);
                            
                            object = itemContainerContents;
                            if (callSite == null) break block18;
                        
                            {
                                if (object == null) break block19;
                                optional = itemContainerContents.nonEmptyItemCopyStream().findAny();
                            }
                            if (optional.isPresent()) {
                                return true;
                            }
                        }
                        object = itemStack.get(DataComponents.BLOCK_ENTITY_DATA);
                    }
                    TypedEntityData typedEntityData2 = (TypedEntityData)object;
                    
                    typedEntityData = typedEntityData2;
                    if (callSite == null) break block20;
                    if (typedEntityData == null) break block21;
                
                    typedEntityData = typedEntityData2;
                }
                
                bl = typedEntityData.contains("Items");
                if (callSite == null) break block22;
                if (!bl) break block21;
            
                bl = true;
                break block22;
            }
            bl = false;
        }
        
        if (ZkmStringPool.a("r", (long)9038825057137305336L, (long)l) == false) return bl;
        ZkmStringPool.a("r", (Object)new Module[4], (long)9028086899040028719L, (long)l);
        return bl;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block15: {
            DataComponentType dataComponentType;
            DataComponentMap dataComponentMap;
            Object[] objectArray2;
            ItemStack itemStack;
            long l;
            block14: {
                l = (Long)objectArray[0];
                itemStack = (ItemStack)objectArray[1];
                objectArray2 = (ItemStack[])objectArray[2];
                l = a ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2453123911892453449L, (long)l);
                
                if (itemStack.getItem() != Items.ENDER_CHEST) break block14;
            
                int n = 0;
                while (true) {
                    if (n >= ClientComponent116.a.size()) {
                        return;
                    }
                    objectArray2[n] = (ItemStack)ClientComponent116.a.get(n);
                    ++n;
                }
            }
            Arrays.fill(objectArray2, ItemStack.EMPTY);
            DataComponentMap dataComponentMap2 = itemStack.getComponents();
            
            dataComponentMap = dataComponentMap2;
            dataComponentType = DataComponents.CONTAINER;
        
            {
                if (!dataComponentMap.has(dataComponentType)) break block15;
            }
            ItemContainerContents itemContainerContents = (ItemContainerContents)dataComponentMap2.get(DataComponents.CONTAINER);
            NonNullList nonNullList = NonNullList.withSize((int)objectArray2.length, (Object)ItemStack.EMPTY);
            itemContainerContents.copyInto(nonNullList);
            for (int i = 0; i < nonNullList.size(); ++i) {
                
                if (i < 0) continue;
            
                
                if (i >= objectArray2.length) continue;
                objectArray2[i] = (ItemStack)nonNullList.get(i);
                continue;
            
            }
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

