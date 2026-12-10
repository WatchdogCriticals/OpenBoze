/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.PlayerComponent2;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.hud.Custom;
import dev.boze.client.utils.data.VersionInfo;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.meteordev.starscript.Script;

public class Watermark
extends Custom {
    private final ToggleOption Q;
    private final ToggleOption R;
    public static final Watermark S;
    private String T;
    private Script U;
    private static final long W;
    private static final Map kb;
    private static final long lb;

    public Watermark() {
        long l;
        long l2 = l = W ^ 0x504D92D7161CL;
        long l3 = l2 ^ 0x137AF6C28CC7L;
        long l4 = l2 ^ 0x49D986E0F1EFL;
        super("Watermark", l4, "Shows the client watermark", 0.0, 0.0, 1);
        this.Q = new ToggleOption("Version", true, "Show client version in watermark");
        this.R = new ToggleOption("Build", false, "Show client build in watermark", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = W ^ 0x525B71024194L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-2530638810188593436L, (long)l);
                    
                    bl = Bootstrap.b.isEmpty();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8402807202126579449L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String d(Object[] objectArray) {
        Object object;
        String string;
        block25: {
            CallSite callSite;
            long l;
            long l2;
            block24: {
                Script script;
                int n;
                long l3;
                block23: {
                    block26: {
                        CallSite callSite2;
                        block22: {
                            l2 = (Long)objectArray[0];
                            long l4 = l2;
                            l3 = l4 ^ 0x6C477D5B3E88L;
                            l = l4 ^ 0x63EC2349045CL;
                            long l5 = l4 ^ 0x2BD02687F6FL;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l5;
                            callSite = ZkmStringPool.a("r", (Object)objectArray2, (long)-5897395934264105148L, (long)l2);
                            CallSite callSite3 = ZkmStringPool.a("r", (long)-5946967145411037315L, (long)l2);
                            
                            callSite2 = callSite;
                            if (callSite3 == null) return callSite2;
                        
                            {
                                if (((String)((Object)callSite2)).isEmpty()) break block22;
                                n = ((String)((Object)callSite)).indexOf((int)lb);
                                if (l2 < 0L) break block23;
                            }
                            if (n >= 0) break block26;
                        }
                        callSite2 = callSite;
                        return callSite2;
                    }
                    n = ((String)((Object)callSite)).equals(this.T) ? 1 : 0;
                }
                
                if (n == 0) {
                    this.T = callSite;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = callSite;
                    objectArray3[0] = l3;
                    this.U = PlayerComponent2.a(objectArray3);
                }
            
                
                script = this.U;
            
                {
                    if (script != null) break block24;
                    return callSite;
                }
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l;
            objectArray4[0] = this.U;
            string = PlayerComponent2.i(objectArray4);
            
            if (string != null) break block25;
        
            object = callSite;
            return object;
        }
        object = string;
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String e(Object[] var1_1) {
        block17: {
            block18: {
                block16: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = ZkmStringPool.a("r", (long)7837117928830858950L, (long)var2_2);
                    
                    v0 = this.Q.a() != false ? VersionInfo.a : "";
                
                    
                    v2 = this.R.a();
                    v3 = var4_3;
                    if (var2_2 >= 0L) {
                        if (v3 == null) break block16;
                    }
                    ** GOTO lbl26
                
                    {
                        if (!v2) break block17;
                    }
                    v2 = Bootstrap.b.isEmpty();
                }
                
                if (var2_2 < 0L) break block18;
                v3 = var4_3;
lbl26:
                // 2 sources

                if (v3 == null) break block18;
            
                {
                    if (v2) break block17;
                }
                v2 = this.Q.a();
            }
            
            if (v2) {
                v8 = "+" + Bootstrap.b;
                return v0 + (String)v8;
            }
        
            v8 = Bootstrap.b;
            return v0 + (String)v8;
        }
        v8 = "";
        return v0 + (String)v8;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        W = 87026760128753L;
        kb = new HashMap(13);
        long l = W ^ 0x744CFD46E0E4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5035242392466846273L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                lb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                S = new Watermark();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String d(byte[] byArray) {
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

