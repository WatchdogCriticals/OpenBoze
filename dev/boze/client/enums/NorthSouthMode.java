/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class NorthSouthMode
extends Enum {
    public static final NorthSouthMode North;
    public static final NorthSouthMode South;
    public static final NorthSouthMode East;
    public static final NorthSouthMode West;
    public final String name;
    public final String axis;
    private static final /* synthetic */ NorthSouthMode[] a;
    private static final long b;

    public static NorthSouthMode[] values() {
        return (NorthSouthMode[])a.clone();
    }

    public static NorthSouthMode valueOf(String string) {
        return Enum.valueOf(NorthSouthMode.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private NorthSouthMode() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.name = var3_2;
        this.axis = var4_1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static NorthSouthMode a(Object[] objectArray) {
        float f;
        long l;
        block24: {
            float f2;
            block25: {
                CallSite callSite;
                block22: {
                    block23: {
                        block21: {
                            block19: {
                                float f3;
                                block20: {
                                    l = (Long)objectArray[0];
                                    float f4 = ((Float)objectArray[1]).floatValue();
                                    l = b ^ l;
                                    f2 = f4 % 360.0f;
                                    callSite = ZkmStringPool.a("r", (long)-7212500681421254168L, (long)l);
                                    
                                    float f5 = f2 - 0.0f;
                                    f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                                    if (callSite != null) break block19;
                                    if (f >= 0) break block20;
                                
                                    f2 += 360.0f;
                                }
                                f = (f3 = f2 - 315.0f) == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                            }
                            
                            if (callSite != null) break block21;
                        
                            {
                                if (f >= 0) return South;
                            }
                            float f6 = f2 - 45.0f;
                            f = f6 == 0.0f ? 0 : (f6 < 0.0f ? -1 : 1);
                        }
                        
                        if (callSite != null) break block22;
                    
                        {
                            if (f >= 0) break block23;
                            return South;
                        }
                    }
                    float f7 = f2 - 135.0f;
                    f = f7 == 0.0f ? 0 : (f7 < 0.0f ? -1 : 1);
                }
                
                if (callSite != null) break block24;
            
                {
                    if (f >= 0) break block25;
                    return West;
                }
            }
            float f8 = f2 - 225.0f;
            f = f8 == 0.0f ? 0 : (f8 < 0.0f ? -1 : 1);
        }
        
        if (f >= 0) return East;
        return North;
    
    }

    private static NorthSouthMode[] a(Object[] objectArray) {
        return new NorthSouthMode[]{North, South, East, West};
    }

    static {
        b = 113606664303426L;
        North = new NorthSouthMode("North", 0, "North", "Z-");
        South = new NorthSouthMode("South", 1, "South", "Z+");
        East = new NorthSouthMode("East", 2, "East", "X+");
        West = new NorthSouthMode("West", 3, "West", "X-");
        a = NorthSouthMode.a(new Object[0]);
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

