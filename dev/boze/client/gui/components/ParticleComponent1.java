/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.ElderGuardianParticle
 *  net.minecraft.client.particle.ExplodeParticle
 *  net.minecraft.client.particle.HugeExplosionParticle
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.client.particle.SmokeParticle
 *  net.minecraft.client.particle.SpellParticle
 *  net.minecraft.client.particle.TotemParticle
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor2;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.particle.ElderGuardianParticle;
import net.minecraft.client.particle.ExplodeParticle;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SmokeParticle;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.particle.TotemParticle;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ParticleComponent1
implements ClientAccessor2 {
    private final SliderOption a;
    private final ToggleOption b;
    private final ToggleOption c;
    private final ToggleOption d;
    public final ToggleOption e;
    private final ValueSetting7 f;
    private static final long g = 13396143208931L;
    private static final Map j = new HashMap(13);

    public ParticleComponent1() {
        long l = g ^ 0x5B11C3E020F4L;
        long l2 = l ^ 0x163F72EA6174L;
        this.a = new SliderOption("PopParticles", 0.5, 0.0, 1.0, 0.01, "Reduce pop particles");
        this.b = new ToggleOption("Potions", true, "Don't potion/status effect particles");
        this.c = new ToggleOption("Explosions", true, "Don't render explosions");
        this.d = new ToggleOption("ElderGuardian", false, "Don't render elder guardian particles");
        this.e = new ToggleOption("Custom", false, "Don't render custom particles\nUse '.set norender particles add <particle>' to add particles to the list\nUse '.set norender particles del <particle>' to remove particles from the list\nUse '.set norender particles list' to list all particles in the list");
        this.f = new ValueSetting7("Particles", "Particles rendering settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e}, l2);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.f.a(new Object[0]);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block70: {
            block68: {
                block69: {
                    block66: {
                        block67: {
                            block64: {
                                block65: {
                                    var3_2 = (Long)var1_1[0];
                                    var2_3 = (Particle)var1_1[1];
                                    var3_2 = ParticleComponent1.g ^ var3_2;
                                    var5_4 = ZkmStringPool.a("r", (long)-4136569036119687940L, (long)var3_2);
                                    
                                    v0 = this.d.a();
                                    if (var5_4 != false) break block64;
                                    if (!v0) break block65;
                                    ** GOTO lbl14
                                
                                }
                                v0 = this.c.a();
                            }
                            
                            v2 = var5_4;
lbl37:
                            // 2 sources

                            if (v2 != false) break block66;
                            if (!v0) break block67;
                            ** GOTO lbl43
                        
                        }
                        v0 = this.b.a();
                    }
                    
                    v13 = var5_4;
lbl86:
                    // 2 sources

                    if (v13 != false) break block68;
                    if (!v0) break block69;
                    ** GOTO lbl92
                
                }
                v0 = var2_3 instanceof TotemParticle;
            }
            
            v17 = var5_4;
lbl115:
            // 2 sources

            if (v17 != false) return v0;
            if (v0 == false) return false;
            ** GOTO lbl121
        
        }
        v22 = (double)true;
        return (boolean)v22;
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

