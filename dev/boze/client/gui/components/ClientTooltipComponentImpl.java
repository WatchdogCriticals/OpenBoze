/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.object.banner.BannerFlagModel
 *  net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.item.BannerItem
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.entity.BannerPatternLayers
 *  net.minecraft.world.level.block.entity.BannerPatternLayers$Layer
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.PictureInPictureRenderStateImpl;
import dev.boze.client.systems.modules.render.Tooltips;
import dev.boze.client.utils.access.ClientAccessor21;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.banner.BannerFlagModel;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientTooltipComponentImpl
implements ClientTooltipComponent,
ClientAccessor21,
MinecraftAccessor {
    private final DyeColor a;
    private final BannerPatternLayers b;
    private final BannerFlagModel c;
    private static final long d = 74218850325724L;

    public ClientTooltipComponentImpl(ItemStack itemStack, long l) {
        long l2 = (l = d ^ l) ^ 0x32B143838D6EL;
        this.a = ((BannerItem)itemStack.getItem()).getColor();
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = (BannerPatternLayers)itemStack.getOrDefault(DataComponents.BANNER_PATTERNS, (Object)BannerPatternLayers.EMPTY);
        this.b = ZkmStringPool.a("r", (Object)objectArray, (long)-765986077630991559L, (long)l);
        ModelPart modelPart = ClientTooltipComponentImpl.l.getEntityModels().bakeLayer(ModelLayers.STANDING_BANNER_FLAG);
        this.c = new BannerFlagModel(modelPart);
    }

    public ClientTooltipComponentImpl(DyeColor dyeColor, BannerPatternLayers bannerPatternLayers, int n, short s, int n2) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ d;
        long l2 = l ^ 0x4C5C043109B4L;
        this.a = dyeColor;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = bannerPatternLayers;
        this.b = ZkmStringPool.a("r", (Object)objectArray, (long)8179897387554863075L, (long)l);
        ModelPart modelPart = ClientTooltipComponentImpl.l.getEntityModels().bakeLayer(ModelLayers.STANDING_BANNER_FLAG);
        this.c = new BannerFlagModel(modelPart);
    }

    private static BannerPatternLayers a(Object[] objectArray) {
        BannerPatternLayers bannerPatternLayers = (BannerPatternLayers)objectArray[0];
        long l = (Long)objectArray[1];
        l = d ^ l;
        List<BannerPatternLayers.Layer> list = bannerPatternLayers.layers().stream().filter(layer -> layer.pattern().isBound()).toList();
        
        if (list.size() == bannerPatternLayers.layers().size()) {
            return bannerPatternLayers;
        }
    
        return new BannerPatternLayers(list);
    }

    @Override
    public ClientTooltipComponent a(Object[] objectArray) {
        return this;
    }

    public int getHeight(Font font) {
        return (int)(80.0 * Tooltips.x.F.a(new Object[0]));
    }

    public int getWidth(Font font) {
        return (int)(40.0 * Tooltips.x.F.a(new Object[0]));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void extractImage(Font font, int n, int n2, int n3, int n4, GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            long l = d ^ 0x368950B23A2FL;
            int n5 = n3 / 2 - ZkmStringPool.a("\u00fd", (Object)this, null, (long)-6132377481739271960L, (long)l) / 2;
            CallSite callSite = ZkmStringPool.a("r", (long)-6103405849963373775L, (long)l);
            
            guiGraphicsExtractor.guiRenderState.addPicturesInPictureState((PictureInPictureRenderState)new PictureInPictureRenderStateImpl(this.c, this.a, this.b, n5 + n, n2, n5 + n + ZkmStringPool.a("\u00fd", (Object)this, null, (long)-6132377481739271960L, (long)l), n2 + ZkmStringPool.a("\u00fd", (Object)this, null, (long)-6129801684584469755L, (long)l), guiGraphicsExtractor.scissorStack.peek(), (int)(32.0 * Tooltips.x.F.a(new Object[0]))));
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-6129337506594328200L, (long)l) == false ? (byte)1 : 0) != 0, (long)-6183576729010919250L, (long)l);
            }
        }
    }
}

