/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.ChatScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.game.ServerboundChatPacket
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.DenyTaskHelper;
import dev.boze.client.utils.IRCCryptoHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.IrcUsernameCryptoHelper;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.MutesTaskHelper;
import dev.boze.client.utils.PingIdTaskHelper;
import dev.boze.client.utils.UserAgentFileHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.ClientData38;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.StringState19;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IRC
extends Module
implements ClientAccessor9 {
    public static final IRC x;
    public final ValueSetting6 y;
    public final KeybindSetting z;
    public final ToggleOption A;
    private final ValueSetting4 B;
    private final ToggleOption C;
    private final ClientColorBindingImpl D;
    private final ToggleOption E;
    private final ToggleOption F;
    public final ClientColorBindingImpl G;
    public final ClientColorBindingImpl H;
    private final ClientComponent71 I;
    private final Queue J;
    private static final long K;
    private static final Map N;

    public IRC() {
        long l;
        long l2 = l = K ^ 0x17371BC1A70AL;
        long l3 = l2 ^ 0x5618EB676823L;
        long l4 = l2 ^ 0x36B7A4412792L;
        long l5 = l2 ^ 0x6F8B80E570D5L;
        long l6 = l2 ^ 0x5BFCBBDB4730L;
        long l7 = l2 ^ 0x2DCEA2D6ABC5L;
        super("IRC", "Chat with other Boze users", HudGraphMode.Client, l7);
        this.y = new ValueSetting6("PrefixChat", "$", "Prefix for Boze IRC chat");
        this.z = new KeybindSetting("OpenChat", ClientComponent113.b(new Object[]{257}), "Opens chat with the IRC prefix typed in");
        this.A = new ToggleOption("Anonymous", false, "Hide your cape and tab-list highlight, and stay out of friend and party autocomplete\nFriends can still add or invite you by name, you just won't be suggested\nYou still chat and DM normally under your username");
        this.B = new ValueSetting4("Pings", "Party ping rendering");
        this.C = new ToggleOption("Nametags", true, l5, "Show a nametag at each ping (pinger name + distance/coords)", (OptionBase)this.B);
        this.D = new ClientColorBindingImpl(l4, "Color", ISO88591CryptoHelper3.a, "Color for ping nametags", this.C::a, this.B);
        this.E = new ToggleOption("Distance", false, "Show distance instead of coordinates", l6, this.C::a, this.B);
        this.F = new ToggleOption("Boxes", true, l5, "Show ping boxes", (OptionBase)this.B);
        this.G = new ClientColorBindingImpl(l4, "Blocks", ISO88591CryptoHelper3.i, "Color for block pings", this.F::a, this.B);
        this.H = new ClientColorBindingImpl(l4, "Entities", ISO88591CryptoHelper3.i, "Color for entity pings", this.F::a, this.B);
        this.I = new ClientComponent71();
        this.J = new ConcurrentLinkedQueue();
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8036530859391802851L, (long)l);
        this.I.a(new Object[]{this.F::a});
        this.I.b(new Object[]{this.B});
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x1517D64AAF4FL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        IRCCryptoHelper.a.a(objectArray2);
    }

    @Override
    public void l() {
        long l = K ^ 0x39BFCEDCCC83L;
        long l2 = l ^ 0x4CFB04CAD455L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        IRCCryptoHelper.a.b(objectArray);
    }

    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        long l;
        long l2 = l = K ^ 0x7436CB1866DAL;
        long l3 = l2 ^ 0x24FF9B126E40L;
        long l4 = l2 ^ 0x525D534A7302L;
        long l5 = l2 ^ 0x7EFE43A0D457L;
        long l6 = l2 ^ 0x5CD3666CB775L;
        long l7 = l2 ^ 0x1F073040AEC2L;
        long l8 = l2 ^ 0x7126D3F16446L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        IRCCryptoHelper.a.c(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        UserAgentFileHelper.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l8;
        IrcUsernameCryptoHelper.a.a(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        DenyTaskHelper.a.b(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        PingIdTaskHelper.a.e(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l7;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-5992253159246690038L, (long)l);
    }

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        MutesTaskHelper.a.c(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        block11: {
            long l;
            long l2 = l = K ^ 0x73F1A98C5A50L;
            long l3 = l2 ^ 0x628242AE5B4BL;
            long l4 = l2 ^ 0x78F0D08DE10FL;
            try {
                if (keyRepeatState.g != PressRepeatMode.Press) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = keyRepeatState.d;
                objectArray[1] = true;
                objectArray[0] = l4;
                if (!this.z.a(new Object[0]).b(objectArray)) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
            }
            try {
                if (IRC.l.gui.screen() != null) return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-8070269242399413779L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-8070269242399413779L, (long)l);
                }
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (ClientComponent80.a(objectArray)) break block11;
            return;
        }
        IRC.l.gui.setScreen((Screen)new ChatScreen(this.y.b(new Object[0]), false));
        keyRepeatState.a(new Object[0]);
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
        v0 = var2_2 = IRC.K ^ 24567823651255L;
        var4_3 = v0 ^ 60076787867228L;
        var6_4 = v0 ^ 24957024424695L;
        var10_5 = var1_1.c;
        var8_6 = ZkmStringPool.a("r", (long)1995983714170123031L, (long)var2_2);
        try {
            v1 = var10_5;
        }
        catch (IllegalArgumentException v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)2010788275118088714L, (long)var2_2);
            }
        }
        {
            if (v1 instanceof ServerboundChatPacket == false) return;
        }
        var9_7 = (ServerboundChatPacket)var10_5;
        var10_5 = ZkmStringPool.a("\u00fd", (Object)var9_7, (long)1740721894100956451L, (long)var2_2);
        var11_8 = this.y.b(new Object[0]);
        try {
            v4 = var11_8.isEmpty();
        }
        catch (IllegalArgumentException v5) {
            try {
                throw ZkmStringPool.a("r", (Object)v5, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v6) {
                try {
                    throw ZkmStringPool.a("r", (Object)v6, (long)2010788275118088714L, (long)var2_2);
                }
                catch (IllegalArgumentException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)2010788275118088714L, (long)var2_2);
                }
            }
        }
        {
            if (v4 != false) return;
            ** if (var10_5.startsWith((String)var11_8)) goto lbl33
        }
lbl32:
        // 1 sources

        return;
lbl33:
        // 1 sources

        var1_1.a(new Object[0]);
        var12_9 = var10_5.substring(var11_8.length());
        try {
            if (var12_9.isEmpty()) {
                return;
            }
        }
        catch (IllegalArgumentException v8) {
            throw ZkmStringPool.a("r", (Object)v8, (long)2010788275118088714L, (long)var2_2);
        }
        try {
            if (var12_9.startsWith("/")) {
                v9 = new Object[2];
                v9[1] = var12_9.substring(1);
                v9[0] = var4_3;
                IRCCryptoHelper.a.g(v9);
                return;
            }
        }
        catch (IllegalArgumentException v10) {
            try {
                throw ZkmStringPool.a("r", (Object)v10, (long)2010788275118088714L, (long)var2_2);
            }
            catch (IllegalArgumentException v11) {
                throw ZkmStringPool.a("r", (Object)v11, (long)2010788275118088714L, (long)var2_2);
            }
        }
        v12 = new Object[2];
        v12[1] = var6_4;
        v12[0] = var12_9;
        IRCCryptoHelper.a.d(v12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l;
        block17: {
            Object object;
            block16: {
                l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x460BEEF122CEL;
                long l4 = l2 ^ 0x68D4E1D3DBE0L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6017358588830513958L, (long)l);
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5830127906841646288L, (long)l);
                    if (callSite != false) return (boolean)object;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-6040763156595173945L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-6040763156595173945L, (long)l);
                        }
                    }
                }
                {
                    if (object == false) break block16;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    if (this.I.a(objectArray3)) break block17;
                }
            }
            object = false;
            return (boolean)object;
        }
        try {
            try {
                if (!(this.G.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) return true;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6040763156595173945L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException4) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)-6040763156595173945L, (long)l);
            }
        }
        {
            if (this.H.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l;
        block17: {
            Object object;
            block16: {
                l = (Long)objectArray[0];
                long l2 = l;
                long l3 = l2 ^ 0x4905FFD882D5L;
                long l4 = l2 ^ 0x67DAF0FA7BFBL;
                CallSite callSite = ZkmStringPool.a("r", (long)893123608945435841L, (long)l);
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1084301537107577643L, (long)l);
                    if (callSite != false) return (boolean)object;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)878741667418027484L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)878741667418027484L, (long)l);
                        }
                    }
                }
                {
                    if (object == false) break block16;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    if (this.I.a(objectArray3)) break block17;
                }
            }
            object = false;
            return (boolean)object;
        }
        try {
            try {
                if (this.G.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) return true;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)878741667418027484L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException4) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)878741667418027484L, (long)l);
            }
        }
        {
            if (!(this.H.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = IRC.K ^ var2_2) ^ 7024606998914L;
                    var6_4 = ZkmStringPool.a("r", (long)-5086369856686734029L, (long)var2_2);
                    try {
                        v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-4970356556448755048L, (long)var2_2);
                        if (var6_4 == false) break block13;
                    }
                    catch (IllegalArgumentException v1) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-4987244005623364828L, (long)var2_2);
                        }
                        catch (IllegalArgumentException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-4987244005623364828L, (long)var2_2);
                        }
                    }
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v0 /* !! */  = (CallSite)ClientComponent80.a(v3);
                }
                try {
                    v4 = var6_4;
                    if (var2_2 >= 0L) {
                        if (v4 == false) break block15;
                    }
                    ** GOTO lbl37
                }
                catch (IllegalArgumentException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-4987244005623364828L, (long)var2_2);
                    }
                    catch (IllegalArgumentException v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-4987244005623364828L, (long)var2_2);
                    }
                }
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v0 /* !! */  = (CallSite)PingIdTaskHelper.a.a(new Object[0]).isEmpty();
            }
            try {
                v4 = var6_4;
lbl37:
                // 2 sources

                if (v4 == false) return (boolean)v0 /* !! */ ;
                if (v0 /* !! */  != false) break block14;
            }
            catch (IllegalArgumentException v7) {
                throw ZkmStringPool.a("r", (Object)v7, (long)-4987244005623364828L, (long)var2_2);
            }
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        String string;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            StringState19 stringState19 = (StringState19)objectArray[1];
            l = K ^ l;
            callSite = ZkmStringPool.a("r", (long)-6848311028772381521L, (long)l);
            try {
                string = stringState19.d;
                if (callSite == false) break block7;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6677223102359758152L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-6677223102359758152L, (long)l);
                }
            }
            {
                if (string == null) return false;
            }
            string = stringState19.d;
        }
        try {
            boolean bl = string.equals(IRC.l.level.dimension().identifier().toString());
            if (callSite == false) return bl;
            if (!bl) return false;
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6677223102359758152L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(GuiHelper guiHelper) {
        long l;
        long l2;
        long l3;
        long l4;
        block27: {
            block25: {
                boolean bl;
                CallSite callSite;
                long l5 = l4 = K ^ 0x6FF2182F3E05L;
                l3 = l5 ^ 0x6E979B8B7974L;
                l2 = l5 ^ 0x492BCEDA9A03L;
                l = l5 ^ 0x743A403E3737L;
                long l6 = l5 ^ 0x7E81F30D3F1EL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-864320357470118747L, (long)l4);
                try {
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-749348056252556284L, (long)l4);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-840562472943956552L, (long)l4);
                    }
                }
                {
                    if (callSite == false) break block25;
                }
                try {
                    try {
                        if (!this.C.a().booleanValue()) break block25;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    bl = ClientComponent80.a(objectArray);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                }
                if (bl) break block27;
            }
            return;
        }
        Vec3 vec3 = ClientComponent102.a(new Object[]{IRC.l.player});
        Iterator iterator = PingIdTaskHelper.a.a(new Object[0]).iterator();
        while (true) {
            String string;
            Vec3 vec32;
            StringState19 stringState19;
            block28: {
                block26: {
                    boolean bl;
                    double d;
                    double d2;
                    Vec3 vec33;
                    if (!iterator.hasNext()) {
                        return;
                    }
                    stringState19 = (StringState19)iterator.next();
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = stringState19;
                        objectArray[0] = l2;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-589166168527455520L, (long)l4) == false) {
                            continue;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                    }
                    Vec3 vec34 = new Vec3(stringState19.e, stringState19.f, stringState19.g);
                    try {
                        vec33 = vec34;
                        d2 = 0.0;
                        d = stringState19.b.equals("entity") ? 2.3 : 1.2;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                    }
                    vec32 = vec33.add(d2, d, 0.0);
                    Vector3d vector3d = new Vector3d(vec32.x, vec32.y, vec32.z);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l3;
                    objectArray[1] = Nametags.x.A;
                    objectArray[0] = vector3d;
                    if (!ClientComponent104.a(objectArray)) continue;
                    double d3 = vec34.distanceTo(vec3);
                    try {
                        bl = this.E.a();
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-840562472943956552L, (long)l4);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-840562472943956552L, (long)l4);
                        }
                    }
                    {
                        if (!bl) break block26;
                    }
                    string = " " + (int)d3;
                    break block28;
                }
                int n = (int)stringState19.g;
                int n2 = (int)stringState19.f;
                int n3 = (int)stringState19.e;
                string = " " + n3 + ", " + n2 + ", " + n;
            }
            String string2 = string;
            String string3 = stringState19.c + string2;
            Object[] objectArray = new Object[8];
            objectArray[7] = guiHelper.b;
            objectArray[6] = null;
            objectArray[5] = Float.valueOf(0.0f);
            objectArray[4] = l;
            objectArray[3] = false;
            objectArray[2] = this.D.a(new Object[0]);
            objectArray[1] = vec32;
            objectArray[0] = string3;
            ZkmStringPool.a("r", (Object)objectArray, (long)-580619843800903596L, (long)l4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l;
        long l2;
        long l3;
        long l4;
        block24: {
            block23: {
                boolean bl;
                CallSite callSite;
                long l5 = l4 = K ^ 0x2C0A602CBDD2L;
                l3 = l5 ^ 0xAD3B6D919D4L;
                long l6 = l5 ^ 0x3D798B0EBCC9L;
                l2 = l5 ^ 0x43221A3D099L;
                l = l5 ^ 0x7B430C8B4BC5L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)8635110014200668018L, (long)l4);
                try {
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8524896356528840659L, (long)l4);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l4);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)8611721527054126703L, (long)l4);
                    }
                }
                {
                    if (callSite == false) break block23;
                }
                boolean bl2 = this.F.a();
                try {
                    try {
                        if (!bl2) break block23;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l4);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    bl = ClientComponent80.a(objectArray);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l4);
                }
                if (bl) break block24;
            }
            return;
        }
        Iterator iterator = PingIdTaskHelper.a.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            StringState19 stringState19 = (StringState19)iterator.next();
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = stringState19;
                objectArray[0] = l3;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8360263680004045111L, (long)l4) == false) {
                    continue;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l4);
            }
            try {
                if (stringState19.b.equals("entity")) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = stringState19;
                    objectArray[1] = renderHelper;
                    objectArray[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8566071984862734376L, (long)l4);
                    continue;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8611721527054126703L, (long)l4);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)8611721527054126703L, (long)l4);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = stringState19;
            objectArray[0] = renderHelper;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8519340872069207827L, (long)l4);
        }
        return;
    }

    private void a(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        StringState19 stringState19 = (StringState19)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = K ^ l) ^ 0x4A522D8FA6B1L;
        double d = Math.floor(stringState19.e - 0.5);
        double d2 = Math.floor(stringState19.f - 0.5);
        double d3 = Math.floor(stringState19.g - 0.5);
        AABB aABB = new AABB(d, d2, d3, d + 1.0, d2 + 1.0, d3 + 1.0);
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = 0;
        objectArray2[4] = LinesTrianglesMode2.Full;
        objectArray2[3] = this.G.a(new Object[0]);
        objectArray2[2] = aABB;
        objectArray2[1] = l2;
        objectArray2[0] = renderHelper;
        this.I.i(objectArray2);
    }

    private void b(Object[] objectArray) {
        block6: {
            AABB aABB;
            long l;
            RenderHelper renderHelper;
            block7: {
                StringState19 stringState19;
                block5: {
                    CallSite callSite;
                    CallSite callSite2;
                    CallSite callSite3;
                    long l2;
                    block4: {
                        l2 = (Long)objectArray[0];
                        renderHelper = (RenderHelper)objectArray[1];
                        stringState19 = (StringState19)objectArray[2];
                        long l3 = l2 = K ^ l2;
                        l = l3 ^ 0x352300A73DEDL;
                        long l4 = l3 ^ 0x1C2614563D17L;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l4;
                        objectArray2[0] = stringState19.h;
                        callSite3 = ZkmStringPool.a("r", (Object)objectArray2, (long)7780891754400159673L, (long)l2);
                        callSite2 = ZkmStringPool.a("r", (long)7618093335325644258L, (long)l2);
                        try {
                            callSite = callSite3;
                            if (callSite2 == false) break block4;
                            if (callSite == null) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)7645056178621928437L, (long)l2);
                        }
                        callSite = callSite3;
                    }
                    if (!callSite.isAlive()) break block5;
                    double d = Mth.lerp((double)renderHelper.e, (double)((Entity)callSite3).xOld, (double)callSite3.getX());
                    double d2 = Mth.lerp((double)renderHelper.e, (double)((Entity)callSite3).yOld, (double)callSite3.getY());
                    double d3 = Mth.lerp((double)renderHelper.e, (double)((Entity)callSite3).zOld, (double)callSite3.getZ());
                    AABB aABB2 = callSite3.getBoundingBox().move(-callSite3.getX(), -callSite3.getY(), -callSite3.getZ());
                    aABB = aABB2.move(d, d2, d3);
                    if (l2 <= 0L) break block6;
                    if (callSite2 != false) break block7;
                }
                aABB = new AABB(stringState19.e - 0.4, stringState19.f, stringState19.g - 0.4, stringState19.e + 0.4, stringState19.f + 1.8, stringState19.g + 0.4);
            }
            Object[] objectArray3 = new Object[6];
            objectArray3[5] = 0;
            objectArray3[4] = LinesTrianglesMode2.Full;
            objectArray3[3] = this.H.a(new Object[0]);
            objectArray3[2] = aABB;
            objectArray3[1] = l;
            objectArray3[0] = renderHelper;
            this.I.i(objectArray3);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static Entity a(Object[] var0) {
        block16: {
            block15: {
                var3_1 = (String)var0[0];
                var1_2 = (Long)var0[1];
                var1_2 = IRC.K ^ var1_2;
                var4_3 = ZkmStringPool.a("r", (long)-7325092859996228868L, (long)var1_2);
                v0 = var3_1;
                if (var4_3 != false) ** GOTO lbl20
                {
                    catch (IllegalArgumentException v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)-7346247242185923615L, (long)var1_2);
                    }
                }
                try {
                    if (v0 != null) break block15;
                    return null;
                }
                catch (IllegalArgumentException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-7346247242185923615L, (long)var1_2);
                }
            }
            try {
                v0 = var3_1;
lbl20:
                // 2 sources

                var5_4 = UUID.fromString(v0);
                ** for (var7_7 : IRC.l.level.entitiesForRendering())
            }
            catch (IllegalArgumentException var5_5) {
                // empty catch block
            }
lbl-1000:
            // 1 sources

            {
                block18: {
                    block19: {
                        if (var4_3 != false) break block16;
                        {
                            catch (IllegalArgumentException v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-7346247242185923615L, (long)var1_2);
                            }
                        }
                        v4 = var7_7;
                        try {
                            block20: {
                                v5 /* !! */  = v4.getUUID().equals(var5_4);
                                if (var1_2 < 0L) break block18;
                                if (!v5 /* !! */ ) break block19;
                                break block20;
                                catch (IllegalArgumentException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)-7346247242185923615L, (long)var1_2);
                                }
                            }
                            v7 = var7_7;
                        }
                        catch (IllegalArgumentException v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)-7346247242185923615L, (long)var1_2);
                        }
                        return v7;
                    }
                    v5 /* !! */  = var4_3;
                }
                if (!v5 /* !! */ ) continue;
            }
lbl49:
            // 2 sources

            if (var1_2 >= 0L) {
                // empty if block
            }
        }
        return null;
    }

    public void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = K ^ l) ^ 0x32FF819D43F4L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = string;
        objectArray2[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6672339886767753418L, (long)l);
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = K ^ l) ^ 0x3152892A0C9AL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = string;
        objectArray2[0] = false;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1438594878618535844L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        block21: {
            block20: {
                block18: {
                    block19: {
                        var5_2 = (Boolean)var1_1[0];
                        var2_3 = (String)var1_1[1];
                        var3_4 = (Long)var1_1[2];
                        var6_5 = (var3_4 = IRC.K ^ var3_4) ^ 38117035791128L;
                        var8_6 = ZkmStringPool.a("r", (long)-3385296549254268511L, (long)var3_4);
                        try {
                            v0 = new Object[1];
                            v0[0] = var6_5;
                            v1 /* !! */  = ZkmStringPool.a("r", (Object)v0, (long)-3421179955102001938L, (long)var3_4);
                            if (var8_6 != false) break block18;
                        }
                        catch (IllegalArgumentException v2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-3363648589960320836L, (long)var3_4);
                            }
                            catch (IllegalArgumentException v3) {
                                throw ZkmStringPool.a("r", (Object)v3, (long)-3363648589960320836L, (long)var3_4);
                            }
                        }
                        {
                            if (v1 /* !! */  == false) break block19;
                        }
                        v4 = new Object[2];
                        v4[1] = var2_3;
                        v4[0] = var5_2;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-3408557860757258555L, (long)var3_4);
                        return;
                    }
                    v1 /* !! */  = (CallSite)var5_2;
                }
                try {
                    if (var3_4 >= 0L) {
                        if (v1 /* !! */  == false) break block20;
                    }
                    ** GOTO lbl41
                }
                catch (IllegalArgumentException v5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v5, (long)-3363648589960320836L, (long)var3_4);
                    }
                    catch (IllegalArgumentException v6) {
                        throw ZkmStringPool.a("r", (Object)v6, (long)-3363648589960320836L, (long)var3_4);
                    }
                }
                {
                    Bootstrap.a.error("<UNRESOLVED_ZKM_STRING:dev/boze/client/k9.e>" + var2_3);
                    v1 /* !! */  = var8_6;
lbl41:
                    // 2 sources

                    if (var3_4 > 0L) {
                        if (v1 /* !! */  == false) break block21;
                    }
                    ** GOTO lbl49
                }
            }
            Bootstrap.a.info("<UNRESOLVED_ZKM_STRING:dev/boze/client/k9.e>" + var2_3);
        }
        try {
            v1 /* !! */  = (CallSite)this.J.size();
lbl49:
            // 2 sources

            v7 /* !! */  = var8_6;
            if (var3_4 >= 0L) {
                if (v7 /* !! */  != false) return;
            }
            ** GOTO lbl60
        }
        catch (IllegalArgumentException v8) {
            try {
                throw ZkmStringPool.a("r", (Object)v8, (long)-3363648589960320836L, (long)var3_4);
            }
            catch (IllegalArgumentException v9) {
                throw ZkmStringPool.a("r", (Object)v9, (long)-3363648589960320836L, (long)var3_4);
            }
        }
        {
            v7 /* !! */  = (CallSite)false;
lbl60:
            // 2 sources

            if (v1 /* !! */  >= v7 /* !! */ ) return;
        }
        v1 /* !! */  = (CallSite)this.J.add(new ClientData38(var5_2, var2_3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block11: {
            block10: {
                block9: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = IRC.K ^ var2_2) ^ 62502414503170L;
                    var6_4 = ZkmStringPool.a("r", (long)-3522069119933225029L, (long)var2_2);
                    try {
                        v0 /* !! */  = this.J.isEmpty();
                        if (var6_4 != false) break block9;
                    }
                    catch (IllegalArgumentException v1) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v1, (long)-3509446367338695002L, (long)var2_2);
                        }
                        catch (IllegalArgumentException v2) {
                            throw ZkmStringPool.a("r", (Object)v2, (long)-3509446367338695002L, (long)var2_2);
                        }
                    }
                    {
                        if (v0 /* !! */ ) break block10;
                    }
                    v3 = new Object[1];
                    v3[0] = var4_3;
                    v0 /* !! */  = ZkmStringPool.a("r", (Object)v3, (long)-3557953079831475468L, (long)var2_2);
                }
                if (v0 /* !! */ ) break block11;
            }
            return;
        }
        while ((var7_5 = (ClientData38)this.J.poll()) != null) {
            v4 = new Object[2];
            v4[1] = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)-3526020889701537952L, (long)var2_2);
            v4[0] = (boolean)ZkmStringPool.a("\u00fd", (Object)var7_5, (long)-3586217948935086674L, (long)var2_2);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-3555516185747087137L, (long)var2_2);
lbl30:
            // 2 sources

            ** while (var6_4 != false)
lbl31:
            // 1 sources

        }
lbl32:
        // 2 sources

        if (var2_2 <= 0L) ** GOTO lbl30
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean e(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = K ^ l;
        LocalPlayer localPlayer = Minecraft.getInstance().player;
        CallSite callSite = ZkmStringPool.a("r", (long)-3522257817415456838L, (long)l);
        try {
            if (localPlayer == null) return 0 != 0;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-3509846750340319577L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-3509846750340319577L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-3509846750340319577L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException4) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)-3509846750340319577L, (long)l);
                    }
                }
            }
        }
        {
            if (Minecraft.getInstance().level == null) return 0 != 0;
            n = localPlayer.tickCount;
            if (callSite != false) return n != 0;
        }
        if (n <= 0) return 0 != 0;
        return 1 != 0;
    }

    private void g(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = string;
        boolean bl2 = bl;
        IRC iRC = this;
        Minecraft.getInstance().execute(() -> iRC.lambda$display$0(bl2, string2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$display$0(boolean var1_1, String var2_2) {
        block7: {
            v0 = var3_3 = IRC.K ^ 107970376044913L;
            var5_4 = v0 ^ 22735404415152L;
            var7_5 = v0 ^ 125500393156417L;
            var9_6 = ZkmStringPool.a("r", (long)-2845746431056042789L, (long)var3_3);
            try {
                if (var9_6 == false) break block7;
            }
            catch (IllegalArgumentException v1) {
                try {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-2656643144528895284L, (long)var3_3);
                }
                catch (IllegalArgumentException v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-2656643144528895284L, (long)var3_3);
                }
            }
            {
                if (!var1_1) ** GOTO lbl27
            }
            v3 = new Object[4];
            v3[3] = new Object[0];
            v3[2] = var2_2;
            v3[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-2632008725643917031L, (long)var3_3);
            v3[0] = var7_5;
            ChatImpl.i(v3);
        }
        try {
            if (var9_6 != false) return;
lbl27:
            // 2 sources

            v4 = new Object[4];
            v4[3] = new Object[0];
            v4[2] = var2_2;
            v4[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-2632008725643917031L, (long)var3_3);
            v4[0] = var5_4;
            ChatImpl.d(v4);
            return;
        }
        catch (IllegalArgumentException v5) {
            throw ZkmStringPool.a("r", (Object)v5, (long)-2656643144528895284L, (long)var3_3);
        }
    }

    static {
        K = 84932637281539L;
        N = new HashMap(13);
        x = new IRC();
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

