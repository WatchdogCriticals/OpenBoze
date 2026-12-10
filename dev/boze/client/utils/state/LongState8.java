/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Style
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.data.ClientData31;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Style;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class LongState8 {
    public final List a = new ArrayList();
    public List b = new ArrayList();
    public final StringBuilder c = new StringBuilder();
    public Style d = null;
    private static final long e = 130726682977431L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Style style;
        long l;
        long l2;
        int n;
        Style style2;
        block8: {
            block9: {
                style2 = (Style)objectArray[0];
                n = (Integer)objectArray[1];
                l2 = (Long)objectArray[2];
                l = (l2 = e ^ l2) ^ 0x3E6024548AD0L;
                CallSite callSite = ZkmStringPool.a("r", (long)3710924785241334903L, (long)l2);
                
                style = this.d;
                if (callSite == null) break block8;
            
                {
                    if (style != null) break block9;
                }
                this.d = style2;
            }
            style = style2;
        }
        
        if (ZkmStringPool.a("\u00fd", (Object)style, (Object)this.d, (long)3507800709423772768L, (long)l2) == false) {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            this.b(objectArray2);
            this.d = style2;
        }
    
        this.c.appendCodePoint(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block8: {
            Style style;
            String string;
            ClientData31 clientData31;
            ClientData31 clientData312;
            List list;
            LongState8 longState8;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = e ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-2506091653453559248L, (long)l);
                
                longState8 = this;
                if (callSite == null) break block7;
            
                {
                    if (longState8.c.length() <= 0) break block8;
                }
                longState8 = this;
            }
            
            ClientData31 clientData313;
            list = longState8.b;
            clientData312 = clientData313;
            clientData31 = clientData313;
            string = this.c.toString();
            style = this.d == null ? Style.EMPTY : this.d;
        
            clientData312(string, style);
            list.add(clientData31);
            this.c.setLength(0);
        }
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0xECDAE00EA33L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.b(objectArray2);
        this.a.add(this.b);
        this.b = new ArrayList();
        this.d = null;
    }

    public List a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = e ^ l) ^ 0x1E1EB577D2B9L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.b(objectArray2);
        this.a.add(this.b);
        return this.a;
    }
}

