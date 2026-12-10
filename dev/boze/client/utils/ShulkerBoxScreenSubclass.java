/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.resources.Identifier
 *  net.minecraft.util.ARGB
 *  net.minecraft.world.Container
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.inventory.ShulkerBoxMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.utils;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ItemComponent3;
import dev.boze.client.utils.ItemHelper9;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ShulkerBoxScreenSubclass
extends ShulkerBoxScreen
implements MinecraftAccessor {
    private static ShulkerBoxScreenSubclass a;
    private final Identifier b;
    private final ItemStack[] c;
    private final ItemStack d;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(ClientComponent5 clientComponent5) {
        block14: {
            Gui gui;
            ShulkerBoxScreenSubclass shulkerBoxScreenSubclass;
            long l;
            block13: {
                l = f ^ 0x64E55C9753C1L;
                CallSite callSite = ZkmStringPool.a("r", (long)830005908288359959L, (long)l);
                
                if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                    return;
                }
            
                
                shulkerBoxScreenSubclass = a;
                if (callSite == false) break block13;
            
                {
                    if (shulkerBoxScreenSubclass == null) break block14;
                    shulkerBoxScreenSubclass = ShulkerBoxScreenSubclass.l.gui.screen();
                }
            }
            
            if (shulkerBoxScreenSubclass != null) break block14;
            gui = ShulkerBoxScreenSubclass.l.gui;
        
            gui.setScreen((Screen)a);
            a = null;
            Bootstrap.d.unsubscribe(ShulkerBoxScreenSubclass.class);
        }
    }

    /*
     * WARNING - void declaration
     */
    public ShulkerBoxScreenSubclass(char c, long l, ItemStack itemStack, ItemStack[] itemStackArray) {
        long l2 = ((long)c << 48 | l << 16 >>> 16) ^ f;
        CallSite callSite = ZkmStringPool.a("r", (long)7467679763686335025L, (long)l2);
        super(new ShulkerBoxMenu(0, ShulkerBoxScreenSubclass.l.player.getInventory(), (Container)new SimpleContainer(itemStackArray)), ShulkerBoxScreenSubclass.l.player.getInventory(), itemStack.getHoverName());
        this.b = Identifier.parse((String)"textures/gui/container/shulker_box.png");
        CallSite callSite2 = callSite;
        
        this.c = itemStackArray;
        this.d = itemStack;
        if (ZkmStringPool.a("r", (long)6938773550158101443L, (long)l2) != false) {
            void var8_7;
            ZkmStringPool.a("r", (int)(++var8_7), (long)7146642000658331984L, (long)l2);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean bl) {
        boolean bl2;
        int n;
        long l = f ^ 0x1E232F58E3AFL;
        long l2 = l ^ 0x3F46591F849FL;
        CallSite callSite = ZkmStringPool.a("r", (long)-4822911427176521543L, (long)l);
        
        n = mouseButtonEvent.button();
        if (callSite != false) return n != 0;
    
        {
            if (n != 2) return 0 != 0;
            if (this.hoveredSlot == null) return 0 != 0;
        }
        
        bl2 = this.hoveredSlot.getItem().isEmpty();
    
        {
            if (bl2) return 0 != 0;
            if (!ShulkerBoxScreenSubclass.l.player.containerMenu.getCarried().isEmpty()) return 0 != 0;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = false;
        objectArray[2] = l2;
        objectArray[1] = this.c;
        objectArray[0] = this.hoveredSlot.getItem();
        return ShulkerBoxScreenSubclass.a(objectArray);
    }

    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean keyPressed(KeyEvent keyEvent) {
        int n;
        long l = f ^ 0x298B131916C0L;
        CallSite callSite = ZkmStringPool.a("r", (long)5658078691441150742L, (long)l);
        
        n = keyEvent.input();
        if (callSite == false) return n != 0;
    
        {
            if (n != 256) return 0 != 0;
        }
        this.onClose();
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean keyReleased(KeyEvent keyEvent) {
        int n;
        long l = f ^ 0x1A87A5657D63L;
        CallSite callSite = ZkmStringPool.a("r", (long)2584388030467227253L, (long)l);
        
        n = keyEvent.input();
        if (callSite != false) return n != 0;
    
        {
            if (n != 256) return 0 != 0;
        }
        this.onClose();
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
        block5: {
            long l = ShulkerBoxScreenSubclass.f ^ 0x1B14A872B9A1L;
            long l2 = l ^ 0x6E946C6D4336L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = this.d;
            IntState5 intState5 = ItemHelper9.a(objectArray);
            int n3 = (this.width - this.imageWidth) / 2;
            int n4 = (this.height - this.imageHeight) / 2;
            CallSite callSite = ZkmStringPool.a("r", (long)-1792548462922630473L, (long)l);
            
            guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, this.b, n3, n4, 0.0f, 0.0f, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight, 256, 256, ARGB.colorFromFloat((float)1.0f, (float)intState5.a(new Object[0]), (float)intState5.b(new Object[0]), (float)intState5.c(new Object[0])));
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-1869762532683793019L, (long)l) == false ? 1 : 0) != 0, (long)-1814113529665035181L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block18: {
            var2_1 = (ItemStack)var0[0];
            var3_2 = (ItemStack[])var0[1];
            var4_3 = (Long)var0[2];
            var1_4 = (Boolean)var0[3];
            v0 = var4_3 = ShulkerBoxScreenSubclass.f ^ var4_3;
            v1 = v0 ^ 8057580247255L;
            var6_5 = (int)(v1 >>> 48);
            var7_6 = v1 << 16 >>> 16;
            var9_7 = v0 ^ 140661927396905L;
            var11_8 = v0 ^ 120908475196499L;
            var13_9 = ZkmStringPool.a("r", (long)7267282049732354377L, (long)var4_3);
            
            v2 = new Object[2];
            v2[1] = var2_1;
            v2[0] = var9_7;
            v3 = ItemComponent3.a(v2);
        
            {
                if (v3) break block18;
                if (var2_1.getItem() != Items.ENDER_CHEST) return false;
            }
        }
        v8 = new Object[3];
        v8[2] = var3_2;
        v8[1] = var2_1;
        v8[0] = var11_8;
        ItemComponent3.a(v8);
        
        v9 = new Object[3];
        v9[2] = var3_2;
        v9[1] = var2_1;
        v9[0] = var11_8;
        ItemComponent3.a(v9);
        v10 = var1_4;
    
        
        if (v10) {
            ShulkerBoxScreenSubclass.a = new ShulkerBoxScreenSubclass((char)var6_5, var7_6, var2_1, var3_2);
            Bootstrap.d.subscribe(ShulkerBoxScreenSubclass.class);
        }
        ** GOTO lbl64
    
        
        return true;
lbl64:
        // 1 sources

        ShulkerBoxScreenSubclass.l.gui.setScreen((Screen)new ShulkerBoxScreenSubclass((char)var6_5, var7_6, var2_1, var3_2));
        return true;
    
    }

    static {
        f = 20876612230063L;
        long l = f ^ 0x6BBFBE9AE72AL;
        if (ZkmStringPool.a("r", (long)-5074177990079110084L, (long)l) != false) {
            ZkmStringPool.a("r", (int)18, (long)-4908725105145110115L, (long)l);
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

