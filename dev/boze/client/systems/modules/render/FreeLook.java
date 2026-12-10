/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.CameraType
 *  net.minecraft.client.Options
 *  net.minecraft.util.Mth
 */
package dev.boze.client.systems.modules.render;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.FloatState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FreeLook
extends Module {
    public static final FreeLook x;
    private final ToggleOption y;
    private float z;
    private float A;
    private float B;
    private float C;
    private CameraType D;
    private long E;
    private static final long F;
    private static final Map I;

    public FreeLook() {
        long l = F ^ 0x37CECE8CA8B6L;
        long l2 = l ^ 0x2A10A703AFF9L;
        super("FreeLook", "Look around in third person, without rotating player", HudGraphMode.Render, l2);
        this.y = new ToggleOption("Ghost", false, "Ghost mode\nWon't let you rotate your player with arrow keys\n", () -> {
            Object object;
            block2: {
                block3: {
                    long l = F ^ 0x468892349E8FL;
                    long l2 = l ^ 0x7641B66DBE0DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)6635388132294656073L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)6785572687179828010L, (long)l);
                    if (callSite != false) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.D = null;
        this.E = 0L;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void k(Object[] objectArray) {
        long l;
        long l2;
        block5: {
            long l3 = (Long)objectArray[0];
            long l4 = l3;
            long l5 = l4 ^ 0x6DC56EF633CEL;
            l2 = l4 ^ 0x12BF3D253F31L;
            l = l4 ^ 0xB51891262BFL;
            CallSite callSite = ZkmStringPool.a("r", (long)-474428359885655311L, (long)l3);
            
            if (callSite == false) return;
        
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l5;
            if (ClientComponent80.a(objectArray2)) break block5;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        this.B = this.z = GhostRotations.x.d(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l2;
        this.C = this.A = GhostRotations.x.c(objectArray4);
        this.D = FreeLook.l.options.getCameraType();
        FreeLook.l.options.setCameraType(CameraType.THIRD_PERSON_BACK);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        CameraType cameraType;
        net.minecraft.client.Options options;
        block5: {
            long l = F ^ 0x1E981E44C703L;
            CallSite callSite = ZkmStringPool.a("r", (long)403628833874663877L, (long)l);
            
            options = FreeLook.l.options;
            cameraType = this.D;
            if (callSite != false) break block5;
        
            {
                cameraType = cameraType != null ? this.D : CameraType.FIRST_PERSON;
            }
        }
        options.setCameraType(cameraType);
        this.D = null;
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d2 = (Double)objectArray[1];
        this.z = this.B;
        this.A = this.C;
        this.B = (float)((double)this.B + d);
        this.C = (float)((double)this.C + d2);
        this.C = Mth.clamp((float)this.C, (float)-90.0f, (float)90.0f);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float a(Object[] objectArray) {
        float f;
        float f2;
        float f3;
        block5: {
            f3 = ((Float)objectArray[0]).floatValue();
            long l = (Long)objectArray[1];
            l = F ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4106921069914973346L, (long)l);
            
            f2 = f3;
            f = 1.0f;
            if (callSite != false) return Mth.lerp((float)f2, (float)f, (float)this.C);
        
            if (f2 != f) break block5;
            return this.C;
        }
        f2 = f3;
        f = this.A;
        return Mth.lerp((float)f2, (float)f, (float)this.C);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public float b(Object[] objectArray) {
        float f;
        float f2;
        float f3;
        block5: {
            long l = (Long)objectArray[0];
            f3 = ((Float)objectArray[1]).floatValue();
            l = F ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6307255313088142365L, (long)l);
            
            f2 = f3;
            f = 1.0f;
            if (callSite == false) return Mth.lerp((float)f2, (float)f, (float)this.B);
        
            if (f2 != f) break block5;
            return this.B;
        }
        f2 = f3;
        f = this.z;
        return Mth.lerp((float)f2, (float)f, (float)this.B);
    }

    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        this.z = this.B;
        this.A = this.C;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(FloatState floatState) {
        boolean bl;
        float f;
        float f2;
        float f3;
        block31: {
            long l;
            block32: {
                CallSite callSite;
                block29: {
                    block30: {
                        block27: {
                            block28: {
                                block26: {
                                    net.minecraft.client.Options options;
                                    block25: {
                                        Object object;
                                        block24: {
                                            long l2;
                                            block23: {
                                                long l3 = l = F ^ 0x4303FBAD4BE5L;
                                                long l4 = l3 ^ 0x7557C017417EL;
                                                l2 = l3 ^ 0x73CADFF46B67L;
                                                callSite = ZkmStringPool.a("r", (long)-8369265386221895615L, (long)l);
                                                
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l4;
                                                object = ClientComponent80.a(objectArray);
                                                if (callSite == false) break block23;
                                                if (!object) {
                                                    return;
                                                }
                                            
                                                object = this.y.a();
                                            }
                                            
                                            if (callSite == false) break block24;
                                        
                                            {
                                                if (object) return;
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l2;
                                            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)-8412381179890917824L, (long)l);
                                        }
                                        if (object) {
                                            return;
                                        }
                                        
                                        options = FreeLook.l.options;
                                        if (callSite == false) break block25;
                                    
                                        {
                                            if (options.getCameraType() == CameraType.THIRD_PERSON_BACK) break block26;
                                        }
                                        options = FreeLook.l.options;
                                    }
                                    options.setCameraType(CameraType.THIRD_PERSON_BACK);
                                }
                                f3 = (float)(System.currentTimeMillis() - this.E) / 5.0f;
                                this.E = System.currentTimeMillis();
                                f2 = 0.0f;
                                f = 0.0f;
                                
                                bl = InputConstants.isKeyDown((Window)FreeLook.l.getWindow(), (int)263);
                                if (callSite == false) break block27;
                                if (!bl) break block28;
                            
                                f2 -= f3;
                            }
                            bl = InputConstants.isKeyDown((Window)FreeLook.l.getWindow(), (int)262);
                        }
                        
                        if (callSite == false) break block29;
                        if (!bl) break block30;
                    
                        f2 += f3;
                    }
                    bl = InputConstants.isKeyDown((Window)FreeLook.l.getWindow(), (int)265);
                }
                
                if (callSite == false) break block31;
                if (!bl) break block32;
            
                f -= f3;
            }
            
            bl = InputConstants.isKeyDown((Window)FreeLook.l.getWindow(), (int)264);
        
        }
        if (bl) {
            f += f3;
        }
        FreeLook.l.player.setYRot(FreeLook.l.player.getYRot() + f2);
        FreeLook.l.player.setXRot(Mth.clamp((float)(FreeLook.l.player.getXRot() + f), (float)-90.0f, (float)90.0f));
    }

    static {
        F = 116656600041091L;
        I = new HashMap(13);
        x = new FreeLook();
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

