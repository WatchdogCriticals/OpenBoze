/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package dev.boze.client.systems.modules.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.mixininterfaces.ISimpleOption;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Zoom;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class ViewTweaks
extends Module {
    public static final ViewTweaks x;
    public final ValueSetting2 y;
    public final ValueSetting9 z;
    public final ValueSetting9 A;
    public final ValueSetting9 B;
    private final Matrix4f C;
    private final Matrix4f D;
    private final Matrix4f E;
    private static final long F;
    private static final Map I;

    public ViewTweaks() {
        long l = F ^ 0x7B8B3FD820B7L;
        long l2 = l ^ 0x64D896715694L;
        super("ViewTweaks", "Tweaks for camera and view settings", HudGraphMode.Render, l2);
        this.y = new ValueSetting2("FOV", 120, 1, 179, 1, "In-game FOV");
        this.z = new ValueSetting9("Ratio", 1.5f, 0.1f, 3.0f, 0.1f, "Aspect ratio");
        this.A = new ValueSetting9("ViewDistMod", 1.0f, 0.1f, 2.0f, 0.1f, "View distance modifier");
        this.B = new ValueSetting9("FovMod", 1.0f, 0.1f, 2.0f, 0.1f, "FOV modifier");
        this.C = new Matrix4f();
        this.D = new Matrix4f();
        this.E = new Matrix4f();
        this.y.f(new Object[]{n -> {
            long l = F ^ 0x61256905A0BAL;
            
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1282097168038705239L, (long)l) != false) {
                ((ISimpleOption)ViewTweaks.l.options.fov()).boze$setOptionValue(n);
            }
        
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        Object object;
        long l;
        block7: {
            l = F ^ 0x382B81794F55L;
            CallSite callSite = ZkmStringPool.a("r", (long)-142394604619565667L, (long)l);
            
            object = Objects.equals(ViewTweaks.l.options.fov().get(), this.y.a(new Object[0]));
            if (callSite == false) break block7;
        
            {
                if (object) return;
            }
            object = ZkmStringPool.a("\u00fd", (Object)Zoom.x, (Object)new Object[0], (long)-133500940035041352L, (long)l);
        }
        
        if (object) return;
        ((ISimpleOption)ViewTweaks.l.options.fov()).boze$setOptionValue(this.y.a(new Object[0]));
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Matrix4f a(Object[] objectArray) {
        float f;
        Matrix4f matrix4f;
        Matrix4f matrix4f2;
        block5: {
            ViewTweaks viewTweaks;
            matrix4f2 = (Matrix4f)objectArray[0];
            matrix4f = (Matrix4f)objectArray[1];
            f = ((Float)objectArray[2]).floatValue();
            long l = (Long)objectArray[3];
            l = F ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-2484261917743720931L, (long)l);
            
            viewTweaks = this;
            if (callSite == false) return viewTweaks.C.set((Matrix4fc)matrix4f2);
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)viewTweaks, (Object)new Object[0], (long)-2475421013606992840L, (long)l) != false) break block5;
            }
            viewTweaks = this;
            return viewTweaks.C.set((Matrix4fc)matrix4f2);
        }
        float f2 = (float)(2.0 * Math.atan(1.0 / (double)matrix4f.m11()));
        float f3 = (float)l.getWindow().getWidth() / (float)l.getWindow().getHeight() * this.z.a(new Object[0]).floatValue();
        this.C.setPerspective(f2 * this.B.a(new Object[0]).floatValue(), f3, f * this.A.a(new Object[0]).floatValue(), 0.05f, RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
        matrix4f.invert(this.D).mul((Matrix4fc)matrix4f2);
        return this.C.mul((Matrix4fc)this.D);
    }

    public Matrix4f b(Object[] objectArray) {
        return this.C;
    }

    public Matrix4f c(Object[] objectArray) {
        Matrix4f matrix4f = (Matrix4f)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        l = F ^ l;
        
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)116697153025878019L, (long)l) == false) {
            return matrix4f;
        }
    
        float f2 = (float)(2.0 * Math.atan(1.0 / (double)matrix4f.m11()));
        float f3 = matrix4f.m11() / matrix4f.m00();
        return this.E.setPerspective(f2 * Math.max(1.0f, this.B.a(new Object[0]).floatValue()), f3 * Math.max(1.0f, this.z.a(new Object[0]).floatValue()), 0.05f, f * Math.max(1.0f, this.A.a(new Object[0]).floatValue()), RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
    }

    static {
        F = 114989076756463L;
        I = new HashMap(13);
        x = new ViewTweaks();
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

