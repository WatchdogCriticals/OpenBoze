/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.gui.popups;

import dev.boze.api.addon.AddonModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.BkgXTElement;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.GuiElement10;
import dev.boze.client.gui.components.GuiElement18;
import dev.boze.client.gui.components.GuiElement8;
import dev.boze.client.gui.components.GuiElement9;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BindPopup2
extends ClientComponent33 {
    private final ArrayList g = new ArrayList();
    private final BkgXTElement h;
    private static final Map m = new HashMap(13);

    public BindPopup2(AddonModule addonModule, long l) {
        super(addonModule.getTitle(), 150.0 * GuiHelper4.a, 30.0 + 80.0 * GuiHelper4.a, true);
        this.h = new GuiElement18(this, "Bind", this.b + 6.0, this.c + 6.0, this.d - 12.0, 20.0 * GuiHelper4.a, addonModule);
        this.g.add(this.h);
        this.g.add(new GuiElement8(this, "Hold Bind", this.b + 6.0, this.c + 12.0 + 20.0 * GuiHelper4.a, this.d - 12.0, 20.0 * GuiHelper4.a, addonModule));
        this.g.add(new GuiElement9(this, "Show in ArrayList", this.b + 6.0, this.c + 18.0 + 40.0 * GuiHelper4.a, this.d - 12.0, 20.0 * GuiHelper4.a, addonModule));
        this.g.add(new GuiElement10(this, "Toggle Notifications", this.b + 6.0, this.c + 24.0 + 60.0 * GuiHelper4.a, this.d - 12.0, 20.0 * GuiHelper4.a, addonModule));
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
            
            d10 = this.b;
            d9 = this.c;
            d8 = this.d;
            d7 = this.e;
            n4 = 15;
            d6 = ZkmStringPool.a("r", (Object)new Object[0], (long)-6998340121199018985L, (long)l5) != false ? GuiHelper4.a * 6.0 : 0.0;
        
            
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
            
            Object[] objectArray8 = new Object[5];
            objectArray8[4] = Float.valueOf(f);
            objectArray8[3] = n;
            objectArray8[2] = n2;
            objectArray8[1] = guiGraphicsExtractor;
            objectArray8[0] = l;
            clientComponent12.a(objectArray8);
            if (callSite == false) return;
        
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
        block10: {
            long l;
            block9: {
                double d = (Double)objectArray[0];
                l = (Long)objectArray[1];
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
                if (!BindPopup2.e(objectArray2)) break block9;
            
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
            
            
            if (!this.h.e(new Object[0])) break block10;
        
            this.h.b(new Object[0]);
        
        }
        return false;
    }

    @Override
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l2 = l;
        long l3 = l2 ^ 0x40EAAE1AA3D7L;
        long l4 = l2 ^ 0L;
        Iterator iterator = this.g.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5432875402791823782L, (long)l);
        while (iterator.hasNext()) {
            ClientComponent12 clientComponent12 = (ClientComponent12)iterator.next();
            
            boolean bl;
            
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n3;
            objectArray2[2] = l3;
            objectArray2[1] = n2;
            objectArray2[0] = n;
            bl = clientComponent12.c(objectArray2);
        
            if (!bl) continue;
        
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = n3;
        objectArray3[2] = n2;
        objectArray3[1] = n;
        objectArray3[0] = l4;
        return super.d(objectArray3);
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

