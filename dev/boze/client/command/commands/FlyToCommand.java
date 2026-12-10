/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.command.arguments.PlayerArgument;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent147;
import dev.boze.client.gui.components.ClientComponent148;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.systems.modules.movement.Jesus;
import dev.boze.client.systems.modules.movement.NoFall;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.VectorHelper9;
import dev.boze.client.utils.data.ClientData46;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.phys.Vec3;

public class FlyToCommand
extends ClientComponent4 {
    private ClientComponent147 f;
    private boolean g;
    private boolean h;
    private VectorHelper9 i = null;
    private static final long k = 1853832094382L;
    private static final Map o = new HashMap(13);

    public FlyToCommand() {
        super("flyto", "FlyTo", "Flies to specified location", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = IntegerArgumentType.integer();
        objectArray2[0] = "X";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "Y";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = IntegerArgumentType.integer();
        objectArray4[0] = "Z";
        literalArgumentBuilder.then(FlyToCommand.a(objectArray2).then(FlyToCommand.a(objectArray3).then(FlyToCommand.a(objectArray4).executes(commandContext -> {
            long l = k ^ 0x6A5708350CDEL;
            long l2 = l ^ 0xE96D0FCFC95L;
            BlockPos blockPos = new BlockPos(((Integer)commandContext.getArgument("X", Integer.class)).intValue(), ((Integer)commandContext.getArgument("Y", Integer.class)).intValue(), ((Integer)commandContext.getArgument("Z", Integer.class)).intValue());
            Object[] objectArray = new Object[3];
            objectArray[2] = new ClientData46(true, (boolean)ZkmStringPool.a("\u00fd", (Object)Jesus.x, (Object)new Object[0], (long)-1661952653756087950L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)NoFall.x, (Object)new Object[0], (long)-1661952653756087950L, (long)l), false);
            objectArray[1] = blockPos;
            objectArray[0] = l2;
            this.g(objectArray);
            return 1;
        }))));
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = PlayerArgument.a(new Object[0]);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eN.c>";
        literalArgumentBuilder.then(FlyToCommand.a(objectArray5).executes(commandContext -> {
            long l;
            long l2 = l = k ^ 0xC558DB0FF56L;
            long l3 = l2 ^ 0x689455790F1DL;
            long l4 = l2 ^ 0x17B01C739BC4L;
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext;
            objectArray[0] = l4;
            AbstractClientPlayer abstractClientPlayer = PlayerArgument.a(objectArray);
            BlockPos blockPos = BlockPos.containing((Position)abstractClientPlayer.position());
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = new ClientData46(true, (boolean)ZkmStringPool.a("\u00fd", (Object)Jesus.x, (Object)new Object[0], (long)1974803007759201018L, (long)l), (boolean)ZkmStringPool.a("\u00fd", (Object)NoFall.x, (Object)new Object[0], (long)1974803007759201018L, (long)l), false);
            objectArray2[1] = blockPos;
            objectArray2[0] = l3;
            this.g(objectArray2);
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        block5: {
            FlyToCommand flyToCommand;
            int n;
            long l;
            ClientData46 clientData46;
            BlockPos blockPos;
            block6: {
                long l2 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                clientData46 = (ClientData46)objectArray[2];
                long l3 = (l2 = k ^ l2) ^ 0x52480C1D1BCL;
                l = l3 >>> 8;
                n = (int)(l3 << 56 >>> 56);
                CallSite callSite = ZkmStringPool.a("r", (long)-843451483402223070L, (long)l2);
                
                flyToCommand = this;
                if (callSite == false) break block5;
            
                {
                    if (!flyToCommand.g) break block6;
                }
                Bootstrap.d.unsubscribe(this);
                this.g = false;
                this.h = false;
            }
            this.i = null;
            this.f = new ClientComponent147(blockPos, l, clientData46, (byte)n);
            this.g = true;
            flyToCommand = this;
        }
        flyToCommand.h = true;
        Bootstrap.d.subscribe(this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper3 playerHelper3) {
        block17: {
            long l;
            block16: {
                boolean bl;
                long l2;
                long l3;
                long l4;
                block15: {
                    boolean bl2;
                    long l5 = l4 = k ^ 0xFCE9B6897FAL;
                    l = l5 ^ 0x692C1EF661AAL;
                    l3 = l5 ^ 0x6C19EDD03820L;
                    long l6 = l5 ^ 0x682E8901F119L;
                    l2 = l5 ^ 0x6423702B1565L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8166187177968486205L, (long)l4);
                    
                    if (!this.h) {
                        return;
                    }
                
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    this.f.a(objectArray);
                    bl = this.f.q(new Object[0]);
                    
                    bl2 = bl;
                
                    {
                        if (bl2) break block15;
                        if (!this.f.r(new Object[0])) return;
                    }
                }
                
                if (!bl) break block16;
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = 5.0;
                objectArray2[2] = 3.0;
                objectArray2[1] = this.f.b(objectArray);
                objectArray2[0] = l2;
                this.i = ClientComponent148.a(objectArray2);
                this.f = null;
                break block17;
            
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Unable to find path";
            this.f(objectArray);
            Bootstrap.d.unsubscribe(this);
        }
        this.h = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        Vec3 vec3;
        block9: {
            VectorHelper9 vectorHelper9;
            CallSite callSite;
            long l;
            long l2;
            block8: {
                l2 = k ^ 0x2A4B796F230L;
                l = l2 ^ 0x47457E396561L;
                callSite = ZkmStringPool.a("r", (long)1485645349461107447L, (long)l2);
                
                vectorHelper9 = this.i;
                if (callSite == false) break block8;
                if (vectorHelper9 == null) {
                    return;
                }
            
                vectorHelper9 = this.i;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            vec3 = vectorHelper9.a(objectArray);
            
            if (callSite == false) return;
        
            {
                if (vec3 != null) break block9;
            }
            this.i = null;
            Bootstrap.d.unsubscribe(this);
            return;
        }
        moduleState17.e = vec3;
        FlyToCommand.l.player.setDeltaMovement(Vec3.ZERO);
        moduleState17.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block8: {
            FlyToCommand flyToCommand;
            long l;
            block9: {
                long l2 = k ^ 0x20B0E03488FFL;
                l = l2 ^ 0x465265AA7EAFL;
                CallSite callSite = ZkmStringPool.a("r", (long)7949188172111763512L, (long)l2);
                
                if (!(moduleState10.c instanceof ClientboundPlayerPositionPacket)) break block8;
            
                {
                    flyToCommand = this;
                    if (callSite == false) break block9;
                    if (flyToCommand.i == null) break block8;
                }
                this.i = null;
                Bootstrap.d.unsubscribe(this);
                flyToCommand = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Path interrupted";
            flyToCommand.f(objectArray);
        }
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

