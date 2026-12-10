/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.option.Option;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent1;
import dev.boze.client.gui.components.ClientComponent2;
import dev.boze.client.gui.components.ClientComponent3;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.settings.BindOptionSubclass;
import dev.boze.client.settings.ColorOptionSubclass;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.PageOptionSubclass;
import dev.boze.client.settings.ParentOptionSubclass;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.access.ClientAccessor8;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper
extends ClientModule {
    private final Module a;
    private final ArrayList c;
    private final Map d;
    private static final long f = 123871225532758L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public EntityHelper(long l, Module module) {
        Object object;
        OptionBase optionBase;
        ClientAccessor8 clientAccessor8;
        Object object2;
        long l2 = l = f ^ l;
        long l3 = l2 ^ 0x55B373E7D8B0L;
        long l4 = l2 ^ 0x2E511DFAE4A8L;
        this.a = module;
        this.c = new ArrayList();
        this.d = new IdentityHashMap();
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-8797758011254727469L, (long)l).iterator();
        while (iterator.hasNext()) {
            object2 = (OptionBase)iterator.next();
            clientAccessor8 = null;
            if (object2 instanceof ToggleOption) {
                optionBase = (ToggleOption)object2;
                var20_17 = new ClientComponent3(this, (ToggleOption)optionBase);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, optionBase);
            } else if (object2 instanceof ClientColorBindingImpl) {
                object = (ClientColorBindingImpl)object2;
                var20_17 = new ColorOptionSubclass(this, (ClientColorBindingImpl)object, l3);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, object);
            } else if (object2 instanceof SliderOption) {
                SliderOption sliderOption = (SliderOption)object2;
                var20_17 = new ClientComponent2((ClientModule)this, sliderOption);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, sliderOption);
            } else if (object2 instanceof ValueSetting9) {
                ValueSetting9 valueSetting9 = (ValueSetting9)object2;
                var20_17 = new ClientComponent2((ClientModule)this, valueSetting9);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, valueSetting9);
            } else if (object2 instanceof ValueSetting2) {
                ValueSetting2 valueSetting2 = (ValueSetting2)object2;
                var20_17 = new ClientComponent2((ClientModule)this, valueSetting2);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, valueSetting2);
            } else if (object2 instanceof ModeOption) {
                ModeOption modeOption = (ModeOption)object2;
                var20_17 = new ClientComponent1(this, modeOption);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, modeOption);
            } else if (object2 instanceof KeybindSetting) {
                KeybindSetting keybindSetting = (KeybindSetting)object2;
                var20_17 = new BindOptionSubclass(this, keybindSetting);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, keybindSetting);
            } else if (object2 instanceof ValueSetting4) {
                ValueSetting4 valueSetting4 = (ValueSetting4)object2;
                var20_17 = new ParentOptionSubclass(this, valueSetting4);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, valueSetting4);
            } else if (object2 instanceof ValueSetting7) {
                ValueSetting7 valueSetting7 = (ValueSetting7)object2;
                var20_17 = new PageOptionSubclass(this, valueSetting7);
                clientAccessor8 = var20_17;
                this.d.put(var20_17, valueSetting7);
            }
            
            if (clientAccessor8 == null) continue;
            this.c.add(clientAccessor8);
        
        }
        iterator = this.c.iterator();
        while (iterator.hasNext()) {
            object2 = (Option)iterator.next();
            if (!(object2 instanceof ClientAccessor8)) continue;
            clientAccessor8 = (ClientAccessor8)object2;
            optionBase = clientAccessor8.a((Object[])new Object[0]).g;
            
            if (optionBase == null) {
                continue;
            }
        
            Object[] objectArray = new Object[2];
            objectArray[1] = l4;
            objectArray[0] = optionBase;
            object = this.a(objectArray);
            
            if (object == null) continue;
        
            {
                if (object == object2) continue;
            }
            ((Option)object2).setParent((Option)object);
        }
        return;
    }

    @Override
    public String getName() {
        return this.a.c;
    }

    @Override
    public String getDescription() {
        return this.a.e;
    }

    @Override
    public void setDescription(String string) {
        this.a.e = string;
    }

    @Override
    public String getTitle() {
        long l = f ^ 0x9FBF1C13A9CL;
        return ZkmStringPool.a("\u00fd", (Object)this.a, (long)7836663971672604321L, (long)l);
    }

    @Override
    public void setTitle(String string) {
        long l = f ^ 0x59FB1CC7663DL;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[]{string}, (long)3669121380512633258L, (long)l);
    }

    @Override
    public Bind getBind() {
        long l = f ^ 0x3084C9D03A45L;
        long l2 = l ^ 0x685E1BBE8CEAL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.i.a(objectArray);
    }

    @Override
    public void setBind(Bind bind) {
        long l = f ^ 0x22BA278CCBBFL;
        long l2 = l ^ 0x75C1CDF0D465L;
        Object[] objectArray = new Object[2];
        objectArray[1] = bind;
        objectArray[0] = l2;
        this.a.i.a(objectArray);
    }

    @Override
    public boolean getState() {
        long l = f ^ 0x13945508F7F0L;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-6901337515811042908L, (long)l);
    }

    @Override
    public boolean setState(boolean bl) {
        long l = f ^ 0x5A692FA0D18BL;
        long l2 = l ^ 0x26D130CF82F7L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = bl;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray, (long)-8839705196437457097L, (long)l);
    }

    @Override
    public void onEnable() {
        long l = f ^ 0x5959657AC99EL;
        long l2 = l ^ 0x18780F67671EL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray, (long)-7020013720983512679L, (long)l);
    }

    @Override
    public void onDisable() {
        long l = f ^ 0x27F72B413449L;
        ZkmStringPool.a("\u00fd", (Object)this.a, (long)6938221515032406007L, (long)l);
    }

    @Override
    public String getArrayListInfo() {
        long l = f ^ 0x1B78281913CBL;
        long l2 = l ^ 0x10647FEFE54L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return ZkmStringPool.a("\u00fd", (Object)this.a, (Object)objectArray, (long)5097843394781309734L, (long)l);
    }

    @Override
    public boolean isVisible() {
        long l = f ^ 0x13A6825CAB6AL;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (long)-278179273465284902L, (long)l);
    }

    @Override
    public void setVisible(boolean bl) {
        long l = f ^ 0x77F9696F5DF2L;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[]{bl}, (long)714936014382447513L, (long)l);
    }

    @Override
    public boolean shouldNotify() {
        long l = f ^ 0x15F1AA5FDBB5L;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)-8166514448338796350L, (long)l);
    }

    @Override
    public void setNotify(boolean bl) {
        long l = f ^ 0x2E6515A53CCAL;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[]{bl}, (long)7581586874975575882L, (long)l);
    }

    @Override
    public boolean isOnlyWhileHolding() {
        long l = f ^ 0x282D0D4E0143L;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[0], (long)6157061854618979895L, (long)l);
    }

    @Override
    public void setOnlyWhileHolding(boolean bl) {
        long l = f ^ 0x15E8F81BB276L;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)new Object[]{bl}, (long)-1799906941809552548L, (long)l);
    }

    @Override
    public List getOptions() {
        return this.c;
    }

    @Override
    public List getExtensionOptions(ClientModuleExtension clientModuleExtension) {
        return (List)ModulesImpl.a.a(new Object[0]).get(clientModuleExtension);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(Object[] objectArray) {
        List list;
        block5: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)74642743206286304L, (long)l);
            
            list = this.c.stream().filter(option -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = f ^ 0x292E4EFA2F8DL;
                        CallSite callSite = ZkmStringPool.a("r", (long)8823049350152292802L, (long)l);
                        
                        bl = option instanceof ClientAccessor8;
                        if (callSite == false) break block2;
                        if (bl) break block3;
                    
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            }).collect(Collectors.toList());
            if (callSite == false) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)118343870128118316L, (long)l) == false ? 1 : 0) != 0, (long)106904030706205690L, (long)l);
            }
        }
        return list;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public OptionBase a(Object[] objectArray) {
        Option option;
        Option option2;
        block9: {
            CallSite callSite;
            long l;
            block7: {
                block8: {
                    l = (Long)objectArray[0];
                    option2 = (Option)objectArray[1];
                    l = f ^ l;
                    callSite = ZkmStringPool.a("r", (long)8128047072178832255L, (long)l);
                    
                    option = option2;
                    if (callSite == false) break block7;
                
                    if (option != null) break block8;
                    return null;
                }
                option = option2;
            }
            
            if (callSite == false) return (OptionBase)((Object)option);
            if (!(option instanceof ClientAccessor8)) break block9;
        
            ClientAccessor8 clientAccessor8 = (ClientAccessor8)((Object)option2);
            return clientAccessor8.a(new Object[0]);
        }
        option = this.d.get(option2);
        return (OptionBase)((Object)option);
    }

    public void a(Object[] objectArray) {
        Option option = (Option)objectArray[0];
        this.c.add(option);
    }

    private Option a(Object[] objectArray) {
        OptionBase optionBase = (OptionBase)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        for (Option option : this.c) {
            if (!(option instanceof ClientAccessor8)) continue;
            ClientAccessor8 clientAccessor8 = (ClientAccessor8)((Object)option);
            
            if (clientAccessor8.a(new Object[0]) != optionBase) continue;
            return option;
        
        }
        return null;
    }

    static {
        long l = f ^ 0x6B27E8A46435L;
        if (ZkmStringPool.a("r", (long)3588534057995739940L, (long)l) != false) {
            ZkmStringPool.a("r", (boolean)true, (long)3668318993891267241L, (long)l);
        }
    }
}

