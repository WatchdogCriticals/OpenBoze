/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkAccess
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BasicEyeMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.instances.impl.IteratorImpl2;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BlockHelper;
import dev.boze.client.utils.BlockHelper3;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.PlayerHelper3;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.DataRecord12;
import dev.boze.client.utils.data.DataRecord13;
import dev.boze.client.utils.state.IntState3;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.StringState9;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Holes
extends Module
implements ClientAccessor9 {
    public static final Holes x;
    private static final List y;
    private static final List z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private final ValueSetting2 D;
    private final ValueSetting2 E;
    private final ValueSetting2 F;
    private final ToggleOption G;
    private final ValueSetting9 H;
    private final ValueSetting9 I;
    private final ToggleOption J;
    private final ValueSetting9 K;
    private final ClientColorBindingImpl L;
    private final ValueSetting9 M;
    private final ToggleOption N;
    private final ValueSetting9 O;
    private final ClientColorBindingImpl P;
    private final ValueSetting9 Q;
    private final ToggleOption R;
    private final ValueSetting9 S;
    private final ClientColorBindingImpl T;
    private final ValueSetting9 U;
    private final ToggleOption V;
    private final ValueSetting9 W;
    private final ClientColorBindingImpl X;
    private final ValueSetting9 Y;
    private final ClientComponent71 Z;
    private List aa;
    private List ab;
    private List ac;
    private List ad;
    private List ae;
    private List af;
    private final Long2ObjectMap ag;
    private final Set ah;
    private double ai;
    private double aj;
    private int ak;
    private static final long bb;
    private static final Map fb;

    public Holes() {
        long l;
        long l2 = l = bb ^ 0x54000369914BL;
        long l3 = l2 ^ 0x66EB5DBC304EL;
        long l4 = l2 ^ 0x4EBC4996F26L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x6464CFA2687DL;
        super("Holes", "Shows holes for Crystal PVP, and void holes", HudGraphMode.Render, l5);
        this.A = new ToggleOption("Double", true, "Scan double holes");
        this.B = new ToggleOption("Unreachable", false, "When enabled, shows holes with only 2 air blocks above (unreachable standing)\nWhen disabled, requires 3 air blocks to enter (reachable without pearl/crawl)\nThis accounts for double holes with one 2 block one 3 block air space\n");
        this.C = new ModeOption("IgnoreOwn", BasicEyeMode.Off, "Don't render your own hole");
        this.D = new ValueSetting2("Range", 16, 4, 56, 1, "Horizontal range for hole scanning");
        this.E = new ValueSetting2("DownRange", 5, 0, 50, 1, "Downwards range for hole scanning");
        this.F = new ValueSetting2("UpRange", 2, 0, 50, 1, "Upwards range for hole scanning");
        this.G = new ToggleOption("SidesOnly", false, "Only render sides of holes");
        this.H = new ValueSetting9("AnimHeight", 0.25f, 0.0f, 1.0f, 0.01f, "Height animation range (0 = no animation, 1 = animate entire range)");
        this.I = new ValueSetting9("AnimOpacity", 0.25f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)");
        this.J = new ToggleOption("Safe", true, "Show safe holes");
        this.K = new ValueSetting9("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for safe holes", (short)n2, this.J, n3);
        this.L = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.n, "Color for safe holes", (OptionBase)this.J);
        this.M = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out safe render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.J, n3);
        this.N = new ToggleOption("Unsafe", true, "Show unsafe holes");
        this.O = new ValueSetting9("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for unsafe holes", (short)n2, this.N, n3);
        this.P = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.l, "Color for unsafe holes", (OptionBase)this.N);
        this.Q = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out unsafe render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.N, n3);
        this.R = new ToggleOption("Void", false, "Show void holes");
        this.S = new ValueSetting9("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for rendering void holes", (short)n2, this.R, n3);
        this.T = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.f, "Color for void holes", (OptionBase)this.R);
        this.U = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out void render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.R, n3);
        this.V = new ToggleOption("Burrows", false, "Show burrowed players");
        this.W = new ValueSetting9("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for burrow render", (short)n2, this.V, n3);
        this.X = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.l, "Color for burrows", (OptionBase)this.V);
        this.Y = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out burrow render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.V, n3);
        this.Z = new ClientComponent71();
        this.aa = new ArrayList();
        this.ab = new ArrayList();
        this.ac = new ArrayList();
        this.ad = new ArrayList();
        this.ae = new ArrayList();
        this.af = new ArrayList();
        this.ag = new Long2ObjectOpenHashMap();
        this.ah = ConcurrentHashMap.newKeySet();
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.ak);
    }

    @EventHandler
    private void a(PlayerHelper3 playerHelper3) {
        long l;
        long l2 = l = bb ^ 0x5EBC91837BDAL;
        long l3 = l2 ^ 0x2BE8B24BD1A8L;
        long l4 = l2 ^ 0x67E477ACCBDBL;
        long l5 = l2 ^ 0x6B92C43790B7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4981490951277106372L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4984147030820068974L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l5;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4975208832308993004L, (long)l);
    }

    @EventHandler
    private void a(BlockHelper blockHelper) {
        long l = bb ^ 0x6CD0750B4017L;
        long l2 = l ^ 0x7440973FB627L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = blockHelper.a(new Object[0]);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)9028953904631353536L, (long)l);
    }

    @EventHandler
    private void a(BlockHelper3 blockHelper3) {
        long l = bb ^ 0x701467B75230L;
        long l2 = l ^ 0x68848583A400L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = blockHelper3.a(new Object[0]);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)8028323264731382503L, (long)l);
    }

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        block6: {
            boolean bl;
            Packet packet;
            long l;
            block5: {
                l = bb ^ 0x565532F432E5L;
                long l2 = l ^ 0x4EC5D0C0C4D5L;
                packet = moduleState10.c;
                CallSite callSite = ZkmStringPool.a("r", (long)910674445722978104L, (long)l);
                
                if (!(packet instanceof ClientboundBlockUpdatePacket)) break block5;
            
                ClientboundBlockUpdatePacket clientboundBlockUpdatePacket = (ClientboundBlockUpdatePacket)packet;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = ZkmStringPool.a("\u00fd", (Object)clientboundBlockUpdatePacket, (long)1135568022146244977L, (long)l);
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1134752317171753522L, (long)l);
                break block6;
            }
            packet = moduleState10.c;
            
            bl = packet instanceof ClientboundSectionBlocksUpdatePacket;
        
            if (bl) {
                ClientboundSectionBlocksUpdatePacket clientboundSectionBlocksUpdatePacket = (ClientboundSectionBlocksUpdatePacket)packet;
                ZkmStringPool.a("\u00fd", (Object)clientboundSectionBlocksUpdatePacket, (blockPos, blockState) -> {
                    long l = bb ^ 0x1EEBBF3CD6E4L;
                    long l2 = l ^ 0x67B5D0820D4L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = blockPos;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-1459663778603203021L, (long)l);
                }, (long)1141643768515600386L, (long)l);
            }
        }
    }

    @Override
    public void l() {
        this.ag.clear();
        this.ah.clear();
        this.aa = new ArrayList();
        this.ab = new ArrayList();
        this.ac = new ArrayList();
        this.ad = new ArrayList();
        this.ae = new ArrayList();
        this.af = new ArrayList();
    }

    @EventHandler
    private void a(RenderHelper renderHelper) {
        Object object;
        Iterator iterator;
        CallSite callSite;
        long l;
        long l2;
        block25: {
            block24: {
                long l3;
                block23: {
                    block22: {
                        long l4;
                        block21: {
                            long l5 = l2 = bb ^ 0xF9334060346L;
                            l4 = l5 ^ 0x5B69528FA755L;
                            long l6 = l5 ^ 0x4FFF4CFD33D7L;
                            l3 = l5 ^ 0x78476D078CFDL;
                            l = l5 ^ 0xCDE9B0CE5BDL;
                            this.ak = 0;
                            this.ai = Holes.l.player.getEyePosition((float)renderHelper.e).y;
                            callSite = ZkmStringPool.a("r", (long)4586290567208657913L, (long)l2);
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l6;
                            objectArray[0] = Holes.l.player;
                            this.aj = EntityHelper11.a((Object[])objectArray).y;
                            iterator = this.aa.iterator();
                            while (iterator.hasNext()) {
                                object = (BlockPos)iterator.next();
                                
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = object;
                                objectArray2[0] = l4;
                                Object[] objectArray3 = new Object[5];
                                objectArray3[4] = l;
                                objectArray3[3] = Float.valueOf(this.M.a(new Object[0]).floatValue());
                                objectArray3[2] = this.L.a(new Object[0]);
                                objectArray3[1] = new AABB((double)object.getX(), (double)object.getY(), (double)object.getZ(), (double)(object.getX() + 1), (double)object.getY() + (double)this.K.a(new Object[0]).floatValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)4446428350745790420L, (long)l2), (double)(object.getZ() + 1));
                                objectArray3[0] = renderHelper;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4460330623475602150L, (long)l2);
                                if (callSite == false) {
                                    continue;
                                }
                                break block21;
                            
                            }
                            iterator = this.ab.iterator();
                        }
                        while (iterator.hasNext()) {
                            object = (BlockPos)iterator.next();
                            
                            Object[] objectArray = new Object[2];
                            objectArray[1] = object;
                            objectArray[0] = l4;
                            Object[] objectArray4 = new Object[5];
                            objectArray4[4] = l;
                            objectArray4[3] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
                            objectArray4[2] = this.P.a(new Object[0]);
                            objectArray4[1] = new AABB((double)object.getX(), (double)object.getY(), (double)object.getZ(), (double)(object.getX() + 1), (double)object.getY() + (double)this.O.a(new Object[0]).floatValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4446428350745790420L, (long)l2), (double)(object.getZ() + 1));
                            objectArray4[0] = renderHelper;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)4460330623475602150L, (long)l2);
                            if (callSite == false) {
                                continue;
                            }
                            break block22;
                        
                        }
                        iterator = this.ac.iterator();
                    }
                    while (iterator.hasNext()) {
                        object = (DataRecord12)iterator.next();
                        
                        Object[] objectArray = new Object[2];
                        objectArray[1] = object;
                        objectArray[0] = l3;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = (double)this.K.a(new Object[0]).floatValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4464809229251957930L, (long)l2);
                        objectArray5[0] = object;
                        Object[] objectArray6 = new Object[5];
                        objectArray6[4] = l;
                        objectArray6[3] = Float.valueOf(this.M.a(new Object[0]).floatValue());
                        objectArray6[2] = this.L.a(new Object[0]);
                        objectArray6[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)4561079060247013326L, (long)l2);
                        objectArray6[0] = renderHelper;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)4460330623475602150L, (long)l2);
                        if (callSite == false) {
                            continue;
                        }
                        break block23;
                    
                    }
                    iterator = this.ad.iterator();
                }
                while (iterator.hasNext()) {
                    object = (DataRecord12)iterator.next();
                    
                    Object[] objectArray = new Object[2];
                    objectArray[1] = object;
                    objectArray[0] = l3;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = (double)this.O.a(new Object[0]).floatValue() * ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4464809229251957930L, (long)l2);
                    objectArray7[0] = object;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l;
                    objectArray8[3] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
                    objectArray8[2] = this.P.a(new Object[0]);
                    objectArray8[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)4561079060247013326L, (long)l2);
                    objectArray8[0] = renderHelper;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)4460330623475602150L, (long)l2);
                    if (callSite == false) {
                        continue;
                    }
                    break block24;
                
                }
                iterator = this.ae.iterator();
            }
            while (iterator.hasNext()) {
                object = (BlockPos)iterator.next();
                
                Object[] objectArray = new Object[5];
                objectArray[4] = l;
                objectArray[3] = Float.valueOf(this.U.a(new Object[0]).floatValue());
                objectArray[2] = this.T.a(new Object[0]);
                objectArray[1] = new AABB((double)object.getX(), (double)object.getY(), (double)object.getZ(), (double)(object.getX() + 1), (double)((float)object.getY() + this.S.a(new Object[0]).floatValue()), (double)(object.getZ() + 1));
                objectArray[0] = renderHelper;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4460330623475602150L, (long)l2);
                if (callSite == false) {
                    continue;
                }
                break block25;
            
            }
            iterator = this.af.iterator();
        }
        while (iterator.hasNext()) {
            object = (BlockPos)iterator.next();
            Object[] objectArray = new Object[5];
            objectArray[4] = l;
            objectArray[3] = Float.valueOf(this.Y.a(new Object[0]).floatValue());
            objectArray[2] = this.X.a(new Object[0]);
            objectArray[1] = new AABB((double)object.getX(), (double)object.getY(), (double)object.getZ(), (double)(object.getX() + 1), (double)((float)object.getY() + this.W.a(new Object[0]).floatValue()), (double)(object.getZ() + 1));
            objectArray[0] = renderHelper;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4460330623475602150L, (long)l2);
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
    private void a(Object[] var1_1) {
        block50: {
            block48: {
                block46: {
                    block47: {
                        block49: {
                            var4_2 = (RenderHelper)var1_1[0];
                            var2_3 = (AABB)var1_1[1];
                            var5_4 = (StringState9)var1_1[2];
                            var3_5 = ((Float)var1_1[3]).floatValue();
                            var6_6 = (Long)var1_1[4];
                            v0 = var6_6 = Holes.bb ^ var6_6;
                            var8_7 = v0 ^ 58475259090675L;
                            var10_8 = v0 ^ 60331105528600L;
                            var15_9 = ZkmStringPool.a("r", (long)-2285771225389667364L, (long)var6_6);
                            
                            v1 = this;
                        
                            {
                                if (v1.C.a() == BasicEyeMode.Off || !var2_3.intersects(Holes.l.player.getBoundingBox())) break block46;
                            }
                            if (this.C.a() != BasicEyeMode.Eye) break block49;
                            if (!(var2_3.maxY > this.ai - 0.25)) break block46;
                            
                            if (var2_3.minY < this.ai - 0.25) {
                                v10 = var2_3.setMaxY(this.ai - 0.25);
                            }
                            ** GOTO lbl51
                        
                            var2_3 = v10;
                            
                            break block46;
lbl51:
                            // 1 sources

                            return;
                        
                        }
                        
                        if (this.C.a() != BasicEyeMode.Feet) break block47;
                    
                        {
                            if (!(var2_3.maxY > this.aj)) break block46;
                        }
                        
                        if (var2_3.minY < this.aj) {
                            v17 = var2_3.setMaxY(this.aj);
                        }
                        ** GOTO lbl80
                    
                        var2_3 = v17;
                        
                        break block46;
lbl80:
                        // 1 sources

                        return;
                    
                    }
                    return;
                }
                ++this.ak;
                var16_10 = 1.0f - Math.max(0.0f, var3_5);
                var17_11 = 1.0f + Math.min(0.0f, var3_5);
                v20 = new Object[2];
                v20[1] = var2_3;
                v20[0] = var8_7;
                var18_12 = ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-2237389582712344081L, (long)var6_6);
                var20_13 = (float)((double)var16_10 * var18_12);
                var21_14 = (float)((double)var17_11 * var18_12);
                
                v21 = this.Z;
                v22 = var4_2;
                v23 = var2_3;
                v24 = var5_4;
                v25 = LinesTrianglesMode2.Full;
                v26 = var20_13;
                v27 = var21_14;
                if (!this.G.a().booleanValue()) break block48;
            
                v29 = 6;
                break block50;
            }
            v29 = 0;
        }
        var12_15 = v29;
        var13_16 = v27;
        var14_17 = v26;
        v30 = new Object[8];
        v30[7] = var12_15;
        v30[6] = Float.valueOf(var13_16);
        v30[5] = Float.valueOf(var14_17);
        v30[4] = var10_8;
        v30[3] = v25;
        v30[2] = v24;
        v30[1] = v23;
        v30[0] = v22;
        v21.l(v30);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block25: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            ObjectIterator objectIterator = this.ag.values().iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)-5994791142039443627L, (long)l);
            while (objectIterator.hasNext()) {
                IntState3 intState32 = (IntState3)objectIterator.next();
                intState32.e = false;
                if (callSite != false) continue;
            }
            int n = 0;
            for (ChunkAccess chunkAccess : IteratorImpl2.a(new Object[]{true})) {
                Object object;
                block30: {
                    block29: {
                        long l2;
                        block27: {
                            IntState3 intState33;
                            block28: {
                                IntState3 intState34;
                                block26: {
                                    l2 = ChunkPos.pack((int)chunkAccess.getPos().x, (int)chunkAccess.getPos().z);
                                    intState33 = (IntState3)this.ag.get(l2);
                                    
                                    if (callSite == false) break block25;
                                
                                    {
                                        intState34 = intState33;
                                        if (l < 0L) break block26;
                                        if (intState34 == null) break block27;
                                    }
                                    intState33.e = true;
                                    intState34 = intState33;
                                }
                                
                                object = intState34.b;
                                if (l <= 0L) break block28;
                            
                                {
                                    if (object >= intState33.d) break block29;
                                }
                                object = intState33.c;
                            }
                            
                            if (l < 0L) break block30;
                            if (object != 0) break block29;
                        
                            {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = intState33;
                                objectArray2[0] = chunkAccess;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5823972438569902169L, (long)l);
                                object = callSite;
                                if (l < 0L) break block30;
                                if (object != 0) break block29;
                            }
                        }
                        object = n++;
                        if (l <= 0L) break block30;
                        if (object < 0) {
                            IntState3 intState35 = new IntState3();
                            this.ag.put(l2, (Object)intState35);
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = intState35;
                            objectArray3[0] = chunkAccess;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5823972438569902169L, (long)l);
                        }
                    }
                    object = callSite;
                }
                if (object != 0) continue;
            }
            this.ag.values().removeIf(intState3 -> {
                boolean bl;
                block2: {
                    block3: {
                        long l = bb ^ 0x123F37E7DDF6L;
                        CallSite callSite = ZkmStringPool.a("r", (long)-2227633283673113271L, (long)l);
                        
                        bl = intState3.e;
                        if (callSite != false) break block2;
                        if (bl) break block3;
                    
                        bl = true;
                        break block2;
                    }
                    bl = false;
                }
                return bl;
            });
            if (l > 0L) {
                // empty if block
            }
        }
    }

    private void c(Object[] objectArray) {
        ChunkAccess chunkAccess = (ChunkAccess)objectArray[0];
        IntState3 intState3 = (IntState3)objectArray[1];
        int n = intState3.d;
        intState3.c = true;
        int n2 = n;
        ChunkAccess chunkAccess2 = chunkAccess;
        IntState3 intState32 = intState3;
        Holes holes = this;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = bb ^ 0x6C8CA1980BCBL;
            long l2 = l ^ 0xBF637E0BFB2L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = chunkAccess2;
                intState3.a = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4028100005991823608L, (long)l);
                intState3.b = n2;
            }
            finally {
                intState3.c = false;
            }
        }});
    }

    /*
     * Exception decompiling
     */
    private DataRecord13 a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                var4_2 = (BlockPos)var1_1[0];
                                var2_3 = (Long)var1_1[1];
                                var2_3 = Holes.bb ^ var2_3;
                                var6_4 = var4_2.getX() >> 4;
                                var7_5 = var4_2.getZ() >> 4;
                                var5_6 = ZkmStringPool.a("r", (long)-997100533633208715L, (long)var2_3);
                                
                                this.ah.add(ChunkPos.pack((int)var6_4, (int)var7_5));
                                v0 = var4_2.getX() & 0;
                                if (var5_6 != false) break block23;
                            
                                {
                                    if (v0 != 0) break block24;
                                }
                                this.ah.add(ChunkPos.pack((int)(var6_4 - 1), (int)var7_5));
                            }
                            v0 = var4_2.getX() & 0;
                        }
                        
                        v3 /* !! */  = 0;
                        if (var2_3 >= 0L) {
                            if (var5_6 != false) break block25;
                        }
                        ** GOTO lbl46
                    
                        {
                            if (v0 != v3 /* !! */ ) break block26;
                        }
                        this.ah.add(ChunkPos.pack((int)(var6_4 + 1), (int)var7_5));
                    }
                    v6 = var4_2.getZ();
                    v7 = 0;
                }
                
                v0 = v6 & v7;
                v3 /* !! */  = (int)var5_6;
lbl46:
                // 2 sources

                if (var2_3 > 0L) {
                    if (v3 /* !! */  != 0) break block27;
                }
                ** GOTO lbl63
            
                {
                    if (v0 != 0) break block28;
                }
                this.ah.add(ChunkPos.pack((int)var6_4, (int)(var7_5 - 1)));
            }
            v0 = var4_2.getZ() & 0;
        }
        
        v3 /* !! */  = (int)var5_6;
lbl63:
        // 2 sources

        if (var2_3 >= 0L) {
            if (v3 /* !! */  != 0) return;
        }
        ** GOTO lbl73
    
        {
            v3 /* !! */  = 0;
lbl73:
            // 2 sources

            if (v0 != v3 /* !! */ ) return;
        }
        v0 = (int)this.ah.add(ChunkPos.pack((int)var6_4, (int)(var7_5 + 1)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        Iterator iterator = this.ah.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5469419914254358460L, (long)l);
        while (iterator.hasNext()) {
            Object object;
            block9: {
                block10: {
                    Object object2;
                    block11: {
                        IntState3 intState3;
                        IntState3 intState32;
                        block12: {
                            Object object3;
                            block8: {
                                Long l2 = (Long)iterator.next();
                                
                                object3 = this.ah;
                                if (callSite != false) break block8;
                            
                                {
                                    object = object3.remove(l2);
                                    if (l <= 0L) break block9;
                                    if (!object) break block10;
                                }
                                object3 = this.ag.get(l2.longValue());
                            }
                            IntState3 intState33 = (IntState3)object3;
                            
                            intState32 = intState33;
                            object2 = callSite;
                            if (l <= 0L) break block11;
                            if (object2 != false) break block12;
                            if (intState32 == null) break block10;
                        
                            intState3 = intState33;
                        }
                        intState32 = intState3;
                        object2 = intState3.d + 1;
                    }
                    intState32.d = (int)object2;
                }
                object = callSite;
            }
            if (!object) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
        block101: {
            block102: {
                block104: {
                    block103: {
                        block91: {
                            block90: {
                                block89: {
                                    block88: {
                                        block87: {
                                            block86: {
                                                var2_2 = (Long)var1_1[0];
                                                v0 = var2_2 = Holes.bb ^ var2_2;
                                                var4_3 = v0 ^ 21886241548454L;
                                                var6_4 = v0 ^ 54881115032786L;
                                                var8_5 = v0 ^ 44255557679362L;
                                                var10_6 = v0 ^ 100101821258322L;
                                                var12_7 = ZkmStringPool.a("r", (long)-1192121403739950296L, (long)var2_2);
                                                
                                                v1 = this.J.a() != false ? new ArrayList<E>(this.aa.size()) : Holes.y;
                                            
                                                var13_8 = v1;
                                                
                                                v3 = this.N.a() != false ? new ArrayList<E>(this.ab.size()) : Holes.y;
                                            
                                                var14_9 = v3;
                                                
                                                v5 = this.J.a();
                                                if (var2_2 < 0L || var12_7 != false) break block86;
                                            
                                                {
                                                    if (!v5) break block87;
                                                }
                                                v5 = this.A.a();
                                            }
                                            
                                            if (!v5) break block87;
                                            v8 = new ArrayList<E>(this.ac.size());
                                            break block88;
                                        
                                        }
                                        v8 = Holes.z;
                                    }
                                    var15_10 = v8;
                                    
                                    v10 = this.N.a();
                                    if (var2_2 <= 0L || var12_7 != false) break block89;
                                
                                    {
                                        if (!v10) break block90;
                                    }
                                    v10 = this.A.a();
                                }
                                
                                if (!v10) break block90;
                                v13 = new ArrayList<E>(this.ad.size());
                                break block91;
                            
                            }
                            v13 = Holes.z;
                        }
                        var16_11 = v13;
                        
                        v15 = this.R.a() != false ? new ArrayList<E>(this.ae.size()) : Holes.y;
                    
                        var17_12 = v15;
                        var18_13 = (int)Holes.l.player.getX();
                        var19_14 = (int)Holes.l.player.getY();
                        var20_15 = (int)Holes.l.player.getZ();
                        var21_16 = this.ag.values().iterator();
                        block71: while (true) {
                            v17 /* !! */  = var21_16.hasNext();
                            while (v17 /* !! */ ) {
                                block107: {
                                    block100: {
                                        block98: {
                                            block99: {
                                                block96: {
                                                    block97: {
                                                        block94: {
                                                            block95: {
                                                                block92: {
                                                                    block93: {
                                                                        var22_17 = (IntState3)var21_16.next();
                                                                        var23_18 = var22_17.a;
                                                                        
                                                                        if (var2_2 > 0L && var23_18 == null) {
                                                                            continue block71;
                                                                        }
                                                                    
                                                                        
                                                                        v19 = this.J.a();
                                                                        v20 = var12_7;
                                                                        if (var2_2 >= 0L) {
                                                                            if (v20 != false) break block92;
                                                                        }
                                                                        ** GOTO lbl111
                                                                    
                                                                        {
                                                                            if (!v19) break block93;
                                                                        }
                                                                        v23 = new Object[6];
                                                                        v23[5] = var20_15;
                                                                        v23[4] = var19_14;
                                                                        v23[3] = var18_13;
                                                                        v23[2] = var13_8;
                                                                        v23[1] = var8_5;
                                                                        v23[0] = var23_18.a;
                                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v23, (long)-1182850996509312899L, (long)var2_2);
                                                                    }
                                                                    v19 = this.N.a();
                                                                }
                                                                
                                                                v20 = var12_7;
lbl111:
                                                                // 2 sources

                                                                if (var2_2 >= 0L) {
                                                                    if (v20 != false) break block94;
                                                                }
                                                                ** GOTO lbl135
                                                            
                                                                {
                                                                    if (!v19) break block95;
                                                                }
                                                                v26 = new Object[6];
                                                                v26[5] = var20_15;
                                                                v26[4] = var19_14;
                                                                v26[3] = var18_13;
                                                                v26[2] = var14_9;
                                                                v26[1] = var8_5;
                                                                v26[0] = var23_18.b;
                                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)v26, (long)-1182850996509312899L, (long)var2_2);
                                                            }
                                                            v19 = this.J.a();
                                                        }
                                                        
                                                        v20 = var12_7;
lbl135:
                                                        // 2 sources

                                                        if (v20 != false) break block96;
                                                    
                                                        {
                                                            if (!v19) break block97;
                                                            v19 = this.A.a();
                                                            v31 = var12_7;
                                                            if (var2_2 < 0L) ** GOTO lbl168
                                                            if (v31 != false) break block96;
                                                        }
                                                        if (v19) {
                                                            v32 = new Object[6];
                                                            v32[5] = var20_15;
                                                            v32[4] = var19_14;
                                                            v32[3] = var18_13;
                                                            v32[2] = var10_6;
                                                            v32[1] = var15_10;
                                                            v32[0] = var23_18.c;
                                                            ZkmStringPool.a("\u00fd", (Object)this, (Object)v32, (long)-1260713486741583772L, (long)var2_2);
                                                        }
                                                    }
                                                    v19 = this.N.a();
                                                }
                                                
                                                v31 = var12_7;
lbl168:
                                                // 2 sources

                                                if (v31 != false) break block98;
                                            
                                                {
                                                    if (!v19) break block99;
                                                    v19 = this.A.a();
                                                    if (var12_7 != false) break block98;
                                                }
                                                if (v19) {
                                                    v37 = new Object[6];
                                                    v37[5] = var20_15;
                                                    v37[4] = var19_14;
                                                    v37[3] = var18_13;
                                                    v37[2] = var10_6;
                                                    v37[1] = var16_11;
                                                    v37[0] = var23_18.d;
                                                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v37, (long)-1260713486741583772L, (long)var2_2);
                                                }
                                            }
                                            
                                            v38 = this;
                                            if (var12_7 != false) break block100;
                                            v19 = v38.R.a();
                                        
                                        }
                                        if (!v19) break block107;
                                        v38 = this;
                                    }
                                    v40 = new Object[6];
                                    v40[5] = var4_3;
                                    v40[4] = var20_15;
                                    v40[3] = var19_14;
                                    v40[2] = var18_13;
                                    v40[1] = var17_12;
                                    v40[0] = var23_18.e;
                                    ZkmStringPool.a("\u00fd", (Object)v38, (Object)v40, (long)-1236146849903795951L, (long)var2_2);
                                }
                                v17 /* !! */  = var12_7;
                                if (var2_2 <= 0L) continue;
                                if (v17 /* !! */ ) break block71;
                                continue block71;
                            }
                            break;
                        }
                        var21_16 = Holes.y;
                        
                        if (var2_2 < 0L) break block101;
                        v41 = this;
                        if (var12_7 != false) break block102;
                        if (!v41.V.a().booleanValue()) break block103;
                    
                        var21_16 = new ArrayList<E>();
                        var22_17 = Holes.l.level.players().iterator();
                        block73: while (true) {
                            v43 /* !! */  = var22_17.hasNext();
                            while (v43 /* !! */ ) {
                                block106: {
                                    block105: {
                                        var23_18 = (Player)var22_17.next();
                                        
                                        if (var2_2 <= 0L) break block104;
                                    
                                        {
                                            v47 = var23_18;
                                            if (var2_2 <= 0L) break block105;
                                            if (v47 == Holes.l.player) continue block73;
                                        }
                                        v47 = var23_18;
                                    }
                                    
                                    v48 = new Object[2];
                                    v48[1] = var6_4;
                                    v48[0] = v47;
                                    v49 = ClientComponent94.d(v48);
                                
                                    {
                                        if (!v49) break block106;
                                    }
                                    var21_16.add(BlockPos.containing((double)var23_18.getX(), (double)var23_18.getY(), (double)var23_18.getZ()));
                                }
                                v43 /* !! */  = var12_7;
                                if (var2_2 <= 0L) continue;
                                if (v43 /* !! */ ) break block73;
                                continue block73;
                            }
                            break;
                        }
                    }
                    this.aa = var13_8;
                    this.ab = var14_9;
                    this.ac = var15_10;
                    this.ad = var16_11;
                    this.ae = var17_12;
                }
                v41 = this;
            }
            v41.af = var21_16;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] var1_1) {
        var8_2 = (List)var1_1[0];
        var6_3 = (Long)var1_1[1];
        var3_4 = (List)var1_1[2];
        var4_5 = (Integer)var1_1[3];
        var5_6 = (Integer)var1_1[4];
        var2_7 = (Integer)var1_1[5];
        v0 = var6_3 = Holes.bb ^ var6_3;
        var9_8 = v0 ^ 103210758623671L;
        var11_9 = v0 ^ 132361285978290L;
        var14_10 = var8_2.iterator();
        var13_11 = ZkmStringPool.a("r", (long)-6041272487741511758L, (long)var6_3);
        while (var14_10.hasNext()) {
            block13: {
                block12: {
                    var15_12 = (BlockPos)var14_10.next();
                    
                    v1 = new Object[5];
                    v1[4] = var2_7;
                    v1[3] = var9_8;
                    v1[2] = var5_6;
                    v1[1] = var4_5;
                    v1[0] = var15_12;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-5868920307877723713L, (long)var6_3);
                    v3 = var13_11;
                    if (var6_3 >= 0L) {
                        if (v3 == false) break block12;
                    }
                    ** GOTO lbl44
                
                    {
                        if (v2 /* !! */  == false) break block13;
                    }
                    v6 = new Object[2];
                    v6[1] = var15_12;
                    v6[0] = var11_9;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-5818503050099047530L, (long)var6_3);
                }
                
                v3 = var13_11;
lbl44:
                // 2 sources

                if (v3 == false) break block13;
            
                {
                    if (v2 /* !! */  == false) break block13;
                }
                v2 /* !! */  = (CallSite)var3_4.add(var15_12);
            }
            if (var13_11 != false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        List list = (List)objectArray[0];
        List list2 = (List)objectArray[1];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        int n3 = (Integer)objectArray[4];
        long l = (Long)objectArray[5];
        long l2 = (l = bb ^ l) ^ 0x667965F68013L;
        Iterator iterator = list.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-60535115517287564L, (long)l);
        while (iterator.hasNext()) {
            block6: {
                Object object;
                BlockPos blockPos = (BlockPos)iterator.next();
                
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = n3;
                objectArray2[3] = l2;
                objectArray2[2] = n2;
                objectArray2[1] = n;
                objectArray2[0] = blockPos;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-60425083462414309L, (long)l);
                if (callSite != false) break block6;
            
                {
                    if (object == false) break block6;
                }
                object = list2.add(blockPos);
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
    private void y(Object[] var1_1) {
        var6_2 = (List)var1_1[0];
        var3_3 = (List)var1_1[1];
        var4_4 = (Long)var1_1[2];
        var7_5 = (Integer)var1_1[3];
        var2_6 = (Integer)var1_1[4];
        var8_7 = (Integer)var1_1[5];
        v0 = var4_4 = Holes.bb ^ var4_4;
        var9_8 = v0 ^ 51214954722023L;
        var11_9 = v0 ^ 27050412104024L;
        var14_10 = var6_2.iterator();
        var13_11 = ZkmStringPool.a("r", (long)-8224514861271363200L, (long)var4_4);
        while (var14_10.hasNext()) {
            block13: {
                block12: {
                    var15_12 = (DataRecord12)var14_10.next();
                    
                    v1 = new Object[5];
                    v1[4] = var8_7;
                    v1[3] = var9_8;
                    v1[2] = var2_6;
                    v1[1] = var7_5;
                    v1[0] = var15_12.a;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-8224387271677484305L, (long)var4_4);
                    v3 = var13_11;
                    if (var4_4 >= 0L) {
                        if (v3 != false) break block12;
                    }
                    ** GOTO lbl46
                
                    {
                        if (v2 /* !! */  == false) break block13;
                    }
                    v6 = new Object[3];
                    v6[2] = var15_12.b;
                    v6[1] = var15_12.a;
                    v6[0] = var11_9;
                    v2 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v6, (long)-8096956624986146061L, (long)var4_4);
                }
                
                v3 = var13_11;
lbl46:
                // 2 sources

                if (v3 != false) break block13;
            
                {
                    if (v2 /* !! */  == false) break block13;
                }
                v2 /* !! */  = (CallSite)var3_3.add(var15_12);
            }
            if (var13_11 == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block35: {
            block34: {
                block33: {
                    block32: {
                        block31: {
                            var4_2 = (BlockPos)var1_1[0];
                            var3_3 = (Integer)var1_1[1];
                            var5_4 = (Integer)var1_1[2];
                            var6_5 = (Long)var1_1[3];
                            var2_6 = (Integer)var1_1[4];
                            var6_5 = Holes.bb ^ var6_5;
                            var8_7 = ZkmStringPool.a("r", (long)5000135586904362751L, (long)var6_5);
                            
                            v0 = var4_2.getX();
                            v1 = var3_3 - this.D.a(new Object[0]);
                            if (var8_7 == false) break block31;
                        
                            {
                                if (v0 < v1) return (boolean)0;
                            }
                            v0 = var4_2.getX();
                            v1 = var3_3 + this.D.a(new Object[0]);
                        }
                        
                        v4 = var8_7;
                        if (var6_5 >= 0L) {
                            if (v4 == false) break block32;
                        }
                        ** GOTO lbl40
                    
                        {
                            if (v0 > v1) return (boolean)0;
                        }
                        v0 = var4_2.getZ();
                        v1 = var2_6 - this.D.a(new Object[0]);
                    }
                    
                    v4 = var8_7;
lbl40:
                    // 2 sources

                    if (var6_5 > 0L) {
                        if (v4 == false) break block33;
                    }
                    ** GOTO lbl55
                
                    {
                        if (v0 < v1) return (boolean)0;
                    }
                    v0 = var4_2.getZ();
                    v1 = var2_6 + this.D.a(new Object[0]);
                }
                
                v4 = var8_7;
lbl55:
                // 2 sources

                if (var6_5 > 0L) {
                    if (v4 == false) break block34;
                }
                ** GOTO lbl70
            
                {
                    if (v0 > v1) return (boolean)0;
                }
                v0 = var4_2.getY();
                v1 = Math.max(Holes.l.level.getMinY(), var5_4 - this.E.a(new Object[0]));
            }
            
            v4 = var8_7;
lbl70:
            // 2 sources

            if (v4 == false) break block35;
        
            {
                if (v0 < v1) return (boolean)0;
                v0 = var4_2.getY();
                if (var8_7 == false) return (boolean)v0;
            }
            v1 = Math.min(Holes.l.level.getMaxY(), var5_4 + this.F.a(new Object[0]));
        }
        if (v0 > v1) return (boolean)0;
        return (boolean)1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block12: {
            double d4;
            double d5;
            double d6;
            block13: {
                double d7;
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        AABB aABB = (AABB)objectArray[1];
                        long l2 = (l = bb ^ l) ^ 0x8345F62A002L;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        d6 = aABB.getCenter().distanceTo(EntityHelper11.b(objectArray2));
                        callSite = ZkmStringPool.a("r", (long)1030829135333492181L, (long)l);
                        d5 = (1.0 - (double)this.I.a(new Object[0]).floatValue()) * (double)this.D.a(new Object[0]).intValue();
                        
                        d7 = d6 == d5 ? 0 : (d6 < d5 ? -1 : 1);
                        if (callSite == false) break block10;
                    
                        if (d7 > 0) break block11;
                        return 1.0;
                    }
                    d7 = this.D.a(new Object[0]).intValue();
                }
                d4 = (double)d7 - d5;
                
                d3 = d4;
                if (l < 0L) return d3;
                d2 = 0.0;
                if (callSite == false) break block12;
            
                if (!(d3 <= d2)) break block13;
                return 1.0;
            }
            d = 0.0;
            d2 = 1.0 - (d6 - d5) / d4;
        }
        d3 = Math.max(d, d2);
        return d3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double b(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block12: {
            double d4;
            double d5;
            double d6;
            block13: {
                double d7;
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        BlockPos blockPos = (BlockPos)objectArray[1];
                        long l2 = (l = bb ^ l) ^ 0x2D0EDD9A0CE3L;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l2;
                        d6 = new Vec3((double)blockPos.getX() + 0.5, (double)blockPos.getY(), (double)blockPos.getZ() + 0.5).distanceTo(EntityHelper11.b(objectArray2));
                        d5 = (1.0 - (double)this.H.a(new Object[0]).floatValue()) * (double)this.D.a(new Object[0]).intValue();
                        callSite = ZkmStringPool.a("r", (long)-6724128670793488076L, (long)l);
                        
                        d7 = d6 == d5 ? 0 : (d6 < d5 ? -1 : 1);
                        if (callSite == false) break block10;
                    
                        if (d7 > 0) break block11;
                        return 1.0;
                    }
                    d7 = this.D.a(new Object[0]).intValue();
                }
                d4 = (double)d7 - d5;
                
                d3 = d4;
                if (l < 0L) return d3;
                d2 = 0.0;
                if (callSite == false) break block12;
            
                if (!(d3 <= d2)) break block13;
                return 1.0;
            }
            d = 0.0;
            d2 = 1.0 - (d6 - d5) / d4;
        }
        d3 = Math.max(d, d2);
        return d3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double c(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block12: {
            double d4;
            double d5;
            double d6;
            block13: {
                double d7;
                CallSite callSite;
                long l;
                block10: {
                    block11: {
                        l = (Long)objectArray[0];
                        DataRecord12 dataRecord12 = (DataRecord12)objectArray[1];
                        long l2 = (l = bb ^ l) ^ 0xE20E212274BL;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = 1.0;
                        objectArray2[0] = dataRecord12;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l2;
                        d6 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8409615949224127543L, (long)l).getCenter().distanceTo(EntityHelper11.b(objectArray3));
                        callSite = ZkmStringPool.a("r", (long)-8572817705577643364L, (long)l);
                        d5 = (1.0 - (double)this.H.a(new Object[0]).floatValue()) * (double)this.D.a(new Object[0]).intValue();
                        
                        d7 = d6 == d5 ? 0 : (d6 < d5 ? -1 : 1);
                        if (callSite == false) break block10;
                    
                        if (d7 > 0) break block11;
                        return 1.0;
                    }
                    d7 = this.D.a(new Object[0]).intValue();
                }
                d4 = (double)d7 - d5;
                
                d3 = d4;
                if (l <= 0L) return d3;
                d2 = 0.0;
                if (callSite == false) break block12;
            
                if (!(d3 <= d2)) break block13;
                return 1.0;
            }
            d = 0.0;
            d2 = 1.0 - (d6 - d5) / d4;
        }
        d3 = Math.max(d, d2);
        return d3;
    }

    private AABB a(Object[] objectArray) {
        DataRecord12 dataRecord12 = (DataRecord12)objectArray[0];
        double d = (Double)objectArray[1];
        int n = Math.min(dataRecord12.a.getX(), dataRecord12.b.getX());
        int n2 = Math.max(dataRecord12.a.getX(), dataRecord12.b.getX()) + 1;
        int n3 = Math.min(dataRecord12.a.getZ(), dataRecord12.b.getZ());
        int n4 = Math.max(dataRecord12.a.getZ(), dataRecord12.b.getZ()) + 1;
        int n5 = dataRecord12.a.getY();
        return new AABB((double)n, (double)n5, (double)n3, (double)n2, (double)n5 + d, (double)n4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block20: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (BlockPos)var1_1[1];
            var3_2 = Holes.bb ^ var3_2;
            var5_4 = ZkmStringPool.a("r", (long)6656647269905684474L, (long)var3_2);
            
            v0 = Holes.l.level.getBlockState(var2_3).blocksMotion();
            if (var5_4 == false) return v0;
        
            {
                if (v0 != false) return false;
                v4 = Holes.l.level.getBlockState(var2_3.offset(0, 1, 0)).blocksMotion();
                v5 = var5_4;
                if (var3_2 < 0L) ** GOTO lbl29
                if (v5 == false) break block20;
            }
            if (v4) {
                return false;
            }
            v4 = this.B.a();
        }
        
        v5 = var5_4;
lbl29:
        // 2 sources

        if (v5 == false) return v4;
    
        {
            if (v4 != false) return true;
            if (Holes.l.level.getBlockState(var2_3.offset(0, 2, 0)).blocksMotion() == false) return true;
        }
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
        block50: {
            block49: {
                block48: {
                    block47: {
                        block46: {
                            block45: {
                                block44: {
                                    block43: {
                                        block42: {
                                            var2_2 = (Long)var1_1[0];
                                            var4_3 = (BlockPos)var1_1[1];
                                            var5_4 = (BlockPos)var1_1[2];
                                            var2_2 = Holes.bb ^ var2_2;
                                            var6_5 = ZkmStringPool.a("r", (long)-1235328950626687680L, (long)var2_2);
                                            
                                            v0 = Holes.l.level.getBlockState(var4_3).blocksMotion();
                                            if (var6_5 == false) break block42;
                                        
                                            {
                                                if (v0) break block43;
                                            }
                                            v0 = Holes.l.level.getBlockState(var4_3.offset(0, 1, 0)).blocksMotion();
                                        }
                                        
                                        if (var6_5 == false) break block44;
                                        if (v0) break block43;
                                    
                                        v0 = true;
                                        break block44;
                                    }
                                    v0 = false;
                                }
                                var7_6 = v0;
                                
                                v4 = Holes.l.level.getBlockState(var5_4).blocksMotion();
                                v5 = var6_5;
                                if (var2_2 > 0L) {
                                    if (v5 == false) break block45;
                                }
                                ** GOTO lbl48
                            
                                {
                                    if (v4) break block46;
                                }
                                v4 = Holes.l.level.getBlockState(var5_4.offset(0, 1, 0)).blocksMotion();
                            }
                            
                            v5 = var6_5;
lbl48:
                            // 2 sources

                            if (v5 == false) break block47;
                            if (v4) break block46;
                        
                            v4 = true;
                            break block47;
                        }
                        v4 = false;
                    }
                    var8_7 = v4;
                    
                    v9 = var7_6;
                    if (var6_5 == false) return v9;
                
                    {
                        if (v9 == false) return false;
                        v13 = var8_7;
                        v14 = var6_5;
                        if (var2_2 <= 0L) ** GOTO lbl82
                        if (v14 == false) break block48;
                    }
                    if (!v13) {
                        return false;
                    }
                    v13 = this.B.a();
                }
                
                v14 = var6_5;
lbl82:
                // 2 sources

                if (v14 == false) return v13;
            
                {
                    if (v13 != false) return true;
                    var9_8 = Holes.l.level.getBlockState(var4_3.offset(0, 2, 0)).blocksMotion() == false;
                }
                
                if (Holes.l.level.getBlockState(var5_4.offset(0, 2, 0)).blocksMotion()) break block49;
            
                v19 = true;
                break block50;
            }
            v19 = false;
        }
        var10_9 = v19;
        
        v20 = var9_8;
    
        {
            if (v20 != false) return true;
            if (var10_9 == false) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)4126166358798971608L, (long)l);
        
        bl = this.aa.isEmpty();
        if (callSite == false) return bl;
    
        {
            if (!bl) return true;
            if (this.ac.isEmpty()) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)2570617736831270896L, (long)l);
        
        bl = this.ab.isEmpty();
        if (callSite != false) return bl;
    
        {
            if (!bl) return true;
            if (this.ad.isEmpty()) return false;
        }
        return true;
    }

    private boolean h(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)388386991943014719L, (long)l);
                
                bl = this.ae.isEmpty();
                if (callSite != false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private boolean i(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)6919218673496714141L, (long)l);
                
                bl = this.af.isEmpty();
                if (callSite == false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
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
        block75: {
            block85: {
                CallSite callSite;
                long l;
                block84: {
                    block83: {
                        long l2;
                        block81: {
                            block82: {
                                long l3;
                                block79: {
                                    block80: {
                                        long l4;
                                        block77: {
                                            block78: {
                                                long l5;
                                                block76: {
                                                    block74: {
                                                        l = (Long)objectArray[0];
                                                        long l6 = l;
                                                        l2 = l6 ^ 0x74BDBD6CF539L;
                                                        long l7 = l6 ^ 0x460BEEF122CEL;
                                                        l4 = l6 ^ 0x1D994BD4B436L;
                                                        l5 = l6 ^ 0x6275CC08AC7CL;
                                                        l3 = l6 ^ 0x654658D492F9L;
                                                        callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                                                        
                                                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                                                        if (callSite != false) break block74;
                                                    
                                                        {
                                                            if (object == false) break block75;
                                                        }
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l7;
                                                        object = this.Z.a(objectArray2);
                                                    }
                                                    
                                                    if (callSite != false) break block76;
                                                
                                                    {
                                                        if (object == false) break block75;
                                                    }
                                                    object = this.J.a();
                                                }
                                                
                                                if (callSite != false) break block77;
                                            
                                                {
                                                    if (object == false) break block78;
                                                    Object[] objectArray3 = new Object[1];
                                                    objectArray3[0] = l5;
                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5910287299613052989L, (long)l) == false) break block78;
                                                }
                                                boolean bl = this.L.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                if (!bl) break block85;
                                            }
                                            object = this.N.a();
                                        }
                                        
                                        if (callSite != false) break block79;
                                    
                                        {
                                            if (object == false) break block80;
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l4;
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-5791476124441057954L, (long)l) == false) break block80;
                                        }
                                        boolean bl = this.P.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                        if (!bl) break block85;
                                    }
                                    object = this.R.a();
                                }
                                
                                if (callSite != false) break block81;
                            
                                {
                                    if (object == false) break block82;
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l3;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-5825807802077226854L, (long)l) == false) break block82;
                                }
                                boolean bl = this.T.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                if (!bl) break block85;
                            }
                            object = this.V.a();
                        }
                        
                        if (callSite != false) break block83;
                    
                        {
                            if (object == false) break block75;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l2;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-5880953751906307959L, (long)l);
                    }
                    
                    if (callSite != false) break block84;
                
                    {
                        if (object == false) break block75;
                    }
                    object = this.X.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                }
                
                if (callSite != false) return (boolean)object;
                if (object != false) break block75;
            
            }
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
        block75: {
            block85: {
                CallSite callSite;
                long l;
                block84: {
                    block83: {
                        long l2;
                        block81: {
                            block82: {
                                long l3;
                                block79: {
                                    block80: {
                                        long l4;
                                        block77: {
                                            block78: {
                                                long l5;
                                                block76: {
                                                    block74: {
                                                        l = (Long)objectArray[0];
                                                        long l6 = l;
                                                        l2 = l6 ^ 0x7BB3AC455522L;
                                                        long l7 = l6 ^ 0x4905FFD882D5L;
                                                        l4 = l6 ^ 0x12975AFD142DL;
                                                        l5 = l6 ^ 0x6D7BDD210C67L;
                                                        l3 = l6 ^ 0x6A4849FD32E2L;
                                                        callSite = ZkmStringPool.a("r", (long)999302865601168965L, (long)l);
                                                        
                                                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                                                        if (callSite == false) break block74;
                                                    
                                                        {
                                                            if (object == false) break block75;
                                                        }
                                                        Object[] objectArray2 = new Object[1];
                                                        objectArray2[0] = l7;
                                                        object = this.Z.a(objectArray2);
                                                    }
                                                    
                                                    if (callSite == false) break block76;
                                                
                                                    {
                                                        if (object == false) break block75;
                                                    }
                                                    object = this.J.a();
                                                }
                                                
                                                if (callSite == false) break block77;
                                            
                                                {
                                                    if (object == false) break block78;
                                                    Object[] objectArray3 = new Object[1];
                                                    objectArray3[0] = l5;
                                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)1000219189960904664L, (long)l) == false) break block78;
                                                }
                                                if (this.L.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block85;
                                            }
                                            object = this.N.a();
                                        }
                                        
                                        if (callSite == false) break block79;
                                    
                                        {
                                            if (object == false) break block80;
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l4;
                                            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)1133645039296136517L, (long)l) == false) break block80;
                                        }
                                        if (this.P.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block85;
                                    }
                                    object = this.R.a();
                                }
                                
                                if (callSite == false) break block81;
                            
                                {
                                    if (object == false) break block82;
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l3;
                                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)1098207219135379585L, (long)l) == false) break block82;
                                }
                                if (this.T.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block85;
                            }
                            object = this.V.a();
                        }
                        
                        if (callSite == false) break block83;
                    
                        {
                            if (object == false) break block75;
                        }
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l2;
                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)1043050291373936786L, (long)l);
                    }
                    
                    if (callSite == false) break block84;
                
                    {
                        if (object == false) break block75;
                    }
                    object = this.X.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                }
                
                if (callSite == false) return (boolean)object;
                if (object == false) break block75;
            
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    static {
        bb = 78768063396090L;
        fb = new HashMap(13);
        x = new Holes();
        y = List.of();
        z = List.of();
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

