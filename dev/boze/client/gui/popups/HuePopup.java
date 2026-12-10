/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.ColorsElement;
import dev.boze.client.gui.components.GuiElement;
import dev.boze.client.gui.components.GuiElement2;
import dev.boze.client.gui.components.GuiElement23;
import dev.boze.client.gui.components.GuiElement24;
import dev.boze.client.gui.components.GuiElement25;
import dev.boze.client.gui.components.GuiElement3;
import dev.boze.client.gui.components.GuiElement35;
import dev.boze.client.gui.components.GuiElement36;
import dev.boze.client.gui.components.GuiElement4;
import dev.boze.client.gui.components.GuiElement5;
import dev.boze.client.gui.components.GuiElement6;
import dev.boze.client.gui.components.GuiElement7;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor11;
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
public class HuePopup
extends ClientComponent33 {
    private final ArrayList g;
    private final ClientComponent33 h;
    private GuiElement6 i;
    private GuiElement35 j;
    private GuiElement2 k;
    private GuiElement2 m;
    private GuiElement2 n;
    private GuiElement36 o;
    private GuiElement36 p;
    private GuiElement36 q;
    private GuiElement36 r;
    private static final long s = 39014545512787L;
    private static final Map v = new HashMap(13);

    public HuePopup(String string, IntState5 intState5, ClientComponent33 clientComponent33, ClientAccessor11 clientAccessor11, long l) {
        long l2 = (l = s ^ l) ^ 0x1AD9DF457239L;
        super("Edit " + string, 218.0 * GuiHelper4.a, 104.0 * GuiHelper4.a, true);
        this.g = new ArrayList();
        this.h = clientComponent33;
        this.i = new GuiElement7(this, "SB", this.b + 6.0 * GuiHelper4.a, this.c + 6.0 * GuiHelper4.a, 100.0 * GuiHelper4.a, 46.0 * GuiHelper4.a, intState5);
        this.g.add(this.i);
        this.j = new GuiElement(this, "Hue", this.b + 6.0 * GuiHelper4.a, this.c + 54.0 * GuiHelper4.a, 100.0 * GuiHelper4.a, l2, 18.0 * GuiHelper4.a, intState5);
        this.g.add(this.j);
        this.k = new GuiElement3(this, "Red", this.b + 112.0 * GuiHelper4.a, this.c + 6.0 * GuiHelper4.a, 100.0 * GuiHelper4.a, 18.0 * GuiHelper4.a, intState5);
        this.g.add(this.k);
        this.m = new GuiElement4(this, "Green", this.b + 112.0 * GuiHelper4.a, this.c + 30.0 * GuiHelper4.a, 100.0 * GuiHelper4.a, 18.0 * GuiHelper4.a, intState5);
        this.g.add(this.m);
        this.n = new GuiElement5(this, "Blue", this.b + 112.0 * GuiHelper4.a, this.c + 54.0 * GuiHelper4.a, 100.0 * GuiHelper4.a, 18.0 * GuiHelper4.a, intState5);
        this.g.add(this.n);
        double d = 35.0 * GuiHelper4.a;
        double d2 = 20.0 * GuiHelper4.a;
        double d3 = d * 4.0 + 18.0 * GuiHelper4.a;
        double d4 = this.b + (this.d - d3) / 2.0;
        double d5 = this.c + this.e - 26.0 * GuiHelper4.a;
        this.o = new ColorsElement(this, "Copy", d4, d5, d, d2, intState5);
        this.g.add(this.o);
        this.p = new GuiElement23(this, "Paste", d4 + d + 6.0 * GuiHelper4.a, d5, d, d2, intState5);
        this.g.add(this.p);
        this.q = new GuiElement24(this, "Cancel", d4 + d * 2.0 + 12.0 * GuiHelper4.a, d5, d, d2);
        this.g.add(this.q);
        this.r = new GuiElement25(this, "Save", d4 + d * 3.0 + 18.0 * GuiHelper4.a, d5, d, d2, clientAccessor11, intState5);
        this.g.add(this.r);
    }

    @Override
    public void b(Object[] objectArray) {
        block2: {
            GuiElement6 guiElement6;
            block3: {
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
                CallSite callSite2 = callSite;
                try {
                    guiElement6 = this.i;
                    if (callSite2 != false) break block2;
                    if (guiElement6 != null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-8497377178841455514L, (long)l);
                }
                return;
            }
            this.i.c = this.b + 6.0 * GuiHelper4.a;
            guiElement6 = this.i;
        }
        guiElement6.d = this.c + 6.0 * GuiHelper4.a;
        this.j.c = this.b + 6.0 * GuiHelper4.a;
        this.j.d = this.c + 54.0 * GuiHelper4.a;
        this.k.c = this.b + 112.0 * GuiHelper4.a;
        this.k.d = this.c + 6.0 * GuiHelper4.a;
        this.m.c = this.b + 112.0 * GuiHelper4.a;
        this.m.d = this.c + 30.0 * GuiHelper4.a;
        this.n.c = this.b + 112.0 * GuiHelper4.a;
        this.n.d = this.c + 54.0 * GuiHelper4.a;
        double d = 35.0 * GuiHelper4.a;
        double d3 = d * 4.0 + 18.0 * GuiHelper4.a;
        double d4 = this.b + (this.d - d3) / 2.0;
        double d5 = this.c + this.e - 26.0 * GuiHelper4.a;
        this.o.c = d4;
        this.o.d = d5;
        this.p.c = d4 + d + 6.0 * GuiHelper4.a;
        this.p.d = d5;
        this.q.c = d4 + d * 2.0 + 12.0 * GuiHelper4.a;
        this.q.d = d5;
        this.r.c = d4 + d * 3.0 + 18.0 * GuiHelper4.a;
        this.r.d = d5;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static IntState5 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = s ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-7839892132012604604L, (long)l);
        try {
            int n;
            block10: {
                block8: {
                    block9: {
                        try {
                            n = string.startsWith("#");
                            if (callSite != false) break block8;
                            if (n == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                        }
                        string = string.substring(1);
                    }
                    n = string.length();
                }
                if (callSite != false) break block10;
                {
                    catch (NumberFormatException numberFormatException) {
                        throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                    }
                }
                try {
                    if (n != 6) return null;
                    n = Integer.parseInt(string.substring(0, 2), 16);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7870794876353381200L, (long)l);
                }
            }
            int n2 = n;
            int n3 = Integer.parseInt(string.substring(2, 4), 16);
            int n4 = Integer.parseInt(string.substring(4, 6), 16);
            return new IntState5(n2, n3, n4);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return null;
    }

    public HuePopup(char c, String string, int n, short s, IntState5 intState52, ClientComponent33 clientComponent33) {
        long l = ((long)c << 48 | (long)n << 32 >>> 16 | (long)s << 48 >>> 48) ^ HuePopup.s;
        long l2 = l ^ 0x455690AE105AL;
        String string2 = string;
        ClientComponent33 clientComponent332 = clientComponent33;
        this(string, intState52, clientComponent33, intState5 -> {
            block6: {
                ClientComponent33 clientComponent332;
                block5: {
                    long l = s ^ 0x51CC50424824L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1483844594743342679L, (long)l);
                    try {
                        clientComponent332 = clientComponent332;
                        if (callSite == false) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)numberFormatException, (long)1559761634561653712L, (long)l);
                        }
                        catch (NumberFormatException numberFormatException2) {
                            throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)1559761634561653712L, (long)l);
                        }
                    }
                    {
                        if (!(clientComponent332 instanceof AddPopup3)) break block6;
                    }
                    clientComponent332 = clientComponent332;
                }
                AddPopup3 addPopup3 = (AddPopup3)clientComponent332;
                IntState5 intState52 = intState5;
                String string2 = string2;
                addPopup3.g(new Object[]{() -> {
                    HashMap hashMap = Colors.x.y;
                    synchronized (hashMap) {
                        Colors.x.y.put(string2, intState52);
                    }
                }});
            }
        }, l2);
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
        block11: {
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
            long l6 = l5;
            long l7 = l6 ^ 0x3EC8A7D10952L;
            l4 = l6 ^ 0x574CC2314908L;
            long l8 = l6 ^ 0L;
            long l9 = l6 ^ 0x50A30B00042AL;
            long l10 = l6 ^ 0x7B5EB17725E0L;
            l3 = l6 ^ 0x2E8ACB8F492EL;
            l2 = l6 ^ 0x1F417CCFDF6DL;
            long l11 = l6 ^ 0x2681D3380906L;
            l = l6 ^ 0x6A7F28B5B60L;
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = Float.valueOf(f);
            objectArray2[3] = l8;
            objectArray2[2] = n;
            objectArray2[1] = n2;
            objectArray2[0] = guiGraphicsExtractor;
            super.a(objectArray2);
            CallSite callSite2 = ZkmStringPool.a("r", (long)-7193484465685790997L, (long)l5);
            FloatState5.c(new Object[0]);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l11;
            objectArray4[0] = GuiHelper4.a * 0.5;
            ClientAccessor23.a(objectArray3).k(objectArray4);
            callSite = callSite2;
            try {
                d10 = this.b;
                d9 = this.c;
                d8 = this.d;
                d7 = this.e;
                n4 = 15;
                d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7126570647981198484L, (long)l5);
            }
            try {
                Object[] objectArray5 = new Object[8];
                objectArray5[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-7078939438845498248L, (long)l5);
                objectArray5[6] = l9;
                objectArray5[5] = d6;
                objectArray5[4] = n4;
                objectArray5[3] = d7;
                objectArray5[2] = d8;
                objectArray5[1] = d9;
                objectArray5[0] = d10;
                FloatState5.n(objectArray5);
                if (ZkmStringPool.a("r", (Object)new Object[0], (long)-7117154109831452222L, (long)l5) == false) break block11;
            }
            catch (NumberFormatException numberFormatException) {
                try {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7126570647981198484L, (long)l5);
                }
                catch (NumberFormatException numberFormatException2) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException2, (long)-7126570647981198484L, (long)l5);
                }
            }
            {
                floatState5 = ClickGuiScreen.j.b;
                d5 = this.b;
                d4 = this.c;
                d3 = this.d;
                d2 = this.e;
                n3 = 15;
                d = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
            }
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l10;
            float f2 = 1.0f;
            IntState5 intState5 = ISO88591CryptoHelper3.a.b.a(objectArray6);
            double d11 = d;
            int n5 = n3;
            double d12 = d2;
            double d13 = d3;
            Object[] objectArray7 = new Object[9];
            objectArray7[8] = Float.valueOf(f2);
            objectArray7[7] = intState5;
            objectArray7[6] = d11;
            objectArray7[5] = n5;
            objectArray7[4] = d12;
            objectArray7[3] = d13;
            objectArray7[2] = l7;
            objectArray7[1] = d4;
            objectArray7[0] = d5;
            floatState5.o(objectArray7);
        }
        for (ClientComponent12 clientComponent12 : this.g) {
            try {
                Object[] objectArray8 = new Object[5];
                objectArray8[4] = Float.valueOf(f);
                objectArray8[3] = n;
                objectArray8[2] = n2;
                objectArray8[1] = guiGraphicsExtractor;
                objectArray8[0] = l;
                clientComponent12.a(objectArray8);
                if (callSite == false) return;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-7126570647981198484L, (long)l5);
            }
        }
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l4;
        FloatState5.d(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l2;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l3;
        ClientAccessor23.a(objectArray10).n(objectArray11);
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
            try {
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.e;
                objectArray2[5] = this.d;
                objectArray2[4] = l3;
                objectArray2[3] = this.c;
                objectArray2[2] = this.b;
                objectArray2[1] = d2;
                objectArray2[0] = d;
                if (!HuePopup.e(objectArray2)) break block5;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1065057056171057331L, (long)l);
            }
            for (ClientComponent12 clientComponent12 : this.g) {
                try {
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = n;
                    objectArray3[2] = d2;
                    objectArray3[1] = d;
                    objectArray3[0] = l4;
                    if (!clientComponent12.a(objectArray3)) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)-1065057056171057331L, (long)l);
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean b(Object[] objectArray) {
        block5: {
            double d = (Double)objectArray[0];
            double d2 = (Double)objectArray[1];
            int n = (Integer)objectArray[2];
            double d3 = (Double)objectArray[3];
            long l = (Long)objectArray[4];
            double d4 = (Double)objectArray[5];
            long l2 = l;
            long l3 = l2 ^ 0x3739B19293C8L;
            long l4 = l2 ^ 0x39373295FEE6L;
            CallSite callSite = ZkmStringPool.a("r", (long)3915358005368645153L, (long)l);
            try {
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.e;
                objectArray2[5] = this.d;
                objectArray2[4] = l4;
                objectArray2[3] = this.c;
                objectArray2[2] = this.b;
                objectArray2[1] = d2;
                objectArray2[0] = d;
                if (!HuePopup.e(objectArray2)) break block5;
            }
            catch (NumberFormatException numberFormatException) {
                throw ZkmStringPool.a("r", (Object)numberFormatException, (long)4008325967058917845L, (long)l);
            }
            for (ClientComponent12 clientComponent12 : this.g) {
                try {
                    Object[] objectArray3 = new Object[6];
                    objectArray3[5] = d4;
                    objectArray3[4] = d3;
                    objectArray3[3] = n;
                    objectArray3[2] = d2;
                    objectArray3[1] = d;
                    objectArray3[0] = l3;
                    if (!clientComponent12.b(objectArray3)) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ZkmStringPool.a("r", (Object)numberFormatException, (long)4008325967058917845L, (long)l);
                }
            }
            return true;
        }
        return false;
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

