/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.renderer.state.MapRenderState
 *  net.minecraft.core.HolderSet
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BannerItem
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MapItem
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BannerPatternLayers
 *  net.minecraft.world.level.block.entity.BannerPatternLayers$Builder
 *  net.minecraft.world.level.saveddata.maps.MapId
 *  net.minecraft.world.level.saveddata.maps.MapItemSavedData
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientTooltipComponentImpl;
import dev.boze.client.gui.components.ClientTooltipComponentImpl2;
import dev.boze.client.gui.components.ItemComponent3;
import dev.boze.client.gui.components.TextTooltipComponent;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ItemHelper2;
import dev.boze.client.utils.ItemHelper9;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Tooltips
extends Module {
    public static final Tooltips x;
    public static final IntState5 y;
    public static int z;
    private final KeybindSetting A;
    private final ToggleOption B;
    public final SliderOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    public final SliderOption F;
    private final ToggleOption G;
    public final SliderOption H;
    private final ToggleOption I;
    private static final long J;
    private static final Map M;

    public Tooltips() {
        long l;
        long l2 = l = J ^ 0x7A0EB0D825FAL;
        long l3 = l2 ^ 0x7B88E806E18DL;
        long l4 = l2 ^ 0x7B02BCEC1532L;
        long l5 = l2 ^ 0x39CDCA353A9DL;
        super("Tooltips", "Better inventory tooltips", HudGraphMode.Render, l5);
        this.A = new KeybindSetting("Bind", ClientComponent113.a(new Object[0]), "Bind for showing tooltips, unbind to always show");
        this.B = new ToggleOption("Maps", true, "Map tooltips");
        this.C = new SliderOption("Scale", 1.0, 0.1, 2.0, 0.05, "Map tooltip scale", l4, this.B);
        this.D = new ToggleOption("InSlot", false, l3, "Render filled maps in their hotbar slots", (OptionBase)this.B);
        this.E = new ToggleOption("Banners", true, "Banner tooltips");
        this.F = new SliderOption("Scale", 1.0, 0.1, 2.0, 0.05, "Banner tooltip scale", l4, this.E);
        this.G = new ToggleOption("Containers", true, "Container tooltips");
        this.H = new SliderOption("Scale", 1.0, 0.1, 2.0, 0.05, "Container tooltip scale", l4, this.G);
        this.I = new ToggleOption("MatchColor", true, l3, "Match tooltip color to shulker dye color", (OptionBase)this.G);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ItemHelper2 var1_1) {
        block80: {
            block79: {
                block78: {
                    block77: {
                        v0 = var2_2 = Tooltips.J ^ 83464428239324L;
                        var4_3 = v0 ^ 73330066194470L;
                        var6_4 = v0 ^ 3833675462863L;
                        var8_5 = v0 ^ 90333466531790L;
                        var10_6 = v0 ^ 79105592997634L;
                        var12_7 = v0 ^ 36722603607662L;
                        var14_8 = v0 ^ 27012271949391L;
                        var16_9 = v0 ^ 97601900451256L;
                        var18_10 = v0 ^ 31391114702537L;
                        var20_11 = v0 ^ 56622688756756L;
                        var22_12 = ZkmStringPool.a("r", (long)7118029729636913845L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var10_6;
                        v2 = this.A.a(new Object[0]).a(v1);
                    
                        {
                            if (!v2) break block77;
                        }
                        v5 = new Object[1];
                        v5[0] = var8_5;
                        if (!this.A.a(new Object[0]).d(v5)) {
                            return;
                        }
                    }
                    
                    v6 = var1_1.c.getItem();
                
                    {
                        if (v6 != Items.FILLED_MAP) ** GOTO lbl54
                        v10 = this.B.a();
                    }
                    if (!v10) ** GOTO lbl54
                    var23_13 = (MapId)var1_1.c.get(DataComponents.MAP_ID);
                    
                    if (var23_13 != null) {
                        var1_1.b = new TextTooltipComponent(var23_13.id());
                    }
                
                    
                    return;
lbl54:
                    // 2 sources

                    v12 = var1_1.c.getItem();
                
                    
                    
                    if (!(v12 instanceof BannerItem)) ** GOTO lbl-1000
                
                
                    {
                        v20 = this.E.a();
                        if (!v20) ** GOTO lbl-1000
                    }
                    var1_1.b = new ClientTooltipComponentImpl(var1_1.c, var4_3);
                    return;
lbl-1000:
                    // 2 sources

                    {
                        v21 = var1_1.c.has(DataComponents.PROVIDES_BANNER_PATTERNS);
                    }
                    
                    if (!v21) break block78;
                
                    {
                        if (!this.E.a().booleanValue()) break block78;
                    }
                    v25 = new Object[2];
                    v25[1] = var16_9;
                    v25[0] = var1_1.c;
                    var1_1.b = ZkmStringPool.a("\u00fd", (Object)this, (Object)v25, (long)7062160592834965643L, (long)var2_2);
                    return;
                }
                
                if (var1_1.c.getItem() == Items.SHIELD) {
                }
                ** GOTO lbl131
            
                {
                    v31 = this.E.a();
                    if (!v31) ** GOTO lbl131
                }
                if (((BannerPatternLayers)var1_1.c.getOrDefault(DataComponents.BANNER_PATTERNS, (Object)BannerPatternLayers.EMPTY)).layers().isEmpty() != false) return;
                
                v32 = new Object[2];
                v32[1] = var1_1.c;
                v32[0] = var18_10;
                var1_1.b = ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)7102503055635312139L, (long)var2_2);
                return;
lbl131:
                // 2 sources

                v33 = this.G.a();
            
                
                
                if (v33 == false) return;
            
                v36 = new Object[2];
                v36[1] = var1_1.c;
                v36[0] = var12_7;
                v37 = ItemComponent3.a(v36);
            
                
                
                if (v37) break block79;
            
            
                {
                    if (var1_1.c.getItem() != Items.ENDER_CHEST) return;
                }
            }
            var23_14 = new ItemStack[27];
            v42 = new Object[3];
            v42[2] = var23_14;
            v42[1] = var1_1.c;
            v42[0] = var20_11;
            ItemComponent3.a(v42);
            var24_15 = new ClientTooltipComponentImpl2(var23_14);
            
            if (!this.I.a().booleanValue()) break block80;
        
            {
                if (var1_1.c.getItem() == Items.ENDER_CHEST) break block80;
            }
            v46 = new Object[2];
            v46[1] = var14_8;
            v46[0] = var1_1.c;
            v47 = new Object[2];
            v47[1] = ItemHelper9.a(v46);
            v47[0] = var6_4;
            var24_15.b = (int)ZkmStringPool.a("r", (Object)v47, (long)7067986821824072990L, (long)var2_2);
        }
        var1_1.b = var24_15;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        MapId mapId;
        long l;
        int n;
        int n2;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block39: {
            ItemStack itemStack;
            block40: {
                Object object;
                block38: {
                    guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                    Player player = (Player)objectArray[1];
                    itemStack = (ItemStack)objectArray[2];
                    n2 = (Integer)objectArray[3];
                    n = (Integer)objectArray[4];
                    l = (Long)objectArray[5];
                    long l2 = (l = J ^ l) ^ 0x79693FF8CB1CL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3544707391038144844L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)3607836353490328460L, (long)l);
                    if (callSite != null) return (boolean)object;
                
                    {
                        if (object == false) break block38;
                        object = this.B.a();
                    }
                    if (l <= 0L) return (boolean)object;
                    if (object == false) break block38;
                    object = this.D.a();
                    if (l <= 0L) return (boolean)object;
                    if (object == false) break block38;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l2;
                    objectArray2[1] = itemStack;
                    objectArray2[0] = player;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)3609757149027403683L, (long)l) != false) break block40;
                }
                object = false;
                return (boolean)object;
            }
            mapId = (MapId)itemStack.get(DataComponents.MAP_ID);
            
            if (itemStack.getItem() != Items.FILLED_MAP) return false;
        
            {
                if (mapId == null) return false;
                if (Tooltips.l.level != null) break block39;
                return false;
            }
        }
        MapItemSavedData mapItemSavedData = MapItem.getSavedData((MapId)mapId, (Level)Tooltips.l.level);
        
        if (mapItemSavedData == null) {
            return false;
        }
    
        MapRenderState mapRenderState = new MapRenderState();
        Tooltips.l.getMapRenderer().extractRenderState(mapId, mapItemSavedData, mapRenderState);
        guiGraphicsExtractor.pose().pushMatrix();
        guiGraphicsExtractor.pose().translate((float)n2, (float)n);
        guiGraphicsExtractor.pose().scale(0.125f, 0.125f);
        guiGraphicsExtractor.map(mapRenderState);
        guiGraphicsExtractor.pose().popMatrix();
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean b(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l = (Long)objectArray[2];
        l = J ^ l;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)2631819595860268283L, (long)l);
        while (n < 0) {
            block4: {
                
                if (l <= 0L) break block4;
                if (player.getInventory().getItem(n) == itemStack) {
                    return true;
                }
            
                ++n;
            }
            if (callSite == null) continue;
        }
        boolean bl = false;
        if (l < 0L) return bl;
        return bl;
    }

    private ClientTooltipComponentImpl a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l2 = (l = J ^ l) ^ 0x14D4C355F49EL;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        DyeColor dyeColor = (DyeColor)itemStack.getOrDefault(DataComponents.BASE_COLOR, (Object)DyeColor.WHITE);
        BannerPatternLayers bannerPatternLayers = (BannerPatternLayers)itemStack.getOrDefault(DataComponents.BANNER_PATTERNS, (Object)BannerPatternLayers.EMPTY);
        return new ClientTooltipComponentImpl(dyeColor, bannerPatternLayers, n, (short)n2, n3);
    }

    private ClientTooltipComponentImpl b(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = J ^ l) ^ 0x509CA5F34FEFL;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        BannerPatternLayers bannerPatternLayers = new BannerPatternLayers.Builder().add(((HolderSet)itemStack.get(DataComponents.PROVIDES_BANNER_PATTERNS)).get(0), DyeColor.WHITE).build();
        return new ClientTooltipComponentImpl(DyeColor.GRAY, bannerPatternLayers, n, (short)n2, n3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int a(Object[] var0) {
        block19: {
            var2_1 = (Long)var0[0];
            var1_2 = (IntState5)var0[1];
            var4_3 = (var2_1 = Tooltips.J ^ var2_1) ^ 51043199563012L;
            var6_4 = ZkmStringPool.a("r", (long)-8886616725875428143L, (long)var2_1);
            
            v0 = var1_2.d;
            if (var6_4 != null) return v0;
        
            {
                if (v0 != 0) break block19;
                ** if (var1_2.e != 0) goto lbl32
            }
lbl-1000:
            // 1 sources

            {
                if (var1_2.f == 0) {
                    return -1;
                }
            }
        }
        v7 = new Object[5];
        v7[4] = var4_3;
        v7[3] = 255;
        v7[2] = var1_2.f;
        v7[1] = var1_2.e;
        v7[0] = var1_2.d;
        v0 = IntState5.e(v7);
        return v0;
    }

    static {
        J = 57192461295275L;
        M = new HashMap(13);
        x = new Tooltips();
        y = new IntState5(15, 50, 25);
        z = -1;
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

