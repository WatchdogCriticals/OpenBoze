/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventShader;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.AddonComponent1;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.TextComponent2;
import dev.boze.client.gui.components.TextComponent3;
import dev.boze.client.gui.components.TextComponent4;
import dev.boze.client.gui.components.TextComponent7;
import dev.boze.client.renderer.EspPipelineHelper;
import dev.boze.client.renderer.GuiNametagRenderPass;
import dev.boze.client.renderer.GuiRenderPass;
import dev.boze.client.renderer.GuiUniformRenderPass;
import dev.boze.client.renderer.NotificationRenderPass;
import dev.boze.client.renderer.RenderRenderPass;
import dev.boze.client.renderer.RenderRenderPass2;
import dev.boze.client.renderer.WorldESPsRenderPass;
import dev.boze.client.systems.modules.render.Chams;
import dev.boze.client.systems.modules.render.ESP;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder4;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;

public class ModuleHelper4 {
    public static WorldESPsRenderPass a;
    public static WorldESPsRenderPass b;
    public static WorldESPsRenderPass c;
    public static WorldESPsRenderPass d;
    public static GuiRenderPass e;
    public static GuiRenderPass f;
    public static GuiUniformRenderPass g;
    public static GuiUniformRenderPass h;
    public static GuiNametagRenderPass i;
    public static GuiNametagRenderPass j;
    public static NotificationRenderPass k;
    public static NotificationRenderPass l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    private static final long r;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l2 = l = r ^ l;
            long l3 = l2 ^ 0x4E94E77533FDL;
            long l4 = l2 ^ 0x72B3CA90FA3FL;
            long l5 = l2 ^ 0x5EE5C95B02CBL;
            long l6 = l2 ^ 0x71E3ABCEEBE9L;
            long l7 = l2 ^ 0x6002D1CE2477L;
            long l8 = l2 ^ 0x5F350E969DC0L;
            long l9 = l2 ^ 0x424A42D36BA9L;
            a = new WorldESPsRenderPass(l5, EspPipelineHelper.r);
            b = new WorldESPsRenderPass(l5, EspPipelineHelper.s);
            c = new RenderRenderPass(EspPipelineHelper.r, l6);
            CallSite callSite = ZkmStringPool.a("r", (long)4160783024710945569L, (long)l);
            
            d = new RenderRenderPass2(l8, EspPipelineHelper.s);
            e = new GuiRenderPass(EspPipelineHelper.x, l9, EspPipelineHelper.z);
            f = new GuiRenderPass(EspPipelineHelper.y, l9, EspPipelineHelper.A);
            g = new GuiUniformRenderPass(EspPipelineHelper.x, EspPipelineHelper.z, l3);
            h = new GuiUniformRenderPass(EspPipelineHelper.y, EspPipelineHelper.A, l3);
            i = new GuiNametagRenderPass(EspPipelineHelper.x, EspPipelineHelper.z, l4);
            j = new GuiNametagRenderPass(EspPipelineHelper.y, EspPipelineHelper.A, l4);
            k = new NotificationRenderPass(EspPipelineHelper.x, l7, EspPipelineHelper.z);
            ModuleHelper4.l = new NotificationRenderPass(EspPipelineHelper.y, l7, EspPipelineHelper.A);
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)4299072267315699745L, (long)l) == false ? (byte)1 : 0) != 0, (long)4284861453473430007L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] var0) {
        block48: {
            block47: {
                block46: {
                    block45: {
                        var1_1 = (Long)var0[0];
                        v0 = var1_1 = ModuleHelper4.r ^ var1_1;
                        var3_2 = v0 ^ 129873128236756L;
                        var5_3 = v0 ^ 22118127119116L;
                        var7_4 = v0 ^ 29124076417014L;
                        var9_5 = v0 ^ 133111245768399L;
                        var11_6 = v0 ^ 46950630629834L;
                        v1 = ZkmStringPool.a("r", (long)844717117903419686L, (long)var1_1);
                        Bootstrap.d.post(SingletonHolder4.a(new Object[0]));
                        var13_7 = v1;
                        ModuleHelper4.n = false;
                        ModuleHelper4.o = false;
                        var14_8 = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)new Object[0], (long)628330765608164830L, (long)var1_1), (Object)new Object[0], (long)602358311597981640L, (long)var1_1).iterator();
                        while (var14_8.hasNext()) {
                            var15_9 = (ClientAccessor9)var14_8.next();
                            v2 = new Object[1];
                            v2[0] = var3_2;
                            ModuleHelper4.n |= var15_9.a(v2);
                            v3 = new Object[1];
                            v3[0] = var9_5;
                            ModuleHelper4.o |= var15_9.b(v3);
                        }
                        var14_8 = EventShader.get();
                        BozeInstance.INSTANCE.post(var14_8);
                        for (ClientColor var16_10 : var14_8.getColors()) {
                            block44: {
                                
                                v4 = var16_10;
                            
                                {
                                    v7 = v4 instanceof StringState;
                                }
                                if (!v7) continue;
                                var17_11 = (StringState)var16_10;
                                
                                v8 = var17_11.a(new Object[0]) instanceof LYr4ZbCryptoHelper;
                            
                                {
                                    if (!v8) break block44;
                                }
                                ModuleHelper4.o = true;
                                continue;
                            }
                            ModuleHelper4.n = true;
                        }
                        
                        
                        if (!ModuleHelper4.n) break block45;
                    
                    
                        {
                            ** if (ModuleHelper4.a == null) goto lbl76
                        }
lbl-1000:
                        // 1 sources

                        {
                            v15 = new Object[1];
                            v15[0] = var11_6;
                            ModuleHelper4.a.b(v15);
                        }
                    }
                    
                    
                    if (!ModuleHelper4.o) break block46;
                
                
                    {
                        ** if (ModuleHelper4.b == null) goto lbl94
                    }
lbl-1000:
                    // 1 sources

                    {
                        v19 = new Object[1];
                        v19[0] = var11_6;
                        ModuleHelper4.b.b(v19);
                    }
                }
                v20 = new Object[1];
                v20[0] = var5_3;
                ModuleHelper4.p = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)v20, (long)639418160850622188L, (long)var1_1);
                v21 = new Object[1];
                v21[0] = var7_4;
                ModuleHelper4.q = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)v21, (long)760073220979957086L, (long)var1_1);
                
                
                if (!ModuleHelper4.p) break block47;
            
            
                {
                    ** if (ModuleHelper4.c == null) goto lbl120
                }
lbl-1000:
                // 1 sources

                {
                    v25 = new Object[1];
                    v25[0] = var11_6;
                    ModuleHelper4.c.b(v25);
                }
            }
            
            if (!ModuleHelper4.q) break block48;
        
            {
                ** if (ModuleHelper4.d == null) goto lbl135
            }
lbl-1000:
            // 1 sources

            {
                v28 = new Object[1];
                v28[0] = var11_6;
                ModuleHelper4.d.b(v28);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Object[] var0) {
        block19: {
            block20: {
                block17: {
                    block18: {
                        var1_1 = (Long)var0[0];
                        var3_2 = (var1_1 = ModuleHelper4.r ^ var1_1) ^ 1544237307545L;
                        var5_3 = ZkmStringPool.a("r", (long)4272806444163402195L, (long)var1_1);
                        
                        v0 = ModuleHelper4.n;
                        if (var5_3 != false) break block17;
                    
                        {
                            if (!v0) break block18;
                            ** if (ModuleHelper4.a == null) goto lbl24
                        }
lbl-1000:
                        // 1 sources

                        {
                            v4 = new Object[1];
                            v4[0] = var3_2;
                            ModuleHelper4.a.g(v4);
                        }
                    }
                    v0 = ModuleHelper4.o;
                }
                
                if (!v0) break block19;
            
                {
                    v7 = ModuleHelper4.b;
                    if (var5_3 != false) break block20;
                }
                if (v7 == null) break block19;
                v7 = ModuleHelper4.b;
            }
            v8 = new Object[1];
            v8[0] = var3_2;
            v7.g(v8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(Object[] var0) {
        block66: {
            block67: {
                block64: {
                    block65: {
                        block69: {
                            block63: {
                                block62: {
                                    block68: {
                                        block61: {
                                            block60: {
                                                block59: {
                                                    block57: {
                                                        block58: {
                                                            block55: {
                                                                block56: {
                                                                    var1_1 = (Long)var0[0];
                                                                    v0 = var1_1 = ModuleHelper4.r ^ var1_1;
                                                                    var3_2 = v0 ^ 29430564504779L;
                                                                    var5_3 = v0 ^ 136697222317462L;
                                                                    var7_4 = v0 ^ 34978830885972L;
                                                                    var9_5 = v0 ^ 6140049161674L;
                                                                    var11_6 = ZkmStringPool.a("r", (long)5869099190091342828L, (long)var1_1);
                                                                    
                                                                    v1 /* !! */  = ModuleHelper4.n;
                                                                    if (var11_6 != false) break block55;
                                                                
                                                                    {
                                                                        if (!v1 /* !! */ ) break block56;
                                                                        ** if (ModuleHelper4.a == null) goto lbl28
                                                                    }
lbl-1000:
                                                                    // 1 sources

                                                                    {
                                                                        v5 = new Object[1];
                                                                        v5[0] = var7_4;
                                                                        ModuleHelper4.a.h(v5);
                                                                    }
                                                                }
                                                                v1 /* !! */  = ModuleHelper4.o;
                                                            }
                                                            
                                                            if (var11_6 != false) break block57;
                                                        
                                                            {
                                                                if (!v1 /* !! */ ) break block58;
                                                                ** if (ModuleHelper4.b == null) goto lbl48
                                                            }
lbl-1000:
                                                            // 1 sources

                                                            {
                                                                v9 = new Object[1];
                                                                v9[0] = var7_4;
                                                                ModuleHelper4.b.h(v9);
                                                            }
                                                        }
                                                        v10 = new Object[1];
                                                        v10[0] = var3_2;
                                                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)ESP.x, (Object)v10, (long)5956658657764702893L, (long)var1_1);
                                                    }
                                                    
                                                    if (var11_6 != false) break block59;
                                                
                                                    {
                                                        if (v1 /* !! */ ) ** GOTO lbl-1000
                                                        v14 = new Object[1];
                                                        v14[0] = var9_5;
                                                        ** if (ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)v14, (long)5869263276465384436L, (long)var1_1) == false) goto lbl-1000
                                                    }
lbl-1000:
                                                    // 2 sources

                                                    {
                                                        v1 /* !! */  = true;
                                                        ** GOTO lbl73
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        v1 /* !! */  = false;
                                                    }
                                                }
                                                var12_7 = v1 /* !! */ ;
                                                
                                                v15 = ESP.x;
                                                if (var11_6 != false) break block60;
                                            
                                                {
                                                    v18 = new Object[1];
                                                    v18[0] = var3_2;
                                                    if (ZkmStringPool.a("\u00fd", (Object)v15, (Object)v18, (long)5956658657764702893L, (long)var1_1) == false) break block61;
                                                }
                                                v15 = ESP.x;
                                            }
                                            v19 = ZkmStringPool.a("\u00fd", (Object)v15, (Object)new Object[0], (long)6032765354683392510L, (long)var1_1);
                                            break block68;
                                        }
                                        v19 = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)5960139433921168499L, (long)var1_1);
                                    }
                                    var13_8 = v19;
                                    
                                    v20 = ESP.x;
                                    if (var11_6 != false) break block62;
                                
                                    {
                                        v23 = new Object[1];
                                        v23[0] = var3_2;
                                        if (ZkmStringPool.a("\u00fd", (Object)v20, (Object)v23, (long)5956658657764702893L, (long)var1_1) == false) break block63;
                                    }
                                    v20 = ESP.x;
                                }
                                v24 = ZkmStringPool.a("\u00fd", (Object)v20, (Object)new Object[0], (long)5973942988615996157L, (long)var1_1);
                                break block69;
                            }
                            v24 = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)5843812916777839238L, (long)var1_1);
                        }
                        var14_9 = v24;
                        
                        v25 = ModuleHelper4.n;
                        if (var11_6 != false) break block64;
                    
                        {
                            if (!v25) break block65;
                            ** if (ModuleHelper4.a == null) goto lbl138
                        }
lbl-1000:
                        // 1 sources

                        {
                            v29 = new Object[4];
                            v29[3] = Float.valueOf((float)var14_9);
                            v29[2] = Float.valueOf((float)var13_8);
                            v29[1] = var12_7;
                            v29[0] = var5_3;
                            ModuleHelper4.a.j(v29);
                        }
                    }
                    v25 = ModuleHelper4.o;
                }
                
                if (!v25) break block66;
            
                {
                    v32 = ModuleHelper4.b;
                    if (var11_6 != false) break block67;
                }
                if (v32 == null) break block66;
                v32 = ModuleHelper4.b;
            }
            v33 = new Object[4];
            v33[3] = Float.valueOf((float)var14_9);
            v33[2] = Float.valueOf((float)var13_8);
            v33[1] = var12_7;
            v33[0] = var5_3;
            v32.j(v33);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] var0) {
        block41: {
            block42: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        var1_1 = (Long)var0[0];
                                        v0 = var1_1 = ModuleHelper4.r ^ var1_1;
                                        var3_2 = v0 ^ 126005514376888L;
                                        var5_3 = v0 ^ 18805921576826L;
                                        var7_4 = v0 ^ 12503387909860L;
                                        var9_5 = ZkmStringPool.a("r", (long)24281884895493146L, (long)var1_1);
                                        
                                        v1 /* !! */  = ModuleHelper4.p;
                                        if (var9_5 == false) break block35;
                                    
                                        {
                                            if (!v1 /* !! */ ) break block36;
                                            ** if (ModuleHelper4.c == null) goto lbl27
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            v5 = new Object[1];
                                            v5[0] = var5_3;
                                            ModuleHelper4.c.h(v5);
                                        }
                                    }
                                    v1 /* !! */  = ModuleHelper4.q;
                                }
                                
                                if (var9_5 == false) break block37;
                            
                                {
                                    if (!v1 /* !! */ ) break block38;
                                    ** if (ModuleHelper4.d == null) goto lbl47
                                }
lbl-1000:
                                // 1 sources

                                {
                                    v9 = new Object[1];
                                    v9[0] = var5_3;
                                    ModuleHelper4.d.h(v9);
                                }
                            }
                            v10 = new Object[1];
                            v10[0] = var7_4;
                            v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)v10, (long)170504638904842458L, (long)var1_1);
                        }
                        var10_6 = v1 /* !! */ ;
                        var11_7 = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)115024266850146141L, (long)var1_1);
                        var12_8 = ZkmStringPool.a("\u00fd", (Object)Chams.x, (Object)new Object[0], (long)159713033754360232L, (long)var1_1);
                        
                        v11 = ModuleHelper4.p;
                        if (var9_5 == false) break block39;
                    
                        {
                            if (!v11) break block40;
                            ** if (ModuleHelper4.c == null) goto lbl77
                        }
lbl-1000:
                        // 1 sources

                        {
                            v15 = new Object[4];
                            v15[3] = Float.valueOf((float)var12_8);
                            v15[2] = Float.valueOf((float)var11_7);
                            v15[1] = var10_6;
                            v15[0] = var3_2;
                            ModuleHelper4.c.j(v15);
                        }
                    }
                    v11 = ModuleHelper4.q;
                }
                
                if (!v11) break block41;
            
                {
                    v18 = ModuleHelper4.d;
                    if (var9_5 == false) break block42;
                }
                if (v18 == null) break block41;
                v18 = ModuleHelper4.d;
            }
            v19 = new Object[4];
            v19[3] = Float.valueOf((float)var12_8);
            v19[2] = Float.valueOf((float)var11_7);
            v19[1] = var10_6;
            v19[0] = var3_2;
            v18.j(v19);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        int n4;
        int n5;
        block68: {
            NotificationRenderPass notificationRenderPass;
            long l7;
            block67: {
                CallSite callSite;
                long l8;
                block65: {
                    block66: {
                        block64: {
                            GuiNametagRenderPass guiNametagRenderPass;
                            long l9;
                            block63: {
                                block61: {
                                    block62: {
                                        block60: {
                                            GuiUniformRenderPass guiUniformRenderPass;
                                            long l10;
                                            block59: {
                                                block57: {
                                                    block58: {
                                                        block56: {
                                                            GuiRenderPass guiRenderPass;
                                                            long l11;
                                                            block55: {
                                                                block53: {
                                                                    block54: {
                                                                        block52: {
                                                                            WorldESPsRenderPass worldESPsRenderPass;
                                                                            long l12;
                                                                            block51: {
                                                                                block49: {
                                                                                    block50: {
                                                                                        block47: {
                                                                                            block48: {
                                                                                                block45: {
                                                                                                    block46: {
                                                                                                        l8 = (Long)objectArray[0];
                                                                                                        n5 = (Integer)objectArray[1];
                                                                                                        n4 = (Integer)objectArray[2];
                                                                                                        long l13 = l8 = r ^ l8;
                                                                                                        l11 = l13 ^ 0x7B99AAC00301L;
                                                                                                        l12 = l13 ^ 0x7B99AAC00301L;
                                                                                                        l6 = l13 ^ 0x1A99BC89D877L;
                                                                                                        l5 = l13 ^ 0x74E28EF86A1L;
                                                                                                        l9 = l13 ^ 0x7B99AAC00301L;
                                                                                                        l4 = l13 ^ 0x5583E8CC997AL;
                                                                                                        l3 = l13 ^ 0x3E8FC09A491CL;
                                                                                                        l10 = l13 ^ 0x7B99AAC00301L;
                                                                                                        l7 = l13 ^ 0x7B99AAC00301L;
                                                                                                        l2 = l13 ^ 0x78C68639B4D8L;
                                                                                                        l = l13 ^ 0x69F6BA846579L;
                                                                                                        long l14 = l13 ^ 0x21D9DF81333EL;
                                                                                                        n3 = (int)(l14 >>> 32);
                                                                                                        n2 = (int)(l14 << 32 >>> 48);
                                                                                                        n = (int)(l14 << 48 >>> 48);
                                                                                                        callSite = ZkmStringPool.a("r", (long)4477165880518380733L, (long)l8);
                                                                                                        
                                                                                                        worldESPsRenderPass = a;
                                                                                                        if (callSite != false) break block45;
                                                                                                    
                                                                                                        {
                                                                                                            if (worldESPsRenderPass == null) break block46;
                                                                                                        }
                                                                                                        Object[] objectArray2 = new Object[3];
                                                                                                        objectArray2[2] = l12;
                                                                                                        objectArray2[1] = n4;
                                                                                                        objectArray2[0] = n5;
                                                                                                        a.e(objectArray2);
                                                                                                    }
                                                                                                    worldESPsRenderPass = b;
                                                                                                }
                                                                                                
                                                                                                if (callSite != false) break block47;
                                                                                            
                                                                                                {
                                                                                                    if (worldESPsRenderPass == null) break block48;
                                                                                                }
                                                                                                Object[] objectArray3 = new Object[3];
                                                                                                objectArray3[2] = l12;
                                                                                                objectArray3[1] = n4;
                                                                                                objectArray3[0] = n5;
                                                                                                b.e(objectArray3);
                                                                                            }
                                                                                            worldESPsRenderPass = c;
                                                                                        }
                                                                                        
                                                                                        if (callSite != false) break block49;
                                                                                    
                                                                                        {
                                                                                            if (worldESPsRenderPass == null) break block50;
                                                                                        }
                                                                                        Object[] objectArray4 = new Object[3];
                                                                                        objectArray4[2] = l12;
                                                                                        objectArray4[1] = n4;
                                                                                        objectArray4[0] = n5;
                                                                                        c.e(objectArray4);
                                                                                    }
                                                                                    worldESPsRenderPass = d;
                                                                                }
                                                                                
                                                                                if (callSite != false) break block51;
                                                                                if (worldESPsRenderPass == null) break block52;
                                                                            
                                                                                worldESPsRenderPass = d;
                                                                            }
                                                                            Object[] objectArray5 = new Object[3];
                                                                            objectArray5[2] = l12;
                                                                            objectArray5[1] = n4;
                                                                            objectArray5[0] = n5;
                                                                            worldESPsRenderPass.e(objectArray5);
                                                                        }
                                                                        
                                                                        guiRenderPass = e;
                                                                        if (callSite != false) break block53;
                                                                    
                                                                        {
                                                                            if (guiRenderPass == null) break block54;
                                                                        }
                                                                        Object[] objectArray6 = new Object[3];
                                                                        objectArray6[2] = l11;
                                                                        objectArray6[1] = n4;
                                                                        objectArray6[0] = n5;
                                                                        e.e(objectArray6);
                                                                    }
                                                                    guiRenderPass = f;
                                                                }
                                                                
                                                                if (callSite != false) break block55;
                                                                if (guiRenderPass == null) break block56;
                                                            
                                                                guiRenderPass = f;
                                                            }
                                                            Object[] objectArray7 = new Object[3];
                                                            objectArray7[2] = l11;
                                                            objectArray7[1] = n4;
                                                            objectArray7[0] = n5;
                                                            guiRenderPass.e(objectArray7);
                                                        }
                                                        
                                                        guiUniformRenderPass = g;
                                                        if (callSite != false) break block57;
                                                    
                                                        {
                                                            if (guiUniformRenderPass == null) break block58;
                                                        }
                                                        Object[] objectArray8 = new Object[3];
                                                        objectArray8[2] = l10;
                                                        objectArray8[1] = n4;
                                                        objectArray8[0] = n5;
                                                        g.e(objectArray8);
                                                    }
                                                    guiUniformRenderPass = h;
                                                }
                                                
                                                if (callSite != false) break block59;
                                                if (guiUniformRenderPass == null) break block60;
                                            
                                                guiUniformRenderPass = h;
                                            }
                                            Object[] objectArray9 = new Object[3];
                                            objectArray9[2] = l10;
                                            objectArray9[1] = n4;
                                            objectArray9[0] = n5;
                                            guiUniformRenderPass.e(objectArray9);
                                        }
                                        
                                        guiNametagRenderPass = i;
                                        if (callSite != false) break block61;
                                    
                                        {
                                            if (guiNametagRenderPass == null) break block62;
                                        }
                                        Object[] objectArray10 = new Object[3];
                                        objectArray10[2] = l9;
                                        objectArray10[1] = n4;
                                        objectArray10[0] = n5;
                                        i.e(objectArray10);
                                    }
                                    guiNametagRenderPass = j;
                                }
                                
                                if (callSite != false) break block63;
                                if (guiNametagRenderPass == null) break block64;
                            
                                guiNametagRenderPass = j;
                            }
                            Object[] objectArray11 = new Object[3];
                            objectArray11[2] = l9;
                            objectArray11[1] = n4;
                            objectArray11[0] = n5;
                            guiNametagRenderPass.e(objectArray11);
                        }
                        
                        notificationRenderPass = k;
                        if (callSite != false) break block65;
                    
                        {
                            if (notificationRenderPass == null) break block66;
                        }
                        Object[] objectArray12 = new Object[3];
                        objectArray12[2] = l7;
                        objectArray12[1] = n4;
                        objectArray12[0] = n5;
                        k.e(objectArray12);
                    }
                    notificationRenderPass = ModuleHelper4.l;
                }
                
                if (callSite != false) break block67;
                if (notificationRenderPass == null) break block68;
            
                notificationRenderPass = ModuleHelper4.l;
            }
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = l7;
            objectArray13[1] = n4;
            objectArray13[0] = n5;
            notificationRenderPass.e(objectArray13);
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = l;
        objectArray14[1] = n4;
        objectArray14[0] = n5;
        ClientComponent71.a(new Object[0]).e(objectArray14);
        Object[] objectArray15 = new Object[5];
        objectArray15[4] = n4;
        objectArray15[3] = n5;
        objectArray15[2] = (int)((char)n);
        objectArray15[1] = n2;
        objectArray15[0] = n3;
        TextComponent7.a.b(objectArray15);
        Object[] objectArray16 = new Object[3];
        objectArray16[2] = l4;
        objectArray16[1] = n4;
        objectArray16[0] = n5;
        TextComponent2.t(objectArray16);
        Object[] objectArray17 = new Object[3];
        objectArray17[2] = n4;
        objectArray17[1] = l6;
        objectArray17[0] = n5;
        TextComponent4.w(objectArray17);
        Object[] objectArray18 = new Object[3];
        objectArray18[2] = n4;
        objectArray18[1] = l2;
        objectArray18[0] = n5;
        TextComponent3.e(objectArray18);
        Object[] objectArray19 = new Object[3];
        objectArray19[2] = l5;
        objectArray19[1] = n4;
        objectArray19[0] = n5;
        AddonComponent1.e(objectArray19);
        Object[] objectArray20 = new Object[3];
        objectArray20[2] = n4;
        objectArray20[1] = n5;
        objectArray20[0] = l3;
        ClientComponent145.g(objectArray20);
    }

    static {
        r = 72634424412470L;
    }
}

