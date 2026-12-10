/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.api.option.BindOption;
import dev.boze.api.option.ColorOption;
import dev.boze.api.option.Option;
import dev.boze.api.option.PageOption;
import dev.boze.api.option.ParentOption;
import dev.boze.api.option.SliderOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IconsBindMode;
import dev.boze.client.enums.LimitedPopupMode;
import dev.boze.client.gui.GuiHelper13;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.GuiHelper7;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent13;
import dev.boze.client.gui.components.ClientComponent14;
import dev.boze.client.gui.components.ClientComponent15;
import dev.boze.client.gui.components.ClientComponent16;
import dev.boze.client.gui.components.ClientComponent17;
import dev.boze.client.gui.components.ClientComponent18;
import dev.boze.client.gui.components.ClientComponent19;
import dev.boze.client.gui.components.ClientComponent20;
import dev.boze.client.gui.components.ClientComponent21;
import dev.boze.client.gui.components.ClientComponent22;
import dev.boze.client.gui.components.ClientComponent23;
import dev.boze.client.gui.components.ClientComponent24;
import dev.boze.client.gui.components.ClientComponent25;
import dev.boze.client.gui.components.ClientComponent26;
import dev.boze.client.gui.components.ClientComponent27;
import dev.boze.client.gui.components.ClientComponent28;
import dev.boze.client.gui.components.ClientComponent29;
import dev.boze.client.gui.components.ClientComponent30;
import dev.boze.client.gui.components.ClientComponent31;
import dev.boze.client.gui.components.ClientComponent32;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.ClientComponent9;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.components.SettingElement1;
import dev.boze.client.gui.components.SettingElement11;
import dev.boze.client.gui.components.SettingElement12;
import dev.boze.client.gui.components.SettingElement13;
import dev.boze.client.gui.components.SettingElement3;
import dev.boze.client.gui.components.SettingElement4;
import dev.boze.client.gui.popups.BindPopup;
import dev.boze.client.gui.popups.PresetPopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.settings.FilesSetting;
import dev.boze.client.settings.FriendsSetting;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.MigratedConfigSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.OptionBaseSubclass;
import dev.boze.client.settings.OptionBaseSubclass3;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.TtfSetting;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting3;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting5;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Chat;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.systems.modules.client.Fonts;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.utils.EntityHelper;
import dev.boze.client.utils.access.ClientAccessor10;
import dev.boze.client.utils.access.ClientAccessor8;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement8
extends GuiHelper4
implements MinecraftAccessor {
    public final Module i;
    private final double j;
    private final ArrayList k;
    private final ArrayList m;
    private final ArrayList n;
    private final Map o;
    private final Map p;
    private final EntityHelper q;
    private final GuiHelper7[] r;
    private boolean s;
    private LongState16 t;
    private double u;
    private double v;
    public ValueSetting7 w;
    private double x;
    private double y;
    private double z;
    private double A;
    private static final long C = 90312889687051L;
    private static final Map F = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public SettingElement8(Module var1_1, GuiHelper4 var2_2, double var3_3, double var5_4, double var7_5, long var9_6) {
        block176: {
            block175: {
                block174: {
                    block172: {
                        v0 = var9_6 = SettingElement8.C ^ var9_6;
                        var11_7 = v0 ^ 33832262997318L;
                        var13_8 = v0 ^ 139790516168768L;
                        var15_9 = v0 ^ 55567358288996L;
                        var17_10 = v0 ^ 120218013757236L;
                        var19_11 = v0 ^ 69458806158380L;
                        v1 = ZkmStringPool.a("r", (long)-5297674049760321046L, (long)var9_6);
                        v2 = new Object[1];
                        v2[0] = (double)Gui.d(new Object[0]);
                        super(var1_1.c, var2_2, var3_3, var5_4, var7_5, SettingElement8.a(v2));
                        this.k = new ArrayList<E>();
                        this.m = new ArrayList<E>();
                        this.n = new ArrayList<E>();
                        var21_12 = v1;
                        this.o = new HashMap<K, V>();
                        this.p = new HashMap<K, V>();
                        this.r = new GuiHelper7[4];
                        this.s = false;
                        this.t = new LongState16();
                        this.w = null;
                        this.i = var1_1;
                        v3 = new Object[2];
                        v3[1] = var17_10;
                        v3[0] = var1_1;
                        var23_13 = ModulesImpl.a.a(v3);
                        
                        v4 = var23_13;
                    
                        {
                            this.q = v4 instanceof EntityHelper != false ? (var22_14 = (EntityHelper)var23_13) : null;
                        }
                        v7 = new Object[1];
                        v7[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5454511096258325916L, (long)var9_6);
                        var22_15 = this.j = SettingElement8.a(v7);
                        
                        v8 = Gui.x;
                    
                        {
                            if (v8.aM.a().booleanValue()) break block172;
                        }
                        this.i.o = false;
                    }
                    
                    
                    if (ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)-5415254701184612719L, (long)var9_6) == LimitedPopupMode.Popup) {
                        return;
                    }
                
                
                    v13 = new Object[1];
                    v13[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                    this.k.add(new ClientComponent27(var1_1, this, var3_3, var22_15, var19_11, var7_5, SettingElement8.a(v13)));
                    v14 = new Object[1];
                    v14[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                    var22_15 += SettingElement8.a(v14);
                    var24_16 = ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)-5268570058442100775L, (long)var9_6).iterator();
                    while (var24_16.hasNext()) {
                        var25_17 = (OptionBase)var24_16.next();
                        
                        v15 = var25_17.g;
                    
                        {
                            var26_18 = v15 == null ? SettingElement8.a * 3.0 : SettingElement8.a * 3.0 * 2.0;
                        }
                        var28_20 = var3_3 + var26_18;
                        var30_21 = var7_5 - var26_18;
                        
                        if (var25_17 instanceof ValueSetting4) {
                        }
                        ** GOTO lbl103
                    
                        v19 = new Object[1];
                        v19[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new GuiHelper13((ValueSetting4)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v19)));
                        v20 = new Object[1];
                        v20[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v20);
                        
                        continue;
lbl103:
                        // 1 sources

                        v21 = var25_17 instanceof ToggleOption;
                    
                        
                        if (v21) {
                        }
                        ** GOTO lbl124
                    
                        v24 = new Object[1];
                        v24[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent32((ToggleOption)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v24)));
                        v25 = new Object[1];
                        v25[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v25);
                        
                        continue;
lbl124:
                        // 1 sources

                        v26 = var25_17 instanceof ModeOption;
                    
                        
                        if (v26) {
                        }
                        ** GOTO lbl145
                    
                        v29 = new Object[1];
                        v29[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent26((ModeOption)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v29)));
                        v30 = new Object[1];
                        v30[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v30);
                        
                        continue;
lbl145:
                        // 1 sources

                        v31 = var25_17 instanceof dev.boze.client.settings.SliderOption;
                    
                        
                        
                        if (!v31) ** GOTO lbl172
                    
                    
                        {
                            if (((dev.boze.client.settings.SliderOption)var25_17).s) ** GOTO lbl172
                        }
                        v36 = new Object[1];
                        v36[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent16((dev.boze.client.settings.SliderOption)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v36)));
                        v37 = new Object[1];
                        v37[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v37);
                        
                        continue;
lbl172:
                        // 2 sources

                        v38 = var25_17 instanceof RangeSliderOption;
                    
                        
                        
                        if (!v38) ** GOTO lbl199
                    
                    
                        {
                            if (((RangeSliderOption)var25_17).t) ** GOTO lbl199
                        }
                        v43 = new Object[1];
                        v43[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent15((RangeSliderOption)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v43)));
                        v44 = new Object[1];
                        v44[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v44);
                        
                        continue;
lbl199:
                        // 2 sources

                        v45 = var25_17 instanceof ValueSetting9;
                    
                        
                        
                        if (!v45) ** GOTO lbl226
                    
                    
                        {
                            if (((ValueSetting9)var25_17).s) ** GOTO lbl226
                        }
                        v50 = new Object[1];
                        v50[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent17((ValueSetting9)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v50)));
                        v51 = new Object[1];
                        v51[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v51);
                        
                        continue;
lbl226:
                        // 2 sources

                        v52 = var25_17 instanceof ValueSetting2;
                    
                        
                        
                        if (!v52) ** GOTO lbl253
                    
                    
                        {
                            if (((ValueSetting2)var25_17).s) ** GOTO lbl253
                        }
                        v57 = new Object[1];
                        v57[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent22((ValueSetting2)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v57)));
                        v58 = new Object[1];
                        v58[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v58);
                        
                        continue;
lbl253:
                        // 2 sources

                        v59 = var25_17 instanceof Value0Setting;
                    
                        
                        
                        if (!v59) ** GOTO lbl280
                    
                    
                        {
                            if (((Value0Setting)var25_17).t) ** GOTO lbl280
                        }
                        v64 = new Object[1];
                        v64[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6) + 4);
                        this.k.add(new ClientComponent21((Value0Setting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v64)));
                        v65 = new Object[1];
                        v65[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v65);
                        
                        continue;
lbl280:
                        // 2 sources

                        v66 = var25_17 instanceof KeybindSetting;
                    
                        
                        if (v66) {
                        }
                        ** GOTO lbl301
                    
                        v69 = new Object[1];
                        v69[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent23((KeybindSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v69)));
                        v70 = new Object[1];
                        v70[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v70);
                        
                        continue;
lbl301:
                        // 1 sources

                        v71 = var25_17 instanceof ClientColorBindingImpl;
                    
                        
                        if (v71) {
                        }
                        ** GOTO lbl322
                    
                        v74 = new Object[1];
                        v74[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent14((ClientColorBindingImpl)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v74)));
                        v75 = new Object[1];
                        v75[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v75);
                        
                        continue;
lbl322:
                        // 1 sources

                        v76 = var25_17 instanceof FriendsSetting;
                    
                        
                        if (v76) {
                        }
                        ** GOTO lbl343
                    
                        v79 = new Object[1];
                        v79[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent19((FriendsSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v79)));
                        v80 = new Object[1];
                        v80[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v80);
                        
                        continue;
lbl343:
                        // 1 sources

                        v81 = var25_17 instanceof CommandOption;
                    
                        
                        if (v81) {
                        }
                        ** GOTO lbl364
                    
                        v84 = new Object[1];
                        v84[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent28((CommandOption)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v84)));
                        v85 = new Object[1];
                        v85[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v85);
                        
                        continue;
lbl364:
                        // 1 sources

                        v86 = var25_17 instanceof MigratedConfigSetting;
                    
                        
                        if (v86) {
                        }
                        ** GOTO lbl385
                    
                        v89 = new Object[1];
                        v89[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent24((MigratedConfigSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v89)));
                        v90 = new Object[1];
                        v90[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v90);
                        
                        continue;
lbl385:
                        // 1 sources

                        v91 = var25_17 instanceof ValueSetting;
                    
                        
                        if (v91) {
                        }
                        ** GOTO lbl406
                    
                        v94 = new Object[1];
                        v94[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent20((ValueSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v94)));
                        v95 = new Object[1];
                        v95[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v95);
                        
                        continue;
lbl406:
                        // 1 sources

                        v96 = var25_17 instanceof FilesSetting;
                    
                        
                        if (v96) {
                        }
                        ** GOTO lbl427
                    
                        v99 = new Object[1];
                        v99[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent30((FilesSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v99)));
                        v100 = new Object[1];
                        v100[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v100);
                        
                        continue;
lbl427:
                        // 1 sources

                        v101 = var25_17 instanceof ValueSetting5;
                    
                        
                        if (v101) {
                        }
                        ** GOTO lbl448
                    
                        v104 = new Object[1];
                        v104[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent29((ValueSetting5)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v104)));
                        v105 = new Object[1];
                        v105[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v105);
                        
                        continue;
lbl448:
                        // 1 sources

                        v106 = var25_17 instanceof ValueSetting3;
                    
                        
                        if (v106) {
                        }
                        ** GOTO lbl469
                    
                        v109 = new Object[1];
                        v109[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent13((ValueSetting3)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v109)));
                        v110 = new Object[1];
                        v110[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v110);
                        
                        continue;
lbl469:
                        // 1 sources

                        v111 = var25_17 instanceof OptionBaseSubclass3;
                    
                        
                        if (v111) {
                        }
                        ** GOTO lbl490
                    
                        v114 = new Object[1];
                        v114[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent9((OptionBaseSubclass3)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v114)));
                        v115 = new Object[1];
                        v115[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v115);
                        
                        continue;
lbl490:
                        // 1 sources

                        v116 = var25_17 instanceof OptionBaseSubclass;
                    
                        
                        if (v116) {
                        }
                        ** GOTO lbl511
                    
                        v119 = new Object[1];
                        v119[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent25((OptionBaseSubclass)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v119)));
                        v120 = new Object[1];
                        v120[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v120);
                        
                        continue;
lbl511:
                        // 1 sources

                        v121 = var25_17 instanceof TtfSetting;
                    
                        
                        if (v121) {
                        }
                        ** GOTO lbl532
                    
                        v124 = new Object[1];
                        v124[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent18((TtfSetting)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v124)));
                        v125 = new Object[1];
                        v125[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v125);
                        
                        continue;
lbl532:
                        // 1 sources

                        v126 = var25_17 instanceof ValueSetting7;
                    
                        
                        
                        if (!v126) continue;
                    
                        v129 = new Object[1];
                        v129[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        this.k.add(new ClientComponent31((ValueSetting7)var25_17, (GuiHelper4)this, var28_20, var22_15, var30_21, SettingElement8.a(v129)));
                    
                        v131 = new Object[1];
                        v131[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-5371662946942820208L, (long)var9_6);
                        var22_15 += SettingElement8.a(v131);
                    }
                    
                    v132 = this.q;
                
                    {
                        if (v132 == null) break block174;
                    }
                    v135 = new Object[1];
                    v135[0] = var15_9;
                    for (Object var25_17 : this.q.a(v135)) {
                        v136 = new Object[6];
                        v136[5] = var7_5;
                        v136[4] = var13_8;
                        v136[3] = 0.0;
                        v136[2] = var3_3;
                        v136[1] = this;
                        v136[0] = var25_17;
                        var26_19 = this.a(v136);
                        
                        
                        v137 = var26_19;
                    
                    
                        {
                            if (v137 == null) continue;
                        }
                        this.m.add(var26_19);
                        this.o.put(var25_17, var26_19);
                        v141 = new Object[3];
                        v141[2] = var11_7;
                        v141[1] = var26_19;
                        v141[0] = var25_17;
                        this.c(v141);
                    }
                }
                
                v142 = var1_1;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)v142, (Object)new Object[0], (long)-5415254701184612719L, (long)var9_6) != LimitedPopupMode.Normal) break block175;
                }
                var32_22 = var1_1;
                this.r[0] = new GuiHelper7(GuiIcon.POWER, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$0(dev.boze.client.systems.modules.Module ), ()V)((Module)var32_22), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)-5313453752781516987L, (long)var9_6));
                var33_23 = var1_1;
                this.r[1] = new GuiHelper7(GuiIcon.TUNE, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$1(dev.boze.client.systems.modules.Module ), ()V)((Module)var33_23), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)-5197725375128197227L, (long)var9_6));
            }
            
            
            if (var1_1 == Configs.x) break block176;
        
            v146 = var1_1;
        
            
            if (v146 != Fonts.x) {
                var34_24 = var1_1;
                this.r[2] = new GuiHelper7(GuiIcon.VIEW_LIST, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$2(dev.boze.client.systems.modules.Module ), ()V)((Module)var34_24), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)-5300974444273812190L, (long)var9_6));
            }
        
        }
        
        v149 = this.r;
        v150 = 3;
        v151 = v152;
        v153 = v152;
        v154 = var1_1.o != false ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
    
        var36_25 = var1_1;
        var35_26 = this;
        v151(v154, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$new$3(dev.boze.client.systems.modules.Module ), ()V)((SettingElement8)var35_26, (Module)var36_25), (ToggleOption)ZkmStringPool.a("r", (Object)new Object[0], (long)-5331754630246259592L, (long)var9_6));
        v149[v150] = v153;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [213[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
    private double b(Object[] objectArray) {
        GuiHelper3 guiHelper3;
        block26: {
            GuiHelper3 guiHelper32;
            block27: {
                double d;
                double d2;
                guiHelper32 = (GuiHelper3)objectArray[0];
                double d3 = (Double)objectArray[1];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[2];
                int n = (Integer)objectArray[3];
                int n2 = (Integer)objectArray[4];
                long l = (Long)objectArray[5];
                float f = ((Float)objectArray[6]).floatValue();
                long l2 = l = C ^ l;
                long l3 = l2 ^ 0x6C095AF7C2A8L;
                long l4 = l2 ^ 0x6BA359D5CAAAL;
                long l5 = l2 ^ 0x552D3A7096C1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3134925715473808402L, (long)l);
                
                d2 = guiHelper32.i.g == null ? a * 3.0 : a * 3.0 * 2.0;
            
                double d4 = d2;
                
                guiHelper32.d = this.d + d4;
                guiHelper32.e = this.e + d3;
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = Float.valueOf(f);
                objectArray2[3] = n2;
                objectArray2[2] = n;
                objectArray2[1] = guiGraphicsExtractor;
                objectArray2[0] = l3;
                guiHelper32.a(objectArray2);
                guiHelper3 = guiHelper32;
                if (callSite == null) break block26;
            
                {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    if (!guiHelper3.i.d(objectArray3)) break block27;
                    d = guiHelper32.g;
                }
                if (d > 0.0) {
                    if (guiHelper32.j != null) {
                        Object[] objectArray4 = new Object[6];
                        objectArray4[5] = guiHelper32.j;
                        objectArray4[4] = guiHelper32.g;
                        objectArray4[3] = d4;
                        objectArray4[2] = this.e + d3;
                        objectArray4[1] = l4;
                        objectArray4[0] = this.d;
                        FloatState5.g(objectArray4);
                    }
                    
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-3038764289424752851L, (long)l) == false) break block27;
                
                    {
                        Object[] objectArray5 = new Object[6];
                        objectArray5[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2989785237058006868L, (long)l);
                        objectArray5[4] = guiHelper32.g;
                        objectArray5[3] = a;
                        objectArray5[2] = this.e + d3;
                        objectArray5[1] = l4;
                        objectArray5[0] = this.d;
                        FloatState5.g(objectArray5);
                        if (guiHelper32.i.g == null) break block27;
                    }
                    Object[] objectArray6 = new Object[6];
                    objectArray6[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2989785237058006868L, (long)l);
                    objectArray6[4] = guiHelper32.g;
                    objectArray6[3] = a;
                    objectArray6[2] = this.e + d3;
                    objectArray6[1] = l4;
                    objectArray6[0] = this.d + a;
                    FloatState5.g(objectArray6);
                }
            }
            guiHelper3 = guiHelper32;
        }
        return guiHelper3.g;
    }

    private double c(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        float f = ((Float)objectArray[3]).floatValue();
        double d = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = l = C ^ l;
        long l3 = l2 ^ 0x1D5821C5BE31L;
        long l4 = l2 ^ 0x5E9564971070L;
        Iterator iterator = this.n.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)4289099202887658517L, (long)l);
        while (iterator.hasNext()) {
            block7: {
                GuiHelper5 guiHelper5 = (GuiHelper5)iterator.next();
                
                if (callSite == null) break block7;
            
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = guiHelper5;
                if (!this.k(objectArray2)) {
                    continue;
                }
                Object[] objectArray3 = new Object[7];
                objectArray3[6] = l3;
                objectArray3[5] = Float.valueOf(f);
                objectArray3[4] = n2;
                objectArray3[3] = n;
                objectArray3[2] = guiGraphicsExtractor;
                objectArray3[1] = d;
                objectArray3[0] = guiHelper5;
                d += this.d(objectArray3);
            }
            if (callSite != null) continue;
        }
        return d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double d(Object[] var1_1) {
        block38: {
            block39: {
                block37: {
                    var9_2 = (GuiHelper5)var1_1[0];
                    var6_3 = (Double)var1_1[1];
                    var3_4 = (GuiGraphicsExtractor)var1_1[2];
                    var8_5 = (Integer)var1_1[3];
                    var10_6 = (Integer)var1_1[4];
                    var2_7 = ((Float)var1_1[5]).floatValue();
                    var4_8 = (Long)var1_1[6];
                    v0 = var4_8 = SettingElement8.C ^ var4_8;
                    var11_9 = v0 ^ 32649187968294L;
                    var13_10 = v0 ^ 92853482080107L;
                    var15_11 = v0 ^ 92192042569577L;
                    var18_12 = var9_2.i.getParent();
                    var17_13 = ZkmStringPool.a("r", (long)-2756275008736637393L, (long)var4_8);
                    
                    if (var18_12 != null) {
                    }
                    ** GOTO lbl-1000
                
                    {
                        v3 = new Object[2];
                        v3[1] = var11_9;
                        v3[0] = var18_12;
                        v4 = this.n(v3);
                        ** if (var17_13 == null) goto lbl-1000
                    }
lbl-1000:
                    // 1 sources

                    {
                        ** if (v4) goto lbl-1000
lbl-1000:
                        // 1 sources

                        {
                            v4 = true;
                            ** GOTO lbl36
                        }
                    }
lbl-1000:
                    // 1 sources

                    {
                        break block37;
                    }
lbl-1000:
                    // 2 sources

                    {
                        v4 = false;
                    }
                }
                var19_14 = v4;
                
                v5 = var19_14 != false ? SettingElement8.a * 3.0 * 2.0 : SettingElement8.a * 3.0;
            
                var20_15 = v5;
                
                var9_2.d = this.d + var20_15;
                var9_2.e = this.e + var6_3;
                v7 = new Object[5];
                v7[4] = Float.valueOf(var2_7);
                v7[3] = var10_6;
                v7[2] = var8_5;
                v7[1] = var3_4;
                v7[0] = var15_11;
                var9_2.a(v7);
                v8 = var9_2.g;
                if (var17_13 == null) break block38;
            
                {
                    if (!(v8 > 0.0)) break block39;
                    ** if (var9_2.j == null) goto lbl126
                }
lbl-1000:
                // 1 sources

                {
                    v17 = new Object[6];
                    v17[5] = var9_2.j;
                    v17[4] = var9_2.g;
                    v17[3] = var20_15;
                    v17[2] = this.e + var6_3;
                    v17[1] = var13_10;
                    v17[0] = this.d;
                    FloatState5.g(v17);
                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)-2876361816270376212L, (long)var4_8) != false) {
                        v18 = new Object[6];
                        v18[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2647243591655203475L, (long)var4_8);
                        v18[4] = var9_2.g;
                        v18[3] = SettingElement8.a;
                        v18[2] = this.e + var6_3;
                        v18[1] = var13_10;
                        v18[0] = this.d;
                        FloatState5.g(v18);
                        if (var19_14) {
                            v19 = new Object[6];
                            v19[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)-2647243591655203475L, (long)var4_8);
                            v19[4] = var9_2.g;
                            v19[3] = SettingElement8.a;
                            v19[2] = this.e + var6_3;
                            v19[1] = var13_10;
                            v19[0] = this.d + SettingElement8.a;
                            FloatState5.g(v19);
                        }
                    }
                }
            }
            v8 = var9_2.g;
        }
        return v8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(GuiHelper3 guiHelper3) {
        ValueSetting7 valueSetting7;
        long l;
        block10: {
            block11: {
                l = C ^ 0x22C8AFA27E8BL;
                CallSite callSite = ZkmStringPool.a("r", (long)2625580285035262975L, (long)l);
                
                valueSetting7 = this.w;
                if (callSite == null) break block10;
            
                {
                    if (valueSetting7 != null) break block11;
                    if (guiHelper3.i.e != null) return false;
                }
                return true;
            }
            valueSetting7 = guiHelper3.i.e;
        }
        
        if (valueSetting7 != this.w) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(GuiHelper3 guiHelper3) {
        OptionBase optionBase;
        CallSite callSite;
        long l;
        block17: {
            block18: {
                block15: {
                    block16: {
                        l = C ^ 0x2030EC7C3D9EL;
                        callSite = ZkmStringPool.a("r", (long)7456533421579694314L, (long)l);
                        
                        optionBase = this.w;
                        if (callSite == null) break block15;
                    
                        {
                            if (optionBase != null) break block16;
                            if (guiHelper3.i.e != null) return false;
                        }
                        return true;
                    }
                    optionBase = guiHelper3.i.e;
                }
                
                if (callSite == null) break block17;
            
                {
                    if (optionBase != this.w) break block18;
                    return true;
                }
            }
            optionBase = guiHelper3.i;
        }
        ValueSetting7 valueSetting7 = optionBase;
        
        boolean bl = valueSetting7 instanceof ValueSetting7;
        if (callSite == null) return bl;
        if (!bl) return false;
    
        ValueSetting7 valueSetting72 = valueSetting7;
        return valueSetting72.a(new Object[0]);
    }

    private double e(Object[] objectArray) {
        GuiHelper3 guiHelper3 = (GuiHelper3)objectArray[0];
        int n = (Integer)objectArray[1];
        double d = (Double)objectArray[2];
        long l = (Long)objectArray[3];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[4];
        int n2 = (Integer)objectArray[5];
        int n3 = (Integer)objectArray[6];
        float f = ((Float)objectArray[7]).floatValue();
        Set set = (Set)objectArray[8];
        long l2 = (l = C ^ l) ^ 0x2DCCCC2034DFL;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = set;
        objectArray2[7] = l2;
        objectArray2[6] = Float.valueOf(f);
        objectArray2[5] = n3;
        objectArray2[4] = n2;
        objectArray2[3] = guiGraphicsExtractor;
        objectArray2[2] = d;
        objectArray2[1] = n;
        objectArray2[0] = guiHelper3.i;
        d = this.f(objectArray2);
        Object[] objectArray3 = new Object[9];
        objectArray3[8] = set;
        objectArray3[7] = l2;
        objectArray3[6] = Float.valueOf(f);
        objectArray3[5] = n3;
        objectArray3[4] = n2;
        objectArray3[3] = guiGraphicsExtractor;
        objectArray3[2] = d;
        objectArray3[1] = n;
        objectArray3[0] = guiHelper3.i.g;
        d = this.f(objectArray3);
        Object[] objectArray4 = new Object[9];
        objectArray4[8] = set;
        objectArray4[7] = l2;
        objectArray4[6] = Float.valueOf(f);
        objectArray4[5] = n3;
        objectArray4[4] = n2;
        objectArray4[3] = guiGraphicsExtractor;
        objectArray4[2] = d;
        objectArray4[1] = n;
        objectArray4[0] = guiHelper3.i.e;
        return this.f(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double f(Object[] objectArray) {
        List list;
        long l;
        long l2;
        long l3;
        Set set;
        long l4;
        float f;
        int n;
        int n2;
        GuiGraphicsExtractor guiGraphicsExtractor;
        double d;
        int n3;
        OptionBase optionBase;
        block26: {
            block25: {
                OptionBase optionBase2;
                optionBase = (OptionBase)objectArray[0];
                n3 = (Integer)objectArray[1];
                d = (Double)objectArray[2];
                guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[3];
                n2 = (Integer)objectArray[4];
                n = (Integer)objectArray[5];
                f = ((Float)objectArray[6]).floatValue();
                l4 = (Long)objectArray[7];
                set = (Set)objectArray[8];
                long l5 = l4 = C ^ l4;
                l3 = l5 ^ 0x51517A965D92L;
                l2 = l5 ^ 0x129C3FC4F3D3L;
                l = l5 ^ 0x4B2019DB814BL;
                CallSite callSite = ZkmStringPool.a("r", (long)-2871399864945324106L, (long)l4);
                
                optionBase2 = optionBase;
            
                {
                    if (optionBase2 != null) break block25;
                    return d;
                }
            }
            list = (List)this.p.get(optionBase);
            
            if (list == null) return d;
        
            {
                boolean bl = set.contains(optionBase);
                if (!bl) break block26;
                return d;
            }
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this::a;
        objectArray2[2] = optionBase;
        objectArray2[1] = n3;
        objectArray2[0] = l;
        
        if (this.g(objectArray2)) {
            return d;
        }
    
        Iterator iterator = list.iterator();
        while (true) {
            boolean bl;
            if (!iterator.hasNext()) {
                set.add(optionBase);
                return d;
            }
            GuiHelper5 guiHelper5 = (GuiHelper5)iterator.next();
            
            
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = guiHelper5;
            bl = this.k(objectArray3);
        
        
            {
                if (!bl) continue;
            }
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = l3;
            objectArray4[5] = Float.valueOf(f);
            objectArray4[4] = n;
            objectArray4[3] = n2;
            objectArray4[2] = guiGraphicsExtractor;
            objectArray4[1] = d;
            objectArray4[0] = guiHelper5;
            d += this.d(objectArray4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        OptionBase optionBase = (OptionBase)objectArray[2];
        Predicate predicate = (Predicate)objectArray[3];
        l = C ^ l;
        int n2 = n + 1;
        CallSite callSite = ZkmStringPool.a("r", (long)389178783954539254L, (long)l);
        while (n2 < this.k.size()) {
            block41: {
                boolean bl;
                block42: {
                    boolean bl2;
                    boolean bl3;
                    boolean bl4;
                    GuiHelper4 guiHelper4 = (GuiHelper4)this.k.get(n2);
                    
                    boolean bl5;
                    
                    bl5 = guiHelper4 instanceof GuiHelper3;
                
                    if (!bl5) break block41;
                
                    GuiHelper3 guiHelper3 = (GuiHelper3)guiHelper4;
                    
                    bl4 = guiHelper3 instanceof ClientComponent27;
                
                    {
                        if (bl4 && ZkmStringPool.a("r", (Object)new Object[0], (long)463043907761447883L, (long)l) == IconsBindMode.Bind) break block41;
                    }
                    
                    if (!predicate.test(guiHelper3)) {
                        break block41;
                    }
                
                    {
                        bl = guiHelper3.i.g == optionBase;
                    }
                    
                    bl3 = bl;
                
                    {
                        if (bl3) break block42;
                        bl2 = optionBase instanceof ValueSetting7;
                    }
                    if (bl2) {
                        bl = guiHelper3.i.e == optionBase;
                    }
                }
                
                if (bl) {
                    return true;
                }
            
            }
            ++n2;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        boolean bl;
        long l;
        ClientAccessor10 clientAccessor10;
        Predicate predicate;
        Set set;
        int n;
        GuiHelper3 guiHelper3;
        block12: {
            CallSite callSite;
            long l2;
            block10: {
                block11: {
                    guiHelper3 = (GuiHelper3)objectArray[0];
                    n = (Integer)objectArray[1];
                    l2 = (Long)objectArray[2];
                    set = (Set)objectArray[3];
                    predicate = (Predicate)objectArray[4];
                    clientAccessor10 = (ClientAccessor10)objectArray[5];
                    l = (l2 = C ^ l2) ^ 0xF9D610152C9L;
                    callSite = ZkmStringPool.a("r", (long)-49830613039159074L, (long)l2);
                    
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = clientAccessor10;
                    objectArray2[4] = predicate;
                    objectArray2[3] = set;
                    objectArray2[2] = n;
                    objectArray2[1] = guiHelper3.i;
                    objectArray2[0] = l;
                    bl = this.i(objectArray2);
                    if (callSite == null) break block10;
                
                    if (!bl) break block11;
                    return true;
                }
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = clientAccessor10;
                objectArray3[4] = predicate;
                objectArray3[3] = set;
                objectArray3[2] = n;
                objectArray3[1] = guiHelper3.i.g;
                objectArray3[0] = l;
                bl = this.i(objectArray3);
            }
            
            if (callSite == null) return bl;
        
            if (!bl) break block12;
            return true;
        }
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = clientAccessor10;
        objectArray4[4] = predicate;
        objectArray4[3] = set;
        objectArray4[2] = n;
        objectArray4[1] = guiHelper3.i.e;
        objectArray4[0] = l;
        bl = this.i(objectArray4);
        return bl;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean i(Object[] objectArray) {
        List list;
        long l;
        ClientAccessor10 clientAccessor10;
        Set set;
        OptionBase optionBase;
        long l2;
        block30: {
            long l3;
            Predicate predicate;
            int n;
            block29: {
                boolean bl;
                block28: {
                    OptionBase optionBase2;
                    l2 = (Long)objectArray[0];
                    optionBase = (OptionBase)objectArray[1];
                    n = (Integer)objectArray[2];
                    set = (Set)objectArray[3];
                    predicate = (Predicate)objectArray[4];
                    clientAccessor10 = (ClientAccessor10)objectArray[5];
                    long l4 = l2 = C ^ l2;
                    l = l4 ^ 0x579CE78DA79L;
                    l3 = l4 ^ 0x5CC5E867A8E1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-1041269480280791524L, (long)l2);
                    
                    optionBase2 = optionBase;
                
                    if (optionBase2 != null) break block28;
                    return false;
                }
                list = (List)this.p.get(optionBase);
                if (list == null) return false;
                
                bl = set.contains(optionBase);
            
                if (!bl) break block29;
                return false;
                {
                    catch (MatchException matchException) {
                        
                        throw ZkmStringPool.a("r", (Object)matchException, (long)-873525882095335473L, (long)l2);
                    
                    }
                }
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = predicate;
            objectArray2[2] = optionBase;
            objectArray2[1] = n;
            objectArray2[0] = l3;
            
            if (!this.g(objectArray2)) break block30;
            return false;
        
        }
        for (GuiHelper5 guiHelper5 : list) {
            boolean bl;
            
            
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = guiHelper5;
            bl = this.k(objectArray3);
        
        
            if (!bl) {
                continue;
            }
            
            
            if (!clientAccessor10.a(guiHelper5)) continue;
        
            set.add(optionBase);
            return true;
        
        }
        set.add(optionBase);
        return false;
    }

    private boolean j(Object[] objectArray) {
        ClientAccessor10 clientAccessor10 = (ClientAccessor10)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = C ^ l) ^ 0x1337C1050BCCL;
        Iterator iterator = this.n.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)2322094490062796713L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            GuiHelper5 guiHelper5 = (GuiHelper5)iterator.next();
            
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = guiHelper5;
            bl = this.k(objectArray2);
        
        
            if (!bl) {
                continue;
            }
            
            if (!clientAccessor10.a(guiHelper5)) continue;
        
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private OptionBase a(Object[] objectArray) {
        EntityHelper entityHelper;
        long l;
        Option option;
        long l2;
        block18: {
            Option option2;
            block17: {
                CallSite callSite;
                block15: {
                    block16: {
                        l2 = (Long)objectArray[0];
                        option = (Option)objectArray[1];
                        l = (l2 = C ^ l2) ^ 0x41AE46B7BC3DL;
                        callSite = ZkmStringPool.a("r", (long)-6925783968207927182L, (long)l2);
                        
                        option2 = option;
                        if (callSite == null) break block15;
                    
                        {
                            if (option2 != null) break block16;
                            return null;
                        }
                    }
                    option2 = option;
                }
                
                if (callSite == null) break block17;
            
                {
                    if (!(option2 instanceof ClientAccessor8)) break block18;
                }
                option2 = option;
            }
            ClientAccessor8 clientAccessor8 = (ClientAccessor8)((Object)option2);
            return clientAccessor8.a(new Object[0]);
        }
        
        entityHelper = this.q;
    
        {
            if (entityHelper == null) return null;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = option;
        objectArray2[0] = l;
        return this.q.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean k(Object[] objectArray) {
        Option option;
        long l;
        long l2;
        block8: {
            Option option2;
            block9: {
                GuiHelper5 guiHelper5 = (GuiHelper5)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = C ^ l2) ^ 0x1905ECDE2966L;
                option2 = guiHelper5.i;
                CallSite callSite = ZkmStringPool.a("r", (long)8646627296576659566L, (long)l2);
                
                option = option2;
                if (callSite == null) break block8;
            
                if (option.isVisible()) break block9;
                return false;
            }
            option = option2.getParent();
        }
        Option option3 = option;
        
        if (option3 == null) {
            return true;
        }
    
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = option3;
        objectArray2[0] = l;
        return this.l(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean l(Object[] var1_1) {
        block88: {
            block82: {
                block93: {
                    block87: {
                        block92: {
                            block86: {
                                block91: {
                                    block85: {
                                        block90: {
                                            block84: {
                                                block89: {
                                                    block83: {
                                                        block81: {
                                                            block80: {
                                                                var2_2 = (Long)var1_1[0];
                                                                var4_3 = (Option)var1_1[1];
                                                                v0 = var2_2 = SettingElement8.C ^ var2_2;
                                                                var5_4 = v0 ^ 90312889687051L;
                                                                var7_5 = v0 ^ 24155543783750L;
                                                                var9_6 = v0 ^ 79851338121594L;
                                                                var11_7 = v0 ^ 107848563179564L;
                                                                var13_8 = ZkmStringPool.a("r", (long)185692741706880259L, (long)var2_2);
                                                                
                                                                if (var4_3 == null) {
                                                                    return true;
                                                                }
                                                            
                                                                v2 = new Object[2];
                                                                v2[1] = var4_3;
                                                                v2[0] = var9_6;
                                                                var14_9 = this.a(v2);
                                                                
                                                                if (var14_9 != null) {
                                                                }
                                                                ** GOTO lbl-1000
                                                            
                                                                
                                                                v4 = new Object[1];
                                                                v4[0] = var11_7;
                                                                v5 = var14_9.d(v4);
                                                            
                                                                {
                                                                    if (v5) break block80;
                                                                    return false;
                                                                }
                                                            }
                                                            
                                                            if (!(var14_9 instanceof ValueSetting7)) break block81;
                                                        
                                                            var16_10 = (ValueSetting7)var14_9;
                                                            v9 = new Object[2];
                                                            v9[1] = var16_10;
                                                            v9[0] = var7_5;
                                                            return this.m(v9);
                                                        }
                                                        var15_16 = var14_9.c(new Object[0]);
                                                        
                                                        break block82;
                                                    
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v12 = var4_3 instanceof dev.boze.api.option.ToggleOption;
                                                        }
                                                        if (!v12) ** GOTO lbl88
                                                        var16_11 = (GuiHelper5)this.o.get(var4_3);
                                                        
                                                        v13 = var16_11;
                                                    
                                                        {
                                                            if (!(v13 instanceof SettingElement4)) break block83;
                                                        }
                                                        var17_17 = (SettingElement4)var16_11;
                                                        
                                                        if (!var17_17.o) break block83;
                                                    
                                                        v17 = true;
                                                        break block89;
                                                    }
                                                    v17 = false;
                                                }
                                                var15_16 = v17;
                                                
                                                break block82;
lbl88:
                                                // 1 sources

                                                v18 = var4_3 instanceof SliderOption;
                                            
                                                
                                                if (v18) {
                                                }
                                                ** GOTO lbl122
                                            
                                                var16_12 = (GuiHelper5)this.o.get(var4_3);
                                                
                                                v21 = var16_12;
                                            
                                                {
                                                    if (!(v21 instanceof SettingElement3)) break block84;
                                                }
                                                var17_18 = (SettingElement3)var16_12;
                                                
                                                if (!var17_18.o) break block84;
                                            
                                                v25 = true;
                                                break block90;
                                            }
                                            v25 = false;
                                        }
                                        var15_16 = v25;
                                        
                                        break block82;
lbl122:
                                        // 1 sources

                                        v26 = var4_3 instanceof dev.boze.api.option.ModeOption;
                                    
                                        
                                        if (v26) {
                                        }
                                        ** GOTO lbl156
                                    
                                        var16_13 = (GuiHelper5)this.o.get(var4_3);
                                        
                                        v29 = var16_13;
                                    
                                        {
                                            if (!(v29 instanceof SettingElement13)) break block85;
                                        }
                                        var17_19 = (SettingElement13)var16_13;
                                        
                                        if (!var17_19.n) break block85;
                                    
                                        v33 = true;
                                        break block91;
                                    }
                                    v33 = false;
                                }
                                var15_16 = v33;
                                
                                break block82;
lbl156:
                                // 1 sources

                                v34 = var4_3 instanceof BindOption;
                            
                                
                                if (v34) {
                                }
                                ** GOTO lbl190
                            
                                var16_14 = (GuiHelper5)this.o.get(var4_3);
                                
                                v37 = var16_14;
                            
                                {
                                    if (!(v37 instanceof SettingElement11)) break block86;
                                }
                                var17_20 = (SettingElement11)var16_14;
                                
                                if (!var17_20.o) break block86;
                            
                                v41 = true;
                                break block92;
                            }
                            v41 = false;
                        }
                        var15_16 = v41;
                        
                        break block82;
lbl190:
                        // 1 sources

                        v42 = var4_3 instanceof ParentOption;
                    
                        
                        if (v42) {
                        }
                        ** GOTO lbl224
                    
                        var16_15 = (GuiHelper5)this.o.get(var4_3);
                        
                        v45 = var16_15;
                    
                        {
                            if (!(v45 instanceof SettingElement1)) break block87;
                        }
                        var17_21 = (SettingElement1)var16_15;
                        
                        if (!var17_21.n) break block87;
                    
                        v49 = true;
                        break block93;
                    }
                    v49 = false;
                }
                var15_16 = v49;
                
                break block82;
lbl224:
                // 1 sources

                v50 = true;
            
                var15_16 = v50;
            }
            
            v52 = var15_16;
        
            {
                if (v52) break block88;
                return false;
            }
        }
        v55 = new Object[2];
        v55[1] = var4_3.getParent();
        v55[0] = var5_4;
        return this.l(v55);
    }

    private boolean m(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        ValueSetting7 valueSetting7 = (ValueSetting7)objectArray[1];
        l = C ^ l;
        
        bl = this.w == valueSetting7;
    
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean n(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        CallSite callSite;
        long l;
        Option option;
        block19: {
            block20: {
                Option option2;
                block17: {
                    block18: {
                        option = (Option)objectArray[0];
                        l = (Long)objectArray[1];
                        l = C ^ l;
                        callSite = ZkmStringPool.a("r", (long)-4570324686650321150L, (long)l);
                        
                        option2 = option;
                        if (callSite == null) break block17;
                    
                        if (option2 != null) break block18;
                        return false;
                    }
                    option2 = option;
                }
                
                bl2 = option2 instanceof PageOption;
                if (callSite == null) break block19;
            
                if (!bl2) break block20;
                return true;
            }
            bl2 = option instanceof ClientAccessor8;
        }
        
        if (callSite == null) return bl2;
        if (!bl2) return false;
    
        ClientAccessor8 clientAccessor8 = (ClientAccessor8)((Object)option);
        
        bl = clientAccessor8.a(new Object[0]) instanceof ValueSetting7;
    
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private GuiHelper5 a(Object[] var1_1) {
        block33: {
            block34: {
                block31: {
                    block32: {
                        block29: {
                            block30: {
                                block27: {
                                    block28: {
                                        block25: {
                                            block26: {
                                                block24: {
                                                    var3_2 = (Option)var1_1[0];
                                                    var2_3 = (GuiHelper4)var1_1[1];
                                                    var4_4 = (Double)var1_1[2];
                                                    var6_5 = (Double)var1_1[3];
                                                    var8_6 = (Long)var1_1[4];
                                                    var10_7 = (Double)var1_1[5];
                                                    var12_8 = (var8_6 = SettingElement8.C ^ var8_6) ^ 122385700642472L;
                                                    var15_9 = var3_2.getParent();
                                                    var14_10 = ZkmStringPool.a("r", (long)-4453553683824552543L, (long)var8_6);
                                                    
                                                    if (var15_9 != null) {
                                                    }
                                                    ** GOTO lbl-1000
                                                
                                                    {
                                                        v2 = new Object[2];
                                                        v2[1] = var12_8;
                                                        v2[0] = var15_9;
                                                        v3 = this.n(v2);
                                                        ** if (var14_10 == null) goto lbl-1000
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        ** if (v3) goto lbl-1000
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            v3 = true;
                                                            ** GOTO lbl32
                                                        }
                                                    }
lbl-1000:
                                                    // 1 sources

                                                    {
                                                        break block24;
                                                    }
lbl-1000:
                                                    // 2 sources

                                                    {
                                                        v3 = false;
                                                    }
                                                }
                                                var16_11 = v3;
                                                
                                                v4 = var16_11 != false ? SettingElement8.a * 3.0 * 2.0 : SettingElement8.a * 3.0;
                                            
                                                var17_12 = v4;
                                                var19_13 = var4_4 + var17_12;
                                                var21_14 = var10_7 - var17_12;
                                                
                                                v6 = var3_2 instanceof dev.boze.api.option.ToggleOption;
                                                if (var14_10 == null) break block25;
                                                if (!v6) break block26;
                                            
                                                var23_15 = (dev.boze.api.option.ToggleOption)var3_2;
                                                v8 = new Object[1];
                                                v8[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6);
                                                return new SettingElement4(var23_15, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v8));
                                            }
                                            v6 = var3_2 instanceof SliderOption;
                                        }
                                        
                                        if (var14_10 == null) break block27;
                                        if (!v6) break block28;
                                    
                                        var24_16 = (SliderOption)var3_2;
                                        v10 = new Object[1];
                                        v10[0] = (double)(ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6) + 4);
                                        return new SettingElement3(var24_16, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v10));
                                    }
                                    v6 = var3_2 instanceof dev.boze.api.option.ModeOption;
                                }
                                
                                if (var14_10 == null) break block29;
                                if (!v6) break block30;
                            
                                var25_17 = (dev.boze.api.option.ModeOption)var3_2;
                                v12 = new Object[1];
                                v12[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6);
                                return new SettingElement13(var25_17, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v12));
                            }
                            v6 = var3_2 instanceof BindOption;
                        }
                        
                        if (var14_10 == null) break block31;
                        if (!v6) break block32;
                    
                        var26_18 = (BindOption)var3_2;
                        v14 = new Object[1];
                        v14[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6);
                        return new SettingElement11(var26_18, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v14));
                    }
                    v6 = var3_2 instanceof ParentOption;
                }
                
                if (var14_10 == null) break block33;
                if (!v6) break block34;
            
                var27_19 = (ParentOption)var3_2;
                v16 = new Object[1];
                v16[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6);
                return new SettingElement1(var27_19, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v16));
            }
            
            v6 = var3_2 instanceof ColorOption;
        
        }
        if (v6) {
            var28_20 = (ColorOption)var3_2;
            v18 = new Object[1];
            v18[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)-4521851509421239077L, (long)var8_6);
            return new SettingElement12(var28_20, var2_3, var19_13, var6_5, var21_14, SettingElement8.a(v18));
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block5: {
            GuiHelper5 guiHelper5;
            block6: {
                Option option = (Option)objectArray[0];
                guiHelper5 = (GuiHelper5)objectArray[1];
                long l = (Long)objectArray[2];
                long l2 = (l = C ^ l) ^ 0x536CCFE0BCDEL;
                Option option2 = option.getParent();
                CallSite callSite = ZkmStringPool.a("r", (long)9166986209590438055L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = option2;
                objectArray2[0] = l2;
                OptionBase optionBase2 = this.a(objectArray2);
                
                if (callSite == null) break block5;
            
                {
                    if (optionBase2 == null) break block6;
                }
                optionBase2.b(new Object[0]);
                this.p.computeIfAbsent(optionBase2, optionBase -> new ArrayList()).add(guiHelper5);
                return;
            }
            this.n.add(guiHelper5);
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
    public boolean a(Object[] var1_1) {
        block198: {
            block209: {
                block207: {
                    block206: {
                        block205: {
                            block202: {
                                block204: {
                                    block203: {
                                        block199: {
                                            block201: {
                                                block200: {
                                                    block192: {
                                                        block208: {
                                                            block190: {
                                                                block191: {
                                                                    var3_2 = (Double)var1_1[0];
                                                                    var5_3 = (Double)var1_1[1];
                                                                    var7_4 = (Long)var1_1[2];
                                                                    var2_5 = (Integer)var1_1[3];
                                                                    v0 = var7_4;
                                                                    var9_6 = v0 ^ 119002350674597L;
                                                                    var11_7 = v0 ^ 58131553804188L;
                                                                    var13_8 = v0 ^ 0L;
                                                                    var15_9 = v0 ^ 135202893088832L;
                                                                    var17_10 = v0 ^ 19946144890497L;
                                                                    var19_11 = v0 ^ 0L;
                                                                    var21_12 = v0 ^ 97533932920990L;
                                                                    var23_13 = v0 ^ 98770946138614L;
                                                                    var25_14 = v0 ^ 19681506088266L;
                                                                    var27_15 = v0 ^ 62015935322940L;
                                                                    var32_16 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                                                                    
                                                                    v1 = this.i;
                                                                
                                                                    {
                                                                        if (ZkmStringPool.a("\u00fd", (Object)v1, (Object)new Object[0], (long)4569202196886104L, (long)var7_4) != LimitedPopupMode.Popup) break block190;
                                                                        v5 = new Object[7];
                                                                        v5[6] = this.j;
                                                                        v5[5] = this.f;
                                                                        v5[4] = var15_9;
                                                                        v5[3] = this.e;
                                                                        v5[2] = this.d;
                                                                        v5[1] = var5_3;
                                                                        v5[0] = var3_2;
                                                                        if (!SettingElement8.f(v5)) break block191;
                                                                    }
                                                                    var33_17 = (ClientComponent33)ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)181879697096335038L, (long)var7_4).get();
                                                                    
                                                                    
                                                                    if (var33_17 == null) return true;
                                                                
                                                                    SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                                                
                                                                    v8 = new Object[2];
                                                                    v8[1] = var25_14;
                                                                    v8[0] = var33_17;
                                                                    ClickGuiScreen.j.a(v8);
                                                                    return true;
                                                                }
                                                                v9 = new Object[4];
                                                                v9[3] = var2_5;
                                                                v9[2] = var19_11;
                                                                v9[1] = var5_3;
                                                                v9[0] = var3_2;
                                                                return super.a(v9);
                                                            }
                                                            
                                                            if (!this.i.o) break block192;
                                                        
                                                            var33_18 = new HashSet();
                                                            var34_19 = -1;
                                                            if (this.w == null) break block208;
                                                            for (var35_20 = 0; var35_20 < this.k.size(); ++var35_20) {
                                                                block193: {
                                                                    var36_21 = (GuiHelper4)this.k.get(var35_20);
                                                                    
                                                                    
                                                                    v11 = var36_21 instanceof ClientComponent31;
                                                                
                                                                    if (!v11) continue;
                                                                
                                                                    var37_26 = (ClientComponent31)var36_21;
                                                                    
                                                                    
                                                                    if (var37_26.m != this.w) continue;
                                                                
                                                                
                                                                    {
                                                                        v18 = new Object[4];
                                                                        v18[3] = var2_5;
                                                                        v18[2] = var13_8;
                                                                        v18[1] = var5_3;
                                                                        v18[0] = var3_2;
                                                                        if (!var37_26.a(v18)) break block193;
                                                                        return true;
                                                                    }
                                                                }
                                                                var42_27 = var2_5;
                                                                var40_28 = var5_3;
                                                                var38_29 = var3_2;
                                                                v19 = new Object[6];
                                                                v19[5] = (ClientAccessor10)LambdaMetafactory.metafactory(null, null, null, (Ldev/boze/client/gui/GuiHelper5;)Z, lambda$mouseClicked$0(double double int dev.boze.client.gui.GuiHelper5 ), (Ldev/boze/client/gui/GuiHelper5;)Z)((double)var38_29, (double)var40_28, (int)var42_27);
                                                                v19[4] = (Predicate<GuiHelper3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, b(dev.boze.client.gui.GuiHelper3 ), (Ldev/boze/client/gui/GuiHelper3;)Z)((SettingElement8)this);
                                                                v19[3] = var33_18;
                                                                v19[2] = var23_13;
                                                                v19[1] = var35_20;
                                                                v19[0] = var37_26;
                                                                
                                                                
                                                                if (this.h(v19)) {
                                                                    return true;
                                                                }
                                                            
                                                            
                                                                var34_19 = var35_20;
                                                                
                                                                break;
                                                            
                                                            }
                                                        }
                                                        for (var35_20 = 0; var35_20 < this.k.size(); ++var35_20) {
                                                            block195: {
                                                                var36_23 = (GuiHelper4)this.k.get(var35_20);
                                                                
                                                                
                                                                v23 = var36_23 instanceof GuiHelper3;
                                                            
                                                                if (!v23) continue;
                                                            
                                                                var37_26 = (GuiHelper3)var36_23;
                                                                
                                                                v26 = var35_20;
                                                            
                                                                {
                                                                    if (v26 == var34_19) continue;
                                                                }
                                                                
                                                                
                                                                if (!(var37_26 instanceof ClientComponent27)) break block195;
                                                            
                                                            
                                                                {
                                                                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4) == IconsBindMode.Bind) continue;
                                                                }
                                                            }
                                                            
                                                            
                                                            if (!this.b(var37_26)) {
                                                                continue;
                                                            }
                                                        
                                                        
                                                            v37 = new Object[4];
                                                            v37[3] = var2_5;
                                                            v37[2] = var19_11;
                                                            v37[1] = var5_3;
                                                            v37[0] = var3_2;
                                                            
                                                            
                                                            if (var37_26.a(v37)) {
                                                                return true;
                                                            }
                                                        
                                                        
                                                            var47_32 = var2_5;
                                                            var45_31 = var5_3;
                                                            var43_30 = var3_2;
                                                            v40 = new Object[6];
                                                            v40[5] = (ClientAccessor10)LambdaMetafactory.metafactory(null, null, null, (Ldev/boze/client/gui/GuiHelper5;)Z, lambda$mouseClicked$1(double double int dev.boze.client.gui.GuiHelper5 ), (Ldev/boze/client/gui/GuiHelper5;)Z)((double)var43_30, (double)var45_31, (int)var47_32);
                                                            v40[4] = (Predicate<GuiHelper3>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, b(dev.boze.client.gui.GuiHelper3 ), (Ldev/boze/client/gui/GuiHelper3;)Z)((SettingElement8)this);
                                                            v40[3] = var33_18;
                                                            v40[2] = var23_13;
                                                            v40[1] = var35_20;
                                                            v40[0] = var37_26;
                                                            
                                                            if (!this.h(v40)) continue;
                                                            return true;
                                                        
                                                        }
                                                        
                                                        v42 = this;
                                                    
                                                        {
                                                            if (v42.w != null) break block192;
                                                        }
                                                        
                                                        var52_33 = var2_5;
                                                        var50_34 = var5_3;
                                                        var48_35 = var3_2;
                                                        v45 = new Object[2];
                                                        v45[1] = var17_10;
                                                        v45[0] = (ClientAccessor10)LambdaMetafactory.metafactory(null, null, null, (Ldev/boze/client/gui/GuiHelper5;)Z, lambda$mouseClicked$2(double double int dev.boze.client.gui.GuiHelper5 ), (Ldev/boze/client/gui/GuiHelper5;)Z)((double)var48_35, (double)var50_34, (int)var52_33);
                                                        v46 = this.j(v45);
                                                    
                                                        {
                                                            if (!v46) break block192;
                                                            return true;
                                                        }
                                                    }
                                                    v49 = new Object[7];
                                                    v49[6] = this.j;
                                                    v49[5] = this.f;
                                                    v49[4] = var15_9;
                                                    v49[3] = this.e;
                                                    v49[2] = this.d;
                                                    v49[1] = var5_3;
                                                    v49[0] = var3_2;
                                                    
                                                    
                                                    if (!SettingElement8.f(v49)) break block198;
                                                
                                                
                                                    {
                                                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4) != IconsBindMode.Bind) break block199;
                                                        v57 = new Object[7];
                                                        v57[6] = this.A;
                                                        v57[5] = this.z;
                                                        v57[4] = var15_9;
                                                        v57[3] = this.y;
                                                        v57[2] = this.x;
                                                        v57[1] = var5_3;
                                                        v57[0] = var3_2;
                                                        v58 = SettingElement8.f(v57);
                                                    }
                                                    if (!v58) break block199;
                                                    if (ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)4569202196886104L, (long)var7_4) == LimitedPopupMode.Limited) {
                                                        v59 = new Object[4];
                                                        v59[3] = var2_5;
                                                        v59[2] = var19_11;
                                                        v59[1] = var5_3;
                                                        v59[0] = var3_2;
                                                        return super.a(v59);
                                                    }
                                                    
                                                    v60 = this.s;
                                                
                                                    {
                                                        if (!v60) break block200;
                                                    }
                                                    v63 = new Object[2];
                                                    v63[1] = var2_5;
                                                    v63[0] = false;
                                                    this.i.i.b(v63);
                                                    this.s = false;
                                                    BooleanState6.a = false;
                                                    return true;
                                                }
                                                
                                                
                                                if (var2_5 != 0) break block201;
                                            
                                            
                                                {
                                                    if (BooleanState6.a) break block201;
                                                }
                                                this.s = true;
                                                BooleanState6.a = true;
                                                SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                                return true;
                                            }
                                            
                                            
                                            if (var2_5 != 1) break block198;
                                        
                                        
                                            {
                                                ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[]{ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)88801726191786622L, (long)var7_4) == false}, (long)34186533012337696L, (long)var7_4);
                                            }
                                            SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                            return true;
                                        }
                                        
                                        
                                        if (var2_5 != 0) break block202;
                                    
                                        if (ZkmStringPool.a("r", (Object)new Object[0], (long)123945011807822878L, (long)var7_4) != IconsBindMode.Icons) break block203;
                                    
                                        for (GuiHelper7 var36_25 : this.r) {
                                            
                                            
                                            v73 = var36_25;
                                        
                                            if (v73 == null) {
                                                continue;
                                            }
                                        
                                            
                                            v76 = new Object[1];
                                            v76[0] = var11_7;
                                            if (!var36_25.a(v76)) {
                                                continue;
                                            }
                                        
                                            v78 = new Object[7];
                                            v78[6] = var36_25.f * 1.2;
                                            v78[5] = var36_25.f * 1.2;
                                            v78[4] = var15_9;
                                            v78[3] = var36_25.e - var36_25.f * 0.1;
                                            v78[2] = var36_25.d - var36_25.f * 0.1;
                                            v78[1] = var5_3;
                                            v78[0] = var3_2;
                                            
                                            
                                            if (!SettingElement8.f(v78)) continue;
                                        
                                            var36_25.b.run();
                                            return true;
                                        
                                        }
                                    }
                                    
                                    v81 = this;
                                
                                    {
                                        if (ZkmStringPool.a("\u00fd", (Object)v81.i, (Object)new Object[0], (long)4569202196886104L, (long)var7_4) != LimitedPopupMode.Limited) break block204;
                                    }
                                    v84 = new Object[4];
                                    v84[3] = var2_5;
                                    v84[2] = var19_11;
                                    v84[1] = var5_3;
                                    v84[0] = var3_2;
                                    return super.a(v84);
                                }
                                SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                                
                                v85 = new Object[2];
                                v85[1] = var9_6;
                                v85[0] = 340;
                                v86 = ClientComponent112.a(v85);
                            
                                {
                                    if (!v86) ** GOTO lbl500
                                    v90 = this.i;
                                    v91 = ZkmStringPool.a("\u00fd", (Object)this.i, (long)163173532268579002L, (long)var7_4) == false;
                                }
                                
                                ZkmStringPool.a("\u00fd", (Object)v90, (Object)new Object[]{v91}, (long)77566979240702817L, (long)var7_4);
                                v92 = ZkmStringPool.a("\u00fd", (Object)this.i, (long)240790966957297975L, (long)var7_4);
                                v93 = ZkmStringPool.a("\u00fd", (Object)this.i, (long)163173532268579002L, (long)var7_4) != false ? "Unhidden" : "Hidden";
                            
                                var29_36 = new Object[]{};
                                var30_38 = v93 + " from arraylist";
                                var31_40 = v92;
                                
                                v95 = new Object[4];
                                v95[3] = var29_36;
                                v95[2] = var30_38;
                                v95[1] = var31_40;
                                v95[0] = var21_12;
                                ChatImpl.d(v95);
                                return true;
lbl500:
                                // 1 sources

                                v96 = new Object[2];
                                v96[1] = var9_6;
                                v96[0] = 342;
                                v97 = ClientComponent112.a(v96);
                            
                                
                                
                                if (!v97) ** GOTO lbl539
                            
                            
                                {
                                    v102 = this.i;
                                    v103 = ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)6104684029562493L, (long)var7_4) == false;
                                }
                                
                                ZkmStringPool.a("\u00fd", (Object)v102, (Object)new Object[]{v103}, (long)69533947187672714L, (long)var7_4);
                                v104 = ZkmStringPool.a("\u00fd", (Object)this.i, (long)240790966957297975L, (long)var7_4);
                                v105 = ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)6104684029562493L, (long)var7_4) != false ? "Enabled" : "Disabled";
                            
                                var29_37 = new Object[]{};
                                var30_39 = v105 + " notifications";
                                var31_41 = v104;
                                
                                v107 = new Object[4];
                                v107[3] = var29_37;
                                v107[2] = var30_39;
                                v107[1] = var31_41;
                                v107[0] = var21_12;
                                ChatImpl.d(v107);
                                return true;
lbl539:
                                // 1 sources

                                v108 = new Object[1];
                                v108[0] = var27_15;
                                ZkmStringPool.a("\u00fd", (Object)this.i, (Object)v108, (long)278518961601095828L, (long)var7_4);
                                return true;
                            
                            }
                            
                            v110 = 1;
                        
                            {
                                if (var2_5 != v110) break block205;
                                v114 = this.i;
                                v115 = this.i.o == false;
                            }
                            
                            v114.o = v115;
                            v116 = this.r[3];
                            v117 = this.i.o != false ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
                        
                            v116.a = v117;
                            return true;
                        }
                        
                        v119 = var2_5;
                        v120 = 2;
                    
                        
                        if (v119 != v120) break block198;
                    
                        {
                            if (ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[0], (long)4569202196886104L, (long)var7_4) != LimitedPopupMode.Limited) break block206;
                        }
                        v125 = new Object[4];
                        v125[3] = var2_5;
                        v125[2] = var19_11;
                        v125[1] = var5_3;
                        v125[0] = var3_2;
                        return super.a(v125);
                    }
                    SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this.i, (long)163173532268579002L, (long)var7_4) != false) break block207;
                
                    v127 = true;
                    break block209;
                }
                v127 = false;
            }
            ZkmStringPool.a("\u00fd", (Object)this.i, (Object)new Object[]{v127}, (long)77566979240702817L, (long)var7_4);
            return true;
        }
        v128 = new Object[4];
        v128[3] = var2_5;
        v128[2] = var19_11;
        v128[1] = var5_3;
        v128[0] = var3_2;
        return super.a(v128);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean o(Object[] objectArray) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        long l;
        block20: {
            block21: {
                l = (Long)objectArray[0];
                long l2 = (l = C ^ l) ^ 0x3FD0488BA74L;
                callSite2 = ZkmStringPool.a("r", (long)-3510976927570372394L, (long)l);
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = this.i;
                object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-3513152211761307315L, (long)l);
                if (callSite2 == null) break block20;
            
                {
                    if (object != false) break block21;
                    return false;
                }
            }
            
            object = this.i instanceof Chat;
        
        }
        
        if (object != false) {
            return false;
        }
    
        Module module = this.i;
        
        boolean bl = module instanceof PingBypass;
        if (callSite2 == null) return bl;
        if (!bl) return true;
    
        PingBypass pingBypass = (PingBypass)module;
        
        callSite = ZkmStringPool.a("\u00fd", (Object)pingBypass, (Object)new Object[0], (long)-3515345915413797205L, (long)l);
    
        {
            if (callSite != false) return true;
            if (pingBypass.y.a() == false) return false;
        }
        return true;
    }

    @Override
    public void b(Object[] objectArray) {
        GuiHelper4 guiHelper4;
        CallSite callSite;
        Iterator iterator;
        long l;
        int n;
        double d;
        double d2;
        block5: {
            d2 = (Double)objectArray[0];
            d = (Double)objectArray[1];
            long l2 = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            l = l2 ^ 0L;
            iterator = this.k.iterator();
            callSite = ZkmStringPool.a("r", (long)-2468597421543372243L, (long)l2);
            while (iterator.hasNext()) {
                guiHelper4 = (GuiHelper4)iterator.next();
                
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = n;
                objectArray2[2] = l;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                guiHelper4.b(objectArray2);
                if (callSite != null) {
                    continue;
                }
                break block5;
            
            }
            iterator = this.m.iterator();
        }
        while (iterator.hasNext()) {
            guiHelper4 = (GuiHelper5)iterator.next();
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n;
            objectArray3[2] = l;
            objectArray3[1] = d;
            objectArray3[0] = d2;
            guiHelper4.b(objectArray3);
            if (callSite != null) continue;
        }
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l;
        double d;
        double d2;
        int n;
        double d3;
        double d4;
        block15: {
            d4 = (Double)objectArray[0];
            d3 = (Double)objectArray[1];
            n = (Integer)objectArray[2];
            d2 = (Double)objectArray[3];
            d = (Double)objectArray[4];
            long l2 = (Long)objectArray[5];
            long l3 = l2;
            long l4 = l3 ^ 0xAE65949613BL;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)5390427718009085278L, (long)l2);
            
            if (!this.i.o) break block15;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = l;
                objectArray2[4] = d;
                objectArray2[3] = d2;
                objectArray2[2] = n;
                objectArray2[1] = d3;
                objectArray2[0] = d4;
                bl = guiHelper4.b(objectArray2);
            
                if (!bl) continue;
            
                return true;
            }
            for (GuiHelper4 guiHelper4 : this.m) {
                
                boolean bl;
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = guiHelper4;
                bl = this.k(objectArray3);
            
                if (!bl) {
                    continue;
                }
            
                Object[] objectArray4 = new Object[6];
                objectArray4[5] = l;
                objectArray4[4] = d;
                objectArray4[3] = d2;
                objectArray4[2] = n;
                objectArray4[1] = d3;
                objectArray4[0] = d4;
                
                if (!guiHelper4.b(objectArray4)) continue;
            
                return true;
            }
        }
        Object[] objectArray5 = new Object[6];
        objectArray5[5] = l;
        objectArray5[4] = d;
        objectArray5[3] = d2;
        objectArray5[2] = n;
        objectArray5[1] = d3;
        objectArray5[0] = d4;
        return super.b(objectArray5);
    }

    @Override
    public boolean c(Object[] objectArray) {
        long l;
        double d;
        double d2;
        double d3;
        block15: {
            d3 = (Double)objectArray[0];
            d2 = (Double)objectArray[1];
            d = (Double)objectArray[2];
            long l2 = (Long)objectArray[3];
            long l3 = l2;
            long l4 = l3 ^ 0x2085D027C7CDL;
            l = l3 ^ 0L;
            CallSite callSite = ZkmStringPool.a("r", (long)-1425231980257641560L, (long)l2);
            
            if (!this.i.o) break block15;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l;
                objectArray2[2] = d;
                objectArray2[1] = d2;
                objectArray2[0] = d3;
                bl = guiHelper4.c(objectArray2);
            
                if (!bl) continue;
            
                return true;
            }
            for (GuiHelper4 guiHelper4 : this.m) {
                
                boolean bl;
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l4;
                objectArray3[0] = guiHelper4;
                bl = this.k(objectArray3);
            
                if (!bl) {
                    continue;
                }
            
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l;
                objectArray4[2] = d;
                objectArray4[1] = d2;
                objectArray4[0] = d3;
                
                if (!guiHelper4.c(objectArray4)) continue;
            
                return true;
            }
        }
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = l;
        objectArray5[2] = d;
        objectArray5[1] = d2;
        objectArray5[0] = d3;
        return super.c(objectArray5);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean d(Object[] objectArray) {
        long l;
        int n;
        int n2;
        int n3;
        block24: {
            long l2;
            block22: {
                block25: {
                    block23: {
                        boolean bl;
                        l2 = (Long)objectArray[0];
                        n3 = (Integer)objectArray[1];
                        n2 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        l = l2 ^ 0L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2565086930743571466L, (long)l2);
                        
                        bl = this.s;
                    
                        {
                            if (!bl) break block22;
                            if (n3 != 256) break block23;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = -1;
                        objectArray2[0] = true;
                        this.i.i.b(objectArray2);
                        break block25;
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = n3;
                    objectArray3[0] = true;
                    this.i.i.b(objectArray3);
                }
                this.s = false;
                BooleanState6.a = false;
                return true;
            }
            
            if (!this.i.o) break block24;
        
            for (GuiHelper4 guiHelper4 : this.k) {
                
                boolean bl;
                
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = n;
                objectArray4[2] = n2;
                objectArray4[1] = n3;
                objectArray4[0] = l;
                bl = guiHelper4.d(objectArray4);
            
                if (!bl) continue;
                return true;
            
            }
            for (GuiHelper4 guiHelper4 : this.m) {
                
                boolean bl;
                
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = n;
                objectArray5[2] = n2;
                objectArray5[1] = n3;
                objectArray5[0] = l;
                bl = guiHelper4.d(objectArray5);
            
                if (!bl) continue;
                return true;
            
            }
        }
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = n;
        objectArray6[2] = n2;
        objectArray6[1] = n3;
        objectArray6[0] = l;
        return super.d(objectArray6);
    }

    @Override
    public boolean e(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l2 = l ^ 0L;
        Iterator iterator = this.k.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)1537000223768281796L, (long)l);
        while (iterator.hasNext()) {
            GuiHelper4 guiHelper4 = (GuiHelper4)iterator.next();
            
            boolean bl;
            
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n3;
            objectArray2[2] = n2;
            objectArray2[1] = l2;
            objectArray2[0] = n;
            bl = guiHelper4.e(objectArray2);
        
            if (!bl) continue;
        
            return true;
        }
        for (GuiHelper4 guiHelper4 : this.m) {
            
            boolean bl;
            
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = n3;
            objectArray3[2] = n2;
            objectArray3[1] = l2;
            objectArray3[0] = n;
            bl = guiHelper4.e(objectArray3);
        
            if (!bl) continue;
        
            return true;
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = n3;
        objectArray4[2] = n2;
        objectArray4[1] = l2;
        objectArray4[0] = n;
        return super.e(objectArray4);
    }

    private static /* synthetic */ boolean lambda$mouseClicked$2(double d, double d2, int n, GuiHelper5 guiHelper5) {
        long l = C ^ 0xED59D46D0FEL;
        long l2 = l ^ 0x3FE3BE6E88A9L;
        Object[] objectArray = new Object[4];
        objectArray[3] = n;
        objectArray[2] = l2;
        objectArray[1] = d2;
        objectArray[0] = d;
        return guiHelper5.a(objectArray);
    }

    private static /* synthetic */ boolean lambda$mouseClicked$1(double d, double d2, int n, GuiHelper5 guiHelper5) {
        long l = C ^ 0xB6359630002L;
        long l2 = l ^ 0x3A557A4B5855L;
        Object[] objectArray = new Object[4];
        objectArray[3] = n;
        objectArray[2] = l2;
        objectArray[1] = d2;
        objectArray[0] = d;
        return guiHelper5.a(objectArray);
    }

    private static /* synthetic */ boolean lambda$mouseClicked$0(double d, double d2, int n, GuiHelper5 guiHelper5) {
        long l = C ^ 0x640FEB6457B4L;
        long l2 = l ^ 0x5539C84C0FE3L;
        Object[] objectArray = new Object[4];
        objectArray[3] = n;
        objectArray[2] = l2;
        objectArray[1] = d2;
        objectArray[0] = d;
        return guiHelper5.a(objectArray);
    }

    private /* synthetic */ void lambda$new$3(Module module) {
        GuiIcon guiIcon;
        boolean bl;
        long l;
        block4: {
            block5: {
                l = C ^ 0x5AB82F5DD0EBL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8498407759908954721L, (long)l);
                
                Module module2 = module;
                bl = module.o;
                if (callSite == null) break block4;
                if (bl) break block5;
            
                bl = true;
                break block4;
            }
            bl = false;
        }
        
        module2.o = bl;
        GuiHelper7 guiHelper7 = this.r[3];
        guiIcon = module.o ? GuiIcon.EXPAND_LESS : GuiIcon.EXPAND_MORE;
    
        guiHelper7.a = guiIcon;
    }

    private static /* synthetic */ void lambda$new$2(Module module) {
        long l;
        long l2 = l = C ^ 0x3B68C37378A1L;
        long l3 = l2 ^ 0x5BF429A03091L;
        long l4 = l2 ^ 0x1BB89576F5BCL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = new PresetPopup(l3, module);
        ClickGuiScreen.j.a(objectArray);
        SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    private static /* synthetic */ void lambda$new$1(Module module) {
        long l;
        long l2 = l = C ^ 0x797AA1503AB2L;
        long l3 = l2 ^ 0x3F4C0DCDDDE1L;
        long l4 = l2 ^ 0x59AAF755B7AFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = new BindPopup(module, l3);
        ClickGuiScreen.j.a(objectArray);
        SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    private static /* synthetic */ void lambda$new$0(Module module) {
        long l = C ^ 0x32E9C5968156L;
        long l2 = l ^ 0x3BB8D375423DL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray, (long)-2676127348284231275L, (long)l);
        SettingElement8.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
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

