/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

import dev.boze.api.render.ClientColor;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class StringState
extends ClientColor {
    private final String a;
    private final ClientComponent79 c;
    private static final long e = 54698732575469L;
    private static final Map h;

    public StringState(String string, ClientComponent79 clientComponent79, long l) {
        long l2 = (l = e ^ l) ^ 0x4B935902C054L;
        int n = (int)(l2 >>> 56);
        int n2 = (int)(l2 << 8 >>> 32);
        int n3 = (int)(l2 << 40 >>> 40);
        Object[] objectArray = new Object[5];
        objectArray[4] = clientComponent79;
        objectArray[3] = string;
        objectArray[2] = n3;
        objectArray[1] = n2;
        objectArray[0] = (int)((byte)n);
        this.a = this.a(objectArray);
        this.c = clientComponent79;
    }

    @Override
    public String getIdentifier() {
        return this.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ClientColor copy() {
        StringState stringState;
        block5: {
            long l = e ^ 0xA852FF0E43BL;
            long l2 = l ^ 0x3E09FDFB68A8L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4990783366150210933L, (long)l);
            
            stringState = new StringState(this.a, this.c, l2);
            if (callSite == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-4905878201109821090L, (long)l) == false ? 1 : 0) != 0, (long)-5040993041467328373L, (long)l);
            }
        }
        return stringState;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void choose(ClientColorBinding clientColorBinding) {
        long l = e ^ 0x49558A0CAAECL;
        
        if (this.c == null) return;
    
        {
            if (clientColorBinding == null) return;
        }
        this.c.a(new Object[]{clientColorBinding});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void unchoose(ClientColorBinding clientColorBinding) {
        long l = e ^ 0x3777F161B22L;
        long l2 = l ^ 0x481B945079FFL;
        
        if (this.c == null) return;
    
        {
            if (clientColorBinding == null) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = clientColorBinding;
        objectArray[0] = l2;
        this.c.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void delete() {
        block6: {
            ClientComponent79 clientComponent79;
            long l;
            block5: {
                long l2 = e ^ 0x66FF8169F733L;
                l = l2 ^ 0x55D76A492406L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6217992782701057661L, (long)l2);
                
                clientComponent79 = this.c;
                if (callSite != null) break block5;
            
                {
                    if (clientComponent79 == null) break block6;
                }
                clientComponent79 = this.c;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            clientComponent79.c(objectArray);
        }
    }

    public ClientComponent79 a(Object[] objectArray) {
        return this.c;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getRed() {
        int n;
        CallSite callSite;
        long l;
        block18: {
            block19: {
                ClientComponent79 clientComponent79;
                long l2;
                block16: {
                    block17: {
                        ClientComponent79 clientComponent792;
                        block14: {
                            block15: {
                                l = e ^ 0x16C42D9841A1L;
                                l2 = l ^ 0x19A32005A767L;
                                callSite = ZkmStringPool.a("r", (long)2244816512673685265L, (long)l);
                                
                                clientComponent792 = this.c;
                                if (callSite != null) break block14;
                            
                                if (clientComponent792 != null) break block15;
                                return 0;
                            }
                            clientComponent792 = this.c;
                        }
                        clientComponent79 = clientComponent792;
                        
                        n = clientComponent79 instanceof IntState5;
                        if (callSite != null) break block16;
                        if (n == 0) break block17;
                    
                        IntState5 intState5 = (IntState5)clientComponent79;
                        return intState5.d;
                    }
                    clientComponent79 = this.c;
                    n = clientComponent79 instanceof ISO88591CryptoHelper2;
                }
                
                if (callSite != null) break block18;
                if (n == 0) break block19;
            
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                return iSO88591CryptoHelper2.a((Object[])objectArray).d;
            }
            n = this.c instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite != null) return n;
    
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getGreen() {
        int n;
        CallSite callSite;
        long l;
        block18: {
            block19: {
                ClientComponent79 clientComponent79;
                long l2;
                block16: {
                    block17: {
                        ClientComponent79 clientComponent792;
                        block14: {
                            block15: {
                                l = e ^ 0x64600BE3632L;
                                l2 = l ^ 0x9210D23D0F4L;
                                callSite = ZkmStringPool.a("r", (long)7544690716396415106L, (long)l);
                                
                                clientComponent792 = this.c;
                                if (callSite != null) break block14;
                            
                                if (clientComponent792 != null) break block15;
                                return 0;
                            }
                            clientComponent792 = this.c;
                        }
                        clientComponent79 = clientComponent792;
                        
                        n = clientComponent79 instanceof IntState5;
                        if (callSite != null) break block16;
                        if (n == 0) break block17;
                    
                        IntState5 intState5 = (IntState5)clientComponent79;
                        return intState5.e;
                    }
                    clientComponent79 = this.c;
                    n = clientComponent79 instanceof ISO88591CryptoHelper2;
                }
                
                if (callSite != null) break block18;
                if (n == 0) break block19;
            
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                return iSO88591CryptoHelper2.a((Object[])objectArray).e;
            }
            n = this.c instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite != null) return n;
    
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getBlue() {
        int n;
        CallSite callSite;
        long l;
        block18: {
            block19: {
                ClientComponent79 clientComponent79;
                long l2;
                block16: {
                    block17: {
                        ClientComponent79 clientComponent792;
                        block14: {
                            block15: {
                                l = e ^ 0x39983A534DFAL;
                                l2 = l ^ 0x36FF37CEAB3CL;
                                callSite = ZkmStringPool.a("r", (long)1404032254657925962L, (long)l);
                                
                                clientComponent792 = this.c;
                                if (callSite != null) break block14;
                            
                                if (clientComponent792 != null) break block15;
                                return 0;
                            }
                            clientComponent792 = this.c;
                        }
                        clientComponent79 = clientComponent792;
                        
                        n = clientComponent79 instanceof IntState5;
                        if (callSite != null) break block16;
                        if (n == 0) break block17;
                    
                        IntState5 intState5 = (IntState5)clientComponent79;
                        return intState5.f;
                    }
                    clientComponent79 = this.c;
                    n = clientComponent79 instanceof ISO88591CryptoHelper2;
                }
                
                if (callSite != null) break block18;
                if (n == 0) break block19;
            
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                return iSO88591CryptoHelper2.a((Object[])objectArray).f;
            }
            n = this.c instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite != null) return n;
    
        if (n == 0) return 0;
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getPacked() {
        int n;
        CallSite callSite;
        long l;
        block18: {
            block19: {
                ClientComponent79 clientComponent79;
                long l2;
                long l3;
                block16: {
                    block17: {
                        ClientComponent79 clientComponent792;
                        block14: {
                            block15: {
                                long l4 = l = e ^ 0xB4BC2D0C712L;
                                l3 = l4 ^ 0x42CCF4D21D4L;
                                l2 = l4 ^ 0x5DB1B7636635L;
                                callSite = ZkmStringPool.a("r", (long)-7380224177647642206L, (long)l);
                                
                                clientComponent792 = this.c;
                                if (callSite != null) break block14;
                            
                                if (clientComponent792 != null) break block15;
                                return 0;
                            }
                            clientComponent792 = this.c;
                        }
                        clientComponent79 = clientComponent792;
                        
                        n = clientComponent79 instanceof IntState5;
                        if (callSite != null) break block16;
                        if (n == 0) break block17;
                    
                        IntState5 intState5 = (IntState5)clientComponent79;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l2;
                        objectArray[0] = 255;
                        return intState5.g(objectArray);
                    }
                    clientComponent79 = this.c;
                    n = clientComponent79 instanceof ISO88591CryptoHelper2;
                }
                
                if (callSite != null) break block18;
                if (n == 0) break block19;
            
                ISO88591CryptoHelper2 iSO88591CryptoHelper2 = (ISO88591CryptoHelper2)clientComponent79;
                Object[] objectArray = new Object[1];
                objectArray[0] = l3;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = 255;
                return iSO88591CryptoHelper2.a(objectArray).g(objectArray2);
            }
            n = this.c instanceof LYr4ZbCryptoHelper;
        }
        
        if (callSite != null) return n;
    
        if (n == 0) return 0;
        return 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        ClientComponent79 clientComponent79;
        block7: {
            int n = (Integer)objectArray[0];
            int n2 = (Integer)objectArray[1];
            int n3 = (Integer)objectArray[2];
            String string = (String)objectArray[3];
            clientComponent79 = (ClientComponent79)objectArray[4];
            long l = ((long)n << 56 | (long)n2 << 32 >>> 8 | (long)n3 << 40 >>> 40) ^ e;
            
            if (string == null) break block7;
        
            if ("_default".equals(string) && clientComponent79 instanceof LYr4ZbCryptoHelper) {
                LYr4ZbCryptoHelper lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
                return "_default_" + lYr4ZbCryptoHelper.f;
            }
            return string;
        }
        if (clientComponent79 instanceof LYr4ZbCryptoHelper) {
            LYr4ZbCryptoHelper lYr4ZbCryptoHelper = (LYr4ZbCryptoHelper)clientComponent79;
            return lYr4ZbCryptoHelper.f;
        }
        return null;
    }

    static {
        long l = e ^ 0x6484F3CB88DL;
        h = new HashMap(13);
        ZkmStringPool.a("r", null, (long)-1731925167971229125L, (long)l);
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

