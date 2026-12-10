/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.utils;

import dev.boze.client.command.commands.LoadCommand;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Configs;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.data.ClientData33;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PreviewModuleHelper {
    public static final PreviewModuleHelper a;
    private final List b = new ArrayList();
    private CompoundTag c;
    private CompoundTag d;
    private CompoundTag e;
    private CompoundTag f;
    private static final long g;
    private static final Map j;

    public boolean a(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = g ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8058796370500970882L, (long)l);
                
                bl = this.b.isEmpty();
                if (callSite != false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    public List a(Object[] objectArray) {
        ArrayList<String> arrayList;
        block4: {
            long l = (Long)objectArray[0];
            l = g ^ l;
            ArrayList<String> arrayList2 = new ArrayList<String>();
            Iterator iterator = this.b.iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)1103153475367897368L, (long)l);
            while (iterator.hasNext()) {
                ClientData33 clientData33 = (ClientData33)iterator.next();
                
                arrayList = arrayList2;
                if (callSite == false) {
                    arrayList.add(clientData33.bF());
                    continue;
                }
                break block4;
            
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block50: {
            PreviewModuleHelper previewModuleHelper;
            boolean bl;
            ArrayList<ClientData33> arrayList;
            long l4;
            long l5;
            long l6;
            long l7;
            block49: {
                long l8;
                block48: {
                    boolean bl2;
                    long l9;
                    block47: {
                        l7 = (Long)objectArray[0];
                        List list = (List)objectArray[1];
                        long l10 = l7 = g ^ l7;
                        l9 = l10 ^ 0x1D073D366B9FL;
                        l8 = l10 ^ 0x9044FF232EBL;
                        l3 = l10 ^ 0x4A5F7E29F4F9L;
                        l6 = l10 ^ 0x5B191B235BD0L;
                        long l11 = l10 ^ 0x7E7EFBFF4CB8L;
                        long l12 = l10 ^ 0x525FF04A789CL;
                        l5 = l10 ^ 0x5C18C1BC2F4FL;
                        l2 = l10 ^ 0x3CF4E3C0746CL;
                        l = l10 ^ 0x1F187D1DA16L;
                        l4 = l10 ^ 0x6778AE3F8DE7L;
                        long l13 = l10 ^ 0x71C0EC606968L;
                        arrayList = new ArrayList<ClientData33>();
                        CallSite callSite = ZkmStringPool.a("r", (long)4053333400534236695L, (long)l7);
                        for (String string : list) {
                            CompoundTag compoundTag;
                            block46: {
                                block45: {
                                    block44: {
                                        String string2;
                                        
                                        string2 = string;
                                    
                                        {
                                            Object[] objectArray2 = new Object[2];
                                            objectArray2[1] = l11;
                                            objectArray2[0] = string2;
                                            if (LoadCommand.a(objectArray2)) break block44;
                                        }
                                        Object[] objectArray3 = new Object[4];
                                        objectArray3[3] = new Object[0];
                                        objectArray3[2] = "Code (highlight)" + string + "(default) is not a valid share code";
                                        objectArray3[1] = "Preview";
                                        objectArray3[0] = l4;
                                        ChatImpl.i(objectArray3);
                                        return;
                                    }
                                    Object[] objectArray4 = new Object[2];
                                    objectArray4[1] = l13;
                                    objectArray4[0] = string;
                                    compoundTag = GETFileHelper.c(objectArray4);
                                    
                                    
                                    if (compoundTag == null) break block45;
                                
                                
                                    {
                                        boolean bl3 = compoundTag.isEmpty();
                                        if (!bl3) break block46;
                                    }
                                }
                                Object[] objectArray5 = new Object[4];
                                objectArray5[3] = new Object[0];
                                objectArray5[2] = "Could not load (highlight)" + string;
                                objectArray5[1] = "Preview";
                                objectArray5[0] = l4;
                                ChatImpl.i(objectArray5);
                                return;
                            }
                            Object[] objectArray6 = new Object[3];
                            objectArray6[2] = compoundTag;
                            objectArray6[1] = l12;
                            objectArray6[0] = string;
                            
                            if (!this.c(objectArray6)) {
                                return;
                            }
                        
                            arrayList.add(new ClientData33(string, compoundTag));
                        }
                        
                        
                        if (!arrayList.isEmpty()) break block47;
                    
                        Object[] objectArray7 = new Object[4];
                        objectArray7[3] = new Object[0];
                        objectArray7[2] = "No codes given";
                        objectArray7[1] = "Preview";
                        objectArray7[0] = l4;
                        ChatImpl.i(objectArray7);
                        return;
                    
                    }
                    
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l9;
                    bl2 = this.a(objectArray8);
                
                    
                    if (!bl2) break block48;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l5;
                    this.f(objectArray9);
                    this.b.clear();
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = new Object[0];
                    objectArray10[2] = "Replaced the preview that was already pending";
                    objectArray10[1] = "Preview";
                    objectArray10[0] = l2;
                    ChatImpl.g(objectArray10);
                    break block49;
                
                }
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l8;
                this.e(objectArray11);
            }
            for (ClientData33 clientData33 : arrayList) {
                boolean bl4;
                
                
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = l6;
                objectArray12[0] = clientData33;
                bl4 = this.d(objectArray12);
            
            
                {
                    if (!bl4) continue;
                }
                this.b.add(clientData33);
            }
            
            bl = this.b.isEmpty();
        
            
            if (!bl) break block50;
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = l5;
            this.f(objectArray13);
            previewModuleHelper = this;
        
            previewModuleHelper.g(new Object[0]);
            Object[] objectArray14 = new Object[4];
            objectArray14[3] = new Object[0];
            objectArray14[2] = "Nothing was applied";
            objectArray14[1] = "Preview";
            objectArray14[0] = l4;
            ChatImpl.i(objectArray14);
            return;
        }
        Object[] objectArray15 = new Object[1];
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l3;
        objectArray15[0] = String.join((CharSequence)", ", this.a(objectArray16));
        Object[] objectArray17 = new Object[4];
        objectArray17[3] = objectArray15;
        objectArray17[2] = "Previewing (highlight)%s(default). Nothing has been saved.";
        objectArray17[1] = "Preview";
        objectArray17[0] = l;
        ChatImpl.d(objectArray17);
        Object[] objectArray18 = new Object[4];
        objectArray18[3] = new Object[0];
        objectArray18[2] = "Use (highlight).confirm(default) to keep it or (highlight).reject(default) to undo it.";
        objectArray18[1] = "Preview";
        objectArray18[0] = l;
        ChatImpl.d(objectArray18);
        Object[] objectArray19 = new Object[4];
        objectArray19[3] = new Object[0];
        objectArray19[2] = "Config saving is paused until you do.";
        objectArray19[1] = "Preview";
        objectArray19[0] = l2;
        ChatImpl.g(objectArray19);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        long l2;
        block6: {
            long l3 = (Long)objectArray[0];
            long l4 = l3 = g ^ l3;
            l2 = l4 ^ 0x6BBDC641EBD1L;
            long l5 = l4 ^ 0x3ACF486ED9L;
            l = l4 ^ 0x412533C22A09L;
            long l6 = l4 ^ 0x7A455C4188A1L;
            CallSite callSite = ZkmStringPool.a("r", (long)4397281789583801169L, (long)l3);
            
            if (callSite != false) return;
        
            {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (this.a(objectArray2)) break block6;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[0];
            objectArray3[2] = "Nothing is being previewed";
            objectArray3[1] = "Preview";
            objectArray3[0] = l6;
            ChatImpl.i(objectArray3);
            return;
        }
        ArrayList arrayList = new ArrayList(this.b);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        this.f(objectArray4);
        this.g(new Object[0]);
        this.b.clear();
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            ClientData33 clientData33 = (ClientData33)iterator.next();
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = clientData33.bG();
            objectArray5[1] = l2;
            objectArray5[0] = clientData33.bF();
            LoadCommand.h(objectArray5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block5: {
            long l4 = (Long)objectArray[0];
            long l5 = l4 = g ^ l4;
            long l6 = l5 ^ 0x6E0EC5E9AF86L;
            l3 = l5 ^ 0x395686F630E0L;
            l2 = l5 ^ 0x2F113963EB56L;
            l = l5 ^ 0x72F87F0E1E0FL;
            long l7 = l5 ^ 0x147156E049FEL;
            CallSite callSite = ZkmStringPool.a("r", (long)-263137006374192626L, (long)l4);
            
            if (callSite != false) return;
        
            {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l6;
                if (this.a(objectArray2)) break block5;
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[0];
            objectArray3[2] = "Nothing is being previewed";
            objectArray3[1] = "Preview";
            objectArray3[0] = l7;
            ChatImpl.i(objectArray3);
            return;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        String string = String.join((CharSequence)", ", this.a(objectArray4));
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l2;
        this.f(objectArray5);
        this.g(new Object[0]);
        this.b.clear();
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = new Object[]{string};
        objectArray6[2] = "Reverted (highlight)%s(default), nothing was saved";
        objectArray6[1] = "Preview";
        objectArray6[0] = l;
        ChatImpl.d(objectArray6);
    }

    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0x7B4CEEAB617BL;
        long l4 = l2 ^ 0x2C14ADB4FE1DL;
        long l5 = l2 ^ 0x3A53122125ABL;
        long l6 = l2 ^ 0x5ABF305D7E88L;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (!this.a(objectArray2)) {
            return;
        }
    
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        String string2 = String.join((CharSequence)", ", this.a(objectArray3));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        this.f(objectArray4);
        this.g(new Object[0]);
        this.b.clear();
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = new Object[]{string2, string};
        objectArray5[2] = "Reverted preview (highlight)%s(default): %s";
        objectArray5[1] = "Preview";
        objectArray5[0] = l6;
        ChatImpl.g(objectArray5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        String string;
        block5: {
            boolean bl;
            string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            long l2 = (l = g ^ l) ^ 0x45F9D3C4E14EL;
            CallSite callSite = ZkmStringPool.a("r", (long)-5618545090688860414L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            bl = this.a(objectArray2);
            if (callSite == false) return bl;
        
            if (bl) break block5;
            return false;
        }
        Bootstrap.a.info("Skipped saving " + string + " because a config preview is pending");
        return true;
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0x24B7D8F3342AL;
        long l4 = l2 ^ 0x42114846414CL;
        long l5 = l2 ^ 0x35623719389L;
        long l6 = l2 ^ 0x57B608EC4EC5L;
        CallSite callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)-3829095231436890182L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        this.c = ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray2, (long)-3800499223649237656L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        this.d = ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray3, (long)-3907770678357725846L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        this.e = ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray4, (long)-3888917563684587833L, (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        this.f = ZkmStringPool.a("\u00fd", (Object)callSite, (Object)objectArray5, (long)-3952717795953895377L, (long)l);
    }

    private void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = g ^ l;
        
        if (this.c == null) {
            return;
        }
    
        CallSite callSite = ZkmStringPool.a("r", (Object)new Object[0], (long)-2920576454917766626L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)this.c, (long)-2948209829498730439L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)this.d, (long)-3009404718743726897L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)this.e, (long)-3014916687488375293L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)this.f, (long)-3120623675675954733L, (long)l);
    }

    private void g(Object[] objectArray) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        CompoundTag compoundTag;
        long l2;
        String string;
        block26: {
            block27: {
                string = (String)objectArray[0];
                l2 = (Long)objectArray[1];
                compoundTag = (CompoundTag)objectArray[2];
                l = (l2 = g ^ l2) ^ 0x1A050F47368DL;
                callSite = ZkmStringPool.a("r", (long)-8953773428860285255L, (long)l2);
                
                bl = compoundTag.contains("ProfileName");
                if (callSite == false) break block26;
            
                {
                    if (!bl) break block27;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = new Object[0];
                objectArray2[2] = "(highlight)" + string + "(default) is a 1.0 config, use (highlight).load(default) instead";
                objectArray2[1] = "Preview";
                objectArray2[0] = l;
                ChatImpl.i(objectArray2);
                return false;
            }
            bl = compoundTag.getCompound("v2.profile").isPresent();
        }
        
        if (callSite == false) return bl;
    
        {
            if (bl) return true;
            if (compoundTag.getCompound("v2.codes").isPresent()) return true;
        }
        if (compoundTag.getCompound("v2.data").isPresent()) return true;
        boolean bl2 = compoundTag.getCompound("v2.modules").isPresent();
        if (bl2) {
            return true;
        }
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = new Object[0];
        objectArray3[2] = "(highlight)" + string + "(default) is a 1.0 preset, use (highlight).load(default) instead";
        objectArray3[1] = "Preview";
        objectArray3[0] = l;
        ChatImpl.i(objectArray3);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        long l;
        ClientData33 clientData33;
        block15: {
            long l2;
            block14: {
                boolean bl;
                clientData33 = (ClientData33)objectArray[0];
                l2 = (Long)objectArray[1];
                long l3 = l2 = g ^ l2;
                long l4 = l3 ^ 0x2101243717E4L;
                l = l3 ^ 0x196FC803CA4DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6888781764144126415L, (long)l2);
                
                bl = clientData33.bG().getCompound("v2.profile").isPresent();
            
                {
                    if (!bl) break block14;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = clientData33.bG();
                objectArray2[0] = clientData33.bF();
                return this.e(objectArray2);
            }
            
            if (!clientData33.bG().getCompound("v2.codes").isPresent()) break block15;
        
            CompoundTag compoundTag = clientData33.bG().getCompoundOrEmpty("v2.codes");
            boolean bl = false;
            Iterator iterator = compoundTag.keySet().iterator();
            while (true) {
                boolean bl2;
                if (!iterator.hasNext()) {
                    return bl;
                }
                String string = (String)iterator.next();
                CompoundTag compoundTag2 = compoundTag.getCompound(string).orElse(null);
                
                if (compoundTag2 == null) continue;
            
                {
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = true;
                    objectArray3[2] = compoundTag2;
                    objectArray3[1] = l;
                    objectArray3[0] = string;
                    bl2 = LoadCommand.b(objectArray3);
                }
                if (!bl2) continue;
                bl = true;
            }
        }
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = true;
        objectArray4[2] = clientData33.bG();
        objectArray4[1] = l;
        objectArray4[0] = clientData33.bF();
        return LoadCommand.b(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block47: {
            block46: {
                block45: {
                    block48: {
                        block44: {
                            var2_2 = (String)var1_1[0];
                            var5_3 = (CompoundTag)var1_1[1];
                            var3_4 = (Long)var1_1[2];
                            v0 = var3_4 = PreviewModuleHelper.g ^ var3_4;
                            var6_5 = v0 ^ 101947906926303L;
                            var8_6 = v0 ^ 124533109887202L;
                            var10_7 = v0 ^ 136243757553186L;
                            var12_8 = v0 ^ 51538313154376L;
                            var14_9 = v0 ^ 130353623395743L;
                            var16_10 = v0 ^ 32300589629907L;
                            var19_11 = var5_3.getCompoundOrEmpty("v2.info");
                            var20_12 = var19_11.getStringOr("name", "");
                            var18_13 = ZkmStringPool.a("r", (long)8391384063520666147L, (long)var3_4);
                            var21_14 = var19_11.getStringOr("prefix", "");
                            
                            v1 = var20_12.isEmpty();
                        
                            {
                                if (v1) break block44;
                                v6 = var21_14.isEmpty();
                            }
                            if (!v6) break block48;
                        }
                        v7 = new Object[4];
                        v7[3] = new Object[0];
                        v7[2] = "Config name not found in (highlight)" + var2_2;
                        v7[1] = "Preview";
                        v7[0] = var16_10;
                        ChatImpl.i(v7);
                        return false;
                    }
                    v8 = new Object[2];
                    v8[1] = var12_8;
                    v8[0] = var20_12;
                    
                    
                    if (MainProfileTaskHelper.a(v8)) break block45;
                
                    v10 = new Object[1];
                    v10[0] = var8_6;
                    v11 = new Object[4];
                    v11[3] = new Object[0];
                    v11[2] = "Invalid config name in (highlight)" + var2_2 + "(default). " + MainProfileTaskHelper.a(v10);
                    v11[1] = "Preview";
                    v11[0] = var16_10;
                    ChatImpl.i(v11);
                    return false;
                
                }
                var22_15 = false;
                var23_16 = ZkmStringPool.a("\u00fd", (Object)Configs.x, (Object)new Object[0], (long)8401316736919367084L, (long)var3_4).iterator();
                while (var23_16.hasNext()) {
                    var24_17 = (OptionBase)var23_16.next();
                    
                    v13 = var24_17;
                
                    {
                        if (!(v13 instanceof CommandOption)) continue;
                    }
                    var25_18 = (CommandOption)var24_17;
                    
                    if (!var25_18.o.equals(var21_14)) continue;
                
                    var22_15 = true;
                    
                    break;
                
                }
                
                
                if (var22_15) break block46;
            
                v19 = new Object[4];
                v19[3] = new Object[0];
                v19[2] = "Unknown config category in (highlight)" + var2_2;
                v19[1] = "Preview";
                v19[0] = var16_10;
                ChatImpl.i(v19);
                return false;
            
            }
            var23_16 = var5_3.getCompoundOrEmpty("v2.profile");
            
            v21 = var21_14.equals("v2.main.");
        
            {
                if (!v21) break block47;
                v26 = new Object[3];
                v26[2] = var6_5;
                v26[1] = var23_16;
                v26[0] = var20_12;
                ** if (ModeModuleHelper.c((Object[])v26)) goto lbl133
            }
lbl132:
            // 1 sources

            return false;
        }
        v27 = new Object[3];
        v27[2] = var23_16;
        v27[1] = var14_9;
        v27[0] = var21_14;
        MainProfileTaskHelper.b(v27);
        v28 = new Object[4];
        v28[3] = new Object[]{var20_12};
        v28[2] = "Previewing config (highlight)%s";
        v28[1] = "Preview";
        v28[0] = var10_7;
        ChatImpl.d(v28);
        return true;
    }

    static {
        g = 51824437674998L;
        j = new HashMap(13);
        a = new PreviewModuleHelper();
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

