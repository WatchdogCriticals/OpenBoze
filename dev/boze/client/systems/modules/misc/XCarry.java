/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundContainerClosePacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.CloseHandledScreenC2SPacketAccessor;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;

public class XCarry
extends Module {
    public static final XCarry x;
    private final ToggleOption y;
    private boolean z;
    private static final long A;
    private static final Map D;

    public XCarry() {
        long l = A ^ 0x2B5D66FD3261L;
        long l2 = l ^ 0x52CEA9F55078L;
        super("XCarry", "Lets you keep items in your crafting grid", HudGraphMode.Misc, l2);
        this.y = new ToggleOption("All", false, "Cancel close packets for all screens, not just player inventory");
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        block7: {
            l = A ^ 0x7AD5B8C3A255L;
            long l2 = l ^ 0x28CC25FECD98L;
            CallSite callSite = ZkmStringPool.a("r", (long)482316278120465566L, (long)l);
            
            bl = this.z;
            if (callSite == null) break block7;
        
            {
                if (!bl) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            bl = ClientComponent80.a(objectArray);
        }
        
        if (!bl) return;
        XCarry.l.player.connection.send((Packet)new ServerboundContainerClosePacket(XCarry.l.player.inventoryMenu.containerId));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        block17: {
            ModuleState11 moduleState112;
            block19: {
                block18: {
                    boolean bl;
                    CallSite callSite;
                    long l;
                    block16: {
                        l = A ^ 0x6036B41282A2L;
                        callSite = ZkmStringPool.a("r", (long)2758053426231469161L, (long)l);
                        
                        bl = moduleState11.c instanceof ServerboundContainerClosePacket;
                        if (callSite == null) break block16;
                    
                        {
                            if (!bl) break block17;
                            bl = this.y.a();
                        }
                    }
                    
                    if (bl) break block18;
                
                    {
                        moduleState112 = moduleState11;
                        if (callSite == null) break block19;
                        if (((CloseHandledScreenC2SPacketAccessor)moduleState112.c).getSyncId() != XCarry.l.player.inventoryMenu.containerId) break block17;
                    }
                }
                this.z = true;
                moduleState112 = moduleState11;
            }
            moduleState112.a(new Object[0]);
        }
    }

    static {
        A = 15756585837525L;
        D = new HashMap(13);
        x = new XCarry();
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

