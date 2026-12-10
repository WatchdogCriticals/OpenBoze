/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class Custom
extends Scale {
    public final ToggleOption K;
    public final ClientColorBindingImpl L;
    public final ToggleOption M;
    private static final long P = 134452548672405L;
    private static final Map T = new HashMap(13);

    public Custom(long l, String string, String string2) {
        long l2 = l = P ^ l;
        long l3 = l2 ^ 0x4905A96B6D3DL;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x718507F1FA7FL;
        long l5 = l2 ^ 0x314FB7DC795CL;
        super((short)n, n2, n3, string, string2, 20.0, 20.0);
        this.K = new ToggleOption("Custom", false, "Use custom theme settings");
        this.L = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.j, "Text color", (OptionBase)this.K);
        this.M = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.K);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Boolean bl;
        StringState9 stringState9;
        CallSite callSite;
        Custom custom;
        long l;
        long l2;
        block15: {
            ToggleOption toggleOption;
            block12: {
                block13: {
                    CallSite callSite2;
                    block14: {
                        block11: {
                            Custom custom2;
                            block10: {
                                l2 = (Long)objectArray[0];
                                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                                long l3 = l2;
                                long l4 = l3 ^ 0xA69BB9C3F1AL;
                                l = l3 ^ 0x448D1EED2533L;
                                callSite2 = ZkmStringPool.a("r", (long)-8977030351085358495L, (long)l2);
                                
                                custom = this;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9128743147874790790L, (long)l2);
                                custom2 = this;
                                if (callSite2 != false) break block10;
                            
                                {
                                    if (!custom2.K.a().booleanValue()) break block11;
                                }
                                custom2 = this;
                            }
                            stringState9 = custom2.L.a(new Object[0]);
                            break block14;
                        }
                        stringState9 = HUD.x.J.a(new Object[0]);
                    }
                    
                    toggleOption = this.K;
                    if (callSite2 != false) break block12;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block13;
                    }
                    bl = this.M.a();
                    break block15;
                }
                toggleOption = HUD.x.M;
            }
            bl = toggleOption.a();
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = (boolean)bl;
        objectArray3[2] = stringState9;
        objectArray3[1] = l;
        objectArray3[0] = callSite;
        ZkmStringPool.a("\u00fd", (Object)custom, (Object)objectArray3, (long)-8981879986437162900L, (long)l2);
    }

    public abstract String d(Object[] var1);

    private static String c(byte[] byArray) {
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

