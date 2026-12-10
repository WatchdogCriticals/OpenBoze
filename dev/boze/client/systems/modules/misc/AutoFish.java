/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.entity.projectile.FishingHook
 *  net.minecraft.world.item.FishingRodItem
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent101;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.AutoEat;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState13;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class AutoFish
extends Module {
    public static final AutoFish x;
    private ToggleOption y;
    private ToggleOption z;
    private ToggleOption A;
    private ValueSetting2 B;
    private ValueSetting2 C;
    private SliderOption D;
    private final ValueSetting2 E;
    private boolean F;
    private boolean G;
    private int H;
    private int I;
    private int J;
    private int K;
    private final LongState16 L;
    private final ClientComponent101 M;
    private static final long N;
    private static final Map Q;

    public AutoFish() {
        long l;
        long l2 = l = N ^ 0x167E5B8E5E91L;
        long l3 = l2 ^ 0x3326DE2DF35L;
        long l4 = l2 ^ 0x41774FD10425L;
        super("AutoFish", "Automatically fish", HudGraphMode.Misc, l4);
        this.y = new ToggleOption("AutoCast", true, "Auto cast fishing rod");
        this.z = new ToggleOption("RayCast", false, l3, "Only cast if the rod will land in water", (OptionBase)this.y);
        this.A = new ToggleOption("AntiTechExtremist", true, "Prevents tech extremists from stealing your rare fish and mongolian fishing boots");
        this.B = new ValueSetting2("CastDelay", 10, 0, 20, 1, "Delay for casting rod");
        this.C = new ValueSetting2("CatchDelay", 5, 0, 20, 1, "Delay for catching fish");
        this.D = new SliderOption("SoundRadius", 2.5, 0.1, 10.0, 0.1, "Radius for detecting fish sounds");
        this.E = new ValueSetting2("Timeout", 0, 0, 240, 10, "Timeout in seconds for catching fish\nSet to 0 to disable check\n");
        this.L = new LongState16();
        this.M = new ClientComponent101();
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.F = false;
        this.G = false;
        this.I = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState13 moduleState13) {
        int n;
        long l;
        block13: {
            CallSite callSite;
            block12: {
                l = N ^ 0x48E506AA0F24L;
                long l2 = l ^ 0x346640C05844L;
                callSite = ZkmStringPool.a("r", (long)-7823433480615964350L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                if (!ClientComponent80.a(objectArray)) return;
            
                {
                    if (AutoFish.l.player.fishing != null) break block12;
                    return;
                }
            }
            SoundInstance soundInstance = moduleState13.d;
            FishingHook fishingHook = AutoFish.l.player.fishing;
            
            n = soundInstance.getIdentifier().getPath().equals("entity.fishing_bobber.splash");
            if (callSite == null) break block13;
        
            {
                if (n == 0) return;
            }
            double d = fishingHook.position().distanceTo(new Vec3(soundInstance.getX(), soundInstance.getY(), soundInstance.getZ())) - this.D.a(new Object[0]);
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        
        if (n > 0) return;
        this.F = true;
        this.J = this.C.a(new Object[0]);
        this.K = 0;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block123: {
            block122: {
                block121: {
                    block120: {
                        v0 = var2_2 = AutoFish.N ^ 59879372334525L;
                        var4_3 = v0 ^ 82422685102813L;
                        var6_4 = v0 ^ 101624792645187L;
                        var8_5 = v0 ^ 10355531868320L;
                        var10_6 = ZkmStringPool.a("r", (long)4176220194179480539L, (long)var2_2);
                        
                        v1 = new Object[1];
                        v1[0] = var4_3;
                        v2 = ClientComponent80.a(v1);
                    
                        {
                            if (v2 == false) return;
                        }
                        v5 = AutoEat.x.H;
                        if (v5) {
                            return;
                        }
                        
                        if (AutoFish.l.player.fishing == null) break block120;
                    
                        {
                            if (this.E.a(new Object[0]) <= 0) break block120;
                        }
                        v11 = new Object[2];
                        v11[1] = (double)(this.E.a(new Object[0]) * 1000);
                        v11[0] = var8_5;
                        v12 = this.L.a(v11);
                        if (v12) {
                            this.F = true;
                            this.J = this.C.a(new Object[0]);
                            this.K = 0;
                            this.L.a(new Object[0]);
                        }
                    }
                    
                    v13 = this.I;
                
                    
                    if (v13 <= 0) {
                    }
                    ** GOTO lbl126
                
                    {
                        this.I = 30;
                        v24 = this.y.a();
                        if (!v24) break block121;
                    }
                    if (this.F) break block121;
                    if (this.G) break block121;
                    if (AutoFish.l.player.fishing != null) break block121;
                    
                    v25 = AutoFish.l.player.getMainHandItem().getItem() instanceof FishingRodItem;
                
                    {
                        if (!v25) break block121;
                        v32 = this;
                    }
                    if (v32.z.a().booleanValue()) {
                        v33 = new Object[1];
                        v33[0] = var6_4;
                        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v33, (long)4405135557653524258L, (long)var2_2) == false) {
                            return;
                        }
                    }
                    this.H = 0;
                    
                    this.G = true;
                    break block121;
lbl126:
                    // 1 sources

                    v34 = this;
                
                    --v34.I;
                }
                
                
                if (!this.G) break block122;
            
            
                {
                    if (++this.H <= this.B.a(new Object[0])) break block122;
                }
                this.G = false;
                ((MinecraftClientAccessor)AutoFish.l).callDoItemUse();
                this.L.a(new Object[0]);
            }
            
            v40 = this.F;
        
            
            if (!v40) break block123;
        
            {
                if (this.J > 0) break block123;
            }
            if (this.K != 0) ** GOTO lbl-1000
            ((MinecraftClientAccessor)AutoFish.l).callDoItemUse();
            this.J = this.B.a(new Object[0]);
            this.K = 1;
            this.L.a(new Object[0]);
            break block123;
lbl-1000:
            // 1 sources

            {
                v49 = this.K;
            }
            
            if (v49 != 1) break block123;
        
            {
                v56 = this;
                if (!v56.z.a().booleanValue()) ** GOTO lbl-1000
            }
            v57 = new Object[1];
            v57[0] = var6_4;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)4405135557653524258L, (long)var2_2) == false) {
                this.J = this.B.a(new Object[0]);
            } else lbl-1000:
            // 2 sources

            {
                ((MinecraftClientAccessor)AutoFish.l).callDoItemUse();
                this.F = false;
                this.L.a(new Object[0]);
            }
        }
        --this.J;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = N ^ l;
        long l3 = l2 ^ 0x7DDB39CC4B54L;
        long l4 = l2 ^ 0x18E2A933EED0L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 1.0;
        objectArray2[1] = l3;
        objectArray2[0] = AutoFish.l.player;
        this.M.e(objectArray2);
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-2535642585420030240L, (long)l);
        while (n < 500) {
            block11: {
                block12: {
                    boolean bl;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l4;
                    HitResult hitResult = this.M.a(objectArray3);
                    
                    if (callSite == null) break block11;
                
                    {
                        if (hitResult == null) break block12;
                        bl = hitResult instanceof BlockHitResult;
                    }
                    if (bl) {
                        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                        if (hitResult.getType() == HitResult.Type.BLOCK) {
                            FluidState fluidState = AutoFish.l.level.getFluidState(blockHitResult.getBlockPos());
                            return fluidState.is(FluidTags.WATER);
                        }
                    }
                    return false;
                }
                ++n;
            }
            if (callSite != null) continue;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        block6: {
            block5: {
                long l = N ^ 0x7D6D895750D1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-3704033416321069385L, (long)l);
                
                if (callSite == null) break block5;
            
                {
                    if (!AutoFish.l.options.keyUse.isDown()) break block6;
                }
                this.F = false;
            }
            this.L.a(new Object[0]);
        }
    }

    static {
        N = 36070324738936L;
        Q = new HashMap(13);
        x = new AutoFish();
    }

    private static String b(byte[] byArray) {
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

