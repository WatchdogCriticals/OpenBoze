/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Coordinates
extends Scale {
    public static final Coordinates K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    public final ToggleOption O;
    private final ClientColorBindingImpl P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ToggleOption S;
    private final ToggleOption T;
    private static final long U;
    private static final Map X;

    public Coordinates() {
        long l;
        long l2 = l = U ^ 0x6A6995F0A3FDL;
        long l3 = l2 ^ 0x2F800704C2FBL;
        long l4 = l2 ^ 0x56D9DCAB592EL;
        long l5 = l2 ^ 0x6F4AB72941D8L;
        long l6 = l2 ^ 0x49465607CF38L;
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 32);
        int n3 = (int)(l6 << 48 >>> 48);
        super("Coordinates", "Shows your current coords", HudGraphMode.Hud, 0.0, 0.0, (short)n, 3, n2, 40.0, (short)n3, 40.0);
        this.L = new ToggleOption("FreecamCoords", true, "Show freecam coords when in freecam");
        this.M = new ToggleOption("NetherCoords", true, "Show nether coords when in overworld and vice-versa");
        this.N = new ToggleOption("NoDecimal", false, "Hide decimals");
        this.O = new ToggleOption("Custom", false, "Use custom theme settings");
        this.P = new ClientColorBindingImpl(l3, "XYZ", ISO88591CryptoHelper3.j, "XYZ color", (OptionBase)this.O);
        this.Q = new ClientColorBindingImpl(l3, "Coords", ISO88591CryptoHelper3.a, "Coords color", (OptionBase)this.O);
        this.R = new ClientColorBindingImpl(l3, "Nether", ISO88591CryptoHelper3.O, "Nether coords color", (OptionBase)this.O);
        this.S = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.O);
        this.T = new ToggleOption("FlipOrder", false, l5, "Flip prefix and suffix order", (OptionBase)this.O);
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6812397013780360430L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block150: {
            block169: {
                block161: {
                    block162: {
                        block168: {
                            block160: {
                                block159: {
                                    block167: {
                                        block158: {
                                            block157: {
                                                block166: {
                                                    block155: {
                                                        block156: {
                                                            block165: {
                                                                block154: {
                                                                    block153: {
                                                                        block164: {
                                                                            block152: {
                                                                                block151: {
                                                                                    block147: {
                                                                                        block149: {
                                                                                            block148: {
                                                                                                block163: {
                                                                                                    block145: {
                                                                                                        block146: {
                                                                                                            block144: {
                                                                                                                block143: {
                                                                                                                    block142: {
                                                                                                                        block141: {
                                                                                                                            block140: {
                                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                                                                                v0 = var2_2;
                                                                                                                                var5_4 = v0 ^ 116194821987560L;
                                                                                                                                var7_5 = v0 ^ 93330582182773L;
                                                                                                                                var9_6 = v0 ^ 58322229587257L;
                                                                                                                                var14_7 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                                                                                                                                
                                                                                                                                v1 = this.N.a() != false ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" : "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                                                            
                                                                                                                                var15_8 = v1;
                                                                                                                                var16_9 = Coordinates.l.player;
                                                                                                                                
                                                                                                                                v3 = Coordinates.l.player.getVehicle();
                                                                                                                                if (var14_7 == null) break block140;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (v3 == null) break block141;
                                                                                                                                }
                                                                                                                                v3 = Coordinates.l.player.getVehicle();
                                                                                                                            }
                                                                                                                            var16_9 = v3;
                                                                                                                        }
                                                                                                                        
                                                                                                                        v6 = var15_8;
                                                                                                                        v7 = new Object[1];
                                                                                                                        v8 = v7;
                                                                                                                        v9 = v7;
                                                                                                                        v10 = 0;
                                                                                                                        v11 /* !! */  = this.L.a();
                                                                                                                        if (var14_7 == null) break block142;
                                                                                                                    
                                                                                                                        {
                                                                                                                            if (!v11 /* !! */ ) ** GOTO lbl-1000
                                                                                                                            v11 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (v11 /* !! */ ) {
                                                                                                                        v15 = Freecam.x.M;
                                                                                                                    } else lbl-1000:
                                                                                                                    // 2 sources

                                                                                                                    {
                                                                                                                        v15 = var16_9.getX();
                                                                                                                    }
                                                                                                                    v8[v10] = v15;
                                                                                                                    var17_10 = String.format(v6, v9);
                                                                                                                    
                                                                                                                    v16 = var15_8;
                                                                                                                    v17 = new Object[1];
                                                                                                                    v18 = v17;
                                                                                                                    v19 = v17;
                                                                                                                    v20 = 0;
                                                                                                                    v21 /* !! */  = this.L.a();
                                                                                                                    if (var14_7 == null) break block143;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (!v21 /* !! */ ) ** GOTO lbl-1000
                                                                                                                        v21 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                    }
                                                                                                                }
                                                                                                                if (v21 /* !! */ ) {
                                                                                                                    v25 = Freecam.x.N;
                                                                                                                } else lbl-1000:
                                                                                                                // 2 sources

                                                                                                                {
                                                                                                                    v25 = var16_9.getY();
                                                                                                                }
                                                                                                                v18[v20] = v25;
                                                                                                                var18_11 = String.format(v16, v19);
                                                                                                                
                                                                                                                v26 = var15_8;
                                                                                                                v27 = new Object[1];
                                                                                                                v28 = v27;
                                                                                                                v29 = v27;
                                                                                                                v30 = 0;
                                                                                                                v31 /* !! */  = this.L.a();
                                                                                                                if (var14_7 == null) break block144;
                                                                                                            
                                                                                                                {
                                                                                                                    if (!v31 /* !! */ ) ** GOTO lbl-1000
                                                                                                                    v31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)-9153350769590687387L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            if (v31 /* !! */ ) {
                                                                                                                v35 = Freecam.x.O;
                                                                                                            } else lbl-1000:
                                                                                                            // 2 sources

                                                                                                            {
                                                                                                                v35 = var16_9.getZ();
                                                                                                            }
                                                                                                            v28[v30] = v35;
                                                                                                            var24_13 = var19_12 = String.format(v26, v29);
                                                                                                            var25_14 = var18_11;
                                                                                                            var26_15 = var17_10;
                                                                                                            var20_16 = " " + var26_15 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var25_14 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var24_13;
                                                                                                            
                                                                                                            v36 = this.O;
                                                                                                            if (var14_7 == null) break block145;
                                                                                                        
                                                                                                            {
                                                                                                                if (!v36.a().booleanValue()) break block146;
                                                                                                            }
                                                                                                            v39 = this.T.a();
                                                                                                            break block163;
                                                                                                        }
                                                                                                        v36 = HUD.x.N;
                                                                                                    }
                                                                                                    v39 = v36.a();
                                                                                                }
                                                                                                var21_17 = v39;
                                                                                                
                                                                                                v40 = this.M.a();
                                                                                                if (var2_2 <= 0L || var14_7 == null) break block147;
                                                                                            
                                                                                                {
                                                                                                    if (!v40) ** GOTO lbl278
                                                                                                    v44 = new Object[1];
                                                                                                    v44[0] = var7_5;
                                                                                                    var22_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v44, (long)-9038220259039966210L, (long)var2_2) == false ? String.format(var15_8, new Object[]{var16_9.getX() / 8.0}) : String.format(var15_8, new Object[]{var16_9.getX() * 8.0});
                                                                                                }
                                                                                                
                                                                                                v45 = new Object[1];
                                                                                                v45[0] = var7_5;
                                                                                                v46 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v45, (long)-9038220259039966210L, (long)var2_2) == false ? String.format(var15_8, new Object[]{var16_9.getZ() / 8.0}) : String.format(var15_8, new Object[]{var16_9.getZ() * 8.0});
                                                                                            
                                                                                                var23_19 = v46;
                                                                                                
                                                                                                if (var2_2 < 0L || !var21_17) break block148;
                                                                                            
                                                                                                {
                                                                                                    v51 = this;
                                                                                                    v52 = "[" + var22_18 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var23_19 + "]";
                                                                                                    v53 = var20_16;
                                                                                                    v54 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                                    v55 = this.O.a() != false ? this.R.a(new Object[0]) : HUD.x.L.a(new Object[0]);
                                                                                                }
                                                                                                
                                                                                                v56 = this;
                                                                                            
                                                                                                {
                                                                                                    v59 = v56.O.a() != false ? this.Q.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                                                                                                }
                                                                                                
                                                                                                v60 = this;
                                                                                            
                                                                                                {
                                                                                                    v63 = v60.O.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                                                                                                }
                                                                                                
                                                                                                v64 = this.O;
                                                                                            
                                                                                                {
                                                                                                    v67 = v64.a() != false ? this.S.a() : HUD.x.M.a();
                                                                                                }
                                                                                                
                                                                                                v68 = new Object[8];
                                                                                                v68[7] = var9_6;
                                                                                                v68[6] = (boolean)v67;
                                                                                                v68[5] = v63;
                                                                                                v68[4] = v59;
                                                                                                v68[3] = v55;
                                                                                                v68[2] = v54;
                                                                                                v68[1] = v53;
                                                                                                v68[0] = v52;
                                                                                                ZkmStringPool.a("\u00fd", (Object)v51, (Object)v68, (long)-9137325369785706727L, (long)var2_2);
                                                                                                v69 = var14_7;
                                                                                                if (var2_2 > 0L) {
                                                                                                    if (v69 != null) break block149;
                                                                                                }
                                                                                                ** GOTO lbl277
                                                                                            
                                                                                                {
                                                                                                    ZkmStringPool.a("r", (boolean)(ZkmStringPool.a("r", (long)-8981360577181814289L, (long)var2_2) == false), (long)-9026385256659648454L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            
                                                                                            v72 = this;
                                                                                            v73 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                            v74 = var20_16;
                                                                                            v75 = "[" + var22_18 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>" + var23_19 + "]";
                                                                                            v76 = this;
                                                                                        
                                                                                            {
                                                                                                v79 = v76.O.a() != false ? this.P.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                                                                                            }
                                                                                            
                                                                                            v80 = this;
                                                                                        
                                                                                            {
                                                                                                v83 = v80.O.a() != false ? this.Q.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                                                                                            }
                                                                                            
                                                                                            v84 = this;
                                                                                        
                                                                                            {
                                                                                                v87 = v84.O.a() != false ? this.R.a(new Object[0]) : HUD.x.L.a(new Object[0]);
                                                                                            }
                                                                                            
                                                                                            v88 = this.O;
                                                                                        
                                                                                            {
                                                                                                v91 = v88.a() != false ? this.S.a() : HUD.x.M.a();
                                                                                            }
                                                                                            v92 = new Object[8];
                                                                                            v92[7] = var9_6;
                                                                                            v92[6] = (boolean)v91;
                                                                                            v92[5] = v87;
                                                                                            v92[4] = v83;
                                                                                            v92[3] = v79;
                                                                                            v92[2] = v75;
                                                                                            v92[1] = v74;
                                                                                            v92[0] = v73;
                                                                                            ZkmStringPool.a("\u00fd", (Object)v72, (Object)v92, (long)-9137325369785706727L, (long)var2_2);
                                                                                        }
                                                                                        
                                                                                        v69 = var14_7;
lbl277:
                                                                                        // 2 sources

                                                                                        if (v69 != null) break block150;
lbl278:
                                                                                        // 2 sources

                                                                                        v40 = var21_17;
                                                                                    
                                                                                    }
                                                                                    
                                                                                    if (v40) {
                                                                                    }
                                                                                    ** GOTO lbl-1000
                                                                                
                                                                                    {
                                                                                        v97 = this;
                                                                                        v98 = var20_16;
                                                                                        v99 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                                                        v100 = this;
                                                                                        if (var14_7 == null) break block151;
                                                                                        if (!v100.O.a().booleanValue()) break block152;
                                                                                    }
                                                                                    v100 = this;
                                                                                }
                                                                                v101 = v100.Q.a(new Object[0]);
                                                                                break block164;
                                                                            }
                                                                            v101 = HUD.x.K.a(new Object[0]);
                                                                        }
                                                                        
                                                                        v102 = this;
                                                                        if (var14_7 == null) break block153;
                                                                    
                                                                        {
                                                                            if (!v102.O.a().booleanValue()) break block154;
                                                                        }
                                                                        v102 = this;
                                                                    }
                                                                    v105 = v102.P.a(new Object[0]);
                                                                    break block165;
                                                                }
                                                                v105 = HUD.x.J.a(new Object[0]);
                                                            }
                                                            
                                                            v106 = this.O;
                                                            if (var14_7 == null) break block155;
                                                        
                                                            {
                                                                if (!v106.a().booleanValue()) break block156;
                                                            }
                                                            v109 = this.S.a();
                                                            break block166;
                                                        }
                                                        v106 = HUD.x.M;
                                                    }
                                                    v109 = v106.a();
                                                }
                                                var11_20 = v109;
                                                var12_21 = v105;
                                                var13_22 = v101;
                                                
                                                v110 = new Object[6];
                                                v110[5] = var11_20;
                                                v110[4] = var12_21;
                                                v110[3] = var13_22;
                                                v110[2] = var5_4;
                                                v110[1] = v99;
                                                v110[0] = v98;
                                                ZkmStringPool.a("\u00fd", (Object)v97, (Object)v110, (long)-9025084835472661686L, (long)var2_2);
                                                if (var2_2 >= 0L && var14_7 != null) break block150;
                                            
lbl-1000:
                                                // 2 sources

                                                {
                                                    v114 = this;
                                                    v115 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.b>";
                                                    v116 = var20_16;
                                                    v117 = this;
                                                    if (var14_7 == null) break block157;
                                                    if (!v117.O.a().booleanValue()) break block158;
                                                }
                                                v117 = this;
                                            }
                                            v118 = v117.P.a(new Object[0]);
                                            break block167;
                                        }
                                        v118 = HUD.x.J.a(new Object[0]);
                                    }
                                    
                                    v119 = this;
                                    if (var14_7 == null) break block159;
                                
                                    {
                                        if (!v119.O.a().booleanValue()) break block160;
                                    }
                                    v119 = this;
                                }
                                v122 = v119.Q.a(new Object[0]);
                                break block168;
                            }
                            v122 = HUD.x.K.a(new Object[0]);
                        }
                        
                        v123 = this.O;
                        if (var14_7 == null) break block161;
                    
                        {
                            if (!v123.a().booleanValue()) break block162;
                        }
                        v126 = this.S.a();
                        break block169;
                    }
                    v123 = HUD.x.M;
                }
                v126 = v123.a();
            }
            var11_20 = v126;
            var12_21 = v122;
            var13_22 = v118;
            v127 = new Object[6];
            v127[5] = var11_20;
            v127[4] = var12_21;
            v127[3] = var13_22;
            v127[2] = var5_4;
            v127[1] = v116;
            v127[0] = v115;
            ZkmStringPool.a("\u00fd", (Object)v114, (Object)v127, (long)-9025084835472661686L, (long)var2_2);
        }
    }

    private boolean f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Coordinates.l.level.dimension().identifier().getPath().equals("<UNRESOLVED_ZKM_STRING:dev/boze/client/kM.f>");
    }

    static {
        U = 53469428971769L;
        X = new HashMap(13);
        K = new Coordinates();
    }

    private static String c(byte[] byArray) {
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

