/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.world.effect.MobEffects
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FireLiquidMode;
import dev.boze.client.enums.VanillaAllMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.state.ModuleState27;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ItemComponent2
implements ClientAccessor2 {
    public final ModeOption a;
    public static final WeakHashMap b;
    public final ToggleOption c;
    public final ToggleOption d;
    public final ToggleOption e;
    public final ToggleOption f;
    public final ToggleOption g;
    public final ToggleOption h;
    public final ToggleOption i;
    public final ToggleOption j;
    public final ToggleOption k;
    public final ToggleOption l;
    private final ValueSetting4 m;
    public final ToggleOption n;
    public final ToggleOption o;
    public final ToggleOption p;
    public final ToggleOption q;
    private final ToggleOption r;
    private final ToggleOption s;
    private final ToggleOption t;
    private final ToggleOption u;
    public final ToggleOption v;
    private final ToggleOption w;
    private final ValueSetting7 x;
    private static final long y;
    private static final Map B;

    public ItemComponent2() {
        long l;
        long l2 = l = y ^ 0x2A74F53E1CCFL;
        long l3 = l2 ^ 0x5C58583E7B19L;
        long l4 = l2 ^ 0x28DB91E759A6L;
        this.a = new ModeOption("Indicators", VanillaAllMode.Off, "Don't render message indicators");
        this.c = new ToggleOption("Scoreboard", false, "Don't render scoreboard");
        this.d = new ToggleOption("PotionIcons", false, "Don't render potion icons");
        this.e = new ToggleOption("BossBar", false, "Don't render boss bars");
        this.f = new ToggleOption("BossStack", true, "Stack boss bars of the same type");
        this.g = new ToggleOption("BossHideName", true, "Hide boss names on stacked bars");
        this.h = new ToggleOption("HotbarNames", false, "Don't render selected item name above hotbar");
        this.i = new ToggleOption("Hearts", false, "Don't render hearts");
        this.j = new ToggleOption("WitherHearts", false, "Render normal hearts instead of withered ones\nMakes health easier to see when withered\n");
        this.k = new ToggleOption("Hunger", false, "Don't render hunger bar");
        this.l = new ToggleOption("AirBubbles", false, "Don't render air bubbles");
        this.m = new ValueSetting4("Overlays", "Options for not rendering overlays");
        this.n = new ToggleOption("Portal", true, l4, "Don't render portal overlay", (OptionBase)this.m);
        this.o = new ToggleOption("Spyglass", true, l4, "Don't render spyglass overlay", (OptionBase)this.m);
        this.p = new ToggleOption("PowderedSnow", true, l4, "Don't render powdered snow overlay", (OptionBase)this.m);
        this.q = new ToggleOption("GUIBackground", false, l4, "Don't render GUI background", (OptionBase)this.m);
        this.r = new ToggleOption("Fire", true, l4, "Don't render fire overlay", (OptionBase)this.m);
        this.s = new ToggleOption("Liquid", true, l4, "Don't render liquid overlay", (OptionBase)this.m);
        this.t = new ToggleOption("Pumpkin", true, l4, "Don't render pumpkin overlay", (OptionBase)this.m);
        this.u = new ToggleOption("Blindness", true, l4, "Don't render blindness overlay", (OptionBase)this.m);
        this.v = new ToggleOption("Nausea", true, l4, "Don't render nausea wobble overlay", (OptionBase)this.m);
        this.w = new ToggleOption("Walls", true, l4, "Don't render wall (in block) overlay", (OptionBase)this.m);
        this.x = new ValueSetting7("HUD", "HUD rendering settings", new OptionBase[]{this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w}, l3);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.x.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        Holder holder = (Holder)objectArray[0];
        long l = (Long)objectArray[1];
        l = y ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)1306786393009449033L, (long)l);
        
        if (holder != MobEffects.BLINDNESS) return false;
    
        {
            bl = this.u.a();
            if (callSite != false) return bl;
        }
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
    public void a(Object[] var1_1) {
        block32: {
            block35: {
                block36: {
                    block33: {
                        block34: {
                            block30: {
                                block31: {
                                    var2_2 = (ModuleState27)var1_1[0];
                                    var3_3 = (Long)var1_1[1];
                                    var3_3 = ItemComponent2.y ^ var3_3;
                                    var5_4 = ZkmStringPool.a("r", (long)8783297520741712783L, (long)var3_3);
                                    
                                    v0 = var2_2.d;
                                    v1 = FireLiquidMode.Fire;
                                    if (var5_4 != false) break block30;
                                
                                    {
                                        if (v0 != v1) break block31;
                                        if (var3_3 <= 0L) return;
                                        if (this.r.a().booleanValue()) break block32;
                                    }
                                }
                                v0 = var2_2.d;
                                v1 = FireLiquidMode.Pumpkin;
                            }
                            
                            v5 = var5_4;
                            if (var3_3 > 0L) {
                                if (v5 != false) break block33;
                            }
                            ** GOTO lbl50
                        
                            {
                                if (v0 != v1) break block34;
                                if (var3_3 <= 0L) return;
                                if (this.t.a().booleanValue()) break block32;
                            }
                        }
                        v0 = var2_2.d;
                        v1 = FireLiquidMode.Liquid;
                    }
                    
                    if (var3_3 <= 0L) break block35;
                    v5 = var5_4;
lbl50:
                    // 2 sources

                    if (v5 != false) break block35;
                
                    {
                        if (v0 != v1) break block36;
                        if (var3_3 <= 0L) return;
                        if (this.s.a().booleanValue()) break block32;
                    }
                }
                v0 = var2_2.d;
                v1 = FireLiquidMode.Wall;
            }
            
            if (v0 != v1) return;
        
            {
                if (this.w.a() == false) return;
            }
        }
        var2_2.a(new Object[0]);
    }

    static {
        y = 60666753933237L;
        B = new HashMap(13);
        b = new WeakHashMap();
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

