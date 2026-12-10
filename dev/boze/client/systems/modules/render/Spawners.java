/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.SpawnerBlockEntity
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.phys.AABB
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.mixin.MobSpawnerLogicAccessor;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ValueSetting5;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.data.SingletonHolder;
import dev.boze.client.utils.data.SingletonHolder5;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.FloatControl;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;

public class Spawners
extends Module {
    public static final Spawners x;
    private final ClientComponent71 y;
    private final ClientColorBindingImpl z;
    private final ClientColorBindingImpl A;
    private final ModeOption B;
    private final ValueSetting5 C;
    private final Set D;
    private final Set E;
    private final Set F;
    private static final long G;
    private static final Map J;

    public Spawners() {
        long l = G ^ 0x32322966E312L;
        long l2 = l ^ 0x72F2AB5C89ABL;
        super("Spawners", "Shows activated and deactivated spawners", HudGraphMode.Render, l2);
        this.y = new ClientComponent71();
        this.z = new ClientColorBindingImpl("Activated", ISO88591CryptoHelper3.l, "Color for activated spawners");
        this.A = new ClientColorBindingImpl("Deactivated", ISO88591CryptoHelper3.n, "Color for deactivated spawners");
        this.B = new ModeOption("Shape Mode", LinesTrianglesMode2.Full, "How the boxes are rendered");
        this.C = new ValueSetting5("Activated Sound", "", "Sound to play when an activated spawner is first detected");
        this.D = Collections.newSetFromMap(new ConcurrentHashMap());
        this.E = Collections.newSetFromMap(new ConcurrentHashMap());
        this.F = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @EventHandler
    private void a(SingletonHolder singletonHolder) {
        long l = G ^ 0x1C32770761BBL;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-3501717227602868629L, (long)l);
        this.F.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        int n;
        CallSite callSite;
        long l;
        block12: {
            l = G ^ 0x2DFBA8B5B4EFL;
            long l2 = l ^ 0x46B178BAD382L;
            callSite = ZkmStringPool.a("r", (long)1982591213868435423L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            n = ClientComponent80.a(objectArray);
            if (callSite != false) break block12;
            if (n == 0) {
                return;
            }
        
            this.D.clear();
            this.E.clear();
            n = (Integer)Spawners.l.options.renderDistance().get();
        }
        int n2 = n;
        int n3 = -n2;
        block9: do {
            if (n3 > n2) return;
            for (int i = -n2; i <= n2; ++i) {
                LevelChunk levelChunk = Spawners.l.level.getChunkSource().getChunkNow((int)Spawners.l.player.getX() / 16 + n3, (int)Spawners.l.player.getZ() / 16 + i);
                
                
                if (callSite != false) continue block9;
            
            
                {
                    if (levelChunk == null) continue;
                }
                levelChunk.getBlockEntities().values().forEach(blockEntity -> {
                    boolean bl;
                    BlockPos blockPos;
                    long l;
                    long l2;
                    long l3;
                    block20: {
                        int n;
                        BlockEntity blockEntity2;
                        long l4 = l3 = G ^ 0x529BC9455B86L;
                        l2 = l4 ^ 0x711E857E9FE1L;
                        l = l4 ^ 0x28214AADF09EL;
                        CallSite callSite = ZkmStringPool.a("r", (long)-698293238031122988L, (long)l3);
                        
                        blockEntity2 = blockEntity;
                    
                        {
                            if (!(blockEntity2 instanceof SpawnerBlockEntity)) return;
                        }
                        SpawnerBlockEntity spawnerBlockEntity = (SpawnerBlockEntity)blockEntity;
                        blockPos = spawnerBlockEntity.getBlockPos();
                        
                        n = ((MobSpawnerLogicAccessor)spawnerBlockEntity.getSpawner()).getSpawnDelay();
                    
                        {
                            if (n != 20) break block20;
                        }
                        this.E.add(blockPos);
                        return;
                    }
                    this.D.add(blockPos);
                    
                    
                    if (this.C.b(new Object[0]).isEmpty()) return;
                
                    bl = this.F.contains(blockPos);
                
                    
                    
                    if (bl) return;
                
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l;
                    objectArray[2] = ".wav";
                    objectArray[1] = this.C.b(new Object[0]);
                    objectArray[0] = GETFileHelper.d;
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = FileHelper3.a(objectArray);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-812426879484700094L, (long)l3);
                    this.F.add(blockPos);
                    return;
                
                });
            }
            ++n3;
        } while (callSite == false);
    }

    @EventHandler
    private void a(RenderHelper renderHelper) {
        AABB aABB;
        BlockPos blockPos;
        CallSite callSite;
        Iterator iterator;
        long l;
        block5: {
            long l2 = G ^ 0x5F15D7CF9008L;
            l = l2 ^ 0x6F9E11CE6DCEL;
            iterator = this.D.iterator();
            callSite = ZkmStringPool.a("r", (long)4449877978604779098L, (long)l2);
            while (iterator.hasNext()) {
                blockPos = (BlockPos)iterator.next();
                aABB = new AABB((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ(), (double)(blockPos.getX() + 1), (double)(blockPos.getY() + 1), (double)(blockPos.getZ() + 1));
                
                Object[] objectArray = new Object[5];
                objectArray[4] = (LinesTrianglesMode2)this.B.a();
                objectArray[3] = this.z.a(new Object[0]);
                objectArray[2] = aABB;
                objectArray[1] = renderHelper;
                objectArray[0] = l;
                this.y.h(objectArray);
                if (callSite != false) {
                    continue;
                }
                break block5;
            
            }
            iterator = this.E.iterator();
        }
        while (iterator.hasNext()) {
            blockPos = (BlockPos)iterator.next();
            aABB = new AABB((double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ(), (double)(blockPos.getX() + 1), (double)(blockPos.getY() + 1), (double)(blockPos.getZ() + 1));
            Object[] objectArray = new Object[5];
            objectArray[4] = (LinesTrianglesMode2)this.B.a();
            objectArray[3] = this.A.a(new Object[0]);
            objectArray[2] = aABB;
            objectArray[1] = renderHelper;
            objectArray[0] = l;
            this.y.h(objectArray);
            if (callSite != false) continue;
        }
    }

    private void a(Object[] objectArray) {
        this.D.clear();
        this.E.clear();
        this.F.clear();
    }

    /*
     * Unable to fully structure code
     */
    private void b(Object[] var1_1) {
        block10: {
            block8: {
                block9: {
                    var4_2 = (File)var1_1[0];
                    var2_3 = (Long)var1_1[1];
                    var2_3 = Spawners.G ^ var2_3;
                    var5_4 = ZkmStringPool.a("r", (long)-4405804773666207424L, (long)var2_3);
                    try {
                        v0 = var4_2;
                        if (var5_4 == false) break block8;
                        if (v0 != null) break block9;
                    }
                    catch (Exception v1) {
                        throw ZkmStringPool.a("r", (Object)v1, (long)-4605137005063958533L, (long)var2_3);
                    }
                    return;
                }
                v0 = var4_2;
            }
            if (var5_4 == false) ** GOTO lbl30
            {
                catch (Exception v2) {
                    throw ZkmStringPool.a("r", (Object)v2, (long)-4605137005063958533L, (long)var2_3);
                }
            }
            try {
                if (v0.exists()) break block10;
                return;
            }
            catch (Exception v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-4605137005063958533L, (long)var2_3);
            }
        }
        try {
            v0 = var4_2;
lbl30:
            // 2 sources

            var6_5 = AudioSystem.getAudioInputStream(v0);
            var7_7 = AudioSystem.getClip();
            var7_7.open(var6_5);
            var8_8 = (FloatControl)var7_7.getControl(FloatControl.Type.MASTER_GAIN);
            var8_8.setValue(-25.0f);
            var7_7.start();
        }
        catch (Exception var6_6) {
            // empty catch block
        }
    }

    static {
        G = 60506702457717L;
        J = new HashMap(13);
        x = new Spawners();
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

