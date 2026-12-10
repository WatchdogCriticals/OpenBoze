/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.settings;

import dev.boze.api.client.module.BaseModule;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.access.ClientAccessor8;
import dev.boze.client.utils.state.StringState;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ColorOptionSubclass
extends ColorOption
implements ClientAccessor8 {
    private final ClientColorBindingImpl a;
    private static final long e = 92563817485408L;
    private static final Map l = new HashMap(13);

    public ColorOptionSubclass(ClientModule clientModule, ClientColorBindingImpl clientColorBindingImpl, long l) {
        long l2 = (l = e ^ l) ^ 0x285B9BE45931L;
        super((BaseModule)clientModule, clientColorBindingImpl.a, clientColorBindingImpl.b, (ClientColor)new StringState("_default", clientColorBindingImpl.q, l2), clientColorBindingImpl.r, clientColorBindingImpl.o ? clientColorBindingImpl.r : clientColorBindingImpl.s, clientColorBindingImpl.o);
        this.a = clientColorBindingImpl;
    }

    @Override
    public ColorOption$Value getValue() {
        long l = e ^ 0x6A4C1264D4EDL;
        long l2 = l ^ 0x5306246DE90EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a(objectArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public ColorOption$Value setValue(ColorOption$Value colorOption$Value) {
        ColorOption$Value colorOption$Value2;
        ClientComponent79 clientComponent79;
        float f;
        String string;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block25: {
            ColorOption$Value colorOption$Value3;
            block23: {
                block24: {
                    CallSite callSite;
                    block21: {
                        block22: {
                            long l6 = l5 = e ^ 0x664E1E79FB90L;
                            l4 = l6 ^ 0x7EEDA34B98E0L;
                            l3 = l6 ^ 0x3752F781F98EL;
                            l2 = l6 ^ 0x1F03258BF872L;
                            l = l6 ^ 0x5F042870C673L;
                            callSite = ZkmStringPool.a("r", (long)3174446502543581099L, (long)l5);
                            colorOption$Value3 = colorOption$Value;
                            if (callSite != null) break block21;
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)2954003190152318463L, (long)l5);
                                }
                            }
                            
                            if (colorOption$Value3 != null) break block22;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            return this.a(objectArray);
                        
                        }
                        colorOption$Value3 = colorOption$Value;
                    }
                    if (callSite != null) break block23;
                    {
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)2954003190152318463L, (long)l5);
                        }
                    }
                    
                    if (colorOption$Value3.name != null) break block24;
                    string = "_default";
                    break block25;
                
                }
                colorOption$Value3 = colorOption$Value;
            }
            string = colorOption$Value3.name;
        }
        String string2 = string;
        float f2 = colorOption$Value.fillOpacity;
        
        float f3 = f = this.isSingleOpacity() ? f2 : colorOption$Value.outlineOpacity;
    
        if (string2.startsWith("_default")) {
            ColorOption$Value colorOption$Value4;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            StringState9 stringState9 = this.a.b(objectArray);
            
            stringState9.c = f2;
            stringState9.d = f;
            colorOption$Value4 = this.isSingleOpacity() ? new ColorOption$Value("_default", new StringState("_default", this.a.q, l3), f2) : new ColorOption$Value("_default", new StringState("_default", this.a.q, l3), f2, f);
        
            ColorOption$Value colorOption$Value5 = colorOption$Value4;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = colorOption$Value5;
            objectArray2[0] = this;
            return ColorOptionSubclass.b(objectArray2);
        }
        Object object = Colors.x.y;
        synchronized (object) {
            clientComponent79 = (ClientComponent79)Colors.x.y.get(string2);
        }
        
        if (clientComponent79 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            return this.a(objectArray);
        }
    
        object = new StringState9(string2, clientComponent79, f2, f);
        Object[] objectArray = new Object[2];
        objectArray[1] = object;
        objectArray[0] = l4;
        this.a.c(objectArray);
        StringState stringState = new StringState(string2, clientComponent79, l3);
        
        colorOption$Value2 = this.isSingleOpacity() ? new ColorOption$Value(string2, stringState, f2) : new ColorOption$Value(string2, stringState, f2, f);
    
        ColorOption$Value colorOption$Value6 = colorOption$Value2;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = colorOption$Value6;
        objectArray3[0] = this;
        return ColorOptionSubclass.c(objectArray3);
    }

    @Override
    public ColorOption$Value reset() {
        long l = e ^ 0x3B9195069CCEL;
        long l2 = l ^ 0x42DCAEF49F2CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.a.b(objectArray);
        return ColorOptionSubclass.d(new Object[]{this});
    }

    @Override
    public ClientColorBindingImpl a(Object[] objectArray) {
        return this.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ColorOption$Value a(Object[] var1_1) {
        block28: {
            block31: {
                block30: {
                    block29: {
                        block27: {
                            var2_2 = (Long)var1_1[0];
                            v0 = var2_2 = ColorOptionSubclass.e ^ var2_2;
                            var4_3 = v0 ^ 118448627295204L;
                            var6_4 = v0 ^ 4984173924012L;
                            var8_5 = v0 ^ 66492242914205L;
                            var11_6 = this.a.a(new Object[0]);
                            var10_7 = ZkmStringPool.a("r", (long)4476276136213630392L, (long)var2_2);
                            var12_8 = var11_6.a;
                            var13_9 = var11_6.c;
                            
                            v1 = this.isSingleOpacity() != false ? var13_9 : var11_6.d;
                        
                            var14_10 = v1;
                            var15_11 = super.getValue();
                            
                            v3 = var15_11;
                            if (var10_7 != null) break block27;
                            if (v3 == null) break block28;
                        
                            v3 = var15_11;
                        }
                        
                        if (v3.color == null) break block28;
                    
                        {
                            v8 = new Object[3];
                            v8[2] = var12_8;
                            v8[1] = var15_11.name;
                            v8[0] = var4_3;
                            v9 = this.b(v8);
                            if (var10_7 != null) break block29;
                            if (!v9) break block28;
                        }
                        v10 = new Object[3];
                        v10[2] = Float.valueOf(var13_9);
                        v10[1] = Float.valueOf(var15_11.fillOpacity);
                        v10[0] = var6_4;
                        v9 = this.c(v10);
                    }
                    
                    if (var10_7 != null) break block30;
                
                    {
                        if (!v9) break block28;
                    }
                    v9 = this.isSingleOpacity();
                }
                
                if (var10_7 != null) break block31;
            
                {
                    if (v9) ** GOTO lbl84
                }
                v15 = new Object[3];
                v15[2] = Float.valueOf(var14_10);
                v15[1] = Float.valueOf(var15_11.outlineOpacity);
                v15[0] = var6_4;
                v9 = this.c(v15);
            }
            
            if (!v9) break block28;
lbl84:
            // 2 sources

            return var15_11;
        
        }
        var16_12 = new StringState(var12_8, var11_6.b, var8_5);
        
        v17 = this.isSingleOpacity() != false ? new ColorOption$Value(var12_8, var16_12, var13_9) : new ColorOption$Value(var12_8, var16_12, var13_9, var14_10);
    
        var17_13 = v17;
        v19 = new Object[2];
        v19[1] = var17_13;
        v19[0] = this;
        return ColorOptionSubclass.e(v19);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        String string;
        String string2;
        block8: {
            String string3;
            block9: {
                long l = (Long)objectArray[0];
                string3 = (String)objectArray[1];
                string2 = (String)objectArray[2];
                l = e ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5303783474828491324L, (long)l);
                
                string = string3;
                if (callSite != null) break block8;
            
                {
                    if (string != null) break block9;
                    if (string2 != null) return false;
                }
                return true;
            }
            string = string3;
        }
        boolean bl = string.equals(string2);
        return bl;
    }

    private boolean c(Object[] objectArray) {
        float f;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                float f2 = ((Float)objectArray[1]).floatValue();
                float f3 = ((Float)objectArray[2]).floatValue();
                l = e ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7265077825006016372L, (long)l);
                
                float f4 = Math.abs(f2 - f3) - 1.0E-4f;
                f = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                if (callSite != null) break block2;
                if (f >= 0) break block3;
            
                f = 1.0f;
                break block2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((ColorOption$Value)object);
    }

    @Override
    public Object getValue() {
        return this.getValue();
    }

    @Override
    public OptionBase a(Object[] objectArray) {
        return this.a(new Object[0]);
    }

    public static ColorOption$Value b(Object[] objectArray) {
        ColorOptionSubclass colorOptionSubclass = (ColorOptionSubclass)objectArray[0];
        ColorOption$Value colorOption$Value = (ColorOption$Value)objectArray[1];
        return super.setValue(colorOption$Value);
    }

    public static ColorOption$Value c(Object[] objectArray) {
        ColorOptionSubclass colorOptionSubclass = (ColorOptionSubclass)objectArray[0];
        ColorOption$Value colorOption$Value = (ColorOption$Value)objectArray[1];
        return super.setValue(colorOption$Value);
    }

    public static ColorOption$Value d(Object[] objectArray) {
        ColorOptionSubclass colorOptionSubclass = (ColorOptionSubclass)objectArray[0];
        return super.reset();
    }

    public static ColorOption$Value e(Object[] objectArray) {
        ColorOptionSubclass colorOptionSubclass = (ColorOptionSubclass)objectArray[0];
        ColorOption$Value colorOption$Value = (ColorOption$Value)objectArray[1];
        return super.setValue(colorOption$Value);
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

