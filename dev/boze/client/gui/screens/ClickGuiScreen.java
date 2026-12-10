/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.Hud
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.network.chat.Component
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.screens;

import dev.boze.api.BozeInstance;
import dev.boze.api.addon.Addon;
import dev.boze.client.command.commands.LoadCommand;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AbsoluteRelativeMode;
import dev.boze.client.enums.AltManagerMode;
import dev.boze.client.enums.GuihudMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.enums.RgbaHsbaMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.gui.components.ClientComponent33;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent63;
import dev.boze.client.gui.components.SettingElement10;
import dev.boze.client.gui.components.SettingElement5;
import dev.boze.client.gui.components.SettingElement6;
import dev.boze.client.gui.components.SettingElement7;
import dev.boze.client.gui.components.SettingElement8;
import dev.boze.client.gui.components.SettingElement9;
import dev.boze.client.gui.components.TextComponent2;
import dev.boze.client.gui.popups.AddAccountPopup;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Accounts;
import dev.boze.client.systems.modules.client.Gui;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.ModuleHelper4;
import dev.boze.client.utils.TtfGuiHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData16;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.DoubleState3;
import dev.boze.client.utils.state.DoubleState4;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClickGuiScreen
extends Screen
implements MinecraftAccessor {
    public AltManagerMode a = AltManagerMode.Normal;
    public FloatState5 b;
    public float c = 0.5f;
    private final LongState16 d = new LongState16();
    private long e;
    private long f;
    private boolean g;
    private boolean h;
    public static boolean i;
    public static final ClickGuiScreen j;
    public boolean k = false;
    public double m;
    public double n;
    public IBeamMode o = IBeamMode.Normal;
    public Screen p = null;
    private final ArrayList q = new ArrayList();
    private final ArrayList r = new ArrayList();
    private final ArrayList s = new ArrayList();
    private final ArrayList t = new ArrayList();
    private String u = null;
    private double v = 0.0;
    private double w = 0.0;
    private SettingElement9 x = null;
    private SettingElement7 y = null;
    private boolean z = false;
    private static final long B;
    private static final Map E;

    public ClickGuiScreen() {
        super((Component)Component.literal((String)"ClickGUI"));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public ClientComponent33 a(Object[] objectArray) {
        ArrayList arrayList;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                l = B ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-1765572362798688060L, (long)l);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-1953800154783632496L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-1953800154783632496L, (long)l);
                    }
                }
                if (!arrayList.isEmpty()) break block6;
                return null;
            }
            arrayList = this.t.get(this.t.size() - 1);
        }
        ClientComponent33 clientComponent33 = (ClientComponent33)((Object)arrayList);
        return clientComponent33;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block6: {
            long l;
            block5: {
                ClientComponent33 clientComponent33 = (ClientComponent33)objectArray[0];
                long l2 = (Long)objectArray[1];
                long l3 = l2 = B ^ l2;
                long l4 = l3 ^ 0x20828263CC4CL;
                l = l3 ^ 0x3DD33E01C0E9L;
                CallSite callSite = ZkmStringPool.a("r", (long)5045767880867756477L, (long)l2);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                this.e(objectArray2);
                CallSite callSite2 = callSite;
                try {
                    if (callSite2 == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)5015870278007591657L, (long)l2);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)5015870278007591657L, (long)l2);
                    }
                }
                {
                    if (clientComponent33 == null) break block6;
                }
                this.t.add(clientComponent33);
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            this.f(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        block11: {
            int n;
            ClientComponent33 clientComponent33;
            block12: {
                long l2 = (Long)objectArray[0];
                ClientComponent33 clientComponent332 = (ClientComponent33)objectArray[1];
                clientComponent33 = (ClientComponent33)objectArray[2];
                l = (l2 = B ^ l2) ^ 0xC1815DF5216L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3100417266380166334L, (long)l2);
                try {
                    if (clientComponent33 == null) {
                        return;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l2);
                }
                int n2 = this.t.indexOf(clientComponent332);
                try {
                    n = n2;
                    if (callSite == null) break block11;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l2);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-2925999751687340010L, (long)l2);
                    }
                }
                {
                    if (n < 0) break block12;
                }
                while (this.t.size() > n2 + 1) {
                    ClientComponent33 clientComponent333 = (ClientComponent33)this.t.remove(this.t.size() - 1);
                    try {
                        clientComponent333.e(new Object[0]);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-2925999751687340010L, (long)l2);
                    }
                }
            }
            n = this.t.add(clientComponent33) ? 1 : 0;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.f(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        ArrayList arrayList;
        long l;
        block5: {
            block6: {
                long l2 = (Long)objectArray[0];
                l = (l2 = B ^ l2) ^ 0x7D60E63765D8L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2074070816927769460L, (long)l2);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-2257794615083812904L, (long)l2);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-2257794615083812904L, (long)l2);
                    }
                }
                if (!arrayList.isEmpty()) break block6;
                return;
            }
            arrayList = this.t.remove(this.t.size() - 1);
        }
        ClientComponent33 clientComponent33 = (ClientComponent33)((Object)arrayList);
        clientComponent33.e(new Object[0]);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        this.f(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        ClientComponent33 clientComponent33;
        long l2;
        block8: {
            ArrayList arrayList;
            block7: {
                l2 = (Long)objectArray[0];
                clientComponent33 = (ClientComponent33)objectArray[1];
                l = (l2 = B ^ l2) ^ 0x71BC11EA18D1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7044079207120805499L, (long)l2);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block7;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7087611250833700143L, (long)l2);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-7087611250833700143L, (long)l2);
                    }
                }
                {
                    if (arrayList.isEmpty()) break block8;
                }
                arrayList = this.t.remove(this.t.size() - 1);
            }
            ClientComponent33 clientComponent332 = (ClientComponent33)((Object)arrayList);
            clientComponent332.e(new Object[0]);
        }
        try {
            if (clientComponent33 == null) return;
            this.t.add(clientComponent33);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            this.f(objectArray2);
            return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7087611250833700143L, (long)l2);
        }
    }

    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = B ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)1865386097767933528L, (long)l);
        while (!this.t.isEmpty()) {
            ClientComponent33 clientComponent33 = (ClientComponent33)this.t.remove(this.t.size() - 1);
            clientComponent33.e(new Object[0]);
            if (callSite != null) continue;
        }
    }

    public void f(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        long l;
        long l2;
        block14: {
            double d4;
            block13: {
                l2 = (Long)objectArray[0];
                l = (l2 = B ^ l2) ^ 0x1F1C2D239F3EL;
                CallSite callSite = ZkmStringPool.a("r", (long)1532969435827727101L, (long)l2);
                try {
                    if (this.t.isEmpty()) {
                        return;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l2);
                }
                d3 = 12.0 * GuiHelper4.a;
                d4 = 0.0;
                for (ClientComponent33 clientComponent33 : this.t) {
                    d4 += clientComponent33.d;
                    try {
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l2);
                    }
                }
                try {
                    if (this.t.size() <= 1) break block13;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l2);
                }
                d4 += d3 * (double)(this.t.size() - 1);
            }
            double d5 = ClickGuiScreen.l.getWindow().getGuiScaledWidth();
            d2 = ClickGuiScreen.l.getWindow().getGuiScaledHeight();
            d = d5 * 0.5 - d4 * 0.5;
            try {
                if (!(d < 0.0)) break block14;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l2);
            }
            d = 0.0;
        }
        double d6 = d;
        for (ClientComponent33 clientComponent33 : this.t) {
            double d7;
            double d8;
            block15: {
                d8 = d6;
                d7 = d2 * 0.5 - clientComponent33.e * 0.5;
                try {
                    if (!(d7 < 0.0)) break block15;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)1647169308468265385L, (long)l2);
                }
                d7 = 0.0;
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = d7;
            objectArray2[1] = l;
            objectArray2[0] = d8;
            clientComponent33.b(objectArray2);
            d6 += clientComponent33.d + d3;
        }
    }

    public void g(Object[] objectArray) {
        String string = (String)objectArray[0];
        double d = (Double)objectArray[1];
        double d2 = (Double)objectArray[2];
        this.u = string;
        this.v = d;
        this.w = d2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private ArrayList a(Object[] objectArray) {
        ClickGuiScreen clickGuiScreen;
        block5: {
            long l = (Long)objectArray[0];
            l = B ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3369714973312930169L, (long)l);
            try {
                clickGuiScreen = this;
                if (callSite == null) return clickGuiScreen.q;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                try {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3269184228222728749L, (long)l);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-3269184228222728749L, (long)l);
                }
            }
            if (!clickGuiScreen.k) break block5;
            return this.r;
        }
        clickGuiScreen = this;
        return clickGuiScreen.q;
    }

    public void extractBackground(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
    }

    public void extractRenderState(GuiGraphicsExtractor guiGraphicsExtractor, int n, int n2, float f) {
        this.m = n;
        this.n = n2;
    }

    public void h(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        long l = (Long)objectArray[1];
        long l2 = (l = B ^ l) ^ 0x2D0ECB1F7A9CL;
        TtfGuiHelper.a(new Object[]{GuihudMode.GUI});
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = Float.valueOf(f);
        objectArray2[3] = (int)this.n;
        objectArray2[2] = (int)this.m;
        objectArray2[1] = l2;
        objectArray2[0] = null;
        this.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(Object[] var1_1) {
        block210: {
            block217: {
                block218: {
                    block215: {
                        block214: {
                            block211: {
                                block209: {
                                    block208: {
                                        block207: {
                                            block206: {
                                                block205: {
                                                    block204: {
                                                        block202: {
                                                            block203: {
                                                                block201: {
                                                                    block219: {
                                                                        block200: {
                                                                            block199: {
                                                                                block198: {
                                                                                    var2_2 = (GuiGraphicsExtractor)var1_1[0];
                                                                                    var6_3 = (Long)var1_1[1];
                                                                                    var3_4 = (Integer)var1_1[2];
                                                                                    var5_5 = (Integer)var1_1[3];
                                                                                    var4_6 = ((Float)var1_1[4]).floatValue();
                                                                                    v0 = var6_3 = ClickGuiScreen.B ^ var6_3;
                                                                                    var8_7 = v0 ^ 36590213408599L;
                                                                                    var10_8 = v0 ^ 48595356919898L;
                                                                                    var12_9 = v0 ^ 92995364417858L;
                                                                                    var14_10 = v0 ^ 107756626962102L;
                                                                                    var16_11 = v0 ^ 14379387605732L;
                                                                                    var18_12 = v0 ^ 92995364417858L;
                                                                                    var20_13 = v0 ^ 76423593521590L;
                                                                                    var22_14 = v0 ^ 92995364417858L;
                                                                                    var24_15 = v0 ^ 84417413964589L;
                                                                                    var26_16 = v0 ^ 26420739385789L;
                                                                                    var28_17 = v0 ^ 134540530765642L;
                                                                                    var30_18 = v0 ^ 57441097756696L;
                                                                                    var32_19 = v0 ^ 57504514814392L;
                                                                                    var34_20 = v0 ^ 67954638137626L;
                                                                                    var36_21 = v0 ^ 108851955038384L;
                                                                                    var38_22 = v0 ^ 91526433306944L;
                                                                                    var40_23 = v0 ^ 134765963904610L;
                                                                                    var42_24 = v0 ^ 61885653121634L;
                                                                                    var44_25 = v0 ^ 136620474050525L;
                                                                                    var46_26 = v0 ^ 56417335759436L;
                                                                                    var48_27 = v0 ^ 60448648580550L;
                                                                                    var50_28 = v0 ^ 123549458317980L;
                                                                                    var52_29 = v0 ^ 96199255234037L;
                                                                                    var54_30 = ZkmStringPool.a("r", (long)7332522316889037433L, (long)var6_3);
                                                                                    try {
                                                                                        v1 = FloatState5.k;
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v2) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v2, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                        catch (IndexOutOfBoundsException v3) {
                                                                                            throw ZkmStringPool.a("r", (Object)v3, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                    }
                                                                                    {
                                                                                        if (v1) break block198;
                                                                                    }
                                                                                    FloatState5.a(new Object[0]);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (!this.h) break block199;
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v4) {
                                                                                        throw ZkmStringPool.a("r", (Object)v4, (long)7376758083280449837L, (long)var6_3);
                                                                                    }
                                                                                    this.e = System.currentTimeMillis();
                                                                                    this.h = false;
                                                                                }
                                                                                catch (IndexOutOfBoundsException v5) {
                                                                                    throw ZkmStringPool.a("r", (Object)v5, (long)7376758083280449837L, (long)var6_3);
                                                                                }
                                                                            }
                                                                            if ((var55_31 = Gui.x.aI.a(new Object[0]).intValue()) <= 0) ** GOTO lbl85
                                                                            var56_32 = System.currentTimeMillis();
                                                                            try {
                                                                                v6 = this;
                                                                            }
                                                                            catch (IndexOutOfBoundsException v7) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)7376758083280449837L, (long)var6_3);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v8) {
                                                                                    try {
                                                                                        throw ZkmStringPool.a("r", (Object)v8, (long)7376758083280449837L, (long)var6_3);
                                                                                    }
                                                                                    catch (IndexOutOfBoundsException v9) {
                                                                                        try {
                                                                                            throw ZkmStringPool.a("r", (Object)v9, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                        catch (IndexOutOfBoundsException v10) {
                                                                                            throw ZkmStringPool.a("r", (Object)v10, (long)7376758083280449837L, (long)var6_3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            {
                                                                                if (!v6.g) break block200;
                                                                                this.c = 1.0f - (float)Math.min(1.0, (double)(var56_32 - this.f) / (double)var55_31);
                                                                                v11 = this;
                                                                            }
                                                                            if (v11.c <= 0.0f) {
                                                                                this.c = 0.0f;
                                                                                this.onClose();
                                                                                return;
                                                                            }
                                                                            break block219;
                                                                        }
                                                                        this.c = (float)Math.min(1.0, (double)(var56_32 - this.e) / (double)var55_31);
                                                                    }
                                                                    try {
                                                                        break block201;
lbl85:
                                                                        // 1 sources

                                                                        this.c = 1.0f;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v12) {
                                                                        throw ZkmStringPool.a("r", (Object)v12, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                }
                                                                try {
                                                                    ClientComponent63.b = this.c;
                                                                    this.o = IBeamMode.Normal;
                                                                    v13 = new Object[1];
                                                                    v13[0] = var14_10;
                                                                    ZkmStringPool.a("r", (Object)v13, (long)7275515017091650678L, (long)var6_3);
                                                                    v14 = this;
                                                                }
                                                                catch (IndexOutOfBoundsException v15) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v15, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v16) {
                                                                        throw ZkmStringPool.a("r", (Object)v16, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                }
                                                                {
                                                                    if (v14.a != AltManagerMode.AltManager) break block202;
                                                                }
                                                                try {
                                                                    v17 = this.t.isEmpty();
                                                                }
                                                                catch (IndexOutOfBoundsException v18) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v18, (long)7376758083280449837L, (long)var6_3);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v19) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v19, (long)7376758083280449837L, (long)var6_3);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v20) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v20, (long)7376758083280449837L, (long)var6_3);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v21) {
                                                                                throw ZkmStringPool.a("r", (Object)v21, (long)7376758083280449837L, (long)var6_3);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (!v17) break block202;
                                                                    if (this.p == null) break block203;
                                                                }
                                                                ClickGuiScreen.l.gui.setScreen(this.p);
                                                                break block202;
                                                            }
                                                            ClickGuiScreen.l.gui.setScreen((Screen)new JoinMultiplayerScreen((Screen)new TitleScreen()));
                                                        }
                                                        try {
                                                            try {
                                                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)7208349732175288346L, (long)var6_3) == false) break block204;
                                                            }
                                                            catch (IndexOutOfBoundsException v22) {
                                                                throw ZkmStringPool.a("r", (Object)v22, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            TextComponent2.a = true;
                                                        }
                                                        catch (IndexOutOfBoundsException v23) {
                                                            throw ZkmStringPool.a("r", (Object)v23, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                    }
                                                    try {
                                                        if (this.k) {
                                                        }
                                                        ** GOTO lbl193
                                                    }
                                                    catch (IndexOutOfBoundsException v24) {
                                                        throw ZkmStringPool.a("r", (Object)v24, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    var56_33 = HUD.x.B.a(new Object[0]) * (double)Math.min(ClickGuiScreen.l.getWindow().getGuiScaledWidth(), ClickGuiScreen.l.getWindow().getGuiScaledHeight());
                                                    FloatState5.c(new Object[0]);
                                                    v25 = new Object[6];
                                                    v25[5] = ISO88591CryptoHelper3.a;
                                                    v25[4] = (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() - var56_33;
                                                    v25[3] = (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() / 2.0;
                                                    v25[2] = var56_33;
                                                    v25[1] = var28_17;
                                                    v25[0] = (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() / 2.0;
                                                    FloatState5.l(v25);
                                                    v26 = new Object[6];
                                                    v26[5] = ISO88591CryptoHelper3.a;
                                                    v26[4] = (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() / 2.0;
                                                    v26[3] = (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() - var56_33;
                                                    v26[2] = (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() / 2.0;
                                                    v26[1] = var28_17;
                                                    v26[0] = var56_33;
                                                    FloatState5.l(v26);
                                                    v27 = new Object[1];
                                                    v27[0] = var32_19;
                                                    FloatState5.d(v27);
                                                    for (SettingElement5 var59_39 : this.s) {
                                                        try {
                                                            v28 = new Object[4];
                                                            v28[3] = var16_11;
                                                            v28[2] = (double)var4_6;
                                                            v28[1] = (double)var5_5;
                                                            v28[0] = (double)var3_4;
                                                            ZkmStringPool.a("\u00fd", (Object)var59_39 /* !! */ , (Object)v28, (long)7326968399009156233L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v29) {
                                                            throw ZkmStringPool.a("r", (Object)v29, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                    }
                                                    try {
                                                        break block205;
lbl193:
                                                        // 1 sources

                                                        cfr_temp_0 = ZkmStringPool.a("r", (Object)new Object[0], (long)7276005203304052690L, (long)var6_3).c - 0.0f;
                                                        v30 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    }
                                                    catch (IndexOutOfBoundsException v31) {
                                                        throw ZkmStringPool.a("r", (Object)v31, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    try {
                                                        try {
                                                            if (v30 <= 0) break block205;
                                                        }
                                                        catch (IndexOutOfBoundsException v32) {
                                                            throw ZkmStringPool.a("r", (Object)v32, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        FloatState5.c(new Object[0]);
                                                        v33 = new Object[6];
                                                        v33[5] = ZkmStringPool.a("r", (Object)new Object[0], (long)7276005203304052690L, (long)var6_3);
                                                        v33[4] = (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight();
                                                        v33[3] = (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth();
                                                        v33[2] = 0.0;
                                                        v33[1] = var38_22;
                                                        v33[0] = 0.0;
                                                        FloatState5.g(v33);
                                                        v34 = new Object[1];
                                                        v34[0] = var32_19;
                                                        FloatState5.d(v34);
                                                    }
                                                    catch (IndexOutOfBoundsException v35) {
                                                        throw ZkmStringPool.a("r", (Object)v35, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!this.t.isEmpty()) ** GOTO lbl621
                                                    }
                                                    catch (IndexOutOfBoundsException v36) {
                                                        throw ZkmStringPool.a("r", (Object)v36, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                }
                                                catch (IndexOutOfBoundsException v37) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v37, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    catch (IndexOutOfBoundsException v38) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v38, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v39) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v39, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            catch (IndexOutOfBoundsException v40) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v40, (long)7376758083280449837L, (long)var6_3);
                                                                }
                                                                catch (IndexOutOfBoundsException v41) {
                                                                    throw ZkmStringPool.a("r", (Object)v41, (long)7376758083280449837L, (long)var6_3);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (ZkmStringPool.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3) == false) break block206;
                                                }
                                                if (this.b == null) {
                                                    this.b = new FloatState5(RgbaHsbaMode.RGBA);
                                                }
                                                v42 = new Object[1];
                                                v42[0] = var30_18;
                                                this.b.u(v42);
                                                this.b.b = true;
                                            }
                                            ClickGuiScreen.i = false;
                                            v43 = new Object[1];
                                            v43[0] = var8_7;
                                            for (GuiHelper4 var57_40 : this.a(v43)) {
                                                try {
                                                    try {
                                                        v44 = var57_40 instanceof SettingElement6;
                                                    }
                                                    catch (IndexOutOfBoundsException v45) {
                                                        throw ZkmStringPool.a("r", (Object)v45, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    if (v44) {
                                                    }
                                                    ** GOTO lbl-1000
                                                }
                                                catch (IndexOutOfBoundsException v46) {
                                                    throw ZkmStringPool.a("r", (Object)v46, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                var58_37 = (SettingElement6)var57_40;
                                                try {
                                                    v47 = new Object[3];
                                                    v47[2] = var48_27;
                                                    v47[1] = (double)var5_5;
                                                    v47[0] = (double)var3_4;
                                                    v48 = var58_37.g(v47);
                                                }
                                                catch (IndexOutOfBoundsException v49) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v49, (long)7376758083280449837L, (long)var6_3);
                                                    }
                                                    catch (IndexOutOfBoundsException v50) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v50, (long)7376758083280449837L, (long)var6_3);
                                                        }
                                                        catch (IndexOutOfBoundsException v51) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v51, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                            catch (IndexOutOfBoundsException v52) {
                                                                throw ZkmStringPool.a("r", (Object)v52, (long)7376758083280449837L, (long)var6_3);
                                                            }
                                                        }
                                                    }
                                                }
                                                {
                                                    if (!v48) ** GOTO lbl-1000
                                                }
                                                ClickGuiScreen.i = true;
                                                break;
lbl-1000:
                                                // 2 sources

                                                {
                                                    v53 = var57_40 instanceof SettingElement5;
                                                }
                                                if (!v53) continue;
                                                var59_39 /* !! */  = (SettingElement5)var57_40;
                                                try {
                                                    v54 = new Object[3];
                                                    v54[2] = (double)var5_5;
                                                    v54[1] = (double)var3_4;
                                                    v54[0] = var50_28;
                                                    if (!var59_39 /* !! */ .g(v54)) continue;
                                                }
                                                catch (IndexOutOfBoundsException v55) {
                                                    throw ZkmStringPool.a("r", (Object)v55, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                try {
                                                    ClickGuiScreen.i = true;
                                                    break;
                                                }
                                                catch (IndexOutOfBoundsException v56) {
                                                    throw ZkmStringPool.a("r", (Object)v56, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            v57 = new Object[1];
                                            v57[0] = var8_7;
                                            for (GuiHelper4 var57_40 : this.a(v57)) {
                                                try {
                                                    v58 = new Object[5];
                                                    v58[4] = Float.valueOf(var4_6);
                                                    v58[3] = var5_5;
                                                    v58[2] = var3_4;
                                                    v58[1] = var2_2;
                                                    v58[0] = var18_12;
                                                    var57_40.a(v58);
                                                }
                                                catch (IndexOutOfBoundsException v59) {
                                                    throw ZkmStringPool.a("r", (Object)v59, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            try {
                                                v60 = this;
                                            }
                                            catch (IndexOutOfBoundsException v61) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v61, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                catch (IndexOutOfBoundsException v62) {
                                                    throw ZkmStringPool.a("r", (Object)v62, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            {
                                                if (v60.y == null) break block207;
                                            }
                                            try {
                                                v63 = this.k;
                                            }
                                            catch (IndexOutOfBoundsException v64) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v64, (long)7376758083280449837L, (long)var6_3);
                                                }
                                                catch (IndexOutOfBoundsException v65) {
                                                    throw ZkmStringPool.a("r", (Object)v65, (long)7376758083280449837L, (long)var6_3);
                                                }
                                            }
                                            {
                                                if (v63) break block207;
                                            }
                                            v66 = new Object[5];
                                            v66[4] = Float.valueOf(var4_6);
                                            v66[3] = var5_5;
                                            v66[2] = var3_4;
                                            v66[1] = var2_2;
                                            v66[0] = var12_9;
                                            this.y.a(v66);
                                        }
                                        try {
                                            try {
                                                if (ZkmStringPool.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3) == false) break block208;
                                            }
                                            catch (IndexOutOfBoundsException v67) {
                                                throw ZkmStringPool.a("r", (Object)v67, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                        catch (IndexOutOfBoundsException v68) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v68, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            catch (IndexOutOfBoundsException v69) {
                                                throw ZkmStringPool.a("r", (Object)v69, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                        {
                                            var56_34 = ZkmStringPool.a("r", (Object)new Object[0], (long)7482106236686440117L, (long)var6_3).b instanceof LYr4ZbCryptoHelper != false ? ModuleHelper4.f : ModuleHelper4.e;
                                        }
                                        v70 = new Object[1];
                                        v70[0] = var34_20;
                                        var56_34.h(v70);
                                    }
                                    try {
                                        try {
                                            if (!Gui.x.aP.a().booleanValue()) break block209;
                                        }
                                        catch (IndexOutOfBoundsException v71) {
                                            throw ZkmStringPool.a("r", (Object)v71, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                    catch (IndexOutOfBoundsException v72) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v72, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v73) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v73, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            catch (IndexOutOfBoundsException v74) {
                                                throw ZkmStringPool.a("r", (Object)v74, (long)7376758083280449837L, (long)var6_3);
                                            }
                                        }
                                    }
                                    {
                                        if (this.x == null) break block209;
                                    }
                                    v75 = new Object[5];
                                    v75[4] = Float.valueOf(var4_6);
                                    v75[3] = var5_5;
                                    v75[2] = var3_4;
                                    v75[1] = var2_2;
                                    v75[0] = var22_14;
                                    this.x.a(v75);
                                }
                                try {
                                    try {
                                        if (!Gui.x.aE.a().booleanValue()) break block210;
                                    }
                                    catch (IndexOutOfBoundsException v76) {
                                        throw ZkmStringPool.a("r", (Object)v76, (long)7376758083280449837L, (long)var6_3);
                                    }
                                }
                                catch (IndexOutOfBoundsException v77) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v77, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    catch (IndexOutOfBoundsException v78) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v78, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v79) {
                                            throw ZkmStringPool.a("r", (Object)v79, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                }
                                {
                                    if (this.u == null) break block210;
                                }
                                try {
                                    if (!this.t.isEmpty()) break block210;
                                }
                                catch (IndexOutOfBoundsException v80) {
                                    throw ZkmStringPool.a("r", (Object)v80, (long)7376758083280449837L, (long)var6_3);
                                }
                                FloatState5.c(new Object[0]);
                                var56_35 = this.w;
                                var58_38 = var5_5;
                                var60_42 = this.u.startsWith("=");
                                try {
                                    v81 = var60_42;
                                }
                                catch (IndexOutOfBoundsException v82) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v82, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    catch (IndexOutOfBoundsException v83) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v83, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        catch (IndexOutOfBoundsException v84) {
                                            throw ZkmStringPool.a("r", (Object)v84, (long)7376758083280449837L, (long)var6_3);
                                        }
                                    }
                                }
                                {
                                    if (!v81) break block211;
                                    v85 = this.u.length();
                                }
                                try {
                                    if (v85 > 1) {
                                        this.u = this.u.substring(1);
                                    }
                                }
                                catch (IndexOutOfBoundsException v86) {
                                    throw ZkmStringPool.a("r", (Object)v86, (long)7376758083280449837L, (long)var6_3);
                                }
                            }
                            var61_43 = this.u.split("\n");
                            var62_44 = 0.0;
                            var64_45 = 0.0;
                            var66_46 = 0.6;
                            for (String var71_50 : var61_43) {
                                block213: {
                                    block212: {
                                        var72_51 = 0;
                                        try {
                                            try {
                                                v87 = var71_50.startsWith(";");
                                            }
                                            catch (IndexOutOfBoundsException v88) {
                                                throw ZkmStringPool.a("r", (Object)v88, (long)7376758083280449837L, (long)var6_3);
                                            }
                                            if (v87) {
                                            }
                                            ** GOTO lbl466
                                        }
                                        catch (IndexOutOfBoundsException v89) {
                                            throw ZkmStringPool.a("r", (Object)v89, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        var66_46 = 0.5;
                                        var72_51 = 1;
                                        try {
                                            break block212;
lbl466:
                                            // 1 sources

                                            v90 = var71_50.startsWith(" - ");
                                        }
                                        catch (IndexOutOfBoundsException v91) {
                                            throw ZkmStringPool.a("r", (Object)v91, (long)7376758083280449837L, (long)var6_3);
                                        }
                                        if (v90) {
                                            var66_46 = 0.5;
                                        }
                                    }
                                    v92 = new Object[1];
                                    v92[0] = var44_25;
                                    v93 = new Object[3];
                                    v93[2] = var52_29;
                                    v93[1] = true;
                                    v93[0] = GuiHelper4.a * var66_46;
                                    ClientAccessor23.a(v92).j(v93);
                                    v94 = new Object[1];
                                    v94[0] = var44_25;
                                    v95 = new Object[1];
                                    v95[0] = var10_8;
                                    var62_44 += ClientAccessor23.a(v94).h(v95) + 2.0 * GuiHelper4.a;
                                    v96 = new Object[1];
                                    v96[0] = var44_25;
                                    v97 = new Object[2];
                                    v97[1] = var71_50.substring(var72_51);
                                    v97[0] = var40_23;
                                    var73_52 = ClientAccessor23.a(v96).f(v97);
                                    try {
                                        v98 = new Object[1];
                                        v98[0] = var44_25;
                                        v99 = new Object[2];
                                        v99[1] = var42_24;
                                        v99[0] = var2_2;
                                        ClientAccessor23.a(v98).o(v99);
                                        if (!(var73_52 > var64_45)) break block213;
                                    }
                                    catch (IndexOutOfBoundsException v100) {
                                        throw ZkmStringPool.a("r", (Object)v100, (long)7376758083280449837L, (long)var6_3);
                                    }
                                    var64_45 = var73_52;
                                }
                                try {
                                    v101 = var60_42 != false ? 0.6 : 0.55;
                                }
                                catch (IndexOutOfBoundsException v102) {
                                    throw ZkmStringPool.a("r", (Object)v102, (long)7376758083280449837L, (long)var6_3);
                                }
                                var66_46 = v101;
                            }
                            try {
                                if (!(var56_35 + var64_45 + 4.0 * GuiHelper4.a > (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth())) break block214;
                            }
                            catch (IndexOutOfBoundsException v103) {
                                throw ZkmStringPool.a("r", (Object)v103, (long)7376758083280449837L, (long)var6_3);
                            }
                            var56_35 = this.v - var64_45 - 4.0 * GuiHelper4.a;
                        }
                        try {
                            if (!(var58_38 + (var62_44 + 2.0 * GuiHelper4.a) + 2.0 * GuiHelper4.a > (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight())) break block215;
                        }
                        catch (IndexOutOfBoundsException v104) {
                            throw ZkmStringPool.a("r", (Object)v104, (long)7376758083280449837L, (long)var6_3);
                        }
                        var58_38 = (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() - (var62_44 + 2.0 * GuiHelper4.a) - 2.0 * GuiHelper4.a;
                    }
                    v105 = new Object[6];
                    v105[5] = Gui.x.aG.a(new Object[0]);
                    v105[4] = var62_44 + 2.0 * GuiHelper4.a;
                    v105[3] = var64_45 + 4.0 * GuiHelper4.a;
                    v105[2] = var58_38 - 4.0 * GuiHelper4.a;
                    v105[1] = var38_22;
                    v105[0] = var56_35;
                    FloatState5.g(v105);
                    v106 = new Object[1];
                    v106[0] = var32_19;
                    FloatState5.d(v106);
                    var66_46 = GuiHelper4.a * 0.6;
                    var68_47 = var61_43;
                    var69_48 = var68_47.length;
                    for (var70_49 = 0; var70_49 < var69_48; var58_38 += ClientAccessor23.a(v107).h(v108) + 2.0 * GuiHelper4.a, ++var70_49) {
                        block216: {
                            var71_50 = var68_47[var70_49];
                            var72_51 = 0;
                            try {
                                try {
                                    v109 = var71_50.startsWith(";");
                                }
                                catch (IndexOutOfBoundsException v110) {
                                    throw ZkmStringPool.a("r", (Object)v110, (long)7376758083280449837L, (long)var6_3);
                                }
                                if (v109) {
                                }
                                ** GOTO lbl573
                            }
                            catch (IndexOutOfBoundsException v111) {
                                throw ZkmStringPool.a("r", (Object)v111, (long)7376758083280449837L, (long)var6_3);
                            }
                            var66_46 = GuiHelper4.a * 0.5;
                            var72_51 = 1;
                            try {
                                break block216;
lbl573:
                                // 1 sources

                                v112 = var71_50.startsWith(" - ");
                            }
                            catch (IndexOutOfBoundsException v113) {
                                throw ZkmStringPool.a("r", (Object)v113, (long)7376758083280449837L, (long)var6_3);
                            }
                            if (v112) {
                                var66_46 = GuiHelper4.a * 0.5;
                            }
                        }
                        v114 = new Object[1];
                        v114[0] = var44_25;
                        v115 = new Object[2];
                        v115[1] = var20_13;
                        v115[0] = var66_46;
                        ClientAccessor23.a(v114).k(v115);
                        v116 = new Object[1];
                        v116[0] = var44_25;
                        v117 = new Object[5];
                        v117[4] = var46_26;
                        v117[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)7321712292836413778L, (long)var6_3);
                        v117[2] = var58_38 - 2.0 * GuiHelper4.a;
                        v117[1] = var56_35 + 2.0 * GuiHelper4.a;
                        v117[0] = var71_50.substring(var72_51);
                        ClientAccessor23.a(v116).j(v117);
                        v107 = new Object[1];
                        v107[0] = var44_25;
                        v108 = new Object[1];
                        v108[0] = var10_8;
                        v118 = new Object[1];
                        v118[0] = var44_25;
                        v119 = new Object[2];
                        v119[1] = var42_24;
                        v119[0] = var2_2;
                        ClientAccessor23.a(v118).o(v119);
                        var66_46 = GuiHelper4.a * 0.55;
                    }
                    try {
                        break block210;
lbl621:
                        // 1 sources

                        v120 = ZkmStringPool.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3);
                    }
                    catch (IndexOutOfBoundsException v121) {
                        throw ZkmStringPool.a("r", (Object)v121, (long)7376758083280449837L, (long)var6_3);
                    }
                    try {
                        if (v120 == false) break block217;
                    }
                    catch (IndexOutOfBoundsException v122) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v122, (long)7376758083280449837L, (long)var6_3);
                        }
                        catch (IndexOutOfBoundsException v123) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v123, (long)7376758083280449837L, (long)var6_3);
                            }
                            catch (IndexOutOfBoundsException v124) {
                                throw ZkmStringPool.a("r", (Object)v124, (long)7376758083280449837L, (long)var6_3);
                            }
                        }
                    }
                    {
                        if (this.b != null) break block218;
                    }
                    this.b = new FloatState5(RgbaHsbaMode.RGBA);
                }
                v125 = new Object[1];
                v125[0] = var30_18;
                this.b.u(v125);
            }
            v126 = new Object[1];
            v126[0] = var24_15;
            this.f(v126);
            for (ClientComponent33 var57_41 : this.t) {
                try {
                    v127 = new Object[5];
                    v127[4] = Float.valueOf(var4_6);
                    v127[3] = var36_21;
                    v127[2] = var5_5;
                    v127[1] = var3_4;
                    v127[0] = var2_2;
                    var57_41.a(v127);
                }
                catch (IndexOutOfBoundsException v128) {
                    throw ZkmStringPool.a("r", (Object)v128, (long)7376758083280449837L, (long)var6_3);
                }
            }
            try {
                v129 = ZkmStringPool.a("r", (Object)new Object[0], (long)7316846411706012018L, (long)var6_3);
            }
            catch (IndexOutOfBoundsException v130) {
                try {
                    throw ZkmStringPool.a("r", (Object)v130, (long)7376758083280449837L, (long)var6_3);
                }
                catch (IndexOutOfBoundsException v131) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v131, (long)7376758083280449837L, (long)var6_3);
                    }
                    catch (IndexOutOfBoundsException v132) {
                        throw ZkmStringPool.a("r", (Object)v132, (long)7376758083280449837L, (long)var6_3);
                    }
                }
            }
            {
                if (v129 == false) break block210;
                var56_36 = ZkmStringPool.a("r", (Object)new Object[0], (long)7482106236686440117L, (long)var6_3).b instanceof LYr4ZbCryptoHelper != false ? ModuleHelper4.f : ModuleHelper4.e;
            }
            v133 = new Object[1];
            v133[0] = var34_20;
            var56_36.h(v133);
        }
        TtfGuiHelper.a(new Object[]{GuihudMode.WORLD});
        try {
            v134 = ZkmStringPool.a("r", (Object)new Object[0], (long)7208349732175288346L, (long)var6_3);
        }
        catch (IndexOutOfBoundsException v135) {
            throw ZkmStringPool.a("r", (Object)v135, (long)7376758083280449837L, (long)var6_3);
        }
        try {
            if (v134 != false) {
                TextComponent2.a = false;
            }
        }
        catch (IndexOutOfBoundsException v136) {
            throw ZkmStringPool.a("r", (Object)v136, (long)7376758083280449837L, (long)var6_3);
        }
        this.u = null;
        v137 = new Object[2];
        v137[1] = var26_16;
        v137[0] = this.o;
        ClientComponent112.d(v137);
        ClientComponent63.b = 1.0f;
        try {
            if (ZkmStringPool.a("r", (long)7225968943956137715L, (long)var6_3) != false) return;
            ZkmStringPool.a("r", (Object)new int[4], (long)7295698748043751074L, (long)var6_3);
            return;
        }
        catch (IndexOutOfBoundsException v138) {
            throw ZkmStringPool.a("r", (Object)v138, (long)7376758083280449837L, (long)var6_3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        SettingElement10 settingElement10;
        long l;
        block47: {
            boolean bl2;
            CallSite callSite;
            GuiHelper4 guiHelper4;
            block44: {
                block45: {
                    boolean bl3;
                    SettingElement8 settingElement8;
                    block46: {
                        l = (Long)objectArray[0];
                        guiHelper4 = (GuiHelper4)objectArray[1];
                        long l2 = (l = B ^ l) ^ 0x3DB2F23003B4L;
                        callSite = ZkmStringPool.a("r", (long)-7877062364817691372L, (long)l);
                        try {
                            bl2 = guiHelper4 instanceof SettingElement8;
                            if (callSite == null) break block44;
                            if (!bl2) break block45;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                        }
                        settingElement8 = (SettingElement8)guiHelper4;
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            if (!settingElement8.o(objectArray2)) {
                                return true;
                            }
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                        }
                        try {
                            if (this.x == null) return false;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-7984084077473511872L, (long)l);
                                }
                                catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException3, (long)-7984084077473511872L, (long)l);
                                }
                            }
                        }
                        {
                            if (Gui.x.aP.a().booleanValue()) break block46;
                            return false;
                        }
                    }
                    try {
                        if (this.x.i.isEmpty()) {
                            return false;
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                    }
                    Module module = settingElement8.i;
                    try {
                        bl3 = ((String)((Object)ZkmStringPool.a("\u00fd", (Object)module, (long)-7990119965413129347L, (long)l))).toLowerCase(Locale.ROOT).contains(this.x.i.toLowerCase(Locale.ROOT));
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException4, (long)-7984084077473511872L, (long)l);
                        }
                    }
                    {
                        if (bl3) return false;
                    }
                    try {
                        if (module.c.toLowerCase(Locale.ROOT).contains(this.x.i.toLowerCase(Locale.ROOT))) return false;
                        return true;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                    }
                }
                bl2 = guiHelper4 instanceof SettingElement10;
            }
            try {
                if (callSite == null) return bl2;
                if (!bl2) return false;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
            }
            settingElement10 = (SettingElement10)guiHelper4;
            try {
                if (this.x == null) return false;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                try {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException5) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException5, (long)-7984084077473511872L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException6) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException6, (long)-7984084077473511872L, (long)l);
                    }
                }
            }
            {
                if (Gui.x.aP.a().booleanValue()) break block47;
                return false;
            }
        }
        try {
            try {
                if (this.x.i.isEmpty()) {
                    return false;
                }
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
        }
        try {
            try {
                if (settingElement10.i.getTitle().toLowerCase(Locale.ROOT).contains(this.x.i.toLowerCase(Locale.ROOT))) return false;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
            }
            bl = settingElement10.i.getName().toLowerCase(Locale.ROOT).contains(this.x.i.toLowerCase(Locale.ROOT));
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
        }
        try {
            if (bl) return false;
            return true;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7984084077473511872L, (long)l);
        }
    }

    private boolean b(Object[] objectArray) {
        HudGraphMode hudGraphMode = (HudGraphMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        long l2 = (l = B ^ l) ^ 0x499144B584B9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = hudGraphMode;
        return (boolean)ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)9184747042915412335L, (long)l);
    }

    public void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = B ^ l;
        try {
            if (ClickGuiScreen.l.gui.screen() == this) {
                this.init();
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-2438537781491824294L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void init() {
        block221: {
            block220: {
                block219: {
                    block218: {
                        block217: {
                            block216: {
                                block215: {
                                    block214: {
                                        block212: {
                                            block213: {
                                                block222: {
                                                    block207: {
                                                        block204: {
                                                            block206: {
                                                                block205: {
                                                                    v0 = var1_1 = ClickGuiScreen.B ^ 93545729934938L;
                                                                    var3_2 = v0 ^ 92871355573748L;
                                                                    var5_3 = v0 ^ 8130907069184L;
                                                                    var7_4 = v0 ^ 56650056443856L;
                                                                    var9_5 = v0 ^ 1255921597640L;
                                                                    var11_6 = v0 ^ 48807792423658L;
                                                                    var13_7 = v0 ^ 20461914995738L;
                                                                    var15_8 = v0 ^ 90790303355680L;
                                                                    var17_9 = v0 ^ 30204623488278L;
                                                                    var19_10 = v0 ^ 46949237134165L;
                                                                    var21_11 = v0 ^ 51318361272868L;
                                                                    var23_12 = v0 ^ 1702755737981L;
                                                                    var25_13 = v0 ^ 2782057301221L;
                                                                    var43_14 = GuiHelper4.a;
                                                                    v1 = new Object[1];
                                                                    v1[0] = var15_8;
                                                                    GuiHelper4.a = (double)ZkmStringPool.a("r", (Object)v1, (long)6034720439872488457L, (long)var1_1);
                                                                    v2 = new Object[1];
                                                                    v2[0] = var15_8;
                                                                    ClientComponent12.a = (double)ZkmStringPool.a("r", (Object)v2, (long)6034720439872488457L, (long)var1_1);
                                                                    var42_15 = ZkmStringPool.a("r", (long)5857508288207433457L, (long)var1_1);
                                                                    try {
                                                                        if (var43_14 == -1.0) break block204;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v3) {
                                                                        throw ZkmStringPool.a("r", (Object)v3, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    var45_16 = GuiHelper4.a / var43_14;
                                                                    for (CallSite var50_23 : ZkmStringPool.a("r", (long)5842697391652972566L, (long)var1_1)) {
                                                                        try {
                                                                            try {
                                                                                if (var50_23 == HudGraphMode.Hud) continue;
                                                                            }
                                                                            catch (IndexOutOfBoundsException v4) {
                                                                                throw ZkmStringPool.a("r", (Object)v4, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                        }
                                                                        catch (IndexOutOfBoundsException v5) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v5, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v6) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v6, (long)5969473575263208869L, (long)var1_1);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v7) {
                                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)5969473575263208869L, (long)var1_1);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (var50_23 == HudGraphMode.Graph) continue;
                                                                        }
                                                                        try {
                                                                            cfr_temp_0 = var50_23.x - 0.0;
                                                                            v8 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v9) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v9, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v10) {
                                                                                try {
                                                                                    throw ZkmStringPool.a("r", (Object)v10, (long)5969473575263208869L, (long)var1_1);
                                                                                }
                                                                                catch (IndexOutOfBoundsException v11) {
                                                                                    throw ZkmStringPool.a("r", (Object)v11, (long)5969473575263208869L, (long)var1_1);
                                                                                }
                                                                            }
                                                                        }
                                                                        {
                                                                            if (v8 < 0) continue;
                                                                            cfr_temp_1 = var50_23.y - 0.0;
                                                                            v12 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                        }
                                                                        try {
                                                                            if (v12 < 0) continue;
                                                                            var50_23.x *= var45_16;
                                                                            v13 = var50_23;
                                                                        }
                                                                        catch (IndexOutOfBoundsException v14) {
                                                                            throw ZkmStringPool.a("r", (Object)v14, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                        v13.y *= var45_16;
                                                                    }
                                                                    try {
                                                                        cfr_temp_2 = ClientData16.a.a - 0.0;
                                                                        v15 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v16) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v16, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v17) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v17, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v18) {
                                                                                throw ZkmStringPool.a("r", (Object)v18, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v15 < 0) break block205;
                                                                        cfr_temp_3 = ClientData16.a.b - 0.0;
                                                                        v19 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                    }
                                                                    try {
                                                                        if (v19 < 0) break block205;
                                                                        ClientData16.a.a *= var45_16;
                                                                        v20 = ClientData16.a;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v21) {
                                                                        throw ZkmStringPool.a("r", (Object)v21, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    v20.b *= var45_16;
                                                                }
                                                                for (DoubleState3 var48_20 : ClientData16.b.values()) {
                                                                    try {
                                                                        try {
                                                                            cfr_temp_4 = var48_20.a - 0.0;
                                                                            v22 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v23) {
                                                                            throw ZkmStringPool.a("r", (Object)v23, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                    }
                                                                    catch (IndexOutOfBoundsException v24) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v24, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v25) {
                                                                            try {
                                                                                throw ZkmStringPool.a("r", (Object)v25, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                            catch (IndexOutOfBoundsException v26) {
                                                                                throw ZkmStringPool.a("r", (Object)v26, (long)5969473575263208869L, (long)var1_1);
                                                                            }
                                                                        }
                                                                    }
                                                                    {
                                                                        if (v22 < 0) continue;
                                                                        cfr_temp_5 = var48_20.b - 0.0;
                                                                        v27 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                                                                    }
                                                                    try {
                                                                        if (v27 < 0) continue;
                                                                        var48_20.a *= var45_16;
                                                                        v28 = var48_20;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v29) {
                                                                        throw ZkmStringPool.a("r", (Object)v29, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    v28.b *= var45_16;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!(DoubleState4.a >= 0.0)) break block206;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v30) {
                                                                        throw ZkmStringPool.a("r", (Object)v30, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v31) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v31, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v32) {
                                                                        try {
                                                                            throw ZkmStringPool.a("r", (Object)v32, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                        catch (IndexOutOfBoundsException v33) {
                                                                            throw ZkmStringPool.a("r", (Object)v33, (long)5969473575263208869L, (long)var1_1);
                                                                        }
                                                                    }
                                                                }
                                                                {
                                                                    if (!(DoubleState4.b >= 0.0)) break block206;
                                                                }
                                                                DoubleState4.a *= var45_16;
                                                                DoubleState4.b *= var45_16;
                                                            }
                                                            try {
                                                                if (!DoubleState4.d) {
                                                                    DoubleState4.e *= var45_16;
                                                                    DoubleState4.f *= var45_16;
                                                                }
                                                            }
                                                            catch (IndexOutOfBoundsException v34) {
                                                                throw ZkmStringPool.a("r", (Object)v34, (long)5969473575263208869L, (long)var1_1);
                                                            }
                                                        }
                                                        this.g = false;
                                                        this.h = true;
                                                        this.c = 0.0f;
                                                        this.q.clear();
                                                        this.r.clear();
                                                        v35 = new Object[1];
                                                        v35[0] = var5_3;
                                                        this.e(v35);
                                                        try {
                                                            if (this.a != AltManagerMode.Normal) break block207;
                                                        }
                                                        catch (IndexOutOfBoundsException v36) {
                                                            throw ZkmStringPool.a("r", (Object)v36, (long)5969473575263208869L, (long)var1_1);
                                                        }
                                                        var45_16 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                        var47_18 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                        var49_22 = ZkmStringPool.a("r", (long)5842697391652972566L, (long)var1_1);
                                                        var50_24 = ((CallSite)var49_22).length;
                                                        break block222;
                                                    }
                                                    try {
                                                        v37 = this;
                                                    }
                                                    catch (IndexOutOfBoundsException v38) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v38, (long)5969473575263208869L, (long)var1_1);
                                                        }
                                                        catch (IndexOutOfBoundsException v39) {
                                                            throw ZkmStringPool.a("r", (Object)v39, (long)5969473575263208869L, (long)var1_1);
                                                        }
                                                    }
                                                }
                                                for (var51_27 = 0; var51_27 < var50_24; ++var51_27) {
                                                    block210: {
                                                        block209: {
                                                            block208: {
                                                                var52_30 = var49_22[var51_27];
                                                                try {
                                                                    try {
                                                                        if (var52_30 == HudGraphMode.Hud) continue;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v40) {
                                                                        throw ZkmStringPool.a("r", (Object)v40, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v41) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v41, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v42) {
                                                                        throw ZkmStringPool.a("r", (Object)v42, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                {
                                                                    if (var52_30 == HudGraphMode.Graph) continue;
                                                                }
                                                                try {
                                                                    v43 = new Object[2];
                                                                    v43[1] = var9_5;
                                                                    v43[0] = var52_30;
                                                                    if (!this.b(v43)) {
                                                                        continue;
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v44) {
                                                                    throw ZkmStringPool.a("r", (Object)v44, (long)5969473575263208869L, (long)var1_1);
                                                                }
                                                                var53_32 = var45_16;
                                                                var55_35 = var47_18;
                                                                if (Gui.x.aV.a() == AbsoluteRelativeMode.Relative) {
                                                                    var55_35 = ((double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() * (1.0 - Gui.x.aX.a(new Object[0])) - (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5845242053474568188L, (long)var1_1) * GuiHelper4.a) * 0.5;
                                                                }
                                                                try {
                                                                    cfr_temp_6 = var52_30.x - 0.0;
                                                                    v45 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                                                                }
                                                                catch (IndexOutOfBoundsException v46) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v46, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v47) {
                                                                        throw ZkmStringPool.a("r", (Object)v47, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                {
                                                                    if (v45 < 0) break block208;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!(var52_30.y >= 0.0)) break block208;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v48) {
                                                                        throw ZkmStringPool.a("r", (Object)v48, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    cfr_temp_7 = var52_30.x + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth();
                                                                    v49 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                                }
                                                                catch (IndexOutOfBoundsException v50) {
                                                                    throw ZkmStringPool.a("r", (Object)v50, (long)5969473575263208869L, (long)var1_1);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (v49 >= 0) break block208;
                                                                    }
                                                                    catch (IndexOutOfBoundsException v51) {
                                                                        throw ZkmStringPool.a("r", (Object)v51, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                catch (IndexOutOfBoundsException v52) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v52, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v53) {
                                                                        throw ZkmStringPool.a("r", (Object)v53, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                                {
                                                                    cfr_temp_8 = var52_30.y + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight();
                                                                    ** if ((cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1)) >= 0) goto lbl242
                                                                }
lbl-1000:
                                                                // 1 sources

                                                                {
                                                                    var53_32 = var52_30.x;
                                                                    var55_35 = var52_30.y;
                                                                }
                                                            }
                                                            try {
                                                                v54 = this.q;
                                                                v55 = v56;
                                                                v57 = v56;
                                                                v58 = var52_30;
                                                                v59 = null;
                                                                v60 = var45_16;
                                                                v61 = var47_18;
                                                                v62 = var53_32;
                                                                v63 = var55_35;
                                                                v64 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                                                                if (!Gui.x.aL.a().booleanValue()) break block209;
                                                                v65 = var52_30.scrollOffset;
                                                                break block210;
                                                            }
                                                            catch (IndexOutOfBoundsException v66) {
                                                                throw ZkmStringPool.a("r", (Object)v66, (long)5969473575263208869L, (long)var1_1);
                                                            }
                                                        }
                                                        v65 = 0.0;
                                                    }
                                                    v55((HudGraphMode)v58, v59, v60, v61, v62, v63, v64, var13_7, v65);
                                                    v54.add(v57);
                                                    var45_16 += (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * (1.0 + ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1)) * GuiHelper4.a;
                                                }
                                                var49_22 = new ArrayList<E>();
                                                for (Addon var51_28 : BozeInstance.INSTANCE.getAddons()) {
                                                    block211: {
                                                        var52_30 = var51_28.getCategory();
                                                        try {
                                                            try {
                                                                v67 = var52_30;
                                                            }
                                                            catch (IndexOutOfBoundsException v68) {
                                                                throw ZkmStringPool.a("r", (Object)v68, (long)5969473575263208869L, (long)var1_1);
                                                            }
                                                        }
                                                        catch (IndexOutOfBoundsException v69) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v69, (long)5969473575263208869L, (long)var1_1);
                                                            }
                                                            catch (IndexOutOfBoundsException v70) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v70, (long)5969473575263208869L, (long)var1_1);
                                                                }
                                                                catch (IndexOutOfBoundsException v71) {
                                                                    try {
                                                                        throw ZkmStringPool.a("r", (Object)v71, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                    catch (IndexOutOfBoundsException v72) {
                                                                        throw ZkmStringPool.a("r", (Object)v72, (long)5969473575263208869L, (long)var1_1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v67 == null) ** GOTO lbl342
                                                            if (var51_28.modules.isEmpty()) ** GOTO lbl342
                                                        }
                                                        var53_34 = ClientData16.a(new Object[]{var51_28.id});
                                                        var54_45 = var45_16;
                                                        var56_46 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                        try {
                                                            cfr_temp_9 = var53_34.a - 0.0;
                                                            v73 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 > 0.0 ? 1 : -1);
                                                        }
                                                        catch (IndexOutOfBoundsException v74) {
                                                            try {
                                                                throw ZkmStringPool.a("r", (Object)v74, (long)5969473575263208869L, (long)var1_1);
                                                            }
                                                            catch (IndexOutOfBoundsException v75) {
                                                                try {
                                                                    throw ZkmStringPool.a("r", (Object)v75, (long)5969473575263208869L, (long)var1_1);
                                                                }
                                                                catch (IndexOutOfBoundsException v76) {
                                                                    throw ZkmStringPool.a("r", (Object)v76, (long)5969473575263208869L, (long)var1_1);
                                                                }
                                                            }
                                                        }
                                                        {
                                                            if (v73 < 0) break block211;
                                                            cfr_temp_10 = var53_34.b - 0.0;
                                                            ** if ((cfr_temp_10 == 0.0 ? 0 : (cfr_temp_10 > 0.0 ? 1 : -1)) < 0) goto lbl310
                                                        }
lbl-1000:
                                                        // 1 sources

                                                        {
                                                            var54_45 = var53_34.a;
                                                            var56_46 = var53_34.b;
                                                        }
                                                    }
                                                    try {
                                                        v77 = this.q;
                                                        v78 = v79;
                                                        v80 = v79;
                                                        v81 = var52_30;
                                                        v82 = var51_28.modules;
                                                        v83 = var53_34;
                                                        v84 = null;
                                                        v85 = var45_16;
                                                        v86 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                        v87 = var54_45;
                                                        v88 = var56_46;
                                                        v89 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                                                        v90 = Gui.x.aL.a() != false ? var53_34.d : 0.0;
                                                    }
                                                    catch (IndexOutOfBoundsException v91) {
                                                        throw ZkmStringPool.a("r", (Object)v91, (long)5969473575263208869L, (long)var1_1);
                                                    }
                                                    var27_36 = v90;
                                                    var29_37 = v89;
                                                    var31_38 = v88;
                                                    var33_39 = v87;
                                                    var35_40 = v86;
                                                    var37_41 = v85;
                                                    var39_42 = v84;
                                                    var40_43 = v83;
                                                    var41_44 = v82;
                                                    v78((String)v81, var3_2, (List)var41_44, var40_43, var39_42, var37_41, var35_40, var33_39, var31_38, var29_37, var27_36);
                                                    v77.add(v80);
                                                    var45_16 += (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * (1.0 + ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1)) * GuiHelper4.a;
                                                    try {
                                                        continue;
lbl342:
                                                        // 2 sources

                                                        v92 = var52_30;
                                                    }
                                                    catch (IndexOutOfBoundsException v93) {
                                                        throw ZkmStringPool.a("r", (Object)v93, (long)5969473575263208869L, (long)var1_1);
                                                    }
                                                    try {
                                                        if (v92 != null) continue;
                                                        var49_22.addAll(var51_28.modules);
                                                    }
                                                    catch (IndexOutOfBoundsException v94) {
                                                        throw ZkmStringPool.a("r", (Object)v94, (long)5969473575263208869L, (long)var1_1);
                                                    }
                                                }
                                                try {
                                                    if (var49_22.isEmpty()) break block212;
                                                }
                                                catch (IndexOutOfBoundsException v95) {
                                                    throw ZkmStringPool.a("r", (Object)v95, (long)5969473575263208869L, (long)var1_1);
                                                }
                                                var50_25 = ClientData16.a;
                                                var51_29 = var45_16;
                                                var53_33 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                try {
                                                    cfr_temp_11 = var50_25.a - 0.0;
                                                    v96 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 > 0.0 ? 1 : -1);
                                                }
                                                catch (IndexOutOfBoundsException v97) {
                                                    try {
                                                        throw ZkmStringPool.a("r", (Object)v97, (long)5969473575263208869L, (long)var1_1);
                                                    }
                                                    catch (IndexOutOfBoundsException v98) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v98, (long)5969473575263208869L, (long)var1_1);
                                                        }
                                                        catch (IndexOutOfBoundsException v99) {
                                                            throw ZkmStringPool.a("r", (Object)v99, (long)5969473575263208869L, (long)var1_1);
                                                        }
                                                    }
                                                }
                                                {
                                                    if (v96 < 0) break block213;
                                                    cfr_temp_12 = var50_25.b - 0.0;
                                                    ** if ((cfr_temp_12 == 0.0 ? 0 : (cfr_temp_12 > 0.0 ? 1 : -1)) < 0) goto lbl378
                                                }
lbl-1000:
                                                // 1 sources

                                                {
                                                    var51_29 = var50_25.a;
                                                    var53_33 = var50_25.b;
                                                }
                                            }
                                            try {
                                                v100 = this.q;
                                                v101 = v102;
                                                v103 = v102;
                                                v104 = "Addons";
                                                v105 = var49_22;
                                                v106 = var50_25;
                                                v107 = null;
                                                v108 = var45_16;
                                                v109 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1) * GuiHelper4.a;
                                                v110 = var51_29;
                                                v111 = var53_33;
                                                v112 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                                                v113 = Gui.x.aL.a() != false ? var50_25.d : 0.0;
                                            }
                                            catch (IndexOutOfBoundsException v114) {
                                                throw ZkmStringPool.a("r", (Object)v114, (long)5969473575263208869L, (long)var1_1);
                                            }
                                            var27_36 = v113;
                                            var29_37 = v112;
                                            var31_38 = v111;
                                            var33_39 = v110;
                                            var35_40 = v109;
                                            var37_41 = v108;
                                            var39_42 = v107;
                                            var40_43 = v106;
                                            var41_44 = v105;
                                            v101(v104, var3_2, (List)var41_44, var40_43, var39_42, var37_41, var35_40, var33_39, var31_38, var29_37, var27_36);
                                            v100.add(v103);
                                            var45_16 += (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * (1.0 + ZkmStringPool.a("r", (Object)new Object[0], (long)5993438624791355774L, (long)var1_1)) * GuiHelper4.a;
                                        }
                                        var50_26 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) / 4.0 * GuiHelper4.a;
                                        var52_31 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) / 4.0 * GuiHelper4.a;
                                        var54_45 = var50_26;
                                        var56_46 = var52_31;
                                        try {
                                            cfr_temp_13 = HudGraphMode.Hud.x - 0.0;
                                            v115 = cfr_temp_13 == 0.0 ? 0 : (cfr_temp_13 > 0.0 ? 1 : -1);
                                        }
                                        catch (IndexOutOfBoundsException v116) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v116, (long)5969473575263208869L, (long)var1_1);
                                            }
                                            catch (IndexOutOfBoundsException v117) {
                                                throw ZkmStringPool.a("r", (Object)v117, (long)5969473575263208869L, (long)var1_1);
                                            }
                                        }
                                        {
                                            if (v115 < 0) break block214;
                                        }
                                        try {
                                            try {
                                                if (!(HudGraphMode.Hud.y >= 0.0)) break block214;
                                            }
                                            catch (IndexOutOfBoundsException v118) {
                                                throw ZkmStringPool.a("r", (Object)v118, (long)5969473575263208869L, (long)var1_1);
                                            }
                                            cfr_temp_14 = HudGraphMode.Hud.x + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth();
                                            v119 = cfr_temp_14 == 0.0 ? 0 : (cfr_temp_14 < 0.0 ? -1 : 1);
                                        }
                                        catch (IndexOutOfBoundsException v120) {
                                            throw ZkmStringPool.a("r", (Object)v120, (long)5969473575263208869L, (long)var1_1);
                                        }
                                        try {
                                            try {
                                                if (v119 >= 0) break block214;
                                            }
                                            catch (IndexOutOfBoundsException v121) {
                                                throw ZkmStringPool.a("r", (Object)v121, (long)5969473575263208869L, (long)var1_1);
                                            }
                                        }
                                        catch (IndexOutOfBoundsException v122) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)v122, (long)5969473575263208869L, (long)var1_1);
                                            }
                                            catch (IndexOutOfBoundsException v123) {
                                                throw ZkmStringPool.a("r", (Object)v123, (long)5969473575263208869L, (long)var1_1);
                                            }
                                        }
                                        {
                                            cfr_temp_15 = HudGraphMode.Hud.y + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight();
                                            ** if ((cfr_temp_15 == 0.0 ? 0 : (cfr_temp_15 < 0.0 ? -1 : 1)) >= 0) goto lbl449
                                        }
lbl-1000:
                                        // 1 sources

                                        {
                                            var54_45 = HudGraphMode.Hud.x;
                                            var56_46 = HudGraphMode.Hud.y;
                                        }
                                    }
                                    try {
                                        v124 = this.r;
                                        v125 = v126;
                                        v127 = v126;
                                        v128 = HudGraphMode.Hud;
                                        v129 = null;
                                        v130 = var50_26;
                                        v131 = var52_31;
                                        v132 = var54_45;
                                        v133 = var56_46;
                                        v134 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                                        if (!Gui.x.aL.a().booleanValue()) break block215;
                                        v135 = HudGraphMode.Hud.scrollOffset;
                                        break block216;
                                    }
                                    catch (IndexOutOfBoundsException v136) {
                                        throw ZkmStringPool.a("r", (Object)v136, (long)5969473575263208869L, (long)var1_1);
                                    }
                                }
                                v135 = 0.0;
                            }
                            v125(v128, v129, v130, v131, v132, v133, v134, var13_7, v135);
                            v124.add(v127);
                            var58_47 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) / 4.0 * GuiHelper4.a * 2.0 + (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                            var60_48 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) / 4.0 * GuiHelper4.a;
                            var62_49 = var58_47;
                            var64_50 = var60_48;
                            try {
                                cfr_temp_16 = HudGraphMode.Graph.x - 0.0;
                                v137 = cfr_temp_16 == 0.0 ? 0 : (cfr_temp_16 > 0.0 ? 1 : -1);
                            }
                            catch (IndexOutOfBoundsException v138) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v138, (long)5969473575263208869L, (long)var1_1);
                                }
                                catch (IndexOutOfBoundsException v139) {
                                    throw ZkmStringPool.a("r", (Object)v139, (long)5969473575263208869L, (long)var1_1);
                                }
                            }
                            {
                                if (v137 < 0) break block217;
                            }
                            try {
                                try {
                                    if (!(HudGraphMode.Graph.y >= 0.0)) break block217;
                                }
                                catch (IndexOutOfBoundsException v140) {
                                    throw ZkmStringPool.a("r", (Object)v140, (long)5969473575263208869L, (long)var1_1);
                                }
                                cfr_temp_17 = HudGraphMode.Graph.x + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth();
                                v141 = cfr_temp_17 == 0.0 ? 0 : (cfr_temp_17 < 0.0 ? -1 : 1);
                            }
                            catch (IndexOutOfBoundsException v142) {
                                throw ZkmStringPool.a("r", (Object)v142, (long)5969473575263208869L, (long)var1_1);
                            }
                            try {
                                try {
                                    if (v141 >= 0) break block217;
                                }
                                catch (IndexOutOfBoundsException v143) {
                                    throw ZkmStringPool.a("r", (Object)v143, (long)5969473575263208869L, (long)var1_1);
                                }
                            }
                            catch (IndexOutOfBoundsException v144) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v144, (long)5969473575263208869L, (long)var1_1);
                                }
                                catch (IndexOutOfBoundsException v145) {
                                    throw ZkmStringPool.a("r", (Object)v145, (long)5969473575263208869L, (long)var1_1);
                                }
                            }
                            {
                                cfr_temp_18 = HudGraphMode.Graph.y + GuiHelper4.a - (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight();
                                ** if ((cfr_temp_18 == 0.0 ? 0 : (cfr_temp_18 < 0.0 ? -1 : 1)) >= 0) goto lbl513
                            }
lbl-1000:
                            // 1 sources

                            {
                                var62_49 = HudGraphMode.Graph.x;
                                var64_50 = HudGraphMode.Graph.y;
                            }
                        }
                        try {
                            v146 = this.r;
                            v147 = v148;
                            v149 = v148;
                            v150 = HudGraphMode.Graph;
                            v151 = null;
                            v152 = var58_47;
                            v153 = var60_48;
                            v154 = var62_49;
                            v155 = var64_50;
                            v156 = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5811976137421829238L, (long)var1_1) * GuiHelper4.a;
                            if (!Gui.x.aL.a().booleanValue()) break block218;
                            v157 = HudGraphMode.Graph.scrollOffset;
                            break block219;
                        }
                        catch (IndexOutOfBoundsException v158) {
                            throw ZkmStringPool.a("r", (Object)v158, (long)5969473575263208869L, (long)var1_1);
                        }
                    }
                    v157 = 0.0;
                }
                v147(v150, v151, v152, v153, v154, v155, v156, var13_7, v157);
                v146.add(v149);
                for (Module var67_53 : ZkmStringPool.a("r", (Object)new Object[0], (long)5829415135367021952L, (long)var1_1).a) {
                    try {
                        try {
                            v159 = var67_53 instanceof Scale;
                        }
                        catch (IndexOutOfBoundsException v160) {
                            throw ZkmStringPool.a("r", (Object)v160, (long)5969473575263208869L, (long)var1_1);
                        }
                    }
                    catch (IndexOutOfBoundsException v161) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v161, (long)5969473575263208869L, (long)var1_1);
                        }
                        catch (IndexOutOfBoundsException v162) {
                            throw ZkmStringPool.a("r", (Object)v162, (long)5969473575263208869L, (long)var1_1);
                        }
                    }
                    {
                        if (!v159) continue;
                    }
                    this.s.add((Scale)var67_53);
                }
                var66_52 = (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() * 0.2 * GuiHelper4.a;
                var68_54 = 20.0 * GuiHelper4.a;
                try {
                    try {
                        if (DoubleState4.d) ** GOTO lbl571
                    }
                    catch (IndexOutOfBoundsException v163) {
                        throw ZkmStringPool.a("r", (Object)v163, (long)5969473575263208869L, (long)var1_1);
                    }
                }
                catch (IndexOutOfBoundsException v164) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v164, (long)5969473575263208869L, (long)var1_1);
                    }
                    catch (IndexOutOfBoundsException v165) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v165, (long)5969473575263208869L, (long)var1_1);
                        }
                        catch (IndexOutOfBoundsException v166) {
                            throw ZkmStringPool.a("r", (Object)v166, (long)5969473575263208869L, (long)var1_1);
                        }
                    }
                }
                {
                    if (DoubleState4.e < 0.0) ** GOTO lbl571
                }
                try {
                    if (!(DoubleState4.f < 0.0)) ** GOTO lbl578
lbl571:
                    // 3 sources

                    this.x = new SettingElement9("Search", null, (double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() * 0.5 - var66_52 * 0.5, (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() - var68_54 * 0.5 - GuiHelper4.a * 24.0, var66_52, var68_54);
                }
                catch (IndexOutOfBoundsException v167) {
                    throw ZkmStringPool.a("r", (Object)v167, (long)5969473575263208869L, (long)var1_1);
                }
                try {
                    break block220;
lbl578:
                    // 1 sources

                    this.x = new SettingElement9("Search", null, DoubleState4.e, DoubleState4.f, var66_52, var68_54);
                }
                catch (IndexOutOfBoundsException v168) {
                    throw ZkmStringPool.a("r", (Object)v168, (long)5969473575263208869L, (long)var1_1);
                }
            }
            v169 = new Object[1];
            v169[0] = var19_10;
            v170 = new Object[3];
            v170[2] = var23_12;
            v170[1] = true;
            v170[0] = GuiHelper4.a * 0.5;
            ClientAccessor23.a(v169).j(v170);
            v171 = new Object[1];
            v171[0] = var19_10;
            v172 = new Object[2];
            v172[1] = "Mode";
            v172[0] = var11_6;
            var70_55 = ClientAccessor23.a(v171).f(v172);
            v173 = new Object[1];
            v173[0] = var19_10;
            v174 = new Object[2];
            v174[1] = "Anarchy";
            v174[0] = var11_6;
            v175 = new Object[1];
            v175[0] = var19_10;
            v176 = new Object[2];
            v176[1] = "Ghost";
            v176[0] = var11_6;
            v177 = new Object[1];
            v177[0] = var19_10;
            v178 = new Object[2];
            v178[1] = "Both";
            v178[0] = var11_6;
            var72_56 = Math.max(ClientAccessor23.a(v173).f(v174), Math.max(ClientAccessor23.a(v175).f(v176), ClientAccessor23.a(v177).f(v178)));
            v179 = new Object[1];
            v179[0] = var19_10;
            v180 = new Object[2];
            v180[1] = "<";
            v180[0] = var11_6;
            v181 = new Object[1];
            v181[0] = var19_10;
            v182 = new Object[2];
            v182[1] = ">";
            v182[0] = var11_6;
            var74_57 = ClientAccessor23.a(v179).f(v180) + ClientAccessor23.a(v181).f(v182);
            var76_58 = 6.0 * GuiHelper4.a + var70_55 + 12.0 * GuiHelper4.a + var74_57 + var72_56 + 12.0 * GuiHelper4.a;
            v183 = new Object[1];
            v183[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)5769686456323180022L, (long)var1_1);
            var78_59 = GuiHelper4.a(v183);
            {
                this.y = new SettingElement7((double)ClickGuiScreen.l.getWindow().getGuiScaledWidth() - 6.0 * GuiHelper4.a - var76_58, (double)ClickGuiScreen.l.getWindow().getGuiScaledHeight() - 6.0 * GuiHelper4.a - var78_59, var76_58, var21_11, var78_59);
                v184 = new Object[1];
                v184[0] = var19_10;
                v185 = new Object[1];
                v185[0] = var17_9;
                ClientAccessor23.a(v184).n(v185);
                return;
            }
            if (v37.a != AltManagerMode.AltManager) return;
            try {
                try {
                    if (!this.k) break block221;
                }
                catch (IndexOutOfBoundsException v186) {
                    throw ZkmStringPool.a("r", (Object)v186, (long)5969473575263208869L, (long)var1_1);
                }
                this.k = false;
            }
            catch (IndexOutOfBoundsException v187) {
                throw ZkmStringPool.a("r", (Object)v187, (long)5969473575263208869L, (long)var1_1);
            }
        }
        v188 = new Object[2];
        v188[1] = var25_13;
        v188[0] = new AddAccountPopup(var7_4, Accounts.x.y);
        this.a(v188);
    }

    public boolean isPauseScreen() {
        return false;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean mouseClicked(MouseButtonEvent var1_1, boolean var2_2) {
        block64: {
            block61: {
                block65: {
                    v0 = var3_3 = ClickGuiScreen.B ^ 17103068545965L;
                    var5_4 = v0 ^ 49681140192808L;
                    var7_5 = v0 ^ 81344616453208L;
                    var9_6 = v0 ^ 27136306750499L;
                    var11_7 = v0 ^ 20791453951470L;
                    var13_8 = v0 ^ 81344616453208L;
                    var15_9 = v0 ^ 81344616453208L;
                    var17_10 = v0 ^ 76495456621490L;
                    var20_11 = var1_1.x();
                    var22_12 = var1_1.y();
                    var19_13 = ZkmStringPool.a("r", (long)-3117240419338867962L, (long)var3_3);
                    var24_14 = var1_1.button();
                    try {
                        if (!this.t.isEmpty()) {
                        }
                    }
                    catch (IndexOutOfBoundsException v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)-2945197971895582638L, (long)var3_3);
                    }
                    try {
                        if (!this.k) break block61;
                    }
                    catch (IndexOutOfBoundsException v2) {
                        throw ZkmStringPool.a("r", (Object)v2, (long)-2945197971895582638L, (long)var3_3);
                    }
                    var25_16 = this.s.iterator();
                    break block65;
                    var25_15 = this.t.size() - 1;
                    while (true) {
                        if (var25_15 < 0) {
                            v3 = new Object[1];
                            v3[0] = var9_6;
                            this.c(v3);
                            return true;
                        }
                        var26_18 = (ClientComponent33)this.t.get(var25_15);
                        v4 = new Object[4];
                        v4[3] = var24_14;
                        v4[2] = var22_12;
                        v4[1] = var11_7;
                        v4[0] = var20_11;
                        v5 = var26_18.a(v4);
                        {
                            catch (IndexOutOfBoundsException v6) {
                                throw ZkmStringPool.a("r", (Object)v6, (long)-2945197971895582638L, (long)var3_3);
                            }
                        }
                        try {
                            if (v5) {
                                return true;
                            }
                        }
                        catch (IndexOutOfBoundsException v7) {
                            throw ZkmStringPool.a("r", (Object)v7, (long)-2945197971895582638L, (long)var3_3);
                        }
                        --var25_15;
                    }
                }
                while (var25_16.hasNext()) {
                    var26_19 = (Scale)var25_16.next();
                    try {
                        try {
                            v8 = new Object[4];
                            v8[3] = var24_14;
                            v8[2] = var22_12;
                            v8[1] = var17_10;
                            v8[0] = var20_11;
                            v9 = ZkmStringPool.a("\u00fd", (Object)var26_19, (Object)v8, (long)-2916213069439105893L, (long)var3_3);
                        }
                        catch (IndexOutOfBoundsException v10) {
                            throw ZkmStringPool.a("r", (Object)v10, (long)-2945197971895582638L, (long)var3_3);
                        }
                        if (v9 == false) continue;
                        return true;
                    }
                    catch (IndexOutOfBoundsException v11) {
                        throw ZkmStringPool.a("r", (Object)v11, (long)-2945197971895582638L, (long)var3_3);
                    }
                }
            }
            (new Object[1])[0] = var5_4;
            for (var25_17 = this.a(v2169587).size() - 1; var25_17 >= 0; --var25_17) {
                v12 = new Object[1];
                v12[0] = var5_4;
                var26_19 = (GuiHelper4)this.a(v12).get(var25_17);
                v13 = new Object[4];
                v13[3] = var24_14;
                v13[2] = var15_9;
                v13[1] = var22_12;
                v13[0] = var20_11;
                v14 = var26_19.a(v13);
                {
                    catch (IndexOutOfBoundsException v15) {
                        throw ZkmStringPool.a("r", (Object)v15, (long)-2945197971895582638L, (long)var3_3);
                    }
                }
                if (!v14) continue;
                try {
                    block66: {
                        break block66;
                        catch (IndexOutOfBoundsException v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)-2945197971895582638L, (long)var3_3);
                        }
                    }
                    if (this.k != false) return true;
                    ** GOTO lbl114
                }
                catch (IndexOutOfBoundsException v17) {
                    
                    throw ZkmStringPool.a("r", (Object)v17, (long)-2945197971895582638L, (long)var3_3);
lbl114:
                    // 2 sources

                    v18 = new Object[1];
                    v18[0] = var5_4;
                    this.a(v18).remove(var25_17);
                    v19 = new Object[1];
                    v19[0] = var5_4;
                    this.a(v19).add(var26_19);
                    return true;
                
                }
                catch (IndexOutOfBoundsException var27_20) {
                    // empty catch block
                }
                return true;
            }
            try {
                if (!Gui.x.aP.a().booleanValue()) break block64;
                v21 = this;
                ** GOTO lbl137
            }
            catch (IndexOutOfBoundsException v22) {
                throw ZkmStringPool.a("r", (Object)v22, (long)-2945197971895582638L, (long)var3_3);
lbl137:
                // 1 sources

                try {
                    if (v21.x == null) break block64;
                    ** GOTO lbl143
                }
                catch (IndexOutOfBoundsException v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)-2945197971895582638L, (long)var3_3);
lbl143:
                    // 1 sources

                    try {
                        v24 = this;
                        ** GOTO lbl155
                    }
                    catch (IndexOutOfBoundsException v25) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v25, (long)-2945197971895582638L, (long)var3_3);
                        }
                        catch (IndexOutOfBoundsException v26) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v26, (long)-2945197971895582638L, (long)var3_3);
                            }
                            catch (IndexOutOfBoundsException v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)-2945197971895582638L, (long)var3_3);
                            }
                        }
lbl155:
                        // 2 sources

                        v28 = new Object[4];
                        v28[3] = var24_14;
                        v28[2] = var7_5;
                        v28[1] = var22_12;
                        v28[0] = var20_11;
                        if (v24.x.a(v28)) {
                            return true;
                        }
                    }
                }
            }
        }
        try {
            try {
                if (this.y == null) return super.mouseClicked(var1_1, var2_2);
            }
            catch (IndexOutOfBoundsException v29) {
                throw ZkmStringPool.a("r", (Object)v29, (long)-2945197971895582638L, (long)var3_3);
            }
            v30 = this.k;
            ** GOTO lbl178
        }
        catch (IndexOutOfBoundsException v31) {
            throw ZkmStringPool.a("r", (Object)v31, (long)-2945197971895582638L, (long)var3_3);
lbl178:
            // 1 sources

            try {
                if (v30 != false) return super.mouseClicked(var1_1, var2_2);
                ** GOTO lbl184
            }
            catch (IndexOutOfBoundsException v32) {
                throw ZkmStringPool.a("r", (Object)v32, (long)-2945197971895582638L, (long)var3_3);
lbl184:
                // 1 sources

                try {
                    v33 = new Object[4];
                    v33[3] = var24_14;
                    v33[2] = var13_8;
                    v33[1] = var22_12;
                    v33[0] = var20_11;
                    v34 = this.y.a(v33);
                    ** GOTO lbl204
                }
                catch (IndexOutOfBoundsException v35) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v35, (long)-2945197971895582638L, (long)var3_3);
                    }
                    catch (IndexOutOfBoundsException v36) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v36, (long)-2945197971895582638L, (long)var3_3);
                        }
                        catch (IndexOutOfBoundsException v37) {
                            throw ZkmStringPool.a("r", (Object)v37, (long)-2945197971895582638L, (long)var3_3);
                        }
                    }
lbl204:
                    // 2 sources

                    if (v34 == false) return super.mouseClicked(var1_1, var2_2);
                    return true;
                }
            }
        }
    }

    public boolean mouseReleased(MouseButtonEvent mouseButtonEvent) {
        ClickGuiScreen clickGuiScreen;
        int n;
        CallSite callSite;
        double d;
        double d2;
        long l;
        long l2;
        block11: {
            block10: {
                long l3;
                long l4 = l3 = B ^ 0x44C5A44692C9L;
                long l5 = l4 ^ 0x57B76378EC0AL;
                l2 = l4 ^ 0x6664F0A3474CL;
                l = l4 ^ 0x39AC63D5DA32L;
                d2 = mouseButtonEvent.x();
                d = mouseButtonEvent.y();
                callSite = ZkmStringPool.a("r", (long)421399999117851234L, (long)l3);
                n = mouseButtonEvent.button();
                for (Object object : this.t) {
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = n;
                        objectArray[1] = d;
                        objectArray[0] = d2;
                        ((ClientComponent33)object).c(objectArray);
                        if (callSite != null) {
                            continue;
                        }
                        break block10;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)451702772348440886L, (long)l3);
                    }
                }
                try {
                    clickGuiScreen = this;
                    if (callSite == null) break block11;
                    if (!clickGuiScreen.k) break block10;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)451702772348440886L, (long)l3);
                }
                for (Object object : this.s) {
                    try {
                        Object[] objectArray = new Object[4];
                        objectArray[3] = n;
                        objectArray[2] = d;
                        objectArray[1] = d2;
                        objectArray[0] = l5;
                        ZkmStringPool.a("\u00fd", (Object)object, (Object)objectArray, (long)348257400828268069L, (long)l3);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)451702772348440886L, (long)l3);
                    }
                }
            }
            clickGuiScreen = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        for (Object object : clickGuiScreen.a(objectArray)) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = l;
            objectArray2[1] = d;
            objectArray2[0] = d2;
            ((GuiHelper4)object).b(objectArray2);
            if (callSite != null) continue;
        }
        return super.mouseReleased(mouseButtonEvent);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean mouseDragged(MouseButtonEvent mouseButtonEvent, double d, double d2) {
        long l;
        long l2 = l = B ^ 0x5DD4C0B1350CL;
        long l3 = l2 ^ 0x7F759454E089L;
        long l4 = l2 ^ 0x42774B0DEA84L;
        long l5 = l2 ^ 0x7C8CA3B95D7L;
        long l6 = l2 ^ 0x42774B0DEA84L;
        double d3 = mouseButtonEvent.x();
        double d4 = mouseButtonEvent.y();
        int n = mouseButtonEvent.button();
        CallSite callSite = ZkmStringPool.a("r", (long)-6765528140506505817L, (long)l);
        for (int i = this.t.size() - 1; i >= 0; --i) {
            boolean bl;
            ArrayList arrayList;
            try {
                arrayList = this.t;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                try {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6808918898120526093L, (long)l);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-6808918898120526093L, (long)l);
                }
            }
            {
                Object[] objectArray = new Object[6];
                objectArray[5] = d2;
                objectArray[4] = l5;
                objectArray[3] = d;
                objectArray[2] = n;
                objectArray[1] = d4;
                objectArray[0] = d3;
                bl = ((ClientComponent33)arrayList.get(i)).b(objectArray);
            }
            if (!bl) continue;
            return true;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        for (GuiHelper4 guiHelper4 : this.a(objectArray)) {
            try {
                boolean bl;
                try {
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = l6;
                    objectArray2[4] = d2;
                    objectArray2[3] = d;
                    objectArray2[2] = n;
                    objectArray2[1] = d4;
                    objectArray2[0] = d3;
                    bl = guiHelper4.b(objectArray2);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6808918898120526093L, (long)l);
                }
                if (!bl) continue;
                return true;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6808918898120526093L, (long)l);
            }
        }
        try {
            try {
                if (Gui.x.aP.a() == false) return super.mouseDragged(mouseButtonEvent, d, d2);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6808918898120526093L, (long)l);
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            try {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6808918898120526093L, (long)l);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                try {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException3, (long)-6808918898120526093L, (long)l);
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException4, (long)-6808918898120526093L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException5) {
                        try {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException5, (long)-6808918898120526093L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException6) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException6, (long)-6808918898120526093L, (long)l);
                        }
                    }
                }
            }
        }
        {
            if (this.x == null) return super.mouseDragged(mouseButtonEvent, d, d2);
        }
        Object[] objectArray3 = new Object[6];
        objectArray3[5] = l4;
        objectArray3[4] = d2;
        objectArray3[3] = d;
        objectArray3[2] = n;
        objectArray3[1] = d4;
        objectArray3[0] = d3;
        if (!this.x.b(objectArray3)) return super.mouseDragged(mouseButtonEvent, d, d2);
        return true;
    }

    /*
     * Exception decompiling
     */
    public boolean mouseScrolled(double var1_1, double var3_2, double var5_3, double var7_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean keyPressed(KeyEvent var1_1) {
        block96: {
            block94: {
                block93: {
                    v0 = var2_2 = ClickGuiScreen.B ^ 101393424061920L;
                    var4_3 = v0 ^ 139183446540389L;
                    var6_4 = v0 ^ 106012809933975L;
                    var8_5 = v0 ^ 48068291475251L;
                    var10_6 = v0 ^ 70081945132285L;
                    var12_7 = v0 ^ 32853025578176L;
                    var14_8 = v0 ^ 82563376476782L;
                    var16_9 = v0 ^ 32853025578176L;
                    var22_10 = var1_1.key();
                    var23_11 = var1_1.scancode();
                    var21_12 = ZkmStringPool.a("r", (long)-9011696378152977077L, (long)var2_2);
                    var24_13 = var1_1.modifiers();
                    try {
                        v1 = var22_10;
                        v2 = 256;
                    }
                    catch (IndexOutOfBoundsException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-9120389897094179297L, (long)var2_2);
                        }
                        catch (IndexOutOfBoundsException v4) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-9120389897094179297L, (long)var2_2);
                            }
                            catch (IndexOutOfBoundsException v5) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)-9120389897094179297L, (long)var2_2);
                                }
                                catch (IndexOutOfBoundsException v6) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v6, (long)-9120389897094179297L, (long)var2_2);
                                    }
                                    catch (IndexOutOfBoundsException v7) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)v7, (long)-9120389897094179297L, (long)var2_2);
                                        }
                                        catch (IndexOutOfBoundsException v8) {
                                            throw ZkmStringPool.a("r", (Object)v8, (long)-9120389897094179297L, (long)var2_2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (v1 != v2) break block93;
                        v9 = this.shouldCloseOnEsc();
                    }
                    if (!v9) break block93;
                    if (!this.t.isEmpty()) {
                        v10 = new Object[1];
                        v10[0] = var14_8;
                        this.c(v10);
                        return true;
                    }
                    try {
                        try {
                            if (Gui.x.aI.a(new Object[0]) <= 0) break block93;
                        }
                        catch (IndexOutOfBoundsException v11) {
                            throw ZkmStringPool.a("r", (Object)v11, (long)-9120389897094179297L, (long)var2_2);
                        }
                    }
                    catch (IndexOutOfBoundsException v12) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v12, (long)-9120389897094179297L, (long)var2_2);
                        }
                        catch (IndexOutOfBoundsException v13) {
                            throw ZkmStringPool.a("r", (Object)v13, (long)-9120389897094179297L, (long)var2_2);
                        }
                    }
                    {
                        ** if (this.g) goto lbl60
                    }
lbl-1000:
                    // 1 sources

                    {
                        this.g = true;
                        var25_14 = Math.min(1.0f, Math.max(0.0f, this.c));
                        this.f = System.currentTimeMillis() - (long)((1.0f - var25_14) * (float)Gui.x.aI.a(new Object[0]).intValue());
                        return true;
                    }
                }
                try {
                    v14 = 86;
                }
                catch (IndexOutOfBoundsException v15) {
                    throw ZkmStringPool.a("r", (Object)v15, (long)-9120389897094179297L, (long)var2_2);
                }
                try {
                    if (var22_10 != v14) break block94;
                }
                catch (IndexOutOfBoundsException v16) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v16, (long)-9120389897094179297L, (long)var2_2);
                    }
                    catch (IndexOutOfBoundsException v17) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-9120389897094179297L, (long)var2_2);
                        }
                        catch (IndexOutOfBoundsException v18) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v18, (long)-9120389897094179297L, (long)var2_2);
                            }
                            catch (IndexOutOfBoundsException v19) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v19, (long)-9120389897094179297L, (long)var2_2);
                                }
                                catch (IndexOutOfBoundsException v20) {
                                    throw ZkmStringPool.a("r", (Object)v20, (long)-9120389897094179297L, (long)var2_2);
                                }
                            }
                        }
                    }
                }
                {
                    v21 = new Object[2];
                    v21[1] = var6_4;
                    v21[0] = var24_13;
                    v22 = this.c(v21);
                    if (!v22) break block94;
                }
                if (this.x != null) {
                    v23 = this.x;
                    try {
                        if (!v23.g(new Object[0])) ** break block95
                    }
                    catch (IndexOutOfBoundsException v24) {
                        throw ZkmStringPool.a("r", (Object)v24, (long)-9120389897094179297L, (long)var2_2);
                    }
                    v25 = true;
                } else {
                    v25 = false;
                }
                var25_15 = v25;
                try {
                    v26 = this.t.isEmpty();
                }
                catch (IndexOutOfBoundsException v27) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v27, (long)-9120389897094179297L, (long)var2_2);
                    }
                    catch (IndexOutOfBoundsException v28) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v28, (long)-9120389897094179297L, (long)var2_2);
                        }
                        catch (IndexOutOfBoundsException v29) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v29, (long)-9120389897094179297L, (long)var2_2);
                            }
                            catch (IndexOutOfBoundsException v30) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v30, (long)-9120389897094179297L, (long)var2_2);
                                }
                                catch (IndexOutOfBoundsException v31) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)v31, (long)-9120389897094179297L, (long)var2_2);
                                    }
                                    catch (IndexOutOfBoundsException v32) {
                                        throw ZkmStringPool.a("r", (Object)v32, (long)-9120389897094179297L, (long)var2_2);
                                    }
                                }
                            }
                        }
                    }
                }
                {
                    if (!v26) break block94;
                    ** if (BooleanState6.a) goto lbl129
                }
lbl-1000:
                // 1 sources

                {
                    if (!var25_15) {
                        v33 = new Object[1];
                        v33[0] = var10_6;
                        this.l(v33);
                        return true;
                    }
                }
            }
            try {
                v34 = this.t.isEmpty();
            }
            catch (IndexOutOfBoundsException v35) {
                throw ZkmStringPool.a("r", (Object)v35, (long)-9120389897094179297L, (long)var2_2);
            }
            try {
                if (v34) break block96;
            }
            catch (IndexOutOfBoundsException v36) {
                try {
                    throw ZkmStringPool.a("r", (Object)v36, (long)-9120389897094179297L, (long)var2_2);
                }
                catch (IndexOutOfBoundsException v37) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v37, (long)-9120389897094179297L, (long)var2_2);
                    }
                    catch (IndexOutOfBoundsException v38) {
                        throw ZkmStringPool.a("r", (Object)v38, (long)-9120389897094179297L, (long)var2_2);
                    }
                }
            }
            {
                v39 = this.t;
                v40 = new Object[4];
                v40[3] = var24_13;
                v40[2] = var23_11;
                v40[1] = var22_10;
                v40[0] = var8_5;
                if (!((ClientComponent33)v39.get(this.t.size() - 1)).d(v40)) break block96;
                return true;
            }
        }
        v41 = new Object[1];
        v41[0] = var4_3;
        for (GuiHelper4 var26_17 : this.a(v41)) {
            try {
                try {
                    v42 = new Object[4];
                    v42[3] = var24_13;
                    v42[2] = var23_11;
                    v42[1] = var22_10;
                    v42[0] = var12_7;
                    v43 = var26_17.d(v42);
                }
                catch (IndexOutOfBoundsException v44) {
                    throw ZkmStringPool.a("r", (Object)v44, (long)-9120389897094179297L, (long)var2_2);
                }
                if (!v43) continue;
                return true;
            }
            catch (IndexOutOfBoundsException v45) {
                throw ZkmStringPool.a("r", (Object)v45, (long)-9120389897094179297L, (long)var2_2);
            }
        }
        try {
            try {
                if (Gui.x.aP.a() == false) return super.keyPressed(var1_1);
            }
            catch (IndexOutOfBoundsException v46) {
                throw ZkmStringPool.a("r", (Object)v46, (long)-9120389897094179297L, (long)var2_2);
            }
        }
        catch (IndexOutOfBoundsException v47) {
            try {
                throw ZkmStringPool.a("r", (Object)v47, (long)-9120389897094179297L, (long)var2_2);
            }
            catch (IndexOutOfBoundsException v48) {
                try {
                    throw ZkmStringPool.a("r", (Object)v48, (long)-9120389897094179297L, (long)var2_2);
                }
                catch (IndexOutOfBoundsException v49) {
                    throw ZkmStringPool.a("r", (Object)v49, (long)-9120389897094179297L, (long)var2_2);
                }
            }
        }
        {
            if (this.x == null) return super.keyPressed(var1_1);
        }
        v50 = this.x;
        var18_18 = var24_13;
        var19_19 = var23_11;
        var20_20 = var22_10;
        try {
            v51 = new Object[4];
            v51[3] = var18_18;
            v51[2] = var19_19;
            v51[1] = var20_20;
            v51[0] = var16_9;
            if (v50.d(v51)) {
                return true;
            }
        }
        catch (IndexOutOfBoundsException v52) {
            throw ZkmStringPool.a("r", (Object)v52, (long)-9120389897094179297L, (long)var2_2);
        }
        this.x.k = false;
        return super.keyPressed(var1_1);
    }

    public boolean keyReleased(KeyEvent keyEvent) {
        boolean bl;
        block9: {
            Object object;
            Iterator iterator;
            CallSite callSite;
            int n;
            int n2;
            int n3;
            long l;
            long l2;
            block8: {
                long l3 = l2 = B ^ 0x7ED6027D0624L;
                long l4 = l3 ^ 0x5C775698D3A1L;
                l = l3 ^ 0x4189CBFF8636L;
                n3 = keyEvent.key();
                n2 = keyEvent.scancode();
                n = keyEvent.modifiers();
                callSite = ZkmStringPool.a("r", (long)-7983713347159757169L, (long)l2);
                iterator = this.t.iterator();
                while (iterator.hasNext()) {
                    object = (ClientComponent33)iterator.next();
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = n;
                        objectArray[1] = (double)n2;
                        objectArray[0] = (double)n3;
                        ((ClientComponent33)object).c(objectArray);
                        if (callSite != null) {
                            continue;
                        }
                        break block8;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7878485334183852581L, (long)l2);
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                iterator = this.a(objectArray).iterator();
            }
            while (iterator.hasNext()) {
                object = (GuiHelper4)iterator.next();
                try {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = n;
                    objectArray[2] = n2;
                    objectArray[1] = l;
                    objectArray[0] = n3;
                    bl = ((GuiHelper4)object).e(objectArray);
                    if (callSite != null) {
                        continue;
                    }
                    break block9;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-7878485334183852581L, (long)l2);
                }
            }
            bl = super.keyReleased(keyEvent);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k(Object[] objectArray) {
        block6: {
            ArrayList arrayList;
            long l;
            int n;
            block5: {
                n = (Integer)objectArray[0];
                long l2 = (Long)objectArray[1];
                l = (l2 = B ^ l2) ^ 0x407E113208CDL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1048944536877855030L, (long)l2);
                try {
                    arrayList = this.t;
                    if (callSite == null) break block5;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-942168393876200034L, (long)l2);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-942168393876200034L, (long)l2);
                    }
                }
                {
                    if (arrayList.isEmpty()) break block6;
                }
                arrayList = this.t.get(this.t.size() - 1);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = n;
            objectArray2[0] = l;
            ((ClientComponent33)((Object)arrayList)).d(objectArray2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onClose() {
        block25: {
            long l;
            block24: {
                ClickGuiScreen clickGuiScreen;
                long l2;
                long l3;
                block23: {
                    Hud hud;
                    boolean bl;
                    boolean bl2;
                    long l4 = l = B ^ 0x7A6BDD6C2FDFL;
                    l3 = l4 ^ 0x10EAFAFA797CL;
                    long l5 = l4 ^ 0x618A55ECF4B0L;
                    l2 = l4 ^ 0x40DB6CCAEA13L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5129842145176434828L, (long)l);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l5;
                    objectArray[0] = IBeamMode.Normal;
                    ClientComponent112.d(objectArray);
                    CallSite callSite2 = callSite;
                    try {
                        bl2 = this.z;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-4948616061293827040L, (long)l);
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException3, (long)-4948616061293827040L, (long)l);
                            }
                        }
                    }
                    {
                        if (!bl2) break block23;
                        this.z = false;
                        bl = ClickGuiScreen.l.gui.hud.isHidden();
                    }
                    try {
                        if (!bl) break block23;
                        hud = ClickGuiScreen.l.gui.hud;
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
                    }
                    hud.toggle();
                }
                for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-5088204111812580347L, (long)l))).a) {
                    Iterator iterator = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-5043637629027966150L, (long)l).iterator();
                    while (iterator.hasNext()) {
                        boolean bl;
                        OptionBase optionBase = (OptionBase)iterator.next();
                        try {
                            bl = optionBase instanceof ValueSetting7;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
                        }
                        if (!bl) continue;
                        ValueSetting7 valueSetting7 = (ValueSetting7)optionBase;
                        valueSetting7.c(new Object[]{false});
                    }
                }
                try {
                    clickGuiScreen = this;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException4, (long)-4948616061293827040L, (long)l);
                    }
                }
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 1000.0;
                    objectArray[0] = l2;
                    if (!clickGuiScreen.d.a(objectArray)) break block24;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l3;
                objectArray[0] = true;
                MainProfileTaskHelper.e(objectArray);
                this.d.a(new Object[0]);
            }
            try {
                try {
                    if (this.x == null) break block25;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
                }
                this.x.k = true;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-4948616061293827040L, (long)l);
            }
        }
        super.onClose();
    }

    public boolean shouldCloseOnEsc() {
        boolean bl;
        block2: {
            block3: {
                long l = B ^ 0x60F6E6953F1FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6336783331336169548L, (long)l);
                try {
                    bl = BooleanState6.a;
                    if (callSite == null) break block2;
                    if (bl) break block3;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6083552256224854816L, (long)l);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        int n;
        CallSite callSite;
        long l;
        block10: {
            int n2;
            block11: {
                n2 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                l = B ^ l;
                int n3 = System.getProperty("os.name").toLowerCase().contains("mac");
                callSite = ZkmStringPool.a("r", (long)-6499185842888811915L, (long)l);
                try {
                    n = n3;
                    if (callSite == null) break block10;
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6461653095188598495L, (long)l);
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-6461653095188598495L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException3, (long)-6461653095188598495L, (long)l);
                        }
                    }
                }
                {
                    if (n == 0) break block11;
                    if ((n2 & 8) == 0) return false;
                }
                return true;
            }
            n = n2 & 2;
        }
        try {
            if (callSite == null) return n != 0;
            if (n == 0) return 0 != 0;
            return 1 != 0;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-6461653095188598495L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void l(Object[] objectArray) {
        String[] stringArray;
        long l = (Long)objectArray[0];
        long l2 = (l = B ^ l) ^ 0x6B0C447B93C4L;
        String string = GLFW.glfwGetClipboardString((long)ClickGuiScreen.l.getWindow().handle());
        CallSite callSite = ZkmStringPool.a("r", (long)-3628741045253295585L, (long)l);
        try {
            if (string == null) return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
        }
        try {
            try {
                if (string.isEmpty()) {
                    return;
                }
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
        }
        String[] stringArray2 = stringArray = string.trim().split("\\s+");
        int n = stringArray2.length;
        int n2 = 0;
        while (n2 < n) {
            block35: {
                String string2;
                block36: {
                    string2 = stringArray2[n2];
                    try {
                        try {
                            if (string2.length() != 10) break block35;
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
                        }
                    }
                    catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException, (long)-3586616374540396213L, (long)l);
                        }
                        catch (IndexOutOfBoundsException indexOutOfBoundsException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException2, (long)-3586616374540396213L, (long)l);
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException3) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException3, (long)-3586616374540396213L, (long)l);
                                }
                                catch (IndexOutOfBoundsException indexOutOfBoundsException4) {
                                    try {
                                        throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException4, (long)-3586616374540396213L, (long)l);
                                    }
                                    catch (IndexOutOfBoundsException indexOutOfBoundsException5) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException5, (long)-3586616374540396213L, (long)l);
                                        }
                                        catch (IndexOutOfBoundsException indexOutOfBoundsException6) {
                                            try {
                                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException6, (long)-3586616374540396213L, (long)l);
                                            }
                                            catch (IndexOutOfBoundsException indexOutOfBoundsException7) {
                                                throw ZkmStringPool.a("r", (Object)indexOutOfBoundsException7, (long)-3586616374540396213L, (long)l);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (string2.startsWith("CF")) break block36;
                    }
                    if (string2.startsWith("PS")) break block36;
                    String string3 = string2;
                    if (!string3.startsWith("PR")) break block35;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string2;
                objectArray2[0] = l2;
                LoadCommand.g(objectArray2);
            }
            ++n2;
        }
    }

    static {
        B = 41094821286825L;
        long l = B ^ 0x638C5B285658L;
        E = new HashMap(13);
        ZkmStringPool.a("r", (Object)new Module[3], (long)-4597693809773332312L, (long)l);
        i = false;
        j = new ClickGuiScreen();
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

