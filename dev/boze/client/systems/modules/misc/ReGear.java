/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 *  net.minecraft.world.inventory.ShulkerBoxMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent119;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixin.ShulkerBoxScreenHandlerAccessor;
import dev.boze.client.settings.KitListOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ItemHelper8;
import dev.boze.client.utils.ItemHelper9;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ReGear
extends Module {
    public static final ReGear x;
    private final KitListOption y;
    private final ValueSetting9 z;
    private final ToggleOption A;
    private LongState16 B;
    private static final long C;
    private static final Map F;

    public ReGear() {
        long l = C ^ 0x4488C992FCC1L;
        long l2 = l ^ 0x7A78D475BF54L;
        super("ReGear", "Automatically re-gears you when you open a shulker", HudGraphMode.Misc, l2);
        this.y = new KitListOption("Kit", "", "Current kit");
        this.z = new ValueSetting9("Delay", 0.5f, 0.0f, 5.0f, 0.1f, "Delay for moving items");
        this.A = new ToggleOption("ReplaceItems", false, "Replace items in inventory if they don't match kit");
        this.B = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x3D997572FDFCL;
        long l4 = l2 ^ 0xA2935891B14L;
        CallSite callSite = ZkmStringPool.a("r", (long)-511214563244721464L, (long)l);
        
        object = this.y.b(new Object[0]).isEmpty();
        if (callSite == null) return;
    
        {
            if (!object) return;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = "Please select a kit using the .set regear kit ... command before using the module";
        objectArray2[1] = this.c;
        objectArray2[0] = l4;
        ChatImpl.d(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = false;
        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(GuiHelper guiHelper) {
        boolean bl;
        boolean bl2;
        HashMap hashMap;
        KitListOption kitListOption;
        Screen screen;
        long l;
        long l2 = l = C ^ 0x5AF8D47FB6BCL;
        long l3 = l2 ^ 0x4BEC9CFB81EBL;
        long l4 = l2 ^ 0x76202D7A4AB2L;
        Screen screen2 = ReGear.l.gui.screen();
        CallSite callSite = ZkmStringPool.a("r", (long)3734873151236043259L, (long)l);
        
        screen = screen2;
    
        {
            if (!(screen instanceof ShulkerBoxScreen)) return;
        }
        ShulkerBoxScreen shulkerBoxScreen = (ShulkerBoxScreen)screen2;
        
        kitListOption = this.y;
    
        {
            if (kitListOption.b(new Object[0]).isEmpty()) return;
        }
        
        hashMap = this.y.a(new Object[0]);
    
        {
            if (hashMap == null) return;
        }
        if (this.y.a(new Object[0]).isEmpty()) return;
        screen2 = (ShulkerBoxMenu)shulkerBoxScreen.getMenu();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        for (int i = 0; i < ((ShulkerBoxScreenHandlerAccessor)screen2).getContainer().getContainerSize(); ++i) {
            boolean bl3;
            ItemStack itemStack = ((ShulkerBoxScreenHandlerAccessor)screen2).getContainer().getItem(i);
            
            
            bl3 = itemStack.isEmpty();
        
        
            {
                if (bl3) continue;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = itemStack;
            boolean bl4 = ItemHelper9.a(objectArray);
            
            
            if (bl4) {
                continue;
            }
        
        
            int n = i;
            AtomicBoolean atomicBoolean2 = atomicBoolean;
            int n3 = n;
            ItemStack itemStack2 = itemStack;
            ReGear reGear = this;
            this.y.a(new Object[0]).forEach((string, n2) -> {
                long l;
                block55: {
                    int n3;
                    block54: {
                        ItemStack itemStack2;
                        CallSite callSite;
                        long l2;
                        block53: {
                            int n4;
                            long l3;
                            block51: {
                                block52: {
                                    block50: {
                                        long l4 = l2 = C ^ 0x5312DDD961CCL;
                                        l = l4 ^ 0x5E792B7ECFDAL;
                                        l3 = l4 ^ 0x474ED8DBD8F1L;
                                        long l5 = l4 ^ 0x5F5011AB5F0L;
                                        callSite = ZkmStringPool.a("r", (long)-1971197034015250805L, (long)l2);
                                        
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = (double)(this.z.a(new Object[0]).floatValue() * 50.0f);
                                        objectArray[0] = l5;
                                        if (!this.B.a(objectArray)) {
                                            return;
                                        }
                                    
                                        itemStack2 = ReGear.l.player.getInventory().getItem(n2.intValue());
                                        
                                        n4 = itemStack2.isEmpty();
                                        if (callSite == null) break block50;
                                    
                                        if (n4 == 0 && itemStack2.getItem() != Items.AIR && !this.A.a().booleanValue()) {
                                            return;
                                        }
                                        n4 = this.A.a().booleanValue();
                                    }
                                    
                                    if (callSite == null) break block51;
                                
                                    {
                                        if (n4 == 0) break block52;
                                        if (itemStack2.isEmpty() && itemStack2.getItem() == Items.AIR) break block52;
                                    }
                                    
                                    
                                    if (itemStack2.getCount() < itemStack2.getMaxStackSize()) break block52;
                                
                                
                                    {
                                        if (!itemStack2.getItem().equals(itemStack2.getItem())) break block52;
                                    }
                                    return;
                                }
                                n4 = string.indexOf(">");
                            }
                            int n5 = n4;
                            
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l3;
                            objectArray[0] = itemStack2;
                            n3 = string.substring(0, n5).equalsIgnoreCase(ItemHelper8.a(objectArray));
                            if (callSite == null) break block53;
                        
                            {
                                if (n3 == 0) return;
                            }
                            n3 = itemStack2.getCount();
                        }
                        
                        if (callSite == null) break block54;
                    
                        {
                            if (n3 < itemStack2.getMaxStackSize()) break block55;
                        }
                        n3 = itemStack2.getItem().equals(itemStack2.getItem()) ? 1 : 0;
                    }
                    if (n3 != 0) {
                        return;
                    }
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = (int)n2;
                objectArray[0] = l;
                ClientComponent120.a(new Object[0]).a(new Object[]{n3}).b(objectArray);
                atomicBoolean2.set(true);
                this.B.a(new Object[0]);
            });
        }
        
        
        if (!atomicBoolean.get()) return;
    
        bl2 = AntiCheat.x.M.a();
    
        
        
        if (!bl2) return;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        bl = ClientComponent119.a(objectArray);
    
        
        if (bl) return;
        ReGear.l.player.connection.send((Packet)new ServerboundContainerClosePacket(0));
        return;
    
    }

    static {
        C = 80501903491673L;
        F = new HashMap(13);
        x = new ReGear();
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

