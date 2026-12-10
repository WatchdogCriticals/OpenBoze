/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.SignBlockEntity
 *  net.minecraft.world.level.block.entity.SignText
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.DoubleState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState6;
import dev.boze.client.utils.state.StringState7;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SignRadar
extends Scale {
    private final ValueSetting2 K;
    private final ToggleOption L;
    private final ValueSetting2 M;
    private final ValueSetting2 N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ClientColorBindingImpl Q;
    private final ClientColorBindingImpl R;
    private final ClientColorBindingImpl S;
    private final ToggleOption T;
    private final SliderOption U;
    public static final SignRadar V;
    public float W;
    private final ArrayList X;
    private static final long Y;
    private static final Map cb;

    public SignRadar() {
        long l;
        long l2 = l = Y ^ 0x7617CDE9986BL;
        long l3 = l2 ^ 0x5427AEAD5BF4L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x6CA70037CCB6L;
        long l5 = l2 ^ 0x34EF7DE4BE57L;
        long l6 = l2 ^ 0x2C6DB01A4F95L;
        long l7 = l2 ^ 0x2CE7E4F0BB2AL;
        long l8 = l2 ^ 0x451A4AD79588L;
        int n4 = (int)(l8 >>> 32);
        int n5 = (int)(l8 << 32 >>> 48);
        int n6 = (int)(l8 << 48 >>> 48);
        super((short)n, n2, n3, "SignRadar", "Shows nearby signs and their text", 40.0, 40.0);
        this.K = new ValueSetting2("Range", 64, 8, 256, 1, "Range to display signs");
        this.L = new ToggleOption("Limit", false, "Limit signs to display");
        this.M = new ValueSetting2(n4, (short)n5, "MaxSigns", 10, (char)n6, 1, 25, 1, "Max amount of nearest signs to display", this.L);
        this.N = new ValueSetting2("MaxLength", 30, 10, 80, 1, "Max character length for sign text");
        this.O = new ToggleOption("BackText", false, "Include back-of-sign text");
        this.P = new ToggleOption("Custom", false, "Use custom theme settings");
        this.Q = new ClientColorBindingImpl(l4, "Sign", ISO88591CryptoHelper3.j, "Sign text color", (OptionBase)this.P);
        this.R = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.a, "Text color", (OptionBase)this.P);
        this.S = new ClientColorBindingImpl(l4, "Brackets", ISO88591CryptoHelper3.O, "Bracket color", (OptionBase)this.P);
        this.T = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.P);
        this.U = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l7, this.P);
        this.W = 0.0f;
        this.X = new ArrayList();
        Object[] objectArray = new Object[2];
        objectArray[1] = l5;
        objectArray[0] = 0.75;
        this.x.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        List list;
        int n;
        long l = Y ^ 0x1EA1CEAC66C3L;
        long l2 = l ^ 0x7611B6DB5E2L;
        CallSite callSite = ZkmStringPool.a("r", (long)-5880239534998932384L, (long)l);
        
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
    
        this.X.clear();
        for (BlockEntity blockEntity : ClientComponent153.a(new Object[0])) {
            boolean bl;
            BlockEntity blockEntity2;
            
            blockEntity2 = blockEntity;
        
            {
                bl = blockEntity2 instanceof SignBlockEntity;
            }
            if (!bl) continue;
            SignBlockEntity signBlockEntity = (SignBlockEntity)blockEntity;
            double d = SignRadar.l.player.blockPosition().distSqr((Vec3i)signBlockEntity.getBlockPos());
            double d2 = this.K.a(new Object[0]) * this.K.a(new Object[0]);
            
            if (d > d2) {
                continue;
            }
        
            Object[] objectArray = new Object[2];
            objectArray[1] = signBlockEntity;
            objectArray[0] = l2;
            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5765964180081340746L, (long)l);
            
            if (((ArrayList)((Object)callSite2)).isEmpty()) {
                continue;
            }
        
            this.X.add(new DoubleState6((ArrayList)((Object)callSite2), Math.sqrt(d)));
        }
        this.X.sort(Comparator.comparingDouble(doubleState6 -> doubleState6.b));
        
        
        if (this.L.a() == false) return;
    
    
        {
            n = this.X.size();
        }
        
        if (n <= this.M.a(new Object[0])) return;
        list = this.X.subList(this.M.a(new Object[0]), this.X.size());
    
        list.clear();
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
        block66: {
            block65: {
                block58: {
                    block59: {
                        block62: {
                            block63: {
                                block64: {
                                    block61: {
                                        block60: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                            v0 = var2_2;
                                            var5_4 = v0 ^ 26411641879116L;
                                            var7_5 = v0 ^ 91697474739804L;
                                            var9_6 = v0 ^ 53876145232865L;
                                            var11_7 = v0 ^ 22747422839635L;
                                            var13_8 = v0 ^ 17150374821820L;
                                            var15_9 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                                            
                                            v1 = this.X.isEmpty();
                                            if (var15_9 == null) break block58;
                                        
                                            {
                                                if (v1 == 0) break block59;
                                                v6 = new Object[1];
                                                v6[0] = 20.0;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-9086459215521021660L, (long)var2_2);
                                                v7 = new Object[1];
                                                v7[0] = 20.0;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-8998889138698315926L, (long)var2_2);
                                                v8 = SignRadar.l.gui.screen() instanceof ClickGuiScreen;
                                                v9 = var15_9;
                                                if (var2_2 <= 0L) ** GOTO lbl45
                                                if (v9 == null) break block60;
                                            }
                                            if (!v8) break block62;
                                            v8 = ClickGuiScreen.j.k;
                                        }
                                        
                                        v9 = var15_9;
lbl45:
                                        // 2 sources

                                        if (var2_2 > 0L) {
                                            if (v9 == null) break block61;
                                        }
                                        ** GOTO lbl59
                                    
                                        {
                                            if (!v8) break block62;
                                        }
                                        v8 = HUD.x.ac.a();
                                    }
                                    
                                    v9 = var15_9;
lbl59:
                                    // 2 sources

                                    if (v9 == null) break block63;
                                
                                    {
                                        if (!v8) break block64;
                                        v16 = this.y.a();
                                    }
                                    if (v16) {
                                        v17 = new Object[1];
                                        v17[0] = var11_7;
                                        v18 = new Object[1];
                                        v18[0] = var9_6;
                                        v19 = new Object[1];
                                        v19[0] = var5_4;
                                        v20 = new Object[7];
                                        v20[6] = var13_8;
                                        v20[5] = Float.valueOf(1.0f);
                                        v20[4] = ISO88591CryptoHelper3.a.b.a(v19);
                                        v20[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                        v20[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                        v20[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v18, (long)-9061550572622596681L, (long)var2_2);
                                        v20[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v17, (long)-9129062782000685416L, (long)var2_2);
                                        ClientComponent73.a.r(v20);
                                    }
                                }
                                
                                v8 = this.y.a();
                            
                            }
                            if (v8) {
                                v22 = new Object[1];
                                v22[0] = var11_7;
                                v23 = new Object[1];
                                v23[0] = var9_6;
                                v24 = new Object[6];
                                v24[5] = HUD.x.ab.a(new Object[0]);
                                v24[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                                v24[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                                v24[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-9061550572622596681L, (long)var2_2);
                                v24[1] = var7_5;
                                v24[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v22, (long)-9129062782000685416L, (long)var2_2);
                                FloatState5.g(v24);
                            }
                        }
                        return;
                    }
                    v1 = 1;
                }
                v25 = new int[v1];
                v25[0] = 0;
                var16_10 = v25;
                
                v26 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
                if (var15_9 == null) break block65;
            
                {
                    if (v26 /* !! */  == true) ** GOTO lbl-1000
                    ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 2) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v26 /* !! */  = (CallSite)true;
                    ** GOTO lbl154
                }
lbl-1000:
                // 1 sources

                {
                    v26 /* !! */  = (CallSite)false;
                }
            }
            var17_11 = v26 /* !! */ ;
            
            v31 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
            if (var15_9 == null) break block66;
        
            {
                if (v31 /* !! */  == 2) ** GOTO lbl-1000
                ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 4) goto lbl-1000
            }
lbl-1000:
            // 2 sources

            {
                v31 /* !! */  = (CallSite)true;
                ** GOTO lbl176
            }
lbl-1000:
            // 1 sources

            {
                v31 /* !! */  = (CallSite)false;
            }
        }
        var18_12 = v31 /* !! */ ;
        var19_13 = this.X.stream().map((Function<DoubleState6, ArrayList>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(dev.boze.client.utils.state.DoubleState6 ), (Ldev/boze/client/utils/state/DoubleState6;)Ljava/util/ArrayList;)((SignRadar)this)).collect(Collectors.toList());
        this.W = (float)var19_13.stream().mapToDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, a(java.util.List ), (Ljava/util/List;)D)((SignRadar)this)).max().orElse(0.0);
        v36 = new Object[1];
        v36[0] = (double)this.W;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v36, (long)-9086459215521021660L, (long)var2_2);
        var21_14 = var17_11;
        var20_15 = this;
        var24_16 = var18_12;
        var23_17 = var16_10;
        var22_18 = this;
        var19_13.stream().sorted(Comparator.comparingDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$0(boolean java.util.List ), (Ljava/util/List;)D)((SignRadar)var20_15, (boolean)var21_14))).forEach((Consumer<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onRender$1(int[] boolean java.util.List ), (Ljava/util/List;)V)((SignRadar)var22_18, (int[])var23_17, (boolean)var24_16));
        v37 = new Object[1];
        v37[0] = (double)var16_10[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-8998889138698315926L, (long)var2_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ArrayList a(DoubleState6 doubleState6) {
        StringState9 stringState9;
        String string;
        StringState6 stringState6;
        StringState6 stringState62;
        ArrayList<StringState6> arrayList;
        StringState9 stringState92;
        SignRadar signRadar;
        StringState9 stringState93;
        SignRadar signRadar2;
        long l = Y ^ 0x4148014ED07L;
        ArrayList<StringState6> arrayList2 = new ArrayList<StringState6>();
        CallSite callSite = ZkmStringPool.a("r", (long)2711496801056636836L, (long)l);
        
        signRadar2 = this;
    
        {
            stringState93 = signRadar2.P.a() != false ? this.Q.a(new Object[0]) : HUD.x.K.a(new Object[0]);
        }
        
        signRadar = this;
    
        {
            stringState92 = signRadar.P.a() != false ? this.S.a(new Object[0]) : HUD.x.L.a(new Object[0]);
        }
        for (int i = 0; i < doubleState6.a.size(); ++i) {
            block20: {
                int n;
                
                
                n = i;
            
            
                {
                    if (n <= 0) break block20;
                }
                arrayList2.add(new StringState6(((StringState7)doubleState6.a.get((int)i)).b, stringState92));
            }
            arrayList2.add(new StringState6(((StringState7)doubleState6.a.get((int)i)).a, stringState93));
        }
        arrayList2.add(new StringState6("- [", stringState92));
        
        StringState6 stringState63;
        arrayList = arrayList2;
        stringState62 = stringState63;
        stringState6 = stringState63;
        string = String.format("%.1f", doubleState6.b);
        stringState9 = this.P.a() != false ? this.R.a(new Object[0]) : HUD.x.J.a(new Object[0]);
    
        stringState62(string, stringState9);
        arrayList.add(stringState6);
        arrayList2.add(new StringState6("]", stringState92));
        return arrayList2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(List list) {
        Boolean bl;
        String string;
        ClientAccessor23 clientAccessor23;
        long l;
        long l2;
        long l3;
        block23: {
            block20: {
                ToggleOption toggleOption;
                long l4 = l3 = Y ^ 0x4F79B53BD7BDL;
                l2 = l4 ^ 0x7A46F2E35C39L;
                l = l4 ^ 0x38E98C6DE77CL;
                CallSite callSite = ZkmStringPool.a("r", (long)2241491429421057310L, (long)l3);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                clientAccessor23 = ClientAccessor23.a(objectArray);
                string = " ";
                toggleOption = this.P;
            
                {
                    if (!toggleOption.a().booleanValue()) break block20;
                }
                bl = this.T.a();
                break block23;
            }
            bl = HUD.x.M.a();
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)bl;
        objectArray[1] = string;
        objectArray[0] = l;
        double d = -clientAccessor23.e(objectArray);
        Iterator iterator = list.iterator();
        while (true) {
            Boolean bl2;
            String string2;
            ClientAccessor23 clientAccessor232;
            double d2;
            block25: {
                block22: {
                    ToggleOption toggleOption;
                    Boolean bl3;
                    String string3;
                    ClientAccessor23 clientAccessor233;
                    double d3;
                    block24: {
                        block21: {
                            if (!iterator.hasNext()) {
                                return d;
                            }
                            StringState6 stringState6 = (StringState6)iterator.next();
                            
                            d3 = d;
                        
                            {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l2;
                                clientAccessor233 = ClientAccessor23.a(objectArray2);
                                string3 = stringState6.a;
                                ToggleOption toggleOption2 = this.P;
                                if (!toggleOption2.a().booleanValue()) break block21;
                            }
                            bl3 = this.T.a();
                            break block24;
                        }
                        bl3 = HUD.x.M.a();
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = (boolean)bl3;
                    objectArray3[1] = string3;
                    objectArray3[0] = l;
                    d = d3 + clientAccessor233.e(objectArray3);
                    
                    d2 = d;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l2;
                    clientAccessor232 = ClientAccessor23.a(objectArray4);
                    string2 = " ";
                    toggleOption = this.P;
                
                    {
                        if (!toggleOption.a().booleanValue()) break block22;
                    }
                    bl2 = this.T.a();
                    break block25;
                }
                bl2 = HUD.x.M.a();
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = (boolean)bl2;
            objectArray5[1] = string2;
            objectArray5[0] = l;
            d = d2 + clientAccessor232.e(objectArray5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    private ArrayList a(Object[] objectArray) {
        SignRadar signRadar;
        ArrayList arrayList;
        long l;
        long l2;
        block8: {
            block9: {
                String string;
                SignText signText;
                SignRadar signRadar2;
                l2 = (Long)objectArray[0];
                SignBlockEntity signBlockEntity = (SignBlockEntity)objectArray[1];
                long l3 = l2 = Y ^ l2;
                long l4 = l3 ^ 0x7413FC5BA2FDL;
                l = l3 ^ 0x6D00257A51C6L;
                arrayList = new ArrayList();
                CallSite callSite = ZkmStringPool.a("r", (long)-2979876806330921824L, (long)l2);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l4;
                objectArray2[2] = arrayList;
                objectArray2[1] = "|";
                objectArray2[0] = signBlockEntity.getText(true);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2998939776452112050L, (long)l2);
                CallSite callSite2 = callSite;
                
                signRadar = this;
                if (callSite2 == null) break block8;
            
                {
                    if (!signRadar.O.a().booleanValue()) break block9;
                    signRadar2 = this;
                    signText = signBlockEntity.getText(false);
                    string = arrayList.isEmpty() ? "|" : ">";
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l4;
                objectArray3[2] = arrayList;
                objectArray3[1] = string;
                objectArray3[0] = signText;
                ZkmStringPool.a("\u00fd", (Object)signRadar2, (Object)objectArray3, (long)-2998939776452112050L, (long)l2);
            }
            signRadar = this;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = arrayList;
        return ZkmStringPool.a("\u00fd", (Object)signRadar, (Object)objectArray4, (long)-3021263675404058783L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        SignText signText = (SignText)objectArray[0];
        String string = (String)objectArray[1];
        ArrayList arrayList = (ArrayList)objectArray[2];
        long l = (Long)objectArray[3];
        l = Y ^ l;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-5081676391769431169L, (long)l);
        while (n < 4) {
            CallSite callSite2;
            block6: {
                block7: {
                    block8: {
                        Component component = signText.getMessage(n, false);
                        String string2 = ((String)((Object)ZkmStringPool.a("\u00fd", (Object)component, (long)-5162005522751439509L, (long)l))).trim();
                        
                        callSite2 = callSite;
                        if (l < 0L) break block6;
                        if (callSite2 == null) break block7;
                    
                        {
                            if (string2.isEmpty()) break block8;
                        }
                        arrayList.add(new StringState7(string2, string));
                    }
                    ++n;
                }
                callSite2 = callSite;
            }
            if (callSite2 != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    private ArrayList b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[DOLOOP]], but top level block is 0[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$1(int[] nArray, boolean bl, List list) {
        SignRadar signRadar;
        double d;
        Boolean bl2;
        ToggleOption toggleOption;
        ClientAccessor23 clientAccessor23;
        int n;
        double d2;
        CallSite callSite;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        block67: {
            Object object;
            CallSite callSite2;
            int n2;
            int n3;
            long l8;
            block70: {
                block68: {
                    boolean bl3;
                    block66: {
                        boolean bl4;
                        boolean bl5;
                        SignRadar signRadar2;
                        double d3;
                        Boolean bl6;
                        ToggleOption toggleOption2;
                        ClientAccessor23 clientAccessor232;
                        long l9 = l7 = Y ^ 0x61FDB05DA0B0L;
                        long l10 = l9 ^ 0x30DD3A3DD1B9L;
                        l8 = l9 ^ 0x7BBDB1DD75A9L;
                        l6 = l9 ^ 0x19D84ECA7014L;
                        l5 = l9 ^ 0x54C2F7852B34L;
                        l4 = l9 ^ 0x3C6806BB38A6L;
                        l3 = l9 ^ 0x117C7FE3E1B7L;
                        long l11 = l9 ^ 0x27416B4A5449L;
                        l2 = l9 ^ 0x6DED595DA740L;
                        l = l9 ^ 0x166D890B9071L;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)list, (long)7586810080553334399L, (long)l7);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l6;
                        n3 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7623414512986775106L, (long)l7) + nArray[0];
                        CallSite callSite3 = ZkmStringPool.a("r", (long)7500268061214110227L, (long)l7);
                        
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        clientAccessor232 = ClientAccessor23.a(objectArray2);
                        toggleOption2 = this.P;
                    
                        {
                            bl6 = toggleOption2.a() != false ? this.T.a() : HUD.x.M.a();
                        }
                        
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l2;
                        objectArray3[0] = (boolean)bl6;
                        d3 = clientAccessor232.g(objectArray3);
                        signRadar2 = this;
                    
                        {
                            n2 = (int)(d3 + (signRadar2.P.a() != false ? this.U.a(new Object[0]) : HUD.x.O.a(new Object[0])));
                        }
                        
                        bl5 = HUD.x.ac.a();
                    
                        {
                            if (!bl5) break block66;
                            bl4 = this.y.a();
                        }
                        if (bl4 && HUD.x.aa.a().booleanValue()) {
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l4;
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l10;
                            Object[] objectArray6 = new Object[7];
                            objectArray6[6] = l11;
                            objectArray6[5] = Float.valueOf(1.0f);
                            objectArray6[4] = ISO88591CryptoHelper3.a.b.a(objectArray5);
                            objectArray6[3] = (double)n2;
                            objectArray6[2] = (double)(callSite + 4.0);
                            objectArray6[1] = (double)n3;
                            objectArray6[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)7690500119236048237L, (long)l7) + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7629887506696913114L, (long)l7) - callSite - 4.0) : 0.0));
                            ClientComponent73.a.r(objectArray6);
                        }
                    }
                    
                    bl3 = this.y.a();
                
                    
                    if (!bl3) break block67;
                
                    {
                        if (!HUD.x.aa.a().booleanValue()) break block67;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l4;
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7690500119236048237L, (long)l7);
                        if (!bl) break block68;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7629887506696913114L, (long)l7) - callSite - 4.0;
                    break block70;
                }
                object = 0.0;
            }
            Object[] objectArray = new Object[6];
            objectArray[5] = HUD.x.ab.a(new Object[0]);
            objectArray[4] = (double)n2;
            objectArray[3] = (double)(callSite + 4.0);
            objectArray[2] = (double)n3;
            objectArray[1] = l8;
            objectArray[0] = (double)(callSite2 + object);
            FloatState5.g(objectArray);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l6;
        reference var36_18 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7623414512986775106L, (long)l7) + (double)nArray[0] + 0.5;
        
        d2 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7629887506696913114L, (long)l7) - callSite - 2.0) : 2.0;
    
        double d4 = d2;
        for (StringState6 stringState6 : list) {
            Boolean bl7;
            String string;
            ClientAccessor23 clientAccessor233;
            double d5;
            block71: {
                block69: {
                    ToggleOption toggleOption3;
                    boolean bl8;
                    ToggleOption toggleOption4;
                    StringState9 stringState9;
                    reference v42;
                    reference v41;
                    String string2;
                    ClientAccessor23 clientAccessor234;
                    
                    
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l5;
                    clientAccessor234 = ClientAccessor23.a(objectArray7);
                    string2 = stringState6.a;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l4;
                    v41 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)7690500119236048237L, (long)l7) + d4;
                    v42 = var36_18;
                    stringState9 = stringState6.b;
                    toggleOption4 = this.P;
                
                
                    {
                        bl8 = toggleOption4.a() != false ? this.T.a() : HUD.x.M.a();
                    }
                    StringState9 stringState92 = stringState9;
                    reference var26_23 = v42;
                    reference var28_24 = v41;
                    String string3 = string2;
                    
                    Object[] objectArray9 = new Object[6];
                    objectArray9[5] = bl8;
                    objectArray9[4] = stringState92;
                    objectArray9[3] = (double)var26_23;
                    objectArray9[2] = (double)var28_24;
                    objectArray9[1] = string3;
                    objectArray9[0] = l3;
                    clientAccessor234.i(objectArray9);
                    d5 = d4;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l5;
                    clientAccessor233 = ClientAccessor23.a(objectArray10);
                    string = stringState6.a + " ";
                    toggleOption3 = this.P;
                
                    {
                        if (!toggleOption3.a().booleanValue()) break block69;
                    }
                    bl7 = this.T.a();
                    break block71;
                }
                bl7 = HUD.x.M.a();
            }
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = (boolean)bl7;
            objectArray11[1] = string;
            objectArray11[0] = l;
            d4 = d5 + clientAccessor233.e(objectArray11);
        }
        
        int n4 = 0;
        int[] nArray2 = nArray;
        n = nArray[0];
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l5;
        clientAccessor23 = ClientAccessor23.a(objectArray12);
        toggleOption = this.P;
    
        {
            bl2 = toggleOption.a() != false ? this.T.a() : HUD.x.M.a();
        }
        
        Object[] objectArray13 = new Object[2];
        objectArray13[1] = l2;
        objectArray13[0] = (boolean)bl2;
        d = clientAccessor23.g(objectArray13);
        signRadar = this;
    
        {
            nArray2[n4] = n + (int)(d + (signRadar.P.a() != false ? this.U.a(new Object[0]) : HUD.x.O.a(new Object[0])));
        }
    }

    private /* synthetic */ double lambda$onRender$0(boolean bl, List list) {
        CallSite callSite;
        long l = Y ^ 0x7EF351BCE6C7L;
        
        callSite = bl ? -ZkmStringPool.a("\u00fd", (Object)this, (Object)list, (long)3404400933937524744L, (long)l) : ZkmStringPool.a("\u00fd", (Object)this, (Object)list, (long)3404400933937524744L, (long)l);
    
        return (double)callSite;
    }

    static {
        Y = 123111168789794L;
        cb = new HashMap(13);
        V = new SignRadar();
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

