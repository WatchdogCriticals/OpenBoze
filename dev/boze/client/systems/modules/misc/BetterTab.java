/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.level.GameType
 */
package dev.boze.client.systems.modules.misc;

import com.mojang.authlib.GameProfile;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Friends;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.UserAgentFileHelper;
import dev.boze.client.utils.data.ClientData20;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BetterTab
extends Module {
    public static final BetterTab x;
    public final ValueSetting2 y;
    public final ValueSetting2 z;
    public final ValueSetting9 A;
    public final ToggleOption B;
    public final ToggleOption C;
    private final ClientColorBindingImpl D;
    public final ClientColorBindingImpl E;
    private static final long F;
    private static final Map I;

    public BetterTab() {
        long l = F ^ 0x5AEB6EF92B86L;
        long l2 = l ^ 0x12244AFE6B44L;
        super("BetterTab", "Better player tab", HudGraphMode.Misc, l2);
        this.y = new ValueSetting2("Size", 750, 50, 1000, 10, "Max players to show in tab");
        this.z = new ValueSetting2("Height", 50, 5, 100, 1, "Max players per column");
        this.A = new ValueSetting9("Scale", 1.0f, 0.1f, 2.0f, 0.05f, "Tab scale");
        this.B = new ToggleOption("ShowPing", true, "Show players' ping instead of bars");
        this.C = new ToggleOption("GameMode", false, "Show gamemode prefix before name");
        this.D = new ClientColorBindingImpl("Friends", ISO88591CryptoHelper3.x, "Color for friends");
        this.E = new ClientColorBindingImpl("Users", ISO88591CryptoHelper3.j, "Color for Boze users", UserAgentFileHelper::a);
        this.p = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.D, this.E}}, (long)-5867067328010169485L, (long)l);
        this.D.o = true;
        this.D.h(new Object[]{ALLSimpleMode.SIMPLE});
        this.E.o = true;
        this.E.h(new Object[]{ALLSimpleMode.SIMPLE});
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState9 a(Object[] var1_1) {
        block21: {
            block19: {
                block20: {
                    var6_2 = (Integer)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    var2_4 = (GameProfile)var1_1[2];
                    var5_5 = (String)var1_1[3];
                    v0 = var7_6 = ((long)var6_2 << 56 | var3_3 << 8 >>> 8) ^ BetterTab.F;
                    var9_7 = v0 ^ 58018973714066L;
                    var11_8 = v0 ^ 9679746006964L;
                    var13_9 = ZkmStringPool.a("r", (long)-9144383639793515721L, (long)var7_6);
                    
                    v1 /* !! */  = UserAgentFileHelper.a();
                    if (var13_9 == null) break block19;
                    if (!v1 /* !! */ ) break block20;
                    ** GOTO lbl19
                
                }
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Friends.x, (Object)new Object[0], (long)-9171996006254335701L, (long)var7_6);
            }
            
            if (var3_3 <= 0L) break block21;
            v4 = var13_9;
lbl47:
            // 2 sources

            if (v4 == null) break block21;
            if (v1 /* !! */  == false) return null;
            ** GOTO lbl53
        
        }
        
        if (v1 /* !! */  == false) return null;
        return this.D.a(new Object[0]);
    
    }

    /*
     * Loose catch block
     */
    private String a(Object[] objectArray) {
        String string;
        block13: {
            block12: {
                long l = (Long)objectArray[0];
                PlayerInfo playerInfo = (PlayerInfo)objectArray[1];
                l = F ^ l;
                GameType gameType = playerInfo.getGameMode();
                
                if (gameType == null) {
                    return "<UNRESOLVED_ZKM_STRING:dev/boze/client/ms.a>";
                }
            
                int n = ClientData20.a[gameType.ordinal()];
                if (l >= 0L) {
                    switch (n) {
                        default: {
                            throw new MatchException(null, null);
                        }
                    }
                }
                break block12;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)3021211312208148805L, (long)l);
                    }
                    case 1: {
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ms.a>";
                        break block13;
                    }
                    case 2: {
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ms.a>";
                        break block13;
                    }
                    case 3: {
                        string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ms.a>";
                        break block13;
                    }
                    case 4: {
                        n = 24075;
                    }
                }
            }
            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ms.a>";
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Component a(Object[] objectArray) {
        CallSite callSite;
        ChatFormatting chatFormatting;
        Object object;
        long l;
        long l2;
        PlayerInfo playerInfo;
        block14: {
            playerInfo = (PlayerInfo)objectArray[0];
            l2 = (Long)objectArray[1];
            long l3 = l2 = F ^ l2;
            long l4 = l3 ^ 0x7D85D3A4ECBAL;
            int n = (int)(l4 >>> 56);
            long l5 = l4 << 8 >>> 8;
            long l6 = l3 ^ 0x1F4A298757B6L;
            long l7 = l3 ^ 0x54FF64A49B4DL;
            l = l3 ^ 0x2FE3E7FD463BL;
            object = playerInfo.getTabListDisplayName();
            CallSite callSite2 = ZkmStringPool.a("r", (long)-1392495145698546045L, (long)l2);
            if (object == null) {
                object = ZkmStringPool.a("r", (Object)playerInfo.getProfile().name(), (long)-1192517267330712034L, (long)l2);
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = ZkmStringPool.a("\u00fd", (Object)object, (long)-1206968092660930040L, (long)l2);
            objectArray2[2] = playerInfo.getProfile();
            objectArray2[1] = l5;
            objectArray2[0] = (int)((byte)n);
            CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1272578522998908560L, (long)l2);
            if (l2 > 0L && callSite3 != null) {
                Object object2 = ZkmStringPool.a("\u00fd", (Object)object, (long)-1206968092660930040L, (long)l2);
                ChatFormatting[] chatFormattingArray = ChatFormatting.values();
                int n2 = chatFormattingArray.length;
                int n3 = 0;
                while (n3 < n2) {
                    CallSite callSite4;
                    block12: {
                        block13: {
                            ChatFormatting chatFormatting2 = chatFormattingArray[n3];
                            
                            callSite4 = callSite2;
                            if (l2 <= 0L) break block12;
                            if (callSite4 == null) break block13;
                        
                            {
                                chatFormatting = chatFormatting2;
                                if (callSite2 == null) break block14;
                            }
                            if (ZkmStringPool.a("r", (Object)chatFormatting, (long)-1394921349720846559L, (long)l2) != null) {
                                object2 = ((String)object2).replace(chatFormatting2.toString(), "");
                            }
                            ++n3;
                        }
                        callSite4 = callSite2;
                    }
                    if (callSite4 != null) continue;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l6;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = Float.valueOf(((StringState9)((Object)callSite3)).c);
                objectArray4[0] = l7;
                callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)object2, (long)-1192517267330712034L, (long)l2), (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)object, (long)-1228739410704491788L, (long)l2), (Object)ZkmStringPool.a("r", (int)((StringState9)((Object)callSite3)).b.a(objectArray3).f(objectArray4), (long)-1224729713345711938L, (long)l2), (long)-1179870080909089417L, (long)l2), (long)-1188147079620441713L, (long)l2);
                if (l2 <= 0L) return callSite;
                object = callSite;
            }
            
            if (this.C.a() == false) return object;
            chatFormatting = ChatFormatting.GRAY;
        
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = playerInfo;
        objectArray5[0] = l;
        callSite = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)(String.valueOf(chatFormatting) + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-1440963052143740921L, (long)l2)) + String.valueOf(ChatFormatting.RESET)), (long)-1192517267330712034L, (long)l2), (Object)object, (long)-1346625463948321023L, (long)l2);
        return callSite;
    }

    static {
        F = 69305584353550L;
        I = new HashMap(13);
        x = new BetterTab();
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

