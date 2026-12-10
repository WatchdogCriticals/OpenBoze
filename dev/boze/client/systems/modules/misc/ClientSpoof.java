/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket
 *  net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket
 *  net.minecraft.network.protocol.common.ServerboundResourcePackPacket
 *  net.minecraft.network.protocol.common.ServerboundResourcePackPacket$Action
 *  net.minecraft.network.protocol.common.custom.BrandPayload
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.mixin.BrandCustomPayloadAccessor;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.custom.BrandPayload;

public class ClientSpoof
extends Module {
    public static final ClientSpoof x;
    private final ToggleOption y;
    private final ToggleOption z;
    public final ToggleOption A;
    public boolean B;
    private static final long C;
    private static final Map F;

    private ClientSpoof() {
        long l = C ^ 0x42643FEF525BL;
        long l2 = l ^ 0x6958C57F76A4L;
        super("ClientSpoof", "Spoofs client info to the server", HudGraphMode.Misc, l2);
        this.y = new ToggleOption("BrandExploit", false, "Sends a line break as the client brand to break some server anticheats into exempting you");
        this.z = new ToggleOption("FakeVanilla", true, "Pretends to be a vanilla client", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = C ^ 0x728188A1655BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8693685735423163018L, (long)l);
                    
                    bl = this.y.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.A = new ToggleOption("NoRequired", false, "Prevent servers from forcing a resource pack");
        this.B = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        boolean bl;
        block28: {
            CallSite callSite;
            long l;
            block25: {
                block26: {
                    String string;
                    Object object;
                    ServerboundCustomPayloadPacket serverboundCustomPayloadPacket;
                    Object object2;
                    block27: {
                        boolean bl2;
                        l = C ^ 0x7A06006AD115L;
                        object2 = moduleState11.c;
                        callSite = ZkmStringPool.a("r", (long)3681651351885148472L, (long)l);
                        
                        bl = object2 instanceof ServerboundCustomPayloadPacket;
                        if (callSite == null) break block25;
                        if (!bl) break block26;
                    
                        serverboundCustomPayloadPacket = (ServerboundCustomPayloadPacket)object2;
                        
                        bl2 = ZkmStringPool.a("\u00fd", (Object)serverboundCustomPayloadPacket, (long)3648171676727502191L, (long)l) instanceof BrandPayload;
                    
                        {
                            if (!bl2) break block26;
                            if (this.y.a().booleanValue()) break block27;
                        }
                        
                        if (!this.z.a().booleanValue()) break block26;
                    
                    }
                    object2 = (BrandCustomPayloadAccessor)((Object)ZkmStringPool.a("\u00fd", (Object)serverboundCustomPayloadPacket, (long)3648171676727502191L, (long)l));
                    
                    object = object2;
                    string = this.y.a() != false ? "\n" : "vanilla";
                
                    object.setBrand(string);
                    return;
                }
                bl = this.B;
            }
            
            if (callSite == null) break block28;
        
            {
                if (!bl) return;
                bl = moduleState11.c instanceof ServerboundResourcePackPacket;
            }
        }
        if (!bl) return;
        moduleState11.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        Packet packet;
        CallSite callSite;
        long l;
        block14: {
            block13: {
                l = C ^ 0x75F260A26649L;
                callSite = ZkmStringPool.a("r", (long)-8913796216165513628L, (long)l);
                
                if (this.A.a() == false) return;
            
                {
                    if (ClientSpoof.l.getConnection() != null) break block13;
                    return;
                }
            }
            Packet packet2 = moduleState10.c;
            
            packet = packet2;
            if (callSite == null) break block14;
        
            {
                if (!(packet instanceof ClientboundResourcePackPushPacket)) return;
            }
            packet = packet2;
        }
        ClientboundResourcePackPushPacket clientboundResourcePackPushPacket = (ClientboundResourcePackPushPacket)packet;
        
        if (callSite == null) {
            return;
        }
    
        moduleState10.a(new Object[0]);
        ClientSpoof.l.getConnection().send((Packet)new ServerboundResourcePackPacket((UUID)((Object)ZkmStringPool.a("\u00fd", (Object)clientboundResourcePackPushPacket, (long)-8690873053820252462L, (long)l)), ServerboundResourcePackPacket.Action.ACCEPTED));
        ClientSpoof.l.getConnection().send((Packet)new ServerboundResourcePackPacket((UUID)((Object)ZkmStringPool.a("\u00fd", (Object)clientboundResourcePackPushPacket, (long)-8690873053820252462L, (long)l)), ServerboundResourcePackPacket.Action.DOWNLOADED));
        ClientSpoof.l.getConnection().send((Packet)new ServerboundResourcePackPacket((UUID)((Object)ZkmStringPool.a("\u00fd", (Object)clientboundResourcePackPushPacket, (long)-8690873053820252462L, (long)l)), ServerboundResourcePackPacket.Action.SUCCESSFULLY_LOADED));
    }

    static {
        C = 102235927995699L;
        F = new HashMap(13);
        x = new ClientSpoof();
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

