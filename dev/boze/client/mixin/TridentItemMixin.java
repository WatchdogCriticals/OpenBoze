/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.TridentItem
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Constant
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.ModifyConstant
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package dev.boze.client.mixin;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.TridentPlus;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value={TridentItem.class})
public class TridentItemMixin {
    private static final long a = 79361943277192L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @ModifyArgs(method={"releaseUsing"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;push(DDD)V"))
    private void modifyVelocity(Args args) {
        boolean bl;
        double d;
        long l;
        block11: {
            block10: {
                double d2;
                l = a ^ 0x73D9A2A44363L;
                long l2 = l ^ 0x16311B353D52L;
                
                d2 = ZkmStringPool.a("\u00fd", (Object)TridentPlus.x, (Object)new Object[0], (long)5437215639518864105L, (long)l) != false ? TridentPlus.x.y.a(new Object[0]) : 1.0;
            
                d = d2;
                
                if (ZkmStringPool.a("\u00fd", (Object)TridentPlus.x, (Object)new Object[0], (long)5437215639518864105L, (long)l) == false) break block10;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    if (!TridentPlus.x.C.a(new Object[0]).d(objectArray)) break block10;
                }
                bl = true;
                break block11;
            }
            bl = false;
        }
        boolean bl2 = bl;
        
        if (bl2) {
            args.set(0, (Object)(-Minecraft.getInstance().player.getDeltaMovement().x));
            args.set(1, (Object)(-Minecraft.getInstance().player.getDeltaMovement().y));
            args.set(2, (Object)(-Minecraft.getInstance().player.getDeltaMovement().z));
            return;
        }
    
        args.set(0, (Object)((Double)args.get(0) * d));
        args.set(1, (Object)((Double)args.get(1) * d));
        args.set(2, (Object)((Double)args.get(2) * d));
    }

    @ModifyConstant(method={"releaseUsing"}, constant={@Constant(intValue=10)})
    public int modifyDelay(int n) {
        int n2;
        long l = a ^ 0x784C99588E2DL;
        
        n2 = ZkmStringPool.a("\u00fd", (Object)TridentPlus.x, (Object)new Object[0], (long)-8774466435083358297L, (long)l) != false ? 0 : n;
    
        return n2;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"use"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean isInWaterUse(Player player) {
        long l;
        block8: {
            l = a ^ 0x4278BF59C71CL;
            if (ZkmStringPool.a("\u00fd", (Object)TridentPlus.x, (Object)new Object[0], (long)-3527462618442373482L, (long)l) == false) break block8;
            
            if (TridentPlus.x.z.a() != false) return true;
        
        }
        if (!player.isInWaterOrRain()) return false;
        return true;
        {
            catch (MatchException matchException) {
                
                throw ZkmStringPool.a("r", (Object)matchException, (long)-3599049003678838998L, (long)l);
            
            }
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"releaseUsing"}, at=@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;isInWaterOrRain()Z"))
    private boolean isInWaterPostUse(Player player) {
        long l;
        block8: {
            l = a ^ 0x38DC827B036FL;
            if (ZkmStringPool.a("\u00fd", (Object)TridentPlus.x, (Object)new Object[0], (long)826575270065939173L, (long)l) == false) break block8;
            
            if (TridentPlus.x.z.a() != false) return true;
        
        }
        if (!player.isInWaterOrRain()) return false;
        return true;
        {
            catch (MatchException matchException) {
                
                throw ZkmStringPool.a("r", (Object)matchException, (long)756289571949185881L, (long)l);
            
            }
        }
    }
}

