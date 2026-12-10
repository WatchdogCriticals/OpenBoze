/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundExplodePacket
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.YC2wNbState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent98
implements MinecraftAccessor {
    public static final ClientComponent98 a;
    private boolean b;
    private double c;
    private double d;
    private double e;
    private Vec3 f = Vec3.ZERO;
    private float g;
    private float h;
    private float i;
    private float j;
    private boolean k;
    private int m;
    private int n = Integer.MIN_VALUE;
    private static final long o;
    private static final Map r;

    private ClientComponent98() {
    }

    public static float a(Object[] objectArray) {
        return ClientComponent98.a.g;
    }

    public static float b(Object[] objectArray) {
        return ClientComponent98.a.h;
    }

    public static float c(Object[] objectArray) {
        return ClientComponent98.a.i;
    }

    public static float d(Object[] objectArray) {
        return ClientComponent98.a.j;
    }

    public static boolean a(Object[] objectArray) {
        return ClientComponent98.a.k;
    }

    private void a(Object[] objectArray) {
        this.m = 0;
        this.f = Vec3.ZERO;
        this.b = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(YC2wNbState var1_1) {
        block48: {
            block51: {
                block47: {
                    block44: {
                        block50: {
                            block46: {
                                block49: {
                                    block45: {
                                        block43: {
                                            block42: {
                                                var2_2 = ClientComponent98.o ^ 51794346816347L;
                                                var6_3 = var1_1.c;
                                                var4_6 = ZkmStringPool.a("r", (long)6638195080489206520L, (long)var2_2);
                                                
                                                v0 = var6_3;
                                            
                                                {
                                                    if (!(v0 instanceof ServerboundMovePlayerPacket)) ** GOTO lbl16
                                                }
                                                var5_7 = (ServerboundMovePlayerPacket)var6_3;
                                                
                                                break block42;
lbl16:
                                                // 1 sources

                                                return;
                                            
                                            }
                                            
                                            v4 = ClientComponent98.l.player;
                                        
                                            {
                                                if (v4 == null) break block43;
                                            }
                                            
                                            if (ClientComponent98.l.player.tickCount == this.n) {
                                                this.a(new Object[0]);
                                                return;
                                            }
                                        
                                            this.n = ClientComponent98.l.player.tickCount;
                                        }
                                        
                                        if (ZkmStringPool.a("\u00fd", (Object)var5_7, (long)6651105838298587261L, (long)var2_2) == false) break block44;
                                    
                                        var6_4 = ZkmStringPool.a("\u00fd", (Object)var5_7, (float)this.g, (long)6737665269353939302L, (long)var2_2);
                                        var7_8 = ZkmStringPool.a("\u00fd", (Object)var5_7, (float)this.h, (long)6831572311286468032L, (long)var2_2);
                                        
                                        v9 = this;
                                        v10 = this;
                                    
                                        {
                                            if (!v10.k) break block45;
                                        }
                                        v13 /* !! */  = (CallSite)this.g;
                                        break block49;
                                    }
                                    v13 /* !! */  = var6_4;
                                }
                                
                                v9.i = (float)v13 /* !! */ ;
                                v14 = this;
                                v15 = this;
                            
                                {
                                    if (!v15.k) break block46;
                                }
                                v18 /* !! */  = (CallSite)this.h;
                                break block50;
                            }
                            v18 /* !! */  = var7_8;
                        }
                        v14.j = (float)v18 /* !! */ ;
                        this.g = (float)var6_4;
                        this.h = (float)var7_8;
                        this.k = true;
                    }
                    
                    v19 = ZkmStringPool.a("\u00fd", (Object)var5_7, (long)6741062490243765491L, (long)var2_2);
                
                    if (v19 == false) {
                        return;
                    }
                    var6_5 = ZkmStringPool.a("\u00fd", (Object)var5_7, (double)this.c, (long)6740649112927174254L, (long)var2_2);
                    var8_9 = ZkmStringPool.a("\u00fd", (Object)var5_7, (double)this.d, (long)6866697115693522408L, (long)var2_2);
                    var10_10 = ZkmStringPool.a("\u00fd", (Object)var5_7, (double)this.e, (long)6853867055425188837L, (long)var2_2);
                    
                    v21 = this;
                
                    {
                        if (!v21.b) break block47;
                    }
                    this.f = new Vec3((double)(var6_5 - this.c), (double)(var8_9 - this.d), (double)(var10_10 - this.e));
                    break block51;
                }
                this.f = Vec3.ZERO;
                this.b = true;
            }
            
            this.c = (double)var6_5;
            this.d = (double)var8_9;
            this.e = (double)var10_10;
            v25 = this;
        
            {
                if (v25.m >= 1000) break block48;
            }
            ++this.m;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        boolean bl;
        Packet packet;
        long l;
        block19: {
            block18: {
                Packet packet2;
                l = o ^ 0x4322AFE3BBDCL;
                CallSite callSite = ZkmStringPool.a("r", (long)6079742023218644635L, (long)l);
                
                packet2 = moduleState10.c;
            
                {
                    if (!(packet2 instanceof ClientboundPlayerPositionPacket)) break block18;
                }
                this.a(new Object[0]);
                return;
            }
            packet = moduleState10.c;
            
            if (!(packet instanceof ClientboundSetEntityMotionPacket)) break block19;
        
            ClientboundSetEntityMotionPacket clientboundSetEntityMotionPacket = (ClientboundSetEntityMotionPacket)packet;
            
            if (ClientComponent98.l.player == null) return;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)clientboundSetEntityMotionPacket, (long)6112259639453533650L, (long)l) != ClientComponent98.l.player.getId()) return;
            }
            this.a(new Object[0]);
            return;
        }
        packet = moduleState10.c;
        
        bl = packet instanceof ClientboundExplodePacket;
    
        if (!bl) return;
        ClientboundExplodePacket clientboundExplodePacket = (ClientboundExplodePacket)packet;
        
        if (!((Optional)((Object)ZkmStringPool.a("\u00fd", (Object)clientboundExplodePacket, (long)6336534419461278957L, (long)l))).isPresent()) return;
        this.a(new Object[0]);
        return;
    
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.a(new Object[0]);
        this.k = false;
        this.n = Integer.MIN_VALUE;
    }

    static {
        o = 112144208227079L;
        r = new HashMap(13);
        a = new ClientComponent98();
    }
}

