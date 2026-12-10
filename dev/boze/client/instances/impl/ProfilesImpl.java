/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IProfiles;
import dev.boze.api.utility.ProfileHelper$ProfileCategory;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.data.ClientData9;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashSet;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ProfilesImpl
implements IProfiles {
    private static final long a = 46025210012851L;
    private static final long b;

    /*
     * Unable to fully structure code
     */
    @Override
    public String getSelectedProfile(ProfileHelper$ProfileCategory var1_1) {
        var2_2 = ProfilesImpl.a ^ 90530714914645L;
        var4_3 = var2_2 ^ 116175325417706L;
        var7_4 = "";
        var6_5 = ZkmStringPool.a("r", (long)-5816066503574435105L, (long)var2_2);
        
        if (var6_5 != null) {
        }
        ** GOTO lbl15
    
        {
            ** switch (ClientData9.a[var1_1.ordinal()])
        }
lbl-1000:
        // 1 sources

        {
            case 1: {
                var7_4 = Configs.x.y.b(new Object[0]);
lbl15:
                // 2 sources

                if (var6_5 != null) break;
            }
lbl16:
            // 2 sources

            case 2: {
                var7_4 = Configs.x.z.b(new Object[0]);
                if (var6_5 != null) break;
            }
lbl19:
            // 2 sources

            case 3: {
                var7_4 = Configs.x.A.b(new Object[0]);
                if (var6_5 != null) break;
            }
lbl22:
            // 2 sources

            case 4: {
                var7_4 = Configs.x.B.b(new Object[0]);
            }
        }
lbl24:
        // 5 sources

        v1 = new Object[2];
        v1[1] = var4_3;
        v1[0] = var7_4;
        return this.a(v1);
    }

    @Override
    public String[] getAvailableProfiles(ProfileHelper$ProfileCategory profileHelper$ProfileCategory) {
        String[] stringArray;
        block10: {
            HashSet hashSet;
            long l = a ^ 0x1D810730750AL;
            long l2 = l ^ 0x267E792A2AB5L;
            CallSite callSite = ZkmStringPool.a("r", (long)6131195158589288576L, (long)l);
            switch (profileHelper$ProfileCategory) {
                case MAIN: {
                    hashSet = MainProfileTaskHelper.b;
                    if (callSite != null) break;
                }
                case VISUALS: {
                    hashSet = MainProfileTaskHelper.c;
                    if (callSite != null) break;
                }
                case BINDS: {
                    hashSet = MainProfileTaskHelper.d;
                    if (callSite != null) break;
                }
                case CLIENT: {
                    hashSet = MainProfileTaskHelper.e;
                    if (callSite != null) break;
                }
                default: {
                    hashSet = new HashSet();
                }
            }
            String[] stringArray2 = new String[hashSet.size()];
            int n = 0;
            for (String string : hashSet) {
                
                stringArray = stringArray2;
                if (callSite != null) {
                    int n2 = n++;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = string;
                    stringArray[n2] = this.a(objectArray);
                    continue;
                }
                break block10;
            
            }
            stringArray = stringArray2;
        }
        return stringArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        int n;
        int n2;
        boolean bl;
        String string;
        String string2 = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = a ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)6561865746319556230L, (long)l);
        
        string = string2;
        if (callSite == null) return string;
    
        {
            if (string == null) return "";
            bl = string2.isEmpty();
        }
        if (bl) {
            return "";
        }
        int n3 = string2.lastIndexOf((int)b);
        
        n2 = n3;
        n = -1;
    
        {
            if (n2 == n) return string2;
        }
        
        if (n3 != string2.length() - 1) return string2.substring(n3 + 1);
        return string2;
    
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3EDFC9E98A54L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4141151160703169314L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

