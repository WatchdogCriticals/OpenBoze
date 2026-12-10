/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.utils.KeybindHelper2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent112
implements MinecraftAccessor {
    private static final boolean[] a;
    private static final boolean[] b;
    private static IBeamMode c;
    private static final long d;

    public static void a(Object[] objectArray) {
        block6: {
            int n;
            boolean bl;
            long l;
            block5: {
                l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                bl = (Boolean)objectArray[2];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3150105902769069943L, (long)l);
                
                n = n2;
                if (callSite == null) break block5;
                if (n < 0) break block6;
            
                n = n2;
            }
            
            if (n < a.length) {
                ClientComponent112.a[n2] = bl;
            }
        
        }
    }

    public static void b(Object[] objectArray) {
        block6: {
            int n;
            boolean bl;
            long l;
            block5: {
                l = (Long)objectArray[0];
                int n2 = (Integer)objectArray[1];
                bl = (Boolean)objectArray[2];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)1942187963852287540L, (long)l);
                
                n = n2;
                if (callSite == null) break block5;
                if (n < 0) break block6;
            
                n = n2;
            }
            
            if (n < b.length) {
                ClientComponent112.b[n2] = bl;
            }
        
        }
    }

    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        KeyMapping keyMapping = (KeyMapping)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l2 = (l = d ^ l) ^ 0x7DAC26E8BA70L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = bl;
        objectArray2[1] = KeybindHelper2.a(new Object[]{keyMapping});
        objectArray2[0] = l2;
        ClientComponent112.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        int n;
        int n2;
        CallSite callSite;
        long l;
        int n3;
        block18: {
            block19: {
                block16: {
                    block17: {
                        n3 = (Integer)objectArray[0];
                        l = (Long)objectArray[1];
                        l = d ^ l;
                        callSite = ZkmStringPool.a("r", (long)-4087001794332871800L, (long)l);
                        
                        n2 = BooleanState6.a;
                        if (callSite == null) break block16;
                    
                        if (n2 == 0) break block17;
                        return false;
                    }
                    n2 = n3;
                }
                
                n = -1;
                if (callSite == null) break block18;
            
                if (n2 != n) break block19;
                return false;
            }
            
            n2 = n3;
            n = a.length;
        
        }
        
        if (n2 >= n) return false;
        bl = a[n3];
    
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        int n;
        int n2;
        CallSite callSite;
        long l;
        int n3;
        block11: {
            block12: {
                n3 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                l = d ^ l;
                callSite = ZkmStringPool.a("r", (long)7365186382076580598L, (long)l);
                
                n2 = n3;
                n = -1;
                if (callSite == null) break block11;
            
                if (n2 != n) break block12;
                return false;
            }
            
            n2 = n3;
            n = b.length;
        
        }
        
        if (n2 >= n) return false;
        bl = b[n3];
    
        
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] objectArray) {
        block6: {
            IBeamMode iBeamMode;
            block5: {
                IBeamMode iBeamMode2 = (IBeamMode)((Object)objectArray[0]);
                long l = (Long)objectArray[1];
                long l2 = (l = d ^ l) ^ 0x87B7D355526L;
                CallSite callSite = ZkmStringPool.a("r", (long)7599609051232935351L, (long)l);
                
                iBeamMode = c;
                if (callSite == null) break block5;
            
                {
                    if (iBeamMode == iBeamMode2) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                GLFW.glfwSetCursor((long)ClientComponent112.l.getWindow().handle(), (long)iBeamMode2.a(objectArray2));
                iBeamMode = iBeamMode2;
            }
            c = iBeamMode;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 139390611825698L;
        long l = d ^ 0x3EE074A34E7EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "R_\u0018z\u008a\u0089\u00b5\u00ceg\u00eb\u00ab\u0092\u00e0\u00f8\u00bcj";
        int n2 = "R_\u0018z\u008a\u0089\u00b5\u00ceg\u00eb\u00ab\u0092\u00e0\u00f8\u00bcj".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        a = new boolean[(int)lArray[0]];
        b = new boolean[(int)lArray[1]];
        c = IBeamMode.Normal;
    }
}

