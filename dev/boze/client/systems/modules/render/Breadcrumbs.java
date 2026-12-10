/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LengthFadeMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.LongState16;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

public class Breadcrumbs
extends Module {
    public static final Breadcrumbs x;
    public ConcurrentHashMap y;
    public CopyOnWriteArrayList z;
    public final ToggleOption A;
    private final ValueSetting2 B;
    private final ModeOption C;
    private final ValueSetting2 D;
    private final ValueSetting9 E;
    private final ClientColorBindingImpl F;
    private final ToggleOption G;
    private final ToggleOption H;
    private int I;
    private final LongState16 J;
    private static final long K;
    private static final Map N;

    public Breadcrumbs() {
        long l;
        long l2 = l = K ^ 0x69255BEA29EAL;
        long l3 = l2 ^ 0x1127FC72EBC2L;
        long l4 = l2 ^ 0x27D6CA8E4071L;
        long l5 = l2 ^ 0x4CF2AEF95C21L;
        super("Breadcrumbs", "Draws a line where you've walked", HudGraphMode.Render, l5);
        this.y = new ConcurrentHashMap();
        this.z = new CopyOnWriteArrayList();
        this.A = new ToggleOption("OnlyRender", false, "Keep rendering but stop adding breadcrumbs");
        this.B = new ValueSetting2("Delay", 0, 0, 20, 1, "Delay for adding breadcrumb vertices");
        this.C = new ModeOption("Limit", LengthFadeMode.Length, "Limit for breadcrumbs");
        this.D = new ValueSetting2("MaxVertices", 20000, 1000, 100000, 1000, "Maximum amount of breadcrumb vertices", () -> {
            boolean bl;
            long l = K ^ 0x390F94735AC4L;
            
            bl = this.C.a() == LengthFadeMode.Length;
        
            return bl;
        }, this.C, l3);
        this.E = new ValueSetting9("FadeTime", 1.0f, 0.1f, 10.0f, 0.1f, "Fade time for breadcrumb vertices", () -> {
            boolean bl;
            long l = K ^ 0x6E0384D431F2L;
            
            bl = this.C.a() == LengthFadeMode.Fade;
        
            return bl;
        }, l4, this.C);
        this.F = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.j, "Color for breadcrumbs line");
        this.G = new ToggleOption("MapColors", false, "Map changing colors to line progress not time", () -> this.F.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2);
        this.H = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.I = 0;
        this.J = new LongState16();
        this.F.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        block55: {
            block54: {
                block53: {
                    block52: {
                        v0 = var2_2 = Breadcrumbs.K ^ 21502826141448L;
                        var4_3 = v0 ^ 103692060046698L;
                        var6_4 = v0 ^ 110408327292177L;
                        var8_5 = ZkmStringPool.a("r", (long)-1795019432268088502L, (long)var2_2);
                        
                        if (this.A.a().booleanValue()) {
                            return;
                        }
                    
                        
                        
                        if (this.z.isEmpty()) break block52;
                    
                    
                        {
                            if (var1_1.a.position().equals(this.z.get(this.z.size() - 1)) != false) return;
                        }
                    }
                    if (this.I <= this.B.a(new Object[0])) break block55;
                    var9_6 = var1_1.a.position();
                    
                    v7 = new Object[1];
                    v7[0] = var6_4;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-1987367366485534163L, (long)var2_2) == false) break block53;
                
                    var9_6 = var9_6.multiply(8.0, 1.0, 8.0);
                }
                
                
                if (this.z.isEmpty()) break block54;
            
            
                {
                    cfr_temp_0 = var9_6.distanceTo((Vec3)this.z.get(this.z.size() - 1)) - 64.0;
                    if ((cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1)) <= 0) break block54;
                }
                v14 = new Object[2];
                v14[1] = 1500.0;
                v14[0] = var4_3;
                if (!this.J.a(v14)) {
                    return;
                }
            }
            this.z.add(var9_6);
            
            this.J.a(new Object[0]);
            v15 = this.C.a();
            v16 = LengthFadeMode.Length;
        
            {
                if (v15 != v16) ** GOTO lbl-1000
                ** if (this.z.size() < this.D.a((Object[])new Object[0]).intValue()) goto lbl100
            }
lbl-1000:
            // 1 sources

            {
                this.z.remove(0);
                this.z.remove(1);
            }
lbl100:
            // 2 sources

            break block55;
lbl-1000:
            // 1 sources

            {
                v23 = this.C.a();
            }
            
            if (v23 == LengthFadeMode.Fade) {
                this.y.put(var9_6, System.currentTimeMillis());
            }
        
        }
        ++this.I;
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.z.clear();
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
        block53: {
            v0 = var2_2 = Breadcrumbs.K ^ 45379485748070L;
            var4_3 = v0 ^ 71025131449130L;
            var6_4 = v0 ^ 27186240638305L;
            var8_5 = v0 ^ 130473339760671L;
            var10_6 = v0 ^ 14744872592699L;
            var12_7 = v0 ^ 52420879624170L;
            var14_8 = v0 ^ 106623091096110L;
            var16_9 = v0 ^ 125066639212874L;
            var18_10 = v0 ^ 18539737295043L;
            var20_11 = v0 ^ 49023934636643L;
            var22_12 = v0 ^ 104046812756351L;
            var24_13 = ZkmStringPool.a("r", (long)8781235557475054150L, (long)var2_2);
            
            if (this.z.isEmpty()) {
                return;
            }
        
            var25_14 = var1_1.d;
            var26_15 = null;
            
            v2 = this.H.a();
        
            {
                if (!v2) break block53;
            }
            v5 = new Object[2];
            v5[1] = var16_9;
            v5[0] = (int)Shader.x.I.a(new Object[0]);
            ClientComponent71.e(v5);
            v6 = new Object[1];
            v6[0] = var14_8;
            var26_15 = ClientComponent71.a(v6);
        }
        var27_16 = 0;
        while (true) {
            block56: {
                block57: {
                    block54: {
                        if (var27_16 >= this.z.size() - 1) {
                            v7 = new Object[2];
                            v7[1] = var12_7;
                            v7[0] = var1_1.b;
                            var25_14.c(v7);
                            return;
                        }
                        var28_17 = (Vec3)this.z.get(var27_16);
                        var29_18 = (Vec3)this.z.get(var27_16 + 1);
                        
                        
                        v8 = this;
                    
                    
                        {
                            if (v8.C.a() != LengthFadeMode.Fade) break block54;
                            v14 = this.y.containsKey(var28_17);
                        }
                        if (v14) {
                            block55: {
                                
                                if (this.y.containsKey(var29_18)) break block55;
                                break block56;
                            
                            }
                            var30_19 = System.currentTimeMillis() - (Long)this.y.get(var28_17);
                            
                            cfr_temp_0 = var30_19 - this.E.a(new Object[0]).floatValue() * 1000.0f;
                            v16 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        
                            {
                                if (v16 < 0) break block54;
                            }
                            this.z.remove(var28_17);
                            this.y.remove(var28_17);
                        }
                        break block56;
                    }
                    
                    v20 = new Object[1];
                    v20[0] = var22_12;
                    v21 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)8648399077766956611L, (long)var2_2);
                
                    if (v21 != false) {
                        var28_17 = var28_17.multiply(0.125, 1.0, 0.125);
                        var29_18 = var29_18.multiply(0.125, 1.0, 0.125);
                    }
                    var30_20 = this.F.a(new Object[0]);
                    
                    if (this.G.a().booleanValue()) {
                    }
                    ** GOTO lbl209
                
                    var32_22 = var30_20.b;
                    
                    if (var32_22 instanceof ISO88591CryptoHelper2) {
                    }
                    ** GOTO lbl209
                
                    var31_21 = (ISO88591CryptoHelper2)var32_22;
                    var32_23 = (float)var27_16 * (var31_21.g * 2.5f) / (float)(this.z.size() - 1) % 1.0f;
                    var33_24 = (float)(var27_16 + 1) * (var31_21.g * 2.5f) / (float)(this.z.size() - 1) % 1.0f;
                    v25 = new Object[2];
                    v25[1] = var20_11;
                    v25[0] = Float.valueOf(var32_23);
                    var34_25 = var31_21.b(v25);
                    v26 = new Object[2];
                    v26[1] = var20_11;
                    v26[0] = Float.valueOf(var33_24);
                    var35_26 = var31_21.b(v26);
                    
                    v27 = new Object[1];
                    v27[0] = var6_4;
                    var25_14.a(v27);
                    v28 = new Object[1];
                    v28[0] = var10_6;
                    var25_14.b.h(v28);
                    v29 = new Object[12];
                    v29[11] = Float.valueOf(var30_20.c);
                    v29[10] = Float.valueOf(var30_20.c);
                    v29[9] = var35_26;
                    v29[8] = var34_25;
                    v29[7] = var29_18.z;
                    v29[6] = var29_18.y;
                    v29[5] = var29_18.x;
                    v29[4] = var18_10;
                    v29[3] = var28_17.z;
                    v29[2] = var28_17.y;
                    v29[1] = var28_17.x;
                    v29[0] = var25_14.b;
                    var25_14.w(v29);
                    v30 = var26_15;
                
                    {
                        if (v30 == null) break block57;
                    }
                    v33 = new Object[1];
                    v33[0] = var6_4;
                    var26_15.a(v33);
                    v34 = new Object[1];
                    v34[0] = var10_6;
                    var26_15.b.h(v34);
                    v35 = new Object[12];
                    v35[11] = Float.valueOf(var30_20.c);
                    v35[10] = Float.valueOf(var30_20.c);
                    v35[9] = var35_26;
                    v35[8] = var34_25;
                    v35[7] = var29_18.z;
                    v35[6] = var29_18.y;
                    v35[5] = var29_18.x;
                    v35[4] = var18_10;
                    v35[3] = var28_17.z;
                    v35[2] = var28_17.y;
                    v35[1] = var28_17.x;
                    v35[0] = var26_15.b;
                    var26_15.w(v35);
                }
                
                break block56;
lbl209:
                // 2 sources

                v36 = new Object[8];
                v36[7] = var8_5;
                v36[6] = var30_20;
                v36[5] = var29_18.z;
                v36[4] = var29_18.y;
                v36[3] = var29_18.x;
                v36[2] = var28_17.z;
                v36[1] = var28_17.y;
                v36[0] = var28_17.x;
                var25_14.n(v36);
            
                
                
                if (var26_15 == null) break block56;
            
                v39 = new Object[10];
                v39[9] = Float.valueOf(var30_20.c);
                v39[8] = Float.valueOf(var30_20.c);
                v39[7] = var30_20.b;
                v39[6] = var29_18.z;
                v39[5] = var4_3;
                v39[4] = var29_18.y;
                v39[3] = var29_18.x;
                v39[2] = var28_17.z;
                v39[1] = var28_17.y;
                v39[0] = var28_17.x;
                var26_15.p(v39);
            
            }
            ++var27_16;
        }
    }

    private boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Breadcrumbs.l.level.dimension().identifier().getPath().equals("<UNRESOLVED_ZKM_STRING:dev/boze/client/nC.a>");
    }

    static {
        K = 90231485805575L;
        N = new HashMap(13);
        x = new Breadcrumbs();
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

