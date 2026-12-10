/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3d
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent104;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting4;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Nametags;
import dev.boze.client.utils.EntityHelper5;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.UuidHelper3;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class LogoutSpots
extends Module
implements ClientAccessor9 {
    public static final LogoutSpots x;
    private final ToggleOption y;
    private final ToggleOption z;
    public final ToggleOption A;
    private final ValueSetting9 B;
    public final ClientColorBindingImpl C;
    public final ClientComponent71 D;
    private final ValueSetting4 E;
    private final ToggleOption F;
    private final ClientColorBindingImpl G;
    private final ArrayList H;
    private final CopyOnWriteArrayList I;
    private final List J;
    private final List K;
    private String L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public LogoutSpots() {
        long l;
        long l2 = l = N ^ 0x195B89730DDCL;
        long l3 = l2 ^ 0x5EC3D1CA009FL;
        long l4 = l2 ^ 0x1E0961E783BCL;
        long l5 = l2 ^ 0x5C4C43D458ACL;
        super("LogoutSpots", "Shows where players have logged out", HudGraphMode.Render, l5);
        this.y = new ToggleOption("Notify", true, "Notify when a player logs back in");
        this.z = new ToggleOption("Model", true, "Use player model instead of box");
        this.A = new ToggleOption("HideOuterLayer", false, "Hide outer skin layer for players", this.z::a);
        this.B = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = N ^ 0x18BB4F7265FDL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-767682713222469372L, (long)l);
                    
                    bl = this.z.a();
                    if (callSite != false) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.C = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.i, "Color for render");
        this.D = new ClientComponent71();
        this.E = new ValueSetting4("Nametag", "Nametag settings - only works when Nametags module enabled");
        this.F = new ToggleOption("ShowHealth", true, l4, "Show logout health on nametag", (OptionBase)this.E);
        this.G = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.a, "Color for name", (OptionBase)this.E);
        this.H = new ArrayList<String>(Arrays.asList("soon_1", "soon_2", "soon_3", "soon_4", "soon_5", "help_desk_npc"));
        this.I = new CopyOnWriteArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = false;
        this.D.a(new Object[]{this.z::a});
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
                        callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                        if (callSite != false) break block17;
                    
                        {
                            if (object == false) break block18;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        object = this.D.a(objectArray2);
                    }
                    
                    if (callSite != false) break block19;
                
                    {
                        if (object == false) break block18;
                    }
                    object = this.I.isEmpty();
                }
                
                if (callSite != false) break block20;
            
                {
                    if (object != false) break block18;
                }
                object = this.C.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite != false) return (boolean)object;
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
                        object = this.D.a(objectArray2);
                    }
                    
                    if (callSite == false) break block19;
                
                    {
                        if (object == false) break block18;
                    }
                    object = this.I.isEmpty();
                }
                
                if (callSite == false) break block20;
            
                {
                    if (object != false) break block18;
                }
                object = this.C.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
            }
            
            if (callSite == false) return (boolean)object;
            if (object == false) break block18;
        
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    @Override
    public CopyOnWriteArrayList a(Object[] objectArray) {
        return this.I;
    }

    @Override
    public void k(Object[] objectArray) {
        long l;
        long l2;
        block2: {
            boolean bl;
            block3: {
                l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = l3 ^ 0x6DC56EF633CEL;
                l = l3 ^ 0x1BCB803328F1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-301812366344149101L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                bl = ClientComponent80.a(objectArray2);
                if (callSite != false) break block2;
                if (bl) break block3;
            
                return;
            }
            bl = this.J.addAll(LogoutSpots.l.getConnection().getOnlinePlayers());
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-294197563301821327L, (long)l2);
        this.L = LogoutSpots.l.level.dimension().identifier().getPath();
        this.M = false;
    }

    @Override
    public void l() {
        this.I.clear();
        this.J.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = N ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)5152846242913655774L, (long)l);
        this.K.clear();
        CallSite callSite2 = callSite;
        for (Entity entity : LogoutSpots.l.level.entitiesForRendering()) {
            block6: {
                boolean bl;
                
                bl = entity instanceof Player;
                if (callSite2 != false) break block6;
            
                {
                    if (!bl) break block6;
                }
                bl = this.K.add((Player)entity);
            }
            if (callSite2 == false) continue;
        }
    }

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        long l = N ^ 0x5A1675AB07A0L;
        ZkmStringPool.a("\u00fd", (Object)this, (long)-7532148324245928268L, (long)l);
        this.M = true;
    }

    @EventHandler
    private void a(GuiHelper guiHelper) {
        long l;
        long l2 = l = N ^ 0x3250AFF23B3AL;
        long l3 = l2 ^ 0x4CDB5FE625F4L;
        long l4 = l2 ^ 0x567684536BB7L;
        Iterator iterator = this.I.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-6079984531456460861L, (long)l);
        while (iterator.hasNext()) {
            UuidHelper3 uuidHelper3 = (UuidHelper3)iterator.next();
            Vec3 vec3 = uuidHelper3.a.add(0.0, uuidHelper3.c + 0.2, 0.0);
            Vector3d vector3d = new Vector3d(vec3.x, vec3.y, vec3.z);
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = Nametags.x.A;
            objectArray[0] = vector3d;
            boolean bl = ClientComponent104.a(objectArray);
            
            if (bl) {
                Object[] objectArray2 = new Object[8];
                objectArray2[7] = guiHelper.b;
                objectArray2[6] = null;
                objectArray2[5] = Float.valueOf(uuidHelper3.f);
                objectArray2[4] = l4;
                objectArray2[3] = (boolean)this.F.a();
                objectArray2[2] = this.G.a(new Object[0]);
                objectArray2[1] = vec3;
                objectArray2[0] = uuidHelper3.e;
                ZkmStringPool.a("r", (Object)objectArray2, (long)-6093059027592737580L, (long)l);
            }
        
            if (callSite == false) continue;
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
    private void a(RenderHelper var1_1) {
        block19: {
            v0 = var2_2 = LogoutSpots.N ^ 107195217879440L;
            var4_3 = v0 ^ 17339717328580L;
            var6_4 = v0 ^ 116967592311963L;
            var8_5 = v0 ^ 34620667811099L;
            var10_6 = v0 ^ 127595648099112L;
            var12_7 = v0 ^ 36516066445037L;
            var14_8 = v0 ^ 19130497458446L;
            var16_9 = ZkmStringPool.a("r", (long)-5507867377953228789L, (long)var2_2);
            
            v1 = this.I;
        
            {
                if (!v1.isEmpty()) break block19;
                return;
            }
        }
        var17_10 = this.I.iterator();
        while (var17_10.hasNext() != false) {
            block20: {
                var18_11 = (UuidHelper3)var17_10.next();
                var19_12 = var18_11.b / 2.0;
                
                v4 = this.z.a();
            
                {
                    if (!v4) break block20;
                    v8 = this.D;
                }
                v9 = new Object[1];
                v9[0] = var6_4;
                v10 = v8.a(v9);
                
                if (v10) {
                    v11 = new Object[2];
                    v11[1] = var10_6;
                    v11[0] = this.C.a(new Object[0]);
                    this.D.p(v11);
                    v12 = this.D;
                }
                ** GOTO lbl74
            
                v14 = new Object[2];
                v14[1] = var8_5;
                v14[0] = this.C.a(new Object[0]);
                var21_13 /* !! */  = v12.b(v14);
                
                v15 = new Object[4];
                v15[3] = var12_7;
                v15[2] = Float.valueOf(var1_1.e);
                v15[1] = this.C.a(new Object[0]);
                v15[0] = var21_13 /* !! */ ;
                ZkmStringPool.a("\u00fd", (Object)var18_11.g, (Object)v15, (long)-5501858778888057522L, (long)var2_2);
                v16 = new Object[2];
                v16[1] = this.C.a(new Object[0]);
                v16[0] = var14_8;
                this.D.r(v16);
                continue;
lbl74:
                // 1 sources

                v17 = new Object[4];
                v17[3] = var12_7;
                v17[2] = Float.valueOf(var1_1.e);
                v17[1] = this.C.a(new Object[0]);
                v17[0] = var1_1.d;
                ZkmStringPool.a("\u00fd", (Object)var18_11.g, (Object)v17, (long)-5501858778888057522L, (long)var2_2);
                continue;
            
            }
            var21_13 /* !! */  = new AABB(var18_11.a.x - var19_12, var18_11.a.y, var18_11.a.z - var19_12, var18_11.a.x + var19_12, var18_11.a.y + var18_11.c, var18_11.a.z + var19_12);
            v19 = new Object[7];
            v19[6] = 0;
            v19[5] = Float.valueOf(this.B.a(new Object[0]).floatValue());
            v19[4] = LinesTrianglesMode2.Full;
            v19[3] = this.C.a(new Object[0]);
            v19[2] = var4_3;
            v19[1] = var21_13 /* !! */ ;
            v19[0] = var1_1;
            this.D.k(v19);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(EntityHelper5 entityHelper5) {
        long l;
        block16: {
            boolean bl;
            l = N ^ 0x11C0BE8CEF26L;
            long l2 = l ^ 0x129848E8844CL;
            CallSite callSite = ZkmStringPool.a("r", (long)9018017847079368381L, (long)l);
            
            bl = this.M;
        
            {
                if (!bl) break block16;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)9015495449634841587L, (long)l);
        }
        
        if (!(entityHelper5.b instanceof Player)) return;
    
        int n = -1;
        for (int i = 0; i < this.I.size(); ++i) {
            
            boolean bl;
            
            bl = ((UuidHelper3)this.I.get((int)i)).d.equals(entityHelper5.b.getUUID());
        
            if (!bl) continue;
        
            n = i;
            
            break;
        
        }
        
        if (n == -1) return;
        this.I.remove(n);
        return;
    
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 playerHelper2) {
        String string;
        block25: {
            int n;
            int n2;
            long l;
            long l2;
            block24: {
                long l3;
                int n3;
                int n4;
                int n5;
                block23: {
                    boolean bl;
                    long l4 = l2 = N ^ 0x5E78C694B44CL;
                    long l5 = l4 ^ 0x208A85832BE3L;
                    n5 = (int)(l5 >>> 32);
                    n4 = (int)(l5 << 32 >>> 40);
                    n3 = (int)(l5 << 56 >>> 56);
                    long l6 = l4 ^ 0x5D2030F0DF26L;
                    l = l4 ^ 0x46EBB0C3F7D7L;
                    l3 = l4 ^ 0x5C13896E33A0L;
                    CallSite callSite = ZkmStringPool.a("r", (long)2659905958155417781L, (long)l2);
                    
                    bl = this.M;
                
                    {
                        if (!bl) break block23;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l6;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2771744431869196441L, (long)l2);
                }
                
                if (LogoutSpots.l.getConnection().getOnlinePlayers().size() == this.J.size()) break block24;
            
                for (PlayerInfo playerInfo : this.J) {
                    
                    PlayerInfo playerInfo3 = playerInfo;
                    if (LogoutSpots.l.getConnection().getOnlinePlayers().stream().anyMatch(playerInfo2 -> playerInfo2.getProfile().equals((Object)playerInfo3.getProfile()))) {
                        continue;
                    }
                
                    for (Player player : this.K) {
                        
                        if (!player.getUUID().equals(playerInfo.getProfile().id())) continue;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = new UuidHelper3(n5, n4, this, (byte)n3, player);
                        objectArray[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2768305075066218653L, (long)l2);
                    
                    }
                }
                this.J.clear();
                this.J.addAll(LogoutSpots.l.getConnection().getOnlinePlayers());
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2651654808396421975L, (long)l2);
            }
            
            n2 = LogoutSpots.l.player.tickCount;
            n = 40;
        
            
            if (n2 % n == 0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2651654808396421975L, (long)l2);
            }
        
            string = LogoutSpots.l.level.dimension().identifier().getPath();
            
            
            if (string.equals(this.L)) break block25;
        
            this.I.clear();
        
        }
        this.L = string;
    }

    private void b(Object[] objectArray) {
        block2: {
            boolean bl;
            UuidHelper3 uuidHelper3;
            block3: {
                long l = (Long)objectArray[0];
                uuidHelper3 = (UuidHelper3)objectArray[1];
                l = N ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-9128710645323756853L, (long)l);
                
                bl = this.H.contains(uuidHelper3.e);
                if (callSite == false) break block2;
                if (!bl) break block3;
            
                return;
            }
            UuidHelper3 uuidHelper33 = uuidHelper3;
            this.I.removeIf(uuidHelper32 -> uuidHelper32.d.equals(uuidHelper3.d));
            bl = this.I.add(uuidHelper3);
        }
    }

    static {
        N = 55871486596284L;
        Q = new HashMap(13);
        x = new LogoutSpots();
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

