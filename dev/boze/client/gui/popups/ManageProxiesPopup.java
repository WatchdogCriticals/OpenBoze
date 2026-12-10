/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.enums.UncheckedCheckingMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent132;
import dev.boze.client.gui.components.ClientComponent133;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.settings.OptionBaseSubclass2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState10;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ManageProxiesPopup
extends AddPopup3 {
    private final OptionBaseSubclass2 r;
    private final ClientComponent132 s;
    private static final long t = 68955208950022L;
    private static final Map w = new HashMap(13);
    private static final long x;

    public ManageProxiesPopup(OptionBaseSubclass2 optionBaseSubclass2, long l) {
        long l2 = l = t ^ l;
        long l3 = l2 ^ 0x6A347B9ED530L;
        long l4 = l2 ^ 0x39085D72A0E7L;
        super(l4, "Manage Proxies", AddCloseMode.AddClose, 0.18, 0.4);
        this.r = optionBaseSubclass2;
        this.s = ZkmStringPool.a("r", (Object)new Object[0], (long)-3208405116530848874L, (long)l);
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        this.s.c(objectArray);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void p(Object[] objectArray) {
        block12: {
            ClientComponent133 clientComponent133;
            double d;
            long l;
            long l2;
            long l3;
            long l4;
            double d2;
            double d3;
            block11: {
                CallSite callSite;
                double d4;
                int n;
                double d5;
                double d6;
                double d7;
                double d8;
                CallSite callSite2;
                ClientComponent133 clientComponent1332;
                long l5;
                long l6;
                long l7;
                long l8;
                long l9;
                double d9;
                long l10;
                double d10;
                block10: {
                    block9: {
                        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                        int n2 = (Integer)objectArray[1];
                        d10 = (Double)objectArray[2];
                        d3 = (Double)objectArray[3];
                        l10 = (Long)objectArray[4];
                        d9 = (Double)objectArray[5];
                        d2 = (Double)objectArray[6];
                        long l11 = l10;
                        l9 = l11 ^ 0x7B2F346DBA2EL;
                        l4 = l11 ^ 0x465C03A5837DL;
                        l8 = l11 ^ 0x28D0D66FFF47L;
                        l7 = l11 ^ 0x59CD6645D7BDL;
                        l6 = l11 ^ 0x5B6E57618F9AL;
                        l3 = l11 ^ 0x10FFDA312D45L;
                        l2 = l11 ^ 0x162F118A0CFAL;
                        l = l11 ^ 0x5921D018F96BL;
                        l5 = l11 ^ 0x31546AAEA7B5L;
                        clientComponent1332 = (ClientComponent133)this.s.a.get(n2);
                        callSite2 = ZkmStringPool.a("r", (long)5745628388178275708L, (long)l10);
                        
                        d8 = d10;
                        d7 = d3;
                        d6 = d9;
                        d5 = d2;
                        n = (int)x;
                        d4 = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l10) != false ? GuiHelper4.a * 2.0 : 0.0;
                    
                        
                        if (!clientComponent1332.c) break block9;
                        callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l10);
                        break block10;
                    
                    }
                    callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l10);
                }
                Object[] objectArray2 = new Object[8];
                objectArray2[7] = callSite;
                objectArray2[6] = l7;
                objectArray2[5] = d4;
                objectArray2[4] = n;
                objectArray2[3] = d5;
                objectArray2[2] = d6;
                objectArray2[1] = d7;
                objectArray2[0] = d8;
                FloatState5.n(objectArray2);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l8;
                double d11 = d3 + d2 * 0.5 - LongState10.a(objectArray3) * 0.5;
                double d12 = d10 + GuiHelper4.a * 6.0;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l9;
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = clientComponent1332.f.a(objectArray4);
                objectArray5[2] = l6;
                objectArray5[1] = d11;
                objectArray5[0] = d12;
                GuiIcon.SYNC.a(objectArray5);
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l2;
                Object[] objectArray7 = new Object[1];
                objectArray7[0] = l5;
                Object[] objectArray8 = new Object[1];
                objectArray8[0] = l2;
                Object[] objectArray9 = new Object[1];
                objectArray9[0] = l4;
                Object[] objectArray10 = new Object[5];
                objectArray10[4] = l;
                objectArray10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l10);
                objectArray10[2] = d3 + d2 * 0.5 - ClientAccessor23.a(objectArray8).h(objectArray9) * 0.5;
                objectArray10[1] = d12 + GuiIcon.SYNC.a(objectArray7) + GuiHelper4.a * 6.0;
                objectArray10[0] = clientComponent1332.a(new Object[0]);
                ClientAccessor23.a(objectArray6).j(objectArray10);
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l5;
                double d13 = d10 + d9 - GuiIcon.DELETE.a(objectArray11) - GuiHelper4.a * 6.0;
                Object[] objectArray12 = new Object[1];
                objectArray12[0] = l5;
                d = d13 - GuiIcon.EDIT.a(objectArray12) - GuiHelper4.a * 6.0;
                
                Object[] objectArray13 = new Object[4];
                objectArray13[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l10);
                objectArray13[2] = l6;
                objectArray13[1] = d11;
                objectArray13[0] = d13;
                GuiIcon.DELETE.a(objectArray13);
                Object[] objectArray14 = new Object[4];
                objectArray14[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l10);
                objectArray14[2] = l6;
                objectArray14[1] = d11;
                objectArray14[0] = d;
                GuiIcon.EDIT.a(objectArray14);
                clientComponent133 = clientComponent1332;
                if (callSite2 == false) break block11;
            
                {
                    if (clientComponent133.f != UncheckedCheckingMode.ALIVE) break block12;
                }
                clientComponent133 = clientComponent1332;
            }
            String string = clientComponent133.g + "ms";
            Object[] objectArray15 = new Object[1];
            objectArray15[0] = l2;
            Object[] objectArray16 = new Object[1];
            objectArray16[0] = l2;
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = string;
            objectArray17[0] = l3;
            Object[] objectArray18 = new Object[1];
            objectArray18[0] = l2;
            Object[] objectArray19 = new Object[1];
            objectArray19[0] = l4;
            Object[] objectArray20 = new Object[5];
            objectArray20[4] = l;
            objectArray20[3] = ISO88591CryptoHelper3.g;
            objectArray20[2] = d3 + d2 * 0.5 - ClientAccessor23.a(objectArray18).h(objectArray19) * 0.5;
            objectArray20[1] = d - ClientAccessor23.a(objectArray16).f(objectArray17) - GuiHelper4.a * 6.0;
            objectArray20[0] = string;
            ClientAccessor23.a(objectArray15).j(objectArray20);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        boolean bl;
        ClientComponent133 clientComponent133;
        ClientComponent132 clientComponent132;
        long l;
        block23: {
            block22: {
                ClientComponent133 clientComponent1332;
                long l2;
                block21: {
                    boolean bl2;
                    CallSite callSite;
                    long l3;
                    int n;
                    long l4;
                    block19: {
                        double d;
                        double d2;
                        double d3;
                        long l5;
                        long l6;
                        double d4;
                        double d5;
                        block20: {
                            block17: {
                                double d6;
                                block18: {
                                    int n2 = (Integer)objectArray[0];
                                    l2 = (Long)objectArray[1];
                                    ((Integer)objectArray[2]).intValue();
                                    double d7 = (Double)objectArray[3];
                                    double d8 = (Double)objectArray[4];
                                    double d9 = (Double)objectArray[5];
                                    double d10 = (Double)objectArray[6];
                                    d5 = (Double)objectArray[7];
                                    d4 = (Double)objectArray[8];
                                    long l7 = l2;
                                    long l8 = l7 ^ 0x3C20A9544310L;
                                    l = l7 ^ 0x35B2756F2FC3L;
                                    l6 = l7 ^ 0x1E533E343B9FL;
                                    long l9 = l7 ^ 0x674F3F3F3A72L;
                                    long l10 = l7 ^ 0x38DFE27DDA35L;
                                    l4 = l10 >>> 16;
                                    n = (int)(l10 << 48 >>> 48);
                                    l5 = l7 ^ 0x25A415951BE2L;
                                    l3 = l7 ^ 0x2AEBE9A2271DL;
                                    clientComponent1332 = (ClientComponent133)this.s.a.get(n2);
                                    callSite = ZkmStringPool.a("r", (long)-870454340253413077L, (long)l2);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l8;
                                    d3 = d8 + d10 * 0.5 - LongState10.a(objectArray2) * 0.5;
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = l8;
                                    d2 = LongState10.a(objectArray3);
                                    double d11 = d7 + GuiHelper4.a * 6.0;
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l5;
                                    d6 = d7 + d9 - GuiIcon.DELETE.a(objectArray4) - GuiHelper4.a * 6.0;
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l5;
                                    d = d6 - GuiIcon.EDIT.a(objectArray5) - GuiHelper4.a * 6.0;
                                    
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l5;
                                    Object[] objectArray7 = new Object[7];
                                    objectArray7[6] = d2;
                                    objectArray7[5] = GuiIcon.SYNC.a(objectArray6);
                                    objectArray7[4] = l6;
                                    objectArray7[3] = d3;
                                    objectArray7[2] = d11;
                                    objectArray7[1] = d4;
                                    objectArray7[0] = d5;
                                    bl2 = ManageProxiesPopup.e(objectArray7);
                                    if (callSite == false) break block17;
                                
                                    {
                                        if (!bl2) break block18;
                                    }
                                    Object[] objectArray8 = new Object[2];
                                    objectArray8[1] = l9;
                                    objectArray8[0] = clientComponent1332;
                                    this.s.d(objectArray8);
                                    return true;
                                }
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l5;
                                Object[] objectArray10 = new Object[7];
                                objectArray10[6] = d2;
                                objectArray10[5] = GuiIcon.DELETE.a(objectArray9);
                                objectArray10[4] = l6;
                                objectArray10[3] = d3;
                                objectArray10[2] = d6;
                                objectArray10[1] = d4;
                                objectArray10[0] = d5;
                                bl2 = ManageProxiesPopup.e(objectArray10);
                            }
                            
                            if (callSite == false) break block19;
                        
                            {
                                if (!bl2) break block20;
                            }
                            this.s.a(new Object[]{clientComponent1332});
                            return true;
                        }
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l5;
                        Object[] objectArray12 = new Object[7];
                        objectArray12[6] = d2;
                        objectArray12[5] = GuiIcon.EDIT.a(objectArray11);
                        objectArray12[4] = l6;
                        objectArray12[3] = d3;
                        objectArray12[2] = d;
                        objectArray12[1] = d4;
                        objectArray12[0] = d5;
                        bl2 = ManageProxiesPopup.e(objectArray12);
                    }
                    
                    if (callSite == false) return bl2;
                
                    {
                        if (!bl2) break block21;
                    }
                    Object[] objectArray13 = new Object[2];
                    objectArray13[1] = l3;
                    objectArray13[0] = new AddPopup(clientComponent1332, l4, (short)n, this.r, false);
                    ClickGuiScreen.j.a(objectArray13);
                    return true;
                }
                
                clientComponent132 = this.s;
                clientComponent133 = clientComponent1332;
                if (clientComponent1332.c) break block22;
            
                bl = true;
                break block23;
            }
            bl = false;
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = bl;
        objectArray14[1] = l;
        objectArray14[0] = clientComponent133;
        clientComponent132.b(objectArray14);
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x5E8469061667L;
        long l4 = l3 >>> 16;
        int n = (int)(l3 << 48 >>> 48);
        long l5 = l2 ^ 0x4CB062D9EB4FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l5;
        objectArray2[0] = new AddPopup(new ClientComponent133(), l4, (short)n, this.r, true);
        ClickGuiScreen.j.a(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = t ^ 0x28537A1BD78FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4926182645349251690L;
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

