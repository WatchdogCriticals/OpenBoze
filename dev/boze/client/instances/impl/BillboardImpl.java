/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IBillboard;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent104;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class BillboardImpl
implements IBillboard {
    private final Vector3d a = new Vector3d();
    private boolean b = false;
    private static final long c = 12512640565301L;
    private static final Map f = new HashMap(13);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean start(Vec3 vec3, GuiGraphicsExtractor guiGraphicsExtractor, double d, double d2, double d3) {
        block12: {
            boolean bl;
            BillboardImpl billboardImpl;
            CallSite callSite;
            long l;
            long l2;
            block10: {
                block11: {
                    l2 = c ^ 0x67F24E3A8C14L;
                    l = l2 ^ 0x51B1704BFF99L;
                    callSite = ZkmStringPool.a("r", (long)-8606878834271064808L, (long)l2);
                    try {
                        billboardImpl = this;
                        if (callSite == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8572339476108162051L, (long)l2);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8572339476108162051L, (long)l2);
                        }
                    }
                    if (!billboardImpl.b) break block11;
                    throw new RuntimeException("Billboard rendering session already started");
                }
                billboardImpl = this;
            }
            billboardImpl.a.set(vec3.x, vec3.y, vec3.z);
            double d4 = ClientComponent104.d.distance((Vector3dc)this.a);
            double d5 = Math.max(d2, Math.min(d3, 1.0 / d4)) * d * 3.0;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = d5;
                objectArray[1] = this.a;
                objectArray[0] = l;
                bl = ClientComponent104.b(objectArray);
                if (callSite == null) return bl;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8572339476108162051L, (long)l2);
                }
                catch (RuntimeException runtimeException3) {
                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-8572339476108162051L, (long)l2);
                }
            }
            if (bl) break block12;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = this.a;
        ClientComponent104.c(objectArray);
        this.b = true;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean start(Vec3 vec3, GuiGraphicsExtractor guiGraphicsExtractor, double d) {
        block12: {
            boolean bl;
            BillboardImpl billboardImpl;
            CallSite callSite;
            long l;
            long l2;
            block10: {
                block11: {
                    l2 = c ^ 0x6DAD875B03B0L;
                    l = l2 ^ 0x5BEEB92A703DL;
                    callSite = ZkmStringPool.a("r", (long)516281263499272892L, (long)l2);
                    try {
                        billboardImpl = this;
                        if (callSite == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)481011004929623129L, (long)l2);
                        }
                        catch (RuntimeException runtimeException2) {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)481011004929623129L, (long)l2);
                        }
                    }
                    if (!billboardImpl.b) break block11;
                    throw new RuntimeException("Billboard rendering session already started");
                }
                billboardImpl = this;
            }
            billboardImpl.a.set(vec3.x, vec3.y, vec3.z);
            double d2 = ClientComponent104.d.distance((Vector3dc)this.a);
            double d3 = Math.max(0.5, 1.0 - d2 * 0.01) * d;
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = d3;
                objectArray[1] = this.a;
                objectArray[0] = l;
                bl = ClientComponent104.b(objectArray);
                if (callSite == null) return bl;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)481011004929623129L, (long)l2);
                }
                catch (RuntimeException runtimeException3) {
                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)481011004929623129L, (long)l2);
                }
            }
            if (bl) break block12;
            return false;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = guiGraphicsExtractor;
        objectArray[0] = this.a;
        ClientComponent104.c(objectArray);
        this.b = true;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void stop(GuiGraphicsExtractor guiGraphicsExtractor) {
        block5: {
            BillboardImpl billboardImpl;
            block6: {
                long l = c ^ 0x3566F3F60389L;
                CallSite callSite = ZkmStringPool.a("r", (long)509869765120844421L, (long)l);
                try {
                    billboardImpl = this;
                    if (callSite == null) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)474492312736449632L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)474492312736449632L, (long)l);
                    }
                }
                if (billboardImpl.b) break block6;
                throw new RuntimeException("Billboard rendering session not started");
            }
            ClientComponent104.f(new Object[]{guiGraphicsExtractor});
            billboardImpl = this;
        }
        billboardImpl.b = false;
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

