/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 */
package dev.boze.client.systems.modules.hud;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.AddonModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent63;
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
import dev.boze.client.utils.state.BooleanState5;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState3;
import dev.boze.client.utils.state.StringState9;
import java.io.PrintStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ArrayList
extends Scale {
    private final ToggleOption K;
    private final ToggleOption L;
    public final ToggleOption M;
    private final SliderOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ClientColorBindingImpl S;
    private final ToggleOption T;
    private final SliderOption U;
    public static final ArrayList V;
    public final HashMap W;
    public final HashMap X;
    public float Y;
    private static final long Z;
    private static final Map kb;

    public ArrayList() {
        long l;
        long l2 = l = Z ^ 0x177B9DD94B73L;
        long l3 = l2 ^ 0x4ABD866B55E8L;
        long l4 = l2 ^ 0x33E45DC4CE3DL;
        long l5 = l2 ^ 0xA773646D6CBL;
        long l6 = l2 ^ 0x2C7BD768582BL;
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 32);
        int n3 = (int)(l6 << 48 >>> 48);
        long l7 = l2 ^ 0xAFD62AC2274L;
        super("ArrayList", "Shows a list of enabled modules", HudGraphMode.Hud, 0.0, 0.0, (short)n, 2, n2, 40.0, (short)n3, 40.0);
        this.K = new ToggleOption("OnlyBound", false, "Only show modules with binds");
        this.L = new ToggleOption("Addons", true, "Show addon modules in the arraylist");
        this.M = new ToggleOption("Animations", false, "Enables animations\nNote: For this to work, ArrayList has to be on one side of the screen");
        this.N = new SliderOption("Duration", 0.25, 0.1, 5.0, 0.1, "Animation duration in seconds", this.M::a);
        this.O = new ToggleOption("Brackets", true, "Show brackets around module info");
        this.P = new ToggleOption("Custom", false, "Use custom theme settings");
        this.Q = new ClientColorBindingImpl(l3, "Text", ISO88591CryptoHelper3.j, "Text color", (OptionBase)this.P);
        this.R = new ClientColorBindingImpl(l3, "Info", ISO88591CryptoHelper3.a, "Bind color", (OptionBase)this.P);
        this.S = new ClientColorBindingImpl(l3, "Brackets", ISO88591CryptoHelper3.O, "Info color", (OptionBase)this.P);
        this.T = new ToggleOption("Shadow", false, l5, "Text shadow", (OptionBase)this.P);
        this.U = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l7, this.P);
        this.W = new HashMap();
        this.X = new HashMap();
        this.Y = 0.0f;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-3920071489031701507L, (long)l);
    }

    private String d(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        l = Z ^ l;
        
        string = this.O.a() != false ? "[" : "";
    
        return string;
    }

    private String e(Object[] objectArray) {
        String string;
        long l = (Long)objectArray[0];
        l = Z ^ l;
        
        string = this.O.a() != false ? "]" : "";
    
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block19: {
            boolean bl;
            CallSite callSite;
            long l = Z ^ 0x2F1BDC0B9269L;
            long l2 = l ^ 0x44D638B834C1L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)1191562195774048908L, (long)l);
            
            if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                return;
            }
        
            
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1410438880094599695L, (long)l);
        
            {
                if (callSite == false) break block19;
            }
            boolean bl2 = this.M.a();
            
            
            if (!bl2) break block19;
        
            bl = this.L.a();
        
            if (bl) {
                for (AddonModule addonModule : BozeInstance.INSTANCE.getModules()) {
                    block20: {
                        Boolean bl3;
                        
                        bl3 = this.X.getOrDefault(addonModule, addonModule.getState());
                    
                        {
                            if (bl3.booleanValue() == addonModule.getState()) break block20;
                        }
                        this.W.put(new StringState3(addonModule.getTitle(), l2, addonModule.getArrayListInfo(), addonModule.getState()), System.currentTimeMillis());
                    }
                    this.X.put(addonModule, addonModule.getState());
                }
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
    @Override
    public void b(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (GuiGraphicsExtractor)var1_1[1];
        var5_4 = var2_2 ^ 121133405033123L;
        var8_5 = this.W.entrySet().iterator();
        var7_6 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
        while (var8_5.hasNext()) {
            var9_7 = var8_5.next();
            var10_8 = (Long)var9_7.getValue();
            var12_10 = System.currentTimeMillis();
            var14_12 = var12_10 - var10_8;
            
            cfr_temp_0 = (double)var14_12 - this.N.a(new Object[0]) * 1000.0;
            v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        
            {
                if (v0 <= 0) continue;
            }
            var8_5.remove();
        }
        var9_7 = new int[]{0};
        var10_9 = new int[]{1};
        
        v3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
    
        {
            if (v3 == true) ** GOTO lbl-1000
            ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 2) goto lbl-1000
        }
lbl-1000:
        // 2 sources

        {
            v8 = true;
            ** GOTO lbl46
        }
lbl-1000:
        // 1 sources

        {
            v8 = false;
        }
lbl46:
        // 2 sources

        var11_13 = v8;
        
        v9 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
    
        {
            if (v9 == 2) ** GOTO lbl-1000
            ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 4) goto lbl-1000
        }
lbl-1000:
        // 2 sources

        {
            v14 = true;
            ** GOTO lbl66
        }
lbl-1000:
        // 1 sources

        {
            v14 = false;
        }
lbl66:
        // 2 sources

        var12_11 = v14;
        v15 = new Object[1];
        v15[0] = var5_4;
        var13_14 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-9000090771742045388L, (long)var2_2).stream().filter((Predicate<StringState3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender$0(dev.boze.client.utils.state.StringState3 ), (Ldev/boze/client/utils/state/StringState3;)Z)((ArrayList)this)).collect(Collectors.toList());
        
        this.Y = (float)var13_14.stream().mapToDouble((ToDoubleFunction<StringState3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$1(dev.boze.client.utils.state.StringState3 ), (Ldev/boze/client/utils/state/StringState3;)D)((ArrayList)this)).max().orElse(0.0);
        v16 = new Object[1];
        v16[0] = (double)this.Y;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-9086459215521021660L, (long)var2_2);
        var17_15 = var11_13;
        var16_16 = this;
        var21_17 = var10_9;
        var20_18 = var12_11;
        var19_19 = var9_7;
        var18_20 = this;
        var13_14.stream().sorted(Comparator.comparingDouble((ToDoubleFunction<StringState3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$2(boolean dev.boze.client.utils.state.StringState3 ), (Ldev/boze/client/utils/state/StringState3;)D)((ArrayList)var16_16, (boolean)var17_15))).forEach((Consumer<StringState3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onRender$3(int[] boolean int[] dev.boze.client.utils.state.StringState3 ), (Ldev/boze/client/utils/state/StringState3;)V)((ArrayList)var18_20, (int[])var19_19, (boolean)var20_18, (int[])var21_17));
        v17 = new Object[1];
        v17[0] = (double)var9_7[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-8998889138698315926L, (long)var2_2);
        if (var2_2 < 0L) return;
        if (ZkmStringPool.a("r", (long)-9050990776155940372L, (long)var2_2) == false) return;
        ZkmStringPool.a("r", (Object)"s2tMYb", (long)-9208003910465785498L, (long)var2_2);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    private java.util.ArrayList a(Object[] objectArray) {
        boolean bl;
        java.util.ArrayList<StringState3> arrayList;
        long l;
        long l2;
        block9: {
            block10: {
                l2 = (Long)objectArray[0];
                l = (l2 = Z ^ l2) ^ 0x233B82B3F26CL;
                arrayList = new java.util.ArrayList<StringState3>();
                CallSite callSite = ZkmStringPool.a("r", (long)-3016250196751397855L, (long)l2);
                ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2975421251604397101L, (long)l2))).a.stream().filter(Module::q).filter(module -> {
                    boolean bl;
                    long l = Z ^ 0x5DB3C8A73AD2L;
                    long l2 = l ^ 0x4D221CBBEDC3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5174014572049653193L, (long)l);
                    
                    bl = this.K.a();
                    if (callSite == null) return bl;
                
                    {
                        if (!bl) return true;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l2;
                        if (!module.i.a(objectArray)) return false;
                    }
                    return true;
                }).filter(module -> {
                    HudGraphMode hudGraphMode;
                    HudGraphMode hudGraphMode2;
                    long l;
                    block7: {
                        l = Z ^ 0x23E86E53E62EL;
                        CallSite callSite = ZkmStringPool.a("r", (long)7263826207576030923L, (long)l);
                        
                        hudGraphMode2 = module.g;
                        hudGraphMode = HudGraphMode.Hud;
                        if (callSite == null) break block7;
                    
                        {
                            if (hudGraphMode2 == hudGraphMode) return false;
                        }
                        hudGraphMode2 = module.g;
                        hudGraphMode = HudGraphMode.Graph;
                    }
                    
                    if (hudGraphMode2 == hudGraphMode) return false;
                    return true;
                
                }).map(module -> {
                    long l;
                    long l2 = l = Z ^ 0x201563716FCEL;
                    long l3 = l2 ^ 0x624CD3E45463L;
                    long l4 = l2 ^ 0x4BD887C2C966L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l3;
                    return new StringState3((String)((Object)ZkmStringPool.a("\u00fd", (Object)module, (long)-1179629098077045311L, (long)l)), l4, (String)((Object)ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray, (long)-1402784678886751983L, (long)l)), (boolean)ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-1281857114489567320L, (long)l));
                }).forEach(arrayList::add);
                CallSite callSite2 = callSite;
                
                bl = this.L.a();
                if (callSite2 == null) break block9;
            
                {
                    if (!bl) break block10;
                }
                BozeInstance.INSTANCE.getModules().stream().filter(AddonModule::isVisible).map(addonModule -> {
                    long l = Z ^ 0x7F5CB4D7EBFCL;
                    long l2 = l ^ 0x149150644D54L;
                    return new StringState3(addonModule.getTitle(), l2, addonModule.getArrayListInfo(), addonModule.getState());
                }).forEach(arrayList::add);
            }
            
            bl = arrayList.isEmpty();
        
        }
        
        if (!bl) return arrayList;
        arrayList.add(new StringState3("HudEditor", l, "", true));
        return arrayList;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        String string;
        block5: {
            StringState3 stringState3;
            block6: {
                stringState3 = (StringState3)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = l = Z ^ l;
                long l3 = l2 ^ 0x9FEAEAF8DC6L;
                long l4 = l2 ^ 0x1209601D6590L;
                CallSite callSite = ZkmStringPool.a("r", (long)5855822482117479233L, (long)l);
                
                string = stringState3.b;
                if (callSite == null) break block5;
            
                {
                    if (string.isEmpty()) break block6;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l3;
                return stringState3.a + " " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)5914804818225146933L, (long)l)) + stringState3.b + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)5916985474383602675L, (long)l));
            }
            string = stringState3.a;
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$3(int[] nArray, boolean bl, int[] nArray2, StringState3 stringState3) {
        block184: {
            int n;
            block185: {
                ToggleOption toggleOption;
                StringState9 stringState9;
                ArrayList arrayList;
                reference v162;
                reference v160;
                Boolean bl2;
                ToggleOption toggleOption2;
                String string;
                ClientAccessor23 clientAccessor23;
                reference v150;
                double d;
                CallSite callSite;
                CallSite callSite2;
                ClientAccessor23 clientAccessor232;
                ToggleOption toggleOption3;
                StringState9 stringState92;
                ArrayList arrayList2;
                reference v130;
                reference v128;
                Boolean bl3;
                ToggleOption toggleOption4;
                String string2;
                ClientAccessor23 clientAccessor233;
                reference v118;
                double d2;
                reference v116;
                double d3;
                CallSite callSite3;
                String string3;
                ClientAccessor23 clientAccessor234;
                Object object;
                reference var35_37;
                reference var33_36;
                StringState9 stringState93;
                boolean bl4;
                double d4;
                double d5;
                long l;
                long l2;
                long l3;
                long l4;
                long l5;
                long l6;
                long l7;
                long l8;
                block186: {
                    ToggleOption toggleOption5;
                    StringState9 stringState94;
                    ArrayList arrayList3;
                    reference v99;
                    reference v97;
                    Boolean bl5;
                    ToggleOption toggleOption6;
                    String string4;
                    ClientAccessor23 clientAccessor235;
                    reference v88;
                    Boolean bl6;
                    StringState9 stringState95;
                    reference v70;
                    reference v68;
                    String string5;
                    ClientAccessor23 clientAccessor236;
                    CallSite callSite4;
                    block192: {
                        ToggleOption toggleOption7;
                        block182: {
                            block183: {
                                block191: {
                                    block181: {
                                        ArrayList arrayList4;
                                        block180: {
                                            double d6;
                                            reference v64;
                                            block179: {
                                                block177: {
                                                    String string6;
                                                    PrintStream printStream;
                                                    int n2;
                                                    long l9;
                                                    block178: {
                                                        block176: {
                                                            block174: {
                                                                block175: {
                                                                    double d7;
                                                                    double d8;
                                                                    block172: {
                                                                        Object object2;
                                                                        CallSite callSite5;
                                                                        int n3;
                                                                        long l10;
                                                                        block190: {
                                                                            block173: {
                                                                                boolean bl7;
                                                                                block171: {
                                                                                    block169: {
                                                                                        block170: {
                                                                                            boolean bl8;
                                                                                            Double d9;
                                                                                            double d10;
                                                                                            long l11;
                                                                                            block189: {
                                                                                                block168: {
                                                                                                    ArrayList arrayList5;
                                                                                                    block167: {
                                                                                                        Boolean bl9;
                                                                                                        ClientAccessor23 clientAccessor237;
                                                                                                        long l12;
                                                                                                        block188: {
                                                                                                            ToggleOption toggleOption8;
                                                                                                            block165: {
                                                                                                                block166: {
                                                                                                                    Boolean bl10;
                                                                                                                    CallSite callSite6;
                                                                                                                    ClientAccessor23 clientAccessor238;
                                                                                                                    block187: {
                                                                                                                        ToggleOption toggleOption9;
                                                                                                                        block163: {
                                                                                                                            block164: {
                                                                                                                                long l13 = l8 = Z ^ 0x6CC7AE820C36L;
                                                                                                                                l9 = l13 ^ 0x7A91F28E3779L;
                                                                                                                                l10 = l13 ^ 0x31F1796E9369L;
                                                                                                                                l7 = l13 ^ 0x5394867996D4L;
                                                                                                                                l6 = l13 ^ 0x22780985254L;
                                                                                                                                l5 = l13 ^ 0x1E8E3F36CDF4L;
                                                                                                                                l4 = l13 ^ 0x7624CE08DE66L;
                                                                                                                                l3 = l13 ^ 0x5B30B7500777L;
                                                                                                                                l11 = l13 ^ 0x6D0DA3F9B289L;
                                                                                                                                l2 = l13 ^ 0x19D04E2ABA02L;
                                                                                                                                long l14 = l13 ^ 0x2357F52058F6L;
                                                                                                                                l = l13 ^ 0x5C2141B876B1L;
                                                                                                                                l12 = l13 ^ 0x27A191EE4180L;
                                                                                                                                Object[] objectArray = new Object[2];
                                                                                                                                objectArray[1] = l14;
                                                                                                                                objectArray[0] = stringState3;
                                                                                                                                CallSite callSite7 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8192052992780221755L, (long)l8);
                                                                                                                                callSite4 = ZkmStringPool.a("r", (long)-8154325279768308525L, (long)l8);
                                                                                                                                
                                                                                                                                Object[] objectArray2 = new Object[1];
                                                                                                                                objectArray2[0] = l5;
                                                                                                                                clientAccessor238 = ClientAccessor23.a(objectArray2);
                                                                                                                                callSite6 = callSite7;
                                                                                                                                toggleOption9 = this.P;
                                                                                                                                if (callSite4 == null) break block163;
                                                                                                                            
                                                                                                                                {
                                                                                                                                    if (!toggleOption9.a().booleanValue()) break block164;
                                                                                                                                }
                                                                                                                                bl10 = this.T.a();
                                                                                                                                break block187;
                                                                                                                            }
                                                                                                                            toggleOption9 = HUD.x.M;
                                                                                                                        }
                                                                                                                        bl10 = toggleOption9.a();
                                                                                                                    }
                                                                                                                    Object[] objectArray = new Object[3];
                                                                                                                    objectArray[2] = (boolean)bl10;
                                                                                                                    objectArray[1] = callSite6;
                                                                                                                    objectArray[0] = l;
                                                                                                                    d5 = clientAccessor238.e(objectArray);
                                                                                                                    Object[] objectArray3 = new Object[1];
                                                                                                                    objectArray3[0] = l7;
                                                                                                                    n3 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8139265292052088702L, (long)l8) + nArray[0];
                                                                                                                    
                                                                                                                    Object[] objectArray4 = new Object[1];
                                                                                                                    objectArray4[0] = l5;
                                                                                                                    clientAccessor237 = ClientAccessor23.a(objectArray4);
                                                                                                                    toggleOption8 = this.P;
                                                                                                                    if (callSite4 == null) break block165;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (!toggleOption8.a().booleanValue()) break block166;
                                                                                                                    }
                                                                                                                    bl9 = this.T.a();
                                                                                                                    break block188;
                                                                                                                }
                                                                                                                toggleOption8 = HUD.x.M;
                                                                                                            }
                                                                                                            bl9 = toggleOption8.a();
                                                                                                        }
                                                                                                        
                                                                                                        Object[] objectArray = new Object[2];
                                                                                                        objectArray[1] = l12;
                                                                                                        objectArray[0] = (boolean)bl9;
                                                                                                        d10 = clientAccessor237.g(objectArray);
                                                                                                        arrayList5 = this;
                                                                                                        if (callSite4 == null) break block167;
                                                                                                    
                                                                                                        {
                                                                                                            if (!arrayList5.P.a().booleanValue()) break block168;
                                                                                                        }
                                                                                                        arrayList5 = this;
                                                                                                    }
                                                                                                    d9 = arrayList5.U.a(new Object[0]);
                                                                                                    break block189;
                                                                                                }
                                                                                                d9 = HUD.x.O.a(new Object[0]);
                                                                                            }
                                                                                            n = (int)(d10 + d9);
                                                                                            
                                                                                            bl7 = HUD.x.ac.a();
                                                                                            if (callSite4 == null) break block169;
                                                                                        
                                                                                            {
                                                                                                if (!bl7) break block170;
                                                                                                bl8 = this.y.a();
                                                                                            }
                                                                                            if (bl8 && HUD.x.aa.a().booleanValue()) {
                                                                                                Object[] objectArray = new Object[1];
                                                                                                objectArray[0] = l4;
                                                                                                Object[] objectArray5 = new Object[1];
                                                                                                objectArray5[0] = l9;
                                                                                                Object[] objectArray6 = new Object[7];
                                                                                                objectArray6[6] = l11;
                                                                                                objectArray6[5] = Float.valueOf(1.0f);
                                                                                                objectArray6[4] = ISO88591CryptoHelper3.a.b.a(objectArray5);
                                                                                                objectArray6[3] = (double)n;
                                                                                                objectArray6[2] = d5 + 4.0;
                                                                                                objectArray6[1] = (double)n3;
                                                                                                objectArray6[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8324218571842776147L, (long)l8) + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 4.0) : 0.0));
                                                                                                ClientComponent73.a.r(objectArray6);
                                                                                            }
                                                                                        }
                                                                                        bl7 = this.y.a();
                                                                                    }
                                                                                    
                                                                                    if (callSite4 == null) break block171;
                                                                                
                                                                                    {
                                                                                        if (!bl7) break block172;
                                                                                    }
                                                                                    bl7 = HUD.x.aa.a();
                                                                                }
                                                                                
                                                                                if (!bl7) break block172;
                                                                            
                                                                                {
                                                                                    Object[] objectArray = new Object[1];
                                                                                    objectArray[0] = l4;
                                                                                    callSite5 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8324218571842776147L, (long)l8);
                                                                                    if (!bl) break block173;
                                                                                }
                                                                                object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 4.0;
                                                                                break block190;
                                                                            }
                                                                            object2 = 0.0;
                                                                        }
                                                                        Object[] objectArray = new Object[6];
                                                                        objectArray[5] = HUD.x.ab.a(new Object[0]);
                                                                        objectArray[4] = (double)n;
                                                                        objectArray[3] = d5 + 4.0;
                                                                        objectArray[2] = (double)n3;
                                                                        objectArray[1] = l10;
                                                                        objectArray[0] = (double)(callSite5 + object2);
                                                                        FloatState5.g(objectArray);
                                                                    }
                                                                    d4 = 0.0;
                                                                    
                                                                    n2 = this.M.a().booleanValue();
                                                                    if (callSite4 == null) break block174;
                                                                
                                                                    {
                                                                        if (n2 == 0 || !this.W.containsKey(stringState3)) break block175;
                                                                    }
                                                                    long l15 = (Long)this.W.get(stringState3);
                                                                    long l16 = System.currentTimeMillis();
                                                                    long l17 = l16 - l15;
                                                                    double d11 = (double)l17 / (this.N.a(new Object[0]) * 1000.0);
                                                                    
                                                                    d8 = bl ? d5 : -d5;
                                                                
                                                                    
                                                                    d7 = stringState3.c ? 1.0 - d11 : d11;
                                                                
                                                                    d4 = d8 * d7;
                                                                }
                                                                n2 = BooleanState5.a;
                                                            }
                                                            
                                                            if (callSite4 == null) break block176;
                                                        
                                                            {
                                                                if (n2 == 0) break block177;
                                                            }
                                                            n2 = nArray2[0];
                                                        }
                                                        
                                                        if (callSite4 == null) break block178;
                                                    
                                                        {
                                                            if (n2 != 1) break block177;
                                                            n2 = this.P.a().booleanValue() ? 1 : 0;
                                                        }
                                                    }
                                                    Object[] objectArray = new Object[1];
                                                    objectArray[0] = l9;
                                                    IntState5 intState5 = (n2 != 0 ? this.Q.a((Object[])new Object[0]) : HUD.x.J.a((Object[])new Object[0])).b.a(objectArray);
                                                    
                                                    printStream = System.out;
                                                    string6 = this.P.a() != false ? "Custom textColor" : "HUD.accentColor";
                                                
                                                    boolean bl11 = ClientComponent63.a;
                                                    int n4 = intState5.f;
                                                    int n5 = intState5.e;
                                                    int n6 = intState5.d;
                                                    String string7 = string6;
                                                    printStream.println("[ArrayList.Main] " + string7 + ": r=" + n6 + " g=" + n5 + " b=" + n4 + " | SPECIAL_ENCODE=" + bl11);
                                                }
                                                
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l5;
                                                clientAccessor236 = ClientAccessor23.a(objectArray);
                                                string5 = stringState3.a;
                                                Object[] objectArray7 = new Object[1];
                                                objectArray7[0] = l4;
                                                v64 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-8324218571842776147L, (long)l8);
                                                d6 = d4;
                                                if (callSite4 == null) break block179;
                                            
                                                {
                                                    v64 = v64 + d6;
                                                    d6 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 2.0) : 2.0;
                                                }
                                            }
                                            
                                            v68 = v64 + d6;
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l7;
                                            v70 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8139265292052088702L, (long)l8) + (double)nArray[0];
                                            arrayList4 = this;
                                            if (callSite4 == null) break block180;
                                        
                                            {
                                                if (!arrayList4.P.a().booleanValue()) break block181;
                                            }
                                            arrayList4 = this;
                                        }
                                        stringState95 = arrayList4.Q.a(new Object[0]);
                                        break block191;
                                    }
                                    stringState95 = HUD.x.J.a(new Object[0]);
                                }
                                
                                toggleOption7 = this.P;
                                if (callSite4 == null) break block182;
                            
                                {
                                    if (!toggleOption7.a().booleanValue()) break block183;
                                }
                                bl6 = this.T.a();
                                break block192;
                            }
                            toggleOption7 = HUD.x.M;
                        }
                        bl6 = toggleOption7.a();
                    }
                    bl4 = bl6;
                    stringState93 = stringState95;
                    var33_36 = v70;
                    var35_37 = v68;
                    object = string5;
                    
                    Object[] objectArray = new Object[6];
                    objectArray[5] = bl4;
                    objectArray[4] = stringState93;
                    objectArray[3] = (double)var33_36;
                    objectArray[2] = (double)var35_37;
                    objectArray[1] = object;
                    objectArray[0] = l3;
                    clientAccessor236.i(objectArray);
                    if (callSite4 == null) break block184;
                
                    {
                        if (stringState3.b.isEmpty()) break block185;
                        if (!this.O.a().booleanValue()) break block186;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l2;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l4;
                    
                    v88 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-8324218571842776147L, (long)l8) + d4 + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 2.0) : 2.0);
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l5;
                    clientAccessor235 = ClientAccessor23.a(objectArray10);
                    string4 = stringState3.a + " ";
                    toggleOption6 = this.P;
                
                    {
                        bl5 = toggleOption6.a() != false ? this.T.a() : HUD.x.M.a();
                    }
                    
                    Object[] objectArray11 = new Object[3];
                    objectArray11[2] = (boolean)bl5;
                    objectArray11[1] = string4;
                    objectArray11[0] = l;
                    v97 = v88 + clientAccessor235.e(objectArray11);
                    Object[] objectArray12 = new Object[1];
                    objectArray12[0] = l7;
                    v99 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-8139265292052088702L, (long)l8) + (double)nArray[0];
                    arrayList3 = this;
                
                    {
                        stringState94 = arrayList3.P.a() != false ? this.S.a(new Object[0]) : HUD.x.L.a(new Object[0]);
                    }
                    
                    toggleOption5 = this.P;
                
                    {
                        bl4 = toggleOption5.a() != false ? this.T.a() : HUD.x.M.a();
                    }
                    stringState93 = stringState94;
                    var33_36 = v99;
                    var35_37 = v97;
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-8248465322669771865L, (long)l8);
                    Object[] objectArray13 = new Object[6];
                    objectArray13[5] = bl4;
                    objectArray13[4] = stringState93;
                    objectArray13[3] = (double)var33_36;
                    objectArray13[2] = (double)var35_37;
                    objectArray13[1] = object;
                    objectArray13[0] = l3;
                    ClientAccessor23.a(objectArray).i(objectArray13);
                }
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                clientAccessor234 = ClientAccessor23.a(objectArray);
                string3 = stringState3.b;
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l4;
                callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-8324218571842776147L, (long)l8);
                d3 = d4;
            
                {
                    v116 = callSite3 + d3;
                    d2 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 2.0) : 2.0;
                }
                
                v118 = v116 + d2;
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                clientAccessor233 = ClientAccessor23.a(objectArray);
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l2;
                string2 = stringState3.a + " " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)-8248465322669771865L, (long)l8));
                toggleOption4 = this.P;
            
                {
                    bl3 = toggleOption4.a() != false ? this.T.a() : HUD.x.M.a();
                }
                
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl3;
                objectArray[1] = string2;
                objectArray[0] = l;
                v128 = v118 + clientAccessor233.e(objectArray);
                Object[] objectArray16 = new Object[1];
                objectArray16[0] = l7;
                v130 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)-8139265292052088702L, (long)l8) + (double)nArray[0];
                arrayList2 = this;
            
                {
                    stringState92 = arrayList2.P.a() != false ? this.R.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                }
                
                toggleOption3 = this.P;
            
                {
                    bl4 = toggleOption3.a() != false ? this.T.a() : HUD.x.M.a();
                }
                stringState93 = stringState92;
                var33_36 = v130;
                var35_37 = v128;
                object = string3;
                
                Object[] objectArray = new Object[6];
                objectArray[5] = bl4;
                objectArray[4] = stringState93;
                objectArray[3] = (double)var33_36;
                objectArray[2] = (double)var35_37;
                objectArray[1] = object;
                objectArray[0] = l3;
                clientAccessor234.i(objectArray);
            
                {
                    if (!this.O.a().booleanValue()) break block185;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    clientAccessor232 = ClientAccessor23.a(objectArray);
                    Object[] objectArray17 = new Object[1];
                    objectArray17[0] = l6;
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-8246283154748326815L, (long)l8);
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l4;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray18, (long)-8324218571842776147L, (long)l8);
                    d = d4;
                }
                
                v150 = callSite + d + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8132792772950252006L, (long)l8) - d5 - 2.0) : 2.0);
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                clientAccessor23 = ClientAccessor23.a(objectArray);
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l2;
                string = stringState3.a + " " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray19, (long)-8248465322669771865L, (long)l8)) + stringState3.b;
                toggleOption2 = this.P;
            
                {
                    bl2 = toggleOption2.a() != false ? this.T.a() : HUD.x.M.a();
                }
                
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)bl2;
                objectArray[1] = string;
                objectArray[0] = l;
                v160 = v150 + clientAccessor23.e(objectArray);
                Object[] objectArray20 = new Object[1];
                objectArray20[0] = l7;
                v162 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray20, (long)-8139265292052088702L, (long)l8) + (double)nArray[0];
                arrayList = this;
            
                {
                    stringState9 = arrayList.P.a() != false ? this.S.a(new Object[0]) : HUD.x.L.a(new Object[0]);
                }
                
                toggleOption = this.P;
            
                {
                    bl4 = toggleOption.a() != false ? this.T.a() : HUD.x.M.a();
                }
                stringState93 = stringState9;
                var33_36 = v162;
                var35_37 = v160;
                object = callSite2;
                Object[] objectArray = new Object[6];
                objectArray[5] = bl4;
                objectArray[4] = stringState93;
                objectArray[3] = (double)var33_36;
                objectArray[2] = (double)var35_37;
                objectArray[1] = object;
                objectArray[0] = l3;
                clientAccessor232.i(objectArray);
            }
            nArray[0] = nArray[0] + n;
            nArray2[0] = nArray2[0] + 1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ double lambda$onRender$2(boolean bl, StringState3 stringState3) {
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
                                    long l5 = l4 = Z ^ 0x22F1C9C71A41L;
                                    l3 = l5 ^ 0x50B85873DB83L;
                                    l2 = l5 ^ 0x6D6192654E81L;
                                    l = l5 ^ 0x121726FD60C6L;
                                    callSite2 = ZkmStringPool.a("r", (long)-7448590485621767516L, (long)l4);
                                    
                                    if (!bl) break block13;
                                
                                    {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l3;
                                        clientAccessor232 = ClientAccessor23.a(objectArray);
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = l2;
                                        objectArray2[0] = stringState3;
                                        callSite3 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7478028157842500430L, (long)l4);
                                        toggleOption2 = this.P;
                                        if (callSite2 == null) break block14;
                                        if (!toggleOption2.a().booleanValue()) break block15;
                                    }
                                    bl3 = this.T.a();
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
                    objectArray[0] = l3;
                    clientAccessor23 = ClientAccessor23.a(objectArray);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l2;
                    objectArray3[0] = stringState3;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7478028157842500430L, (long)l4);
                    toggleOption = this.P;
                    if (callSite2 == null) break block16;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block17;
                    }
                    bl2 = this.T.a();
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
    private /* synthetic */ double lambda$onRender$1(StringState3 stringState3) {
        Boolean bl;
        CallSite callSite;
        ClientAccessor23 clientAccessor23;
        long l;
        block7: {
            ToggleOption toggleOption;
            block5: {
                block6: {
                    long l2;
                    long l3 = l2 = Z ^ 0x25871CB2B7EL;
                    long l4 = l3 ^ 0x7011E07FEABCL;
                    long l5 = l3 ^ 0x4DC82A697FBEL;
                    l = l3 ^ 0x32BE9EF151F9L;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-6224420247833332837L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    clientAccessor23 = ClientAccessor23.a(objectArray);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l5;
                    objectArray2[0] = stringState3;
                    callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6266875794666953331L, (long)l2);
                    toggleOption = this.P;
                    if (callSite2 == null) break block5;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block6;
                    }
                    bl = this.T.a();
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$onRender$0(StringState3 stringState3) {
        boolean bl;
        long l = Z ^ 0x2C2294723ED1L;
        CallSite callSite = ZkmStringPool.a("r", (long)-4886048556296952268L, (long)l);
        
        bl = stringState3.c;
        if (callSite == null) return bl;
    
        {
            if (bl) return true;
            if (this.M.a() == false) return false;
        }
        
        if (!this.W.containsKey(stringState3)) return false;
        return true;
    
    }

    static {
        Z = 44594026219364L;
        kb = new HashMap(13);
        V = new ArrayList();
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

