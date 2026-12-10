/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Binds
extends Scale {
    private final ToggleOption K;
    private final ClientColorBindingImpl L;
    private final ClientColorBindingImpl M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ClientColorBindingImpl P;
    private final ClientColorBindingImpl Q;
    private final ToggleOption R;
    private final SliderOption S;
    public static final Binds T;
    public float U;
    private static final long V;
    private static final Map Y;

    public Binds() {
        long l;
        long l2 = l = V ^ 0x470828492280L;
        long l3 = l2 ^ 0x19313E0D6B55L;
        long l4 = l2 ^ 0x6068E5A2F080L;
        long l5 = l2 ^ 0x59FB8E20E876L;
        long l6 = l2 ^ 0x7FF76F0E6696L;
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 32);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0x5971DACA1CC9L;
        super("Binds", "Shows a list of module binds", HudGraphMode.Hud, 0.0, 0.0, (short)n, 1, n2, 40.0, (short)n3, 40.0);
        this.K = new ToggleOption("Custom", false, "Use custom theme settings");
        this.L = new ClientColorBindingImpl(l3, "OffText", ISO88591CryptoHelper3.f, "Text color for enabled modules", (OptionBase)this.K);
        this.M = new ClientColorBindingImpl(l3, "OffBind", ISO88591CryptoHelper3.f, "Bind color for enabled modules", (OptionBase)this.K);
        this.N = new ClientColorBindingImpl(l3, "OffBrackets", ISO88591CryptoHelper3.O, "Info color for enabled modules", (OptionBase)this.K);
        this.O = new ClientColorBindingImpl(l3, "OnText", ISO88591CryptoHelper3.g, "Text color for disabled modules", (OptionBase)this.K);
        this.P = new ClientColorBindingImpl(l3, "OnBind", ISO88591CryptoHelper3.g, "Bind color for disabled modules", (OptionBase)this.K);
        this.Q = new ClientColorBindingImpl(l3, "OnBrackets", ISO88591CryptoHelper3.O, "Info color for disabled modules", (OptionBase)this.K);
        this.R = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.K);
        this.S = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l7, this.K);
        this.U = 0.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-638305752934070976L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{true}, (long)-845686332614633230L, (long)l);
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
        block27: {
            block26: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                var6_4 = new int[]{0};
                var7_5 = new int[]{1};
                var5_6 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                
                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
                if (var5_6 == null) break block26;
            
                {
                    if (v0 /* !! */  == true) ** GOTO lbl-1000
                    ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 2) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v0 /* !! */  = (CallSite)true;
                    ** GOTO lbl27
                }
lbl-1000:
                // 1 sources

                {
                    v0 /* !! */  = (CallSite)false;
                }
            }
            var8_7 = v0 /* !! */ ;
            
            v5 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
            if (var5_6 == null) break block27;
        
            {
                if (v5 /* !! */  == 2) ** GOTO lbl-1000
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 4) goto lbl-1000
            }
lbl-1000:
            // 2 sources

            {
                v5 /* !! */  = (CallSite)true;
                ** GOTO lbl49
            }
lbl-1000:
            // 1 sources

            {
                v5 /* !! */  = (CallSite)false;
            }
        }
        var9_8 = v5 /* !! */ ;
        var10_9 = ZkmStringPool.a("r", (Object)new Object[0], (long)-8974996175908465132L, (long)var2_2).a.stream().filter((Predicate<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender$0(dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)Z)()).filter((Predicate<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender$1(dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)Z)()).collect(Collectors.toList());
        this.U = (float)var10_9.stream().mapToDouble((ToDoubleFunction<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$2(dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)D)((Binds)this)).max().orElse(0.0);
        v10 = new Object[1];
        v10[0] = (double)this.U;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-9086459215521021660L, (long)var2_2);
        var12_10 = var8_7;
        var11_11 = this;
        var16_12 = var7_5;
        var15_13 = var9_8;
        var14_14 = var6_4;
        var13_15 = this;
        var10_9.stream().sorted(Comparator.comparingDouble((ToDoubleFunction<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$3(boolean dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)D)((Binds)var11_11, (boolean)var12_10))).forEach((Consumer<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onRender$4(int[] boolean int[] dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)V)((Binds)var13_15, (int[])var14_14, (boolean)var15_13, (int[])var16_12));
        v11 = new Object[1];
        v11[0] = (double)var6_4[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-8998889138698315926L, (long)var2_2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a(Object[] objectArray) {
        Module module;
        long l;
        block5: {
            Module module2;
            block6: {
                module2 = (Module)objectArray[0];
                l = (Long)objectArray[1];
                l = V ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-3488310343990159982L, (long)l);
                
                module = module2;
                if (callSite == null) break block5;
            
                if (module != HUD.x) break block6;
                return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kK.a>";
            }
            module = module2;
        }
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)module, (long)-3668079492462731400L, (long)l);
        return callSite;
    }

    private String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        long l2 = (l = V ^ l) ^ 0x5A6B91B912CBL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = module;
        return (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1019940380315342139L, (long)l)) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/kK.c>" + module.i.toString() + "]";
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$4(int[] nArray, boolean bl, int[] nArray2, Module module) {
        Double d;
        double d2;
        int n;
        block176: {
            block163: {
                Binds binds;
                block162: {
                    Boolean bl2;
                    ClientAccessor23 clientAccessor23;
                    CallSite callSite;
                    long l;
                    long l2;
                    block175: {
                        ToggleOption toggleOption;
                        block160: {
                            block161: {
                                long l3;
                                block135: {
                                    Boolean bl3;
                                    StringState9 stringState9;
                                    reference v141;
                                    reference v139;
                                    String string;
                                    ClientAccessor23 clientAccessor232;
                                    Object object;
                                    reference var33_26;
                                    reference var31_25;
                                    StringState9 stringState92;
                                    boolean bl4;
                                    long l4;
                                    block174: {
                                        ToggleOption toggleOption2;
                                        block158: {
                                            block159: {
                                                block157: {
                                                    block155: {
                                                        block156: {
                                                            Object object2;
                                                            block154: {
                                                                Boolean bl5;
                                                                String string2;
                                                                ClientAccessor23 clientAccessor233;
                                                                reference v129;
                                                                CallSite callSite2;
                                                                long l5;
                                                                long l6;
                                                                block173: {
                                                                    ToggleOption toggleOption3;
                                                                    block152: {
                                                                        block153: {
                                                                            double d3;
                                                                            CallSite callSite3;
                                                                            Boolean bl6;
                                                                            StringState9 stringState93;
                                                                            reference v112;
                                                                            reference v110;
                                                                            String string3;
                                                                            ClientAccessor23 clientAccessor234;
                                                                            double d4;
                                                                            long l7;
                                                                            long l8;
                                                                            block172: {
                                                                                ToggleOption toggleOption4;
                                                                                block150: {
                                                                                    block151: {
                                                                                        block149: {
                                                                                            block147: {
                                                                                                block148: {
                                                                                                    Object object3;
                                                                                                    block146: {
                                                                                                        Boolean bl7;
                                                                                                        String string4;
                                                                                                        ClientAccessor23 clientAccessor235;
                                                                                                        reference v100;
                                                                                                        block171: {
                                                                                                            ToggleOption toggleOption5;
                                                                                                            block144: {
                                                                                                                block145: {
                                                                                                                    double d5;
                                                                                                                    CallSite callSite4;
                                                                                                                    Boolean bl8;
                                                                                                                    StringState9 stringState94;
                                                                                                                    reference v83;
                                                                                                                    reference v81;
                                                                                                                    String string5;
                                                                                                                    ClientAccessor23 clientAccessor236;
                                                                                                                    block170: {
                                                                                                                        ToggleOption toggleOption6;
                                                                                                                        block142: {
                                                                                                                            block143: {
                                                                                                                                block141: {
                                                                                                                                    block139: {
                                                                                                                                        block140: {
                                                                                                                                            Object object4;
                                                                                                                                            block138: {
                                                                                                                                                Boolean bl9;
                                                                                                                                                String string6;
                                                                                                                                                ClientAccessor23 clientAccessor237;
                                                                                                                                                reference v71;
                                                                                                                                                block169: {
                                                                                                                                                    ToggleOption toggleOption7;
                                                                                                                                                    block136: {
                                                                                                                                                        block137: {
                                                                                                                                                            double d6;
                                                                                                                                                            CallSite callSite5;
                                                                                                                                                            Boolean bl10;
                                                                                                                                                            StringState9 stringState95;
                                                                                                                                                            reference v53;
                                                                                                                                                            reference v51;
                                                                                                                                                            CallSite callSite6;
                                                                                                                                                            ClientAccessor23 clientAccessor238;
                                                                                                                                                            block168: {
                                                                                                                                                                ToggleOption toggleOption8;
                                                                                                                                                                block133: {
                                                                                                                                                                    block134: {
                                                                                                                                                                        block132: {
                                                                                                                                                                            block130: {
                                                                                                                                                                                block131: {
                                                                                                                                                                                    Object object5;
                                                                                                                                                                                    block129: {
                                                                                                                                                                                        double d7;
                                                                                                                                                                                        CallSite callSite7;
                                                                                                                                                                                        block127: {
                                                                                                                                                                                            Object object6;
                                                                                                                                                                                            CallSite callSite8;
                                                                                                                                                                                            int n2;
                                                                                                                                                                                            int n3;
                                                                                                                                                                                            long l9;
                                                                                                                                                                                            block167: {
                                                                                                                                                                                                block128: {
                                                                                                                                                                                                    boolean bl11;
                                                                                                                                                                                                    block126: {
                                                                                                                                                                                                        block124: {
                                                                                                                                                                                                            block125: {
                                                                                                                                                                                                                boolean bl12;
                                                                                                                                                                                                                Double d8;
                                                                                                                                                                                                                double d9;
                                                                                                                                                                                                                long l10;
                                                                                                                                                                                                                long l11;
                                                                                                                                                                                                                block166: {
                                                                                                                                                                                                                    block123: {
                                                                                                                                                                                                                        Binds binds2;
                                                                                                                                                                                                                        block122: {
                                                                                                                                                                                                                            Boolean bl13;
                                                                                                                                                                                                                            ClientAccessor23 clientAccessor239;
                                                                                                                                                                                                                            block165: {
                                                                                                                                                                                                                                ToggleOption toggleOption9;
                                                                                                                                                                                                                                block120: {
                                                                                                                                                                                                                                    block121: {
                                                                                                                                                                                                                                        Boolean bl14;
                                                                                                                                                                                                                                        CallSite callSite9;
                                                                                                                                                                                                                                        ClientAccessor23 clientAccessor2310;
                                                                                                                                                                                                                                        block164: {
                                                                                                                                                                                                                                            ToggleOption toggleOption10;
                                                                                                                                                                                                                                            block118: {
                                                                                                                                                                                                                                                block119: {
                                                                                                                                                                                                                                                    long l12 = l2 = V ^ 0x7ADD9B857F8DL;
                                                                                                                                                                                                                                                    long l13 = l12 ^ 0x43EB7D01777FL;
                                                                                                                                                                                                                                                    l8 = l12 ^ 0x32F13A59B59EL;
                                                                                                                                                                                                                                                    l11 = l12 ^ 0x6F74CA7F138CL;
                                                                                                                                                                                                                                                    l9 = l12 ^ 0x2414419FB79CL;
                                                                                                                                                                                                                                                    l6 = l12 ^ 0x4671BE88B221L;
                                                                                                                                                                                                                                                    l3 = l12 ^ 0xB6B07C7E901L;
                                                                                                                                                                                                                                                    l7 = l12 ^ 0x63C1F6F9FA93L;
                                                                                                                                                                                                                                                    l4 = l12 ^ 0x4ED58FA12382L;
                                                                                                                                                                                                                                                    l10 = l12 ^ 0x78E89B08967CL;
                                                                                                                                                                                                                                                    l5 = l12 ^ 0x49C479495244L;
                                                                                                                                                                                                                                                    l = l12 ^ 0x3244A91F6575L;
                                                                                                                                                                                                                                                    callSite2 = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-6253049582049525595L, (long)l2);
                                                                                                                                                                                                                                                    callSite = ZkmStringPool.a("r", (long)-6187081973780107226L, (long)l2);
                                                                                                                                                                                                                                                    Object[] objectArray = new Object[2];
                                                                                                                                                                                                                                                    objectArray[1] = module;
                                                                                                                                                                                                                                                    objectArray[0] = l13;
                                                                                                                                                                                                                                                    CallSite callSite10 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6176854324939053363L, (long)l2);
                                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                                    Object[] objectArray2 = new Object[1];
                                                                                                                                                                                                                                                    objectArray2[0] = l3;
                                                                                                                                                                                                                                                    clientAccessor2310 = ClientAccessor23.a(objectArray2);
                                                                                                                                                                                                                                                    callSite9 = callSite10;
                                                                                                                                                                                                                                                    toggleOption10 = this.K;
                                                                                                                                                                                                                                                    if (callSite == null) break block118;
                                                                                                                                                                                                                                                
                                                                                                                                                                                                                                                    {
                                                                                                                                                                                                                                                        if (!toggleOption10.a().booleanValue()) break block119;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    bl14 = this.R.a();
                                                                                                                                                                                                                                                    break block164;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                toggleOption10 = HUD.x.M;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            bl14 = toggleOption10.a();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        Object[] objectArray = new Object[3];
                                                                                                                                                                                                                                        objectArray[2] = (boolean)bl14;
                                                                                                                                                                                                                                        objectArray[1] = callSite9;
                                                                                                                                                                                                                                        objectArray[0] = l5;
                                                                                                                                                                                                                                        d4 = clientAccessor2310.e(objectArray);
                                                                                                                                                                                                                                        Object[] objectArray3 = new Object[1];
                                                                                                                                                                                                                                        objectArray3[0] = l6;
                                                                                                                                                                                                                                        n3 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6053241754585359241L, (long)l2) + nArray[0];
                                                                                                                                                                                                                                        
                                                                                                                                                                                                                                        Object[] objectArray4 = new Object[1];
                                                                                                                                                                                                                                        objectArray4[0] = l3;
                                                                                                                                                                                                                                        clientAccessor239 = ClientAccessor23.a(objectArray4);
                                                                                                                                                                                                                                        toggleOption9 = this.K;
                                                                                                                                                                                                                                        if (callSite == null) break block120;
                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                        {
                                                                                                                                                                                                                                            if (!toggleOption9.a().booleanValue()) break block121;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        bl13 = this.R.a();
                                                                                                                                                                                                                                        break block165;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    toggleOption9 = HUD.x.M;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                bl13 = toggleOption9.a();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            
                                                                                                                                                                                                                            Object[] objectArray = new Object[2];
                                                                                                                                                                                                                            objectArray[1] = l;
                                                                                                                                                                                                                            objectArray[0] = (boolean)bl13;
                                                                                                                                                                                                                            d9 = clientAccessor239.g(objectArray);
                                                                                                                                                                                                                            binds2 = this;
                                                                                                                                                                                                                            if (callSite == null) break block122;
                                                                                                                                                                                                                        
                                                                                                                                                                                                                            {
                                                                                                                                                                                                                                if (!binds2.K.a().booleanValue()) break block123;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            binds2 = this;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        d8 = binds2.S.a(new Object[0]);
                                                                                                                                                                                                                        break block166;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    d8 = HUD.x.O.a(new Object[0]);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                n2 = (int)(d9 + d8);
                                                                                                                                                                                                                
                                                                                                                                                                                                                bl11 = HUD.x.ac.a();
                                                                                                                                                                                                                if (callSite == null) break block124;
                                                                                                                                                                                                            
                                                                                                                                                                                                                {
                                                                                                                                                                                                                    if (!bl11) break block125;
                                                                                                                                                                                                                    bl12 = this.y.a();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (bl12 && HUD.x.aa.a().booleanValue()) {
                                                                                                                                                                                                                    Object[] objectArray = new Object[1];
                                                                                                                                                                                                                    objectArray[0] = l7;
                                                                                                                                                                                                                    Object[] objectArray5 = new Object[1];
                                                                                                                                                                                                                    objectArray5[0] = l11;
                                                                                                                                                                                                                    Object[] objectArray6 = new Object[7];
                                                                                                                                                                                                                    objectArray6[6] = l10;
                                                                                                                                                                                                                    objectArray6[5] = Float.valueOf(1.0f);
                                                                                                                                                                                                                    objectArray6[4] = ISO88591CryptoHelper3.a.b.a(objectArray5);
                                                                                                                                                                                                                    objectArray6[3] = (double)n2;
                                                                                                                                                                                                                    objectArray6[2] = d4 + 4.0;
                                                                                                                                                                                                                    objectArray6[1] = (double)n3;
                                                                                                                                                                                                                    objectArray6[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6300682434913814696L, (long)l2) + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 4.0) : 0.0));
                                                                                                                                                                                                                    ClientComponent73.a.r(objectArray6);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            bl11 = this.y.a();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        
                                                                                                                                                                                                        if (callSite == null) break block126;
                                                                                                                                                                                                    
                                                                                                                                                                                                        {
                                                                                                                                                                                                            if (!bl11) break block127;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        bl11 = HUD.x.aa.a();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    
                                                                                                                                                                                                    if (!bl11) break block127;
                                                                                                                                                                                                
                                                                                                                                                                                                    {
                                                                                                                                                                                                        Object[] objectArray = new Object[1];
                                                                                                                                                                                                        objectArray[0] = l7;
                                                                                                                                                                                                        callSite8 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6300682434913814696L, (long)l2);
                                                                                                                                                                                                        if (!bl) break block128;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    object6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 4.0;
                                                                                                                                                                                                    break block167;
                                                                                                                                                                                                }
                                                                                                                                                                                                object6 = 0.0;
                                                                                                                                                                                            }
                                                                                                                                                                                            Object[] objectArray = new Object[6];
                                                                                                                                                                                            objectArray[5] = HUD.x.ab.a(new Object[0]);
                                                                                                                                                                                            objectArray[4] = (double)n2;
                                                                                                                                                                                            objectArray[3] = d4 + 4.0;
                                                                                                                                                                                            objectArray[2] = (double)n3;
                                                                                                                                                                                            objectArray[1] = l9;
                                                                                                                                                                                            objectArray[0] = (double)(callSite8 + object6);
                                                                                                                                                                                            FloatState5.g(objectArray);
                                                                                                                                                                                        }
                                                                                                                                                                                        
                                                                                                                                                                                        Object[] objectArray = new Object[1];
                                                                                                                                                                                        objectArray[0] = l3;
                                                                                                                                                                                        clientAccessor238 = ClientAccessor23.a(objectArray);
                                                                                                                                                                                        Object[] objectArray7 = new Object[2];
                                                                                                                                                                                        objectArray7[1] = l8;
                                                                                                                                                                                        objectArray7[0] = module;
                                                                                                                                                                                        callSite6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6236668797635956114L, (long)l2);
                                                                                                                                                                                        Object[] objectArray8 = new Object[1];
                                                                                                                                                                                        objectArray8[0] = l7;
                                                                                                                                                                                        callSite7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-6300682434913814696L, (long)l2);
                                                                                                                                                                                        d7 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 2.0) : 2.0;
                                                                                                                                                                                    
                                                                                                                                                                                        
                                                                                                                                                                                        v51 = callSite7 + d7;
                                                                                                                                                                                        Object[] objectArray = new Object[1];
                                                                                                                                                                                        objectArray[0] = l6;
                                                                                                                                                                                        v53 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6053241754585359241L, (long)l2) + (double)nArray[0];
                                                                                                                                                                                        object5 = this.K.a();
                                                                                                                                                                                        if (callSite == null) break block129;
                                                                                                                                                                                        if (!object5) break block130;
                                                                                                                                                                                    
                                                                                                                                                                                        object5 = callSite2;
                                                                                                                                                                                    }
                                                                                                                                                                                    
                                                                                                                                                                                    if (!object5) break block131;
                                                                                                                                                                                    stringState95 = this.O.a(new Object[0]);
                                                                                                                                                                                    break block132;
                                                                                                                                                                                
                                                                                                                                                                                }
                                                                                                                                                                                stringState95 = this.L.a(new Object[0]);
                                                                                                                                                                                break block132;
                                                                                                                                                                            }
                                                                                                                                                                            stringState95 = HUD.x.J.a(new Object[0]);
                                                                                                                                                                        }
                                                                                                                                                                        
                                                                                                                                                                        toggleOption8 = this.K;
                                                                                                                                                                        if (callSite == null) break block133;
                                                                                                                                                                    
                                                                                                                                                                        {
                                                                                                                                                                            if (!toggleOption8.a().booleanValue()) break block134;
                                                                                                                                                                        }
                                                                                                                                                                        bl10 = this.R.a();
                                                                                                                                                                        break block168;
                                                                                                                                                                    }
                                                                                                                                                                    toggleOption8 = HUD.x.M;
                                                                                                                                                                }
                                                                                                                                                                bl10 = toggleOption8.a();
                                                                                                                                                            }
                                                                                                                                                            bl4 = bl10;
                                                                                                                                                            stringState92 = stringState95;
                                                                                                                                                            var31_25 = v53;
                                                                                                                                                            var33_26 = v51;
                                                                                                                                                            object = callSite6;
                                                                                                                                                            
                                                                                                                                                            Object[] objectArray = new Object[6];
                                                                                                                                                            objectArray[5] = bl4;
                                                                                                                                                            objectArray[4] = stringState92;
                                                                                                                                                            objectArray[3] = (double)var31_25;
                                                                                                                                                            objectArray[2] = (double)var33_26;
                                                                                                                                                            objectArray[1] = object;
                                                                                                                                                            objectArray[0] = l4;
                                                                                                                                                            clientAccessor238.i(objectArray);
                                                                                                                                                            if (module.i.toString().isEmpty()) break block135;
                                                                                                                                                        
                                                                                                                                                            {
                                                                                                                                                                Object[] objectArray = new Object[1];
                                                                                                                                                                objectArray[0] = l3;
                                                                                                                                                                clientAccessor236 = ClientAccessor23.a(objectArray);
                                                                                                                                                                string5 = "[";
                                                                                                                                                                Object[] objectArray9 = new Object[1];
                                                                                                                                                                objectArray9[0] = l7;
                                                                                                                                                                callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-6300682434913814696L, (long)l2);
                                                                                                                                                                d6 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 2.0) : 2.0;
                                                                                                                                                            }
                                                                                                                                                            
                                                                                                                                                            v71 = callSite5 + d6;
                                                                                                                                                            Object[] objectArray = new Object[1];
                                                                                                                                                            objectArray[0] = l3;
                                                                                                                                                            clientAccessor237 = ClientAccessor23.a(objectArray);
                                                                                                                                                            Object[] objectArray10 = new Object[2];
                                                                                                                                                            objectArray10[1] = l8;
                                                                                                                                                            objectArray10[0] = module;
                                                                                                                                                            string6 = (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)-6236668797635956114L, (long)l2)) + " ";
                                                                                                                                                            toggleOption7 = this.K;
                                                                                                                                                            if (callSite == null) break block136;
                                                                                                                                                        
                                                                                                                                                            {
                                                                                                                                                                if (!toggleOption7.a().booleanValue()) break block137;
                                                                                                                                                            }
                                                                                                                                                            bl9 = this.R.a();
                                                                                                                                                            break block169;
                                                                                                                                                        }
                                                                                                                                                        toggleOption7 = HUD.x.M;
                                                                                                                                                    }
                                                                                                                                                    bl9 = toggleOption7.a();
                                                                                                                                                }
                                                                                                                                                
                                                                                                                                                Object[] objectArray = new Object[3];
                                                                                                                                                objectArray[2] = (boolean)bl9;
                                                                                                                                                objectArray[1] = string6;
                                                                                                                                                objectArray[0] = l5;
                                                                                                                                                v81 = v71 + clientAccessor237.e(objectArray);
                                                                                                                                                Object[] objectArray11 = new Object[1];
                                                                                                                                                objectArray11[0] = l6;
                                                                                                                                                v83 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-6053241754585359241L, (long)l2) + (double)nArray[0];
                                                                                                                                                object4 = this.K.a();
                                                                                                                                                if (callSite == null) break block138;
                                                                                                                                                if (!object4) break block139;
                                                                                                                                            
                                                                                                                                                object4 = callSite2;
                                                                                                                                            }
                                                                                                                                            
                                                                                                                                            if (!object4) break block140;
                                                                                                                                            stringState94 = this.Q.a(new Object[0]);
                                                                                                                                            break block141;
                                                                                                                                        
                                                                                                                                        }
                                                                                                                                        stringState94 = this.N.a(new Object[0]);
                                                                                                                                        break block141;
                                                                                                                                    }
                                                                                                                                    stringState94 = HUD.x.L.a(new Object[0]);
                                                                                                                                }
                                                                                                                                
                                                                                                                                toggleOption6 = this.K;
                                                                                                                                if (callSite == null) break block142;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (!toggleOption6.a().booleanValue()) break block143;
                                                                                                                                }
                                                                                                                                bl8 = this.R.a();
                                                                                                                                break block170;
                                                                                                                            }
                                                                                                                            toggleOption6 = HUD.x.M;
                                                                                                                        }
                                                                                                                        bl8 = toggleOption6.a();
                                                                                                                    }
                                                                                                                    bl4 = bl8;
                                                                                                                    stringState92 = stringState94;
                                                                                                                    var31_25 = v83;
                                                                                                                    var33_26 = v81;
                                                                                                                    object = string5;
                                                                                                                    
                                                                                                                    Object[] objectArray = new Object[6];
                                                                                                                    objectArray[5] = bl4;
                                                                                                                    objectArray[4] = stringState92;
                                                                                                                    objectArray[3] = (double)var31_25;
                                                                                                                    objectArray[2] = (double)var33_26;
                                                                                                                    objectArray[1] = object;
                                                                                                                    objectArray[0] = l4;
                                                                                                                    clientAccessor236.i(objectArray);
                                                                                                                    Object[] objectArray12 = new Object[1];
                                                                                                                    objectArray12[0] = l3;
                                                                                                                    clientAccessor234 = ClientAccessor23.a(objectArray12);
                                                                                                                    string3 = module.i.toString();
                                                                                                                    Object[] objectArray13 = new Object[1];
                                                                                                                    objectArray13[0] = l7;
                                                                                                                    callSite4 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)-6300682434913814696L, (long)l2);
                                                                                                                    d5 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 2.0) : 2.0;
                                                                                                                
                                                                                                                    
                                                                                                                    v100 = callSite4 + d5;
                                                                                                                    Object[] objectArray = new Object[1];
                                                                                                                    objectArray[0] = l3;
                                                                                                                    clientAccessor235 = ClientAccessor23.a(objectArray);
                                                                                                                    Object[] objectArray14 = new Object[2];
                                                                                                                    objectArray14[1] = l8;
                                                                                                                    objectArray14[0] = module;
                                                                                                                    string4 = (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-6236668797635956114L, (long)l2)) + " [";
                                                                                                                    toggleOption5 = this.K;
                                                                                                                    if (callSite == null) break block144;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (!toggleOption5.a().booleanValue()) break block145;
                                                                                                                    }
                                                                                                                    bl7 = this.R.a();
                                                                                                                    break block171;
                                                                                                                }
                                                                                                                toggleOption5 = HUD.x.M;
                                                                                                            }
                                                                                                            bl7 = toggleOption5.a();
                                                                                                        }
                                                                                                        
                                                                                                        Object[] objectArray = new Object[3];
                                                                                                        objectArray[2] = (boolean)bl7;
                                                                                                        objectArray[1] = string4;
                                                                                                        objectArray[0] = l5;
                                                                                                        v110 = v100 + clientAccessor235.e(objectArray);
                                                                                                        Object[] objectArray15 = new Object[1];
                                                                                                        objectArray15[0] = l6;
                                                                                                        v112 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)-6053241754585359241L, (long)l2) + (double)nArray[0];
                                                                                                        object3 = this.K.a();
                                                                                                        if (callSite == null) break block146;
                                                                                                        if (!object3) break block147;
                                                                                                    
                                                                                                        object3 = callSite2;
                                                                                                    }
                                                                                                    
                                                                                                    if (!object3) break block148;
                                                                                                    stringState93 = this.P.a(new Object[0]);
                                                                                                    break block149;
                                                                                                
                                                                                                }
                                                                                                stringState93 = this.M.a(new Object[0]);
                                                                                                break block149;
                                                                                            }
                                                                                            stringState93 = HUD.x.K.a(new Object[0]);
                                                                                        }
                                                                                        
                                                                                        toggleOption4 = this.K;
                                                                                        if (callSite == null) break block150;
                                                                                    
                                                                                        {
                                                                                            if (!toggleOption4.a().booleanValue()) break block151;
                                                                                        }
                                                                                        bl6 = this.R.a();
                                                                                        break block172;
                                                                                    }
                                                                                    toggleOption4 = HUD.x.M;
                                                                                }
                                                                                bl6 = toggleOption4.a();
                                                                            }
                                                                            bl4 = bl6;
                                                                            stringState92 = stringState93;
                                                                            var31_25 = v112;
                                                                            var33_26 = v110;
                                                                            object = string3;
                                                                            
                                                                            Object[] objectArray = new Object[6];
                                                                            objectArray[5] = bl4;
                                                                            objectArray[4] = stringState92;
                                                                            objectArray[3] = (double)var31_25;
                                                                            objectArray[2] = (double)var33_26;
                                                                            objectArray[1] = object;
                                                                            objectArray[0] = l4;
                                                                            clientAccessor234.i(objectArray);
                                                                            Object[] objectArray16 = new Object[1];
                                                                            objectArray16[0] = l3;
                                                                            clientAccessor232 = ClientAccessor23.a(objectArray16);
                                                                            string = "]";
                                                                            Object[] objectArray17 = new Object[1];
                                                                            objectArray17[0] = l7;
                                                                            callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-6300682434913814696L, (long)l2);
                                                                            d3 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6064217935791095057L, (long)l2) - d4 - 2.0) : 2.0;
                                                                        
                                                                            
                                                                            v129 = callSite3 + d3;
                                                                            Object[] objectArray = new Object[1];
                                                                            objectArray[0] = l3;
                                                                            clientAccessor233 = ClientAccessor23.a(objectArray);
                                                                            Object[] objectArray18 = new Object[2];
                                                                            objectArray18[1] = l8;
                                                                            objectArray18[0] = module;
                                                                            string2 = (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray18, (long)-6236668797635956114L, (long)l2)) + " [" + module.i.toString();
                                                                            toggleOption3 = this.K;
                                                                            if (callSite == null) break block152;
                                                                        
                                                                            {
                                                                                if (!toggleOption3.a().booleanValue()) break block153;
                                                                            }
                                                                            bl5 = this.R.a();
                                                                            break block173;
                                                                        }
                                                                        toggleOption3 = HUD.x.M;
                                                                    }
                                                                    bl5 = toggleOption3.a();
                                                                }
                                                                
                                                                Object[] objectArray = new Object[3];
                                                                objectArray[2] = (boolean)bl5;
                                                                objectArray[1] = string2;
                                                                objectArray[0] = l5;
                                                                v139 = v129 + clientAccessor233.e(objectArray);
                                                                Object[] objectArray19 = new Object[1];
                                                                objectArray19[0] = l6;
                                                                v141 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray19, (long)-6053241754585359241L, (long)l2) + (double)nArray[0];
                                                                object2 = this.K.a();
                                                                if (callSite == null) break block154;
                                                                if (!object2) break block155;
                                                            
                                                                object2 = callSite2;
                                                            }
                                                            
                                                            if (!object2) break block156;
                                                            stringState9 = this.Q.a(new Object[0]);
                                                            break block157;
                                                        
                                                        }
                                                        stringState9 = this.N.a(new Object[0]);
                                                        break block157;
                                                    }
                                                    stringState9 = HUD.x.L.a(new Object[0]);
                                                }
                                                
                                                toggleOption2 = this.K;
                                                if (callSite == null) break block158;
                                            
                                                {
                                                    if (!toggleOption2.a().booleanValue()) break block159;
                                                }
                                                bl3 = this.R.a();
                                                break block174;
                                            }
                                            toggleOption2 = HUD.x.M;
                                        }
                                        bl3 = toggleOption2.a();
                                    }
                                    bl4 = bl3;
                                    stringState92 = stringState9;
                                    var31_25 = v141;
                                    var33_26 = v139;
                                    object = string;
                                    Object[] objectArray = new Object[6];
                                    objectArray[5] = bl4;
                                    objectArray[4] = stringState92;
                                    objectArray[3] = (double)var31_25;
                                    objectArray[2] = (double)var33_26;
                                    objectArray[1] = object;
                                    objectArray[0] = l4;
                                    clientAccessor232.i(objectArray);
                                }
                                
                                int n4 = 0;
                                int[] nArray3 = nArray;
                                n = nArray[0];
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l3;
                                clientAccessor23 = ClientAccessor23.a(objectArray);
                                toggleOption = this.K;
                                if (callSite == null) break block160;
                            
                                {
                                    if (!toggleOption.a().booleanValue()) break block161;
                                }
                                bl2 = this.R.a();
                                break block175;
                            }
                            toggleOption = HUD.x.M;
                        }
                        bl2 = toggleOption.a();
                    }
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l;
                    objectArray[0] = (boolean)bl2;
                    d2 = clientAccessor23.g(objectArray);
                    binds = this;
                    if (callSite == null) break block162;
                
                    {
                        if (!binds.K.a().booleanValue()) break block163;
                    }
                    binds = this;
                }
                d = binds.S.a(new Object[0]);
                break block176;
            }
            d = HUD.x.O.a(new Object[0]);
        }
        nArray3[n4] = n + (int)(d2 + d);
        nArray2[0] = nArray2[0] + 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ double lambda$onRender$3(boolean bl, Module module) {
        Boolean bl2;
        CallSite callSite;
        ClientAccessor23 clientAccessor23;
        double d;
        long l;
        block19: {
            ToggleOption toggleOption;
            block16: {
                block17: {
                    CallSite callSite2;
                    long l2;
                    long l3;
                    long l4;
                    block13: {
                        Boolean bl3;
                        CallSite callSite3;
                        ClientAccessor23 clientAccessor232;
                        block18: {
                            ToggleOption toggleOption2;
                            block14: {
                                block15: {
                                    long l5 = l4 = V ^ 0x1A85CD4DEBF7L;
                                    l3 = l5 ^ 0x23B32BC9E305L;
                                    l2 = l5 ^ 0x6B33510F7D7BL;
                                    l = l5 ^ 0x299C2F81C63EL;
                                    callSite2 = ZkmStringPool.a("r", (long)4492747318257624156L, (long)l4);
                                    
                                    if (!bl) break block13;
                                
                                    {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l2;
                                        clientAccessor232 = ClientAccessor23.a(objectArray);
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = module;
                                        objectArray2[0] = l3;
                                        callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4484749529465533111L, (long)l4);
                                        toggleOption2 = this.K;
                                        if (callSite2 == null) break block14;
                                        if (!toggleOption2.a().booleanValue()) break block15;
                                    }
                                    bl3 = this.R.a();
                                    break block18;
                                }
                                toggleOption2 = HUD.x.M;
                            }
                            bl3 = toggleOption2.a();
                        }
                        Object[] objectArray = new Object[3];
                        objectArray[2] = (boolean)bl3;
                        objectArray[1] = callSite3;
                        objectArray[0] = l;
                        d = -clientAccessor232.e(objectArray);
                        return d;
                    }
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    clientAccessor23 = ClientAccessor23.a(objectArray);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = module;
                    objectArray3[0] = l3;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4484749529465533111L, (long)l4);
                    toggleOption = this.K;
                    if (callSite2 == null) break block16;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block17;
                    }
                    bl2 = this.R.a();
                    break block19;
                }
                toggleOption = HUD.x.M;
            }
            bl2 = toggleOption.a();
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)bl2;
        objectArray[1] = callSite;
        objectArray[0] = l;
        d = clientAccessor23.e(objectArray);
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ double lambda$onRender$2(Module module) {
        Boolean bl;
        CallSite callSite;
        ClientAccessor23 clientAccessor23;
        long l;
        block7: {
            ToggleOption toggleOption;
            block5: {
                block6: {
                    long l2;
                    long l3 = l2 = V ^ 0x3F827E86C42BL;
                    long l4 = l3 ^ 0x6B49802CCD9L;
                    long l5 = l3 ^ 0x4E34E2C452A7L;
                    l = l3 ^ 0xC9B9C4AE9E2L;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)1262508618735848320L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    clientAccessor23 = ClientAccessor23.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = module;
                    objectArray2[0] = l4;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)1288349348797586795L, (long)l2);
                    toggleOption = this.K;
                    if (callSite2 == null) break block5;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block6;
                    }
                    bl = this.R.a();
                    break block7;
                }
                toggleOption = HUD.x.M;
            }
            bl = toggleOption.a();
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)bl;
        objectArray[1] = callSite;
        objectArray[0] = l;
        return clientAccessor23.e(objectArray);
    }

    private static /* synthetic */ boolean lambda$onRender$1(Module module) {
        Object object;
        block2: {
            block3: {
                long l = V ^ 0x2D06ACC5E484L;
                CallSite callSite = ZkmStringPool.a("r", (long)3542721445813398319L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)3987069115265556066L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    private static /* synthetic */ boolean lambda$onRender$0(Module module) {
        long l = V ^ 0x6ECDC7401DA4L;
        long l2 = l ^ 0x7DA31EAA9DFBL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return module.i.a(objectArray);
    }

    static {
        V = 47767936421930L;
        Y = new HashMap(13);
        T = new Binds();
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

