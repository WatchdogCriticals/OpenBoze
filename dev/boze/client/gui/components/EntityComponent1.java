/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.state.ModuleState13;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityComponent1
implements ClientAccessor2 {
    public final ToggleOption a;
    public final ToggleOption b;
    private final ToggleOption c;
    public final ToggleOption d;
    private final ToggleOption e;
    public final ToggleOption f;
    public final ToggleOption g;
    public final ToggleOption h;
    private final ValueSetting7 i;
    private static final String[] j;
    private static final long k;
    private static final Map n;

    public EntityComponent1() {
        long l = k ^ 0x32C561052AACL;
        long l2 = l ^ 0xD0DD50879A0L;
        this.a = new ToggleOption("HurtBobbing", true, "Don't render hurt bobbing");
        this.b = new ToggleOption("InsecureChat", true, "Hide insecure chat warning");
        this.c = new ToggleOption("AttackSounds", false, "Don't play attack sounds");
        this.d = new ToggleOption("ExplodeSounds", false, "Don't play explosion sounds");
        this.e = new ToggleOption("PopSounds", false, "Don't play pop sounds");
        this.f = new ToggleOption("PopEffect", false, "Don't show pop effect");
        this.g = new ToggleOption("Maps", false, "Don't render maps");
        this.h = new ToggleOption("Narrator", false, "Disable narrator");
        this.i = new ValueSetting7("Misc", "Miscellaneous rendering settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h}, l2);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.i.a(new Object[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block27: {
            block22: {
                block23: {
                    var2_2 = (ModuleState13)var1_1[0];
                    var3_3 = (Long)var1_1[1];
                    var3_3 = EntityComponent1.k ^ var3_3;
                    var5_4 = ZkmStringPool.a("r", (long)9205499391389836046L, (long)var3_3);
                    
                    v0 = this.c.a();
                    if (var5_4 == false) break block22;
                    if (!v0) break block23;
                
                    var6_5 = EntityComponent1.j;
                    var7_6 = var6_5.length;
                    var8_7 = 0;
                    while (var8_7 < var7_6) {
                        block24: {
                            block25: {
                                block26: {
                                    var9_8 = var6_5[var8_7];
                                    
                                    v2 = var5_4;
                                    while (true) {
                                        if (var3_3 < 0L) break block24;
                                        if (v2 == false) break block25;
                                        v3 = var2_2.d.getIdentifier().getPath().equals(var9_8);
                                        ** GOTO lbl34
                                        break;
                                    }
                                
                                    var2_2.a(new Object[0]);
                                    return;
                                }
                                ++var8_7;
                            }
                            v2 = var5_4;
                        }
                        if (v2 != false) continue;
                        
                        v7 = ZkmStringPool.a("r", (long)9046958943505262085L, (long)var3_3);
                        if (var3_3 <= 0L) ** continue;
                        if (var3_3 >= 0L) {
                            v8 = v7 == false;
                        }
                    
                        ZkmStringPool.a("r", (boolean)v8, (long)9030557833245327315L, (long)var3_3);
                        break;
                    }
                }
                v0 = var2_2.d.getIdentifier().getPath().equals("<UNRESOLVED_ZKM_STRING:dev/boze/client/pW.a>");
            }
            
            if (var3_3 < 0L || var5_4 == false) break block27;
            if (v0 == false) return;
        
            v0 = this.e.a();
        }
        
        if (v0 == false) return;
        var2_2.a(new Object[0]);
        return;
    
    }

    static {
        k = 139401977686895L;
        n = new HashMap(13);
        j = new String[]{"entity.player.attack.crit", "entity.player.attack.knockback", "entity.player.attack.nodamage", "entity.player.attack.strong", "entity.player.attack.sweep", "entity.player.attack.weak"};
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

