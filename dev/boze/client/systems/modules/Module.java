/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  org.jetbrains.annotations.NotNull
 */
package dev.boze.client.systems.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.api.client.module.ClientModule;
import dev.boze.api.client.module.ClientModuleExtension;
import dev.boze.api.event.EventModuleToggle;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LimitedPopupMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.enums.OffOnMode2;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent146;
import dev.boze.client.gui.components.ModuleComponent1;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.hud.ArrayList;
import dev.boze.client.systems.modules.misc.SoundFX;
import dev.boze.client.utils.NoRotateModuleHelper;
import dev.boze.client.utils.access.ClientAccessor14;
import dev.boze.client.utils.access.ClientAccessor3;
import dev.boze.client.utils.access.ClientAccessor6;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.CollectionHolder;
import dev.boze.client.utils.state.StringState3;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.NotNull;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Module
implements ClientAccessor3,
ClientAccessor6,
Comparable,
MinecraftAccessor,
ClientAccessor14 {
    public static boolean a;
    public boolean b;
    public final String c;
    private String d;
    public String e;
    public boolean f;
    public final HudGraphMode g;
    public final MainVisualsMode h;
    public final ClientComponent113 i;
    private boolean j;
    private boolean k;
    private boolean m;
    private boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public OffOnMode2 r;
    private LimitedPopupMode s;
    private Supplier t;
    private final List u;
    private final List v;
    private static final long eb;
    private static final Map ib;

    public LimitedPopupMode a(Object[] objectArray) {
        return this.s;
    }

    public Supplier a(Object[] objectArray) {
        return this.t;
    }

    public void h(Object[] objectArray) {
        this.s = LimitedPopupMode.Limited;
    }

    public void i(Object[] objectArray) {
        Supplier supplier = (Supplier)objectArray[0];
        this.s = LimitedPopupMode.Popup;
        this.t = supplier;
    }

    public void j(Object[] objectArray) {
        OptionBase[] optionBaseArray = (OptionBase[])objectArray[0];
        this.v.addAll(Arrays.asList(optionBaseArray));
    }

    public Module(String string, String string2, HudGraphMode hudGraphMode, long l) {
        long l2 = (l = eb ^ l) ^ 0x62DB891EC29L;
        this(string, string2, hudGraphMode, l2, hudGraphMode.configCategory);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Module(String string, String string2, HudGraphMode hudGraphMode, long l, MainVisualsMode mainVisualsMode) {
        block16: {
            l = eb ^ l;
            this.b = false;
            this.f = false;
            this.i = ClientComponent113.a(new Object[0]);
            this.j = false;
            this.k = true;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = null;
            this.s = LimitedPopupMode.Normal;
            this.t = null;
            this.u = new java.util.ArrayList();
            this.v = new java.util.ArrayList();
            this.c = string;
            this.d = string;
            this.e = string2;
            this.g = hudGraphMode;
            this.h = mainVisualsMode;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)3119590833808834627L, (long)l) == null) {
                try {
                    if (hudGraphMode == HudGraphMode.Legit) break block16;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3078675385257514674L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3078675385257514674L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)3078675385257514674L, (long)l);
                            }
                            catch (RuntimeException runtimeException4) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)3078675385257514674L, (long)l);
                                }
                                catch (RuntimeException runtimeException5) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException5, (long)3078675385257514674L, (long)l);
                                }
                            }
                        }
                    }
                }
                if (hudGraphMode != HudGraphMode.Client && hudGraphMode != HudGraphMode.Render && hudGraphMode != HudGraphMode.Graph) {
                    if (hudGraphMode != HudGraphMode.Hud) return;
                }
            }
        }
        this.p = true;
    }

    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
    }

    public void l() {
    }

    public boolean l(Object[] objectArray) {
        boolean bl;
        Module module;
        long l;
        long l2;
        block2: {
            block3: {
                l2 = (Long)objectArray[0];
                l = (l2 = eb ^ l2) ^ 0x69D546F73462L;
                CallSite callSite = ZkmStringPool.a("r", (long)3730338331035450077L, (long)l2);
                try {
                    module = this;
                    bl = this.b;
                    if (callSite != false) break block2;
                    if (bl) break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3536648270637190431L, (long)l2);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = bl;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray2, (long)3730741844952416674L, (long)l2);
    }

    public boolean m(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean n(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        long l4;
        boolean bl;
        block24: {
            long l5;
            long l6;
            block25: {
                block22: {
                    long l7;
                    block23: {
                        long l8;
                        block21: {
                            bl = (Boolean)objectArray[0];
                            l4 = (Long)objectArray[1];
                            long l9 = l4;
                            l3 = l9 ^ 0x636231AB0094L;
                            long l10 = l9 ^ 0x1955BCEC3D67L;
                            l7 = l9 ^ 0x3D997572FDFCL;
                            long l11 = l9 ^ 0xF38C0F6E07EL;
                            l6 = l9 ^ 0x66C67088BEE3L;
                            l2 = l9 ^ 0x1F72C5ECDD8BL;
                            l = l9 ^ 0x4093C3954141L;
                            l8 = l9 ^ 0x114A88CD71F7L;
                            l5 = l9 ^ 0x4F5224AE23E6L;
                            try {
                                Object[] objectArray2 = new Object[5];
                                objectArray2[4] = "setState";
                                objectArray2[3] = l10;
                                objectArray2[2] = bl;
                                objectArray2[1] = this.b;
                                objectArray2[0] = this;
                                NoRotateModuleHelper.a(objectArray2);
                                if (bl == this.b) return false;
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)393742846930418045L, (long)l4);
                                }
                                catch (RuntimeException runtimeException2) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)393742846930418045L, (long)l4);
                                }
                            }
                            {
                                if (!a) break block21;
                            }
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l11;
                            objectArray3[1] = new Object[0];
                            objectArray3[0] = "Setting " + this.c + " state to " + bl;
                            ChatImpl.c(objectArray3);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l11;
                            objectArray4[1] = new Object[0];
                            objectArray4[0] = "See latest.log for stack trace";
                            ChatImpl.c(objectArray4);
                            new RuntimeException().printStackTrace();
                        }
                        try {
                            if (!bl) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)393742846930418045L, (long)l4);
                            }
                            catch (RuntimeException runtimeException3) {
                                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)393742846930418045L, (long)l4);
                            }
                        }
                        {
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = l8;
                            objectArray5[0] = this;
                            if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray5, (long)341662358178048718L, (long)l4) != false) break block23;
                            return false;
                        }
                    }
                    Bootstrap.a.debug("Enabling module " + this.c);
                    this.b = true;
                    Bootstrap.d.subscribe(this);
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l7;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)320251829507933051L, (long)l4);
                    break block25;
                }
                Bootstrap.a.debug("Disabling module " + this.c);
                this.b = false;
                Bootstrap.d.unsubscribe(this);
                ZkmStringPool.a("\u00fd", (Object)this, (long)539544624106356930L, (long)l4);
            }
            try {
                if (ArrayList.V == null) break block24;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)393742846930418045L, (long)l4);
                }
                catch (RuntimeException runtimeException4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException4, (long)393742846930418045L, (long)l4);
                    }
                    catch (RuntimeException runtimeException5) {
                        throw ZkmStringPool.a("r", (Object)runtimeException5, (long)393742846930418045L, (long)l4);
                    }
                }
            }
            {
                if (ZkmStringPool.a("\u00fd", (Object)ArrayList.V, (Object)new Object[0], (long)339433757916671272L, (long)l4) == false || !ArrayList.V.M.a().booleanValue()) break block24;
            }
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l6;
            ArrayList.V.W.put(new StringState3((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)369604267252373313L, (long)l4)), l5, (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)434679066901392273L, (long)l4)), this.b), System.currentTimeMillis());
        }
        try {
            if (ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)new Object[0], (long)339433757916671272L, (long)l4) != false) {
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = bl;
                objectArray8[0] = l;
                ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)objectArray8, (long)558116359192867177L, (long)l4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)393742846930418045L, (long)l4);
        }
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l2;
        objectArray9[0] = this;
        ClientModule clientModule = ModulesImpl.a.a(objectArray9);
        Object[] objectArray10 = new Object[3];
        objectArray10[2] = bl;
        objectArray10[1] = clientModule;
        objectArray10[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)445548819149602674L, (long)l4);
        BozeInstance.INSTANCE.post(EventModuleToggle.get(clientModule));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean o(Object[] objectArray) {
        block16: {
            long l;
            long l2;
            long l3;
            boolean bl;
            long l4;
            block18: {
                long l5;
                long l6;
                block19: {
                    block17: {
                        l4 = (Long)objectArray[0];
                        bl = (Boolean)objectArray[1];
                        long l7 = l4;
                        l3 = l7 ^ 0x7E0822CB4583L;
                        long l8 = l7 ^ 0x43FAF8C7870L;
                        long l9 = l7 ^ 0x20F36612B8EBL;
                        l6 = l7 ^ 0x7BAC63E8FBF4L;
                        l2 = l7 ^ 0x218D68C989CL;
                        l = l7 ^ 0x5DF9D0F50456L;
                        l5 = l7 ^ 0x523837CE66F1L;
                        try {
                            Object[] objectArray2 = new Object[5];
                            objectArray2[4] = "forceState";
                            objectArray2[3] = l8;
                            objectArray2[2] = bl;
                            objectArray2[1] = this.b;
                            objectArray2[0] = this;
                            NoRotateModuleHelper.a(objectArray2);
                            if (bl == this.b) break block16;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4639207217244093546L, (long)l4);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4639207217244093546L, (long)l4);
                            }
                        }
                        {
                            if (!bl) break block17;
                        }
                        Bootstrap.a.debug("Force-enabling module " + this.c);
                        this.b = true;
                        Bootstrap.d.subscribe(this);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l9;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4712698415998109292L, (long)l4);
                        break block19;
                    }
                    Bootstrap.a.debug("Force-disabling module " + this.c);
                    this.b = false;
                    Bootstrap.d.unsubscribe(this);
                    ZkmStringPool.a("\u00fd", (Object)this, (long)4786136251532346837L, (long)l4);
                }
                try {
                    if (ArrayList.V == null) break block18;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4639207217244093546L, (long)l4);
                    }
                    catch (RuntimeException runtimeException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4639207217244093546L, (long)l4);
                        }
                        catch (RuntimeException runtimeException4) {
                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4639207217244093546L, (long)l4);
                        }
                    }
                }
                {
                    if (ZkmStringPool.a("\u00fd", (Object)ArrayList.V, (Object)new Object[0], (long)4729611244431370303L, (long)l4) == false || !ArrayList.V.M.a().booleanValue()) break block18;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                ArrayList.V.W.put(new StringState3((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)4626890569378665046L, (long)l4)), l5, (String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4836680341220814470L, (long)l4)), this.b), System.currentTimeMillis());
            }
            try {
                if (ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)new Object[0], (long)4729611244431370303L, (long)l4) != false) {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = bl;
                    objectArray5[0] = l;
                    ZkmStringPool.a("\u00fd", (Object)SoundFX.x, (Object)objectArray5, (long)4803597755264414846L, (long)l4);
                }
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4639207217244093546L, (long)l4);
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l2;
            objectArray6[0] = this;
            ClientModule clientModule = ModulesImpl.a.a(objectArray6);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = bl;
            objectArray7[1] = clientModule;
            objectArray7[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)4844172393157098085L, (long)l4);
            BozeInstance.INSTANCE.post(EventModuleToggle.get(clientModule));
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
    public void m(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block7: {
            l2 = (Long)objectArray[0];
            long l3 = l2;
            long l4 = l3 ^ 0x151456F5034FL;
            l = l3 ^ 0x61912786000EL;
            CallSite callSite2 = ZkmStringPool.a("r", (long)434294386210707334L, (long)l2);
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = false;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)354444272064345743L, (long)l2);
                if (callSite2 == false) break block7;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)448616258273180210L, (long)l2);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)448616258273180210L, (long)l2);
                }
            }
            {
                if (callSite == false) return;
            }
            callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)372895234493664068L, (long)l2);
        }
        try {
            if (callSite == false) return;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l;
            objectArray3[0] = new ClientComponent146((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)463321053720925198L, (long)l2)), false);
            ClientComponent145.a(objectArray3);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)448616258273180210L, (long)l2);
        }
    }

    public String a() {
        return this.d;
    }

    public void l(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.d = string;
    }

    public boolean p(Object[] objectArray) {
        return this.j;
    }

    public void n(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.j = bl;
    }

    public boolean q() {
        return this.k;
    }

    public void o(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.k = bl;
    }

    public boolean r(Object[] objectArray) {
        return this.m;
    }

    public void p(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.m = bl;
    }

    public boolean s(Object[] objectArray) {
        return this.n;
    }

    public void q(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.n = bl;
    }

    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return "";
    }

    public ModuleComponent1 a(Object[] objectArray) {
        return null;
    }

    public List a(Object[] objectArray) {
        return this.u;
    }

    public List b(Object[] objectArray) {
        return this.v;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void r(Object[] objectArray) {
        block8: {
            boolean bl;
            Module module;
            String string;
            CompoundTag compoundTag;
            long l;
            block7: {
                CompoundTag compoundTag2 = (CompoundTag)objectArray[0];
                l = (Long)objectArray[1];
                l = eb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)7916446121868754012L, (long)l);
                try {
                    compoundTag = compoundTag2;
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.r>";
                    module = this;
                    if (callSite == false) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)7918453646757335528L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)7918453646757335528L, (long)l);
                    }
                }
                {
                    compoundTag.putBoolean(string, module.b);
                    if (this.r == null) break block8;
                }
                compoundTag = compoundTag2;
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.r>";
                module = this;
            }
            try {
                bl = module.r == OffOnMode2.On;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)7918453646757335528L, (long)l);
            }
            compoundTag.putBoolean(string, bl);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void s(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l2 = l = eb ^ l;
        long l3 = l2 ^ 0x629A63B6FC25L;
        long l4 = l2 ^ 0x54C6D41B041BL;
        CallSite callSite = ZkmStringPool.a("r", (long)4094196346915662161L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = compoundTag;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4244125933699364953L, (long)l);
        CallSite callSite2 = callSite;
        CompoundTag compoundTag2 = new CompoundTag();
        for (OptionBase optionBase : this.u) {
            Object object;
            OptionBase optionBase2;
            Object object2;
            ValueSetting7 valueSetting7;
            String string;
            CompoundTag compoundTag3;
            block33: {
                block32: {
                    block31: {
                        OptionBase optionBase3;
                        try {
                            boolean bl2;
                            try {
                                bl2 = optionBase instanceof ValueSetting7;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                            }
                            if (bl2) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                        }
                        if (this.v.contains(optionBase)) continue;
                        try {
                            optionBase3 = optionBase.g;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4102396148952810725L, (long)l);
                            }
                        }
                        if (optionBase3 != null && this.v.contains(optionBase.g)) continue;
                        try {
                            if (optionBase.e == null) break block31;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                            }
                            catch (RuntimeException runtimeException3) {
                                throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4102396148952810725L, (long)l);
                            }
                        }
                        {
                            if (this.v.contains(optionBase.e)) continue;
                        }
                    }
                    try {
                        compoundTag3 = compoundTag2;
                        if (!optionBase.f(new Object[0])) break block32;
                        string = "ghost.";
                        break block33;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                    }
                }
                string = "";
            }
            try {
                valueSetting7 = optionBase.e;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                }
                catch (RuntimeException runtimeException4) {
                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4102396148952810725L, (long)l);
                }
            }
            {
                object2 = valueSetting7 == null ? "" : optionBase.e.a + ".";
            }
            try {
                optionBase2 = optionBase.g;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
                }
                catch (RuntimeException runtimeException5) {
                    throw ZkmStringPool.a("r", (Object)runtimeException5, (long)4102396148952810725L, (long)l);
                }
            }
            {
                object = optionBase2 == null ? optionBase.a : optionBase.g.a + "." + optionBase.a;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            compoundTag3.put(string + (String)object2 + (String)object, (Tag)optionBase.e(objectArray3));
        }
        try {
            bl = compoundTag2.isEmpty();
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
        }
        try {
            if (bl) return;
            compoundTag.put("settings", (Tag)compoundTag2);
            return;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4102396148952810725L, (long)l);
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
    public CompoundTag a(Object[] var1_1) {
        block9: {
            block8: {
                var2_2 = (Long)var1_1[0];
                var4_3 = var2_2 ^ 126312032398713L;
                var6_4 = ZkmStringPool.a("r", (long)-251975401089929984L, (long)var2_2);
                try {
                    v0 = this.h;
                    v1 = MainVisualsMode.Visuals;
                    if (var6_4 == false) break block8;
                }
                catch (RuntimeException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-234204942507016012L, (long)var2_2);
                    }
                    catch (RuntimeException v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-234204942507016012L, (long)var2_2);
                    }
                }
                {
                    if (v0 == v1) ** GOTO lbl22
                }
                v0 = this.h;
                v1 = MainVisualsMode.Client;
            }
            try {
                if (v0 != v1) break block9;
lbl22:
                // 2 sources

                return null;
            }
            catch (RuntimeException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)-234204942507016012L, (long)var2_2);
            }
        }
        var7_5 = new CompoundTag();
        v5 = new Object[2];
        v5[1] = var7_5;
        v5[0] = var4_3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-40388954219463720L, (long)var2_2);
        return var7_5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag b(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        v0 = var2_2;
        var4_3 = v0 ^ 103131506557595L;
        var6_4 = v0 ^ 118268828170917L;
        var9_5 = new CompoundTag();
        v1 = ZkmStringPool.a("r", (long)-8898834729141957223L, (long)var2_2);
        var9_5.putBoolean("visible", this.k);
        var8_6 = v1;
        try {
            var9_5.putBoolean("notify", this.m);
            if (this.h == MainVisualsMode.Visuals) {
            }
            ** GOTO lbl79
        }
        catch (RuntimeException v2) {
            throw ZkmStringPool.a("r", (Object)v2, (long)-8768336015763572133L, (long)var2_2);
        }
        v3 = new Object[2];
        v3[1] = var4_3;
        v3[0] = var9_5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-8910348383587481881L, (long)var2_2);
        var10_7 = new CompoundTag();
        for (OptionBase var12_11 : this.u) {
            block67: {
                block66: {
                    try {
                        if (var12_11 instanceof ValueSetting7) {
                            continue;
                        }
                    }
                    catch (RuntimeException v4) {
                        throw ZkmStringPool.a("r", (Object)v4, (long)-8768336015763572133L, (long)var2_2);
                    }
                    try {
                        v5 = var10_7;
                        if (!var12_11.f(new Object[0])) break block66;
                        v6 = "ghost.";
                        break block67;
                    }
                    catch (RuntimeException v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-8768336015763572133L, (long)var2_2);
                    }
                }
                v6 = "";
            }
            try {
                v8 = var12_11.e;
            }
            catch (RuntimeException v9) {
                try {
                    throw ZkmStringPool.a("r", (Object)v9, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)-8768336015763572133L, (long)var2_2);
                }
            }
            {
                v11 = v8 == null ? "" : var12_11.e.a + ".";
            }
            try {
                v12 = var12_11.g;
            }
            catch (RuntimeException v13) {
                try {
                    throw ZkmStringPool.a("r", (Object)v13, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v14) {
                    throw ZkmStringPool.a("r", (Object)v14, (long)-8768336015763572133L, (long)var2_2);
                }
            }
            {
                v15 = v12 == null ? var12_11.a : var12_11.g.a + "." + var12_11.a;
            }
            v16 = new Object[1];
            v16[0] = var6_4;
            v5.put(v6 + (String)v11 + (String)v15, (Tag)var12_11.e(v16));
        }
        try {
            v17 = var10_7.isEmpty();
        }
        catch (RuntimeException v18) {
            throw ZkmStringPool.a("r", (Object)v18, (long)-8768336015763572133L, (long)var2_2);
        }
        try {
            if (!v17) {
                var9_5.put("settings", (Tag)var10_7);
            }
        }
        catch (RuntimeException v19) {
            throw ZkmStringPool.a("r", (Object)v19, (long)-8768336015763572133L, (long)var2_2);
        }
        try {
            return var9_5;
lbl79:
            // 1 sources

            v20 = new CompoundTag();
        }
        catch (RuntimeException v21) {
            throw ZkmStringPool.a("r", (Object)v21, (long)-8768336015763572133L, (long)var2_2);
        }
        var10_8 = v20;
        for (OptionBase var12_12 : this.u) {
            try {
                try {
                    v22 = var12_12 instanceof ValueSetting7;
                }
                catch (RuntimeException v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)-8768336015763572133L, (long)var2_2);
                }
                if (v22) {
                    continue;
                }
            }
            catch (RuntimeException v24) {
                throw ZkmStringPool.a("r", (Object)v24, (long)-8768336015763572133L, (long)var2_2);
            }
            try {
                if (!this.v.contains(var12_12)) {
                }
                ** GOTO lbl124
            }
            catch (RuntimeException v25) {
                try {
                    throw ZkmStringPool.a("r", (Object)v25, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v26) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v26, (long)-8768336015763572133L, (long)var2_2);
                    }
                    catch (RuntimeException v27) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v27, (long)-8768336015763572133L, (long)var2_2);
                        }
                        catch (RuntimeException v28) {
                            throw ZkmStringPool.a("r", (Object)v28, (long)-8768336015763572133L, (long)var2_2);
                        }
                    }
                }
            }
            {
                if (var12_12.g != null && this.v.contains(var12_12.g)) ** GOTO lbl124
            }
            try {
                if (var12_12.e == null) continue;
            }
            catch (RuntimeException v29) {
                try {
                    throw ZkmStringPool.a("r", (Object)v29, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v30) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v30, (long)-8768336015763572133L, (long)var2_2);
                    }
                    catch (RuntimeException v31) {
                        throw ZkmStringPool.a("r", (Object)v31, (long)-8768336015763572133L, (long)var2_2);
                    }
                }
            }
            {
                if (!this.v.contains(var12_12.e)) continue;
lbl124:
                // 3 sources

                v32 = var10_8;
                v33 = var12_12.f(new Object[0]) != false ? "ghost." : "";
            }
            try {
                v34 = var12_12.e;
            }
            catch (RuntimeException v35) {
                try {
                    throw ZkmStringPool.a("r", (Object)v35, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v36) {
                    throw ZkmStringPool.a("r", (Object)v36, (long)-8768336015763572133L, (long)var2_2);
                }
            }
            {
                v37 = v34 == null ? "" : var12_12.e.a + ".";
            }
            try {
                v38 = var12_12.g;
            }
            catch (RuntimeException v39) {
                try {
                    throw ZkmStringPool.a("r", (Object)v39, (long)-8768336015763572133L, (long)var2_2);
                }
                catch (RuntimeException v40) {
                    throw ZkmStringPool.a("r", (Object)v40, (long)-8768336015763572133L, (long)var2_2);
                }
            }
            {
                v41 = v38 == null ? var12_12.a : var12_12.g.a + "." + var12_12.a;
            }
            v42 = new Object[1];
            v42[0] = var6_4;
            v32.put(v33 + (String)v37 + (String)v41, (Tag)var12_12.e(v42));
        }
        try {
            v43 = var10_8.isEmpty();
        }
        catch (RuntimeException v44) {
            throw ZkmStringPool.a("r", (Object)v44, (long)-8768336015763572133L, (long)var2_2);
        }
        try {
            if (v43 != false) return var9_5;
            var9_5.put("settings", (Tag)var10_8);
            return var9_5;
        }
        catch (RuntimeException v45) {
            throw ZkmStringPool.a("r", (Object)v45, (long)-8768336015763572133L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag c(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x3F70B0E067E9L;
        long l4 = l2 ^ 0x3F70B0E067E9L;
        CompoundTag compoundTag = new CompoundTag();
        CallSite callSite = ZkmStringPool.a("r", (long)6567350331731561123L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        compoundTag.put("bind", (Tag)this.i.e(objectArray2));
        compoundTag.putBoolean("onlyWhenHolding", this.j);
        compoundTag.putBoolean("bindHidden", this.n);
        CompoundTag compoundTag2 = new CompoundTag();
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6500706812687958796L, (long)l).iterator();
        while (iterator.hasNext()) {
            boolean bl2;
            OptionBase optionBase = (OptionBase)iterator.next();
            try {
                bl2 = optionBase instanceof KeybindSetting;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)6565342506198247191L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6565342506198247191L, (long)l);
                }
            }
            {
                if (!bl2) continue;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            compoundTag2.put(optionBase.a, (Tag)optionBase.e(objectArray3));
        }
        try {
            bl = compoundTag2.isEmpty();
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6565342506198247191L, (long)l);
        }
        try {
            if (bl) return compoundTag;
            compoundTag.put("settings", (Tag)compoundTag2);
            return compoundTag;
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)6565342506198247191L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag d(Object[] objectArray) {
        CompoundTag compoundTag;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                long l2 = l ^ 0x1447DF67181FL;
                compoundTag = new CompoundTag();
                CallSite callSite = ZkmStringPool.a("r", (long)-8509926344601069466L, (long)l);
                try {
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8513622442322692654L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8513622442322692654L, (long)l);
                    }
                }
                {
                    if (this.h != MainVisualsMode.Client) break block6;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = compoundTag;
                objectArray2[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8496352050583220546L, (long)l);
            }
            compoundTag.putString("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.d>", this.d);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.d>", this.k);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.d>", this.m);
            compoundTag.putBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.d>", this.o);
        }
        return compoundTag;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] objectArray) {
        block8: {
            OffOnMode2 offOnMode2;
            boolean bl;
            long l;
            block7: {
                Module module;
                l = (Long)objectArray[0];
                CompoundTag compoundTag = (CompoundTag)objectArray[1];
                long l2 = (l = eb ^ l) ^ 0x531C0CC7CCDBL;
                boolean bl2 = compoundTag.getBooleanOr("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.t>", this.b);
                CallSite callSite = ZkmStringPool.a("r", (long)-8321043443403219707L, (long)l);
                try {
                    module = this;
                    bl = bl2;
                    if (callSite == false) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8306162192663383887L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-8306162192663383887L, (long)l);
                    }
                }
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = bl;
                    objectArray2[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray2, (long)-8296772918095959754L, (long)l);
                    if (!compoundTag.getBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.t>").isPresent()) break block8;
                }
                module = this;
                bl = (Boolean)compoundTag.getBoolean("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.t>").get();
            }
            try {
                offOnMode2 = bl ? OffOnMode2.On : OffOnMode2.Off;
            }
            catch (RuntimeException runtimeException) {
                throw ZkmStringPool.a("r", (Object)runtimeException, (long)-8306162192663383887L, (long)l);
            }
            module.r = offOnMode2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        Object object;
        Object object2;
        String string;
        OptionBase optionBase;
        CompoundTag compoundTag;
        block17: {
            OptionBase optionBase2;
            block14: {
                block15: {
                    CallSite callSite;
                    long l;
                    block16: {
                        ValueSetting7 valueSetting7;
                        block12: {
                            block13: {
                                compoundTag = (CompoundTag)objectArray[0];
                                l = (Long)objectArray[1];
                                optionBase = (OptionBase)objectArray[2];
                                l = eb ^ l;
                                callSite = ZkmStringPool.a("r", (long)21289653052836178L, (long)l);
                                try {
                                    string = optionBase.f(new Object[0]) ? "<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.u>" : "";
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)187958197257731728L, (long)l);
                                }
                                try {
                                    valueSetting7 = optionBase.e;
                                    if (callSite != false) break block12;
                                }
                                catch (RuntimeException runtimeException) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)187958197257731728L, (long)l);
                                    }
                                    catch (RuntimeException runtimeException2) {
                                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)187958197257731728L, (long)l);
                                    }
                                }
                                {
                                    if (valueSetting7 != null) break block13;
                                }
                                object2 = "";
                                break block16;
                            }
                            valueSetting7 = optionBase.e;
                        }
                        object2 = valueSetting7.a + ".";
                    }
                    try {
                        optionBase2 = optionBase.g;
                        if (callSite != false) break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException, (long)187958197257731728L, (long)l);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)187958197257731728L, (long)l);
                        }
                    }
                    {
                        if (optionBase2 != null) break block15;
                    }
                    object = optionBase.a;
                    break block17;
                }
                optionBase2 = optionBase.g;
            }
            object = optionBase2.a + "." + optionBase.a;
        }
        String string2 = string + (String)object2 + (String)object;
        compoundTag.getCompound(string2).ifPresent(optionBase::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(Object[] var1_1) {
        var4_2 = (CompoundTag)var1_1[0];
        var2_3 = (Long)var1_1[1];
        v0 = var2_3 = Module.eb ^ var2_3;
        var5_4 = v0 ^ 116708332714279L;
        var7_5 = v0 ^ 67788158351110L;
        v1 = new Object[2];
        v1[1] = var4_2;
        v1[0] = var5_4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-6943855454777793647L, (long)var2_3);
        var10_6 = var4_2.getCompoundOrEmpty("<UNRESOLVED_ZKM_STRING:dev/boze/client/kc.v>");
        var11_7 = this.u.iterator();
        var9_8 = ZkmStringPool.a("r", (long)-7033037386759432324L, (long)var2_3);
        block15: while (true) {
            v2 = var11_7.hasNext();
            while (v2) {
                block24: {
                    block23: {
                        block21: {
                            block22: {
                                block19: {
                                    block20: {
                                        var12_9 = (OptionBase)var11_7.next();
                                        try {
                                            v2 = var12_9 instanceof ValueSetting7;
                                            while (true) {
                                                v3 = var9_8;
                                                if (var2_3 < 0L) break block19;
                                                if (v3 != false) break block20;
                                                if (v2) continue block15;
                                                break;
                                            }
                                        }
                                        catch (RuntimeException v4) {
                                            throw ZkmStringPool.a("r", (Object)v4, (long)-7154599205236252482L, (long)var2_3);
                                        }
                                        v2 = this.v.contains(var12_9);
                                    }
                                    v3 = var9_8;
                                }
                                if (v3 != false) continue;
                                if (v2) continue block15;
                                try {
                                    v5 = var12_9.g;
                                    if (var2_3 < 0L || var9_8 != false) break block21;
                                }
                                catch (RuntimeException v6) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v6, (long)-7154599205236252482L, (long)var2_3);
                                    }
                                    catch (RuntimeException v7) {
                                        throw ZkmStringPool.a("r", (Object)v7, (long)-7154599205236252482L, (long)var2_3);
                                    }
                                }
                                {
                                    if (v5 == null) break block22;
                                }
                                v8 = this.v.contains(var12_9.g);
                                if (var2_3 < 0L) ** continue;
                                if (v8) continue block15;
                            }
                            v5 = var12_9;
                        }
                        try {
                            if (v5.e == null) break block23;
                        }
                        catch (RuntimeException v9) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v9, (long)-7154599205236252482L, (long)var2_3);
                            }
                            catch (RuntimeException v10) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v10, (long)-7154599205236252482L, (long)var2_3);
                                }
                                catch (RuntimeException v11) {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)-7154599205236252482L, (long)var2_3);
                                }
                            }
                        }
                        {
                            v12 = this;
                            if (var9_8 == false) {
                                if (v12.v.contains(var12_9.e)) continue block15;
                            }
                            break block24;
                        }
                    }
                    v12 = this;
                }
                v13 = new Object[3];
                v13[2] = var12_9;
                v13[1] = var7_5;
                v13[0] = var10_6;
                ZkmStringPool.a("\u00fd", (Object)v12, (Object)v13, (long)-7002548978118951329L, (long)var2_3);
                if (var9_8 != false) break block15;
                continue block15;
            }
            break;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(CompoundTag compoundTag) {
        block10: {
            MainVisualsMode mainVisualsMode;
            MainVisualsMode mainVisualsMode2;
            long l;
            long l2;
            block9: {
                l2 = eb ^ 0x1306B037F45CL;
                l = l2 ^ 0x5F222876FB5L;
                CallSite callSite = ZkmStringPool.a("r", (long)6411043972361572833L, (long)l2);
                try {
                    mainVisualsMode2 = this.h;
                    mainVisualsMode = MainVisualsMode.Visuals;
                    if (callSite != false) break block9;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)6496718066367669795L, (long)l2);
                    }
                    catch (RuntimeException runtimeException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException2, (long)6496718066367669795L, (long)l2);
                        }
                        catch (RuntimeException runtimeException3) {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)6496718066367669795L, (long)l2);
                        }
                    }
                }
                {
                    if (mainVisualsMode2 == mainVisualsMode) break block10;
                    mainVisualsMode2 = this.h;
                }
                mainVisualsMode = MainVisualsMode.Client;
            }
            if (mainVisualsMode2 != mainVisualsMode) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = compoundTag;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6369740467307602790L, (long)l2);
                return;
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
    public void b(CompoundTag var1_1) {
        v0 = var2_2 = Module.eb ^ 56258482944637L;
        var4_3 = v0 ^ 124578584703387L;
        var6_4 = v0 ^ 42674155831226L;
        this.k = var1_1.getBooleanOr("visible", this.k);
        var8_5 = ZkmStringPool.a("r", (long)-7766746830599518794L, (long)var2_2);
        try {
            this.m = var1_1.getBooleanOr("notify", this.m);
            v1 = this;
        }
        catch (RuntimeException v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)-7779446616449685502L, (long)var2_2);
            }
            catch (RuntimeException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-7779446616449685502L, (long)var2_2);
            }
        }
        {
            if (v1.h != MainVisualsMode.Visuals) ** GOTO lbl-1000
        }
        try {
            v4 = new Object[2];
            v4[1] = var1_1;
            v4[0] = var4_3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-7557494092797531347L, (long)var2_2);
            var1_1.getCompound("settings").ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$loadVisualsTag$0(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)this));
            return;
        }
        catch (RuntimeException v5) {
            try {
                throw ZkmStringPool.a("r", (Object)v5, (long)-7779446616449685502L, (long)var2_2);
            }
            catch (RuntimeException v6) {
                try {
                    throw ZkmStringPool.a("r", (Object)v6, (long)-7779446616449685502L, (long)var2_2);
                }
                catch (RuntimeException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)-7779446616449685502L, (long)var2_2);
                }
            }
        }
lbl-1000:
        // 1 sources

        {
            if (var1_1.getCompound("settings").isPresent() == false) return;
        }
        var9_6 = (CompoundTag)var1_1.getCompound("settings").get();
        var10_7 = this.u.iterator();
        while (var10_7.hasNext() != false) {
            block42: {
                block43: {
                    var11_8 = (OptionBase)var10_7.next();
                    try {
                        if (var11_8 instanceof ValueSetting7) {
                            continue;
                        }
                    }
                    catch (RuntimeException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)-7779446616449685502L, (long)var2_2);
                    }
                    try {
                        v9 = this.v.contains(var11_8);
                    }
                    catch (RuntimeException v10) {
                        throw ZkmStringPool.a("r", (Object)v10, (long)-7779446616449685502L, (long)var2_2);
                    }
                    try {
                        if (v9) break block42;
                    }
                    catch (RuntimeException v11) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v11, (long)-7779446616449685502L, (long)var2_2);
                        }
                        catch (RuntimeException v12) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v12, (long)-7779446616449685502L, (long)var2_2);
                            }
                            catch (RuntimeException v13) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v13, (long)-7779446616449685502L, (long)var2_2);
                                }
                                catch (RuntimeException v14) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v14, (long)-7779446616449685502L, (long)var2_2);
                                    }
                                    catch (RuntimeException v15) {
                                        throw ZkmStringPool.a("r", (Object)v15, (long)-7779446616449685502L, (long)var2_2);
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (var11_8.g == null) break block43;
                    }
                    if (this.v.contains(var11_8.g)) break block42;
                }
                try {
                    if (var11_8.e == null) continue;
                }
                catch (RuntimeException v16) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v16, (long)-7779446616449685502L, (long)var2_2);
                    }
                    catch (RuntimeException v17) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-7779446616449685502L, (long)var2_2);
                        }
                        catch (RuntimeException v18) {
                            throw ZkmStringPool.a("r", (Object)v18, (long)-7779446616449685502L, (long)var2_2);
                        }
                    }
                }
                {
                    v19 = this;
                    if (!v19.v.contains(var11_8.e)) continue;
                }
            }
            v20 = new Object[3];
            v20[2] = var11_8;
            v20[1] = var6_4;
            v20[0] = var9_6;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-7607167293095741725L, (long)var2_2);
        }
    }

    @Override
    public void c(CompoundTag compoundTag2) {
        compoundTag2.getCompound("bind").ifPresent(this.i::a);
        this.j = compoundTag2.getBooleanOr("onlyWhenHolding", this.j);
        this.n = compoundTag2.getBooleanOr("bindHidden", this.n);
        compoundTag2.getCompound("settings").ifPresent(compoundTag -> {
            long l = eb ^ 0x48EFAFD081FL;
            long l2 = l ^ 0x116B91FF0DD8L;
            Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-6395107623968063877L, (long)l).iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-6461311639548282924L, (long)l);
            while (iterator.hasNext()) {
                OptionBase optionBase = (OptionBase)iterator.next();
                try {
                    if (optionBase instanceof KeybindSetting) {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = optionBase;
                        objectArray[1] = l2;
                        objectArray[0] = compoundTag;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6624832424317041535L, (long)l);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6454804913615545760L, (long)l);
                }
                if (callSite != false) continue;
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void d(CompoundTag compoundTag) {
        block5: {
            Module module;
            block6: {
                long l = eb ^ 0x194CC7501780L;
                long l2 = l ^ 0xFB855E08C69L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5058718248555665333L, (long)l);
                try {
                    module = this;
                    if (callSite == false) break block5;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5047144422734379521L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-5047144422734379521L, (long)l);
                    }
                }
                {
                    if (module.h != MainVisualsMode.Client) break block6;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = compoundTag;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4919664179106086726L, (long)l);
            }
            compoundTag.getString("title").ifPresent(string -> {
                this.d = string;
            });
            this.k = compoundTag.getBooleanOr("visible", true);
            this.m = compoundTag.getBooleanOr("notify", false);
            module = this;
        }
        module.o = compoundTag.getBooleanOr("expanded", false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public CompoundTag e(Object[] objectArray) {
        CompoundTag compoundTag;
        long l;
        long l2;
        long l3;
        block20: {
            Module module;
            l3 = (Long)objectArray[0];
            long l4 = l3;
            l2 = l4 ^ 0L;
            l = l4 ^ 0L;
            compoundTag = new CompoundTag();
            CallSite callSite = ZkmStringPool.a("r", (long)4478151871615743804L, (long)l3);
            try {
                compoundTag.putBoolean("State", this.b);
                module = this;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4392688905386213630L, (long)l3);
                }
                catch (RuntimeException runtimeException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)4392688905386213630L, (long)l3);
                    }
                    catch (RuntimeException runtimeException3) {
                        throw ZkmStringPool.a("r", (Object)runtimeException3, (long)4392688905386213630L, (long)l3);
                    }
                }
            }
            {
                if (module.r == null) break block20;
                compoundTag.putBoolean("PrevState", this.r == OffOnMode2.On);
            }
        }
        compoundTag.putString("Title", this.d);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        compoundTag.put("Keybind", (Tag)this.i.e(objectArray2));
        compoundTag.putBoolean("OnlyWhileHolding", this.j);
        compoundTag.putBoolean("Visible", this.k);
        compoundTag.putBoolean("Notify", this.m);
        compoundTag.putBoolean("Expanded", this.o);
        compoundTag.putBoolean("BindHidden", this.n);
        Iterator iterator = this.u.iterator();
        while (true) {
            Object object;
            OptionBase optionBase;
            String string;
            CompoundTag compoundTag2;
            OptionBase optionBase2;
            block22: {
                block21: {
                    if (!iterator.hasNext()) {
                        return compoundTag;
                    }
                    optionBase2 = (OptionBase)iterator.next();
                    try {
                        if (optionBase2 instanceof ValueSetting7) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4392688905386213630L, (long)l3);
                    }
                    try {
                        compoundTag2 = compoundTag;
                        if (!optionBase2.f(new Object[0])) break block21;
                        string = "Ghost.";
                        break block22;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)4392688905386213630L, (long)l3);
                    }
                }
                string = "";
            }
            try {
                optionBase = optionBase2.g;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)4392688905386213630L, (long)l3);
                }
                catch (RuntimeException runtimeException4) {
                    throw ZkmStringPool.a("r", (Object)runtimeException4, (long)4392688905386213630L, (long)l3);
                }
            }
            {
                object = optionBase == null ? optionBase2.a : optionBase2.g.a + "." + optionBase2.a;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            compoundTag2.put(string + (String)object, (Tag)optionBase2.e(objectArray3));
        }
    }

    /*
     * Loose catch block
     */
    @Override
    public Module a(CompoundTag compoundTag) {
        long l;
        long l2;
        block26: {
            OffOnMode2 offOnMode2;
            block28: {
                block27: {
                    block25: {
                        long l3 = l2 = eb ^ 0x37070EB41445L;
                        long l4 = l3 ^ 0x18CAD675FA50L;
                        l = l3 ^ 0x5E24876BAD7EL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-5039813006017844338L, (long)l2);
                        boolean bl = compoundTag.getBoolean("State").isPresent();
                        {
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                            }
                        }
                        try {
                            if (!bl) break block25;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (boolean)((Boolean)compoundTag.getBoolean("State").get());
                            objectArray[0] = l4;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-5021307787393818691L, (long)l2);
                        }
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                        }
                    }
                    if (!compoundTag.getBoolean("PrevState").isPresent()) break block26;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                        }
                    }
                    try {
                        Module module = this;
                        if (!((Boolean)compoundTag.getBoolean("PrevState").get()).booleanValue()) break block27;
                        offOnMode2 = OffOnMode2.On;
                        break block28;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                    }
                }
                offOnMode2 = OffOnMode2.Off;
            }
            module.r = offOnMode2;
        }
        try {
            if (compoundTag.getString("Title").isPresent()) {
                this.d = (String)compoundTag.getString("Title").get();
            }
        }
        catch (Exception exception) {
            throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
        }
        this.j = compoundTag.getBooleanOr("OnlyWhileHolding", false);
        this.k = compoundTag.getBooleanOr("Visible", true);
        this.m = compoundTag.getBooleanOr("Notify", false);
        this.o = compoundTag.getBooleanOr("Expanded", false);
        this.n = compoundTag.getBooleanOr("BindHidden", false);
        for (OptionBase optionBase : this.u) {
            Object object;
            String string;
            block30: {
                block29: {
                    try {
                        if (optionBase instanceof ValueSetting7) {
                            continue;
                        }
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                    }
                    try {
                        string = optionBase.f(new Object[0]) ? "Ghost." : "";
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                    }
                    OptionBase optionBase2 = optionBase.g;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                        }
                    }
                    try {
                        if (optionBase2 != null) break block29;
                        object = optionBase.a;
                        break block30;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
                    }
                }
                object = optionBase.g.a + "." + optionBase.a;
            }
            String string2 = string + (String)object;
            try {
                if (!compoundTag.getCompound(string2).isPresent()) continue;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)-5029994492552886726L, (long)l2);
            }
            try {
                optionBase.a((CompoundTag)compoundTag.getCompound(string2).get());
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = exception;
                CollectionHolder.a(objectArray);
                Bootstrap.a.warn("Setting " + optionBase.a + " in module " + this.c + " could not be loaded from config");
            }
        }
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JsonObject b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0L;
        JsonObject jsonObject = new JsonObject();
        CallSite callSite = ZkmStringPool.a("r", (long)-6292132549870902860L, (long)l);
        jsonObject.addProperty("DescriptionSeen", Boolean.valueOf(this.f));
        Iterator iterator = this.u.iterator();
        while (iterator.hasNext()) {
            Object object;
            OptionBase optionBase;
            String string;
            JsonObject jsonObject2;
            OptionBase optionBase2 = (OptionBase)iterator.next();
            try {
                jsonObject2 = jsonObject;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6161563209997887882L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-6161563209997887882L, (long)l);
                }
            }
            {
                string = optionBase2.f(new Object[0]) ? "Ghost." : "";
            }
            try {
                optionBase = optionBase2.g;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-6161563209997887882L, (long)l);
                }
                catch (RuntimeException runtimeException3) {
                    throw ZkmStringPool.a("r", (Object)runtimeException3, (long)-6161563209997887882L, (long)l);
                }
            }
            {
                object = optionBase == null ? optionBase2.a : optionBase2.g.a + "." + optionBase2.a;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            jsonObject2.add(string + (String)object, (JsonElement)optionBase2.b(objectArray2));
        }
        return jsonObject;
    }

    /*
     * Loose catch block
     */
    public Module b(Object[] objectArray) {
        JsonObject jsonObject = (JsonObject)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0x32BD4A168717L;
        long l4 = l2 ^ 0x227A27843175L;
        CallSite callSite = ZkmStringPool.a("r", (long)2660152769501539827L, (long)l);
        try {
            if (jsonObject.has("DescriptionSeen")) {
                this.f = jsonObject.get("DescriptionSeen").getAsBoolean();
            }
        }
        catch (Exception exception) {
            throw ZkmStringPool.a("r", (Object)exception, (long)2754693299969808945L, (long)l);
        }
        for (OptionBase optionBase : this.u) {
            block19: {
                Object object;
                String string;
                block18: {
                    OptionBase optionBase2;
                    block16: {
                        block17: {
                            block15: {
                                block14: {
                                    try {
                                        if (!optionBase.f(new Object[0])) break block14;
                                        string = "Ghost.";
                                        break block15;
                                    }
                                    catch (Exception exception) {
                                        throw ZkmStringPool.a("r", (Object)exception, (long)2754693299969808945L, (long)l);
                                    }
                                }
                                string = "";
                            }
                            optionBase2 = optionBase.g;
                            if (callSite != false) break block16;
                            {
                                catch (Exception exception) {
                                    throw ZkmStringPool.a("r", (Object)exception, (long)2754693299969808945L, (long)l);
                                }
                            }
                            try {
                                if (optionBase2 != null) break block17;
                                object = optionBase.a;
                                break block18;
                            }
                            catch (Exception exception) {
                                throw ZkmStringPool.a("r", (Object)exception, (long)2754693299969808945L, (long)l);
                            }
                        }
                        optionBase2 = optionBase.g;
                    }
                    object = optionBase2.a + "." + optionBase.a;
                }
                String string2 = string + (String)object;
                try {
                    if (callSite != false || !jsonObject.has(string2)) break block19;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)2754693299969808945L, (long)l);
                }
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = jsonObject.getAsJsonObject(string2);
                    objectArray2[0] = l3;
                    optionBase.a(objectArray2);
                }
                catch (Exception exception) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l4;
                    objectArray3[0] = exception;
                    CollectionHolder.a(objectArray3);
                    Bootstrap.a.warn("Setting " + optionBase.a + " in module " + this.c + " could not be loaded from local data");
                }
            }
            if (callSite == false) continue;
        }
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                CallSite callSite;
                long l;
                block13: {
                    block14: {
                        l = eb ^ 0x1BA4BAC89FDBL;
                        callSite = ZkmStringPool.a("r", (long)3710845303960255078L, (long)l);
                        try {
                            object3 = this;
                            if (callSite != false) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)runtimeException, (long)3580346358064369060L, (long)l);
                            }
                            catch (RuntimeException runtimeException2) {
                                throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3580346358064369060L, (long)l);
                            }
                        }
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                try {
                    if (object3 == null) return false;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)3580346358064369060L, (long)l);
                    }
                    catch (RuntimeException runtimeException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)runtimeException3, (long)3580346358064369060L, (long)l);
                        }
                        catch (RuntimeException runtimeException4) {
                            throw ZkmStringPool.a("r", (Object)runtimeException4, (long)3580346358064369060L, (long)l);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (callSite != false) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        Module module = (Module)object2;
        return Objects.equals(this.c, module.c);
    }

    public int hashCode() {
        return Objects.hash(this.c);
    }

    public int a(@NotNull Module module) {
        return this.c.compareTo(module.c);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientModule clientModule = (ClientModule)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        l = eb ^ l;
        for (Object object : BozeInstance.INSTANCE.getAddons()) {
            block6: while (true) {
                Addon addon = (Addon)object;
                for (ClientModuleExtension clientModuleExtension : addon.extensions) {
                    block9: {
                        block10: {
                            try {
                                if (l >= 0L) {
                                    object = clientModuleExtension.parent;
                                    if (l <= 0L) continue block6;
                                    if (object != clientModule) break block9;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5995831671803096895L, (long)l);
                                }
                                catch (RuntimeException runtimeException2) {
                                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-5995831671803096895L, (long)l);
                                }
                            }
                            {
                                if (!bl) break block10;
                            }
                            clientModuleExtension.enable();
                            break block9;
                        }
                        clientModuleExtension.disable();
                    }
                    if (l >= 0L) continue;
                }
                break;
            }
            if (l > 0L) continue;
        }
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = eb ^ 0x78B60B0E6E11L;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)compoundTag, (long)-4410031136418333895L, (long)l);
    }

    public int compareTo(@NotNull Object object) {
        long l = eb ^ 0x6BFB6086BFAEL;
        return (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)((Module)object), (long)1392275568811865627L, (long)l);
    }

    private /* synthetic */ void lambda$loadVisualsTag$0(CompoundTag compoundTag) {
        long l = eb ^ 0x3C839ECE175FL;
        long l2 = l ^ 0x2966F5CC1298L;
        Iterator iterator = this.u.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5110187816574015340L, (long)l);
        while (iterator.hasNext()) {
            block7: {
                OptionBase optionBase = (OptionBase)iterator.next();
                try {
                    if (callSite == false) break block7;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)runtimeException, (long)-5103751367046150880L, (long)l);
                    }
                    catch (RuntimeException runtimeException2) {
                        throw ZkmStringPool.a("r", (Object)runtimeException2, (long)-5103751367046150880L, (long)l);
                    }
                }
                if (optionBase instanceof ValueSetting7) {
                    continue;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = optionBase;
                objectArray[1] = l2;
                objectArray[0] = compoundTag;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4949484509463258175L, (long)l);
            }
            if (callSite != false) continue;
        }
    }

    static {
        eb = 68954905880872L;
        long l = eb ^ 0x420AFD8442D3L;
        ib = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-1213847578361795162L, (long)l);
        a = false;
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

