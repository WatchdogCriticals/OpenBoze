/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent82;
import dev.boze.client.gui.components.ClientComponent83;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.popups.CancelPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass3;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class AddAccountPopup
extends AddPopup3 {
    private final OptionBaseSubclass3 r;
    private final AccountComponent1 s;
    private static final long t = 113953078385176L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public AddAccountPopup(long l, OptionBaseSubclass3 optionBaseSubclass3) {
        long l2 = (l = t ^ l) ^ 0x74863E659EDBL;
        super(l2, optionBaseSubclass3.a, AddCloseMode.AddClose, 0.15, 0.4);
        this.r = optionBaseSubclass3;
        this.s = ZkmStringPool.a("r", (Object)new Object[0], (long)-1297166750108405512L, (long)l);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.a(new Object[0]);
    }

    @Override
    public void p(Object[] objectArray) {
        CallSite callSite;
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n2 = (Integer)objectArray[1];
        double d6 = (Double)objectArray[2];
        double d7 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d8 = (Double)objectArray[5];
        double d9 = (Double)objectArray[6];
        long l2 = l;
        long l3 = l2 ^ 0x465C03A5837DL;
        long l4 = l2 ^ 0x59CD6645D7BDL;
        long l5 = l2 ^ 0x5B6E57618F9AL;
        long l6 = l2 ^ 0x162F118A0CFAL;
        long l7 = l2 ^ 0x5921D018F96BL;
        long l8 = l2 ^ 0x2AF8B22D6053L;
        long l9 = l2 ^ 0x31546AAEA7B5L;
        ClientComponent82 clientComponent82 = this.s.a(new Object[]{n2});
        String string = "[" + clientComponent82.a(new Object[0]).toString().substring(0, 1) + "] " + clientComponent82.a();
        boolean bl = clientComponent82.a().equals(this.r.b(new Object[0]));
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = (int)x;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = bl ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l4;
        objectArray2[5] = d;
        objectArray2[4] = n;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = d4;
        objectArray2[0] = d5;
        FloatState5.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l7;
        objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d6 + GuiHelper4.a * 18.0;
        objectArray6[0] = string;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l9;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l8;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l5;
        objectArray9[1] = d7 + d9 * 0.5 - GuiIcon.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d6 + d8 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray7);
        GuiIcon.DELETE.a(objectArray9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void q(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        FloatState5 floatState5;
        ClientComponent83 clientComponent83;
        long l;
        long l2;
        long l3;
        long l4;
        block5: {
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            int n = (Integer)objectArray[1];
            double d6 = (Double)objectArray[2];
            double d7 = (Double)objectArray[3];
            double d8 = (Double)objectArray[4];
            long l5 = (Long)objectArray[5];
            double d9 = (Double)objectArray[6];
            long l6 = l5;
            long l7 = l6 ^ 0x7856F2D63C73L;
            l4 = l6 ^ 0x56329027F356L;
            l3 = l6 ^ 0x111782CABD4L;
            l2 = l6 ^ 0x54365D87D13BL;
            l = l6 ^ 0x65DC9B8EEB20L;
            ClientComponent82 clientComponent82 = this.s.a(new Object[]{n});
            CallSite callSite = ZkmStringPool.a("r", (long)7561742327764552240L, (long)l5);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l7;
            FloatState5.f.u(objectArray2);
            clientComponent83 = clientComponent82.a(new Object[0]);
            
            floatState5 = FloatState5.f;
            d5 = d6 + GuiHelper4.a * 6.0;
            d4 = d7 + d9 * 0.5 - GuiHelper4.a * 4.0;
            d3 = GuiHelper4.a * 8.0;
            d2 = GuiHelper4.a;
            d = 8.0;
            if (callSite == false) break block5;
        
            {
                d2 = d2 * d;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                d = clientComponent83.a(objectArray3).a(new Object[0]) ? 90.0 : 0.0;
            }
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        Object[] objectArray5 = new Object[12];
        objectArray5[11] = Float.valueOf(1.0f);
        objectArray5[10] = ISO88591CryptoHelper3.a.b.a(objectArray4);
        objectArray5[9] = 1.0;
        objectArray5[8] = 1.0;
        objectArray5[7] = 0.0;
        objectArray5[6] = 0.0;
        objectArray5[5] = l;
        objectArray5[4] = d;
        objectArray5[3] = d2;
        objectArray5[2] = d3;
        objectArray5[1] = d4;
        objectArray5[0] = d5;
        floatState5.t(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = clientComponent83.a(objectArray7).getSampler();
        objectArray8[1] = l4;
        objectArray8[0] = clientComponent83.a(objectArray6).getTextureView();
        FloatState5.f.w(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        ClientComponent82 clientComponent82;
        block12: {
            boolean bl;
            boolean bl2;
            int n = (Integer)objectArray[0];
            long l = (Long)objectArray[1];
            ((Integer)objectArray[2]).intValue();
            double d = (Double)objectArray[3];
            double d2 = (Double)objectArray[4];
            double d3 = (Double)objectArray[5];
            double d4 = (Double)objectArray[6];
            double d5 = (Double)objectArray[7];
            double d6 = (Double)objectArray[8];
            long l2 = l;
            long l3 = l2 ^ 0x1E533E343B9FL;
            long l4 = l2 ^ 0x3E08CD16DC04L;
            long l5 = l2 ^ 0x25A415951BE2L;
            clientComponent82 = this.s.a(new Object[]{n});
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            double d7 = d + d3 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)-870454340253413077L, (long)l);
            
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l5;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l4;
            Object[] objectArray6 = new Object[7];
            objectArray6[6] = GuiIcon.DELETE.b(objectArray5);
            objectArray6[5] = GuiIcon.DELETE.a(objectArray4);
            objectArray6[4] = l3;
            objectArray6[3] = d2 + d4 * 0.5 - GuiIcon.DELETE.b(objectArray3) * 0.5;
            objectArray6[2] = d7;
            objectArray6[1] = d6;
            objectArray6[0] = d5;
            bl2 = AddAccountPopup.e(objectArray6);
            if (callSite == false) return bl2;
        
            {
                if (!bl2) break block12;
                bl = clientComponent82.a().equals(this.r.b(new Object[0]));
            }
            if (bl) {
                this.r.d(new Object[]{""});
            }
            this.s.c(new Object[]{clientComponent82});
            return true;
        }
        ClientComponent82 clientComponent822 = clientComponent82;
        AddAccountPopup addAccountPopup = this;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = t ^ 0x7362904CE3CCL;
            long l2 = l ^ 0x5C64B6F7D98EL;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (clientComponent822.b(objectArray)) {
                this.r.d(new Object[]{clientComponent822.a()});
            }
        
        }});
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x7A5A548F17FEL;
        long l4 = l2 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = new CancelPopup3(l3, this.r);
        ClickGuiScreen.j.a(objectArray2);
    }

    public static void t(Object[] objectArray) {
        ClientComponent82 clientComponent82 = (ClientComponent82)objectArray[0];
        OptionBaseSubclass3 optionBaseSubclass3 = (OptionBaseSubclass3)objectArray[1];
        OptionBaseSubclass3 optionBaseSubclass32 = optionBaseSubclass3;
        ClientComponent82 clientComponent822 = clientComponent82;
        BozeTaskHelper.b(new Object[]{() -> {
            block6: {
                long l;
                long l2;
                long l3;
                block5: {
                    long l4 = l3 = t ^ 0x7DE3D6E89183L;
                    long l5 = l4 ^ 0x52E5F053ABC1L;
                    l2 = l4 ^ 0x2661A2162D7EL;
                    l = l4 ^ 0x289D0B60C617L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8179728537926243141L, (long)l3);
                    
                    if (callSite == false) break block5;
                
                    {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        if (!clientComponent822.b(objectArray)) break block6;
                    }
                    ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-8187623678775962792L, (long)l3))).b(new Object[]{clientComponent822});
                    optionBaseSubclass32.d(new Object[]{clientComponent822.a()});
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-8187623678775962792L, (long)l3))).a(objectArray);
                objectArray2[2] = "accounts";
                objectArray2[1] = Bootstrap.c;
                objectArray2[0] = l2;
                GETFileHelper.e(objectArray2);
            }
        }});
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x63283923D0C8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6530373149226364288L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                x = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

