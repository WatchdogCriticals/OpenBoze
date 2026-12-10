/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.GuiHelper10;
import dev.boze.client.gui.components.ClientComponent138;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ClientHelper16;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ModuleHelper2;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class TextRadar
extends Scale
implements ClientAccessor18 {
    private final ValueSetting2 K;
    private final ToggleOption L;
    private final ValueSetting2 M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ToggleOption P;
    private final ToggleOption Q;
    private final ToggleOption R;
    public final ToggleOption S;
    private final ClientColorBindingImpl T;
    private final ClientColorBindingImpl U;
    private final ClientColorBindingImpl V;
    private final ClientColorBindingImpl W;
    private final ClientColorBindingImpl X;
    public final ToggleOption Y;
    private final SliderOption Z;
    public static final TextRadar aa;
    private final StringState9 ab;
    private final StringState9 ac;
    private final StringState9 ad;
    public float ae;
    private final ArrayList af;
    public final LinkedList ag;
    private static final long cb;
    private static final Map mb;

    public TextRadar() {
        long l;
        long l2 = l = cb ^ 0x28E0F8DC499L;
        long l3 = l2 ^ 0x4A1FC501C833L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x729F6B9B5F71L;
        long l5 = l2 ^ 0x2AD716482D90L;
        long l6 = l2 ^ 0x3255DBB6DC52L;
        long l7 = l2 ^ 0x32DF8F5C28EDL;
        long l8 = l2 ^ 0x5B22217B064FL;
        int n4 = (int)(l8 >>> 32);
        int n5 = (int)(l8 << 32 >>> 48);
        int n6 = (int)(l8 << 48 >>> 48);
        super((short)n, n2, n3, "TextRadar", "Shows a list of nearby players", 40.0, 40.0);
        this.K = new ValueSetting2("Range", 64, 8, 256, 1, "Range to display players");
        this.L = new ToggleOption("Limit", false, "Limit players to display");
        this.M = new ValueSetting2(n4, (short)n5, "MaxPlayers", 10, (char)n6, 1, 25, 1, "Max amount of nearest players to display", this.L);
        this.N = new ToggleOption("Heads", true, "Show player heads");
        this.O = new ToggleOption("Health", true, "Show player health");
        this.P = new ToggleOption("ColorCode", true, l6, "Color codes health", (OptionBase)this.O);
        this.Q = new ToggleOption("Ping", true, "Show player ping");
        this.R = new ToggleOption("Pops", true, "Show player pops");
        this.S = new ToggleOption("Custom", false, "Use custom theme settings");
        this.T = new ClientColorBindingImpl(l4, "Name", ISO88591CryptoHelper3.j, "Name color", (OptionBase)this.S);
        this.U = new ClientColorBindingImpl(l4, "FriendColor", ISO88591CryptoHelper3.x, "Friend name color", (OptionBase)this.S);
        this.V = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.a, "Text color", (OptionBase)this.S);
        this.W = new ClientColorBindingImpl(l4, "Info", ISO88591CryptoHelper3.a, "Info color", (OptionBase)this.S);
        this.X = new ClientColorBindingImpl(l4, "Brackets", ISO88591CryptoHelper3.O, "Bracket color", (OptionBase)this.S);
        this.Y = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.S);
        this.Z = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l7, this.S);
        this.ab = ISO88591CryptoHelper3.f;
        this.ac = ISO88591CryptoHelper3.e;
        this.ad = ISO88591CryptoHelper3.g;
        this.ae = 0.0f;
        this.af = new ArrayList();
        this.ag = new LinkedList();
        Object[] objectArray = new Object[2];
        objectArray[1] = l5;
        objectArray[0] = 0.75;
        this.x.c(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            long l = cb ^ 0x65C741A32193L;
            CallSite callSite = ZkmStringPool.a("r", (long)2738224355298884613L, (long)l);
            
            if (callSite == null) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        this.af.clear();
        this.af.addAll(TextRadar.l.level.players().stream().filter(abstractClientPlayer -> {
            int n;
            CallSite callSite;
            long l;
            block13: {
                AbstractClientPlayer abstractClientPlayer2;
                block12: {
                    l = cb ^ 0x61E04433E4FDL;
                    callSite = ZkmStringPool.a("r", (long)-2058667658081371797L, (long)l);
                    
                    abstractClientPlayer2 = abstractClientPlayer;
                    if (callSite == null) break block12;
                
                    {
                        if (abstractClientPlayer2 == TextRadar.l.player) return 0 != 0;
                    }
                    abstractClientPlayer2 = abstractClientPlayer;
                }
                
                n = abstractClientPlayer2 instanceof RemotePlayerSubclass;
                if (callSite == null) break block13;
            
                {
                    if (n != 0) return 0 != 0;
                }
                float f = TextRadar.l.player.distanceTo((Entity)abstractClientPlayer) - (float)this.K.a(new Object[0]).intValue();
                n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
            }
            
            if (callSite == null) return n != 0;
            if (n > 0) return 0 != 0;
            return 1 != 0;
        
        }).collect(Collectors.toList()));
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
        block31: {
            block32: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (GuiGraphicsExtractor)var1_1[1];
                var6_4 = new int[]{0};
                var5_5 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                var7_6 = new int[]{1};
                
                v0 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
            
                {
                    if (v0 == true) ** GOTO lbl-1000
                    ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 2) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v5 = true;
                    ** GOTO lbl26
                }
lbl-1000:
                // 1 sources

                {
                    v5 = false;
                }
lbl26:
                // 2 sources

                var8_7 = v5;
                
                v6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2);
            
                {
                    if (v6 == 2) ** GOTO lbl-1000
                    ** if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)var2_2) != 4) goto lbl-1000
                }
lbl-1000:
                // 2 sources

                {
                    v11 = true;
                    ** GOTO lbl46
                }
lbl-1000:
                // 1 sources

                {
                    v11 = false;
                }
lbl46:
                // 2 sources

                var9_8 = v11;
                
                if (this.L.a().booleanValue()) {
                }
                ** GOTO lbl57
            
                var10_9 = this.af.stream().filter((Predicate<Player>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender$0(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/world/entity/player/Player;)Z)()).sorted(Comparator.comparingDouble((ToDoubleFunction<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, distanceTo(net.minecraft.world.entity.Entity ), (Lnet/minecraft/world/entity/Entity;)D)((LocalPlayer)TextRadar.l.player)).reversed()).limit(this.M.a(new Object[0]).intValue()).map((Function<Player, ArrayList>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/world/entity/player/Player;)Ljava/util/ArrayList;)((TextRadar)this)).collect(Collectors.toList());
                
                if (var2_2 < 0L) break block31;
                break block32;
lbl57:
                // 1 sources

                v13 = this.af.stream().map((Function<Player, ArrayList>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(net.minecraft.world.entity.player.Player ), (Lnet/minecraft/world/entity/player/Player;)Ljava/util/ArrayList;)((TextRadar)this)).collect(Collectors.toList());
            
                var10_9 = v13;
            }
            this.ae = (float)var10_9.stream().mapToDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$1(java.util.List ), (Ljava/util/List;)D)((TextRadar)this)).max().orElse(0.0);
            v15 = new Object[1];
            v15[0] = (double)this.ae;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v15, (long)-9086459215521021660L, (long)var2_2);
            var12_10 = var8_7;
            var11_11 = this;
            var16_12 = var7_6;
            var15_13 = var9_8;
            var14_14 = var6_4;
            var13_15 = this;
            var10_9.stream().sorted(Comparator.comparingDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$2(boolean java.util.List ), (Ljava/util/List;)D)((TextRadar)var11_11, (boolean)var12_10))).forEach((Consumer<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onRender$3(int[] boolean int[] java.util.List ), (Ljava/util/List;)V)((TextRadar)var13_15, (int[])var14_14, (boolean)var15_13, (int[])var16_12));
            v16 = new Object[1];
            v16[0] = (double)var6_4[0];
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-8998889138698315926L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ArrayList a(Player var1_1) {
        block60: {
            block59: {
                block56: {
                    block58: {
                        block61: {
                            block57: {
                                block55: {
                                    block54: {
                                        v0 = var2_2 = TextRadar.cb ^ 4116115782310L;
                                        var4_3 = v0 ^ 31889933684818L;
                                        var6_4 = v0 ^ 110963290819894L;
                                        var9_5 = new ArrayList<ModuleHelper2>();
                                        var8_6 = ZkmStringPool.a("r", (long)9022195433817302832L, (long)var2_2);
                                        
                                        if (!this.N.a().booleanValue()) break block54;
                                    
                                        var10_7 /* !! */  = TextRadar.l.getConnection().getPlayerInfo(var1_1.getUUID());
                                        
                                        if (var10_7 /* !! */  != null) {
                                            var9_5.add(new GuiHelper10(var10_7 /* !! */ ));
                                        }
                                    
                                    }
                                    
                                    v3 = this.S.a();
                                
                                    var10_7 /* !! */  = v3 != false ? this.T.a(new Object[0]) : HUD.x.J.a(new Object[0]);
                                    
                                    v5 = this.S.a();
                                
                                    {
                                        if (!v5) break block55;
                                        v9 = new Object[2];
                                        v9[1] = var4_3;
                                        v9[0] = var1_1;
                                        if (ZkmStringPool.a("r", (Object)v9, (long)8940917528341481649L, (long)var2_2) == false) break block55;
                                    }
                                    var10_7 /* !! */  = this.U.a(new Object[0]);
                                }
                                var9_5.add(new ModuleHelper2(var1_1.getScoreboardName(), (StringState9)var10_7 /* !! */ ));
                                
                                v10 = var9_5;
                                v11 = v12;
                                v13 = v12;
                                v14 = "- [";
                                v15 = this.S.a() != false ? this.X.a(new Object[0]) : HUD.x.L.a(new Object[0]);
                            
                                v11(v14, v15);
                                v10.add(v13);
                                var9_5.add(new ModuleHelper2(String.format("%.1f", new Object[]{Float.valueOf(TextRadar.l.player.distanceTo((Entity)var1_1))}), this.S.a() != false ? this.V.a(new Object[0]) : HUD.x.K.a(new Object[0])));
                                
                                if (!this.O.a().booleanValue()) break block56;
                            
                                {
                                    v19("|", this.S.a() != false ? this.X.a(new Object[0]) : HUD.x.L.a(new Object[0]));
                                    var9_5.add(v19);
                                }
                                
                                if (!this.S.a().booleanValue()) break block57;
                                v20 = this;
                            
                                v22 = v20.V.a(new Object[0]);
                                break block61;
                            }
                            v22 = HUD.x.K.a(new Object[0]);
                        }
                        var11_8 = v22;
                        var12_9 = var1_1.getHealth() + var1_1.getAbsorptionAmount();
                        
                        v23 = this.P.a();
                    
                        {
                            if (!v23) break block58;
                            if (!(var12_9 < 5.0)) ** GOTO lbl101
                        }
                        var11_8 = this.ab;
                        
                        break block58;
lbl101:
                        // 1 sources

                        cfr_temp_0 = var12_9 - 20.0;
                        v27 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    
                        var11_8 = v27 < 0 ? this.ac : this.ad;
                    }
                    var9_5.add(new ModuleHelper2(String.format("%.1f", new Object[]{var12_9}), var11_8));
                    
                    v29 = var9_5;
                    v30 = v31;
                    v32 = v31;
                    v33 = "hp";
                    v34 = this.S.a() != false ? this.W.a(new Object[0]) : HUD.x.K.a(new Object[0]);
                
                    v30(v33, v34);
                    v29.add(v32);
                }
                
                
                if (!this.Q.a().booleanValue()) break block59;
            
            
                {
                    v39("|", this.S.a() != false ? this.X.a(new Object[0]) : HUD.x.L.a(new Object[0]));
                    var9_5.add(v39);
                }
                v40 = new Object[2];
                v40[1] = var6_4;
                v40[0] = var1_1;
                var9_5.add(new ModuleHelper2(Integer.toString(ClientComponent88.b(v40)), this.S.a() != false ? this.V.a(new Object[0]) : HUD.x.K.a(new Object[0])));
                var9_5.add(new ModuleHelper2("ms", this.S.a() != false ? this.W.a(new Object[0]) : HUD.x.K.a(new Object[0])));
            }
            
            
            if (!this.R.a().booleanValue()) break block60;
        
            v42 = ClientComponent138.b.containsKey(var1_1.getScoreboardName());
        
            
            if (!v42) break block60;
        
            {
                v46("|", this.S.a() != false ? this.X.a(new Object[0]) : HUD.x.L.a(new Object[0]));
                var9_5.add(v46);
            }
            var9_5.add(new ModuleHelper2("-" + String.valueOf(ClientComponent138.b.get(var1_1.getScoreboardName())), this.S.a() != false ? this.V.a(new Object[0]) : HUD.x.K.a(new Object[0])));
            var9_5.add(new ModuleHelper2("pops", this.S.a() != false ? this.W.a(new Object[0]) : HUD.x.K.a(new Object[0])));
        }
        
        v47 = var9_5;
        v48 = v49;
        v50 = v49;
        v51 = "]";
        v52 = this.S.a() != false ? this.X.a(new Object[0]) : HUD.x.L.a(new Object[0]);
    
        v48(v51, v52);
        v47.add(v50);
        return var9_5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] objectArray) {
        Boolean bl;
        String string;
        ClientAccessor23 clientAccessor23;
        long l;
        long l2;
        long l3;
        List list;
        block8: {
            block7: {
                ToggleOption toggleOption;
                list = (List)objectArray[0];
                l3 = (Long)objectArray[1];
                long l4 = l3 = cb ^ l3;
                long l5 = l4 ^ 0x60C235F135A7L;
                l2 = l4 ^ 0x63F2CE3834E1L;
                l = l4 ^ 0x226D4B7F8EE2L;
                CallSite callSite = ZkmStringPool.a("r", (long)8540366479775493248L, (long)l3);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                clientAccessor23 = ClientAccessor23.a(objectArray2);
                string = " ";
                toggleOption = this.S;
            
                {
                    if (!toggleOption.a().booleanValue()) break block7;
                }
                bl = this.Y.a();
                break block8;
            }
            bl = HUD.x.M.a();
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (boolean)bl;
        objectArray3[1] = string;
        objectArray3[0] = l;
        double d = -clientAccessor23.e(objectArray3);
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ModuleHelper2 moduleHelper2 = (ModuleHelper2)iterator.next();
            if (l3 < 0L) continue;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l2;
            d += ZkmStringPool.a("\u00fd", (Object)moduleHelper2, (Object)objectArray4, (long)8556360108033184233L, (long)l3);
        }
        return d;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(Object[] var1_1) {
        block5: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (GuiGraphicsExtractor)var1_1[1];
            var5_4 = var2_2 ^ 7334348244462L;
            var7_5 = ZkmStringPool.a("r", (long)8469037135489789837L, (long)var2_2);
            
            v0 = this.N.a();
            if (var7_5 != null) {
                if (v0) break block5;
            }
            ** GOTO lbl19
        
            return;
        }
        block2: while (true) {
            v0 = this.ag.isEmpty();
lbl19:
            // 2 sources

            if (v0) ** GOTO lbl28
            do {
                var8_6 = (GuiHelper10)this.ag.poll();
                v2 = new Object[2];
                v2[1] = var5_4;
                v2[0] = var4_3;
                ZkmStringPool.a("\u00fd", (Object)var8_6, (Object)v2, (long)8521812942346646742L, (long)var2_2);
                if (var7_5 != null) continue block2;
lbl28:
                // 2 sources

            } while (var2_2 < 0L);
            break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$3(int[] nArray, boolean bl, int[] nArray2, List list) {
        TextRadar textRadar;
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
        block57: {
            Object object;
            CallSite callSite2;
            int n2;
            int n3;
            long l8;
            block59: {
                block58: {
                    boolean bl3;
                    block56: {
                        boolean bl4;
                        boolean bl5;
                        TextRadar textRadar2;
                        double d3;
                        Boolean bl6;
                        ToggleOption toggleOption2;
                        ClientAccessor23 clientAccessor232;
                        long l9 = l7 = cb ^ 0xA4C438C07C3L;
                        long l10 = l9 ^ 0x30493CDE74C2L;
                        long l11 = l9 ^ 0x31CD6024B9FFL;
                        l8 = l9 ^ 0x7AADEBC41DEFL;
                        l6 = l9 ^ 0x20488EF21F07L;
                        l5 = l9 ^ 0x18C814D31852L;
                        l4 = l9 ^ 0x55D2AD9C4372L;
                        l3 = l9 ^ 0x3D785CA250E0L;
                        long l12 = l9 ^ 0x265131533C0FL;
                        l2 = l9 ^ 0x56E256554234L;
                        l = l9 ^ 0x6CFD0344CF06L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = list;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)98354577725681868L, (long)l7);
                        CallSite callSite3 = ZkmStringPool.a("r", (long)22604860071778901L, (long)l7);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l5;
                        n3 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)111972115552089604L, (long)l7) + nArray[0];
                        
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        clientAccessor232 = ClientAccessor23.a(objectArray3);
                        toggleOption2 = this.S;
                    
                        {
                            bl6 = toggleOption2.a() != false ? this.Y.a() : HUD.x.M.a();
                        }
                        
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l;
                        objectArray4[0] = (boolean)bl6;
                        d3 = clientAccessor232.g(objectArray4);
                        textRadar2 = this;
                    
                        {
                            n2 = (int)(d3 + (textRadar2.S.a() != false ? this.Z.a(new Object[0]) : HUD.x.O.a(new Object[0])));
                        }
                        
                        bl5 = HUD.x.ac.a();
                    
                        {
                            if (!bl5) break block56;
                            bl4 = this.y.a();
                        }
                        if (bl4 && HUD.x.aa.a().booleanValue()) {
                            Object[] objectArray5 = new Object[1];
                            objectArray5[0] = l3;
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l11;
                            Object[] objectArray7 = new Object[7];
                            objectArray7[6] = l12;
                            objectArray7[5] = Float.valueOf(1.0f);
                            objectArray7[4] = ISO88591CryptoHelper3.a.b.a(objectArray6);
                            objectArray7[3] = (double)n2;
                            objectArray7[2] = (double)(callSite + 4.0);
                            objectArray7[1] = (double)n3;
                            objectArray7[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)215086518617808171L, (long)l7) + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)118447447399016604L, (long)l7) - callSite - 4.0) : 0.0));
                            ClientComponent73.a.r(objectArray7);
                        }
                    }
                    
                    bl3 = this.y.a();
                
                    
                    if (!bl3) break block57;
                
                    {
                        if (!HUD.x.aa.a().booleanValue()) break block57;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)215086518617808171L, (long)l7);
                        if (!bl) break block58;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)118447447399016604L, (long)l7) - callSite - 4.0;
                    break block59;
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
        objectArray[0] = l5;
        reference var32_20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)111972115552089604L, (long)l7) + (double)nArray[0] + 0.5;
        
        d2 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)118447447399016604L, (long)l7) - callSite - 2.0) : 2.0;
    
        double d4 = d2;
        for (ModuleHelper2 moduleHelper2 : list) {
            Object[] objectArray8 = new Object[1];
            objectArray8[0] = l3;
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = l6;
            objectArray9[1] = (double)var32_20;
            objectArray9[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)215086518617808171L, (long)l7) + d4);
            ZkmStringPool.a("\u00fd", (Object)moduleHelper2, (Object)objectArray9, (long)7701988307927481L, (long)l7);
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = l2;
            d4 += ZkmStringPool.a("\u00fd", (Object)moduleHelper2, (Object)objectArray10, (long)30251137517578044L, (long)l7);
            
        
        }
        
        int n4 = 0;
        int[] nArray3 = nArray;
        n = nArray[0];
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l4;
        clientAccessor23 = ClientAccessor23.a(objectArray11);
        toggleOption = this.S;
    
        {
            bl2 = toggleOption.a() != false ? this.Y.a() : HUD.x.M.a();
        }
        
        Object[] objectArray12 = new Object[2];
        objectArray12[1] = l;
        objectArray12[0] = (boolean)bl2;
        d = clientAccessor23.g(objectArray12);
        textRadar = this;
    
        {
            nArray3[n4] = n + (int)(d + (textRadar.S.a() != false ? this.Z.a(new Object[0]) : HUD.x.O.a(new Object[0])));
        }
        nArray2[0] = nArray2[0] + 1;
    }

    private /* synthetic */ double lambda$onRender$2(boolean bl, List list) {
        CallSite callSite;
        block3: {
            long l;
            long l2;
            block2: {
                l2 = cb ^ 0x1E9B039CC7E6L;
                l = l2 ^ 0x249E7CCEB4E7L;
                
                if (!bl) break block2;
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = list;
                callSite = -ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4505719344536243991L, (long)l2);
                break block3;
            
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = list;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4505719344536243991L, (long)l2);
        }
        return (double)callSite;
    }

    private /* synthetic */ double lambda$onRender$1(List list) {
        long l = cb ^ 0x5AB7BDE063AEL;
        long l2 = l ^ 0x60B2C2B210AFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = list;
        return (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7291393820513735841L, (long)l);
    }

    private static /* synthetic */ boolean lambda$onRender$0(Player player) {
        boolean bl;
        block2: {
            block3: {
                long l = cb ^ 0x4C75BAE7F282L;
                long l2 = l ^ 0x7D1C51356777L;
                CallSite callSite = ZkmStringPool.a("r", (long)-787838315508437228L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = player;
                bl = ClientHelper16.a(objectArray);
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    static {
        cb = 5882573423127L;
        mb = new HashMap(13);
        aa = new TextRadar();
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

