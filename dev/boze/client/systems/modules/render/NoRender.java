/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.NarratorStatus
 *  net.minecraft.client.OptionInstance
 *  net.minecraft.client.gui.components.LerpingBossEvent
 *  net.minecraft.client.particle.Particle
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.network.protocol.game.ClientboundAddEntityPacket
 *  net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.decoration.ItemFrame
 *  net.minecraft.world.entity.item.ItemEntity
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.FireLiquidMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.PlayersLivingMode;
import dev.boze.client.enums.VanillaAllMode;
import dev.boze.client.gui.GuiHelper2;
import dev.boze.client.gui.components.BlockComponent3;
import dev.boze.client.gui.components.BlockComponent4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.EntityComponent1;
import dev.boze.client.gui.components.ItemComponent2;
import dev.boze.client.gui.components.ParticleComponent1;
import dev.boze.client.gui.components.TextComponent1;
import dev.boze.client.settings.OptionBaseSubclass4;
import dev.boze.client.settings.ParticleListOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.ClientData3;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.IntState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState13;
import dev.boze.client.utils.state.ModuleState23;
import dev.boze.client.utils.state.ModuleState27;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.NarratorStatus;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NoRender
extends Module {
    public static final NoRender x;
    private final BlockComponent3 y;
    private final ItemComponent2 z;
    private final BlockComponent4 A;
    private final OptionBaseSubclass4 B;
    private final TextComponent1 C;
    private final ParticleComponent1 D;
    private final ParticleListOption E;
    public final EntityComponent1 F;
    private static final long G;
    private static final Map J;
    private static final long K;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-8718530090223075990L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8753126110406201573L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.y.a.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static int a(Object[] objectArray) {
        Object object;
        block11: {
            CallSite callSite;
            long l;
            block10: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)7708655199398858897L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7745501076557349600L, (long)l);
                if (callSite != false) break block10;
            
                {
                    if (object == false) break block11;
                }
                object = NoRender.x.y.f.a();
            }
            
            if (callSite != false) return (int)object;
        
            {
                if (object == false) break block11;
            }
            object = NoRender.x.y.g.a(new Object[0]);
            return (int)object;
        }
        object = -1;
        return (int)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        NoRender noRender;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-683522449001993651L, (long)l);
            
            noRender = x;
            if (callSite == false) break block7;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)noRender, (Object)new Object[0], (long)-697272826619043889L, (long)l) == false) return false;
            }
            noRender = x;
        }
        
        if (noRender.z.a.a() == VanillaAllMode.Off) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        NoRender noRender;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3391836537574937978L, (long)l);
            
            noRender = x;
            if (callSite != false) break block7;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)noRender, (Object)new Object[0], (long)-3356607114358294281L, (long)l) == false) return false;
            }
            noRender = x;
        }
        
        if (noRender.z.a.a() != VanillaAllMode.All) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-6746740530744361328L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-6732975170116547822L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.c.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean e(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)5765961675885193839L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)5873791942279526430L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.e.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean f(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)4802211294703401167L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)4837930895842372286L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.h.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean g(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-792428379736692274L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-733572801105568692L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.n.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean h(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-7259588584562040533L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7293602016624200870L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.o.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean i(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-3728832931239053781L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3618731316724374438L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.p.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean j(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-8415634778860424866L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8452550616439217361L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.k.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean k(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-1154349607898696908L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1212729581124204874L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.l.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean v(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)8046684690054649280L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7938922731292084145L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.i.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean w(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                int n = (Integer)objectArray[0];
                int n2 = (Integer)objectArray[1];
                int n3 = (Integer)objectArray[2];
                l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ G;
                callSite = ZkmStringPool.a("r", (long)7735094120365275030L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7749000491068572180L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.j.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean x(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)7281362443947089767L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7245079787980344598L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.q.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean q(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                Holder holder = (Holder)objectArray[1];
                long l2 = (l = G ^ l) ^ 0x3D46BCFA78CL;
                callSite = ZkmStringPool.a("r", (long)-1491299023902001277L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1469089875754827263L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = holder;
                object = ZkmStringPool.a("\u00fd", (Object)NoRender.x.z, (Object)objectArray2, (long)-1619885741935225055L, (long)l);
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean y(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)7371170893407500933L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7393434104528457479L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.d.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean z(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)8934250552449017650L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)8875957631850795696L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.z.v.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean A(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)3536102246476172153L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)3500963206532438280L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.a.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean B(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-1980773925122040087L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1943925963045286760L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.b.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean C(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)6197114094282181326L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)6256057977324470092L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.c.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean D(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)7764974638819905961L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)7657687775969231832L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.d.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean E(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-3555411584120671037L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3517437483546188110L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.j.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean F(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)3209077339485499462L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)3195734036767311300L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.k.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean G(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)2584210635058773778L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)2525846608916712080L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.l.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean H(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-4361480694009421898L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-4347801507690321356L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.A.m.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean I(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)767460869720338637L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)802125234387362492L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.C.d.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean J(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)2434705664878771463L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)2384838649554864261L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.C.o.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static PlayersLivingMode a(Object[] objectArray) {
        PlayersLivingMode playersLivingMode;
        block6: {
            NoRender noRender;
            block5: {
                long l = (Long)objectArray[0];
                l = G ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8637935294579190575L, (long)l);
                
                noRender = x;
                if (callSite == false) break block5;
            
                {
                    if (ZkmStringPool.a("\u00fd", (Object)noRender, (Object)new Object[0], (long)-8588775263236415149L, (long)l) == false) break block6;
                }
                noRender = x;
            }
            playersLivingMode = (PlayersLivingMode)noRender.C.e.a();
            return playersLivingMode;
        }
        playersLivingMode = PlayersLivingMode.Off;
        return playersLivingMode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean K(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-578502163058422381L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-684663245475946526L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.C.g.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean t(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                EquipmentSlot equipmentSlot = (EquipmentSlot)objectArray[1];
                long l2 = (l = G ^ l) ^ 0x7C551245E131L;
                callSite = ZkmStringPool.a("r", (long)-7410716546272664756L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7448688052903956163L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = equipmentSlot;
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)NoRender.x.C, (Object)objectArray2, (long)-7481185183132679691L, (long)l);
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean L(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-8620582487824444269L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8607258374957391599L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.C.n.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean M(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-7462765209490628091L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7356128983146909580L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.F.a.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean N(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-7046002320562765063L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-6996628159312775301L, (long)l);
                if (callSite == false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.F.b.a();
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean O(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)-3348259132567802909L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3454347561653044846L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.F.g.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean P(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                l = (Long)objectArray[0];
                l = G ^ l;
                callSite = ZkmStringPool.a("r", (long)5064477056023936035L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)5174506445883076178L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                object = NoRender.x.F.f.a();
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean u(Object[] objectArray) {
        Object object;
        block14: {
            boolean bl;
            ParticleOptions particleOptions = (ParticleOptions)objectArray[0];
            long l = (Long)objectArray[1];
            l = G ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6809094080346686128L, (long)l);
            
            object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)6822860009922787122L, (long)l);
            if (callSite == false) return (boolean)object;
        
            {
                if (object == false) break block14;
                bl = NoRender.x.D.e.a();
            }
            if (bl) {
                boolean bl2;
                ParticleType particleType = particleOptions.getType();
                
                bl2 = NoRender.x.E.a(new Object[0]).contains(particleType);
            
                {
                    if (!bl2) break block14;
                    return true;
                }
            }
        }
        object = false;
        return (boolean)object;
    }

    private NoRender() {
        long l = G ^ 0x153D126F83BL;
        long l2 = l ^ 0x7B475355F694L;
        super("NoRender", "Removes specified things from rendering", HudGraphMode.Render, l2);
        this.y = new BlockComponent3();
        this.z = new ItemComponent2();
        this.A = new BlockComponent4();
        this.B = new OptionBaseSubclass4("BlockEntities", "Don't render these block entities");
        this.C = new TextComponent1();
        this.D = new ParticleComponent1();
        this.E = new ParticleListOption("Particles", "Don't render these particles");
        this.F = new EntityComponent1();
        this.A.m.f(new Object[]{bl -> {
            block6: {
                NoRender noRender;
                long l;
                long l2;
                block5: {
                    l2 = G ^ 0x34B60324D373L;
                    l = l2 ^ 0x39290976AC34L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1900155904799393424L, (long)l2);
                    
                    noRender = this;
                    if (callSite == false) break block5;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)noRender, (Object)new Object[0], (long)1913990536734192402L, (long)l2) == false) break block6;
                    }
                    noRender = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)noRender, (Object)objectArray, (long)1928069070409759623L, (long)l2);
            }
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            NoRender noRender;
            long l;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                l = l2 ^ 0x31C4B4E24FF2L;
                CallSite callSite = ZkmStringPool.a("r", (long)-518198095076621659L, (long)l2);
                
                noRender = this;
                if (callSite != false) break block5;
            
                {
                    if (!noRender.A.m.a().booleanValue()) break block6;
                }
                noRender = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            ZkmStringPool.a("\u00fd", (Object)noRender, (Object)objectArray2, (long)-502177235333801919L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block6: {
            NoRender noRender;
            long l;
            long l2;
            block5: {
                l2 = G ^ 0x7952F5B8CEE3L;
                l = l2 ^ 0x74CDFFEAB1A4L;
                CallSite callSite = ZkmStringPool.a("r", (long)562660088996813568L, (long)l2);
                
                noRender = this;
                if (callSite == false) break block5;
            
                {
                    if (!noRender.A.m.a().booleanValue()) break block6;
                }
                noRender = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)noRender, (Object)objectArray, (long)527393389577823767L, (long)l2);
        }
    }

    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = G ^ l) ^ 0x51D20ADCB35FL;
        
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        if (ClientComponent80.a(objectArray2)) {
            NoRender.l.levelExtractor.allChanged();
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean Q(Object[] var0) {
        block26: {
            block27: {
                block28: {
                    block25: {
                        var2_1 = (Long)var0[0];
                        var1_2 = (Entity)var0[1];
                        v0 = var2_1 = NoRender.G ^ var2_1;
                        var4_3 = v0 ^ 118735050920494L;
                        var6_4 = v0 ^ 29861359297657L;
                        var8_5 = ZkmStringPool.a("r", (long)-718394059484984212L, (long)var2_1);
                        
                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)NoRender.x, (Object)new Object[0], (long)-612232992133358051L, (long)var2_1);
                        if (var8_5 != false) break block25;
                    
                        {
                            if (v1 /* !! */  == false) break block26;
                        }
                        v4 = new Object[2];
                        v4[1] = var6_4;
                        v4[0] = var1_2;
                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)NoRender.x.y, (Object)v4, (long)-863805953402057544L, (long)var2_1);
                    }
                    
                    if (var8_5 != false) return (boolean)v1 /* !! */ ;
                
                    {
                        if (v1 /* !! */  != false) break block27;
                        v11 = new Object[2];
                        v11[1] = var4_3;
                        v11[0] = var1_2;
                        if (ZkmStringPool.a("\u00fd", (Object)NoRender.x.C, (Object)v11, (long)-716430700465798109L, (long)var2_1) != false) break block27;
                    }
                    v1 /* !! */  = (CallSite)(var1_2 instanceof ItemFrame);
                    v12 = var8_5;
                    if (var2_1 <= 0L) ** GOTO lbl60
                    if (v12 != false) break block28;
                    if (v1 /* !! */  == false) break block26;
                    v1 /* !! */  = (CallSite)NoRender.x.A.i.a();
                }
                
                v12 = var8_5;
lbl60:
                // 2 sources

                if (v12 != false) return (boolean)v1 /* !! */ ;
                if (v1 /* !! */  == false) break block26;
            
            }
            v1 /* !! */  = (CallSite)true;
            return (boolean)v1 /* !! */ ;
        }
        v1 /* !! */  = (CallSite)false;
        return (boolean)v1 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean R(Object[] objectArray) {
        Object object;
        block8: {
            CallSite callSite;
            long l;
            block7: {
                Entity entity = (Entity)objectArray[0];
                l = (Long)objectArray[1];
                long l2 = (l = G ^ l) ^ 0x97D3F9C4CCAL;
                callSite = ZkmStringPool.a("r", (long)533379103808453901L, (long)l);
                
                object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)495915232747990908L, (long)l);
                if (callSite != false) break block7;
            
                {
                    if (object == false) break block8;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l2;
                objectArray2[0] = entity;
                object = ZkmStringPool.a("\u00fd", (Object)NoRender.x.C, (Object)objectArray2, (long)411284819539140069L, (long)l);
            }
            
            if (callSite != false) return (boolean)object;
            if (object == false) break block8;
        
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
    public static boolean S(Object[] objectArray) {
        Object object;
        block15: {
            block16: {
                CallSite callSite;
                long l;
                long l2;
                Particle particle;
                block14: {
                    particle = (Particle)objectArray[0];
                    l2 = (Long)objectArray[1];
                    long l3 = l2 = G ^ l2;
                    l = l3 ^ 0x276490145B76L;
                    long l4 = l3 ^ 0x532544A7A9EFL;
                    callSite = ZkmStringPool.a("r", (long)-2016804305897808279L, (long)l2);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1907848294671594472L, (long)l2);
                    if (callSite != false) break block14;
                
                    {
                        if (object == false) break block15;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l4;
                    objectArray2[0] = particle;
                    object = ZkmStringPool.a("\u00fd", (Object)NoRender.x.y, (Object)objectArray2, (long)-1838211035855170907L, (long)l2);
                }
                
                if (callSite != false) return (boolean)object;
            
                {
                    if (object != false) break block16;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = particle;
                    objectArray3[0] = l;
                    if (ZkmStringPool.a("\u00fd", (Object)NoRender.x.D, (Object)objectArray3, (long)-1825179969510261547L, (long)l2) == false) break block15;
                }
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
        block40: {
            var2_2 = NoRender.G ^ 69822447269380L;
            var4_3 = var2_2 ^ 121075638515071L;
            var9_4 = var1_1.c;
            var6_5 = ZkmStringPool.a("r", (long)9115283758347846676L, (long)var2_2);
            
            if (!(var9_4 instanceof ClientboundAddEntityPacket)) ** break block39
        
            var7_6 = (ClientboundAddEntityPacket)var9_4;
            
            v1 = var7_6;
        
            {
                if (ZkmStringPool.a("\u00fd", (Object)v1, (long)9088960929786108165L, (long)var2_2) != EntityTypes.WARDEN) ** break block39
                v8 = this.C.a.a();
            }
            if (!v8) ** GOTO lbl-1000
            v9 = this.C.b.a();
            if (v9) {
                var1_1.a(new Object[0]);
            } else lbl-1000:
            // 4 sources

            {
                var9_4 = var1_1.c;
                
                v10 = var9_4 instanceof ClientboundRemoveEntitiesPacket;
            
                if (v10) {
                    var8_7 = (ClientboundRemoveEntitiesPacket)var9_4;
                    
                    v12 = this.C.q.a(new Object[0]);
                
                    {
                        if (v12 <= 0) break block40;
                    }
                    v15 = new Object[1];
                    v15[0] = var4_3;
                    v16 = ClientComponent80.a(v15);
                    if (v16) {
                        var9_4 = ZkmStringPool.a("\u00fd", (Object)var8_7, (long)8948151566831822969L, (long)var2_2).iterator();
                        while (var9_4.hasNext()) {
                            var10_8 = (Integer)var9_4.next();
                            var11_9 = NoRender.l.level.getEntity(var10_8.intValue());
                            
                            if (var11_9 == null) continue;
                        
                            
                            
                            if (!(var11_9 instanceof ItemEntity)) continue;
                        
                            var1_1.a(new Object[0]);
                            this.C.z.put(var8_7, System.currentTimeMillis());
                        
                        }
                    }
                }
            }
        }
        
        if (ZkmStringPool.a("r", (long)9035486772784703212L, (long)var2_2) == false) return;
        ZkmStringPool.a("r", (int)(++var6_5), (long)8964553714693102124L, (long)var2_2);
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        block5: {
            long l = G ^ 0x2D320C45D98CL;
            CallSite callSite = ZkmStringPool.a("r", (long)1198428359555337327L, (long)l);
            
            if (callSite == false) return;
        
            if (clientComponent5.a(new Object[0]) != NCPGrimMode4.NCP) break block5;
            return;
        }
        this.C.z.entrySet().removeIf(entry -> {
            long l;
            block4: {
                block5: {
                    long l2 = G ^ 0x28D9D1CA5236L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7327944756941103066L, (long)l2);
                    try {
                        long l3 = System.currentTimeMillis() - (Long)entry.getValue() - (long)(this.C.q.a(new Object[0]) * (int)K);
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (callSite != false) break block4;
                        if (l <= 0) break block5;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-7293961093712709699L, (long)l2);
                    }
                    try {
                        ZkmStringPool.a("\u00fd", (Object)((ClientboundRemoveEntitiesPacket)entry.getKey()), (Object)NoRender.l.player.connection, (long)-7430236130317548593L, (long)l2);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    return true;
                }
                l = 0;
            }
            return (boolean)l;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState27 moduleState27) {
        block12: {
            long l;
            long l2;
            block13: {
                NoRender noRender;
                l2 = G ^ 0x2570EF4A8157L;
                l = l2 ^ 0x591A96666F7DL;
                CallSite callSite = ZkmStringPool.a("r", (long)5222667573442876596L, (long)l2);
                
                if (callSite == false) break block12;
            
                {
                    if (moduleState27.d != FireLiquidMode.Liquid) break block13;
                    noRender = this;
                }
                if (noRender.A.m.a().booleanValue()) {
                    moduleState27.a(new Object[0]);
                    return;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = moduleState27;
            ZkmStringPool.a("\u00fd", (Object)this.z, (Object)objectArray, (long)5371033917953342142L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState23 var1_1) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block22: {
                                    var2_2 = NoRender.G ^ 135837048364484L;
                                    var4_3 = ZkmStringPool.a("r", (long)1507011009658406951L, (long)var2_2);
                                    
                                    v0 = this.A.e.a();
                                    if (var4_3 == false) break block22;
                                
                                    {
                                        if (v0) break block23;
                                    }
                                    v0 = this.A.f.a();
                                }
                                
                                if (var4_3 == false) break block24;
                            
                                {
                                    if (v0 == false) return;
                                }
                                v0 = this.B.a(new Object[0]).contains(var1_1.d.blockEntityType);
                            }
                            if (v0 == false) return;
                        }
                        var5_4 = NoRender.l.player.distanceToSqr((double)var1_1.d.blockPos.getX() + 0.5, (double)var1_1.d.blockPos.getY() + 0.5, (double)var1_1.d.blockPos.getZ() + 0.5);
                        var7_5 = this.A.g.a(new Object[0]) * this.A.g.a(new Object[0]);
                        
                        v5 = var5_4 == var7_5 ? 0 : (var5_4 < var7_5 ? -1 : 1);
                        if (var4_3 == false) break block25;
                        if (v5 > 0) break block26;
                    
                        v5 = (double)true;
                        break block25;
                    }
                    v5 = (double)false;
                }
                var9_6 = v5;
                
                v7 = this.A.h.a();
                if (var4_3 == false) break block27;
            
                {
                    if (!v7) break block28;
                    if (var9_6 != false) return;
                    ** GOTO lbl63
                }
            }
            v7 = var9_6;
        }
        
        if (v7 == false) return;
lbl63:
        // 2 sources

        var1_1.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(GuiHelper2 guiHelper2) {
        boolean bl;
        long l;
        block15: {
            block16: {
                CallSite callSite;
                block14: {
                    l = G ^ 0x702221F23474L;
                    callSite = ZkmStringPool.a("r", (long)-190856327273438825L, (long)l);
                    
                    bl = this.z.f.a();
                    if (callSite == false) break block14;
                    if (!bl) {
                        return;
                    }
                
                    bl = this.z.g.a();
                }
                
                if (callSite == false) break block15;
            
                {
                    if (!bl) break block16;
                }
                guiHelper2.c = ZkmStringPool.a("r", (Object)"", (long)-137767606851360534L, (long)l);
                return;
            }
            bl = ItemComponent2.b.isEmpty();
        }
        if (bl) {
            return;
        }
        LerpingBossEvent lerpingBossEvent = guiHelper2.b;
        Integer n = (Integer)ItemComponent2.b.get(lerpingBossEvent);
        
        ItemComponent2.b.remove(lerpingBossEvent);
        if (n == null) return;
    
        {
            if (this.z.g.a() != false) return;
        }
        guiHelper2.c = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)guiHelper2.c, (long)-32249103306821689L, (long)l), (Object)(" (" + n + ")"), (long)-115888463093251147L, (long)l);
    }

    @EventHandler
    private void a(IntState intState) {
        long l = G ^ 0x63CD2F0AB0CBL;
        
        if (this.z.g.a().booleanValue()) {
            intState.b = 0;
        }
    
    }

    @EventHandler
    private void a(ClientData3 clientData3) {
        HashMap hashMap;
        long l = G ^ 0x47001A4450D2L;
        
        if (!this.z.f.a().booleanValue()) {
            return;
        }
    
        HashMap hashMap2 = hashMap = new HashMap();
        clientData3.b.forEachRemaining(lerpingBossEvent2 -> {
            CallSite callSite;
            HashMap hashMap2;
            block7: {
                CallSite callSite2;
                block8: {
                    long l = G ^ 0x53905514E39DL;
                    callSite2 = ZkmStringPool.a("\u00fd", (Object)lerpingBossEvent2.getName(), (long)2908343749722910059L, (long)l);
                    CallSite callSite3 = ZkmStringPool.a("r", (long)3163376695198110093L, (long)l);
                    
                    hashMap2 = hashMap2;
                    callSite = callSite2;
                    if (callSite3 != false) break block7;
                
                    {
                        if (!hashMap2.containsKey(callSite)) break block8;
                    }
                    ItemComponent2.b.compute((LerpingBossEvent)hashMap2.get(callSite2), (lerpingBossEvent, n) -> {
                        int n2;
                        Integer n3;
                        block5: {
                            block6: {
                                long l = G ^ 0x70D98DBB565L;
                                CallSite callSite = ZkmStringPool.a("r", (long)9015862057173976949L, (long)l);
                                
                                n3 = n;
                                if (callSite != false) break block5;
                            
                                {
                                    if (n3 != null) break block6;
                                }
                                n2 = 2;
                                return n2;
                            }
                            n3 = n;
                        }
                        n2 = n3 + 1;
                        return n2;
                    });
                    return;
                }
                hashMap2 = hashMap2;
                callSite = callSite2;
            }
            hashMap2.put(callSite, lerpingBossEvent2);
        });
        clientData3.b = hashMap.values().iterator();
    }

    @EventHandler
    public void a(ModuleState13 moduleState13) {
        long l = G ^ 0x1174E2D88D0FL;
        long l2 = l ^ 0x6E5DC410508DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = moduleState13;
        ZkmStringPool.a("\u00fd", (Object)this.F, (Object)objectArray, (long)5176677423582673645L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        block11: {
            OptionInstance optionInstance;
            Object object;
            long l;
            block10: {
                l = G ^ 0x3971BEB266EBL;
                CallSite callSite = ZkmStringPool.a("r", (long)-5780730220797791480L, (long)l);
                
                object = this.F.h.a();
                if (callSite == false) break block10;
            
                {
                    if (!((Boolean)object).booleanValue()) break block11;
                    object = NoRender.l.options.narrator().get();
                }
            }
            
            if (object == NarratorStatus.OFF) break block11;
            optionInstance = NoRender.l.options.narrator();
        
            optionInstance.set((Object)NarratorStatus.OFF);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        G = 15203392081763L;
        J = new HashMap(13);
        long l = G ^ 0x6FD3153D54A9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3798694679597973594L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                K = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new NoRender();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

