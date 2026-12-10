/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.IBaritone
 *  baritone.api.Settings
 *  baritone.api.event.events.PathEvent
 *  baritone.api.event.listener.AbstractGameEventListener
 *  baritone.api.event.listener.IGameEventListener
 *  baritone.api.pathing.goals.Goal
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.pathing.goals.GoalXZ
 *  baritone.api.process.ICustomGoalProcess
 *  baritone.api.process.IExploreProcess
 *  baritone.api.process.IMineProcess
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 */
package dev.boze.client.utils;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.event.events.PathEvent;
import baritone.api.event.listener.AbstractGameEventListener;
import baritone.api.event.listener.IGameEventListener;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IExploreProcess;
import baritone.api.process.IMineProcess;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.AbstractGameEventListenerImpl;
import dev.boze.client.utils.access.ClientAccessor26;
import dev.boze.client.utils.state.PathCalcState;
import dev.boze.client.utils.state.StringState9;
import java.awt.Color;
import java.lang.invoke.CallSite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class BlockHelper8 {
    private static AbstractGameEventListener a;
    public static volatile ClientAccessor26 b;
    private static final long c;

    private static IBaritone a(Object[] objectArray) {
        return BaritoneAPI.getProvider().getPrimaryBaritone();
    }

    private static Settings a(Object[] objectArray) {
        return BaritoneAPI.getSettings();
    }

    public static void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        BlockHelper8.a(new Object[0]).getCommandManager().execute(string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            ClientAccessor26 clientAccessor26 = (ClientAccessor26)objectArray[1];
            l = c ^ l;
            b = clientAccessor26;
            CallSite callSite = ZkmStringPool.a("r", (long)7241191541563496566L, (long)l);
            try {
                if (callSite == null) return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7354761029269726291L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)7354761029269726291L, (long)l);
                }
            }
            if (a == null) break block5;
            return;
        }
        a = new AbstractGameEventListenerImpl();
        BlockHelper8.a(new Object[0]).getGameEventHandler().registerEventListener((IGameEventListener)a);
    }

    public static PathCalcState a(Object[] objectArray) {
        PathEvent pathEvent = (PathEvent)objectArray[0];
        try {
            return PathCalcState.valueOf(pathEvent.name());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return PathCalcState.OTHER;
        }
    }

    public static void c(Object[] objectArray) {
        BlockHelper8.a(new Object[0]).getPathingBehavior().cancelEverything();
    }

    public static void d(Object[] objectArray) {
        BlockHelper8.a(new Object[0]).getPathingBehavior().forceCancel();
    }

    public static boolean a(Object[] objectArray) {
        return BlockHelper8.a(new Object[0]).getPathingBehavior().isPathing();
    }

    public static boolean b(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = c ^ l;
        try {
            bl = BlockHelper8.a(new Object[0]).getPathingBehavior().getGoal() != null;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)4074929565334731471L, (long)l);
        }
        return bl;
    }

    public static void e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l2 = (l = c ^ l) ^ 0x7030E12E4B91L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = new GoalXZ(n, n2);
        objectArray2[0] = l2;
        BlockHelper8.g(objectArray2);
    }

    public static void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x66FDC3D20B17L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = new GoalBlock(blockPos);
        objectArray2[0] = l2;
        BlockHelper8.g(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void g(Object[] objectArray) {
        Goal goal;
        block5: {
            long l = (Long)objectArray[0];
            goal = (Goal)objectArray[1];
            l = c ^ l;
            Goal goal2 = BlockHelper8.a(new Object[0]).getCustomGoalProcess().getGoal();
            CallSite callSite = ZkmStringPool.a("r", (long)-1384296564364799806L, (long)l);
            try {
                if (callSite == null) return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1250521867131245337L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-1250521867131245337L, (long)l);
                }
            }
            if (!goal.equals((Object)goal2)) break block5;
            return;
        }
        BlockHelper8.a(new Object[0]).getCustomGoalProcess().setGoalAndPath(goal);
    }

    public static boolean c(Object[] objectArray) {
        return BlockHelper8.a(new Object[0]).getPathingControlManager().mostRecentInControl().map(iBaritoneProcess -> iBaritoneProcess instanceof ICustomGoalProcess).orElse(false);
    }

    public static boolean d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = c ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7942593295936688690L, (long)l);
        try {
            bl = BlockHelper8.a(new Object[0]).getPathingControlManager().mostRecentInControl().map(iBaritoneProcess -> iBaritoneProcess instanceof IMineProcess).orElse(false);
            if (ZkmStringPool.a("r", (long)7794158295048632226L, (long)l) != false) {
                ZkmStringPool.a("r", (Object)new String[2], (long)7951587316870000912L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7806286139689676311L, (long)l);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-7603542237084947855L, (long)l);
            try {
                bl = BlockHelper8.a(new Object[0]).getPathingControlManager().mostRecentInControl().map(iBaritoneProcess -> iBaritoneProcess instanceof IExploreProcess).orElse(false);
                if (callSite != null) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-7775895791802395052L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-7775895791802395052L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-7752557844131328031L, (long)l) == false ? 1 : 0) != 0, (long)-7730749757160974793L, (long)l);
            }
        }
        return bl;
    }

    public static void h(Object[] objectArray) {
        Block[] blockArray = (Block[])objectArray[0];
        BlockHelper8.a(new Object[0]).getPathingBehavior().cancelEverything();
        BlockHelper8.a(new Object[0]).getMineProcess().mine(blockArray);
    }

    public static boolean f(Object[] objectArray) {
        return (Boolean)BlockHelper8.a((Object[])new Object[0]).mineScanDroppedItems.value;
    }

    public static void i(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mineScanDroppedItems.value = bl;
    }

    public static boolean g(Object[] objectArray) {
        return (Boolean)BlockHelper8.a((Object[])new Object[0]).assumeWalkOnWater.value;
    }

    public static void j(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).assumeWalkOnWater.value = bl;
    }

    public static boolean h(Object[] objectArray) {
        return (Boolean)BlockHelper8.a((Object[])new Object[0]).assumeWalkOnLava.value;
    }

    public static void k(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).assumeWalkOnLava.value = bl;
    }

    public static boolean i(Object[] objectArray) {
        return (Boolean)BlockHelper8.a((Object[])new Object[0]).censorCoordinates.value;
    }

    public static void l(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).chatControl.value = bl;
    }

    public static void m(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).chatControlAnyway.value = bl;
    }

    public static void n(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).legitMine.value = bl;
    }

    public static void o(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).backfill.value = bl;
    }

    public static void p(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowBreak.value = bl;
    }

    public static void q(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowPlace.value = bl;
    }

    public static void r(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowSprint.value = bl;
    }

    public static void s(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowParkour.value = bl;
    }

    public static void t(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowParkourPlace.value = bl;
    }

    public static void u(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).blockPlacementPenalty.value = d;
    }

    public static void v(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).costHeuristic.value = d;
    }

    public static void w(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderCachedChunks.value = bl;
    }

    public static void x(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).cachedChunksOpacity.value = Float.valueOf(f);
    }

    public static void y(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).avoidance.value = bl;
    }

    public static void z(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).followRadius.value = n;
    }

    public static void A(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraConserveFireworks.value = bl;
    }

    public static void B(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraFireworkSpeed.value = d;
    }

    public static void C(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraPredictTerrain.value = bl;
    }

    public static void D(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraAutoJump.value = bl;
    }

    public static void E(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraNetherSeed.value = l;
    }

    public static void F(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowPlaceInFluidsSource.value = bl;
    }

    public static void G(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowPlaceInFluidsFlow.value = bl;
    }

    public static void H(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowInventory.value = bl;
    }

    public static void I(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).inventoryMoveOnlyIfStationary.value = bl;
    }

    public static void J(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).assumeExternalAutoTool.value = bl;
    }

    public static void K(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).autoTool.value = bl;
    }

    public static void L(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).strictLiquidCheck.value = bl;
    }

    public static void M(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowWaterBucketFall.value = bl;
    }

    public static void N(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).assumeStep.value = bl;
    }

    public static void O(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).assumeSafeWalk.value = bl;
    }

    public static void P(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowJumpAtBuildLimit.value = bl;
    }

    public static void Q(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowParkourAscend.value = bl;
    }

    public static void R(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowDiagonalDescend.value = bl;
    }

    public static void S(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowDiagonalAscend.value = bl;
    }

    public static void T(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowDownward.value = bl;
    }

    public static void U(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildIgnoreExisting.value = bl;
    }

    public static void V(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildIgnoreDirection.value = bl;
    }

    public static void W(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).avoidUpdatingFallingBlocks.value = bl;
    }

    public static void X(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowVines.value = bl;
    }

    public static void Y(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowWalkOnBottomSlab.value = bl;
    }

    public static void Z(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).considerPotionEffects.value = bl;
    }

    public static void aa(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).sprintAscends.value = bl;
    }

    public static void ab(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).overshootTraverse.value = bl;
    }

    public static void ac(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pauseMiningForFallingBlocks.value = bl;
    }

    public static void ad(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).rightClickContainerOnArrival.value = bl;
    }

    public static void ae(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).enterPortal.value = bl;
    }

    public static void af(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).minimumImprovementRepropagation.value = bl;
    }

    public static void ag(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).cutoffAtLoadBoundary.value = bl;
    }

    public static void ah(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowOvershootDiagonalDescend.value = bl;
    }

    public static void ai(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).simplifyUnloadedYCoord.value = bl;
    }

    public static void aj(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).repackOnAnyBlockChange.value = bl;
    }

    public static void ak(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).slowPath.value = bl;
    }

    public static void al(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).logAsToast.value = bl;
    }

    public static void am(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).chatDebug.value = bl;
    }

    public static void an(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderPath.value = bl;
    }

    public static void ao(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderPathAsLine.value = bl;
    }

    public static void ap(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderGoal.value = bl;
    }

    public static void aq(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderGoalAnimated.value = bl;
    }

    public static void ar(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderSelectionBoxes.value = bl;
    }

    public static void as(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderGoalIgnoreDepth.value = bl;
    }

    public static void at(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderGoalXZBeacon.value = bl;
    }

    public static void au(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderSelectionBoxesIgnoreDepth.value = bl;
    }

    public static void av(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderPathIgnoreDepth.value = bl;
    }

    public static void aw(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).fadePath.value = bl;
    }

    public static void ax(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).freeLook.value = bl;
    }

    public static void ay(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).blockFreeLook.value = bl;
    }

    public static void az(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraFreeLook.value = bl;
    }

    public static void aA(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).smoothLook.value = bl;
    }

    public static void aB(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraSmoothLook.value = bl;
    }

    public static void aC(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).remainWithExistingLookDirection.value = bl;
    }

    public static void aD(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).antiCheatCompatibility.value = bl;
    }

    public static void aE(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathThroughCachedOnly.value = bl;
    }

    public static void aF(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).sprintInWater.value = bl;
    }

    public static void aG(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).blacklistClosestOnFailure.value = bl;
    }

    public static void aH(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).prefixControl.value = bl;
    }

    public static void aI(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).shortBaritonePrefix.value = bl;
    }

    public static void aJ(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).useMessageTag.value = bl;
    }

    public static void aK(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).echoCommands.value = bl;
    }

    public static void aL(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).censorCoordinates.value = bl;
    }

    public static void aM(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).censorRanCommands.value = bl;
    }

    public static void aN(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).itemSaver.value = bl;
    }

    public static void aO(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).preferSilkTouch.value = bl;
    }

    public static void aP(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).walkWhileBreaking.value = bl;
    }

    public static void aQ(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).splicePath.value = bl;
    }

    public static void aR(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowOnlyExposedOres.value = bl;
    }

    public static void aS(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).exploreForBlocks.value = bl;
    }

    public static void aT(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).replantCrops.value = bl;
    }

    public static void aU(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).replantNetherWart.value = bl;
    }

    public static void aV(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).extendCacheOnThreshold.value = bl;
    }

    public static void aW(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildInLayers.value = bl;
    }

    public static void aX(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).layerOrder.value = bl;
    }

    public static void aY(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).skipFailedLayers.value = bl;
    }

    public static void aZ(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildOnlySelection.value = bl;
    }

    public static void a0(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildRepeatSneaky.value = bl;
    }

    public static void a1(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).breakFromAbove.value = bl;
    }

    public static void a2(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).goalBreakFromAbove.value = bl;
    }

    public static void a3(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mapArtMode.value = bl;
    }

    public static void a4(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).okIfWater.value = bl;
    }

    public static void a5(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).schematicOrientationX.value = bl;
    }

    public static void a6(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).schematicOrientationY.value = bl;
    }

    public static void a7(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).schematicOrientationZ.value = bl;
    }

    public static void a8(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).distanceTrim.value = bl;
    }

    public static void a9(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).cancelOnGoalInvalidation.value = bl;
    }

    public static void a_(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).disconnectOnArrival.value = bl;
    }

    public static void ba(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).legitMineIncludeDiagonals.value = bl;
    }

    public static void bb(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).forceInternalMining.value = bl;
    }

    public static void bc(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).internalMiningAirException.value = bl;
    }

    public static void bd(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).disableCompletionCheck.value = bl;
    }

    public static void be(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).verboseCommandExceptions.value = bl;
    }

    public static void bf(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderSelection.value = bl;
    }

    public static void bg(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderSelectionIgnoreDepth.value = bl;
    }

    public static void bh(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).renderSelectionCorners.value = bl;
    }

    public static void bi(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).useSwordToMine.value = bl;
    }

    public static void bj(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).desktopNotifications.value = bl;
    }

    public static void bk(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).notificationOnPathComplete.value = bl;
    }

    public static void bl(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).notificationOnFarmFail.value = bl;
    }

    public static void bm(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).notificationOnBuildFinished.value = bl;
    }

    public static void bn(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).notificationOnExploreFinished.value = bl;
    }

    public static void bo(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).notificationOnMineFail.value = bl;
    }

    public static void bp(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraRenderRaytraces.value = bl;
    }

    public static void bq(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraRenderHitboxRaytraces.value = bl;
    }

    public static void br(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraRenderSimulation.value = bl;
    }

    public static void bs(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraAutoSwap.value = bl;
    }

    public static void bt(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraAllowEmergencyLand.value = bl;
    }

    public static void bu(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraAllowLandOnNetherFortress.value = bl;
    }

    public static void bv(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraTermsAccepted.value = bl;
    }

    public static void bw(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraChatSpam.value = bl;
    }

    public static void bx(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).ticksBetweenInventoryMoves.value = n;
    }

    public static void by(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).rightClickSpeed.value = n;
    }

    public static void bz(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).blockBreakSpeed.value = n;
    }

    public static void bA(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathingMaxChunkBorderFetch.value = n;
    }

    public static void bB(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mobSpawnerAvoidanceRadius.value = n;
    }

    public static void bC(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mobAvoidanceRadius.value = n;
    }

    public static void bD(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).costVerificationLookahead.value = n;
    }

    public static void bE(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathCutoffMinimumLength.value = n;
    }

    public static void bF(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).planningTickLookahead.value = n;
    }

    public static void bG(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathingMapDefaultSize.value = n;
    }

    public static void bH(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxFallHeightNoWater.value = n;
    }

    public static void bI(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxFallHeightBucket.value = n;
    }

    public static void bJ(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).movementTimeoutTicks.value = n;
    }

    public static void bK(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).chunkPackerQueueMaxSize.value = n;
    }

    public static void bL(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).smoothLookTicks.value = n;
    }

    public static void bM(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).itemSaverThreshold.value = n;
    }

    public static void bN(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxPathHistoryLength.value = n;
    }

    public static void bO(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathHistoryCutoffAmount.value = n;
    }

    public static void bP(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mineGoalUpdateInterval.value = n;
    }

    public static void bQ(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxCachedWorldScanCount.value = n;
    }

    public static void bR(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mineMaxOreLocationsCount.value = n;
    }

    public static void bS(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).minYLevelWhileMining.value = n;
    }

    public static void bT(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxYLevelWhileMining.value = n;
    }

    public static void bU(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).allowOnlyExposedOresDistance.value = n;
    }

    public static void bV(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).worldExploringChunkOffset.value = n;
    }

    public static void bW(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).exploreChunkSetMinimumSize.value = n;
    }

    public static void bX(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).exploreMaintainY.value = n;
    }

    public static void bY(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).farmMaxScanSize.value = n;
    }

    public static void bZ(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).layerHeight.value = n;
    }

    public static void b0(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).startAtLayer.value = n;
    }

    public static void b1(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildRepeatCount.value = n;
    }

    public static void b2(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).incorrectSize.value = n;
    }

    public static void b3(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).builderTickScanRadius.value = n;
    }

    public static void b4(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).axisHeight.value = n;
    }

    public static void b5(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).legitMineYLevel.value = n;
    }

    public static void b6(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).followTargetMaxDistance.value = n;
    }

    public static void b7(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraSimulationTicks.value = n;
    }

    public static void b8(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraPitchRange.value = n;
    }

    public static void b9(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraFireworkSetbackUseDelay.value = n;
    }

    public static void b_(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraMinimumDurability.value = n;
    }

    public static void ca(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraMinFireworksBeforeLanding.value = n;
    }

    public static void cb(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraCacheCullDistance.value = n;
    }

    public static void cc(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).blockBreakAdditionalPenalty.value = d;
    }

    public static void cd(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).jumpPenalty.value = d;
    }

    public static void ce(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).walkOnWaterOnePenalty.value = d;
    }

    public static void cf(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).avoidBreakingMultiplier.value = d;
    }

    public static void cg(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).randomLooking113.value = d;
    }

    public static void ch(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).blockReachDistance.value = Float.valueOf(f);
    }

    public static void ci(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).randomLooking.value = d;
    }

    public static void cj(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).backtrackCostFavoringCoefficient.value = d;
    }

    public static void ck(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mobSpawnerAvoidanceCoefficient.value = d;
    }

    public static void cl(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mobAvoidanceCoefficient.value = d;
    }

    public static void cm(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).maxCostIncrease.value = d;
    }

    public static void cn(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).pathCutoffFactor.value = d;
    }

    public static void co(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).pathingMapLoadFactor.value = Float.valueOf(f);
    }

    public static void cp(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).breakCorrectBlockPenaltyMultiplier.value = d;
    }

    public static void cq(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).placeIncorrectBlockPenaltyMultiplier.value = d;
    }

    public static void cr(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).followOffsetDistance.value = d;
    }

    public static void cs(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).followOffsetDirection.value = Float.valueOf(f);
    }

    public static void ct(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).yLevelBoxSize.value = d;
    }

    public static void cu(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).selectionOpacity.value = Float.valueOf(f);
    }

    public static void cv(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).selectionLineWidth.value = Float.valueOf(f);
    }

    public static void cw(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).pathRenderLineWidthPixels.value = Float.valueOf(f);
    }

    public static void cx(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        BlockHelper8.a((Object[])new Object[0]).goalRenderLineWidthPixels.value = Float.valueOf(f);
    }

    public static void cy(Object[] objectArray) {
        double d = (Double)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraMinimumAvoidance.value = d;
    }

    public static void cz(Object[] objectArray) {
        Rotation rotation = (Rotation)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildSchematicRotation.value = rotation;
    }

    public static void cA(Object[] objectArray) {
        Mirror mirror = (Mirror)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).buildSchematicMirror.value = mirror;
    }

    public static void cB(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).primaryTimeoutMS.value = l;
    }

    public static void cC(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).failureTimeoutMS.value = l;
    }

    public static void cD(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).planAheadPrimaryTimeoutMS.value = l;
    }

    public static void cE(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).planAheadFailureTimeoutMS.value = l;
    }

    public static void cF(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).slowPathTimeDelayMS.value = l;
    }

    public static void cG(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).slowPathTimeoutMS.value = l;
    }

    public static void cH(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).mineDropLoiterDurationMSThanksLouca.value = l;
    }

    public static void cI(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).cachedChunksExpirySeconds.value = l;
    }

    public static void cJ(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockHelper8.a((Object[])new Object[0]).elytraTimeBetweenCacheCullSecs.value = l;
    }

    private static Color a(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x478796B0286FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        return new Color(stringState9.b.a((Object[])objectArray2).d, stringState9.b.a((Object[])objectArray3).e, stringState9.b.a((Object[])objectArray4).f, (int)(stringState9.c * 255.0f));
    }

    public static void cK(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x6AC8B33BB20AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorCurrentPath.value = BlockHelper8.a(objectArray2);
    }

    public static void cL(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x4791538FB3C8L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorNextPath.value = BlockHelper8.a(objectArray2);
    }

    public static void cM(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x1FF0DF372011L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorBlocksToBreak.value = BlockHelper8.a(objectArray2);
    }

    public static void cN(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x44FF3EE8D66CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorBlocksToPlace.value = BlockHelper8.a(objectArray2);
    }

    public static void cO(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x545E10693497L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorBlocksToWalkInto.value = BlockHelper8.a(objectArray2);
    }

    public static void cP(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x438A678170E5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorBestPathSoFar.value = BlockHelper8.a(objectArray2);
    }

    public static void cQ(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x4EBB8ED91228L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorMostRecentConsidered.value = BlockHelper8.a(objectArray2);
    }

    public static void cR(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x6D5BAE747B7AL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorGoalBox.value = BlockHelper8.a(objectArray2);
    }

    public static void cS(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x700931B425B7L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorInvertedGoalBox.value = BlockHelper8.a(objectArray2);
    }

    public static void cT(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x6AD08402666FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorSelection.value = BlockHelper8.a(objectArray2);
    }

    public static void cU(Object[] objectArray) {
        StringState9 stringState9 = (StringState9)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x2095C4108281L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorSelectionPos1.value = BlockHelper8.a(objectArray2);
    }

    public static void cV(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringState9 stringState9 = (StringState9)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x42E268F2D5B6L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = stringState9;
        BlockHelper8.a((Object[])new Object[0]).colorSelectionPos2.value = BlockHelper8.a(objectArray2);
    }

    public static void cW(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        BlockHelper8.a((Object[])new Object[0]).buildRepeat.value = new Vec3i(n, n2, n3);
    }

    static {
        c = 118824399010753L;
    }
}

