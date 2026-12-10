/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.GuiElement20;
import dev.boze.client.gui.components.GuiElement21;
import dev.boze.client.gui.components.GuiElement22;
import dev.boze.client.gui.popups.ChoosePopup2;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StaticPopup
extends ClientComponent33 {
    private final ArrayList g;
    private final String h;
    private final double i;
    private final double j;
    private static final long k = 103956405384213L;
    private static final Map o = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public StaticPopup(long l, ClientComponent33 clientComponent33, String string) {
        int n;
        int n2;
        int n3;
        CallSite callSite;
        double d;
        double d2;
        block13: {
            block14: {
                block11: {
                    block12: {
                        int n4;
                        long l2 = (l = k ^ l) ^ 0x575605B94C9CL;
                        super(l2, "Add Color", 0.0, 0.0);
                        this.g = new ArrayList();
                        this.h = string;
                        d2 = 20.0 * GuiHelper4.a;
                        d = 6.0 * GuiHelper4.a;
                        this.j = d2;
                        callSite = ZkmStringPool.a("r", (long)-4120317981344291823L, (long)l);
                        this.i = d;
                        n3 = 1;
                        
                        n2 = clientComponent33 instanceof ChoosePopup2;
                        if (callSite == false) break block11;
                        if (n2 == 0) break block12;
                    
                        ClientColorBindingImpl clientColorBindingImpl = ((ChoosePopup2)clientComponent33).a(new Object[0]);
                        
                        n4 = clientColorBindingImpl.a(new Object[0]) == ALLSimpleMode.ALL ? 1 : 0;
                    
                        n3 = n4;
                    }
                    n2 = n3;
                }
                
                if (callSite == false) break block13;
                if (n2 == 0) break block14;
            
                n2 = 3;
                break block13;
            }
            n2 = 2;
        }
        int n5 = n2;
        int n6 = n5 + 1;
        this.e = d * (double)n6 + d2 + d2 * (double)n5;
        this.d = 100.0 * GuiHelper4.a;
        this.b = (double)StaticPopup.l.getWindow().getGuiScaledWidth() * 0.5 - this.d * 0.5;
        this.c = (double)StaticPopup.l.getWindow().getGuiScaledHeight() * 0.5 - this.e * 0.5;
        double d3 = this.d - d * 2.0;
        double d4 = this.c + d + d2;
        
        this.g.add(new GuiElement20(this, "Static", this.b + d, d4, d3, d2, string, clientComponent33));
        this.g.add(new GuiElement21(this, "Changing", this.b + d, d4 + d2 + d, d3, d2, string, clientComponent33));
        n = n3;
        if (callSite == false) return;
    
        {
            if (n == 0) return;
        }
        n = this.g.add(new GuiElement22(this, "Gradient", this.b + d, d4 + (d2 + d) * 2.0, d3, d2, string, clientComponent33)) ? 1 : 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        float f;
        long l5;
        int n;
        int n2;
        GuiGraphicsExtractor guiGraphicsExtractor;
        block14: {
            long l6;
            long l7;
            block15: {
                double d;
                int n3;
                double d2;
                double d3;
                double d4;
                double d5;
                FloatState5 floatState5;
                double d6;
                int n4;
                double d7;
                double d8;
                double d9;
                double d10;
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
                n2 = (Integer)objectArray[1];
                n = (Integer)objectArray[2];
                l5 = (Long)objectArray[3];
                f = ((Float)objectArray[4]).floatValue();
                long l8 = l5;
                long l9 = l8 ^ 0x3EC8A7D10952L;
                l4 = l8 ^ 0x574CC2314908L;
                long l10 = l8 ^ 0x50A30B00042AL;
                long l11 = l8 ^ 0x7B5EB17725E0L;
                l7 = l8 ^ 0x1991B774FED2L;
                l3 = l8 ^ 0x2E8ACB8F492EL;
                l2 = l8 ^ 0x1F417CCFDF6DL;
                l6 = l8 ^ 0x504FBD5D2AFCL;
                long l12 = l8 ^ 0x2681D3380906L;
                l = l8 ^ 0x6A7F28B5B60L;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-7138452083972944744L, (long)l5);
                FloatState5.c(new Object[0]);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = GuiHelper4.a * 0.5;
                ClientAccessor23.a(objectArray2).k(objectArray3);
                callSite = callSite2;
                
                d10 = this.b;
                d9 = this.c;
                d8 = this.d;
                d7 = this.e;
                n4 = 15;
                d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
            
                
                Object[] objectArray4 = new Object[8];
                objectArray4[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l5);
                objectArray4[6] = l10;
                objectArray4[5] = d6;
                objectArray4[4] = n4;
                objectArray4[3] = d7;
                objectArray4[2] = d8;
                objectArray4[1] = d9;
                objectArray4[0] = d10;
                FloatState5.n(objectArray4);
                if (callSite != false) break block14;
            
                {
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l5) == false) break block15;
                    floatState5 = ClickGuiScreen.j.b;
                    d5 = this.b;
                    d4 = this.c;
                    d3 = this.d;
                    d2 = this.e;
                    n3 = 15;
                    d = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l11;
                float f2 = 1.0f;
                IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray5);
                double d11 = d;
                int n5 = n3;
                double d12 = d2;
                double d13 = d3;
                Object[] objectArray6 = new Object[9];
                objectArray6[8] = Float.valueOf(f2);
                objectArray6[7] = intState5;
                objectArray6[6] = d11;
                objectArray6[5] = n5;
                objectArray6[4] = d12;
                objectArray6[3] = d13;
                objectArray6[2] = l9;
                objectArray6[1] = d4;
                objectArray6[0] = d5;
                floatState5.o(objectArray6);
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l2;
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l2;
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = this.a;
            objectArray9[0] = l7;
            Object[] objectArray10 = new Object[5];
            objectArray10[4] = l6;
            objectArray10[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7121438364531889694L, (long)l5);
            objectArray10[2] = this.c + GuiHelper4.a * 6.0;
            objectArray10[1] = this.b + this.d * 0.5 - ClientAccessor23.a(objectArray8).f(objectArray9) * 0.5;
            objectArray10[0] = this.a;
            ClientAccessor23.a(objectArray7).j(objectArray10);
        }
        for (ClientComponent12 clientComponent12 : this.g) {
            
            Object[] objectArray11 = new Object[5];
            objectArray11[4] = Float.valueOf(f);
            objectArray11[3] = n;
            objectArray11[2] = n2;
            objectArray11[1] = guiGraphicsExtractor;
            objectArray11[0] = l;
            clientComponent12.a(objectArray11);
            if (callSite != false) return;
        
        }
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l4;
        FloatState5.d(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l2;
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l3;
        ClientAccessor23.a(objectArray13).n(objectArray14);
    }

    @Override
    public boolean a(Object[] objectArray) {
        block5: {
            double d = (Double)objectArray[0];
            long l = (Long)objectArray[1];
            double d2 = (Double)objectArray[2];
            int n = (Integer)objectArray[3];
            long l2 = l;
            long l3 = l2 ^ 0x7E4DC576387EL;
            long l4 = l2 ^ 0x689166E0E5CBL;
            CallSite callSite = ZkmStringPool.a("r", (long)-1149853328872729910L, (long)l);
            
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = this.e;
            objectArray2[5] = this.d;
            objectArray2[4] = l3;
            objectArray2[3] = this.c;
            objectArray2[2] = this.b;
            objectArray2[1] = d2;
            objectArray2[0] = d;
            if (!StaticPopup.e(objectArray2)) break block5;
        
            for (ClientComponent12 clientComponent12 : this.g) {
                
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = n;
                objectArray3[2] = d2;
                objectArray3[1] = d;
                objectArray3[0] = l4;
                if (!clientComponent12.a(objectArray3)) continue;
                break;
            
            }
            return true;
        }
        return false;
    }

    @Override
    public void b(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        double d2 = (Double)objectArray[2];
        long l2 = l ^ 0L;
        CallSite callSite = ZkmStringPool.a("r", (long)-8366269615510430830L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = d2;
        objectArray2[1] = l2;
        objectArray2[0] = d;
        super.b(objectArray2);
        double d3 = this.d - this.i * 2.0;
        CallSite callSite2 = callSite;
        double d4 = this.c + this.i + this.j;
        for (int i = 0; i < this.g.size(); ++i) {
            ClientComponent12 clientComponent12 = (ClientComponent12)this.g.get(i);
            clientComponent12.c = this.b + this.i;
            clientComponent12.d = d4 + (this.j + this.i) * (double)i;
            clientComponent12.e = d3;
            clientComponent12.f = this.j;
            if (callSite2 == false) continue;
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

