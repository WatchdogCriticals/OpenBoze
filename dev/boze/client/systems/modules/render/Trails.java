/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.EntityHelper12;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.ModuleHelper3;
import dev.boze.client.utils.state.LongState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Trails
extends Module {
    public static final Trails x;
    private final Value0Setting y;
    private final ToggleOption z;
    private final ToggleOption A;
    public final ValueSetting9 B;
    private final ToggleOption C;
    private final ClientColorBindingImpl D;
    private final ToggleOption E;
    public final LongState9 F;
    private final List G;
    public Jo8AebRenderHelper H;
    public Jo8AebRenderHelper I;
    private static final long J;
    private static final Map M;

    private Trails() {
        long l = J ^ 0x1CE43D82E4D6L;
        long l2 = l ^ 0x1CC6514246B3L;
        super("Trails", "Shows fading trails behind players", HudGraphMode.Render, l2);
        this.y = new Value0Setting("Range", new int[]{0, 150}, 0, 250, 1, "Range to render trails within");
        this.z = new ToggleOption("Self", false, "Render trails for yourself");
        this.A = new ToggleOption("Invisibles", true, "Render trails for invisible players");
        this.B = new ValueSetting9("FadeTime", 1.0f, 0.1f, 10.0f, 0.1f, "Fade time in seconds");
        this.C = new ToggleOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.D = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.j, "Color for trails");
        this.E = new ToggleOption("MapColors", false, "Map changing colors to trail progress not time", () -> this.D.a((Object[])new Object[0]).b instanceof ISO88591CryptoHelper2);
        this.F = new LongState9(Vector3d::new);
        this.G = new ArrayList();
        this.D.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l;
        long l2;
        long l3;
        block39: {
            block38: {
                boolean bl;
                long l4;
                long l5;
                long l6;
                long l7;
                long l8;
                block37: {
                    Trails trails;
                    long l9 = l3 = J ^ 0x3D9FAD1DDE78L;
                    l8 = l9 ^ 0x2BDFC6829C13L;
                    long l10 = l9 ^ 0x163793E871C9L;
                    l2 = l9 ^ 0x26F8A3137D95L;
                    long l11 = l9 ^ 0x3A177D09CC7CL;
                    l = l9 ^ 0x1E82A706655AL;
                    l7 = l9 ^ 0x51D69796F89EL;
                    l6 = l9 ^ 0x86C5F39A64AL;
                    l5 = l9 ^ 0x4090D07443FAL;
                    l4 = l9 ^ 0x5ADB49CF8CE3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5059577910317095532L, (long)l3);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    if (!ClientComponent80.a(objectArray)) {
                        return;
                    }
                
                    
                    trails = this;
                
                    {
                        if (trails.H != null) break block37;
                    }
                    this.H = new Jo8AebRenderHelper(false, l11, false);
                }
                for (ModuleHelper3 moduleHelper3 : this.G) {
                    Entity entity;
                    
                    entity = Trails.l.level.getEntity(moduleHelper3.c);
                
                    {
                        if (entity != null) continue;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)moduleHelper3, (Object)objectArray, (long)-4954395535258340101L, (long)l3);
                }
                for (ModuleHelper3 moduleHelper3 : Trails.l.level.entitiesForRendering()) {
                    ModuleHelper3 moduleHelper32;
                    Trails trails;
                    ModuleHelper3 moduleHelper33;
                    Trails trails2;
                    int n;
                    
                    
                    n = ((Entity)moduleHelper3).tickCount;
                
                
                    {
                        if (n <= 1) continue;
                        trails2 = this;
                        moduleHelper33 = moduleHelper3;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l8;
                    objectArray[0] = moduleHelper33;
                    
                    if (ZkmStringPool.a("\u00fd", (Object)trails2, (Object)objectArray, (long)-5092242498020507899L, (long)l3) == false) continue;
                    trails = this;
                    moduleHelper32 = moduleHelper3;
                
                    double d = renderHelper.e;
                    ModuleHelper3 moduleHelper34 = moduleHelper32;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = d;
                    objectArray2[1] = moduleHelper34;
                    objectArray2[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)trails, (Object)objectArray2, (long)-4957931611218769819L, (long)l3);
                }
                
                bl = this.C.a();
            
                
                if (!bl) break block38;
                Object[] objectArray = new Object[2];
                objectArray[1] = l5;
                objectArray[0] = (int)Shader.x.I.a(new Object[0]);
                ClientComponent71.e(objectArray);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l7;
                this.I = ClientComponent71.a(objectArray3);
                break block39;
            
            }
            this.I = null;
        }
        Iterator<Object> iterator = this.G.iterator();
        while (true) {
            ModuleHelper3 moduleHelper3;
            if (!iterator.hasNext()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = renderHelper.b;
                this.H.c(objectArray);
                return;
            }
            moduleHelper3 = (ModuleHelper3)iterator.next();
            
            Object[] objectArray = new Object[4];
            objectArray[3] = l2;
            objectArray[2] = (boolean)this.E.a();
            objectArray[1] = this.D.a(new Object[0]);
            objectArray[0] = renderHelper;
            ZkmStringPool.a("\u00fd", (Object)moduleHelper3, (Object)objectArray, (long)-4998165817891720844L, (long)l3);
        
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        Object object;
        Object object2;
        double d;
        Entity entity;
        long l;
        block9: {
            long l2;
            block10: {
                l = (Long)objectArray[0];
                entity = (Entity)objectArray[1];
                d = (Double)objectArray[2];
                long l3 = l = J ^ l;
                l2 = l3 ^ 0x44E403E70356L;
                long l4 = l3 ^ 0x5E08874B25A2L;
                object2 = null;
                CallSite callSite = ZkmStringPool.a("r", (long)6233801625792023262L, (long)l);
                for (ModuleHelper3 moduleHelper3 : this.G) {
                    ModuleHelper3 moduleHelper32;
                    block8: {
                        
                        moduleHelper32 = moduleHelper3;
                        if (callSite != false) break block8;
                    
                        {
                            if (moduleHelper32.c != entity.getId()) continue;
                        }
                        moduleHelper32 = moduleHelper3;
                    }
                    object2 = moduleHelper32;
                    break;
                }
                
                object = object2;
                if (callSite != false) break block9;
                if (object != null) break block10;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                object2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)6206925934470504491L, (long)l);
                ((ModuleHelper3)object2).c = entity.getId();
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l2;
            object = this.F.a(objectArray3);
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = d;
        objectArray4[1] = entity;
        objectArray4[0] = (Vector3d)object;
        Vector3d vector3d = EntityHelper12.b(objectArray4);
        ZkmStringPool.a("\u00fd", (Object)object2, (Object)new Object[]{vector3d}, (long)6076794775438813483L, (long)l);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        block35: {
            block34: {
                block33: {
                    block31: {
                        block32: {
                            var2_2 = (Entity)var1_1[0];
                            var3_3 = (Long)var1_1[1];
                            v0 = var3_3 = Trails.J ^ var3_3;
                            var5_4 = v0 ^ 67033019182944L;
                            var7_5 = v0 ^ 24765087488890L;
                            var9_6 = ZkmStringPool.a("r", (long)5076287442011232814L, (long)var3_3);
                            
                            v1 = this.A.a();
                            if (var9_6 != false) break block31;
                            if (v1) break block32;
                            ** GOTO lbl17
                        
                        }
                        v1 = var2_2 instanceof Player;
                    }
                    
                    v3 = var9_6;
lbl40:
                    // 2 sources

                    if (v3 != false) return v1;
                    if (v1 == false) return false;
                    ** GOTO lbl46
                
                    v8 = var2_2;
                    v9 = Trails.l.player;
                }
                var10_7 = v8.distanceTo((Entity)v9);
                
                v13 = new Object[1];
                v13[0] = var5_4;
                cfr_temp_0 = var10_7 - (double)this.y.a(v13);
                v14 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                v15 = var9_6;
                if (var3_3 < 0L) ** GOTO lbl92
                if (v15 != false) break block34;
                if (v14 < 0) break block35;
                ** GOTO lbl81
            
            }
            
            v15 = var9_6;
lbl92:
            // 2 sources

            if (v15 != false) return (boolean)v14;
            if (v14 > 0) break block35;
        
            v14 = (double)true;
            return (boolean)v14;
        }
        v14 = (double)false;
        return (boolean)v14;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ModuleHelper3 a(Object[] var1_1) {
        block10: {
            var2_2 = (Long)var1_1[0];
            var2_2 = Trails.J ^ var2_2;
            var5_3 = this.G.iterator();
            var4_4 = ZkmStringPool.a("r", (long)1191695100479425749L, (long)var2_2);
            while (var5_3.hasNext()) {
                block11: {
                    block12: {
                        var6_5 = (ModuleHelper3)var5_3.next();
                        
                        v0 = var6_5;
                        v1 = var4_4;
                        if (var2_2 > 0L) {
                            if (v1 != false) break block10;
                        }
                        ** GOTO lbl24
                    
                        {
                            v1 = var4_4;
lbl24:
                            // 2 sources

                            if (v1 != false) return v5;
                            v6 /* !! */  = v0.a.isEmpty();
                            if (var2_2 <= 0L) break block11;
                            if (!v6 /* !! */ ) break block12;
                        }
                        v5 = var6_5;
                        return v5;
                    }
                    v6 /* !! */  = var4_4;
                }
                if (!v6 /* !! */ ) continue;
            }
            v0 = new ModuleHelper3(this);
        }
        var5_3 = v0;
        this.G.add(var5_3);
        return var5_3;
    }

    static {
        J = 131826479489961L;
        M = new HashMap(13);
        x = new Trails();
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

