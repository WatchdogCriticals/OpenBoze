/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IHudRender;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

public class HudRenderImpl
implements IHudRender {
    private boolean a = false;
    private static final long b = 91494167103448L;
    private static final Map e = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void start() {
        block5: {
            HudRenderImpl hudRenderImpl;
            block6: {
                long l = b ^ 0x7C42407AED0CL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5873966414886679571L, (long)l);
                try {
                    hudRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5852736018655596621L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-5852736018655596621L, (long)l);
                    }
                }
                if (!hudRenderImpl.a) break block6;
                throw new RuntimeException("HUD rendering session already started");
            }
            hudRenderImpl = this;
        }
        hudRenderImpl.a = true;
        FloatState5.c(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void draw() {
        block5: {
            HudRenderImpl hudRenderImpl;
            long l;
            block6: {
                long l2 = b ^ 0x5728A35A9A9EL;
                l = l2 ^ 0x16D4F2530D85L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2744572612004103041L, (long)l2);
                try {
                    hudRenderImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-2786376924299634655L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-2786376924299634655L, (long)l2);
                    }
                }
                if (hudRenderImpl.a) break block6;
                throw new RuntimeException("HUD rendering session not started");
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            FloatState5.d(objectArray);
            hudRenderImpl = this;
        }
        hudRenderImpl.a = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void line(ClientColor clientColor, float f, double d, double d2, double d3, double d4) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = b ^ 0x7B0E6AC56A9FL;
            l = l2 ^ 0xF150A747292L;
            CallSite callSite = ZkmStringPool.a("r", (long)3019801981119450238L, (long)l2);
            try {
                bl2 = this.a;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)2978533936312461344L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)2978533936312461344L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("HUD rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2978533936312461344L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2978533936312461344L, (long)l2);
        }
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(f);
        objectArray[5] = stringState.a(new Object[0]);
        objectArray[4] = d4;
        objectArray[3] = l;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        FloatState5.m(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void quad(ClientColor clientColor, float f, double d, double d2, double d3, double d4) {
        boolean bl;
        long l;
        long l2;
        block9: {
            boolean bl2;
            l2 = b ^ 0x3C7F9F320E0DL;
            l = l2 ^ 0x40991ED55C31L;
            CallSite callSite = ZkmStringPool.a("r", (long)5582839108517112044L, (long)l2);
            try {
                bl2 = this.a;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)5604632586194177202L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)5604632586194177202L, (long)l2);
                }
            }
            if (bl2) break block9;
            throw new RuntimeException("HUD rendering session not started");
        }
        try {
            bl = clientColor instanceof StringState;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5604632586194177202L, (long)l2);
        }
        if (!bl) return;
        StringState stringState = (StringState)clientColor;
        try {
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)5604632586194177202L, (long)l2);
        }
        Object[] objectArray = new Object[7];
        objectArray[6] = Float.valueOf(f);
        objectArray[5] = stringState.a(new Object[0]);
        objectArray[4] = d4;
        objectArray[3] = l;
        objectArray[2] = d3;
        objectArray[1] = d2;
        objectArray[0] = d;
        FloatState5.j(objectArray);
    }

    @Override
    public double getScale() {
        return HUD.x.A.a(new Object[0]);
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

