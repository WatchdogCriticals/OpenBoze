/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent64;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper2;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper3;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper4;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper5;
import dev.boze.client.systems.modules.movement.speed.SpeedHelper6;
import dev.boze.client.systems.modules.movement.Speed;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class VanillaNCPMode
extends Enum {
    public static final VanillaNCPMode Vanilla;
    public static final VanillaNCPMode NCP;
    public static final VanillaNCPMode Grim;
    public static final VanillaNCPMode Ghost;
    public static final VanillaNCPMode BHop;
    public static final VanillaNCPMode OnGround;
    private ClientComponent64 a;
    private static final /* synthetic */ VanillaNCPMode[] b;
    private static final long c;
    private static final long d;

    public static VanillaNCPMode[] values() {
        return (VanillaNCPMode[])b.clone();
    }

    public static VanillaNCPMode valueOf(String string) {
        return Enum.valueOf(VanillaNCPMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VanillaNCPMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent64 a(Object[] objectArray) {
        ClientComponent64 clientComponent64;
        block15: {
            block16: {
                Speed speed = (Speed)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l = c ^ l;
                long l3 = l2 ^ 0x30CAD7950E08L;
                long l4 = l2 ^ 0x50D07B656EEEL;
                long l5 = l2 ^ 0x34B5FEDCA506L;
                CallSite callSite = ZkmStringPool.a("r", (long)6433815541588679507L, (long)l);
                
                clientComponent64 = this.a;
                if (callSite != null) break block15;
            
                {
                    if (clientComponent64 != null) break block16;
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new SpeedHelper4(speed);
                    case 1 -> new SpeedHelper5(l4, speed);
                    case 2 -> new SpeedHelper2(speed);
                    case 3 -> new SpeedHelper(speed);
                    case 4 -> new SpeedHelper6(speed, l3);
                    case 5 -> new SpeedHelper3(l5, speed);
                };
            }
            clientComponent64 = this.a;
        }
        return clientComponent64;
    }

    private static /* synthetic */ VanillaNCPMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        VanillaNCPMode[] vanillaNCPModeArray = new VanillaNCPMode[(int)d];
        vanillaNCPModeArray[0] = Vanilla;
        vanillaNCPModeArray[1] = NCP;
        vanillaNCPModeArray[2] = Grim;
        vanillaNCPModeArray[3] = Ghost;
        vanillaNCPModeArray[4] = BHop;
        vanillaNCPModeArray[5] = OnGround;
        return vanillaNCPModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 81092191079191L;
        long l = c ^ 0x5E16E39172E4L;
        long l2 = l ^ 0xF205BDCC993L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l3 = 7867159021193445971L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Vanilla = new VanillaNCPMode("Vanilla", 0);
                NCP = new VanillaNCPMode("NCP", 1);
                Grim = new VanillaNCPMode("Grim", 2);
                Ghost = new VanillaNCPMode("Ghost", 3);
                BHop = new VanillaNCPMode("BHop", 4);
                OnGround = new VanillaNCPMode("OnGround", 5);
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                b = ZkmStringPool.a("r", (Object)objectArray, (long)4357321393835358514L, (long)l);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

