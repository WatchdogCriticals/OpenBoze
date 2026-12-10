/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.RemotePlayer
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.ZeroPingMode;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.mixininterfaces.IOtherClientPlayerEntity;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.FakePlayer;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class AntiBots
extends Module {
    public static final AntiBots x;
    private final ToggleOption y;
    private final ValueSetting2 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private static final long D;
    private static final Map G;

    private AntiBots() {
        long l;
        long l2 = l = D ^ 0x22F3EB511C0L;
        long l3 = l2 ^ 0x40C478C34B5DL;
        long l4 = l2 ^ 0x6BF6A03D4A50L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        super("AntiBots", "Detects bots and prevents modules from attacking them\nOnly applies to ghost modules\n", HudGraphMode.Legit, l3);
        this.y = new ToggleOption("TicksExisted", true, "Check if entity has existed for a certain amount of ticks");
        this.z = new ValueSetting2(n, (short)n2, "Ticks", 20, (char)n3, 1, 100, 1, "Amount of ticks entity has to exist for before attacking", this.y);
        this.A = new ToggleOption("Moving", true, "Check if entity has moved within visual range");
        this.B = new ToggleOption("Invis", false, "Mark invisible players as bots");
        this.C = new ModeOption("TabList", ZeroPingMode.On, "Tab list check mode\n - Off: Don't check tab list\n - On: Ignore players not present in tab list\n - ZeroPing: Ignore zero-ping players in tab list\n");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        block89: {
            block90: {
                block93: {
                    block91: {
                        block92: {
                            block86: {
                                block87: {
                                    block88: {
                                        block84: {
                                            block85: {
                                                block82: {
                                                    block83: {
                                                        block80: {
                                                            block81: {
                                                                var1_1 = (Player)var0[0];
                                                                var2_2 = (Long)var0[1];
                                                                var4_3 = (var2_2 = AntiBots.D ^ var2_2) ^ 125723978771497L;
                                                                var6_4 = ZkmStringPool.a("r", (long)2081811286274404084L, (long)var2_2);
                                                                
                                                                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)AntiBots.x, (Object)new Object[0], (long)2247847556657788588L, (long)var2_2);
                                                                if (var6_4 == false) break block80;
                                                            
                                                                {
                                                                    if (v0 /* !! */  != false) break block81;
                                                                    return false;
                                                                }
                                                            }
                                                            v0 /* !! */  = (CallSite)AntiBots.x.B.a();
                                                        }
                                                        
                                                        if (var6_4 == false) break block82;
                                                    
                                                        {
                                                            if (v0 /* !! */  == false) break block83;
                                                            v9 = var1_1 instanceof RemotePlayer;
                                                        }
                                                        if (!v9) break block83;
                                                        v0 /* !! */  = (CallSite)var1_1.hasEffect(MobEffects.INVISIBILITY);
                                                        v10 = var6_4;
                                                        if (var2_2 < 0L) ** GOTO lbl56
                                                        if (v10 != false) {
                                                            if (v0 /* !! */  != false) {
                                                                return true;
                                                            } else {
                                                                ** GOTO lbl51
                                                            }
                                                        }
                                                        break block82;
                                                    }
                                                    v0 /* !! */  = (CallSite)AntiBots.x.y.a();
                                                }
                                                
                                                v10 = var6_4;
lbl56:
                                                // 2 sources

                                                if (v10 == false) break block84;
                                            
                                                {
                                                    if (v0 /* !! */  == false) break block85;
                                                    v0 /* !! */  = (CallSite)var1_1.tickCount;
                                                    ** if (var2_2 <= 0L || var6_4 == false) goto lbl-1000
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    if (v0 /* !! */  < AntiBots.x.z.a(new Object[0])) {
                                                        return true;
                                                    } else {
                                                        ** GOTO lbl75
                                                    }
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    break block84;
                                                }
                                            }
                                            
                                            v15 = AntiBots.x;
                                            if (var2_2 < 0L || var6_4 == false) break block86;
                                            v0 /* !! */  = (CallSite)v15.A.a();
                                        
                                        }
                                        
                                        if (v0 /* !! */  == false) break block87;
                                    
                                        {
                                            v20 = var1_1;
                                            if (var6_4 == false) break block88;
                                            if (!(v20 instanceof RemotePlayer)) break block87;
                                        }
                                        v20 = var1_1;
                                    }
                                    var7_5 = (RemotePlayer)v20;
                                    
                                    v21 = ((IOtherClientPlayerEntity)var7_5).hasMoved();
                                    if (var6_4 == false) return v21;
                                    if (v21 != false) return false;
                                    return true;
                                
                                }
                                v15 = AntiBots.x;
                            }
                            
                            v23 = v15.C.a();
                            v24 = ZeroPingMode.On;
                            if (var2_2 <= 0L || var6_4 == false) break block89;
                        
                            {
                                if (v23 != v24) break block90;
                                if (var1_1 instanceof RemotePlayer == false) return (boolean)0;
                            }
                            v32 = FakePlayer.x.E;
                            if (var2_2 < 0L) break block91;
                            if (v32 == null) break block92;
                            v33 = var1_1.getId();
                            v34 = var6_4;
                            if (var2_2 <= 0L) ** GOTO lbl153
                            if (v34 == false) break block93;
                            if (v33 == FakePlayer.x.E.getId()) return (boolean)0;
                        }
                        v32 = var1_1;
                    }
                    v33 = (int)ZkmStringPool.a("\u00fd", (Object)v32.getName(), (long)2093273518074959931L, (long)var2_2).contains("-");
                }
                
                v34 = var6_4;
lbl153:
                // 2 sources

                if (v34 == false) return (boolean)v33;
                if (v33 != 0) return (boolean)0;
                return (boolean)1;
            
            }
            v23 = AntiBots.x.C.a();
            v24 = ZeroPingMode.ZeroPing;
        }
        
        if (v23 != v24) return false;
    
        {
            v38 = new Object[2];
            v38[1] = var4_3;
            v38[0] = var1_1;
            v39 = ClientComponent88.b(v38);
            if (var6_4 == false) return v39;
        }
        if (v39 != false) return false;
        return true;
    }

    public static boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                long l2 = (l = D ^ l) ^ 0x2FD663801167L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7578979074764872510L, (long)l);
                
                bl = entity instanceof Player;
                if (callSite == false) break block2;
                if (!bl) break block3;
            
                Player player = (Player)entity;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = player;
                return (boolean)ZkmStringPool.a("r", (Object)objectArray2, (long)-7559945814630269190L, (long)l);
            }
            bl = false;
        }
        return bl;
    }

    static {
        D = 58463443852113L;
        G = new HashMap(13);
        x = new AntiBots();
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

