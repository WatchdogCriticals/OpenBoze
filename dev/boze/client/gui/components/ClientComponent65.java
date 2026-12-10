/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket
 */
package dev.boze.client.gui.components;

import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.systems.modules.movement.BoatFly;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState21;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class ClientComponent65
implements MinecraftAccessor {
    public final BoatFly a;

    public ClientComponent65(BoatFly boatFly) {
        this.a = boatFly;
    }

    public abstract void a(Object[] var1);

    public abstract void b(Object[] var1);

    public abstract void c(Object[] var1);

    public abstract void d(Object[] var1);

    public void e(Object[] objectArray) {
        ModuleState21 moduleState21 = (ModuleState21)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        SingletonHolder5 singletonHolder5 = (SingletonHolder5)objectArray[1];
    }

    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return false;
    }

    public boolean b(Object[] objectArray) {
        return false;
    }

    public boolean c(Object[] objectArray) {
        ClientboundMoveVehiclePacket clientboundMoveVehiclePacket = (ClientboundMoveVehiclePacket)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return false;
    }

    public void g(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
    }
}

