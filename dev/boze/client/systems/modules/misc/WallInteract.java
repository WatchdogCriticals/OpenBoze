/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Position
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper3;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class WallInteract
extends Module {
    public static final WallInteract x;
    private static final long y;
    private static final Map B;

    public WallInteract() {
        long l = y ^ 0x6E2B68B732A3L;
        long l2 = l ^ 0x71DA340160D6L;
        super("WallInteract", "Interact with block entities through walls", HudGraphMode.Misc, l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper3 playerHelper3) {
        boolean bl;
        long l = y ^ 0x763DF9EE4682L;
        long l2 = l ^ 0x7C219ED3C450L;
        CallSite callSite = ZkmStringPool.a("r", (long)-3311585452165591003L, (long)l);
        
        bl = WallInteract.l.player.isShiftKeyDown();
    
        {
            if (bl) return;
        }
        if (!WallInteract.l.options.keyUse.isDown()) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        CallSite callSite2 = ZkmStringPool.a("r", (Object)objectArray, (long)-3347343886063066677L, (long)l);
        reference var9_6 = (callSite2 + 2.0) * (callSite2 + 2.0);
        Vec3 vec3 = WallInteract.l.player.getEyePosition();
        BlockPos blockPos = BlockPos.containing((Position)WallInteract.l.player.pick((double)callSite2, WallInteract.l.getDeltaTracker().getGameTimeDeltaPartialTick(true), false).getLocation());
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        Vec3 vec32 = new Vec3(0.0, 0.0, 0.1).xRot(-((float)Math.toRadians(WallInteract.l.player.getXRot()))).yRot(-((float)Math.toRadians(WallInteract.l.player.getYRot())));
        Vec3 vec33 = WallInteract.l.player.getEyePosition(WallInteract.l.getDeltaTracker().getGameTimeDeltaPartialTick(true));
        int n = 1;
        while ((double)n < callSite2 * 10.0) {
            hashSet.add(BlockPos.containing((Position)vec33.add(vec32.scale((double)n))));
            ++n;
        }
        BlockEntity blockEntity = null;
        Vec3 vec34 = null;
        double d = Double.MAX_VALUE;
        for (BlockEntity blockEntity2 : ClientComponent153.a(new Object[0])) {
            BlockPos blockPos2 = blockEntity2.getBlockPos();
            double d2 = blockPos2.distToCenterSqr((Position)vec3);
            
            double d3;
            
            d3 = d2 == var9_6 ? 0 : (d2 > var9_6 ? 1 : -1);
        
            if (d3 > 0) {
                continue;
            }
        
            
            if (blockPos2.equals((Object)blockPos)) {
                return;
            }
        
            if (!hashSet.contains(blockPos2)) continue;
            double d4 = Math.sqrt(d2);
            
            if (!(d4 < d)) continue;
        
            blockEntity = blockEntity2;
            vec34 = new Vec3((double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 0.5, (double)blockPos2.getZ() + 0.5);
            d = d4;
        }
        
        if (blockEntity == null) return;
        WallInteract.l.gameMode.useItemOn(WallInteract.l.player, InteractionHand.MAIN_HAND, new BlockHitResult(vec34, Direction.UP, blockEntity.getBlockPos(), true));
        return;
    
    }

    static {
        y = 114581373293497L;
        B = new HashMap(13);
        x = new WallInteract();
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

