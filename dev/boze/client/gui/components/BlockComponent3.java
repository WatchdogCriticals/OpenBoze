/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.particle.CampfireSmokeParticle
 *  net.minecraft.client.particle.FireworkParticles$OverlayParticle
 *  net.minecraft.client.particle.FireworkParticles$Starter
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.item.FallingBlockEntity
 *  net.minecraft.world.entity.projectile.FireworkRocketEntity
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting7;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.FireworkParticles;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockComponent3
implements ClientAccessor2,
MinecraftAccessor {
    public final ToggleOption a;
    private final ToggleOption b;
    private final ToggleOption c;
    private final ToggleOption d;
    private final ToggleOption e;
    public final ToggleOption f;
    public final ValueSetting2 g;
    public final ValueSetting7 h;
    private static final long i = 96400468001870L;
    private static final Map m = new HashMap(13);

    public BlockComponent3() {
        long l;
        long l2 = l = i ^ 0x3B9E3DE0ABE5L;
        long l3 = l2 ^ 0x2D337F1757C8L;
        long l4 = l2 ^ 0x30C74C03AF6AL;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        this.a = new ToggleOption("Skylight", false, "Don't recalculate skylight");
        this.b = new ToggleOption("Gravity", false, "Don't render falling blocks");
        this.c = new ToggleOption("ArmorStands", false, "Don't render armor stands");
        this.d = new ToggleOption("Fireworks", false, "Don't render fireworks, might mess with elytra flying");
        this.e = new ToggleOption("CampFire", true, "Don't render campfires");
        this.f = new ToggleOption("CustomFps", false, "Force custom FPS limit\nAllows you to have FPS above 260, but not unlimited\n");
        this.g = new ValueSetting2(n, (short)n2, "MaxFps", 260, (char)n3, 1, 1000, 1, "Max FPS limit", this.f);
        this.h = new ValueSetting7("Performance", "Performance improving settings", new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g}, l3);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.h.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block33: {
            block34: {
                block31: {
                    block32: {
                        var2_2 = (Entity)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var3_3 = BlockComponent3.i ^ var3_3;
                        var5_4 = ZkmStringPool.a("r", (long)-7537112449911075928L, (long)var3_3);
                        
                        v0 = var2_2 instanceof ArmorStand;
                        if (var5_4 == false) break block31;
                    
                        {
                            if (!v0) break block32;
                            if (this.c.a() != false) return true;
                        }
                    }
                    v0 = var2_2 instanceof FallingBlockEntity;
                }
                
                v5 = var5_4;
                if (var3_3 > 0L) {
                    if (v5 == false) break block33;
                }
                ** GOTO lbl52
            
                {
                    if (!v0) break block34;
                    v10 = this.b.a();
                    if (var5_4 == false) return v10;
                }
                if (v10 != false) return true;
            }
            v0 = var2_2 instanceof FireworkRocketEntity;
        }
        
        v5 = var5_4;
lbl52:
        // 2 sources

        if (v5 == false) return v0;
    
        {
            if (v0 == false) return false;
            v0 = this.d.a();
            if (var5_4 == false) return v0;
        }
        if (v0 == false) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block30: {
            block31: {
                block28: {
                    block29: {
                        var4_2 = (Particle)var1_1[0];
                        var2_3 = (Long)var1_1[1];
                        var2_3 = BlockComponent3.i ^ var2_3;
                        var5_4 = ZkmStringPool.a("r", (long)-8528731776544476216L, (long)var2_3);
                        
                        v0 = var4_2 instanceof FireworkParticles.Starter;
                        if (var5_4 != false) break block28;
                    
                        {
                            if (v0) break block29;
                            v5 = var4_2 instanceof FireworkParticles.OverlayParticle;
                        }
                        if (!v5) break block31;
                    }
                    v0 = this.d.a();
                }
                
                v6 = var5_4;
                if (var2_3 >= 0L) {
                    if (v6 != false) break block30;
                }
                ** GOTO lbl45
            
                {
                    if (!v0) break block31;
                    return true;
                }
            }
            v0 = var4_2 instanceof CampfireSmokeParticle;
        }
        
        v6 = var5_4;
lbl45:
        // 2 sources

        if (v6 != false) return v0;
    
        {
            if (v0 == false) return false;
            v0 = this.e.a();
            if (var5_4 != false) return v0;
        }
        if (v0 == false) return false;
        return true;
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

