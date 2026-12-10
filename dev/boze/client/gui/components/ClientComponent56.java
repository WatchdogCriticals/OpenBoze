/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent56
implements MinecraftAccessor,
ClientAccessor2 {
    private final ValueSetting4 a;
    private final ToggleOption b;
    private final ToggleOption c;
    private final ToggleOption d;
    private final ToggleOption e;
    private final ToggleOption f;
    private final ToggleOption g;
    private final OptionBase[] h;
    private final AutoCrystal i;
    private static final long j = 1819483285307L;
    private static final Map n = new HashMap(13);

    public ClientComponent56(long l, AutoCrystal autoCrystal) {
        long l2 = (l = j ^ l) ^ 0xCEBFEE4BFECL;
        this.a = new ValueSetting4("ListInfo", "Array list info settings\nShown in same order as settings\n");
        this.b = new ToggleOption("Target", true, l2, "Show target name", (OptionBase)this.a);
        this.c = new ToggleOption("Damage", true, l2, "Show target damage", (OptionBase)this.a);
        this.d = new ToggleOption("CPS", true, l2, "Show CPS", (OptionBase)this.a);
        this.e = new ToggleOption("MainCycle", false, l2, "Show how many ms main cycle takes", (OptionBase)this.a);
        this.f = new ToggleOption("AttackCycle", false, l2, "Show how many ms attack cycle takes", (OptionBase)this.a);
        this.g = new ToggleOption("BasePlace", false, l2, "Show current base place mode", (OptionBase)this.a);
        this.i = autoCrystal;
        this.h = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g};
        this.a.d(new Object[]{autoCrystal.I::a});
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.h;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(Object[] var1_1) {
        block52: {
            block53: {
                block51: {
                    block49: {
                        block50: {
                            block47: {
                                block48: {
                                    block45: {
                                        block46: {
                                            block43: {
                                                block44: {
                                                    block41: {
                                                        block42: {
                                                            var2_2 = (Long)var1_1[0];
                                                            v0 = var2_2 = ClientComponent56.j ^ var2_2;
                                                            var4_3 = v0 ^ 102740508944345L;
                                                            var6_4 = v0 ^ 96269554807430L;
                                                            var8_5 = v0 ^ 119155464207660L;
                                                            var10_6 = ZkmStringPool.a("r", (long)-5099897505554312592L, (long)var2_2);
                                                            try {
                                                                if (this.i.ah.p == null) {
                                                                    return "";
                                                                }
                                                            }
                                                            catch (Exception v1) {
                                                                throw ZkmStringPool.a("r", (Object)v1, (long)-4909120038906063276L, (long)var2_2);
                                                            }
                                                            var11_7 = new StringBuilder();
                                                            var12_8 = new DecimalFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/ot.a>");
                                                            try {
                                                                v2 = this.b.a();
                                                                v3 = var10_6;
                                                                if (var2_2 >= 0L) {
                                                                    if (v3 != false) break block41;
                                                                    if (!v2) break block42;
                                                                }
                                                                ** GOTO lbl40
                                                            }
                                                            catch (Exception v4) {
                                                                throw ZkmStringPool.a("r", (Object)v4, (long)-4909120038906063276L, (long)var2_2);
                                                            }
                                                            try {
                                                                v5 = new Object[2];
                                                                v5[1] = ZkmStringPool.a("\u00fd", (Object)this.i.ah.p.getName(), (long)-4923688959245893988L, (long)var2_2);
                                                                v5[0] = var11_7;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-5166279126314512974L, (long)var2_2);
                                                            }
                                                            catch (Exception var13_9) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        v2 = this.c.a();
                                                    }
                                                    try {
                                                        v3 = var10_6;
lbl40:
                                                        // 2 sources

                                                        if (var2_2 >= 0L) {
                                                            if (v3 != false) break block43;
                                                        }
                                                        ** GOTO lbl59
                                                    }
                                                    catch (Exception v6) {
                                                        try {
                                                            throw ZkmStringPool.a("r", (Object)v6, (long)-4909120038906063276L, (long)var2_2);
                                                        }
                                                        catch (Exception v7) {
                                                            throw ZkmStringPool.a("r", (Object)v7, (long)-4909120038906063276L, (long)var2_2);
                                                        }
                                                    }
                                                    {
                                                        if (!v2) break block44;
                                                    }
                                                    v8 = new Object[2];
                                                    v8[1] = var12_8.format(this.i.ah.n);
                                                    v8[0] = var11_7;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v8, (long)-5166279126314512974L, (long)var2_2);
                                                }
                                                v2 = this.d.a();
                                            }
                                            try {
                                                v3 = var10_6;
lbl59:
                                                // 2 sources

                                                if (var2_2 >= 0L) {
                                                    if (v3 != false) break block45;
                                                }
                                                ** GOTO lbl81
                                            }
                                            catch (Exception v9) {
                                                try {
                                                    throw ZkmStringPool.a("r", (Object)v9, (long)-4909120038906063276L, (long)var2_2);
                                                }
                                                catch (Exception v10) {
                                                    throw ZkmStringPool.a("r", (Object)v10, (long)-4909120038906063276L, (long)var2_2);
                                                }
                                            }
                                            {
                                                if (!v2) break block46;
                                            }
                                            v11 = new Object[1];
                                            v11[0] = var8_5;
                                            v12 = new Object[2];
                                            v12[1] = var12_8.format((double)ZkmStringPool.a("\u00fd", (Object)this.i.ah, (Object)v11, (long)-4944730509678720340L, (long)var2_2));
                                            v12[0] = var11_7;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)-5166279126314512974L, (long)var2_2);
                                        }
                                        v2 = this.e.a();
                                    }
                                    try {
                                        v3 = var10_6;
lbl81:
                                        // 2 sources

                                        if (var2_2 >= 0L) {
                                            if (v3 != false) break block47;
                                            if (!v2) break block48;
                                        }
                                        ** GOTO lbl104
                                    }
                                    catch (Exception v13) {
                                        throw ZkmStringPool.a("r", (Object)v13, (long)-4909120038906063276L, (long)var2_2);
                                    }
                                    v14 = new Object[1];
                                    v14[0] = var4_3;
                                    v15 = new Object[1];
                                    v15[0] = var6_4;
                                    var13_10 = ZkmStringPool.a("\u00fd", (Object)this.i.ah, (Object)v14, (long)-4974616939819088886L, (long)var2_2) + ZkmStringPool.a("\u00fd", (Object)this.i.ah, (Object)v15, (long)-4933987627910571925L, (long)var2_2);
                                    v16 = new Object[2];
                                    v16[1] = var12_8.format((double)var13_10);
                                    v16[0] = var11_7;
                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-5166279126314512974L, (long)var2_2);
                                }
                                v2 = this.f.a();
                            }
                            try {
                                v3 = var10_6;
lbl104:
                                // 2 sources

                                if (v3 != false) break block49;
                            }
                            catch (Exception v17) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)v17, (long)-4909120038906063276L, (long)var2_2);
                                }
                                catch (Exception v18) {
                                    throw ZkmStringPool.a("r", (Object)v18, (long)-4909120038906063276L, (long)var2_2);
                                }
                            }
                            {
                                if (!v2) break block50;
                            }
                            v19 = new Object[2];
                            v19[1] = var12_8.format(ZkmStringPool.a("r", (Object)new Object[0], (long)-5036121865095499910L, (long)var2_2).c.a);
                            v19[0] = var11_7;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-5166279126314512974L, (long)var2_2);
                        }
                        try {
                            v20 = this;
                            if (var10_6 != false) break block51;
                            v2 = v20.g.a();
                        }
                        catch (Exception v21) {
                            throw ZkmStringPool.a("r", (Object)v21, (long)-4909120038906063276L, (long)var2_2);
                        }
                    }
                    if (!v2) break block53;
                    v20 = this;
                }
                v22 = new Object[2];
                v22[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ot.a>" + String.valueOf(this.i.H.a.a());
                v22[0] = var11_7;
                ZkmStringPool.a("\u00fd", (Object)v20, (Object)v22, (long)-5166279126314512974L, (long)var2_2);
            }
            var13_11 = var11_7.toString();
            try {
                v23 = var13_11;
                if (var10_6 != false) return v23;
            }
            catch (Exception v24) {
                try {
                    throw ZkmStringPool.a("r", (Object)v24, (long)-4909120038906063276L, (long)var2_2);
                }
                catch (Exception v25) {
                    throw ZkmStringPool.a("r", (Object)v25, (long)-4909120038906063276L, (long)var2_2);
                }
            }
            {
                if (!v23.isEmpty()) break block52;
                return var13_11;
            }
        }
        v23 = var13_11.substring(0, var13_11.length() - 1);
        return v23;
    }

    private void a(Object[] objectArray) {
        StringBuilder stringBuilder = (StringBuilder)objectArray[0];
        String string = (String)objectArray[1];
        stringBuilder.append(string);
        stringBuilder.append(",");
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

