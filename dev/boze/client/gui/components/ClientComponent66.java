/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder2;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.BooleanState;
import dev.boze.client.utils.state.BooleanState2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState15;
import dev.boze.client.utils.state.ModuleState17;
import dev.boze.client.utils.state.ModuleState20;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent66
implements MinecraftAccessor {
    public final ElytraFly a;
    private static final long Y = 36397065222478L;

    public ClientComponent66(ElytraFly elytraFly) {
        this.a = elytraFly;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    public void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    public boolean a(Object[] objectArray) {
        ModuleState17 moduleState17 = (ModuleState17)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        SingletonHolder5 singletonHolder5 = (SingletonHolder5)objectArray[1];
    }

    public void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        PlayerHelper3 playerHelper3 = (PlayerHelper3)objectArray[1];
    }

    public void e(Object[] objectArray) {
        PlayerHelper2 playerHelper2 = (PlayerHelper2)objectArray[0];
    }

    public boolean b(Object[] objectArray) {
        ModuleState20 moduleState20 = (ModuleState20)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState20 moduleState20 = (ModuleState20)objectArray[1];
    }

    public void g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState11 moduleState11 = (ModuleState11)objectArray[1];
    }

    public boolean c(Object[] objectArray) {
        return false;
    }

    public void h(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    public void i(Object[] objectArray) {
        ModuleState10 moduleState10 = (ModuleState10)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void j(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ClientComponent5 clientComponent5 = (ClientComponent5)objectArray[1];
    }

    public boolean d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return false;
    }

    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        ModuleState15 moduleState15 = (ModuleState15)objectArray[1];
    }

    public void l(Object[] objectArray) {
        BooleanState booleanState = (BooleanState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void m(Object[] objectArray) {
        KeyRepeatState keyRepeatState = (KeyRepeatState)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void n(Object[] objectArray) {
        BooleanState2 booleanState2 = (BooleanState2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void o(Object[] objectArray) {
        SingletonHolder2 singletonHolder2 = (SingletonHolder2)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void p(Object[] objectArray) {
        ClientComponent8 clientComponent8 = (ClientComponent8)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        AABB aABB = (AABB)objectArray[1];
        l = Y ^ l;
        
        if (ClientComponent66.l.level == null) {
            return false;
        }
    
        return BlockPos.betweenClosedStream((AABB)aABB).anyMatch(blockPos -> ClientComponent66.l.level.getBlockState(blockPos).is((Object)Blocks.COBWEB));
    }

    static {
        long l = Y ^ 0x72C7381BFF5L;
        if (ZkmStringPool.a("r", (long)159737260098662225L, (long)l) == false) {
            ZkmStringPool.a("r", (int)41, (long)269786099956216663L, (long)l);
        }
    }
}

