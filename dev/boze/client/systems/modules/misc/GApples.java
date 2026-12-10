/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.hud.Custom;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GApples
extends Custom {
    public static final GApples Q;
    private static final long R;
    private static final Map U;
    private static final long W;

    public GApples() {
        long l = R ^ 0x7C777F1FFF40L;
        long l2 = l ^ 0x5E7D5D791CAFL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "GApples", "Shows your golden apple count", (char)n);
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kz.d>";
    }

    @Override
    public String e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x55EC29B1DD64L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return Integer.toString((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8025771262592611331L, (long)l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int d(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = R ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)8827476980513300612L, (long)l);
        
        if (GApples.l.player == null) {
            return 0;
        }
    
        int n2 = 0;
        block7: for (int i = 0; i < (int)W; ++i) {
            block11: {
                Item item;
                Item item2;
                block10: {
                    
                    item2 = GApples.l.player.getInventory().getItem(i).getItem();
                    item = Items.GOLDEN_APPLE;
                    if (callSite == null) break block10;
                
                    {
                        if (item2 == item) break block11;
                    }
                    item2 = GApples.l.player.getInventory().getItem(i).getItem();
                    item = Items.ENCHANTED_GOLDEN_APPLE;
                }
                if (item2 != item) continue;
            }
            n = n2 + GApples.l.player.getInventory().getItem(i).getCount();
            do {
                n2 = n;
                if (callSite != null) continue block7;
                n = n2;
            } while (l <= 0L);
        }
        return n;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        R = 38881752894246L;
        U = new HashMap(13);
        long l = R ^ 0x46C846B64469L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5735034399987607570L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                W = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Q = new GApples();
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

