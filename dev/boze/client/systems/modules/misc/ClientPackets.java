/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.TickSecondMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.systems.modules.graph.FromZero;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class ClientPackets
extends FromZero {
    public static final ClientPackets U;
    private final ModeOption V;
    private int W;
    private static final long X;
    private static final Map mb;
    private static final long nb;

    public ClientPackets() {
        long l;
        long l2 = l = X ^ 0x16E9743DB8C8L;
        long l3 = l2 ^ 0x39E1D28A8351L;
        long l4 = l2 ^ 0x66081B8F3102L;
        super("ClientPackets", l4, "Graphs outbound packets");
        this.V = new ModeOption("Mode", TickSecondMode.Second, "Count per tick or per second");
        Object[] objectArray = new Object[2];
        objectArray[1] = true;
        objectArray[0] = l3;
        this.K.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        block6: {
            ClientPackets clientPackets;
            block5: {
                long l = X ^ 0x6783CED25802L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3017625151498257621L, (long)l);
                
                clientPackets = this;
                if (callSite != null) break block5;
            
                {
                    if (clientPackets.V.a() != TickSecondMode.Tick) break block6;
                }
                clientPackets = this;
            }
            ++clientPackets.W;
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
    public void a(SingletonHolder7 var1_1) {
        v0 = var2_2 = ClientPackets.X ^ 124578923235866L;
        var4_3 = v0 ^ 7073104465372L;
        var6_4 = v0 ^ 124602738852525L;
        var8_5 = ZkmStringPool.a("r", (long)-4321437867998156493L, (long)var2_2);
        
        v1 = new Object[1];
        v1[0] = var4_3;
        if (!ClientComponent80.a(v1)) {
            return;
        }
    
        
        v3 = this;
    
        {
            if (v3.V.a() != TickSecondMode.Second) ** GOTO lbl54
            if (ClientPackets.l.player.tickCount % (int)ClientPackets.nb != 0) return;
        }
        
        v8 = ClientPackets.l.getConnection();
    
        {
            if (v8 == null) return;
        }
        
        if (ClientPackets.l.getConnection().getConnection() == null) {
            return;
        }
    
        
        v12 = new Object[2];
        v12[1] = var6_4;
        v12[0] = (double)ZkmStringPool.a("\u00fd", (Object)ClientPackets.l.getConnection().getConnection(), (long)-4063987339406190878L, (long)var2_2);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-4226821033559420526L, (long)var2_2);
        return;
lbl54:
        // 1 sources

        v13 = new Object[2];
        v13[1] = var6_4;
        v13[0] = (double)this.W;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-4226821033559420526L, (long)var2_2);
        v14 = this;
    
        v14.W = 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        X = 47751968099294L;
        mb = new HashMap(13);
        long l = X ^ 0x6BDD3867B403L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7610067647653194505L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                nb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                U = new ClientPackets();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

