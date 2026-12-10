/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent152;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.settings.WaypointListOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class Waypoints
extends Module
implements ClientAccessor9 {
    public static final Waypoints x;
    public final WaypointListOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ClientColorBindingImpl B;
    private final ToggleOption C;
    private final ToggleOption D;
    public final ClientColorBindingImpl E;
    public final ToggleOption F;
    public final Value0Setting G;
    private final ClientComponent71 H;
    private static final long I;
    private static final Map L;

    public Waypoints() {
        long l;
        long l2 = l = I ^ 0x7ACDBA51001EL;
        long l3 = l2 ^ 0x7C10E1C62254L;
        int n = (int)(l3 >>> 32);
        long l4 = l3 << 32 >>> 32;
        long l5 = l2 ^ 0x58D0972B4466L;
        long l6 = l2 ^ 0x181A2706C745L;
        long l7 = l2 ^ 0x5A5F05351C55L;
        super("Waypoints", "Waypoints in the world", HudGraphMode.Render, l7);
        this.y = new WaypointListOption("Waypoints", new ArrayList(), "Waypoints");
        this.z = new ToggleOption("DualDimension", false, "Show Overworld waypoints in the Nether\nAnd vice-versa\n");
        this.A = new ToggleOption("Nametags", true, "Show Nametags for waypoints\nOnly works when Nametags module enabled\n");
        this.B = new ClientColorBindingImpl(l5, "NameColor", ISO88591CryptoHelper3.a, "Color for waypoint names", (OptionBase)this.A);
        this.C = new ToggleOption("Distance", false, l6, "Show distance instead of coordinates", (OptionBase)this.A);
        this.D = new ToggleOption("Boxes", true, "Show boxes for waypoints");
        this.E = new ClientColorBindingImpl(l5, "Color", ISO88591CryptoHelper3.i, "Color for waypoints", (OptionBase)this.D);
        this.F = new ToggleOption("LimitRange", false, "Limit range for rendering");
        ToggleOption toggleOption = this.F;
        String string = "Range for rendering";
        int n2 = 10;
        int n3 = 100000;
        int n4 = 0;
        int[] nArray = new int[]{100, 10000};
        String string2 = "Range";
        this.G = new Value0Setting(n, string2, l4, nArray, n4, n3, n2, string, (OptionBase)toggleOption);
        this.H = new ClientComponent71();
        this.H.a(new Object[]{this.D::a});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        Object object;
        block18: {
            CallSite callSite;
            long l;
            block20: {
                block19: {
                    block17: {
                        l = (Long)objectArray[0];
                        long l2 = l ^ 0x460BEEF122CEL;
                        callSite = ZkmStringPool.a("r", (long)-5925272940402071970L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                        if (callSite == false) break block17;
                    
                        {
                            if (object == false) break block18;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        object = this.H.a(objectArray2);
                    }
                    
                    if (callSite == false) break block19;
                
                    {
                        if (object == false) break block18;
                    }
                    object = this.y.a(new Object[0]).isEmpty();
                }
                
                if (callSite == false) break block20;
            
                {
                    if (object != false) break block18;
                }
                object = this.E.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object != false) break block18;
        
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
    @Override
    public boolean b(Object[] objectArray) {
        Object object;
        block18: {
            CallSite callSite;
            long l;
            block20: {
                block19: {
                    block17: {
                        l = (Long)objectArray[0];
                        long l2 = l ^ 0x4905FFD882D5L;
                        callSite = ZkmStringPool.a("r", (long)999302865601168965L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                        if (callSite == false) break block17;
                    
                        {
                            if (object == false) break block18;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        object = this.H.a(objectArray2);
                    }
                    
                    if (callSite == false) break block19;
                
                    {
                        if (object == false) break block18;
                    }
                    object = this.y.a(new Object[0]).isEmpty();
                }
                
                if (callSite == false) break block20;
            
                {
                    if (object != false) break block18;
                }
                object = this.E.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block18;
        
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
    @EventHandler
    private void a(GuiHelper guiHelper) {
        Waypoints waypoints;
        Minecraft minecraft;
        String string;
        String string2;
        ServerData serverData;
        long l;
        long l2 = l = I ^ 0x5BB423FDD4A3L;
        long l3 = l2 ^ 0x40BAA62A8356L;
        long l4 = l2 ^ 0x5A177D9FCD15L;
        long l5 = l2 ^ 0x79235AF616A8L;
        long l6 = l2 ^ 0x11C389DEDD9L;
        CallSite callSite = ZkmStringPool.a("r", (long)954061812358599009L, (long)l);
        
        serverData = Waypoints.l.getCurrentServer();
    
        {
            if (serverData == null) return;
        }
        
        string2 = Waypoints.l.getCurrentServer().ip;
    
        {
            if (string2 == null) return;
            string = Waypoints.l.getCurrentServer().ip;
        }
        
        if (string.isEmpty()) return;
        minecraft = Waypoints.l;
    
        
        
        if (minecraft.level == null) {
            return;
        }
    
    
        Vec3 vec3 = ClientComponent102.a(new Object[]{Waypoints.l.player});
        
        waypoints = this;
    
        {
            if (waypoints.A.a() == false) return;
        }
        Iterator iterator = this.y.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            String string3;
            String string4;
            Vec3 vec32;
            block52: {
                ClientComponent152 clientComponent152;
                block50: {
                    double d;
                    Vec3 vec33;
                    block49: {
                        boolean bl;
                        block51: {
                            boolean bl2;
                            block48: {
                                clientComponent152 = (ClientComponent152)iterator.next();
                                if (!clientComponent152.f.equalsIgnoreCase(Waypoints.l.getCurrentServer().ip)) continue;
                                vec33 = null;
                                
                                if (!clientComponent152.e.equals(Waypoints.l.level.dimension().identifier().getPath())) break block48;
                            
                                vec33 = new Vec3((double)clientComponent152.b, (double)clientComponent152.c, (double)clientComponent152.d);
                                break block51;
                            }
                            
                            
                            if (this.z.a() == false) return;
                        
                            bl2 = clientComponent152.e.equals("the_nether");
                        
                            boolean bl3 = bl2;
                            vec33 = bl3 ? new Vec3((double)(clientComponent152.b * 8), (double)clientComponent152.c, (double)(clientComponent152.d * 8)) : new Vec3((double)clientComponent152.b / 8.0, (double)clientComponent152.c, (double)clientComponent152.d / 8.0);
                        }
                        d = vec33.distanceTo(vec3);
                        
                        bl = this.F.a();
                    
                        {
                            if (!bl) break block49;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l5;
                        
                        if (d < (double)this.G.a(new Object[0])[this.G.d(objectArray)]) continue;
                    
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        if (d > (double)this.G.a(new Object[0])[this.G.e(objectArray2)]) continue;
                    }
                    vec32 = vec33.add(0.0, 2.0, 0.0);
                    Vector3d vector3d = new Vector3d(vec32.x, vec32.y, vec32.z);
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l3;
                    objectArray[1] = Nametags.x.A;
                    objectArray[0] = vector3d;
                    boolean bl = ClientComponent104.a(objectArray);
                    
                    if (!bl) continue;
                
                    {
                        string4 = clientComponent152.a;
                        if (!this.C.a().booleanValue()) break block50;
                    }
                    string3 = " " + (int)d;
                    break block52;
                }
                int n = clientComponent152.d;
                int n2 = clientComponent152.c;
                int n3 = clientComponent152.b;
                string3 = " X:" + n3 + " Y:" + n2 + " Z:" + n;
            }
            String string5 = string4 + string3;
            Object[] objectArray = new Object[8];
            objectArray[7] = guiHelper.b;
            objectArray[6] = null;
            objectArray[5] = Float.valueOf(0.0f);
            objectArray[4] = l4;
            objectArray[3] = false;
            objectArray[2] = this.B.a(new Object[0]);
            objectArray[1] = vec32;
            objectArray[0] = string5;
            ZkmStringPool.a("r", (Object)objectArray, (long)996165751860996726L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        Minecraft minecraft;
        String string;
        String string2;
        ServerData serverData;
        boolean bl;
        long l;
        long l2 = l = I ^ 0x76155E004AE1L;
        long l3 = l2 ^ 0x3C5BF2F7C7C0L;
        long l4 = l2 ^ 0x5482270B88EAL;
        long l5 = l2 ^ 0x2CBD4560739BL;
        CallSite callSite = ZkmStringPool.a("r", (long)-7818337426646249693L, (long)l);
        
        bl = this.D.a();
    
        {
            if (!bl) return;
        }
        if (this.y.a(new Object[0]).isEmpty()) {
            return;
        }
        
        serverData = Waypoints.l.getCurrentServer();
    
        {
            if (serverData == null) return;
        }
        
        string2 = Waypoints.l.getCurrentServer().ip;
    
        {
            if (string2 == null) return;
            string = Waypoints.l.getCurrentServer().ip;
        }
        
        if (string.isEmpty()) return;
        minecraft = Waypoints.l;
    
        
        
        if (minecraft.level == null) {
            return;
        }
    
    
        Vec3 vec3 = ClientComponent102.a(new Object[]{Waypoints.l.player});
        Iterator iterator = this.y.a(new Object[0]).iterator();
        while (iterator.hasNext()) {
            Vec3 vec32;
            double d;
            Vec3 vec33;
            block44: {
                double d2;
                boolean bl2;
                boolean bl3;
                ClientComponent152 clientComponent152 = (ClientComponent152)iterator.next();
                
                bl3 = clientComponent152.e.equals(Waypoints.l.level.dimension().identifier().getPath());
            
                if (!bl3 || !clientComponent152.f.equalsIgnoreCase(Waypoints.l.getCurrentServer().ip)) continue;
                vec33 = new Vec3((double)clientComponent152.b, (double)clientComponent152.c, (double)clientComponent152.d);
                d = vec33.distanceTo(vec3);
                
                bl2 = this.F.a();
            
                {
                    if (!bl2) break block44;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                
                if (d < (double)this.G.a(new Object[0])[this.G.d(objectArray)]) continue;
            
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                double d3 = d - (double)this.G.a(new Object[0])[this.G.e(objectArray2)];
                d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
            
                if (d2 > 0) continue;
            }
            double d4 = 0.35;
            Vec3 vec34 = vec33.subtract(vec3).normalize();
            
            vec32 = d > 255.0 ? vec3.add(vec34.scale(255.0)) : vec33;
        
            Vec3 vec35 = vec32;
            AABB aABB = new AABB(vec35.x - d4, vec35.y, vec35.z - d4, vec35.x + d4, vec35.y + 1.8, vec35.z + d4);
            Object[] objectArray = new Object[6];
            objectArray[5] = 0;
            objectArray[4] = LinesTrianglesMode2.Full;
            objectArray[3] = this.E.a(new Object[0]);
            objectArray[2] = aABB;
            objectArray[1] = l3;
            objectArray[0] = renderHelper;
            this.H.i(objectArray);
        }
    }

    static {
        I = 96026574708103L;
        L = new HashMap(13);
        x = new Waypoints();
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

