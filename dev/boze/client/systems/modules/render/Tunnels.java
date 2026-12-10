/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket
 *  net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkAccess
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BlockHelper;
import dev.boze.client.utils.BlockHelper3;
import dev.boze.client.utils.BlockHelper6;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.VectorHelper4;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.ModuleState10;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Tunnels
extends Module
implements ClientAccessor9 {
    public static final Tunnels x;
    public final ClientColorBindingImpl y;
    public final SliderOption z;
    public final ClientComponent71 A;
    private final Long2ObjectMap B;
    private final Set C;
    private static final long D;
    private static final Map G;

    public Tunnels() {
        long l = D ^ 0x2776429938AFL;
        long l2 = l ^ 0x3415742A8BA8L;
        super("Tunnels", "Shows tunnels in terrain", HudGraphMode.Render, l2);
        this.y = new ClientColorBindingImpl("Color", ISO88591CryptoHelper3.i, "Color for tunnel ESP");
        this.z = new SliderOption("Height", 2.0, 0.0, 2.0, 0.1, "Height of ESP");
        this.A = new ClientComponent71();
        this.B = new Long2ObjectOpenHashMap();
        this.C = ConcurrentHashMap.newKeySet();
    }

    private static int a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        ((Long)objectArray[2]).longValue();
        int n3 = (Integer)objectArray[3];
        return (n & 0) << 0 | (n2 & 0) << 0 | n3 & 0;
    }

    private static byte a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        int n = (Integer)objectArray[1];
        return (byte)(n >> 0 & 0);
    }

    private static short a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        int n = (Integer)objectArray[1];
        return (short)(n >> 0 & 0);
    }

    private static byte b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        ((Long)objectArray[1]).longValue();
        return (byte)(n & 0);
    }

    @Override
    public void l() {
        this.B.clear();
        this.C.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        long l = D ^ 0x6A284E416AB2L;
        long l2 = l ^ 0x18B19F218014L;
        Long2ObjectMap long2ObjectMap = this.B;
        synchronized (long2ObjectMap) {
            CallSite callSite = ZkmStringPool.a("r", (long)2044775261430169660L, (long)l);
            for (VectorHelper4 vectorHelper4 : this.B.values()) {
                
                Object[] objectArray = new Object[2];
                objectArray[1] = renderHelper;
                objectArray[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)vectorHelper4, (Object)objectArray, (long)2141699905274383960L, (long)l);
                if (callSite == false) {
                    continue;
                }
                break;
            
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(SingletonHolder5 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CATCHBLOCK], 22[WHILELOOP]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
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

    @EventHandler
    private void a(BlockHelper blockHelper) {
        long l = D ^ 0x24C6B69947F7L;
        long l2 = l ^ 0x293405835770L;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockHelper.a(new Object[0]);
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)3951750423920394477L, (long)l);
    }

    @EventHandler
    private void a(BlockHelper3 blockHelper3) {
        long l = D ^ 0xE4D4FA4FAF2L;
        long l2 = l ^ 0x3BFFCBEEA75L;
        Object[] objectArray = new Object[2];
        objectArray[1] = blockHelper3.a(new Object[0]);
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-8371529143145464344L, (long)l);
    }

    @EventHandler
    private void a(ModuleState10 moduleState10) {
        block6: {
            boolean bl;
            Packet packet;
            long l;
            block5: {
                l = D ^ 0x62E25BB85C3L;
                long l2 = l ^ 0xBDC96A19544L;
                packet = moduleState10.c;
                CallSite callSite = ZkmStringPool.a("r", (long)-931703878251466931L, (long)l);
                
                if (!(packet instanceof ClientboundBlockUpdatePacket)) break block5;
            
                ClientboundBlockUpdatePacket clientboundBlockUpdatePacket = (ClientboundBlockUpdatePacket)packet;
                Object[] objectArray = new Object[2];
                objectArray[1] = ZkmStringPool.a("\u00fd", (Object)clientboundBlockUpdatePacket, (long)-948805531342594970L, (long)l);
                objectArray[0] = l2;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-800705073672584487L, (long)l);
                break block6;
            }
            packet = moduleState10.c;
            
            bl = packet instanceof ClientboundSectionBlocksUpdatePacket;
        
            if (bl) {
                ClientboundSectionBlocksUpdatePacket clientboundSectionBlocksUpdatePacket = (ClientboundSectionBlocksUpdatePacket)packet;
                ZkmStringPool.a("\u00fd", (Object)clientboundSectionBlocksUpdatePacket, (blockPos, blockState) -> {
                    long l = D ^ 0x1E87A0FE54BFL;
                    long l2 = l ^ 0x137513E44438L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = blockPos;
                    objectArray[0] = l2;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)2710967224610411429L, (long)l);
                }, (long)-954589906592670443L, (long)l);
            }
        }
    }

    private void a(Object[] objectArray) {
        ChunkAccess chunkAccess = (ChunkAccess)objectArray[0];
        VectorHelper4 vectorHelper4 = (VectorHelper4)objectArray[1];
        int n = vectorHelper4.f;
        vectorHelper4.e = true;
        int n2 = n;
        ChunkAccess chunkAccess2 = chunkAccess;
        VectorHelper4 vectorHelper42 = vectorHelper4;
        Tunnels tunnels = this;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = D ^ 0x73979F2940B6L;
            long l2 = l ^ 0x6AE77A524C6BL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = chunkAccess2;
                vectorHelper4.c = ZkmStringPool.a("\u00fd", (Object)new BlockHelper6(this), (Object)objectArray, (long)3756992520832972059L, (long)l);
                vectorHelper4.d = n2;
            }
            finally {
                vectorHelper4.e = false;
            }
        }});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                var2_2 = (Long)var1_1[0];
                                var4_3 = (BlockPos)var1_1[1];
                                var2_2 = Tunnels.D ^ var2_2;
                                var6_4 = var4_3.getX() >> 4;
                                v0 = ZkmStringPool.a("r", (long)1601946184640241056L, (long)var2_2);
                                var7_5 = var4_3.getZ() >> 4;
                                this.C.add(ChunkPos.pack((int)var6_4, (int)var7_5));
                                var5_6 = v0;
                                
                                v1 = var4_3.getX() & 0;
                                if (var5_6 == false) break block23;
                            
                                {
                                    if (v1 != 0) break block24;
                                }
                                this.C.add(ChunkPos.pack((int)(var6_4 - 1), (int)var7_5));
                            }
                            v1 = var4_3.getX() & 0;
                        }
                        
                        v4 /* !! */  = 0;
                        if (var2_2 > 0L) {
                            if (var5_6 == false) break block25;
                        }
                        ** GOTO lbl47
                    
                        {
                            if (v1 != v4 /* !! */ ) break block26;
                        }
                        this.C.add(ChunkPos.pack((int)(var6_4 + 1), (int)var7_5));
                    }
                    v7 = var4_3.getZ();
                    v8 = 0;
                }
                
                v1 = v7 & v8;
                v4 /* !! */  = (int)var5_6;
lbl47:
                // 2 sources

                if (var2_2 >= 0L) {
                    if (v4 /* !! */  == 0) break block27;
                }
                ** GOTO lbl64
            
                {
                    if (v1 != 0) break block28;
                }
                this.C.add(ChunkPos.pack((int)var6_4, (int)(var7_5 - 1)));
            }
            v1 = var4_3.getZ() & 0;
        }
        
        v4 /* !! */  = (int)var5_6;
lbl64:
        // 2 sources

        if (var2_2 >= 0L) {
            if (v4 /* !! */  == 0) return;
        }
        ** GOTO lbl74
    
        {
            v4 /* !! */  = 0;
lbl74:
            // 2 sources

            if (v1 != v4 /* !! */ ) return;
        }
        v1 = (int)this.C.add(ChunkPos.pack((int)var6_4, (int)(var7_5 + 1)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = D ^ l;
        Iterator iterator = this.C.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-4230997684577644845L, (long)l);
        while (iterator.hasNext()) {
            Object object;
            block9: {
                block10: {
                    Object object2;
                    block11: {
                        VectorHelper4 vectorHelper4;
                        VectorHelper4 vectorHelper42;
                        block12: {
                            Object object3;
                            block8: {
                                Long l2 = (Long)iterator.next();
                                
                                object3 = this.C;
                                if (callSite == false) break block8;
                            
                                {
                                    object = object3.remove(l2);
                                    if (l < 0L) break block9;
                                    if (!object) break block10;
                                }
                                object3 = this.B.get(l2.longValue());
                            }
                            VectorHelper4 vectorHelper43 = (VectorHelper4)object3;
                            
                            vectorHelper42 = vectorHelper43;
                            object2 = callSite;
                            if (l <= 0L) break block11;
                            if (object2 == false) break block12;
                            if (vectorHelper42 == null) break block10;
                        
                            vectorHelper4 = vectorHelper43;
                        }
                        vectorHelper42 = vectorHelper4;
                        object2 = vectorHelper4.f + 1;
                    }
                    vectorHelper42.f = (int)object2;
                }
                object = callSite;
            }
            if (object) continue;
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
        block37: {
            block36: {
                block32: {
                    block35: {
                        block34: {
                            block33: {
                                block31: {
                                    var5_2 = (Long)var1_1[0];
                                    var7_3 = (VectorHelper4)var1_1[1];
                                    var2_4 = (Integer)var1_1[2];
                                    var4_5 = (Integer)var1_1[3];
                                    var3_6 = (Integer)var1_1[4];
                                    var8_7 = (var5_2 = Tunnels.D ^ var5_2) ^ 82419984809920L;
                                    var10_8 = ZkmStringPool.a("r", (long)-2873461187035737212L, (long)var5_2);
                                    
                                    v0 = var2_4;
                                    v1 = -1;
                                    if (var10_8 == false) break block31;
                                    if (v0 == v1) {
                                    }
                                    ** GOTO lbl31
                                
                                    var7_3 = (VectorHelper4)this.B.get(ChunkPos.pack((int)(var7_3.a - 1), (int)var7_3.b));
                                    v3 = new Object[4];
                                    v3[3] = var3_6;
                                    v3[2] = var8_7;
                                    v3[1] = var4_5;
                                    v3[0] = 0;
                                    var11_9 = ZkmStringPool.a("r", (Object)v3, (long)-2758452125961025099L, (long)var5_2);
                                    
                                    if (var5_2 >= 0L) {
                                        // empty if block
                                    }
                                    break block32;
lbl31:
                                    // 1 sources

                                    v0 = var2_4;
                                    v1 = 0;
                                
                                }
                                
                                v5 = var10_8;
                                if (var5_2 < 0L) ** GOTO lbl64
                                if (v5 == false) break block33;
                                if (v0 == v1) {
                                }
                                ** GOTO lbl56
                            
                                var7_3 = (VectorHelper4)this.B.get(ChunkPos.pack((int)(var7_3.a + 1), (int)var7_3.b));
                                v7 = new Object[4];
                                v7[3] = var3_6;
                                v7[2] = var8_7;
                                v7[1] = var4_5;
                                v7[0] = 0;
                                var11_9 = ZkmStringPool.a("r", (Object)v7, (long)-2758452125961025099L, (long)var5_2);
                                
                                if (var5_2 <= 0L || var10_8 != false) break block32;
lbl56:
                                // 2 sources

                                v0 = var3_6;
                                v1 = -1;
                            
                            }
                            
                            v5 = var10_8;
lbl64:
                            // 2 sources

                            if (var5_2 <= 0L) ** GOTO lbl89
                            if (v5 == false) break block34;
                            if (v0 == v1) {
                            }
                            ** GOTO lbl81
                        
                            var7_3 = (VectorHelper4)this.B.get(ChunkPos.pack((int)var7_3.a, (int)(var7_3.b - 1)));
                            v10 = new Object[4];
                            v10[3] = 0;
                            v10[2] = var8_7;
                            v10[1] = var4_5;
                            v10[0] = var2_4;
                            var11_9 = ZkmStringPool.a("r", (Object)v10, (long)-2758452125961025099L, (long)var5_2);
                            
                            if (var5_2 <= 0L || var10_8 != false) break block32;
lbl81:
                            // 2 sources

                            v0 = var3_6;
                            v1 = 0;
                        
                        }
                        
                        v5 = var10_8;
lbl89:
                        // 2 sources

                        if (v5 == false) break block35;
                        if (v0 == v1) {
                        }
                        ** GOTO lbl105
                    
                        var7_3 = (VectorHelper4)this.B.get(ChunkPos.pack((int)var7_3.a, (int)(var7_3.b + 1)));
                        v13 = new Object[4];
                        v13[3] = 0;
                        v13[2] = var8_7;
                        v13[1] = var4_5;
                        v13[0] = var2_4;
                        var11_9 = ZkmStringPool.a("r", (Object)v13, (long)-2758452125961025099L, (long)var5_2);
                        
                        if (var5_2 < 0L || var10_8 != false) break block32;
lbl105:
                        // 2 sources

                        v0 = var2_4;
                        v1 = var4_5;
                    
                    }
                    v15 = new Object[4];
                    v15[3] = var3_6;
                    v15[2] = var8_7;
                    v15[1] = v1;
                    v15[0] = v0;
                    var11_9 = ZkmStringPool.a("r", (Object)v15, (long)-2758452125961025099L, (long)var5_2);
                }
                
                v16 = var7_3;
                if (var5_2 <= 0L || var10_8 == false) break block36;
                if (v16 == null) return false;
            
                v16 = var7_3;
            }
            
            v18 = v16.c;
            v19 = var10_8;
            if (var5_2 > 0L) {
                if (v19 == false) break block37;
            }
            ** GOTO lbl145
        
            {
                if (v18 == null) return false;
            }
            v18 = var7_3.c;
        }
        
        v19 = var11_9;
lbl145:
        // 2 sources

        v22 = v18.contains((int)v19);
        if (var10_8 == false) return v22;
        if (v22 == false) return false;
        return true;
    
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x460BEEF122CEL;
        Long2ObjectMap long2ObjectMap = this.B;
        synchronized (long2ObjectMap) {
            block28: {
                Tunnels tunnels;
                block27: {
                    block26: {
                        boolean bl;
                        block25: {
                            CallSite callSite = ZkmStringPool.a("r", (long)-5925272940402071970L, (long)l);
                            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                                }
                            }
                            if (callSite2 == false) return false;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            bl = this.A.a(objectArray2);
                            break block25;
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                            }
                        }
                        if (!bl) return false;
                        break block26;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                        }
                    }
                    tunnels = this;
                    break block27;
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                    }
                }
                
                if (!(tunnels.y.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper)) break block28;
                return false;
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                }
            
            }
            ObjectIterator objectIterator = this.B.values().iterator();
            while (objectIterator.hasNext()) {
                IntSet intSet;
                VectorHelper4 vectorHelper4 = (VectorHelper4)objectIterator.next();
                IntSet intSet2 = vectorHelper4.c;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                    }
                }
                
                if (intSet2 == null) continue;
                intSet = vectorHelper4.c;
            
                boolean bl = intSet.isEmpty();
                if (!bl) return true;
            }
            return false;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw ZkmStringPool.a("r", (Object)matchException, (long)-5798387375067619375L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x4905FFD882D5L;
        Long2ObjectMap long2ObjectMap = this.B;
        synchronized (long2ObjectMap) {
            block28: {
                Tunnels tunnels;
                block27: {
                    block26: {
                        boolean bl;
                        block25: {
                            CallSite callSite = ZkmStringPool.a("r", (long)1115764619490120487L, (long)l);
                            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                            {
                                catch (MatchException matchException) {
                                    throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                                }
                            }
                            if (callSite2 == false) return false;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l2;
                            bl = this.A.a(objectArray2);
                            break block25;
                            catch (MatchException matchException) {
                                throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                            }
                        }
                        if (!bl) return false;
                        break block26;
                        catch (MatchException matchException) {
                            throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                        }
                    }
                    tunnels = this;
                    break block27;
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                    }
                }
                
                if (tunnels.y.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block28;
                return false;
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                }
            
            }
            ObjectIterator objectIterator = this.B.values().iterator();
            while (objectIterator.hasNext()) {
                IntSet intSet;
                VectorHelper4 vectorHelper4 = (VectorHelper4)objectIterator.next();
                IntSet intSet2 = vectorHelper4.c;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                    }
                }
                
                if (intSet2 == null) continue;
                intSet = vectorHelper4.c;
            
                boolean bl = intSet.isEmpty();
                if (!bl) return true;
            }
            return false;
            {
                catch (MatchException matchException) {
                    throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw ZkmStringPool.a("r", (Object)matchException, (long)1125040541329113034L, (long)l);
            }
        }
    }

    private static /* synthetic */ boolean lambda$onTick$0(VectorHelper4 vectorHelper4) {
        boolean bl;
        block2: {
            block3: {
                long l = D ^ 0x7E05D75CE370L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7563981656772010852L, (long)l);
                
                bl = vectorHelper4.g;
                if (callSite == false) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    static {
        D = 110657215689419L;
        G = new HashMap(13);
        x = new Tunnels();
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

