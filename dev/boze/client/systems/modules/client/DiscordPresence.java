/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting6;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.data.VersionInfo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.discordipc.DiscordIPC;
import meteordevelopment.discordipc.RichPresence;
import meteordevelopment.orbit.EventHandler;
import org.meteordev.starscript.Script;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class DiscordPresence
extends Module {
    public static final String x;
    public static DiscordPresence y;
    public final ToggleOption z;
    public final ValueSetting6 A;
    public final ValueSetting6 B;
    private RichPresence C;
    private String D;
    private Script E;
    private String F;
    private Script G;
    private String H;
    private String I;
    private int J;
    private static final long K;
    private static final Map N;

    public DiscordPresence() {
        long l = K ^ 0x35F2A50BD0F7L;
        long l2 = l ^ 0x4349F71D3E3CL;
        super("DiscordPresence", "Boze Discord Presence", HudGraphMode.Client, l2);
        this.z = new ToggleOption("Custom", false, "Use custom details / state text.\nSet with .rpc details <text> and .rpc state <text>.\nText is formatted (e.g. {player.name}, {server.address}).\n");
        this.A = new ValueSetting6("Details", x, "Custom details line", this.z::a);
        this.B = new ValueSetting6("State", "https://boze.dev/", "Custom state line", this.z::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] var1_1) {
        block27: {
            block28: {
                block26: {
                    block22: {
                        block23: {
                            block29: {
                                block24: {
                                    block25: {
                                        var2_2 = (Long)var1_1[0];
                                        v0 = var2_2;
                                        var4_3 = v0 ^ 42216146542024L;
                                        var6_4 = v0 ^ 67729309761020L;
                                        var8_5 = ZkmStringPool.a("r", (long)-517559423617347467L, (long)var2_2);
                                        
                                        v1 /* !! */  = DiscordIPC.isConnected();
                                        if (var8_5 != false) break block22;
                                    
                                        {
                                            if (v1 /* !! */ ) break block23;
                                            v5 = VersionInfo.b;
                                            if (var2_2 < 0L) break block24;
                                            if (v5 == 0) break block25;
                                        }
                                        v6 = 0L;
                                        break block29;
                                    }
                                    v5 = 10960;
                                }
                                v6 = 0L;
                            }
                            
                            v1 /* !! */  = DiscordIPC.start(v6, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onEnable$0(), ()V)());
                            if (var2_2 <= 0L) break block22;
                        
                            {
                                if (v1 /* !! */ ) break block23;
                            }
                            v9 = new Object[2];
                            v9[1] = var6_4;
                            v9[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)-407551864203720644L, (long)var2_2);
                            return;
                        }
                        
                        if (var2_2 > 0L) {
                            this.C = new RichPresence();
                        }
                        v1 /* !! */  = VersionInfo.b;
                    
                    }
                    
                    if (var2_2 >= 0L) {
                        if (!v1 /* !! */ ) break block26;
                    }
                    ** GOTO lbl70
                
                    {
                        this.C.setLargeImage("<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>");
                        if (var2_2 <= 0L) break block27;
                        v1 /* !! */  = var8_5;
lbl70:
                        // 2 sources

                        if (!v1 /* !! */ ) break block28;
                    }
                }
                this.C.setLargeImage("<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.k>");
            }
            this.C.setStart(Instant.now().getEpochSecond());
            this.H = null;
            this.I = null;
            this.J = 0;
            v13 = new Object[2];
            v13[1] = var4_3;
            v13[0] = true;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-479882252946734609L, (long)var2_2);
        }
    }

    @Override
    public void l() {
        DiscordIPC.stop();
        this.H = null;
        this.I = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        boolean bl;
        DiscordPresence discordPresence;
        long l;
        long l2;
        block12: {
            block13: {
                DiscordPresence discordPresence2;
                CallSite callSite;
                block10: {
                    block11: {
                        l2 = K ^ 0x2D7E05144452L;
                        l = l2 ^ 0x3BEF5DAA894BL;
                        callSite = ZkmStringPool.a("r", (long)7805406623729468662L, (long)l2);
                        
                        discordPresence2 = this;
                        if (callSite != false) break block10;
                    
                        if (discordPresence2.C != null) break block11;
                        return;
                    }
                    discordPresence2 = this;
                }
                
                discordPresence = discordPresence2;
                bl = discordPresence2.J + 1;
                if (callSite != false) break block12;
            
                discordPresence.J = bl;
                if (bl >= 20 != 0) break block13;
                return;
            }
            this.J = 0;
            discordPresence = this;
            bl = false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = bl;
        ZkmStringPool.a("\u00fd", (Object)discordPresence, (Object)objectArray, (long)7913950618083464556L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block27: {
                            block20: {
                                block21: {
                                    block19: {
                                        block26: {
                                            block18: {
                                                block17: {
                                                    var2_2 = (Boolean)var1_1[0];
                                                    var3_3 = (Long)var1_1[1];
                                                    v0 = var3_3 = DiscordPresence.K ^ var3_3;
                                                    var5_4 = v0 ^ 75961853924577L;
                                                    var7_5 = v0 ^ 100302401913763L;
                                                    var9_6 = ZkmStringPool.a("r", (long)-3897063728613771856L, (long)var3_3);
                                                    
                                                    v1 = this;
                                                    if (var9_6 == false) break block17;
                                                
                                                    {
                                                        if (!v1.z.a().booleanValue()) break block18;
                                                    }
                                                    v1 = this;
                                                }
                                                v4 = new Object[2];
                                                v4[1] = this.A.b(new Object[0]);
                                                v4[0] = var7_5;
                                                v5 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)-3852585734891851196L, (long)var3_3);
                                                break block26;
                                            }
                                            v5 = DiscordPresence.x;
                                        }
                                        var10_7 = v5;
                                        
                                        v6 = this;
                                        if (var9_6 == false) break block19;
                                    
                                        {
                                            v9 = v6.z.a().booleanValue();
                                            if (var3_3 <= 0L) break block20;
                                            if (v9 == 0) break block21;
                                        }
                                        v6 = this;
                                    }
                                    v10 = new Object[2];
                                    v10[1] = this.B.b(new Object[0]);
                                    v10[0] = var5_4;
                                    v11 = ZkmStringPool.a("\u00fd", (Object)v6, (Object)v10, (long)-3990643392311627887L, (long)var3_3);
                                    break block27;
                                }
                                v9 = 12503;
                            }
                            v11 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/k7.a>";
                        }
                        var11_8 = v11;
                        var12_9 = var2_2;
                        
                        v12 = var10_7.equals(this.H);
                        v13 = var9_6;
                        if (var3_3 >= 0L) {
                            if (v13 == false) break block22;
                            if (v12) break block23;
                        }
                        ** GOTO lbl79
                    
                        this.C.setDetails(var10_7);
                        this.H = var10_7;
                        var12_9 = true;
                    }
                    v12 = var11_8.equals(this.I);
                }
                
                if (var3_3 < 0L) break block24;
                v13 = var9_6;
lbl79:
                // 2 sources

                if (v13 == false) break block24;
                if (v12) break block25;
            
                this.C.setState(var11_8);
                this.I = var11_8;
                var12_9 = true;
            }
            v12 = var12_9;
        }
        
        if (v12 == false) return;
        DiscordIPC.setActivity(this.C);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        String string;
        String string2;
        block31: {
            long l;
            String string3;
            long l2;
            block30: {
                Script script;
                long l3;
                block32: {
                    String string4;
                    block29: {
                        CallSite callSite;
                        block27: {
                            block28: {
                                l2 = (Long)objectArray[0];
                                string3 = (String)objectArray[1];
                                long l4 = l2 = K ^ l2;
                                l3 = l4 ^ 0x40651B6337C9L;
                                l = l4 ^ 0x4FCE45710D1DL;
                                callSite = ZkmStringPool.a("r", (long)-6432759650772087266L, (long)l2);
                                
                                string4 = string3;
                                if (callSite != false) break block27;
                            
                                {
                                    if (string4 == null) break block28;
                                    if (string3.isEmpty()) break block28;
                                }
                                if (string3.indexOf(123) >= 0) break block32;
                            }
                            string4 = string3;
                        }
                        
                        if (callSite != false) return string4;
                        if (string4 != null) break block29;
                        return "";
                    
                    }
                    string4 = string3;
                    return string4;
                }
                
                if (!string3.equals(this.D)) {
                    this.D = string3;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string3;
                    objectArray2[0] = l3;
                    this.E = PlayerComponent2.a(objectArray2);
                }
            
                
                script = this.E;
            
                {
                    if (script != null) break block30;
                    return string3;
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = this.E;
            string2 = PlayerComponent2.i(objectArray3);
            
            if (string2 != null) break block31;
        
            string = string3;
            return string;
        }
        string = string2;
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String c(Object[] objectArray) {
        String string;
        String string2;
        block31: {
            long l;
            String string3;
            long l2;
            block30: {
                Script script;
                long l3;
                block32: {
                    String string4;
                    block29: {
                        CallSite callSite;
                        block27: {
                            block28: {
                                l2 = (Long)objectArray[0];
                                string3 = (String)objectArray[1];
                                long l4 = l2 = K ^ l2;
                                l3 = l4 ^ 0x5E4A5D3BA08BL;
                                l = l4 ^ 0x51E103299A5FL;
                                callSite = ZkmStringPool.a("r", (long)3606430323628723798L, (long)l2);
                                
                                string4 = string3;
                                if (callSite == false) break block27;
                            
                                {
                                    if (string4 == null) break block28;
                                    if (string3.isEmpty()) break block28;
                                }
                                if (string3.indexOf(123) >= 0) break block32;
                            }
                            string4 = string3;
                        }
                        
                        if (callSite == false) return string4;
                        if (string4 != null) break block29;
                        return "";
                    
                    }
                    string4 = string3;
                    return string4;
                }
                
                if (!string3.equals(this.F)) {
                    this.F = string3;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = string3;
                    objectArray2[0] = l3;
                    this.G = PlayerComponent2.a(objectArray2);
                }
            
                
                script = this.G;
            
                {
                    if (script != null) break block30;
                    return string3;
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = this.G;
            string2 = PlayerComponent2.i(objectArray3);
            
            if (string2 != null) break block31;
        
            string = string3;
            return string;
        }
        string = string2;
        return string;
    }

    private static /* synthetic */ void lambda$onEnable$0() {
        System.out.println("Started Discord Presence Controller");
    }

    static {
        String string;
        K = 1632098922247L;
        long l = K ^ 0xC179D7AAF70L;
        N = new HashMap(13);
        
        string = VersionInfo.b ? "Boze Client Beta" : "Boze Client";
    
        x = string;
        y = new DiscordPresence();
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

