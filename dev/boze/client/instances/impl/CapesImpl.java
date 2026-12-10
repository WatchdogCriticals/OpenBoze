/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.ICapes;
import dev.boze.api.utility.cape.CapeSource;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.ArrayList;

public class CapesImpl
implements ICapes {
    public final ArrayList a = new ArrayList();
    private static final long b = 121554629350021L;

    @Override
    public void addSource(CapeSource capeSource) {
        this.a.add(capeSource);
    }

    @Override
    public void removeSource(CapeSource capeSource) {
        this.a.remove(capeSource);
    }

    @Override
    public String[] getSources() {
        String[] stringArray;
        block4: {
            long l = b ^ 0x3BBB89A7B958L;
            String[] stringArray2 = new String[this.a.size() + 1];
            stringArray2[0] = "Boze Capes Server";
            int n = 1;
            CallSite callSite = ZkmStringPool.a("r", (long)8030482082424883940L, (long)l);
            for (CapeSource capeSource : this.a) {
                
                stringArray = stringArray2;
                if (callSite != null) {
                    stringArray[n] = capeSource.name;
                    ++n;
                    continue;
                }
                break block4;
            
            }
            stringArray = stringArray2;
        }
        return stringArray;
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

