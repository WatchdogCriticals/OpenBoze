/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Style
 *  net.minecraft.network.protocol.game.ClientboundPlayerChatPacket
 *  net.minecraft.network.protocol.game.ClientboundSystemChatPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.systems.modules.misc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.AnarchyGhostMode10;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.ListAllMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.StringListOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.EntityHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState12;
import dev.boze.client.utils.state.ModuleState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ExtraChat
extends Module {
    public static final ExtraChat x;
    private final ModeOption y;
    public final ToggleOption z;
    public final ValueSetting6 A;
    public final ToggleOption B;
    public final ToggleOption C;
    public final ToggleOption D;
    public final ValueSetting2 E;
    public final ToggleOption F;
    public final ClientColorBindingImpl G;
    public final ToggleOption H;
    public final ToggleOption I;
    public final ModeOption J;
    public final StringListOption K;
    public final ToggleOption L;
    public final ValueSetting2 M;
    public final ToggleOption N;
    public final ToggleOption O;
    private final ValueSetting4 P;
    private final ToggleOption Q;
    private final ToggleOption R;
    private final ToggleOption S;
    private final ToggleOption T;
    private final StringListOption U;
    private static final Pattern V;
    private static final String[] W;
    private static final String[] X;
    private static final String[] Y;
    private static final String[] Z;
    public final SimpleDateFormat aa;
    private static final Pattern ab;
    private static final Pattern ac;
    private final HashMap ad;
    private final LongState16 ae;
    private final HashMap af;
    private static final long bb;
    private static final Map fb;
    private static final long mb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = bb ^ l) ^ 0x66859D5E067AL;
            CallSite callSite = ZkmStringPool.a("r", (long)-1780398712254519963L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-1847563622922718371L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode10.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public boolean b() {
        Object object;
        block2: {
            block3: {
                long l = bb ^ 0x45AC0C3F38A6L;
                long l2 = l ^ 0x79F98E0CD8DDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-3312992579851546582L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3261862272423861177L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] var0) {
        block14: {
            block15: {
                block13: {
                    var1_1 = (Long)var0[0];
                    var1_1 = ExtraChat.bb ^ var1_1;
                    var3_2 = ZkmStringPool.a("r", (long)7570216844115454753L, (long)var1_1);
                    
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (Object)new Object[0], (long)7539247471624470845L, (long)var1_1);
                    if (var3_2 == null) break block13;
                
                    {
                        if (v0 /* !! */  == false) break block14;
                    }
                    v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ExtraChat.x, (long)7668181193016987351L, (long)var1_1);
                }
                
                v3 = var3_2;
                if (var1_1 > 0L) {
                    if (v3 == null) break block15;
                }
                ** GOTO lbl33
            
                {
                    if (v0 /* !! */  == false) break block14;
                }
                v0 /* !! */  = (CallSite)ExtraChat.x.C.a();
            }
            
            v3 = var3_2;
lbl33:
            // 2 sources

            if (v3 == null) return (boolean)v0 /* !! */ ;
            if (v0 /* !! */  == false) break block14;
        
            v0 /* !! */  = (CallSite)true;
            return (boolean)v0 /* !! */ ;
        }
        v0 /* !! */  = (CallSite)false;
        return (boolean)v0 /* !! */ ;
    }

    public ExtraChat() {
        long l;
        long l2 = l = bb ^ 0x7682021E02D2L;
        long l3 = l2 ^ 0x5833A74776BFL;
        long l4 = l2 ^ 0x30A23BDD59E6L;
        long l5 = l2 ^ 0x18F9176AF59CL;
        long l6 = l2 ^ 0x5ABC35592E8CL;
        long l7 = l2 ^ 0x718EEDA72F81L;
        int n = (int)(l7 >>> 32);
        int n2 = (int)(l7 << 32 >>> 48);
        int n3 = (int)(l7 << 48 >>> 48);
        super("ExtraChat", "Customize chat", HudGraphMode.Misc, l6);
        this.y = new ModeOption("Mode", AnarchyGhostMode10.Anarchy, "Mode for ExtraChat", () -> {
            Object object;
            block2: {
                block3: {
                    long l = bb ^ 0x7DF4936F72BEL;
                    long l2 = l ^ 0x7CDDE9FE792DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7485586669297345998L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-7418773340281533430L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("Suffix", true, "Boze client suffix", this::b);
        this.A = new ValueSetting6("SuffixText", " | boze.dev", "Client suffix text");
        this.B = new ToggleOption("GreenText", false, "Green text prefix", this::b);
        this.C = new ToggleOption("InfiniteChat", false, "Removes the 100 message chat history limit\nLets you scroll back through every message received this session", this::b);
        this.D = new ToggleOption("Fade", true, "Fade in messages");
        this.E = new ValueSetting2(n, (short)n2, "Duration", 10, (char)n3, 1, 50, 1, "Fade duration", this.D);
        this.F = new ToggleOption("Timestamps", true, "Show timestamps in chat");
        this.G = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.d, "Color for chat timestamps", (OptionBase)this.F);
        this.H = new ToggleOption("PortalChat", true, "Chat in portals", this::b);
        this.I = new ToggleOption("SecretAura", false, "Taunts enemies by revealing their secrets in chat", this::b);
        this.J = new ModeOption("Repeat", ListAllMode.Off, "Repeat incoming chat messages\n - Off: Don't repeat messages\n - List: Repeat messages from players in repeaters list\n - All: Repeat all player messages\n'.extrachat repeaters add <name>' - Add a player\n'.extrachat repeaters del <name>' - Remove a player\n'.extrachat repeaters list' - List all players\n'.extrachat repeaters clear' - Clear all players\n", this::b);
        this.K = new StringListOption("Repeaters", "Player names to repeat", this::b);
        this.L = new ToggleOption("CoordProtect", true, "Protect from sending coords in chat");
        this.M = new ValueSetting2(n, (short)n2, "MinDigits", 5, (char)n3, 4, 8, 1, "Minimum digits per coordinate to flag", this.L);
        this.N = new ToggleOption("Scoreboard", false, "Keeps track of your scores with others", this::b);
        this.O = new ToggleOption("Taunt", true, l5, "Sends a message in chat when you kill", (OptionBase)this.N);
        this.P = new ValueSetting4("AntiSpam", "Chat spam filtering options");
        this.Q = new ToggleOption("Discord", false, l5, "Hide discord invites", (OptionBase)this.P);
        this.R = new ToggleOption("URLs", false, l5, "Hide URLs", (OptionBase)this.P);
        this.S = new ToggleOption("Announcer", false, l5, "Hide announcer messages", (OptionBase)this.P);
        this.T = new ToggleOption("Swearing", false, l5, "Hide swear words and slurs", (OptionBase)this.P);
        this.U = new StringListOption("Phrases", l4, "Custom phrases to filter", this.P);
        this.aa = new SimpleDateFormat("HH:mm");
        this.ad = new HashMap();
        this.ae = new LongState16();
        this.af = new HashMap();
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.G}}, (long)-1487395407775394117L, (long)l);
        this.G.o = true;
        this.G.h(new Object[]{ALLSimpleMode.SIMPLE});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper2 var1_1) {
        block25: {
            block26: {
                block27: {
                    block24: {
                        v0 = var2_2 = ExtraChat.bb ^ 1405614348506L;
                        var4_3 = v0 ^ 98509288429340L;
                        var6_4 = v0 ^ 117189309417932L;
                        var8_5 = ZkmStringPool.a("r", (long)3637120858355036246L, (long)var2_2);
                        
                        v1 = ZkmStringPool.a("\u00fd", (Object)this, (long)3539174070230685088L, (long)var2_2);
                    
                        {
                            if (v1 == false) break block24;
                        }
                        if (this.N.a().booleanValue()) break block27;
                    }
                    return;
                }
                var9_6 = var1_1.a(new Object[0]);
                
                v4 = var9_6;
            
                {
                    if (!(v4 instanceof Player)) break block25;
                }
                var10_7 = (Player)var9_6;
                
                if (this.af.containsKey(ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2))) {
                }
                ** GOTO lbl54
            
                var11_8 = (Pair)this.af.get(ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2));
                
                this.af.put(ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2), Pair.of((Object)((Integer)var11_8.getFirst() + 1), (Object)((Integer)var11_8.getSecond())));
                v8 = new Object[4];
                v8[3] = (int)((Integer)var11_8.getSecond());
                v8[2] = (Integer)var11_8.getFirst() + 1;
                v8[1] = var6_4;
                v8[0] = ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2);
                v9 = new Object[3];
                v9[2] = var4_3;
                v9[1] = new Object[0];
                v9[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)3733739067573753953L, (long)var2_2);
                ChatImpl.c(v9);
                break block26;
lbl54:
                // 1 sources

                v10 = this.af;
                v11 = ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2);
            
                v10.put(v11, Pair.of((Object)1, (Object)0));
                v13 = new Object[4];
                v13[3] = 0;
                v13[2] = 1;
                v13[1] = var6_4;
                v13[0] = ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2);
                v14 = new Object[3];
                v14[2] = var4_3;
                v14[1] = new Object[0];
                v14[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)3733739067573753953L, (long)var2_2);
                ChatImpl.c(v14);
            }
            
            v15 = this.O.a();
        
            {
                if (!v15.booleanValue()) break block25;
            }
            var11_8 = (Pair)this.af.get(ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2));
            ExtraChat.l.player.sendSystemMessage((Component)ZkmStringPool.a("r", (Object)(String.valueOf(var11_8.getSecond()) + "-" + ((Integer)var11_8.getFirst() + 1) + " " + (String)ZkmStringPool.a("\u00fd", (Object)var10_7.getName(), (long)3596836539364160733L, (long)var2_2)), (long)3577591972136706251L, (long)var2_2));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 var1_1) {
        block30: {
            block29: {
                v0 = var2_2 = ExtraChat.bb ^ 108453308315612L;
                var4_3 = v0 ^ 64269872445466L;
                var6_4 = v0 ^ 10382125475530L;
                var8_5 = ZkmStringPool.a("r", (long)6737321006641454928L, (long)var2_2);
                
                v1 = ZkmStringPool.a("\u00fd", (Object)this, (long)6781242314096507558L, (long)var2_2);
            
                {
                    if (v1 == false) break block29;
                }
                v4 = this.N.a();
                
                
                if (!v4) break block29;
            
                v6 = var1_1.d instanceof DeathScreen;
            
                if (v6) break block30;
            }
            return;
        }
        var9_6 = ClientComponent138.a(new Object[0]).iterator();
        while (true) {
            if (!var9_6.hasNext()) {
                return;
            }
            var10_7 = (Entity)var9_6.next();
            
            v8 = var10_7;
        
            {
                if (!(v8 instanceof Player)) continue;
            }
            var11_8 = (Player)var10_7;
            
            cfr_temp_0 = var11_8.getHealth() - 0.0f;
            v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
        
            {
                if (v11 <= 0) continue;
                v15 = this.af.containsKey(ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2));
            }
            if (!v15) ** GOTO lbl78
            var12_9 = (Pair)this.af.get(ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2));
            
            this.af.put(ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2), Pair.of((Object)((Integer)var12_9.getFirst()), (Object)((Integer)var12_9.getSecond() + 1)));
            v16 = new Object[4];
            v16[3] = (int)((Integer)var12_9.getSecond());
            v16[2] = (int)((Integer)var12_9.getFirst());
            v16[1] = var6_4;
            v16[0] = ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2);
            v17 = new Object[3];
            v17[2] = var4_3;
            v17[1] = new Object[0];
            v17[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)6689679442030442343L, (long)var2_2);
            ChatImpl.c(v17);
            continue;
lbl78:
            // 1 sources

            v18 = this.af;
            v19 = ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2);
        
            v18.put(v19, Pair.of((Object)0, (Object)1));
            v21 = new Object[4];
            v21[3] = 1;
            v21[2] = 0;
            v21[1] = var6_4;
            v21[0] = ZkmStringPool.a("\u00fd", (Object)var11_8.getName(), (long)6840092771269499867L, (long)var2_2);
            v22 = new Object[3];
            v22[2] = var4_3;
            v22[1] = new Object[0];
            v22[0] = ZkmStringPool.a("\u00fd", (Object)this, (Object)v21, (long)6689679442030442343L, (long)var2_2);
            ChatImpl.c(v22);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ClientComponent8 clientComponent8) {
        boolean bl;
        long l;
        long l2 = l = bb ^ 0x70BBB16539C2L;
        long l3 = l2 ^ 0x4CEE3356D9B9L;
        long l4 = l2 ^ 0x349247068235L;
        CallSite callSite = ZkmStringPool.a("r", (long)-3215051325328092850L, (long)l);
        
        if (clientComponent8.b == SequentialVanillaMode.Vanilla) return;
    
        {
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3179615433083362013L, (long)l) != false) return;
        }
        boolean bl2 = this.I.a();
        
        
        if (!bl2) return;
    
        Object[] objectArray = new Object[2];
        objectArray[1] = 10000.0;
        objectArray[0] = l4;
        bl = this.ae.a(objectArray);
    
        if (!bl) {
            return;
        }
        AABB aABB = ExtraChat.l.player.getBoundingBox().inflate(4.0);
        List list = ExtraChat.l.level.getEntitiesOfClass(Player.class, aABB, player -> {
            Player player2;
            CallSite callSite;
            long l;
            long l2;
            block7: {
                l2 = bb ^ 0x51E747881FCFL;
                l = l2 ^ 0x11F92972DABEL;
                callSite = ZkmStringPool.a("r", (long)-761963179436230845L, (long)l2);
                
                player2 = player;
                if (callSite == null) break block7;
            
                {
                    if (player2 == ExtraChat.l.player) return false;
                }
                player2 = player;
            }
            
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = player2;
            Object object = ZkmStringPool.a("r", (Object)objectArray, (long)-650618520261754275L, (long)l2);
            if (callSite == null) return object;
            if (object) return false;
            return 1;
        
        });
        for (Player player2 : list) {
            block25: {
                boolean bl3;
                
                bl3 = this.ad.containsKey(player2);
            
                {
                    if (!bl3) break block25;
                }
                
                long l5 = System.currentTimeMillis() - (Long)this.ad.get(player2) - mb;
                if ((l5 == 0L ? 0 : (l5 < 0L ? -1 : 1)) < 0) {
                    continue;
                }
            
            }
            String string = (String)((Object)ZkmStringPool.a("\u00fd", (Object)player2.getName(), (long)-3390376838748187195L, (long)l)) + Z[(int)(Math.random() * (double)Z.length)];
            ExtraChat.l.player.connection.sendChat(string);
            this.ad.put(player2, System.currentTimeMillis());
            this.ae.a(new Object[0]);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState9 moduleState9) {
        Object object;
        long l;
        long l2;
        long l3;
        long l4;
        block6: {
            block7: {
                long l5 = l4 = bb ^ 0x23B40C922BBFL;
                long l6 = l5 ^ 0x435FEA5307A8L;
                l3 = l5 ^ 0x4695EE757A06L;
                l2 = l5 ^ 0xD20A356B6FDL;
                l = l5 ^ 0x7F30CDEF30D9L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4531601073758239949L, (long)l4);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = ZkmStringPool.a("\u00fd", (Object)moduleState9.a(new Object[0]), (long)-4427138257968117832L, (long)l4);
                objectArray[0] = l6;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4190211369688686718L, (long)l4);
                if (callSite == null) break block6;
            
                {
                    if (object == false) break block7;
                }
                moduleState9.b(new Object[]{true});
                return;
            }
            object = this.F.a();
        }
        if (object != false) {
            Object object2 = moduleState9.a(new Object[0]);
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = Float.valueOf(this.G.a((Object[])new Object[0]).c);
            objectArray2[0] = l2;
            int n = this.G.a((Object[])new Object[0]).b.a(objectArray).f(objectArray2);
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)("<" + this.aa.format(new Date()) + "> "), (long)-4412672202633538642L, (long)l4), (Object)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (Object)ZkmStringPool.a("r", (int)n, (long)-4417825560045314802L, (long)l4), (long)-4463036760519128889L, (long)l4), (long)-4453352661265390529L, (long)l4);
            object2 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (long)-4586524717849713535L, (long)l4), (Object)callSite, (long)-4539757506675641679L, (long)l4), (Object)object2, (long)-4539757506675641679L, (long)l4);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = object2;
            moduleState9.c(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        block50: {
            block49: {
                block48: {
                    block46: {
                        block47: {
                            v0 = var2_2 = ExtraChat.bb ^ 94601221401483L;
                            var4_3 = v0 ^ 89878452783617L;
                            var6_4 = v0 ^ 60344138680220L;
                            var8_5 = ZkmStringPool.a("r", (long)-9139790001171807481L, (long)var2_2);
                            
                            v1 = new Object[1];
                            v1[0] = var4_3;
                            if (!ClientComponent80.a(v1)) {
                                return;
                            }
                        
                            var11_6 /* !! */  = var1_1.c;
                            
                            v3 = var11_6 /* !! */  instanceof ClientboundPlayerChatPacket;
                            if (var8_5 == null) break block46;
                            if (!v3) break block47;
                        
                            var9_7 = (ClientboundPlayerChatPacket)var11_6 /* !! */ ;
                            var11_6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-9132675799145035588L, (long)var2_2), (long)-9194062575365427702L, (long)var2_2);
                            
                            v5 = new Object[2];
                            v5[1] = var11_6 /* !! */ ;
                            v5[0] = var6_4;
                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-8796351082578616394L, (long)var2_2) != false) {
                                return;
                            }
                        
                            
                            v7 = ZkmStringPool.a("\u00fd", (Object)this, (long)-9057588371227334927L, (long)var2_2);
                        
                            if (v7 == false) return;
                            if (this.J.a() == ListAllMode.Off) return;
                            var12_8 = ExtraChat.l.getConnection().getPlayerInfo((UUID)ZkmStringPool.a("\u00fd", (Object)var9_7, (long)-9137130054979591105L, (long)var2_2));
                            
                            if (var12_8 == null) return;
                        
                            
                            v10 = var12_8.getProfile();
                        
                            {
                                if (v10.id().equals(ExtraChat.l.player.getGameProfile().id()) != false) return;
                            }
                            var13_10 = var12_8.getProfile().name();
                            
                            v13 = this;
                        
                            {
                                if (v13.J.a() == ListAllMode.All) ** GOTO lbl70
                            }
                            
                            var15_12 = var13_10;
                            if (this.K.c(new Object[0]).stream().anyMatch((Predicate<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onPacket$0(java.lang.String java.lang.String ), (Ljava/lang/String;)Z)((String)var15_12)) == false) return;
lbl70:
                            // 2 sources

                            ExtraChat.l.player.connection.sendChat((String)var11_6 /* !! */ );
                            return;
                        
                        }
                        var11_6 /* !! */  = var1_1.c;
                        
                        v3 = var11_6 /* !! */  instanceof ClientboundSystemChatPacket;
                    
                    }
                    if (v3 == false) return;
                    var10_13 = (ClientboundSystemChatPacket)var11_6 /* !! */ ;
                    var11_6 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)var10_13, (long)-9198772227167009907L, (long)var2_2), (long)-9026391729378130036L, (long)var2_2);
                    
                    v18 = new Object[2];
                    v18[1] = var11_6 /* !! */ ;
                    v18[0] = var6_4;
                    v19 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-8796351082578616394L, (long)var2_2);
                    if (var8_5 == null) break block48;
                    if (v19 != false) {
                        return;
                    }
                
                    
                    v19 = ZkmStringPool.a("\u00fd", (Object)this, (long)-9057588371227334927L, (long)var2_2);
                
                }
                if (v19 == false) return;
                if (this.J.a() == ListAllMode.Off) return;
                var12_9 = ExtraChat.ac.matcher((CharSequence)var11_6 /* !! */ );
                
                v22 = var12_9;
                if (var8_5 == null) break block49;
            
                {
                    if (v22.matches() == false) return;
                }
                v22 = var12_9;
            }
            var13_11 = v22.group(1);
            var14_14 = var12_9.group(2);
            
            if (var13_11.equalsIgnoreCase(ExtraChat.l.player.getGameProfile().name()) != false) return;
        
            {
                v28 = this;
                if (var8_5 == null) break block50;
                if (v28.J.a() == ListAllMode.All) ** GOTO lbl139
            }
            v28 = this;
        }
        
        var16_15 = var13_11;
        if (v28.K.c(new Object[0]).stream().anyMatch((Predicate<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onPacket$1(java.lang.String java.lang.String ), (Ljava/lang/String;)Z)((String)var16_15)) == false) return;
lbl139:
        // 2 sources

        ExtraChat.l.player.connection.sendChat(var14_14);
        return;
    
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] var1_1) {
        block79: {
            block78: {
                block73: {
                    block74: {
                        block69: {
                            block77: {
                                block70: {
                                    block65: {
                                        block66: {
                                            block63: {
                                                block64: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var4_3 = (String)var1_1[1];
                                                    var2_2 = ExtraChat.bb ^ var2_2;
                                                    var5_4 = ZkmStringPool.a("r", (long)3109344613592426761L, (long)var2_2);
                                                    
                                                    v0 = this.T.a();
                                                    if (var5_4 == null) break block63;
                                                    if (!v0) break block64;
                                                    ** GOTO lbl14
                                                
                                                }
                                                v0 = this.Q.a();
                                            }
                                            
                                            v2 = var5_4;
lbl37:
                                            // 2 sources

                                            if (var2_2 > 0L) {
                                                if (v2 == null) break block65;
                                                if (!v0) break block66;
                                            }
                                            ** GOTO lbl80
                                        
                                            var6_5 = ExtraChat.W;
                                            var7_6 = ((String[])var6_5).length;
                                            var8_8 = 0;
                                            while (var8_8 < var7_6) {
                                                block67: {
                                                    block68: {
                                                        var9_9 = var6_5[var8_8];
                                                        
                                                        v7 = var5_4;
                                                        if (var2_2 <= 0L) break block67;
                                                        if (v7 == null) break block68;
                                                        v0 = var4_3.contains((CharSequence)var9_9);
                                                        if (var5_4 == null) break block65;
                                                        ** GOTO lbl65
                                                    
                                                        ++var8_8;
                                                    }
                                                    v7 = var5_4;
                                                }
                                                if (v7 != null) continue;
                                            }
                                        }
                                        v11 = this.S.a();
                                        if (var2_2 <= 0L) break block77;
                                        v0 = v11;
                                    }
                                    
                                    v2 = var5_4;
lbl80:
                                    // 2 sources

                                    if (var2_2 >= 0L) {
                                        if (v2 == null) break block69;
                                        if (!v0) break block70;
                                    }
                                    ** GOTO lbl125
                                
                                    var6_5 = ExtraChat.Y;
                                    var7_6 = ((String[])var6_5).length;
                                    var8_8 = 0;
                                    while (var8_8 < var7_6) {
                                        block71: {
                                            block72: {
                                                var9_9 = var6_5[var8_8];
                                                
                                                v13 = var5_4;
                                                if (var2_2 <= 0L) break block71;
                                                if (v13 == null) break block72;
                                                v0 = var4_3.contains((CharSequence)var9_9);
                                                if (var5_4 == null) break block69;
                                                ** GOTO lbl108
                                            
                                                ++var8_8;
                                            }
                                            v13 = var5_4;
                                        }
                                        if (v13 != null) continue;
                                    }
                                }
                                v17 = this;
                                if (var2_2 < 0L) break block78;
                                v11 = v17.R.a();
                            }
                            v0 = v11;
                        }
                        
                        v2 = var5_4;
lbl125:
                        // 2 sources

                        if (var2_2 > 0L) {
                            if (v2 == null) break block73;
                            if (!v0) break block74;
                        }
                        ** GOTO lbl168
                    
                        var6_5 = ExtraChat.X;
                        var7_6 = ((String[])var6_5).length;
                        var8_8 = 0;
                        while (var8_8 < var7_6) {
                            block75: {
                                block76: {
                                    var9_9 = var6_5[var8_8];
                                    
                                    v19 = var5_4;
                                    if (var2_2 <= 0L) break block75;
                                    if (v19 == null) break block76;
                                    v0 = var4_3.contains((CharSequence)var9_9);
                                    if (var5_4 == null) break block73;
                                    ** GOTO lbl153
                                
                                    ++var8_8;
                                }
                                v19 = var5_4;
                            }
                            if (v19 != null) continue;
                        }
                    }
                    v23 = this.U.c(new Object[0]);
                    if (var2_2 <= 0L) break block79;
                    v0 = v23.isEmpty();
                }
                
                v2 = var5_4;
lbl168:
                // 2 sources

                if (v2 == null) return v0;
                if (v0 != false) return false;
            
                v17 = this;
            }
            v23 = v17.U.c(new Object[0]);
        }
        var6_5 = v23.iterator();
        do {
            if (var6_5.hasNext() == false) return false;
            var7_7 = (String)var6_5.next();
            
            v0 = var4_3.contains(var7_7);
            v25 = var5_4;
            if (var2_2 > 0L) {
                if (v25 == null) return v0;
                v25 = var5_4;
            }
            if (v25 == null) return v26;
            ** GOTO lbl192
        
        } while (var5_4 != null);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        block16: {
            var1_1 = (String)var0[0];
            var2_2 = (Long)var0[1];
            var2_2 = ExtraChat.bb ^ var2_2;
            var5_3 = 0;
            var6_4 = var1_1.toCharArray();
            var7_5 = var6_4.length;
            var8_6 = 0;
            var4_7 = ZkmStringPool.a("r", (long)-7716439515031873850L, (long)var2_2);
            while (var8_6 < var7_5) {
                block14: {
                    block15: {
                        var9_8 = var6_4[var8_6];
                        
                        v0 = var4_7;
                        if (var2_2 < 0L) break block14;
                        if (v0 == null) break block15;
                    
                        {
                            v3 = Character.isDigit(var9_8);
                            v4 = var4_7;
                            if (var2_2 < 0L) ** GOTO lbl39
                            if (v4 == null) break block16;
                        }
                        if (v3 != 0) {
                            ++var5_3;
                        }
                        ++var8_6;
                    }
                    v0 = var4_7;
                }
                if (v0 != null) continue;
                {
                }
            }
            if (var2_2 <= 0L) return (boolean)0;
            v3 = var5_3;
        }
        
        v4 = var4_7;
lbl39:
        // 2 sources

        if (v4 == null) return (boolean)v3;
    
        {
            if (v3 < ExtraChat.x.M.a(new Object[0])) return (boolean)0;
        }
        return (boolean)1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] var1_1) {
        block66: {
            block64: {
                block65: {
                    block63: {
                        block61: {
                            block62: {
                                block59: {
                                    block60: {
                                        block57: {
                                            block58: {
                                                var5_2 = (String)var1_1[0];
                                                var3_3 = (Long)var1_1[1];
                                                var6_4 = (Integer)var1_1[2];
                                                var2_5 = (Integer)var1_1[3];
                                                var3_3 = ExtraChat.bb ^ var3_3;
                                                var7_6 = ZkmStringPool.a("r", (long)1596410938515149832L, (long)var3_3);
                                                
                                                v0 = var6_4;
                                                if (var7_6 == null) break block57;
                                                if (v0 != 0) break block58;
                                                ** GOTO lbl16
                                            
                                            }
                                            v0 = var6_4;
                                        }
                                        
                                        v2 = var7_6;
lbl39:
                                        // 2 sources

                                        if (v2 == null) break block59;
                                        if (v0 != 0) break block60;
                                        ** GOTO lbl45
                                    
                                    }
                                    v0 = var2_5;
                                }
                                
                                v7 = var7_6;
lbl68:
                                // 2 sources

                                if (v7 == null) break block61;
                                if (v0 != 0) break block62;
                                ** GOTO lbl74
                            
                            }
                            v0 = var6_4;
                        }
                        v12 = 1;
                    }
                    
                    v13 = var7_6;
lbl100:
                    // 2 sources

                    if (v13 == null) break block64;
                    if (v0 != v12) break block65;
                    ** GOTO lbl106
                
                }
                v0 = var6_4;
                v12 = 1;
            }
            
            if (var3_3 < 0L) break block66;
            v18 = var7_6;
lbl132:
            // 2 sources

            if (v18 == null) break block66;
            if (v0 == v12) {
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>" + var5_2 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>" + var2_5 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>";
            }
        
            v0 = var2_5;
            v12 = 1;
        }
        
        if (v0 == v12) {
            return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>" + var5_2 + " " + var6_4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>";
        }
    
        var8_7 = var2_5;
        var9_8 = var6_4;
        var10_9 = var5_2;
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>" + var10_9 + " " + var9_8 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>" + var8_7 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mv.a>";
    }

    @Override
    public JsonObject b(Object[] objectArray) {
        JsonObject jsonObject;
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        JsonObject jsonObject2 = super.b(objectArray2);
        JsonObject jsonObject3 = jsonObject = new JsonObject();
        this.af.forEach((string, pair) -> {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("kills", (Number)pair.getFirst());
            jsonObject2.addProperty("deaths", (Number)pair.getSecond());
            jsonObject3.add(string, (JsonElement)jsonObject2);
        });
        jsonObject2.add("Scores", (JsonElement)jsonObject);
        return jsonObject2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public ExtraChat a(Object[] objectArray) {
        String string;
        JsonObject jsonObject;
        block5: {
            JsonObject jsonObject2;
            block6: {
                long l = (Long)objectArray[0];
                jsonObject2 = (JsonObject)objectArray[1];
                long l2 = (l = bb ^ l) ^ 0x33FB27BEAE86L;
                CallSite callSite = ZkmStringPool.a("r", (long)-8587877903843407106L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = jsonObject2;
                super.b(objectArray2);
                CallSite callSite2 = callSite;
                
                jsonObject = jsonObject2;
                string = "Scores";
                if (callSite2 == null) break block5;
            
                if (jsonObject.has(string)) break block6;
                return this;
            }
            jsonObject = jsonObject2;
            string = "Scores";
        }
        JsonObject jsonObject3 = jsonObject.getAsJsonObject(string);
        jsonObject3.entrySet().forEach(entry -> {
            JsonObject jsonObject = ((JsonElement)entry.getValue()).getAsJsonObject();
            this.af.put((String)entry.getKey(), Pair.of((Object)jsonObject.get("kills").getAsInt(), (Object)jsonObject.get("deaths").getAsInt()));
        });
        return this;
    }

    @Override
    public Module b(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x680242424314L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = jsonObject;
        objectArray2[0] = l2;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)2718616922434461785L, (long)l);
    }

    private static /* synthetic */ boolean lambda$onPacket$1(String string, String string2) {
        return string2.equalsIgnoreCase(string);
    }

    private static /* synthetic */ boolean lambda$onPacket$0(String string, String string2) {
        return string2.equalsIgnoreCase(string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 101126716059026L;
        long l = bb ^ 0x7CA85325524BL;
        fb = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7907349364642274928L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                mb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ExtraChat();
                V = Pattern.compile("^[a@][s\\$][s\\$]$|[a@][s\\$][s\\$]h[o0][l1][e3][s\\$]?|b[a@][s\\$][t\\+][a@]rd|b[e3][a@][s\\$][t\\+][i1][a@]?[l1]([i1][t\\+]y)?|b[e3][a@][s\\$][t\\+][i1][l1][i1][t\\+]y|b[e3][s\\$][t\\+][i1][a@][l1]([i1][t\\+]y)?|b[i1][t\\+]ch[s\\$]?|b[i1][t\\+]ch[e3]r[s\\$]?|b[i1][t\\+]ch[e3][s\\$]|b[i1][t\\+]ch[i1]ng?|b[l1][o0]wj[o0]b[s\\$]?|c[l1][i1][t\\+]|^(c|k|ck|q)[o0](c|k|ck|q)[s\\$]?$|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[e3]d|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[e3]r|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[i1]ng|(c|k|ck|q)[o0](c|k|ck|q)[s\\$]u(c|k|ck|q)[s\\$]|^cum[s\\$]?$|cumm??[e3]r|cumm?[i1]ngcock|(c|k|ck|q)um[s\\$]h[o0][t\\+]|(c|k|ck|q)un[i1][l1][i1]ngu[s\\$]|(c|k|ck|q)un[i1][l1][l1][i1]ngu[s\\$]|(c|k|ck|q)unn[i1][l1][i1]ngu[s\\$]|(c|k|ck|q)un[t\\+][s\\$]?|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)[e3]r|(c|k|ck|q)un[t\\+][l1][i1](c|k|ck|q)[i1]ng|cyb[e3]r(ph|f)u(c|k|ck|q)|d[a@]mn|d[i1]ck|d[i1][l1]d[o0]|d[i1][l1]d[o0][s\\$]|d[i1]n(c|k|ck|q)|d[i1]n(c|k|ck|q)[s\\$]|[e3]j[a@]cu[l1]|(ph|f)[a@]g[s\\$]?|(ph|f)[a@]gg[i1]ng|(ph|f)[a@]gg?[o0][t\\+][s\\$]?|(ph|f)[a@]gg[s\\$]|(ph|f)[e3][l1][l1]?[a@][t\\+][i1][o0]|(ph|f)u(c|k|ck|q)|(ph|f)u(c|k|ck|q)[s\\$]?|g[a@]ngb[a@]ng[s\\$]?|g[a@]ngb[a@]ng[e3]d|g[a@]y|h[o0]m?m[o0]|h[o0]rny|j[a@](c|k|ck|q)\\-?[o0](ph|f)(ph|f)?|j[e3]rk\\-?[o0](ph|f)(ph|f)?|j[i1][s\\$z][s\\$z]?m?|[ck][o0]ndum[s\\$]?|mast(e|ur)b(8|ait|ate)|n+[i1]+[gq]+[e3]*r+[s\\$]*|n+[i1]+[gq]+[gq]+[a@]+[s\\$]*|[o0]rg[a@][s\\$][i1]m[s\\$]?|[o0]rg[a@][s\\$]m[s\\$]?|p[e3]nn?[i1][s\\$]|p[i1][s\\$][s\\$]|p[i1][s\\$][s\\$][o0](ph|f)(ph|f)|p[o0]rn|p[o0]rn[o0][s\\$]?|p[o0]rn[o0]gr[a@]phy|pr[i1]ck[s\\$]?|pu[s\\$][s\\$][i1][e3][s\\$]|pu[s\\$][s\\$]y[s\\$]?|[s\\$][e3]x|[s\\$]h[i1][t\\+][s\\$]?|[s\\$][l1]u[t\\+][s\\$]?|[s\\$]mu[t\\+][s\\$]?|[s\\$]punk[s\\$]?|[t\\+]w[a@][t\\+][s\\$]?", 2);
                long cfr_ignored_0 = 0x7D101FA7173D4916L ^ l;
                W = new String[]{"discord.gg"};
                X = new String[]{"http", ".com", ".ru", ".net", ".in", ".ir", ".au", ".uk", ".de", ".br", ".xyz", ".org", ".co", ".cc", ".me", ".tk", ".us", ".bar", ".gq", ".nl", ".space"};
                Y = new String[]{"Looking for new anarchy servers?", "I just walked", "I just flew", "I just placed", "I just ate", "I just healed", "I just took", "I just spotted", "I walked", "I flew", "I placed", "I ate", "I healed", "I took", "I gained", "I mined", "I lost", "I moved"};
                Z = new String[]{" can't count to 10", "'s parents pay people to play with them", " still dies to lava at spawn", " thinks bedrock is rare ore", " once tried to use obsidian to make tools", " built a dirt shack 5k out and called it a base", " thinks spawn coords are a secret", " eats spider eyes as a food source", " begs for gear everyday", " still wets the bed", " got lost on the highway at 1k", " thought the world border was a plugin", " once drowned in a 2-block deep river", " thinks crystals are just decoration", " tried to ender pearl through the roof, and died", " keeps getting killed by their own crystals", " calls elytra 'wingy things'", " thought the Nether roof was fake", " made a secret base under spawn", " logs out every time they hear a totem sound", " once tried to craft a nether star", " once bed trapped themselves", " thought water buckets worked in the Nether", " once lost all their stash to a creeper", " brags about walking to 200k like it\u2019s far", " thinks Fit owns the server"};
                ab = Pattern.compile("^(?:<[0-9]{2}:[0-9]{2}>\\s)?<(.*?)>.*");
                ac = Pattern.compile("^(?:<[0-9]{2}:[0-9]{2}>\\s)?<(.+?)>\\s(.+)");
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

