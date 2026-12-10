/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerTabOverlay
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.player.PlayerSkin
 *  net.minecraft.world.scores.Objective
 *  net.minecraft.world.scores.Scoreboard
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.misc.BetterTab;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={PlayerTabOverlay.class})
public abstract class PlayerListHudMixin {
    @Shadow
    @Final
    private Minecraft minecraft;
    private static final long a = 110911586258366L;
    private static final Map d = new HashMap(13);

    @ModifyConstant(constant={@Constant(longValue=80L)}, method={"getPlayerInfos"})
    private long modifyCount(long l) {
        long l2;
        long l3 = a ^ 0x52B9ABC35643L;
        
        l2 = ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)2117487061548938495L, (long)l3) != false ? (long)BetterTab.x.y.a(new Object[0]).intValue() : l;
    
        return l2;
    }

    @Inject(method={"getNameForDisplay"}, at={@At(value="HEAD")}, cancellable=true)
    public void getPlayerName(PlayerInfo playerInfo, CallbackInfoReturnable callbackInfoReturnable) {
        long l = a ^ 0x78E8575C0FA6L;
        long l2 = l ^ 0x2AD12CF288BL;
        
        if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)4938189374362971418L, (long)l) != false) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = playerInfo;
            callbackInfoReturnable.setReturnValue((Object)ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)objectArray, (long)5135181151485688486L, (long)l));
        }
    
    }

    @Inject(method={"extractRenderState"}, at={@At(value="HEAD")})
    private void render$HEAD(GuiGraphicsExtractor guiGraphicsExtractor, int n, Scoreboard scoreboard, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x56FAC647DE37L;
        
        if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)-7703733717208351605L, (long)l) != false) {
            guiGraphicsExtractor.pose().pushMatrix();
            guiGraphicsExtractor.pose().scale(BetterTab.x.A.a(new Object[0]).floatValue(), BetterTab.x.A.a(new Object[0]).floatValue());
        }
    
    }

    @Inject(method={"extractRenderState"}, at={@At(value="TAIL")})
    private void render$TAIL(GuiGraphicsExtractor guiGraphicsExtractor, int n, Scoreboard scoreboard, Objective objective, CallbackInfo callbackInfo) {
        long l = a ^ 0x5F48FCF5905DL;
        
        if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)-2630983225414323487L, (long)l) != false) {
            guiGraphicsExtractor.pose().popMatrix();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArg(method={"extractRenderState"}, at=@At(value="INVOKE", target="Ljava/lang/Math;min(II)I"), index=0)
    private int modifyWidth(int n) {
        int n2;
        block5: {
            long l = a ^ 0x16D8BA8B2BD4L;
            
            if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)6986656570987006312L, (long)l) == false) break block5;
        
            {
                if (!BetterTab.x.B.a().booleanValue()) break block5;
            }
            n2 = n + 30;
            return n2;
        }
        n2 = n;
        return n2;
    }

    @ModifyConstant(constant={@Constant(intValue=20)}, method={"extractRenderState"})
    private int modifyHeight(int n) {
        int n2;
        long l = a ^ 0x73DEFB5A2C56L;
        
        n2 = ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)7455693945247715050L, (long)l) != false ? BetterTab.x.z.a(new Object[0]) : n;
    
        return n2;
    }

    @Inject(method={"extractPingIcon"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderLatencyIcon(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, int n3, PlayerInfo playerInfo, CallbackInfo callbackInfo) {
        block6: {
            int n4;
            int n5;
            Font font;
            block8: {
                long l;
                block7: {
                    l = a ^ 0x468C2392E726L;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)BetterTab.x, (Object)new Object[0], (long)-6050648260697291366L, (long)l) == false || !BetterTab.x.B.a().booleanValue()) break block6;
                
                    Minecraft minecraft = Minecraft.getInstance();
                    font = minecraft.font;
                    n5 = Mth.clamp((int)playerInfo.getLatency(), (int)0, (int)9999);
                    
                    if (n5 >= 150) break block7;
                    n4 = 59760;
                    break block8;
                
                }
                
                n4 = n5 < 300 ? 15192096 : 14107192;
            
            }
            int n6 = n4;
            String string = n5 + "ms";
            guiGraphicsExtractor.text(font, string, n2 + n - font.width(string), n3, n6);
            callbackInfo.cancel();
        }
    }

    /*
     * Exception decompiling
     */
    @Redirect(method={"extractRenderState"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/multiplayer/PlayerInfo;getSkin()Lnet/minecraft/world/entity/player/PlayerSkin;"))
    private PlayerSkin onGetSkinTexture(PlayerInfo var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

