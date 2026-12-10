/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.client.player.RemotePlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.utils;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.UUID;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class RemotePlayerSubclass
extends RemotePlayer
implements MinecraftAccessor {
    public boolean a;
    private static final long k = 10769613212647L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RemotePlayerSubclass(int n, Player player, int n2, String string, float f, char c, boolean bl) {
        long l;
        block13: {
            block11: {
                block12: {
                    l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)c << 48 >>> 48) ^ k;
                    long l2 = l ^ 0x29A41D04BCA1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)5654671382883227522L, (long)l);
                    super(RemotePlayerSubclass.l.level, new GameProfile(UUID.randomUUID(), string));
                    CallSite callSite2 = callSite;
                    
                    this.a = false;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    this.setId(ClientComponent88.a(objectArray));
                    super.copyPosition((Entity)player);
                    this.yRotO = this.getYRot();
                    this.xRotO = this.getXRot();
                    this.yHeadRotO = this.yHeadRot = player.yHeadRot;
                    this.yBodyRotO = this.yBodyRot = player.yBodyRot;
                    this.getAttributes().assignAllValues(player.getAttributes());
                    this.setPose(player.getPose());
                    this.swimAmount = player.swimAmount;
                    this.swimAmountO = player.swimAmountO;
                    if (callSite2 == false) break block11;
                
                    {
                        if (!(f <= 20.0f)) break block12;
                    }
                    this.setHealth(f);
                    break block13;
                }
                this.setHealth(f);
            }
            this.setAbsorptionAmount(f - 20.0f);
        }
        
        if (!bl) return;
        this.getInventory().replaceWith(player.getInventory());
        return;
    
    }

    public void a(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        super.copyPosition((Entity)player);
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
        this.yHeadRotO = this.yHeadRot = player.yHeadRot;
        this.yBodyRotO = this.yBodyRot = player.yBodyRot;
    }

    public void b(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        this.setYRot(player.getYRot());
        this.setXRot(player.getXRot());
        this.yRotO = player.yRotO;
        this.xRotO = player.xRotO;
        this.yHeadRot = player.yHeadRot;
        this.yHeadRotO = player.yHeadRotO;
        this.yBodyRot = player.yBodyRot;
        this.yBodyRotO = player.yBodyRotO;
    }

    public void c(Object[] objectArray) {
        this.unsetRemoved();
        RemotePlayerSubclass.l.level.addEntity((Entity)this);
    }

    public void d() {
        RemotePlayerSubclass.l.level.removeEntity(this.getId(), Entity.RemovalReason.DISCARDED);
        this.setRemoved(Entity.RemovalReason.DISCARDED);
    }

    static {
        long l = k ^ 0x499AE8450B07L;
        if (ZkmStringPool.a("r", (long)4945868170826702168L, (long)l) == false) {
            ZkmStringPool.a("r", (boolean)true, (long)5077456955584265141L, (long)l);
        }
    }
}

