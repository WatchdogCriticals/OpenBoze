/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.entity.EntityTypeTest
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.CombinedMaxSelfDmgMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PlaceFullMode;
import dev.boze.client.enums.SilentAltMode2;
import dev.boze.client.enums.StrictMode;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent40;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent62;
import dev.boze.client.gui.components.ClientComponent91;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.mixininterfaces.ILivingEntity;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.systems.modules.combat.PingBypass;
import dev.boze.client.systems.modules.misc.Swing;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState16;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent52
implements MinecraftAccessor,
ClientAccessor2 {
    private final ValueSetting4 a;
    public final ValueSetting9 b;
    public final ValueSetting9 c;
    public final ValueSetting9 d;
    public final ModeOption e;
    public final ToggleOption f;
    private final OptionBase[] g;
    private final AutoCrystal h;
    public final LongState16 i;
    private boolean j;
    private static boolean k;
    private static final long m;
    private static final Map p;

    public ClientComponent52(AutoCrystal autoCrystal, int n, short s, int n2) {
        long l;
        long l2 = l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ m;
        long l3 = l2 ^ 0x71289E55B70L;
        long l4 = l2 ^ 0x552CADE4C904L;
        int n3 = (int)(l4 >>> 32);
        int n4 = (int)(l4 << 32 >>> 48);
        int n5 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x77E684EC154FL;
        this.a = new ValueSetting4("Break", "Break settings\nDelays, ranges, etc.\n");
        this.b = new ValueSetting9("Range", 3.0f, 1.0f, 6.0f, n3, 0.1f, "Break range for breaking visible crystals", (short)n4, this.a, n5);
        this.c = new ValueSetting9("WallsRange", 3.0f, 0.0f, 6.0f, n3, 0.1f, "Break range for breaking crystals through walls", (short)n4, this.a, n5);
        this.d = new ValueSetting9("BreakDelay", 0.0f, 0.0f, 10.0f, n3, 0.05f, "Break delay (in ticks)", (short)n4, this.a, n5);
        this.e = new ModeOption("Inhibit", StrictMode.On, "Avoid unnecessary attacks\n - Off: Don't inhibit attacks, not recommended\n - On: Inhibit attacks\n - Strict: Inhibit attacks, and abandon failed attacks\n", l3, (OptionBase)this.a);
        this.f = new ToggleOption("Fast", false, l5, "Fast break\nIncreases speed by a tiny bit\n", (OptionBase)this.a);
        this.i = new LongState16();
        this.j = false;
        this.h = autoCrystal;
        AutoCrystal autoCrystal2 = autoCrystal;
        this.b.d(new Object[]{() -> {
            boolean bl;
            long l = m ^ 0x70CCF3901F0EL;
            
            bl = ZkmStringPool.a("\u00fd", (Object)autoCrystal.C, (Object)new Object[0], (long)-6144007328807685603L, (long)l) == NCPGrimMode4.NCP;
        
            return bl;
        }});
        AutoCrystal autoCrystal3 = autoCrystal;
        this.c.d(new Object[]{() -> {
            boolean bl;
            long l = m ^ 0x64A0B6507A12L;
            
            bl = ZkmStringPool.a("\u00fd", (Object)autoCrystal.C, (Object)new Object[0], (long)-3485771202666621183L, (long)l) == NCPGrimMode4.NCP;
        
            return bl;
        }});
        this.g = new OptionBase[]{this.a, this.b, this.c, this.d, this.e, this.f};
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.g;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block23: {
            block21: {
                block22: {
                    block20: {
                        block18: {
                            block19: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (var2_2 = ClientComponent52.m ^ var2_2) ^ 30772539235720L;
                                v0 = ZkmStringPool.a("r", (long)1790628093696570256L, (long)var2_2);
                                ZkmStringPool.a("\u00fd", (Object)this.h.ah, (Object)new Object[0], (long)1946933887982722277L, (long)var2_2);
                                var6_4 = v0;
                                
                                v1 = this;
                                if (var6_4 != false) break block18;
                            
                                {
                                    if (!v1.h.N.a().booleanValue()) break block19;
                                    return false;
                                }
                            }
                            v1 = this;
                        }
                        v4 = new Object[1];
                        v4[0] = var4_3;
                        var7_5 = ZkmStringPool.a("\u00fd", (Object)v1, (Object)v4, (long)1862226112568132279L, (long)var2_2);
                        
                        v5 = var7_5;
                        v6 /* !! */  = var6_4;
                        if (var2_2 >= 0L) {
                            if (v6 /* !! */  != false) break block20;
                            if (v5 == null) return false;
                        }
                        ** GOTO lbl40
                    
                        v5 = var7_5;
                    }
                    
                    v6 /* !! */  = (CallSite)false;
lbl40:
                    // 2 sources

                    v8 = v5[v6 /* !! */ ];
                    if (var6_4 != false) break block21;
                
                    {
                        if (v8 != null) break block22;
                        return false;
                    }
                }
                v8 = var7_5[0];
            }
            var8_6 = (EndCrystal)v8;
            
            cfr_temp_0 = ((IEndCrystalEntity)var8_6).getTicksExisted() - this.h.S.a(new Object[0]).floatValue();
            v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
            if (var6_4 != false) return (boolean)v11;
        
            {
                if (v11 < 0) break block23;
            }
            this.h.ah.f = var8_6;
            return true;
        }
        v11 = (float)false;
        return (boolean)v11;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block19: {
            ClientComponent52 clientComponent52;
            Object object;
            long l;
            long l2;
            block20: {
                ClientComponent52 clientComponent522;
                ClientComponent52 clientComponent523;
                float f;
                CallSite callSite;
                long l3;
                long l4;
                block18: {
                    l2 = (Long)objectArray[0];
                    long l5 = l2 = m ^ l2;
                    l = l5 ^ 0x10877B17823EL;
                    l4 = l5 ^ 0x6B799FEDD50L;
                    l3 = l5 ^ 0x56B594EA97EDL;
                    long l6 = l5 ^ 0x7C13DA5F52DAL;
                    callSite = ZkmStringPool.a("r", (long)-4055323398258709263L, (long)l2);
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l6;
                    if (ZkmStringPool.a("\u00fd", (Object)PingBypass.x, (Object)objectArray2, (long)-4207562816395086957L, (long)l2) != false) {
                        return;
                    }
                
                    f = this.d.a(new Object[0]).floatValue() * 50.0f;
                    
                    clientComponent523 = this;
                    if (l2 <= 0L || callSite != false) break block18;
                
                    {
                        if (clientComponent523.h.ah.f == null) break block19;
                    }
                    clientComponent523 = this;
                }
                
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = (double)f;
                objectArray3[0] = l3;
                object = clientComponent523.i.a(objectArray3);
                if (l2 <= 0L || callSite != false) break block20;
            
                {
                    if (!object) break block19;
                    clientComponent522 = this;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = this.h.ah.g;
                objectArray4[1] = this.h.ah.f;
                objectArray4[0] = l4;
                object = ZkmStringPool.a("\u00fd", (Object)clientComponent522, (Object)objectArray4, (long)-4259627232074695068L, (long)l2);
            }
            
            if (!object) break block19;
            this.i.a(new Object[0]);
            clientComponent52 = this;
        
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = this.h.ah.f.position();
            objectArray5[0] = l;
            ZkmStringPool.a("\u00fd", (Object)clientComponent52.h.ae, (Object)objectArray5, (long)-4037268911366005507L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] var1_1) {
        block14: {
            block15: {
                block13: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (var2_2 = ClientComponent52.m ^ var2_2) ^ 30329330586006L;
                    var6_4 = ZkmStringPool.a("r", (long)8117942992367786977L, (long)var2_2);
                    
                    v0 = this.h;
                    if (var6_4 != false) break block13;
                
                    {
                        if (v0.ah.f == null) return null;
                    }
                    v0 = this.h;
                }
                
                v3 = v0.C;
                v4 /* !! */  = var6_4;
                if (var2_2 >= 0L) {
                    if (v4 /* !! */  != false) break block14;
                }
                ** GOTO lbl31
            
                {
                    v4 /* !! */  = (CallSite)false;
lbl31:
                    // 2 sources

                    if (ZkmStringPool.a("\u00fd", (Object)v3, (Object)new Object[v4 /* !! */ ], (long)8277978144966486592L, (long)var2_2) != NCPGrimMode4.NCP) break block15;
                    return this.h.ah.f.position();
                }
            }
            v3 = this.h.C;
        }
        v7 = new Object[2];
        v7[1] = this.h.ah.f.position();
        v7[0] = var4_3;
        var7_5 = ZkmStringPool.a("\u00fd", (Object)v3, (Object)v7, (long)8334907541310378555L, (long)var2_2);
        
        v8 = var7_5;
        if (var6_4 != false) return v8;
        if (v8 == null) return null;
    
        v8 = var7_5;
        return v8;
    }

    public void b(Object[] objectArray) {
        this.j = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        block89: {
            block90: {
                block87: {
                    block88: {
                        block85: {
                            block86: {
                                block83: {
                                    block84: {
                                        block82: {
                                            block80: {
                                                block81: {
                                                    var2_2 = (Long)var1_1[0];
                                                    var5_3 = (EndCrystal)var1_1[1];
                                                    var4_4 = (Entity[])var1_1[2];
                                                    v0 = var2_2 = ClientComponent52.m ^ var2_2;
                                                    var6_5 = v0 ^ 8014496295809L;
                                                    var8_6 = v0 ^ 104479343504878L;
                                                    var10_7 = v0 ^ 135838147421096L;
                                                    var12_8 = v0 ^ 33382591858221L;
                                                    var14_9 = ZkmStringPool.a("r", (long)-6110032532523258526L, (long)var2_2);
                                                    
                                                    v1 /* !! */  = this.j;
                                                    if (var14_9 == false) break block80;
                                                
                                                    {
                                                        if (!v1 /* !! */ ) break block81;
                                                    }
                                                    this.j = false;
                                                    return false;
                                                }
                                                v4 = new Object[1];
                                                v4[0] = var6_5;
                                                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6120320329605860338L, (long)var2_2);
                                            }
                                            
                                            if (var14_9 == false) return v1 /* !! */ ;
                                        
                                            {
                                                if (!v1 /* !! */ ) break block82;
                                            }
                                            v7 = new Object[1];
                                            v7[0] = var8_6;
                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-6122368369906487865L, (long)var2_2);
                                            return false;
                                        }
                                        
                                        if (var5_3 == null) return false;
                                    
                                        var15_10 = BlockPos.containing((Position)var5_3.position()).below();
                                        
                                        v9 = this.h.D.j.a();
                                    
                                        if (v9 && this.h.ah.k != null && var15_10.equals((Object)ZkmStringPool.a("\u00fd", (Object)this.h.ah.k, (long)-6285717110559053562L, (long)var2_2)) && this.h.ah.n < this.h.ah.o && var5_3.tickCount < 5) {
                                            return false;
                                        }
                                        var16_11 = false;
                                        
                                        v19 = new Object[1];
                                        v19[0] = var8_6;
                                        v20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-6122368369906487865L, (long)var2_2);
                                        v21 = var14_9;
                                        if (var2_2 > 0L) {
                                            if (v21 == false) break block83;
                                            if (v20 /* !! */  == false) break block84;
                                        }
                                        ** GOTO lbl106
                                    
                                        var16_11 = true;
                                    }
                                    v23 = new Object[1];
                                    v23[0] = var6_5;
                                    v20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-6120320329605860338L, (long)var2_2);
                                }
                                
                                v21 = var14_9;
lbl106:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v21 == false) break block85;
                                }
                                ** GOTO lbl125
                            
                                {
                                    if (v20 /* !! */  == false) break block86;
                                    return false;
                                }
                            }
                            v26 = new Object[1];
                            v26[0] = var10_7;
                            v20 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-6113266401502442433L, (long)var2_2);
                        }
                        
                        v21 = var14_9;
lbl125:
                        // 2 sources

                        if (var2_2 > 0L) {
                            if (v21 == false) break block87;
                        }
                        ** GOTO lbl160
                    
                        {
                            if (v20 /* !! */  == false) break block88;
                            if (var16_11 == false) return false;
                        }
                        v31 = new Object[2];
                        v31[1] = var12_8;
                        v31[0] = this.h;
                        PacketComponent2.i(v31);
                        return false;
                    }
                    ClientComponent52.l.player.connection.send((Packet)new ServerboundAttackPacket(var5_3.getId()));
                    Swing.D = System.currentTimeMillis();
                    ClientComponent52.l.player.swing(InteractionHand.MAIN_HAND);
                    v32 = new Object[2];
                    v32[1] = var5_3.getId();
                    v32[0] = var15_10;
                    ZkmStringPool.a("\u00fd", (Object)this.h.ah, (Object)v32, (long)-6249651273049705288L, (long)var2_2);
                    v20 /* !! */  = (CallSite)var16_11;
                }
                
                v21 = var14_9;
lbl160:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v21 == false) break block89;
                }
                ** GOTO lbl180
            
                {
                    if (v20 /* !! */  == false) break block90;
                }
                v35 = new Object[2];
                v35[1] = var12_8;
                v35[0] = this.h;
                PacketComponent2.i(v35);
            }
            v20 /* !! */  = (CallSite)this.h.Q.a();
        }
        
        v21 = var14_9;
lbl180:
        // 2 sources

        if (v21 == false) return (boolean)v20 /* !! */ ;
    
        if (v20 /* !! */  != false && var4_4 != null) {
            var17_12 = 1;
            while (var17_12 < var4_4.length) {
                block92: {
                    block93: {
                        block91: {
                            
                            v38 = var4_4[var17_12];
                        
                            {
                                if (v38 == null) break block91;
                            }
                            var19_14 = var4_4[var17_12];
                            
                            v41 = var14_9;
                            if (var2_2 <= 0L) break block92;
                            if (v41 == false) break block93;
                            if (!(var19_14 instanceof LivingEntity)) break block91;
                        
                            var18_13 = (LivingEntity)var19_14;
                            ((ILivingEntity)var18_13).boze$setDamageSyncTime(System.currentTimeMillis());
                        }
                        ++var17_12;
                    }
                    v41 = var14_9;
                }
                if (v41 != false) continue;
            }
        }
        v20 /* !! */  = (CallSite)true;
        return (boolean)v20 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        block70: {
            block71: {
                block67: {
                    block69: {
                        block68: {
                            block65: {
                                block63: {
                                    block64: {
                                        block57: {
                                            block62: {
                                                block61: {
                                                    block60: {
                                                        block59: {
                                                            var2_2 = (Long)var1_1[0];
                                                            var6_3 = (Vec3)var1_1[1];
                                                            var4_4 = (Integer)var1_1[2];
                                                            var5_5 = (Entity[])var1_1[3];
                                                            v0 = var2_2 = ClientComponent52.m ^ var2_2;
                                                            var7_6 = v0 ^ 69782402393382L;
                                                            var9_7 = v0 ^ 113492369466185L;
                                                            var11_8 = v0 ^ 74449885605135L;
                                                            var13_9 = v0 ^ 42198120630410L;
                                                            var15_10 = ZkmStringPool.a("r", (long)-6519825055827046707L, (long)var2_2);
                                                            v1 = new Object[1];
                                                            v1[0] = var7_6;
                                                            v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-6505597910245721431L, (long)var2_2);
                                                            if (var15_10 != false) return (boolean)v2 /* !! */ ;
                                                            {
                                                                catch (Exception v3) {
                                                                    throw ZkmStringPool.a("r", (Object)v3, (long)-6481575799386410514L, (long)var2_2);
                                                                }
                                                            }
                                                            try {
                                                                if (v2 /* !! */  != false) {
                                                                    v4 = new Object[1];
                                                                    v4[0] = var9_7;
                                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-6507769241472015520L, (long)var2_2);
                                                                    v2 /* !! */  = (CallSite)false;
                                                                    return (boolean)v2 /* !! */ ;
                                                                }
                                                            }
                                                            catch (Exception v5) {
                                                                throw ZkmStringPool.a("r", (Object)v5, (long)-6481575799386410514L, (long)var2_2);
                                                            }
                                                            var16_11 = BlockPos.containing((Position)var6_3).below();
                                                            v6 = this.h.D.j.a();
                                                            {
                                                                catch (Exception v7) {
                                                                    throw ZkmStringPool.a("r", (Object)v7, (long)-6481575799386410514L, (long)var2_2);
                                                                }
                                                            }
                                                            if (!v6) break block57;
                                                            if (this.h.ah.k == null) break block57;
                                                            break block59;
                                                            catch (Exception v8) {
                                                                throw ZkmStringPool.a("r", (Object)v8, (long)-6481575799386410514L, (long)var2_2);
                                                            }
                                                        }
                                                        v9 = var16_11.equals((Object)ZkmStringPool.a("\u00fd", (Object)this.h.ah.k, (long)-6457144086495074399L, (long)var2_2));
                                                        break block60;
                                                        catch (Exception v10) {
                                                            throw ZkmStringPool.a("r", (Object)v10, (long)-6481575799386410514L, (long)var2_2);
                                                        }
                                                    }
                                                    if (!v9) break block57;
                                                    break block61;
                                                    catch (Exception v11) {
                                                        throw ZkmStringPool.a("r", (Object)v11, (long)-6481575799386410514L, (long)var2_2);
                                                    }
                                                }
                                                cfr_temp_0 = this.h.ah.n - this.h.ah.o;
                                                v12 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                break block62;
                                                catch (Exception v13) {
                                                    throw ZkmStringPool.a("r", (Object)v13, (long)-6481575799386410514L, (long)var2_2);
                                                }
                                            }
                                            try {
                                                if (v12 < 0) {
                                                    return false;
                                                }
                                                break block57;
                                                catch (Exception v14) {
                                                    throw ZkmStringPool.a("r", (Object)v14, (long)-6481575799386410514L, (long)var2_2);
                                                }
                                            }
                                            catch (Exception v15) {
                                                throw ZkmStringPool.a("r", (Object)v15, (long)-6481575799386410514L, (long)var2_2);
                                            }
                                        }
                                        var17_12 = false;
                                        try {
                                            v16 = new Object[1];
                                            v16[0] = var9_7;
                                            v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v16, (long)-6507769241472015520L, (long)var2_2);
                                            v18 = var15_10;
                                            if (var2_2 > 0L) {
                                                if (v18 != false) break block63;
                                                if (v17 /* !! */  == false) break block64;
                                            }
                                            ** GOTO lbl101
                                        }
                                        catch (Exception v19) {
                                            throw ZkmStringPool.a("r", (Object)v19, (long)-6481575799386410514L, (long)var2_2);
                                        }
                                        var17_12 = true;
                                    }
                                    v20 = new Object[1];
                                    v20[0] = var7_6;
                                    v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-6505597910245721431L, (long)var2_2);
                                }
                                if (var2_2 <= 0L) break block65;
                                v18 = var15_10;
lbl101:
                                // 2 sources

                                if (v18 != false) break block65;
                                {
                                    catch (Exception v21) {
                                        throw ZkmStringPool.a("r", (Object)v21, (long)-6481575799386410514L, (long)var2_2);
                                    }
                                }
                                try {
                                    if (v17 /* !! */  != false) {
                                        return false;
                                    }
                                }
                                catch (Exception v22) {
                                    throw ZkmStringPool.a("r", (Object)v22, (long)-6481575799386410514L, (long)var2_2);
                                }
                                try {
                                    if (var2_2 <= 0L) break block67;
                                    v23 = new Object[1];
                                    v23[0] = var11_8;
                                    v17 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-6517156550339476840L, (long)var2_2);
                                }
                                catch (Exception v24) {
                                    throw ZkmStringPool.a("r", (Object)v24, (long)-6481575799386410514L, (long)var2_2);
                                }
                            }
                            if (var2_2 <= 0L) break block68;
                            if (v17 /* !! */  == false) break block69;
                            {
                                catch (Exception v25) {
                                    throw ZkmStringPool.a("r", (Object)v25, (long)-6481575799386410514L, (long)var2_2);
                                }
                            }
                            v17 /* !! */  = (CallSite)var17_12;
                        }
                        try {
                            if (v17 /* !! */  == false) return false;
                            v26 = new Object[2];
                            v26[1] = var13_9;
                            v26[0] = this.h;
                            PacketComponent2.i(v26);
                            return false;
                            catch (Exception v27) {
                                throw ZkmStringPool.a("r", (Object)v27, (long)-6481575799386410514L, (long)var2_2);
                            }
                        }
                        catch (Exception v28) {
                            throw ZkmStringPool.a("r", (Object)v28, (long)-6481575799386410514L, (long)var2_2);
                        }
                    }
                    try {
                        ClientComponent52.l.player.connection.send((Packet)new ServerboundAttackPacket(var4_4));
                        Swing.D = System.currentTimeMillis();
                        ClientComponent52.l.player.swing(InteractionHand.MAIN_HAND);
                        v29 = new Object[2];
                        v29[1] = var4_4;
                        v29[0] = var16_11;
                        ZkmStringPool.a("\u00fd", (Object)this.h.ah, (Object)v29, (long)-6348950150115231201L, (long)var2_2);
                    }
                    catch (Exception var18_13) {
                        // empty catch block
                    }
                }
                try {
                    v30 = var17_12;
                    v31 = var15_10;
                    if (var2_2 < 0L) ** GOTO lbl178
                    if (v31 != false) break block70;
                    if (!v30) break block71;
                    ** GOTO lbl165
                }
                catch (Exception v32) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v32, (long)-6481575799386410514L, (long)var2_2);
lbl165:
                        // 1 sources

                        v33 = new Object[2];
                        v33[1] = var13_9;
                        v33[0] = this.h;
                        PacketComponent2.i(v33);
                    }
                    catch (Exception v34) {
                        throw ZkmStringPool.a("r", (Object)v34, (long)-6481575799386410514L, (long)var2_2);
                    }
                }
            }
            v30 = this.h.Q.a();
        }
        try {
            v31 = var15_10;
lbl178:
            // 2 sources

            if (v31 != false) return v30;
            if (v30 == false) return true;
            ** GOTO lbl184
        }
        catch (Exception v35) {
            try {
                throw ZkmStringPool.a("r", (Object)v35, (long)-6481575799386410514L, (long)var2_2);
lbl184:
                // 1 sources

                if (var5_5 == null) return true;
            }
            catch (Exception v36) {
                throw ZkmStringPool.a("r", (Object)v36, (long)-6481575799386410514L, (long)var2_2);
            }
        }
        var18_14 = 1;
        do {
            block73: {
                block72: {
                    if (var18_14 >= var5_5.length) return true;
                    try {
                        if (var5_5[var18_14] == null) break block72;
                        ** GOTO lbl197
                    }
                    catch (Exception v37) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v37, (long)-6481575799386410514L, (long)var2_2);
lbl197:
                            // 1 sources

                            v38 = var5_5[var18_14];
                        }
                        catch (Exception v39) {
                            throw ZkmStringPool.a("r", (Object)v39, (long)-6481575799386410514L, (long)var2_2);
                        }
                    }
                    var20_16 = v38;
                    try {
                        v40 = var15_10;
                        if (var2_2 < 0L) continue;
                        if (v40 != false) break block73;
                        if (!(var20_16 instanceof LivingEntity)) break block72;
                    }
                    catch (Exception v41) {
                        throw ZkmStringPool.a("r", (Object)v41, (long)-6481575799386410514L, (long)var2_2);
                    }
                    var19_15 = (LivingEntity)var20_16;
                    ((ILivingEntity)var19_15).boze$setDamageSyncTime(System.currentTimeMillis());
                }
                ++var18_14;
            }
            v40 = var15_10;
        } while (v40 == false);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Entity[] a(Object[] var1_1) {
        block162: {
            block166: {
                block165: {
                    block164: {
                        block163: {
                            block161: {
                                block159: {
                                    block193: {
                                        block194: {
                                            block160: {
                                                block158: {
                                                    block157: {
                                                        block155: {
                                                            block156: {
                                                                var2_2 = (Long)var1_1[0];
                                                                v0 = var2_2 = ClientComponent52.m ^ var2_2;
                                                                var4_3 = v0 ^ 124419023270573L;
                                                                var6_4 = v0 ^ 77866280867617L;
                                                                var8_5 = v0 ^ 103145469070327L;
                                                                var10_6 = v0 ^ 45756764405424L;
                                                                var12_7 = v0 ^ 62313138222878L;
                                                                var14_8 = v0 ^ 66128887327901L;
                                                                var16_9 = v0 ^ 85526785483083L;
                                                                var18_10 = v0 ^ 6422074757701L;
                                                                var20_11 = v0 ^ 44088072102563L;
                                                                var22_12 = v0 ^ 63125923262792L;
                                                                var24_13 = ZkmStringPool.a("r", (long)-5436444419818589477L, (long)var2_2);
                                                                
                                                                v1 = this.h.Q.a().booleanValue();
                                                                if (var24_13 == false) break block155;
                                                                if (v1 == 0) break block156;
                                                            
                                                                v1 = 5;
                                                                break block155;
                                                            }
                                                            v1 = 1;
                                                        }
                                                        var25_14 = new Entity[v1];
                                                        var26_15 = null;
                                                        
                                                        v3 = this.h.Q.a().booleanValue();
                                                        if (var24_13 == false) break block157;
                                                        if (v3 == 0) break block158;
                                                    
                                                        v3 = 4;
                                                    }
                                                    var26_15 = new LivingEntity[v3];
                                                }
                                                v5 = new Object[1];
                                                v5[0] = var16_9;
                                                var27_16 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v5, (long)-5288343230422593004L, (long)var2_2);
                                                
                                                if (var27_16.isEmpty()) {
                                                    return null;
                                                }
                                            
                                                var28_17 = AutoMine.x;
                                                
                                                v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var28_17, (Object)new Object[0], (long)-5461192538025452120L, (long)var2_2);
                                                if (var24_13 == false) break block159;
                                            
                                                {
                                                    if (v7 /* !! */  == false) break block160;
                                                    v12 = new Object[1];
                                                    v12[0] = var18_10;
                                                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var28_17.C, (Object)v12, (long)-5252041164665639796L, (long)var2_2);
                                                    v13 = var24_13;
                                                    if (var2_2 < 0L) ** GOTO lbl102
                                                    if (v13 == false) break block159;
                                                }
                                                if (v7 /* !! */  == false) break block160;
                                                v14 = var28_17;
                                                v15 /* !! */  = (int)var24_13;
                                                if (var2_2 < 0L) break block193;
                                                if (v15 /* !! */  != 0) {
                                                    v16 = new Object[1];
                                                    v16[0] = var20_11;
                                                    var29_18 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v14.C, (Object)v16, (long)-5437278206459898751L, (long)var2_2);
                                                    
                                                    if (var2_2 < 0L) return var25_14;
                                                    if (var29_18 /* !! */  != null) {
                                                        var25_14[0] = var29_18 /* !! */ ;
                                                        return var25_14;
                                                    }
                                                
                                                }
                                                break block194;
                                            }
                                            v14 = var28_17;
                                        }
                                        v15 /* !! */  = 0;
                                    }
                                    v7 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v14, (Object)new Object[v15 /* !! */ ], (long)-5461192538025452120L, (long)var2_2);
                                }
                                
                                v13 = var24_13;
lbl102:
                                // 2 sources

                                if (var2_2 >= 0L) {
                                    if (v13 == false) break block161;
                                }
                                ** GOTO lbl117
                            
                                {
                                    if (v7 /* !! */  == false) break block162;
                                }
                                v7 /* !! */  = (CallSite)var28_17.B.b.a();
                            }
                            
                            if (var2_2 < 0L) break block163;
                            v13 = var24_13;
lbl117:
                            // 2 sources

                            if (v13 == false) break block163;
                        
                            {
                                if (v7 /* !! */  == false) break block162;
                                v23 = var28_17.B;
                                if (var24_13 == false) break block164;
                            }
                            v7 /* !! */  = (CallSite)v23.k.a();
                        }
                        
                        if (v7 /* !! */  == false) break block162;
                        v23 = var28_17.B;
                    
                    }
                    if (v23.u == null || (var29_18 /* !! */  = ClientComponent52.l.level.getBlockState((BlockPos)ZkmStringPool.a("\u00fd", (Object)var28_17.B.u, (long)-5200832855953413228L, (long)var2_2))).getBlock() != Blocks.AIR) break block162;
                    var30_20 = ZkmStringPool.a("\u00fd", (Object)var28_17.B.u, (long)-5200832855953413228L, (long)var2_2).above();
                    var31_21 = new AABB(var30_20);
                    var32_22 = ClientComponent52.l.level.getEntities(EntityTypeTest.forClass(EndCrystal.class), var31_21, (Predicate<EndCrystal>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$findCrystalTarget$0(net.minecraft.world.entity.boss.enderdragon.EndCrystal ), (Lnet/minecraft/world/entity/boss/enderdragon/EndCrystal;)Z)()).stream().findFirst().orElse(null);
                    var33_23 = ClientComponent52.l.level.getEntity(var28_17.B.y);
                    
                    if (var33_23 == null) break block162;
                
                    {
                        v27 = var32_22;
                        if (var24_13 == false) break block165;
                    }
                    if (v27 == null) break block162;
                    v27 = var33_23;
                }
                var34_24 = BlockPos.containing((Position)v27.position());
                
                v28 = var33_23;
                if (var24_13 == false) break block166;
            
                {
                    if (!(v28 instanceof Player)) break block162;
                }
                v28 = var33_23;
            }
            var35_26 = (Player)v28;
            
            v31 = var24_13;
            if (var2_2 >= 0L) {
                if (v31 == false) return var25_14;
            }
            ** GOTO lbl190
        
            {
                v34 = new Object[5];
                v34[4] = var35_26;
                v34[3] = var32_22.position();
                v34[2] = var8_5;
                v34[1] = var34_24;
                v34[0] = ZkmStringPool.a("\u00fd", (Object)var28_17.B.u, (long)-5200832855953413228L, (long)var2_2);
                v31 = ZkmStringPool.a("\u00fd", (Object)var28_17.B, (Object)v34, (long)-5214788817123853403L, (long)var2_2);
lbl190:
                // 2 sources

                if (v31 == false) break block162;
            }
            var25_14[0] = var32_22;
            return var25_14;
        }
        var29_19 = 0.0;
        var31_21 = var27_16.iterator();
        block125: while (true) {
            block192: {
                v35 /* !! */  = var31_21.hasNext();
                while (v35 /* !! */  != 0) {
                    block191: {
                        block195: {
                            block189: {
                                block190: {
                                    block187: {
                                        block186: {
                                            block188: {
                                                block184: {
                                                    block185: {
                                                        block182: {
                                                            block183: {
                                                                block180: {
                                                                    block181: {
                                                                        block174: {
                                                                            block173: {
                                                                                block171: {
                                                                                    block172: {
                                                                                        block169: {
                                                                                            block170: {
                                                                                                block168: {
                                                                                                    block167: {
                                                                                                        var32_22 = (EndCrystal)var31_21.next();
                                                                                                        var33_23 = BlockPos.containing((Position)var32_22.position()).below();
                                                                                                        
                                                                                                        if (this.h.ah.k != null) {
                                                                                                        }
                                                                                                        ** GOTO lbl-1000
                                                                                                    
                                                                                                        {
                                                                                                            v38 = var33_23.equals((Object)ZkmStringPool.a("\u00fd", (Object)this.h.ah.k, (long)-5224819033612192065L, (long)var2_2));
                                                                                                            ** if (var24_13 == false) goto lbl-1000
                                                                                                        }
lbl-1000:
                                                                                                        // 1 sources

                                                                                                        {
                                                                                                            ** if (!v38) goto lbl-1000
lbl-1000:
                                                                                                            // 1 sources

                                                                                                            {
                                                                                                                v38 = 1;
                                                                                                                ** GOTO lbl217
                                                                                                            }
                                                                                                        }
lbl-1000:
                                                                                                        // 1 sources

                                                                                                        {
                                                                                                            break block167;
                                                                                                        }
lbl-1000:
                                                                                                        // 2 sources

                                                                                                        {
                                                                                                            v38 = 0;
                                                                                                        }
                                                                                                    }
                                                                                                    var34_25 = v38;
                                                                                                    
                                                                                                    v35 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var28_17, (Object)new Object[0], (long)-5461192538025452120L, (long)var2_2);
                                                                                                    v39 = var24_13;
                                                                                                    if (var2_2 > 0L) {
                                                                                                        if (v39 == false) break block168;
                                                                                                    }
                                                                                                    ** GOTO lbl240
                                                                                                
                                                                                                    {
                                                                                                        if (v35 /* !! */  == 0) break block169;
                                                                                                    }
                                                                                                    v42 = new Object[1];
                                                                                                    v42[0] = var22_12;
                                                                                                    v35 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var28_17.C, (Object)v42, (long)-5198609674015628507L, (long)var2_2);
                                                                                                }
                                                                                                
                                                                                                if (var2_2 < 0L) break block170;
                                                                                                v39 = var24_13;
lbl240:
                                                                                                // 2 sources

                                                                                                if (v39 == false) break block170;
                                                                                            
                                                                                                {
                                                                                                    if (v35 /* !! */  == 0) break block169;
                                                                                                }
                                                                                                v45 = new Object[2];
                                                                                                v45[1] = var32_22;
                                                                                                v45[0] = var6_4;
                                                                                                v35 /* !! */  = ZkmStringPool.a("\u00fd", (Object)var28_17.C, (Object)v45, (long)-5466157722061183208L, (long)var2_2);
                                                                                            }
                                                                                            
                                                                                            if (var2_2 > 0L) {
                                                                                                if (v35 /* !! */  == 0) break block169;
                                                                                                v35 /* !! */  = var24_13;
                                                                                            }
                                                                                            if (var2_2 < 0L) continue;
                                                                                            if (v35 /* !! */  != 0) continue block125;
                                                                                        
                                                                                        }
                                                                                        v47 = new Object[3];
                                                                                        v47[2] = var12_7;
                                                                                        v47[1] = PlaceFullMode.Break;
                                                                                        v47[0] = ClientComponent52.l.player;
                                                                                        v48 = new Object[5];
                                                                                        v48[4] = ClientComponent91.b;
                                                                                        v48[3] = var4_3;
                                                                                        v48[2] = var32_22.position();
                                                                                        v48[1] = ZkmStringPool.a("\u00fd", (Object)this.h.af, (Object)v47, (long)-5472234880137780083L, (long)var2_2);
                                                                                        v48[0] = ClientComponent52.l.player;
                                                                                        var35_27 = ClientComponent91.a(v48);
                                                                                        
                                                                                        v49 = ClientComponent62.a;
                                                                                        if (var24_13 == false) break block171;
                                                                                        if (v49 == 0) break block172;
                                                                                    
                                                                                        var35_27 = 0.0;
                                                                                    }
                                                                                    v49 = (cfr_temp_0 = var35_27 + 2.0 - (double)(ClientComponent52.l.player.getHealth() + ClientComponent52.l.player.getAbsorptionAmount())) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                }
                                                                                if (v49 >= 0) continue block125;
                                                                                
                                                                                if (this.h.D.m.a() == CombinedMaxSelfDmgMode.Balance) break block173;
                                                                            
                                                                                {
                                                                                    v55 = var35_27;
                                                                                    ** if (var24_13 == false) goto lbl-1000
                                                                                }
lbl-1000:
                                                                                // 1 sources

                                                                                {
                                                                                    if (v55 > (double)this.h.D.n.a(new Object[0]).floatValue() && !var34_25) {
                                                                                        v35 /* !! */  = var24_13;
                                                                                        if (var2_2 < 0L) continue;
                                                                                        if (v35 /* !! */  != 0) continue block125;
                                                                                    } else {
                                                                                        ** GOTO lbl310
                                                                                    }
                                                                                }
lbl-1000:
                                                                                // 1 sources

                                                                                {
                                                                                    break block174;
                                                                                }
                                                                            }
                                                                            v55 = 0.0;
                                                                        }
                                                                        var37_28 = v55;
                                                                        var39_29 = 0.0;
                                                                        var41_30 = 0;
                                                                        var42_31 = ZkmStringPool.a("\u00fd", (Object)this.h.D, (Object)new Object[0], (long)-5393520596441356662L, (long)var2_2).iterator();
                                                                        while (var42_31.hasNext()) {
                                                                            block177: {
                                                                                block178: {
                                                                                    block179: {
                                                                                        block176: {
                                                                                            block175: {
                                                                                                var43_32 = (LivingEntity)var42_31.next();
                                                                                                
                                                                                                v35 /* !! */  = var41_30;
                                                                                                v56 /* !! */  = (CallSite)3;
                                                                                                if (var2_2 < 0L) ** GOTO lbl382
                                                                                                if (var2_2 > 0L && var24_13 != false) {
                                                                                                    if (v35 /* !! */  <= v56 /* !! */ ) break block175;
                                                                                                }
                                                                                                ** GOTO lbl428
                                                                                            
                                                                                                if (var2_2 >= 0L) break;
                                                                                            }
                                                                                            
                                                                                            if (var43_32 != null) break block176;
                                                                                        
                                                                                            if (var2_2 >= 0L) continue;
                                                                                        }
                                                                                        v59 = new Object[3];
                                                                                        v59[2] = var12_7;
                                                                                        v59[1] = PlaceFullMode.Break;
                                                                                        v59[0] = var43_32;
                                                                                        v60 = new Object[5];
                                                                                        v60[4] = ClientComponent91.b;
                                                                                        v60[3] = var4_3;
                                                                                        v60[2] = var32_22.position();
                                                                                        v60[1] = ZkmStringPool.a("\u00fd", (Object)this.h.af, (Object)v59, (long)-5472234880137780083L, (long)var2_2);
                                                                                        v60[0] = var43_32;
                                                                                        var44_33 = ClientComponent91.a(v60);
                                                                                        var37_28 += var44_33;
                                                                                        v61 = new Object[3];
                                                                                        v61[2] = var44_33;
                                                                                        v61[1] = var14_8;
                                                                                        v61[0] = var43_32;
                                                                                        var39_29 += ZkmStringPool.a("\u00fd", (Object)this.h.D, (Object)v61, (long)-5391425586703929687L, (long)var2_2);
                                                                                        
                                                                                        v35 /* !! */  = (int)var24_13;
                                                                                        if (var2_2 <= 0L) break block177;
                                                                                        if (v35 /* !! */  == 0) break block178;
                                                                                    
                                                                                        {
                                                                                            if (!this.h.Q.a().booleanValue()) break block179;
                                                                                        }
                                                                                        var26_15[var41_30] = var43_32;
                                                                                    }
                                                                                    ++var41_30;
                                                                                }
                                                                                v35 /* !! */  = (int)var24_13;
                                                                            }
                                                                            if (var2_2 > 0L) {
                                                                                if (v35 /* !! */  != 0) continue;
                                                                            }
                                                                            ** GOTO lbl381
                                                                        }
                                                                        
                                                                        v35 /* !! */  = var41_30;
lbl381:
                                                                        // 2 sources

                                                                        v56 /* !! */  = var24_13;
lbl382:
                                                                        // 2 sources

                                                                        if (var2_2 > 0L) {
                                                                            if (v56 /* !! */  == false) break block180;
                                                                            if (v35 /* !! */  != 0) break block181;
                                                                        }
                                                                        ** GOTO lbl402
                                                                    
                                                                        if (var2_2 >= 0L) continue block125;
                                                                    }
                                                                    v65 = new Object[3];
                                                                    v65[2] = var37_28;
                                                                    v65[1] = var10_6;
                                                                    v65[0] = var35_27;
                                                                    v35 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)this.h.D, (Object)v65, (long)-5276867486444765142L, (long)var2_2);
                                                                }
                                                                
                                                                v56 /* !! */  = var24_13;
lbl402:
                                                                // 2 sources

                                                                if (var2_2 > 0L) {
                                                                    if (v56 /* !! */  == false) break block182;
                                                                    if (v35 /* !! */  != 0) break block183;
                                                                }
                                                                ** GOTO lbl415
                                                            
                                                                if (var2_2 >= 0L) continue block125;
                                                            }
                                                            v35 /* !! */  = this.h.Q.a().booleanValue();
                                                        }
                                                        
                                                        v56 /* !! */  = var24_13;
lbl415:
                                                        // 2 sources

                                                        if (var2_2 > 0L) {
                                                            if (v56 /* !! */  == false) break block184;
                                                        }
                                                        ** GOTO lbl446
                                                    
                                                        {
                                                            if (v35 /* !! */  == 0) break block185;
                                                        }
                                                        while (true) {
                                                            v69 = var41_30;
                                                            v70 = 3;
lbl428:
                                                            // 2 sources

                                                            
                                                            if (v69 > v70) break;
                                                        
                                                            {
                                                                var26_15[var41_30] = null;
                                                                ++var41_30;
                                                                if (var24_13 != false) {
                                                                    continue;
                                                                }
                                                                break block186;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    v35 /* !! */  = var34_25;
                                                }
                                                
                                                v56 /* !! */  = var24_13;
lbl446:
                                                // 2 sources

                                                if (v56 /* !! */  == false) break block187;
                                            
                                                {
                                                    if (v35 /* !! */  != 0) break block186;
                                                    cfr_temp_1 = var37_28 - var39_29 / (double)var41_30;
                                                    v35 /* !! */  = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                    v76 = var24_13;
                                                    if (var2_2 < 0L) ** GOTO lbl467
                                                    if (v76 == false) break block188;
                                                }
                                                if (v35 /* !! */  < 0) continue block125;
                                                v35 /* !! */  = var37_28 == var35_27 ? 0 : (var37_28 < var35_27 ? -1 : 1);
                                            }
                                            
                                            v76 = var24_13;
lbl467:
                                            // 2 sources

                                            if (var2_2 >= 0L) {
                                                if (v76 == false) break block187;
                                            }
                                            ** GOTO lbl485
                                        
                                            {
                                                if (v35 /* !! */  >= 0) break block186;
                                            }
                                            v35 /* !! */  = (int)var24_13;
                                            if (var2_2 <= 0L) continue;
                                            if (v35 /* !! */  != 0) continue block125;
                                        }
                                        v35 /* !! */  = var37_28 == var29_19 ? 0 : (var37_28 > var29_19 ? 1 : -1);
                                    }
                                    
                                    v76 = var24_13;
lbl485:
                                    // 2 sources

                                    if (v76 == false) break block189;
                                
                                    {
                                        if (v35 /* !! */  > 0) break block190;
                                        cfr_temp_2 = var29_19 - 0.0;
                                        v35 /* !! */  = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        if (var2_2 < 0L || var24_13 == false) break block189;
                                    }
                                    if (v35 /* !! */  != 0) break block195;
                                }
                                var29_19 = var37_28;
                                var25_14[0] = var32_22;
                                v35 /* !! */  = (int)this.h.Q.a().booleanValue();
                            }
                            
                            if (var2_2 < 0L) break block191;
                            if (v35 /* !! */  != 0) {
                                System.arraycopy(var26_15, 0, var25_14, 1, 4);
                            }
                        
                        }
                        v35 /* !! */  = (int)var24_13;
                    }
                    if (var2_2 < 0L) {
                        continue;
                    }
                    break block192;
                }
                return var25_14;
            }
            if (v35 /* !! */  == 0) ** break;
        }
        return var25_14;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public List a(Object[] var1_1) {
        var2_2 = (Long)var1_1[0];
        var4_3 = (var2_2 = ClientComponent52.m ^ var2_2) ^ 7474475829560L;
        var7_4 = new ArrayList<EndCrystal>();
        var8_5 = ClientComponent52.l.level.entitiesForRendering().iterator();
        var6_6 = ZkmStringPool.a("r", (long)-2010082120563585197L, (long)var2_2);
        block4: while (true) {
            v0 /* !! */  = var8_5.hasNext();
            while (v0 /* !! */ ) {
                block9: {
                    block10: {
                        block11: {
                            block7: {
                                block8: {
                                    var9_7 = (Entity)var8_5.next();
                                    
                                    v0 /* !! */  = var9_7 instanceof EndCrystal;
                                    v1 = var6_6;
                                    if (var2_2 > 0L) {
                                        if (v1 != false) break block7;
                                        if (v0 /* !! */ ) break block8;
                                    }
                                    ** GOTO lbl33
                                
                                    if (var2_2 > 0L) continue block4;
                                }
                                v3 = new Object[2];
                                v3[1] = (EndCrystal)var9_7;
                                v3[0] = var4_3;
                                v0 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-1909563251521938978L, (long)var2_2);
                            }
                            
                            if (var2_2 <= 0L) break block9;
                            v1 = var6_6;
lbl33:
                            // 2 sources

                            if (v1 != false) break block10;
                            if (v0 /* !! */ ) break block11;
                        
                            if (var2_2 > 0L) continue block4;
                        }
                        var7_4.add((EndCrystal)var9_7);
                    }
                    v0 /* !! */  = var6_6;
                }
                if (var2_2 < 0L) continue;
                if (v0 /* !! */ ) break block4;
                continue block4;
            }
            break;
        }
        return var7_4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (EndCrystal)var1_1[1];
                        var5_4 = (var2_2 = ClientComponent52.m ^ var2_2) ^ 44973471463442L;
                        var7_5 = ZkmStringPool.a("r", (long)6695038236769007520L, (long)var2_2);
                        
                        v0 = this;
                        if (var7_5 != false) break block25;
                    
                        {
                            v3 = new Object[3];
                            v3[2] = ClientComponent52.l.player.position();
                            v3[1] = var5_4;
                            v3[0] = var4_3.position();
                            if (ZkmStringPool.a("\u00fd", (Object)v0.h.C, (Object)v3, (long)6864112446408491729L, (long)var2_2) != false) break block26;
                            return false;
                        }
                    }
                    v0 = this;
                }
                
                if (v0.e.a() == StrictMode.Off) return (boolean)1;
            
                {
                    v7 = ((IEndCrystalEntity)var4_3).isAbandoned();
                    v8 /* !! */  = var7_5;
                    if (var2_2 < 0L) ** GOTO lbl48
                    if (v8 /* !! */  != false) break block27;
                    if (v7 == 0) break block28;
                    return false;
                }
            }
            v7 = ((IEndCrystalEntity)var4_3).getHitsSinceLastAttack();
        }
        
        v8 /* !! */  = var7_5;
lbl48:
        // 2 sources

        if (var2_2 >= 0L) {
            if (v8 /* !! */  != false) return (boolean)v7;
        }
        ** GOTO lbl64
    
        {
            v8 /* !! */  = (CallSite)this.h.R.a(new Object[0]);
lbl64:
            // 2 sources

            if (v7 <= v8 /* !! */ ) return (boolean)1;
            cfr_temp_0 = (double)(System.currentTimeMillis() - ((IEndCrystalEntity)var4_3).getLastAttackTime()) - ZkmStringPool.a("r", (Object)new Object[0], (long)6902912293532158634L, (long)var2_2).c.a;
            v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            if (var7_5 != false) return (boolean)v7;
        }
        if (v7 >= 0) return (boolean)1;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        block29: {
            block28: {
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                var2_2 = (Long)var1_1[0];
                                v0 = var2_2 = ClientComponent52.m ^ var2_2;
                                var4_3 = v0 ^ 126244030462951L;
                                var6_4 = v0 ^ 137839427393169L;
                                var8_5 = v0 ^ 65719319396268L;
                                var10_6 = v0 ^ 74345675257029L;
                                var12_7 = ZkmStringPool.a("r", (long)-646616841599542193L, (long)var2_2);
                                
                                v1 = this.h.C.k.a();
                                if (var12_7 != false) break block24;
                            
                                {
                                    if (v1) break block25;
                                    return false;
                                }
                            }
                            v1 = ClientComponent52.l.player.hasEffect(MobEffects.WEAKNESS);
                        }
                        
                        if (var12_7 != false) break block26;
                    
                        {
                            if (v1) break block27;
                            v8 = new Object[1];
                            v8[0] = var4_3;
                            ** if (PacketComponent2.c((Object[])v8).is((TagKey)ItemTags.SPEARS)) goto lbl44
                        }
lbl43:
                        // 1 sources

                        return false;
                    }
                    v9 = new Object[1];
                    v9[0] = var4_3;
                    v1 = PacketComponent2.c(v9).is(ItemTags.SWORDS);
                }
                
                if (var12_7 != false) return v1;
                if (!v1) break block28;
                return false;
            
            }
            
            if (this.h.C.j.a() == SilentAltMode2.Off) {
                return false;
            }
        
            v12 = new Object[3];
            v12[2] = (SilentAltMode2)this.h.C.j.a();
            v12[1] = ClientComponent40.b;
            v12[0] = var10_6;
            var13_8 = ClientComponent118.a(v12);
            
            if (var13_8 != -1) break block29;
        
            v14 = new Object[3];
            v14[2] = ((SilentAltMode2)this.h.C.j.a()).swapMode;
            v14[1] = (Function<ItemStack, Float>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Ljava/lang/Float;)();
            v14[0] = var8_5;
            var13_8 = ClientComponent118.h(v14);
        }
        v15 = new Object[5];
        v15[4] = var6_4;
        v15[3] = var13_8;
        v15[2] = (SilentAltMode2)this.h.C.j.a();
        v15[1] = 26;
        v15[0] = this.h;
        return PacketComponent2.e(v15);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        String string;
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        block12: {
            block13: {
                l3 = (Long)objectArray[0];
                long l4 = l3 = m ^ l3;
                long l5 = l4 ^ 0x565FCC36F5A1L;
                l2 = l4 ^ 0x32FDE9ED75C8L;
                l = l4 ^ 0xFF88DFCDBB2L;
                callSite2 = ZkmStringPool.a("r", (long)4132050134065577729L, (long)l3);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                bl = PacketComponent2.c(objectArray2).is(ItemTags.SPEARS);
                if (callSite2 == false) break block12;
            
                {
                    if (bl) break block13;
                    return false;
                }
            }
            bl = k;
        }
        
        if (callSite2 == false) return bl;
    
        {
            if (bl) return true;
        }
        k = true;
        Object[] objectArray3 = new Object[]{};
        String string2 = "Can't attack crystals fast enough while holding a spear";
        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)this.h, (long)4069883348960209435L, (long)l3);
        
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = objectArray3;
        objectArray4[2] = string2;
        objectArray4[1] = callSite3;
        objectArray4[0] = l2;
        ChatImpl.g(objectArray4);
        callSite = ZkmStringPool.a("\u00fd", (Object)this.h, (long)4069883348960209435L, (long)l3);
        string = this.h.C.k.a() != false ? "No weapon found to swap to while holding the spear" : "Enable AntiWeakness to auto-swap to a weapon for this";
    
        objectArray3 = new Object[]{};
        string2 = string;
        callSite3 = callSite;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray3;
        objectArray5[2] = string2;
        objectArray5[1] = callSite3;
        objectArray5[0] = l;
        ChatImpl.d(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = l = m ^ l;
                long l3 = l2 ^ 0x66A09BEB01A2L;
                long l4 = l2 ^ 0x57480820213CL;
                callSite = ZkmStringPool.a("r", (long)8178116313376831272L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8091125217330191846L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = (double)((float)this.h.C.m.a(new Object[0]).intValue() * 50.0f * this.h.ah.b);
                objectArray3[0] = l4;
                object = ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)8235965253113898794L, (long)l))).d.c.a(objectArray3);
            }
            
            if (callSite == false) return (boolean)object;
            if (object != false) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        SilentAltMode2 silentAltMode2;
        Object object;
        long l;
        block14: {
            CallSite callSite;
            block12: {
                block13: {
                    l = (Long)objectArray[0];
                    l = m ^ l;
                    callSite = ZkmStringPool.a("r", (long)-4532965237191506111L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)this.h.C, (Object)new Object[0], (long)-4374887394764055576L, (long)l);
                    if (callSite == false) break block12;
                
                    {
                        if (object == NCPGrimMode4.NCP) break block13;
                        return false;
                    }
                }
                object = this.h.C.j.a();
            }
            
            silentAltMode2 = SilentAltMode2.Normal;
            if (l < 0L || callSite == false) break block14;
        
            {
                if (object == silentAltMode2) return true;
            }
            object = this.h.C.j.a();
            silentAltMode2 = SilentAltMode2.Silent;
        }
        
        if (object != silentAltMode2) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                long l2 = (l = m ^ l) ^ 0xA6F1C38072DL;
                callSite = ZkmStringPool.a("r", (long)8639863315938155695L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8558562552000863081L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = this.h.C.m.a(new Object[0]);
            }
            
            if (callSite != false) return (boolean)object;
            if (object <= 0) break block8;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private static /* synthetic */ boolean lambda$findCrystalTarget$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        m = 83527170109899L;
        p = new HashMap(13);
        k = false;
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

