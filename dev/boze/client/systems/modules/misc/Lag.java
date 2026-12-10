/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.network.protocol.game.ClientboundSystemChatPacket
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.misc.Custom;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public class Lag
extends Custom {
    public static final Lag N;
    private final LongState16 O;
    private static final long Q;
    private static final Map W;

    public Lag() {
        long l = Q ^ 0x208189AA12A2L;
        long l2 = l ^ 0x2BA50DA46E70L;
        super(l2, "Lag", "Shows lag spikes");
        this.O = new LongState16();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block31: {
            Boolean bl;
            StringState9 stringState9;
            String string;
            Lag lag;
            long l;
            long l2;
            block36: {
                block34: {
                    ToggleOption toggleOption;
                    block35: {
                        block33: {
                            Lag lag2;
                            StringBuilder stringBuilder;
                            block32: {
                                boolean bl2;
                                long l3;
                                block30: {
                                    boolean bl3;
                                    boolean bl4;
                                    l2 = (Long)objectArray[0];
                                    GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                    long l4 = l2;
                                    l3 = l4 ^ 0x390D640CD002L;
                                    l = l4 ^ 0x448D1EED2533L;
                                    CallSite callSite = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)l2);
                                    
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = 2500.0;
                                    objectArray2[0] = l3;
                                    bl4 = this.O.a(objectArray2);
                                
                                    {
                                        if (bl4) break block30;
                                    }
                                    boolean bl5 = Lag.l.gui.screen() instanceof ClickGuiScreen;
                                    
                                    
                                    if (!bl5) break block31;
                                
                                    bl3 = ClickGuiScreen.j.k;
                                
                                    if (!bl3) break block31;
                                }
                                long l5 = System.currentTimeMillis() - this.O.a(new Object[0]);
                                stringBuilder = new StringBuilder(Long.toString(l5));
                                
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = 1000.0;
                                objectArray3[0] = l3;
                                bl2 = this.O.a(objectArray3);
                            
                                {
                                    if (bl2) break block32;
                                }
                                while (true) {
                                    
                                    if (stringBuilder.length() >= 4) break;
                                
                                    {
                                        stringBuilder.insert(0, "0");
                                        continue;
                                    }
                                    break;
                                }
                            }
                            String string2 = "Server not responding for " + String.valueOf(stringBuilder) + " ms";
                            
                            lag = this;
                            string = string2;
                            lag2 = this;
                        
                            {
                                if (!lag2.K.a().booleanValue()) break block33;
                            }
                            stringState9 = this.L.a(new Object[0]);
                            break block35;
                        }
                        stringState9 = HUD.x.J.a(new Object[0]);
                    }
                    
                    toggleOption = this.K;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block34;
                    }
                    bl = this.M.a();
                    break block36;
                }
                bl = HUD.x.M.a();
            }
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = (boolean)bl;
            objectArray4[2] = stringState9;
            objectArray4[1] = l;
            objectArray4[0] = string;
            ZkmStringPool.a("\u00fd", (Object)lag, (Object)objectArray4, (long)-8981879986437162900L, (long)l2);
        }
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "";
    }

    @EventHandler
    public void a(ModuleState10 moduleState10) {
        long l = Q ^ 0x239018CDE1F3L;
        
        if (!(moduleState10.c instanceof ClientboundSystemChatPacket)) {
            this.O.a(new Object[0]);
        }
    
    }

    static {
        Q = 129338363937991L;
        W = new HashMap(13);
        N = new Lag();
    }

    private static String d(byte[] byArray) {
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

