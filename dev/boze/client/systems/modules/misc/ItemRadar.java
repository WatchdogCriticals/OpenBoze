/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.item.ItemEntity
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public class ItemRadar
extends Scale {
    private final ValueSetting2 K;
    private final ToggleOption L;
    private final ClientColorBindingImpl M;
    private final ClientColorBindingImpl N;
    private final ClientColorBindingImpl O;
    private final ToggleOption P;
    private final SliderOption Q;
    public static final ItemRadar R;
    public float S;
    private final ArrayList T;
    private static final long U;
    private static final Map X;

    public ItemRadar() {
        long l;
        long l2 = l = U ^ 0x7E8A4B2B7476L;
        long l3 = l2 ^ 0x377055C73147L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0xFF0FB5DA605L;
        long l5 = l2 ^ 0x57B8868ED4E4L;
        long l6 = l2 ^ 0x4F3A4B702526L;
        long l7 = l2 ^ 0x4FB01F9AD199L;
        super((short)n, n2, n3, "ItemRadar", "Shows a list of nearby items", 40.0, 40.0);
        this.K = new ValueSetting2("Range", 64, 8, 256, 1, "Range to display players");
        this.L = new ToggleOption("Custom", false, "Use custom theme settings");
        this.M = new ClientColorBindingImpl(l4, "Name", ISO88591CryptoHelper3.j, "Name color", (OptionBase)this.L);
        this.N = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.a, "Text color", (OptionBase)this.L);
        this.O = new ClientColorBindingImpl(l4, "Brackets", ISO88591CryptoHelper3.O, "Info color", (OptionBase)this.L);
        this.P = new ToggleOption("Shadow", false, l6, "Text shadow", (OptionBase)this.L);
        this.Q = new SliderOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l7, this.L);
        this.S = 0.0f;
        this.T = new ArrayList();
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
            long l = U ^ 0x2EFA688DC6F4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8575862089214127367L, (long)l);
            
            if (callSite == null) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.Grim) break block5;
            return;
        }
        this.T.clear();
        StreamSupport.stream(ItemRadar.l.level.entitiesForRendering().spliterator(), false).filter(entity -> entity instanceof ItemEntity).map(entity -> (ItemEntity)entity).filter(itemEntity -> {
            float f;
            block2: {
                block3: {
                    long l = U ^ 0x6727B2FACC49L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-9060922491382261692L, (long)l);
                    
                    float f2 = ItemRadar.l.player.distanceTo((Entity)itemEntity) - (float)this.K.a(new Object[0]).intValue();
                    f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                    if (callSite == null) break block2;
                    if (f > 0) break block3;
                
                    f = 1.0f;
                    break block2;
                }
                f = 0.0f;
            }
            return (boolean)f;
        }).forEach(this.T::add);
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
        var10_9 = this.T.stream().map((Function<ItemEntity, ArrayList>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(net.minecraft.world.entity.item.ItemEntity ), (Lnet/minecraft/world/entity/item/ItemEntity;)Ljava/util/ArrayList;)((ItemRadar)this)).collect(Collectors.toList());
        this.S = (float)var10_9.stream().mapToDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$0(java.util.List ), (Ljava/util/List;)D)((ItemRadar)this)).max().orElse(0.0);
        v10 = new Object[1];
        v10[0] = (double)this.S;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)-9086459215521021660L, (long)var2_2);
        var12_10 = var8_7;
        var11_11 = this;
        var16_12 = var7_5;
        var15_13 = var9_8;
        var14_14 = var6_4;
        var13_15 = this;
        var10_9.stream().sorted(Comparator.comparingDouble((ToDoubleFunction<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, lambda$onRender$1(boolean java.util.List ), (Ljava/util/List;)D)((ItemRadar)var11_11, (boolean)var12_10))).forEach((Consumer<List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$onRender$2(int[] boolean int[] java.util.List ), (Ljava/util/List;)V)((ItemRadar)var13_15, (int[])var14_14, (boolean)var15_13, (int[])var16_12));
        v11 = new Object[1];
        v11[0] = (double)var6_4[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v11, (long)-8998889138698315926L, (long)var2_2);
    }

    private ArrayList a(ItemEntity itemEntity) {
        StringState9 stringState9;
        String string;
        StringState5 stringState5;
        StringState5 stringState52;
        ArrayList<StringState5> arrayList;
        long l = U ^ 0x59131A4E75A6L;
        ArrayList<StringState5> arrayList2 = new ArrayList<StringState5>();
        
        StringState5 stringState53;
        arrayList = arrayList2;
        stringState52 = stringState53;
        stringState5 = stringState53;
        string = (String)((Object)ZkmStringPool.a("\u00fd", (Object)itemEntity.getItem().getHoverName(), (long)4217762174425579455L, (long)l)) + " x" + itemEntity.getItem().getCount();
        stringState9 = this.L.a() != false ? this.M.a(new Object[0]) : HUD.x.J.a(new Object[0]);
    
        stringState52(string, stringState9);
        arrayList.add(stringState5);
        arrayList2.add(new StringState5("- [", this.L.a() != false ? this.O.a(new Object[0]) : HUD.x.L.a(new Object[0])));
        arrayList2.add(new StringState5(String.format("%.1f", Float.valueOf(ItemRadar.l.player.distanceTo((Entity)itemEntity))), this.L.a() != false ? this.N.a(new Object[0]) : HUD.x.K.a(new Object[0])));
        arrayList2.add(new StringState5("]", this.L.a() != false ? this.O.a(new Object[0]) : HUD.x.L.a(new Object[0])));
        return arrayList2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double p(Object[] var1_1) {
        block22: {
            block20: {
                var4_2 = (List)var1_1[0];
                var2_3 = (Long)var1_1[1];
                v0 = var2_3 = ItemRadar.U ^ var2_3;
                var5_4 = v0 ^ 53928816866152L;
                var7_5 = v0 ^ 127144880916525L;
                var9_6 = ZkmStringPool.a("r", (long)-5743730138170643889L, (long)var2_3);
                
                v1 = new Object[1];
                v1[0] = var5_4;
                v2 = ClientAccessor23.a(v1);
                v3 = " ";
                v4 = this.L;
            
                {
                    if (!v4.a().booleanValue()) break block20;
                }
                v7 = this.P.a();
                break block22;
            }
            v7 = HUD.x.M.a();
        }
        v8 = new Object[3];
        v8[2] = (boolean)v7;
        v8[1] = v3;
        v8[0] = var7_5;
        var10_7 = -v2.e(v8);
        var12_8 = var4_2.iterator();
        while (true) {
            block23: {
                block21: {
                    if (!var12_8.hasNext()) {
                        return var10_7;
                    }
                    var13_9 = (StringState5)var12_8.next();
                    
                    v9 = var10_7;
                
                    {
                        v13 = new Object[1];
                        v13[0] = var5_4;
                        v14 = ClientAccessor23.a(v13);
                        v15 = var13_9.a;
                        v16 = this.L.a() != false ? this.P.a() : HUD.x.M.a();
                    }
                    if (var2_3 < 0L) ** GOTO lbl80
                    v17 = new Object[3];
                    v17[2] = v16;
                    v17[1] = v15;
                    v17[0] = var7_5;
                    var10_7 = v9 + v14.e(v17);
                    
                    v9 = var10_7;
                    v18 = new Object[1];
                    v18[0] = var5_4;
                    v14 = ClientAccessor23.a(v18);
                    v15 = " ";
                    v19 = this.L;
                
                    {
                        v16 = v19.a();
lbl80:
                        // 2 sources

                        if (!v16) break block21;
                    }
                    v22 = this.P.a();
                    break block23;
                }
                v22 = HUD.x.M.a();
            }
            v23 = new Object[3];
            v23[2] = (boolean)v22;
            v23[1] = v15;
            v23[0] = var7_5;
            var10_7 = v9 + v14.e(v23);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$2(int[] nArray, boolean bl, int[] nArray2, List list) {
        ItemRadar itemRadar;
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
        block63: {
            Object object;
            CallSite callSite2;
            int n2;
            int n3;
            long l8;
            block66: {
                block64: {
                    boolean bl3;
                    block62: {
                        boolean bl4;
                        boolean bl5;
                        ItemRadar itemRadar2;
                        double d3;
                        Boolean bl6;
                        ToggleOption toggleOption2;
                        ClientAccessor23 clientAccessor232;
                        long l9 = l7 = U ^ 0x3A0D49132639L;
                        long l10 = l9 ^ 0x51C6444893F7L;
                        long l11 = l9 ^ 0xE7BEDBD19EL;
                        l8 = l9 ^ 0x4B87353B758EL;
                        l6 = l9 ^ 0x29E2CA2C7033L;
                        l5 = l9 ^ 0x64F873632B13L;
                        l4 = l9 ^ 0x2BF6B2F1DE82L;
                        l3 = l9 ^ 0xC52825D3881L;
                        long l12 = l9 ^ 0x177BEFAC546EL;
                        l2 = l9 ^ 0x5DD7DDBBA767L;
                        l = l9 ^ 0x26570DED9056L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l10;
                        objectArray[0] = list;
                        callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7649243206095781972L, (long)l7);
                        CallSite callSite3 = ZkmStringPool.a("r", (long)7507920775882076724L, (long)l7);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        n3 = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)7632755987342188133L, (long)l7) + nArray[0];
                        
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        clientAccessor232 = ClientAccessor23.a(objectArray3);
                        toggleOption2 = this.L;
                    
                        {
                            bl6 = toggleOption2.a() != false ? this.P.a() : HUD.x.M.a();
                        }
                        
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l2;
                        objectArray4[0] = (boolean)bl6;
                        d3 = clientAccessor232.g(objectArray4);
                        itemRadar2 = this;
                    
                        {
                            n2 = (int)(d3 + (itemRadar2.L.a() != false ? this.Q.a(new Object[0]) : HUD.x.O.a(new Object[0])));
                        }
                        
                        bl5 = HUD.x.ac.a();
                    
                        {
                            if (!bl5) break block62;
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
                            objectArray7[0] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)7682319793605571914L, (long)l7) + (bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7621777743062647037L, (long)l7) - callSite - 4.0) : 0.0));
                            ClientComponent73.a.r(objectArray7);
                        }
                    }
                    
                    bl3 = this.y.a();
                
                    
                    if (!bl3) break block63;
                
                    {
                        if (!HUD.x.aa.a().booleanValue()) break block63;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7682319793605571914L, (long)l7);
                        if (!bl) break block64;
                    }
                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7621777743062647037L, (long)l7) - callSite - 4.0;
                    break block66;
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
        reference var32_20 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)7632755987342188133L, (long)l7) + (double)nArray[0] + 0.5;
        
        d2 = bl ? (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)7621777743062647037L, (long)l7) - callSite - 2.0) : 2.0;
    
        double d4 = d2;
        for (StringState5 stringState5 : list) {
            Boolean bl7;
            String string;
            ClientAccessor23 clientAccessor233;
            double d5;
            block67: {
                block65: {
                    
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l5;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l3;
                    Object[] objectArray10 = new Object[5];
                    objectArray10[4] = l4;
                    objectArray10[3] = stringState5.b;
                    objectArray10[2] = (double)var32_20;
                    objectArray10[1] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)7682319793605571914L, (long)l7) + d4);
                    objectArray10[0] = stringState5.a;
                    ClientAccessor23.a(objectArray8).j(objectArray10);
                
                    {
                        d5 = d4;
                        Object[] objectArray11 = new Object[1];
                        objectArray11[0] = l5;
                        clientAccessor233 = ClientAccessor23.a(objectArray11);
                        string = stringState5.a + " ";
                        if (!this.L.a().booleanValue()) break block65;
                    }
                    bl7 = this.P.a();
                    break block67;
                }
                bl7 = HUD.x.M.a();
            }
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = (boolean)bl7;
            objectArray12[1] = string;
            objectArray12[0] = l;
            d4 = d5 + clientAccessor233.e(objectArray12);
        }
        
        int n4 = 0;
        int[] nArray3 = nArray;
        n = nArray[0];
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l5;
        clientAccessor23 = ClientAccessor23.a(objectArray13);
        toggleOption = this.L;
    
        {
            bl2 = toggleOption.a() != false ? this.P.a() : HUD.x.M.a();
        }
        
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l2;
        objectArray14[0] = (boolean)bl2;
        d = clientAccessor23.g(objectArray14);
        itemRadar = this;
    
        {
            nArray3[n4] = n + (int)(d + (itemRadar.L.a() != false ? this.Q.a(new Object[0]) : HUD.x.O.a(new Object[0])));
        }
        nArray2[0] = nArray2[0] + 1;
    }

    private /* synthetic */ double lambda$onRender$1(boolean bl, List list) {
        CallSite callSite;
        block3: {
            long l;
            long l2;
            block2: {
                l2 = U ^ 0x3084FB11CC03L;
                l = l2 ^ 0x5B4FF64A79CDL;
                
                if (!bl) break block2;
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = list;
                callSite = -ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-9215041438530000274L, (long)l2);
                break block3;
            
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = list;
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-9215041438530000274L, (long)l2);
        }
        return (double)callSite;
    }

    private /* synthetic */ double lambda$onRender$0(List list) {
        long l = U ^ 0x1D864B083806L;
        long l2 = l ^ 0x764D46538DC8L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = list;
        return (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8365636007209721451L, (long)l);
    }

    static {
        U = 4614687771532L;
        X = new HashMap(13);
        R = new ItemRadar();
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

