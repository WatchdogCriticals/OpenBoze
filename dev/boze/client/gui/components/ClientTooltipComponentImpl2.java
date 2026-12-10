/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.access.ClientAccessor21;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;

public class ClientTooltipComponentImpl2
implements ClientTooltipComponent,
ClientAccessor21,
MinecraftAccessor {
    private final ItemStack[] a;
    public int b = -1;
    private static final long d = 58778201944137L;
    private static final Map g;

    public ClientTooltipComponentImpl2(ItemStack[] itemStackArray) {
        this.a = itemStackArray;
    }

    @Override
    public ClientTooltipComponent a(Object[] objectArray) {
        return this;
    }

    public int getHeight(Font font) {
        return (int)(54.0 * Tooltips.x.H.a(new Object[0])) + 7;
    }

    public int getWidth(Font font) {
        return (int)(162.0 * Tooltips.x.H.a(new Object[0])) + 7;
    }

    public void extractImage(Font font, int n, int n2, int n3, int n4, GuiGraphicsExtractor guiGraphicsExtractor) {
        long l = d ^ 0x43C6CCEBBA2EL;
        int n5 = 0;
        int n6 = 0;
        PoseStack poseStack = new PoseStack();
        ItemStack[] itemStackArray = this.a;
        CallSite callSite = ZkmStringPool.a("r", (long)5753448638937350053L, (long)l);
        int n7 = itemStackArray.length;
        int n8 = 0;
        while (n8 < n7) {
            block3: {
                block4: {
                    ItemStack itemStack = itemStackArray[n8];
                    
                    poseStack.pushPose();
                    poseStack.scale(Tooltips.x.H.a(new Object[0]).floatValue(), Tooltips.x.H.a(new Object[0]).floatValue(), 1.0f);
                    guiGraphicsExtractor.item(itemStack, (int)((float)(n + 4) / Tooltips.x.H.a(new Object[0]).floatValue() + (float)(n6 * 18)), (int)(((double)n2 + 3.5) / (double)Tooltips.x.H.a(new Object[0]).floatValue() + (double)(n5 * 18)));
                    guiGraphicsExtractor.itemDecorations(ClientTooltipComponentImpl2.l.font, itemStack, (int)((float)(n + 4) / Tooltips.x.H.a(new Object[0]).floatValue() + (float)(n6 * 18)), (int)(((double)n2 + 3.5) / (double)Tooltips.x.H.a(new Object[0]).floatValue() + (double)(n5 * 18)), null);
                    poseStack.popPose();
                    ++n6;
                    if (callSite != null) break block3;
                    if (n6 < 9) break block4;
                
                    ++n5;
                    n6 = 0;
                }
                ++n8;
            }
            if (callSite == null) continue;
        }
    }

    static {
        long l = d ^ 0x79DD85BBD198L;
        g = new HashMap(13);
        ZkmStringPool.a("r", null, (long)2694506214226933615L, (long)l);
    }
}

