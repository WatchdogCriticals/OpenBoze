/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 *  org.joml.Vector3fc
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ModeComponent2;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.joml.Vector3fc;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent60
implements MinecraftAccessor,
ClientAccessor2 {
    private final AutoCrystal a;
    public final ToggleOption b;
    public final ClientColorBindingImpl c;
    public final ClientComponent71 d;
    private final ToggleOption e;
    private final ModeComponent2 f;
    private final ToggleOption g;
    private final SliderOption h;
    private final ToggleOption i;
    private final ToggleOption j;
    private final ToggleOption k;
    private final ValueSetting9 m;
    private final ValueSetting9 n;
    public final ValueSetting7 o;
    public AABB p;
    public double q;
    public AABB r;
    public AABB s;
    public final LongState16 t;
    public Vec3 u;
    private static final long v = 62834138347253L;
    private static final Map y = new HashMap(13);

    public ClientComponent60(AutoCrystal autoCrystal, long l) {
        long l2 = l = v ^ l;
        long l3 = l2 ^ 0x5FE830D73A0AL;
        long l4 = l2 ^ 0x2B6BF90E18B5L;
        long l5 = l2 ^ 0x2BE1ADE4EC0AL;
        this.b = new ToggleOption("Render", true, "Render placements");
        this.c = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.i, "Color for placements");
        this.d = new ClientComponent71();
        this.e = new ToggleOption("DamageRender", false, "Render damage");
        this.f = new ModeComponent2();
        this.g = new ToggleOption("Interpolate", true, "Interpolate renders");
        this.h = new SliderOption("Speed", 1.0, 0.01, 1.0, 0.01, "Interpolation speed", l5, this.g);
        this.i = new ToggleOption("Proportional", false, l4, "Interpolate proportional to distance", (OptionBase)this.g);
        this.j = new ToggleOption("Shrink", false, "Shrink render size");
        this.k = new ToggleOption("Fade", false, "Fade render opacity");
        this.m = new ValueSetting9("MinTicks", 10.0f, 0.0f, 20.0f, 0.5f, "Min ticks for shrinking/facing", () -> {
            boolean bl;
            long l = v ^ 0x33269EE1C761L;
            CallSite callSite = ZkmStringPool.a("r", (long)4013767122798211557L, (long)l);
            
            bl = this.j.a();
            if (callSite == false) return bl;
        
            {
                if (bl) return true;
                if (this.k.a() == false) return false;
            }
            return true;
        });
        this.n = new ValueSetting9("Duration", 10.0f, 1.0f, 20.0f, 0.5f, "Shrinking/fading duration in ticks", () -> {
            boolean bl;
            long l = v ^ 0x7E60BEDB9C17L;
            CallSite callSite = ZkmStringPool.a("r", (long)7841495905896564635L, (long)l);
            
            bl = this.j.a();
            if (callSite != false) return bl;
        
            {
                if (bl) return true;
                if (this.k.a() == false) return false;
            }
            return true;
        });
        this.o = new ValueSetting7("Render", "Render settings", new OptionBase[]{this.b, this.c, this.d.a, this.e, this.f.a, this.f.b, this.f.c, this.f.d, this.f.e, this.g, this.h, this.i, this.j, this.k, this.m, this.n}, l3);
        this.p = null;
        this.q = 0.0;
        this.r = null;
        this.s = null;
        this.t = new LongState16();
        this.u = null;
        this.a = autoCrystal;
        this.f.a.d(new Object[]{this.e::a});
    }

    public void a(Object[] objectArray) {
        this.r = null;
        this.p = null;
        this.s = null;
        this.u = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 var1_1) {
        block44: {
            block45: {
                v0 = var2_2 = ClientComponent60.v ^ 23904415846325L;
                var4_3 = v0 ^ 80664249214568L;
                var6_4 = v0 ^ 56386676764453L;
                var8_5 = v0 ^ 47060553806130L;
                var10_6 = ZkmStringPool.a("r", (long)-42813378123417295L, (long)var2_2);
                
                v1 = new Object[3];
                v1[2] = false;
                v1[1] = SequentialVanillaMode.Sequential;
                v1[0] = var4_3;
                if (var1_1.b(v1)) {
                    return;
                }
            
                
                v3 = this.b.a();
            
                
                if (v3) {
                }
                ** GOTO lbl100
            
                {
                    if (this.p == null) ** GOTO lbl100
                }
                v13 = new Object[2];
                v13[1] = 1000.0;
                v13[0] = var6_4;
                if (this.t.a(v13)) ** GOTO lbl100
                this.s = this.r;
                if (this.r != null && this.g.a().booleanValue()) ** GOTO lbl-1000
                
                this.r = this.p;
            
lbl-1000:
                // 1 sources

                {
                    if (this.r.getCenter().equals((Object)this.p.getCenter())) break block44;
                }
                v16 = new Object[3];
                v16[2] = var8_5;
                v16[1] = this.p.getCenter();
                v16[0] = this.r.getCenter();
                var11_7 = ClientComponent102.b(v16);
                var12_8 = Vec3.directionFromRotation((float)var11_7[1], (float)var11_7[0]).scale(this.h.a(new Object[0]).doubleValue());
                var13_9 = this.r.getCenter().distanceTo(this.p.getCenter());
                
                if (!this.i.a().booleanValue()) break block45;
            
                var12_8 = var12_8.scale(var13_9);
            }
            
            this.r = var12_8.length() >= var13_9 ? this.p : this.r.move(var12_8);
        
        }
        
        v20 = this.s;
    
        if (v20 != null) return;
        
        this.s = this.r;
        return;
lbl100:
        // 3 sources

        this.r = null;
        v22 = this;
    
        v22.s = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper var1_1) {
        block89: {
            block92: {
                block91: {
                    block90: {
                        block93: {
                            block88: {
                                v0 = var2_2 = ClientComponent60.v ^ 54630290217156L;
                                var4_3 = v0 ^ 6000202342735L;
                                var6_4 = v0 ^ 85320730398863L;
                                var8_5 = v0 ^ 110252657249992L;
                                var10_6 = v0 ^ 25678517598292L;
                                var12_7 = ZkmStringPool.a("r", (long)2882824061899260744L, (long)var2_2);
                                
                                v1 = AutoCrystal.z;
                            
                                {
                                    if (!v1) break block88;
                                    v9 = new Object[2];
                                    v9[1] = 500.0;
                                    v9[0] = var10_6;
                                    if (this.t.a(v9) || this.u == null || ClientComponent60.l.options.getCameraType().isFirstPerson()) break block88;
                                }
                                var13_8 = ClientComponent60.l.player.getEyePosition();
                                var14_9 = this.u.subtract(var13_8).normalize();
                                
                                v10 = var14_9;
                                v11 = this.a;
                            
                                {
                                    var15_12 = v10.scale(ZkmStringPool.a("\u00fd", (Object)v11.C, (Object)new Object[0], (long)3046731681549316841L, (long)var2_2) == NCPGrimMode4.Grim ? 3.0 : (double)this.a.F.b.a(new Object[0]).floatValue());
                                }
                                var16_14 = var14_9.scale((double)this.a.G.b.a(new Object[0]).floatValue());
                                v14 = new Object[8];
                                v14[7] = var4_3;
                                v14[6] = ISO88591CryptoHelper3.h;
                                v14[5] = var13_8.z + var16_14.z;
                                v14[4] = var13_8.y + var16_14.y;
                                v14[3] = var13_8.x + var16_14.x;
                                v14[2] = var13_8.z;
                                v14[1] = var13_8.y;
                                v14[0] = var13_8.x;
                                var1_1.d.n(v14);
                                v15 = new Object[8];
                                v15[7] = var4_3;
                                v15[6] = ISO88591CryptoHelper3.f;
                                v15[5] = var13_8.z + var15_12.z;
                                v15[4] = var13_8.y + var15_12.y;
                                v15[3] = var13_8.x + var15_12.x;
                                v15[2] = var13_8.z;
                                v15[1] = var13_8.y;
                                v15[0] = var13_8.x;
                                var1_1.d.n(v15);
                            }
                            
                            v16 = this.b.a();
                        
                            if (!v16) break block89;
                            
                            v18 = this.r;
                        
                            {
                                if (v18 == null) break block89;
                                if (this.s == null) break block89;
                            }
                            
                            v22 = this.t;
                            v23 = this;
                        
                            {
                                if (v23.j.a().booleanValue()) ** GOTO lbl-1000
                                v28 = this;
                            }
                            if (v28.k.a().booleanValue()) lbl-1000:
                            // 2 sources

                            {
                                v29 = (this.m.a(new Object[0]).floatValue() + this.n.a(new Object[0]).floatValue()) * 50.0f;
                            } else {
                                v29 = 1000.0;
                            }
                            
                            v30 = new Object[2];
                            v30[1] = v29;
                            v30[0] = var10_6;
                            if (v22.a(v30)) break block89;
                        
                            if (this.a.ah.k != null || this.j.a().booleanValue() || this.k.a().booleanValue()) break block93;
                            v39 = new Object[1];
                            v39[0] = var8_5;
                            if (!ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)3069159344923502180L, (long)var2_2).a(v39)) break block89;
                        }
                        
                        v40 = this.g.a();
                    
                        if (!v40) ** GOTO lbl178
                        v42 = new Object[3];
                        v42[2] = (double)var1_1.e;
                        v42[1] = this.r;
                        v42[0] = this.s;
                        var13_8 = EntityHelper11.a(v42);
                        
                        break block90;
lbl178:
                        // 1 sources

                        v43 = this;
                    
                        var13_8 = v43.p;
                    }
                    
                    v45 = this;
                
                    {
                        if (!v45.j.a().booleanValue()) break block91;
                    }
                    var14_10 = this.t.b(new Object[0]);
                    
                    if (!((float)var14_10 >= this.m.a(new Object[0]).floatValue() * 50.0f)) break block91;
                
                    var16_15 = ((float)var14_10 - this.m.a(new Object[0]).floatValue() * 50.0f) / (this.n.a(new Object[0]).floatValue() * 50.0f);
                    var13_8 = var13_8.inflate(var16_15 * -0.5);
                }
                var14_11 = 1.0f;
                
                v49 = this;
            
                {
                    if (!v49.k.a().booleanValue()) break block92;
                }
                v52 = this;
                var15_13 = v52.t.b(new Object[0]);
                if ((float)var15_13 >= this.m.a(new Object[0]).floatValue() * 50.0f) {
                    var14_11 = 1.0f - ((float)var15_13 - this.m.a(new Object[0]).floatValue() * 50.0f) / (this.n.a(new Object[0]).floatValue() * 50.0f);
                }
            }
            v53 = new Object[10];
            v53[9] = Float.valueOf(var14_11);
            v53[8] = 0;
            v53[7] = Float.valueOf(0.0f);
            v53[6] = LinesTrianglesMode2.Full;
            v53[5] = Float.valueOf(this.c.a((Object[])new Object[0]).d);
            v53[4] = var6_4;
            v53[3] = Float.valueOf(this.c.a((Object[])new Object[0]).c);
            v53[2] = this.c.a((Object[])new Object[0]).b;
            v53[1] = var13_8;
            v53[0] = var1_1;
            this.d.n(v53);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(GuiHelper var1_1) {
        block61: {
            block60: {
                v0 = var2_2 = ClientComponent60.v ^ 123197136775012L;
                var4_3 = v0 ^ 5990672325603L;
                var6_4 = v0 ^ 41668579520872L;
                var8_5 = v0 ^ 27023504273906L;
                var10_6 = v0 ^ 95628326766580L;
                var12_7 = ZkmStringPool.a("r", (long)-2902991329905241632L, (long)var2_2);
                
                v1 = this.b.a();
            
                {
                    if (v1 == false) return;
                    if (this.e.a() == false) return;
                }
                
                v5 = this.r;
            
                {
                    if (v5 == null) return;
                    if (this.s == null) return;
                }
                
                v9 = this.t;
                v10 = this;
            
                {
                    if (v10.j.a().booleanValue()) ** GOTO lbl-1000
                    v15 = this;
                }
                if (v15.k.a().booleanValue()) lbl-1000:
                // 2 sources

                {
                    v16 = (this.m.a(new Object[0]).floatValue() + this.n.a(new Object[0]).floatValue()) * 50.0f;
                } else {
                    v16 = 1000.0;
                }
                
                v17 = new Object[2];
                v17[1] = v16;
                v17[0] = var10_6;
                if (v9.a(v17) != false) return;
            
                {
                    if (this.a.ah.k != null) break block60;
                }
                if (!this.j.a().booleanValue()) {
                    if (!this.k.a().booleanValue()) {
                        v26 = new Object[1];
                        v26[0] = var6_4;
                        if (ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-3082826600658134588L, (long)var2_2).a(v26) == false) return;
                    }
                }
            }
            
            v27 = this.g.a();
        
            if (!v27) ** GOTO lbl109
            v29 = new Object[3];
            v29[2] = (double)var1_1.e;
            v29[1] = this.r;
            v29[0] = this.s;
            var13_8 = EntityHelper11.a(v29);
            
            break block61;
lbl109:
            // 1 sources

            v30 = this;
        
            var13_8 = v30.p;
        }
        var14_9 = new Vector3d((Vector3fc)var13_8.getCenter().toVector3f());
        v32 = new Object[3];
        v32[2] = var4_3;
        v32[1] = this.f;
        v32[0] = var14_9;
        var15_10 = ClientComponent104.a(v32);
        
        if (var15_10 == false) return;
        v33 = new Object[3];
        v33[2] = var8_5;
        v33[1] = this.q;
        v33[0] = var14_9;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)-2978599530212936347L, (long)var2_2);
        return;
    
    }

    private void b(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        double d = (Double)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = l = v ^ l;
        long l3 = l2 ^ 0x622BAF409FB7L;
        long l4 = l2 ^ 0x348876D4318FL;
        long l5 = l2 ^ 0x3930A2F8673L;
        long l6 = l2 ^ 0x3258BD6F1030L;
        long l7 = l2 ^ 0x7D567CFDE5A1L;
        long l8 = l2 ^ 0xB981298C65BL;
        ClientComponent104.b(new Object[]{vector3d});
        String string = String.format("%.1f", d);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l6;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l8;
        objectArray3[0] = 1.5;
        ClientAccessor23.a(objectArray2).k(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = string;
        objectArray5[0] = l4;
        double d2 = ClientAccessor23.a(objectArray4).f(objectArray5) / 2.0;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l6;
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l3;
        Object[] objectArray9 = new Object[5];
        objectArray9[4] = l7;
        objectArray9[3] = ISO88591CryptoHelper3.a;
        objectArray9[2] = -(ClientAccessor23.a(objectArray7).h(objectArray8) / 2.0);
        objectArray9[1] = -d2;
        objectArray9[0] = string;
        ClientAccessor23.a(objectArray6).j(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l6;
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l5;
        ClientAccessor23.a(objectArray10).n(objectArray11);
        ClientComponent104.e(new Object[0]);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.o.a(new Object[0]);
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

