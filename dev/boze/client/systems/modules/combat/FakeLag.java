/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.common.ServerboundKeepAlivePacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.network.protocol.game.ServerboundChatPacket
 *  net.minecraft.network.protocol.game.ServerboundClientCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemOnPacket
 *  net.minecraft.network.protocol.game.ServerboundUseItemPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.InteractStrictMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;

public class FakeLag
extends Module {
    public static final FakeLag x;
    private final ToggleOption y;
    private final ModeOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ValueSetting9 C;
    private final ToggleOption D;
    private final Queue E;
    private final Queue F;
    private final AtomicBoolean G;
    private float H;
    private RemotePlayerSubclass I;
    private boolean J;
    private static final long K;
    private static final Map N;

    public FakeLag() {
        long l;
        long l2 = l = K ^ 0x55B9F34BA012L;
        long l3 = l2 ^ 0x55590E28C141L;
        int n = (int)(l3 >>> 32);
        int n2 = (int)(l3 << 32 >>> 48);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x779327201D0AL;
        long l5 = l2 ^ 0x35D60513C61AL;
        super("FakeLag", "Fakes lag and high latency", HudGraphMode.Combat, l5);
        this.y = new ToggleOption("Render", true, "Render server position");
        this.z = new ModeOption("Mode", InteractStrictMode.Normal, "Mode for FakeLag\n - Normal: No interactions allowed\n - Interact: Allow interactions\n - Strict: Like BackTrack - fully cancels everything then sends/handles everything after\n");
        this.A = new ToggleOption("Pulse", false, "Only blink periodically");
        this.B = new ToggleOption("ReduceExposure", false, l4, "Send packets when least exposed", (OptionBase)this.A);
        this.C = new ValueSetting9("Factor", 0.5f, 0.1f, 10.0f, n, 0.1f, "Seconds to blink for", (short)n2, this.A, n3);
        this.D = new ToggleOption("Strict", false, l4, "Always send packets when in the air", (OptionBase)this.A);
        this.E = new LinkedList();
        this.F = new LinkedList();
        this.G = new AtomicBoolean(false);
        this.H = 999.0f;
        this.J = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        FakeLag fakeLag;
        block5: {
            long l = (Long)objectArray[0];
            CallSite callSite = ZkmStringPool.a("r", (long)-5069386805042572299L, (long)l);
            
            fakeLag = this;
            if (callSite != null) return Integer.toString(fakeLag.E.size());
        
            if (fakeLag.z.a() != InteractStrictMode.Strict) break block5;
            return this.E.size() + "," + this.F.size();
        }
        fakeLag = this;
        return Integer.toString(fakeLag.E.size());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        block11: {
            FakeLag fakeLag;
            long l;
            long l2;
            block10: {
                l2 = K ^ 0x7ECF62681FD4L;
                l = l2 ^ 0x352AC6057408L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4792700542165215444L, (long)l2);
                
                fakeLag = this;
                if (callSite != null) break block10;
            
                {
                    if (fakeLag.G.get()) return;
                }
                fakeLag = this;
            }
            
            if (fakeLag.z.a() != InteractStrictMode.Strict) return;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (ClientComponent80.a(objectArray)) break block11;
                return;
            }
        }
        moduleState10.a(new Object[0]);
        Packet packet = moduleState10.c;
        this.F.add(packet);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 var1_1) {
        block92: {
            block91: {
                block90: {
                    var2_2 = FakeLag.K ^ 106031968015981L;
                    var5_3 = var1_1.c;
                    var4_4 = ZkmStringPool.a("r", (long)8414402645645221525L, (long)var2_2);
                    
                    if (this.G.get()) {
                        return;
                    }
                
                    
                    v1 = this.A.a();
                
                    
                    if (v1) {
                    }
                    ** GOTO lbl84
                
                    {
                        if (var1_1.c instanceof ServerboundMovePlayerPacket == false) return;
                    }
                    v6 = this.D.a();
                    
                    
                    if (!v6) ** GOTO lbl76
                
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)((ServerboundMovePlayerPacket)var1_1.c), (long)8586142842931345224L, (long)var2_2) != false) ** GOTO lbl76
                    }
                    this.G.set(true);
                    while (!this.E.isEmpty()) {
                        var6_5 = (Packet)this.E.poll();
                        
                        FakeLag.l.player.connection.send(var6_5);
                    
                    }
                    this.G.set(false);
                    this.E.clear();
                    
                    v12 = this;
                
                    {
                        if (v12.y.a() == false) return;
                    }
                    
                    
                    if (this.I == null) return;
                
                    v16 = this;
                
                    
                    v16.J = true;
                    return;
lbl76:
                    // 2 sources

                    var1_1.a(new Object[0]);
                    this.E.add(var1_1.c);
                
                    
                    return;
lbl84:
                    // 1 sources

                    v19 = this;
                
                    
                    
                    if (v19.z.a() == InteractStrictMode.Strict) {
                    }
                    ** GOTO lbl-1000
                
                    var1_1.a(new Object[0]);
                    v22 = this;
                
                    
                    v22.E.add(var1_1.c);
                    return;
                
lbl-1000:
                    // 1 sources

                    {
                        if (var5_3 instanceof ServerboundChatPacket != false) return;
                    }
                    
                    
                    if (var5_3 instanceof ServerboundAcceptTeleportationPacket != false) return;
                
                    v28 = var5_3 instanceof ServerboundSwingPacket;
                
                    
                    
                    if (!v28) break block90;
                
                
                    {
                        if (this.z.a() == InteractStrictMode.Interact) return;
                    }
                }
                v33 = var5_3 instanceof ServerboundUseItemOnPacket;
                
                
                if (!v33) break block91;
            
            
                {
                    if (this.z.a() == InteractStrictMode.Interact) return;
                }
            }
            v37 = var5_3 instanceof ServerboundUseItemPacket;
            
            
            if (!v37) break block92;
        
        
            {
                if (this.z.a() == InteractStrictMode.Interact) return;
            }
        }
        
        
        if (var5_3 instanceof ServerboundKeepAlivePacket != false) return;
    
        v42 = var5_3 instanceof ServerboundCommandSuggestionPacket;
    
        
        
        if (v42 != false) return;
    
        v45 = var5_3 instanceof ServerboundClientCommandPacket;
    
        
        
        if (v45 != false) return;
    
        var1_1.a(new Object[0]);
        this.E.add(var1_1.c);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block86: {
            block88: {
                block87: {
                    block85: {
                        v0 = var2_2 = FakeLag.K ^ 32867423425175L;
                        var4_3 = v0 ^ 94563091118411L;
                        var6_4 = v0 ^ 83036496491976L;
                        var8_5 = ZkmStringPool.a("r", (long)-5746721681417004433L, (long)var2_2);
                        
                        v1 = this.J;
                    
                        {
                            if (!v1) break block85;
                            this.J = false;
                            ** if (this.I == null) goto lbl42
                        }
lbl-1000:
                        // 1 sources

                        {
                            v10 = new Object[1];
                            v10[0] = var4_3;
                            if (ClientComponent80.a(v10)) {
                                if (this.I.isRemoved()) {
                                    this.I.c(new Object[0]);
                                }
                                this.I.a(new Object[]{FakeLag.l.player});
                            }
                        }
                    }
                    
                    
                    if (!this.A.a().booleanValue()) break block86;
                
                    v12 = new Object[1];
                    v12[0] = var4_3;
                    v13 = ClientComponent80.a(v12);
                
                    
                    
                    if (!v13) break block86;
                
                
                    {
                        cfr_temp_0 = (float)this.E.size() - this.C.a(new Object[0]).floatValue() * 10.0f;
                        v18 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    }
                    
                    if (v18 < 0) {
                    }
                    ** GOTO lbl90
                
                    {
                        if (!this.B.a().booleanValue()) break block86;
                    }
                    v23 = new Object[1];
                    v23[0] = var6_4;
                    
                    if (!(ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-5665019489094204753L, (long)var2_2) <= this.H)) break block86;
lbl90:
                    // 2 sources

                    v24 = new Object[1];
                    v24[0] = var6_4;
                    this.H = (float)ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-5665019489094204753L, (long)var2_2);
                    v25 = this;
                
                    v25.G.set(true);
                    while (!this.E.isEmpty()) {
                        var9_6 = (Packet)this.E.poll();
                        
                        FakeLag.l.player.connection.send(var9_6);
                    
                    }
                    
                    v28 = this;
                
                    {
                        if (v28.z.a() != InteractStrictMode.Strict) break block87;
                    }
                    while (!this.F.isEmpty()) {
                        var9_6 = (Packet)this.F.poll();
                        
                        ZkmStringPool.a("\u00fd", (Object)var9_6, (Object)FakeLag.l.player.connection, (long)-5491732287167796629L, (long)var2_2);
                    
                    }
                }
                
                
                if (!this.y.a().booleanValue()) break block88;
            
            
                {
                    if (this.I == null) break block88;
                }
                v39 = new Object[1];
                v39[0] = var4_3;
                if (ClientComponent80.a(v39)) {
                    
                    if (this.I.isRemoved()) {
                        this.I.c(new Object[0]);
                    }
                
                    this.I.a(new Object[]{FakeLag.l.player});
                }
            }
            this.G.set(false);
            this.E.clear();
            this.F.clear();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        int n;
        RemotePlayerSubclass remotePlayerSubclass;
        block16: {
            boolean bl;
            int n2;
            int n3;
            int n4;
            long l;
            block17: {
                long l2;
                block15: {
                    boolean bl2;
                    l = (Long)objectArray[0];
                    long l3 = l;
                    l2 = l3 ^ 0x288D2387FEB3L;
                    long l4 = l3 ^ 0x6DC56EF633CEL;
                    long l5 = l3 ^ 0x555E9866FE0BL;
                    n4 = (int)(l5 >>> 32);
                    n3 = (int)(l5 << 32 >>> 48);
                    n2 = (int)(l5 << 48 >>> 48);
                    CallSite callSite = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l);
                    
                    if (callSite != null) return;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        if (!ClientComponent80.a(objectArray2)) break block15;
                        bl2 = FakeLag.l.hasSingleplayerServer();
                    }
                    if (!bl2) break block17;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
                return;
            }
            
            this.G.set(false);
            this.E.clear();
            this.F.clear();
            this.H = 999.0f;
            remotePlayerSubclass = this.I = new RemotePlayerSubclass(n4, (Player)FakeLag.l.player, n3, FakeLag.l.player.getGameProfile().name(), 20.0f, (char)n2, true);
            n = 1;
            if (l <= 0L) break block16;
            remotePlayerSubclass.a = n;
            bl = this.y.a();
        
            if (!bl) return;
            remotePlayerSubclass = this.I;
            n = 0;
        }
        remotePlayerSubclass.c(new Object[n]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        RemotePlayerSubclass remotePlayerSubclass;
        long l;
        block16: {
            l = K ^ 0x63298193A644L;
            long l2 = l ^ 0x28CC25FECD98L;
            CallSite callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l);
            
            if (callSite != null) return;
        
            {
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (ClientComponent80.a(objectArray)) break block16;
            }
            this.E.clear();
            this.F.clear();
            this.I = null;
            return;
        }
        this.G.set(true);
        while (!this.E.isEmpty()) {
            
            FakeLag.l.player.connection.send((Packet)this.E.poll());
        
        }
        while (!this.F.isEmpty()) {
            Packet packet = (Packet)this.F.poll();
            
            ZkmStringPool.a("\u00fd", (Object)packet, (Object)FakeLag.l.player.connection, (long)511735087396249272L, (long)l);
        
        }
        this.G.set(false);
        
        remotePlayerSubclass = this.I;
    
        {
            if (remotePlayerSubclass == null) return;
        }
        this.I.d();
        this.I = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = K ^ l) ^ 0x35539FDE55EFL;
        float f = 0.0f;
        Iterator iterator = FakeLag.l.level.entitiesForRendering().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)7076236082833606755L, (long)l);
        while (true) {
            float f2;
            block13: {
                float f3;
                float f4;
                int n;
                Entity entity;
                block12: {
                    if (!iterator.hasNext()) {
                        return f;
                    }
                    entity = (Entity)iterator.next();
                    
                    n = entity instanceof EndCrystal;
                    if (l <= 0L) break block12;
                
                    {
                        if (n == 0) continue;
                        f2 = entity.distanceTo((Entity)FakeLag.l.player);
                        if (l <= 0L) break block13;
                        float f5 = f2 - 6.0f;
                        n = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                    }
                }
                
                if (n >= 0) continue;
                f4 = f;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = entity.position();
                objectArray2[1] = l2;
                objectArray2[0] = FakeLag.l.player;
                f3 = ClientComponent91.c(objectArray2);
            
                f2 = f4 + f3;
            }
            f = f2;
        }
    }

    static {
        K = 26013088327620L;
        N = new HashMap(13);
        x = new FakeLag();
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

