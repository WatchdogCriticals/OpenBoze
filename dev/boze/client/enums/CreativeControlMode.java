/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent66;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.ATSpeedCAPHelper;
import dev.boze.client.utils.ElytraHelper;
import dev.boze.client.utils.ElytraHelper2;
import dev.boze.client.utils.ElytraHelper3;
import dev.boze.client.utils.ElytraHelper4;
import dev.boze.client.utils.NoFloorHelper;
import dev.boze.client.utils.RocketDueHelper;
import dev.boze.client.utils.WalkingToHelper;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class CreativeControlMode
extends Enum {
    public static final CreativeControlMode Creative;
    public static final CreativeControlMode Control;
    public static final CreativeControlMode ControlStrict;
    public static final CreativeControlMode ControlRocket;
    public static final CreativeControlMode GrimRocket;
    public static final CreativeControlMode Packet;
    public static final CreativeControlMode Recast;
    public static final CreativeControlMode Ghost;
    private ClientComponent66 a;
    private static final CreativeControlMode[] b;
    private static final long c;

    public static CreativeControlMode[] values() {
        return (CreativeControlMode[])b.clone();
    }

    public static CreativeControlMode valueOf(String string) {
        return Enum.valueOf(CreativeControlMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private CreativeControlMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent66 a(Object[] objectArray) {
        ClientComponent66 clientComponent66;
        block17: {
            block18: {
                long l = (Long)objectArray[0];
                ElytraFly elytraFly = (ElytraFly)objectArray[1];
                long l2 = l = c ^ l;
                long l3 = l2 ^ 0x77D73C5CCF3FL;
                int n = (int)(l3 >>> 48);
                int n2 = (int)(l3 << 16 >>> 32);
                int n3 = (int)(l3 << 48 >>> 48);
                long l4 = l2 ^ 0x97B88A87AABL;
                int n4 = (int)(l4 >>> 48);
                int n5 = (int)(l4 << 16 >>> 48);
                int n6 = (int)(l4 << 32 >>> 32);
                long l5 = l2 ^ 0x145E160F8E44L;
                CallSite callSite = ZkmStringPool.a("r", (long)8293842145061756583L, (long)l);
                
                clientComponent66 = this.a;
                if (callSite != false) break block17;
            
                {
                    if (clientComponent66 != null) break block18;
                }
                this.a = switch (this.ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> new ElytraHelper2(elytraFly);
                    case 1 -> new ElytraHelper(elytraFly);
                    case 2 -> new ElytraHelper4(elytraFly);
                    case 3 -> new ElytraHelper3(elytraFly);
                    case 4 -> new ATSpeedCAPHelper(elytraFly, l5);
                    case 5 -> new WalkingToHelper(elytraFly);
                    case 6 -> new NoFloorHelper((short)n, n2, (char)n3, elytraFly);
                    case 7 -> new RocketDueHelper((char)n4, elytraFly, (short)n5, n6);
                };
            }
            clientComponent66 = this.a;
        }
        return clientComponent66;
    }

    private static CreativeControlMode[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CreativeControlMode[] creativeControlModeArray = new CreativeControlMode[]{};
        creativeControlModeArray[0] = Creative;
        creativeControlModeArray[1] = Control;
        creativeControlModeArray[2] = ControlStrict;
        creativeControlModeArray[3] = ControlRocket;
        creativeControlModeArray[4] = GrimRocket;
        creativeControlModeArray[5] = Packet;
        creativeControlModeArray[0] = Recast;
        creativeControlModeArray[0] = Ghost;
        return creativeControlModeArray;
    }

    static {
        c = 128210150401140L;
        long l = c ^ 0x100D856081DCL;
        long l2 = l ^ 0xD1D17DC6A21L;
        Creative = new CreativeControlMode("Creative", 0);
        Control = new CreativeControlMode("Control", 1);
        ControlStrict = new CreativeControlMode("ControlStrict", 2);
        ControlRocket = new CreativeControlMode("ControlRocket", 3);
        GrimRocket = new CreativeControlMode("GrimRocket", 4);
        Packet = new CreativeControlMode("Packet", 5);
        Recast = new CreativeControlMode("Recast", 6);
        Ghost = new CreativeControlMode("Ghost", 7);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        b = ZkmStringPool.a("r", (Object)objectArray, (long)2414396120111873657L, (long)l);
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

