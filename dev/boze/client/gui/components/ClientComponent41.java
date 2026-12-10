/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.boss.enderdragon.EndCrystal
 *  net.minecraft.world.level.block.Blocks
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.BreakerSequenceMode;
import dev.boze.client.enums.IdlePlacingMode;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.combat.AutoCrystal;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.block.Blocks;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent41
implements MinecraftAccessor,
ClientAccessor2 {
    public final ModeOption a;
    private final ValueSetting2 b;
    private final OptionBase[] c;
    private IdlePlacingMode d;
    private BlockPos e;
    private BlockPos f;
    private BlockPos g;
    private int h;
    private static final long i = 25192339980614L;
    private static final Map m = new HashMap(13);
    private static final long n;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            string = (String)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = i ^ l2) ^ 0x3C3F547F33A4L;
            CallSite callSite = ZkmStringPool.a("r", (long)-3148672536976158933L, (long)l2);
            
            if (!AutoMine.y) return;
        
            {
                localPlayer = ClientComponent41.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = ClientComponent41.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Crystal @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    public ClientComponent41() {
        long l = i ^ 0x20105A4A98AAL;
        long l2 = l ^ 0x6A0C5C76992DL;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        this.a = new ModeOption("PrePlace", BreakerSequenceMode.Off, "Pre-place crystals when mining surround blocks\n - Off: Disabled\n - On: Place crystal on top of surround, break after mine completes\n - Breaker: On + place a second crystal on adjacent outward block after breaking\n - Sequence: On + place a second crystal at the surround position after breaking\nOnly works for AutoSelect surround tasks\nRequires AutoCrystal to be enabled\n");
        this.b = new ValueSetting2(n, (short)n2, "TicksBefore", 5, (char)n3, 1, (int)ClientComponent41.n, 1, "Place the crystal this many ticks before the block finishes breaking\nLower values may not work consistently on higher pings\n", this.a);
        this.c = new OptionBase[]{this.a, this.b};
        this.d = IdlePlacingMode.IDLE;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = -1;
        this.b.d(new Object[]{() -> {
            boolean bl;
            long l = i ^ 0x9F4E7D6AA7CL;
            
            bl = this.a.a() != BreakerSequenceMode.Off;
        
            return bl;
        }});
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.c;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        IdlePlacingMode idlePlacingMode;
        IdlePlacingMode idlePlacingMode2;
        long l;
        block13: {
            Object object;
            l = (Long)objectArray[0];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4287487857064665319L, (long)l);
            
            if (this.a.a() == BreakerSequenceMode.Off) return false;
        
            {
                object = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)-4080901505208422720L, (long)l);
                if (callSite == null) return object;
            }
            if (!object) {
                return false;
            }
            
            idlePlacingMode2 = this.d;
            idlePlacingMode = IdlePlacingMode.PLACING;
            if (l <= 0L) break block13;
        
            {
                if (idlePlacingMode2 == idlePlacingMode) return true;
            }
            idlePlacingMode2 = this.d;
            idlePlacingMode = IdlePlacingMode.SEQUENCE_PLACING;
        }
        
        if (idlePlacingMode2 != idlePlacingMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Object object;
        Enum enum_;
        CallSite callSite;
        long l;
        block10: {
            l = (Long)objectArray[0];
            l = i ^ l;
            callSite = ZkmStringPool.a("r", (long)7211547635714539378L, (long)l);
            
            enum_ = this.d;
            if (callSite == null) break block10;
        
            {
                if (enum_ != IdlePlacingMode.BREAKING) return false;
            }
            enum_ = this.a.a();
        }
        
        if (enum_ == BreakerSequenceMode.Off) return false;
    
        {
            object = ZkmStringPool.a("\u00fd", (Object)AutoCrystal.x, (Object)new Object[0], (long)7437379691003989675L, (long)l);
            if (callSite == null) return object;
        }
        if (!object) return false;
        return 1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        Enum enum_;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)511630124258811007L, (long)l);
            
            enum_ = this.d;
            if (callSite == null) break block7;
        
            {
                if (enum_ == IdlePlacingMode.IDLE) return false;
            }
            enum_ = this.a.a();
        }
        
        if (enum_ == BreakerSequenceMode.Off) return false;
        return true;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public BlockPos a(Object[] objectArray) {
        ClientComponent41 clientComponent41;
        block5: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)5708769446006133855L, (long)l);
            
            clientComponent41 = this;
            if (callSite == null) return clientComponent41.e;
        
            if (clientComponent41.d != IdlePlacingMode.SEQUENCE_PLACING) break block5;
            return this.g;
        }
        clientComponent41 = this;
        return clientComponent41.e;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean d(Object[] objectArray) {
        Enum enum_;
        long l;
        block13: {
            IdlePlacingMode idlePlacingMode;
            block11: {
                block12: {
                    l = (Long)objectArray[0];
                    l = i ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)313276339846176574L, (long)l);
                    
                    enum_ = this.d;
                    idlePlacingMode = IdlePlacingMode.PLACING;
                    if (callSite == null) break block11;
                
                    if (enum_ != idlePlacingMode) break block12;
                    return true;
                }
                
                enum_ = this.d;
                if (l <= 0L) break block13;
                idlePlacingMode = IdlePlacingMode.SEQUENCE_PLACING;
            
            }
            
            if (enum_ != idlePlacingMode) return false;
            enum_ = this.a.a();
        
        }
        
        if (enum_ != BreakerSequenceMode.Sequence) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        int n;
        int n2;
        EndCrystal endCrystal;
        long l;
        block12: {
            Object object;
            block11: {
                l = (Long)objectArray[0];
                endCrystal = (EndCrystal)objectArray[1];
                long l2 = (l = i ^ l) ^ 0x69518240672FL;
                CallSite callSite = ZkmStringPool.a("r", (long)-6813713847695934954L, (long)l);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6792127306915072702L, (long)l);
                if (callSite == null) return (boolean)object;
            
                {
                    if (object == false) break block11;
                    if (this.h != -1) break block12;
                }
            }
            object = false;
            return (boolean)object;
        }
        
        n2 = endCrystal.getId();
        n = this.h;
    
        if (n2 != n) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        IdlePlacingMode idlePlacingMode;
        IdlePlacingMode idlePlacingMode2;
        long l;
        block29: {
            BlockPos blockPos;
            CallSite callSite;
            block27: {
                BlockPos blockPos2;
                block28: {
                    ClientComponent41 clientComponent41;
                    block26: {
                        block25: {
                            l = (Long)objectArray[0];
                            blockPos2 = (BlockPos)objectArray[1];
                            l = i ^ l;
                            callSite = ZkmStringPool.a("r", (long)-114920319383362303L, (long)l);
                            
                            clientComponent41 = this;
                            if (callSite == null) break block25;
                        
                            {
                                if (clientComponent41.a.a() == BreakerSequenceMode.Off) return false;
                            }
                            clientComponent41 = this;
                        }
                        
                        if (l <= 0L || callSite == null) break block26;
                    
                        {
                            if (clientComponent41.d == IdlePlacingMode.IDLE) return false;
                        }
                        clientComponent41 = this;
                    }
                    
                    blockPos = clientComponent41.e;
                    if (l < 0L || callSite == null) break block27;
                
                    {
                        if (blockPos != null) break block28;
                        return false;
                    }
                }
                blockPos = blockPos2;
            }
            
            if (!blockPos.equals((Object)this.e)) return false;
        
            {
                idlePlacingMode2 = this.d;
                idlePlacingMode = IdlePlacingMode.BREAKING;
                if (l <= 0L || callSite == null) break block29;
                if (idlePlacingMode2 == idlePlacingMode) return true;
            }
            idlePlacingMode2 = this.d;
            idlePlacingMode = IdlePlacingMode.SEQUENCE_PLACING;
        }
        
        if (idlePlacingMode2 != idlePlacingMode) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public EndCrystal a(Object[] objectArray) {
        Entity entity;
        long l = (Long)objectArray[0];
        l = i ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)1509477266580492180L, (long)l);
        
        if (this.h == -1) {
            return null;
        }
    
        Entity entity2 = ClientComponent41.l.level.getEntity(this.h);
        
        entity = entity2;
        if (callSite == null) return (EndCrystal)entity;
    
        {
            if (!(entity instanceof EndCrystal)) return null;
        }
        entity = entity2;
        return (EndCrystal)entity;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        block13: {
            block14: {
                block12: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (Integer)var1_1[1];
                    var5_4 = (var2_2 = ClientComponent41.i ^ var2_2) ^ 73986880743991L;
                    var7_5 = ZkmStringPool.a("r", (long)-4666575144636554150L, (long)var2_2);
                    
                    v0 = this.d;
                    v1 = IdlePlacingMode.PLACING;
                    if (var7_5 == null) break block12;
                
                    {
                        if (v0 != v1) ** GOTO lbl-1000
                    }
                    this.h = var4_3;
                    this.d = IdlePlacingMode.MONITORING;
                    v6 = new Object[2];
                    v6[1] = var5_4;
                    v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.b>" + var4_3 + ")";
                    ZkmStringPool.a("r", (Object)v6, (long)-4833029119374924713L, (long)var2_2);
                    return;
lbl-1000:
                    // 1 sources

                    {
                        v7 = this;
                        v8 = var7_5;
                        if (var2_2 <= 0L) break block13;
                        if (v8 == null) break block14;
                    }
                    v0 = v7.d;
                    v1 = IdlePlacingMode.SEQUENCE_PLACING;
                }
                
                if (v0 != v1) return;
                v9 = new Object[2];
                v9[1] = var5_4;
                v9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.b>" + var4_3 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.b>";
                ZkmStringPool.a("r", (Object)v9, (long)-4833029119374924713L, (long)var2_2);
                v7 = this;
            
            }
            v8 = new Object[]{};
        }
        ZkmStringPool.a("\u00fd", (Object)v7, (Object)v8, (long)-4884170350057845902L, (long)var2_2);
    }

    public void c(Object[] objectArray) {
        this.d = IdlePlacingMode.IDLE;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = -1;
    }

    /*
     * Exception decompiling
     */
    public void d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [69[CATCHBLOCK], 70[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] var1_1) {
        block42: {
            block38: {
                block39: {
                    block40: {
                        block41: {
                            block33: {
                                block43: {
                                    block35: {
                                        block36: {
                                            block37: {
                                                block34: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = ClientComponent41.i ^ var2_2;
                                                    var4_3 = v0 ^ 53046271925557L;
                                                    var6_4 = v0 ^ 105123521275783L;
                                                    var8_5 = v0 ^ 23326189661733L;
                                                    var11_6 = (BreakerSequenceMode)this.a.a();
                                                    var10_7 = ZkmStringPool.a("r", (long)-5580836863362504214L, (long)var2_2);
                                                    
                                                    v1 = var11_6;
                                                    v2 = BreakerSequenceMode.Breaker;
                                                    if (var10_7 == null) break block33;
                                                    if (v1 == v2) {
                                                    }
                                                    ** GOTO lbl79
                                                
                                                    v4 = new Object[1];
                                                    v4[0] = var8_5;
                                                    var12_8 /* !! */  = ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)-5673076154940823838L, (long)var2_2);
                                                    
                                                    
                                                    if (var12_8 /* !! */  == null) break block34;
                                                
                                                
                                                    {
                                                        v10 = this;
                                                        v11 = var10_7;
                                                        if (var2_2 <= 0L) break block35;
                                                        if (v11 == null) break block36;
                                                        v12 = new Object[2];
                                                        v12[1] = var12_8 /* !! */ ;
                                                        v12[0] = var4_3;
                                                        v13 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)v10, (Object)v12, (long)-5417910299978557710L, (long)var2_2);
                                                        if (var2_2 <= 0L) break block37;
                                                        if (v13 /* !! */  == 0) break block34;
                                                    }
                                                    this.g = var12_8 /* !! */ ;
                                                    this.h = -1;
                                                    this.d = IdlePlacingMode.SEQUENCE_PLACING;
                                                    v14 = new Object[2];
                                                    v14[1] = var6_4;
                                                    v14[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.e>" + this.g.toShortString();
                                                    ZkmStringPool.a("r", (Object)v14, (long)-5666164610150700569L, (long)var2_2);
                                                    v15 = var10_7;
                                                    if (var2_2 < 0L) ** GOTO lbl78
                                                    if (v15 != null) break block43;
                                                }
                                                v13 /* !! */  = 10757;
                                            }
                                            v16 = new Object[2];
                                            v16[1] = var6_4;
                                            v16[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.e>";
                                            ZkmStringPool.a("r", (Object)v16, (long)-5666164610150700569L, (long)var2_2);
                                            v10 = this;
                                        }
                                        v11 = new Object[]{};
                                    }
                                    ZkmStringPool.a("\u00fd", (Object)v10, (Object)v11, (long)-5654291183919921470L, (long)var2_2);
                                }
                                
                                v15 = var10_7;
lbl78:
                                // 2 sources

                                if (v15 != null) return;
lbl79:
                                // 2 sources

                                v1 = var11_6;
                                v2 = BreakerSequenceMode.Sequence;
                            
                            }
                            if (v1 != v2) ** GOTO lbl138
                            var12_8 /* !! */  = this.e.below();
                            
                            v18 = this;
                            v19 = var10_7;
                            if (var2_2 <= 0L) break block38;
                            if (v19 == null) break block39;
                        
                            {
                                v23 = new Object[2];
                                v23[1] = var12_8 /* !! */ ;
                                v23[0] = var4_3;
                                v24 /* !! */  = ZkmStringPool.a("\u00fd", (Object)v18, (Object)v23, (long)-5417910299978557710L, (long)var2_2);
                                if (var2_2 <= 0L) break block40;
                                if (v24 /* !! */  == false) break block41;
                                this.g = var12_8 /* !! */ ;
                                this.h = -1;
                                this.d = IdlePlacingMode.SEQUENCE_PLACING;
                                v25 = new Object[2];
                                v25[1] = var6_4;
                                v25[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.e>" + this.g.toShortString();
                                ZkmStringPool.a("r", (Object)v25, (long)-5666164610150700569L, (long)var2_2);
                                v26 = var10_7;
                                if (var2_2 >= 0L) {
                                    if (v26 != null) break block42;
                                }
                                ** GOTO lbl137
                            }
                        }
                        v24 /* !! */  = (CallSite)27020;
                    }
                    v27 = new Object[2];
                    v27[1] = var6_4;
                    v27[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oF.e>";
                    ZkmStringPool.a("r", (Object)v27, (long)-5666164610150700569L, (long)var2_2);
                    v18 = this;
                }
                v19 = new Object[]{};
            }
            ZkmStringPool.a("\u00fd", (Object)v18, (Object)v19, (long)-5654291183919921470L, (long)var2_2);
        }
        
        if (var2_2 < 0L) return;
        v26 = var10_7;
lbl137:
        // 2 sources

        if (v26 != null) return;
lbl138:
        // 2 sources

        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5654291183919921470L, (long)var2_2);
        return;
    
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private BlockPos b(Object[] objectArray) {
        Entity entity;
        block5: {
            Entity entity2;
            block6: {
                long l = (Long)objectArray[0];
                l = i ^ l;
                entity2 = ClientComponent41.l.level.getEntity(AutoMine.x.B.y);
                CallSite callSite = ZkmStringPool.a("r", (long)-2454495132429777271L, (long)l);
                
                entity = entity2;
                if (callSite == null) break block5;
            
                if (entity != null) break block6;
                return null;
            }
            entity = entity2;
        }
        BlockPos blockPos = BlockPos.containing((Position)entity.position());
        int n = this.e.getX() - blockPos.getX();
        int n2 = this.e.getZ() - blockPos.getZ();
        return this.e.offset(n, 0, n2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] var1_1) {
        block12: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (BlockPos)var1_1[1];
            var2_2 = ClientComponent41.i ^ var2_2;
            var6_4 = ClientComponent41.l.level.getBlockState(var4_3);
            var5_5 = ZkmStringPool.a("r", (long)-5836730367396579943L, (long)var2_2);
            
            v0 = var6_4;
            if (var5_5 == null) return v0.isAir();
        
            {
                if (v0.getBlock() == Blocks.OBSIDIAN) break block12;
                ** if (var6_4.getBlock() == Blocks.BEDROCK) goto lbl25
            }
lbl24:
            // 1 sources

            return false;
        }
        v0 = ClientComponent41.l.level.getBlockState(var4_3.above());
        return v0.isAir();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x2291F82AF7B8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5515088482848903339L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                ClientComponent41.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

