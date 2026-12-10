/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.access;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.gui.components.TextComponent2;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.state.StringState9;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public interface ClientAccessor23 {
    public static final long t = 77559524965828L;

    public static ClientAccessor23 a(Object[] objectArray) {
        ClientAccessor23 clientAccessor23;
        block3: {
            long l;
            block2: {
                long l2 = (Long)objectArray[0];
                l = (l2 = t ^ l2) ^ 0x563A169E0DC1L;
                
                if (!TtfGuiHelper.a(new Object[0])) break block2;
                clientAccessor23 = TtfGuiHelper.a(new Object[0]);
                break block3;
            
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            clientAccessor23 = TtfGuiHelper.a(objectArray2);
        }
        return clientAccessor23;
    }

    public static ClientAccessor23 b(Object[] objectArray) {
        ClientAccessor23 clientAccessor23;
        GuihudMode guihudMode;
        block3: {
            long l;
            block2: {
                GuihudMode guihudMode2 = (GuihudMode)((Object)objectArray[0]);
                long l2 = (Long)objectArray[1];
                l = (l2 = t ^ l2) ^ 0x434F0711F135L;
                guihudMode = TtfGuiHelper.a(new Object[0]);
                
                TtfGuiHelper.a(new Object[]{guihudMode2});
                if (!TtfGuiHelper.a(new Object[0])) break block2;
                clientAccessor23 = TtfGuiHelper.a(new Object[0]);
                break block3;
            
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            clientAccessor23 = TtfGuiHelper.a(objectArray2);
        }
        TextComponent4 textComponent4 = clientAccessor23;
        TtfGuiHelper.a(new Object[]{guihudMode});
        return textComponent4;
    }

    public void h(Object[] var1);

    public void i(Object[] var1);

    default public void j(Object[] objectArray) {
        double d = (Double)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = t ^ l) ^ 0x66AE67F5172AL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = bl;
        objectArray2[1] = d;
        objectArray2[0] = l2;
        this.i(objectArray2);
    }

    default public void k(Object[] objectArray) {
        double d = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = t ^ l) ^ 0x745184BE7369L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = false;
        objectArray2[1] = d;
        objectArray2[0] = l2;
        this.i(objectArray2);
    }

    default public void l(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = t ^ l) ^ 0x2B4E470DC205L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = false;
        objectArray2[1] = 1.0;
        objectArray2[0] = l2;
        this.i(objectArray2);
    }

    public double c(Object[] var1);

    public void m(Object[] var1);

    public double d(Object[] var1);

    default public double e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l2 = (l = t ^ l) ^ 0x72F7D37B4839L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = bl;
        objectArray2[2] = string.length();
        objectArray2[1] = l2;
        objectArray2[0] = string;
        return this.d(objectArray2);
    }

    default public double f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = t ^ l) ^ 0x3688664ED2C3L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = string.length();
        objectArray2[1] = l2;
        objectArray2[0] = string;
        return this.d(objectArray2);
    }

    public double g(Object[] var1);

    default public double h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = t ^ l) ^ 0x2FD687183E37L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = false;
        return this.g(objectArray2);
    }

    public double i(Object[] var1);

    default public double j(Object[] objectArray) {
        String string = (String)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        long l = (Long)objectArray[4];
        long l2 = (l = t ^ l) ^ 0x4C3A721B02D6L;
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = TextComponent2.a;
        objectArray2[4] = stringState9;
        objectArray2[3] = d2;
        objectArray2[2] = d;
        objectArray2[1] = string;
        objectArray2[0] = l2;
        return this.i(objectArray2);
    }

    default public void n(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = t ^ l) ^ 0x334802227638L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = null;
        this.o(objectArray2);
    }

    public void o(Object[] var1);
}

