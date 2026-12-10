/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.client.renderer.state.MapRenderState
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.item.MapItem
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.saveddata.maps.MapId
 *  net.minecraft.world.level.saveddata.maps.MapItemSavedData
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.access.ClientAccessor21;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

public class TextTooltipComponent
implements ClientTooltipComponent,
ClientAccessor21,
MinecraftAccessor {
    private static final Identifier a;
    private final int b;
    private final MapRenderState c = new MapRenderState();
    private static final long d;

    public TextTooltipComponent(int n) {
        this.b = n;
    }

    @Override
    public ClientTooltipComponent a(Object[] objectArray) {
        return this;
    }

    public int getHeight(Font font) {
        return (int)(72.0 * Tooltips.x.C.a(new Object[0])) + 2;
    }

    public int getWidth(Font font) {
        return (int)(72.0 * Tooltips.x.C.a(new Object[0]));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void extractImage(Font font, int n, int n2, int n3, int n4, GuiGraphicsExtractor guiGraphicsExtractor) {
        long l;
        block7: {
            MapItemSavedData mapItemSavedData;
            float f;
            block8: {
                l = d ^ 0xFF128CF268L;
                f = Tooltips.x.C.a(new Object[0]).floatValue();
                int n5 = (int)(144.0f * f);
                guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, a, n, n2, 0.0f, 0.0f, n5, n5, n5, n5);
                mapItemSavedData = MapItem.getSavedData((MapId)new MapId(this.b), (Level)TextTooltipComponent.l.level);
                CallSite callSite = ZkmStringPool.a("r", (long)9005316633488755844L, (long)l);
                
                if (callSite != null) break block7;
            
                if (mapItemSavedData != null) break block8;
                return;
            }
            guiGraphicsExtractor.pose().pushMatrix();
            guiGraphicsExtractor.pose().translate((float)n, (float)n2);
            guiGraphicsExtractor.pose().scale(f, f);
            guiGraphicsExtractor.pose().translate(8.0f, 8.0f);
            TextTooltipComponent.l.getMapRenderer().extractRenderState(new MapId(this.b), mapItemSavedData, this.c);
            guiGraphicsExtractor.map(this.c);
            guiGraphicsExtractor.pose().popMatrix();
        }
        
        if (ZkmStringPool.a("r", (long)8969631709646720718L, (long)l) != false) return;
        ZkmStringPool.a("r", (Object)new Module[3], (long)9075846106685337592L, (long)l);
        return;
    
    }

    static {
        d = 108324509748014L;
        String string = "textures/map/map_background.png";
        a = Identifier.parse((String)string);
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

