/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.animal.equine.AbstractChestedHorse
 *  net.minecraft.world.entity.animal.equine.Llama
 *  net.minecraft.world.entity.vehicle.boat.ChestBoat
 *  net.minecraft.world.entity.vehicle.boat.ChestRaft
 *  net.minecraft.world.entity.vehicle.minecart.AbstractMinecartContainer
 *  net.minecraft.world.entity.vehicle.minecart.MinecartChest
 *  net.minecraft.world.entity.vehicle.minecart.MinecartFurnace
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.ChestBlock
 *  net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity
 *  net.minecraft.world.level.block.entity.BarrelBlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.ChestBlockEntity
 *  net.minecraft.world.level.block.entity.DispenserBlockEntity
 *  net.minecraft.world.level.block.entity.EnderChestBlockEntity
 *  net.minecraft.world.level.block.entity.HopperBlockEntity
 *  net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity
 *  net.minecraft.world.level.block.entity.TrappedChestBlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.ChestType
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent76;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Shader;
import dev.boze.client.utils.EntityHelper11;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor9;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.LongState19;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.vehicle.boat.ChestRaft;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecartContainer;
import net.minecraft.world.entity.vehicle.minecart.MinecartChest;
import net.minecraft.world.entity.vehicle.minecart.MinecartFurnace;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.TrappedChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Storages
extends Module
implements ClientAccessor9 {
    public static final Storages x;
    private final ValueSetting2 y;
    private final ClientComponent71 z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ToggleOption J;
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ToggleOption O;
    private final ValueSetting9 P;
    private final ValueSetting9 Q;
    private final ClientColorBindingImpl R;
    private final ClientColorBindingImpl S;
    private final ClientColorBindingImpl T;
    private final ClientColorBindingImpl U;
    private final ClientColorBindingImpl V;
    private final ClientColorBindingImpl W;
    private final ClientColorBindingImpl X;
    private final ClientColorBindingImpl Y;
    private final ClientColorBindingImpl Z;
    private final ClientColorBindingImpl aa;
    private final ClientColorBindingImpl ab;
    private final ClientColorBindingImpl ac;
    private int ad;
    private static final long bb;
    private static final Map fb;

    public Storages() {
        long l;
        long l2 = l = bb ^ 0x2F77FFDAB68EL;
        long l3 = l2 ^ 0x6E309C4A252EL;
        long l4 = l2 ^ 0x2C75BE79FE3EL;
        super("Storages", "Draws boxes around containers", HudGraphMode.Render, l4);
        this.y = new ValueSetting2("Range", 250, 10, 500, 10, "Maximum render distance");
        this.z = new ClientComponent71();
        this.A = new ToggleOption("Tracers", false, "Draw tracers");
        this.B = new ToggleOption("Shader", false, l3, "Apply line bloom to tracers\nThickness in Shader module controls bloom strength\n", (OptionBase)this.A);
        this.C = new ToggleOption("Chests", true, "Apply ESP to Chests");
        this.D = new ToggleOption("TrappedChests", true, "Apply ESP to Trapped Chests");
        this.E = new ToggleOption("Barrels", true, "Apply ESP to Barrels");
        this.F = new ToggleOption("EnderChests", true, "Apply ESP to Ender Chests");
        this.G = new ToggleOption("Shulkers", true, "Apply ESP to Shulkers");
        this.H = new ToggleOption("Dynamic", true, l3, "Use vanilla shulker colors", (OptionBase)this.G);
        this.I = new ToggleOption("Other", false, "Apply ESP to other containers");
        this.J = new ToggleOption("ChestBoats", true, "Apply ESP to Chest Boats");
        this.K = new ToggleOption("ChestRafts", true, "Apply ESP to Chest Rafts");
        this.L = new ToggleOption("ChestMinecarts", true, "Apply ESP to Chest Minecarts");
        this.M = new ToggleOption("FurnaceMinecarts", true, "Apply ESP to Furnace Minecarts");
        this.N = new ToggleOption("StorageMinecarts", true, "Apply ESP to Storage Minecarts");
        this.O = new ToggleOption("ChestAnimals", true, "Apply ESP to Donkeys/Mules/Llamas with chests");
        this.P = new ValueSetting9("Animate", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.Q = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.R = new ClientColorBindingImpl("Chest", ISO88591CryptoHelper3.B, "Color for chest boxes", this.C::a);
        this.S = new ClientColorBindingImpl("TrappedChest", ISO88591CryptoHelper3.C, "Color for trapped chest boxes", this.D::a);
        this.T = new ClientColorBindingImpl("Barrel", ISO88591CryptoHelper3.D, "Color for barrels", this.E::a);
        this.U = new ClientColorBindingImpl("EnderChest", ISO88591CryptoHelper3.E, "Color for ender chest boxes", this.F::a);
        this.V = new ClientColorBindingImpl("Shulker", ISO88591CryptoHelper3.F, "Color for shulker boxes", this.G::a);
        this.W = new ClientColorBindingImpl("Other", ISO88591CryptoHelper3.G, "Color for container boxes", this.I::a);
        this.X = new ClientColorBindingImpl("ChestBoat", ISO88591CryptoHelper3.B, "Color for chest boat boxes", this.J::a);
        this.Y = new ClientColorBindingImpl("ChestRaft", ISO88591CryptoHelper3.B, "Color for chest raft boxes", this.K::a);
        this.Z = new ClientColorBindingImpl("ChestMinecart", ISO88591CryptoHelper3.B, "Color for chest minecart boxes", this.L::a);
        this.aa = new ClientColorBindingImpl("FurnaceMinecart", ISO88591CryptoHelper3.G, "Color for furnace minecart boxes", this.M::a);
        this.ab = new ClientColorBindingImpl("StorageMinecart", ISO88591CryptoHelper3.B, "Color for storage minecart boxes", this.N::a);
        this.ac = new ClientColorBindingImpl("ChestAnimal", ISO88591CryptoHelper3.B, "Color for chest animal boxes", this.O::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(RenderHelper renderHelper) {
        float f;
        CallSite callSite;
        CallSite callSite2;
        double d;
        BlockEntity blockEntity;
        Jo8AebRenderHelper jo8AebRenderHelper;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        long l10;
        long l11;
        block44: {
            int n;
            boolean bl;
            long l12 = l11 = bb ^ 0x4D25C6E7B423L;
            l10 = l12 ^ 0x22D1DCDA914L;
            l9 = l12 ^ 0x4787D301940FL;
            l8 = l12 ^ 0x1F175CF84A65L;
            l7 = l12 ^ 0x698CB9F1AF7BL;
            l6 = l12 ^ 0x40146EEC95AFL;
            long l13 = l12 ^ 0x224CD10F7810L;
            l5 = l12 ^ 0x21A7D4EC0568L;
            long l14 = l12 ^ 0x330A96EDC374L;
            l4 = l12 ^ 0x4D6C170834C9L;
            l3 = l12 ^ 0x18F6755B154FL;
            l2 = l12 ^ 0x6F3B74921371L;
            l = l12 ^ 0x262EC39DAEF4L;
            this.ad = 0;
            jo8AebRenderHelper = null;
            CallSite callSite3 = ZkmStringPool.a("r", (long)4315422074024964216L, (long)l11);
            
            bl = this.A.a();
        
            {
                if (!bl) break block44;
            }
            boolean bl2 = this.B.a();
            
            
            if (!bl2) break block44;
        
            n = Shader.x.I.a(new Object[0]);
        
            Object[] objectArray = new Object[2];
            objectArray[1] = l14;
            objectArray[0] = n;
            ClientComponent71.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            jo8AebRenderHelper = ClientComponent71.a(objectArray2);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l8;
        Iterator<Object> iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)4320037715769733790L, (long)l11).iterator();
        while (iterator.hasNext()) {
            block45: {
                double d2;
                BlockEntity blockEntity2;
                blockEntity = (BlockEntity)iterator.next();
                
                blockEntity2 = blockEntity;
            
                {
                    if (blockEntity2 == null) continue;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = blockEntity;
                objectArray3[0] = l4;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)4098705833133944570L, (long)l11) == false) continue;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                d = new Vec3((double)blockEntity.getBlockPos().getX() + 0.5, (double)blockEntity.getBlockPos().getY() + 0.5, (double)blockEntity.getBlockPos().getZ() + 0.5).distanceTo(EntityHelper11.b(objectArray4));
                
                d2 = d;
            
                {
                    if (d2 > (double)this.y.a(new Object[0]).intValue()) continue;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = d;
                objectArray5[0] = l9;
                callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)4293153149136444603L, (long)l11);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l5;
                objectArray6[0] = blockEntity;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)4069260694094603026L, (long)l11);
                
                if (!this.A.a().booleanValue()) break block45;
            
                f = ((StringState9)((Object)callSite)).d * (float)callSite2;
                
                Object[] objectArray7 = new Object[10];
                objectArray7[9] = Float.valueOf(f);
                objectArray7[8] = Float.valueOf(f);
                objectArray7[7] = ((StringState9)((Object)callSite)).b;
                objectArray7[6] = (double)blockEntity.getBlockPos().getZ() + 0.5;
                objectArray7[5] = l10;
                objectArray7[4] = (double)blockEntity.getBlockPos().getY() + 0.5;
                objectArray7[3] = (double)blockEntity.getBlockPos().getX() + 0.5;
                objectArray7[2] = ClientComponent76.e.z;
                objectArray7[1] = ClientComponent76.e.y;
                objectArray7[0] = ClientComponent76.e.x;
                renderHelper.d.p(objectArray7);
            
                {
                    if (jo8AebRenderHelper == null) break block45;
                }
                Object[] objectArray8 = new Object[10];
                objectArray8[9] = Float.valueOf(f);
                objectArray8[8] = Float.valueOf(f);
                objectArray8[7] = ((StringState9)((Object)callSite)).b;
                objectArray8[6] = (double)blockEntity.getBlockPos().getZ() + 0.5;
                objectArray8[5] = l10;
                objectArray8[4] = (double)blockEntity.getBlockPos().getY() + 0.5;
                objectArray8[3] = (double)blockEntity.getBlockPos().getX() + 0.5;
                objectArray8[2] = ClientComponent76.e.z;
                objectArray8[1] = ClientComponent76.e.y;
                objectArray8[0] = ClientComponent76.e.x;
                jo8AebRenderHelper.p(objectArray8);
            }
            Object[] objectArray9 = new Object[5];
            objectArray9[4] = (double)callSite2;
            objectArray9[3] = callSite;
            objectArray9[2] = blockEntity;
            objectArray9[1] = renderHelper;
            objectArray9[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)4038661765776657293L, (long)l11);
            ++this.ad;
        }
        iterator = Storages.l.level.entitiesForRendering().iterator();
        while (true) {
            block46: {
                double d3;
                Object object;
                
                if (!iterator.hasNext()) break;
                object = iterator.next();
            
                blockEntity = (Entity)object;
                
                if (blockEntity == null) continue;
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = l3;
                objectArray10[0] = blockEntity;
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray10, (long)4163792093410363449L, (long)l11) == false) continue;
            
                Object[] objectArray11 = new Object[1];
                objectArray11[0] = l6;
                d = blockEntity.getEyePosition().distanceTo(EntityHelper11.b(objectArray11));
                
                d3 = d;
            
                {
                    if (d3 > (double)this.y.a(new Object[0]).intValue()) continue;
                }
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = d;
                objectArray12[0] = l9;
                callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)4293153149136444603L, (long)l11);
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l7;
                objectArray13[0] = blockEntity;
                callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray13, (long)4043633724731035912L, (long)l11);
                
                if (!this.A.a().booleanValue()) break block46;
            
                f = ((StringState9)((Object)callSite)).d * (float)callSite2;
                
                Object[] objectArray14 = new Object[10];
                objectArray14[9] = Float.valueOf(f);
                objectArray14[8] = Float.valueOf(f);
                objectArray14[7] = ((StringState9)((Object)callSite)).b;
                objectArray14[6] = blockEntity.getZ();
                objectArray14[5] = l10;
                objectArray14[4] = blockEntity.getY() + (double)(blockEntity.getBbHeight() / 2.0f);
                objectArray14[3] = blockEntity.getX();
                objectArray14[2] = ClientComponent76.e.z;
                objectArray14[1] = ClientComponent76.e.y;
                objectArray14[0] = ClientComponent76.e.x;
                renderHelper.d.p(objectArray14);
            
                {
                    if (jo8AebRenderHelper == null) break block46;
                }
                Object[] objectArray15 = new Object[10];
                objectArray15[9] = Float.valueOf(f);
                objectArray15[8] = Float.valueOf(f);
                objectArray15[7] = ((StringState9)((Object)callSite)).b;
                objectArray15[6] = blockEntity.getZ();
                objectArray15[5] = l10;
                objectArray15[4] = blockEntity.getY() + (double)(blockEntity.getBbHeight() / 2.0f);
                objectArray15[3] = blockEntity.getX();
                objectArray15[2] = ClientComponent76.e.z;
                objectArray15[1] = ClientComponent76.e.y;
                objectArray15[0] = ClientComponent76.e.x;
                jo8AebRenderHelper.p(objectArray15);
            }
            Object[] objectArray16 = new Object[5];
            objectArray16[4] = (double)callSite2;
            objectArray16[3] = callSite;
            objectArray16[2] = blockEntity;
            objectArray16[1] = l;
            objectArray16[0] = renderHelper;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray16, (long)4281197700093700228L, (long)l11);
            ++this.ad;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        ArrayList arrayList;
        long l = (Long)objectArray[0];
        long l2 = (l = bb ^ l) ^ 0x5A3475124F07L;
        ArrayList arrayList2 = new ArrayList();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        Iterator iterator = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-412091116160475720L, (long)l).iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-506058673043016863L, (long)l);
        block2: while (iterator.hasNext()) {
            LevelChunk levelChunk = (LevelChunk)iterator.next();
            
            do {
                if (l >= 0L) {
                    arrayList = arrayList2;
                    if (callSite == false) return arrayList;
                    arrayList.addAll(levelChunk.getBlockEntities().values());
                }
                if (callSite != false) continue block2;
            } while (l < 0L);
            break;
        
        }
        arrayList = arrayList2;
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        ArrayList<LevelChunk> arrayList = new ArrayList<LevelChunk>();
        int n = (Integer)Storages.l.options.renderDistance().get();
        int n2 = -n;
        CallSite callSite = ZkmStringPool.a("r", (long)4333854874410246264L, (long)l);
        while (n2 <= n) {
            CallSite callSite2;
            block11: {
                block12: {
                    int n3 = -n;
                    while (n3 <= n) {
                        CallSite callSite3;
                        block13: {
                            block14: {
                                block15: {
                                    LevelChunk levelChunk = Storages.l.level.getChunkSource().getChunkNow((int)Storages.l.player.getX() / 0 + n2, (int)Storages.l.player.getZ() / 0 + n3);
                                    
                                    callSite2 = callSite;
                                    if (l < 0L) break block11;
                                    if (callSite2 != false) break block12;
                                
                                    {
                                        callSite3 = callSite;
                                        if (l < 0L) break block13;
                                        if (callSite3 != false) break block14;
                                        if (levelChunk == null) break block15;
                                    }
                                    arrayList.add(levelChunk);
                                }
                                ++n3;
                            }
                            callSite3 = callSite;
                        }
                        if (callSite3 == false) continue;
                    }
                    if (l > 0L) {
                        ++n2;
                    }
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        double d;
        double d2;
        double d3;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                d3 = (Double)objectArray[1];
                l = bb ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)2609137149943117929L, (long)l);
                
                d2 = this.P.a(new Object[0]).floatValue();
                d = 0.0;
                if (callSite != false) break block5;
            
                if (d2 != d) break block6;
                return 1.0;
            }
            d2 = 1.0 - (double)this.P.a(new Object[0]).floatValue();
            d = this.y.a(new Object[0]).intValue();
        }
        double d4 = d2 * d;
        double d5 = Mth.clamp((double)((d3 - d4) / ((double)this.y.a(new Object[0]).intValue() - d4)), (double)0.0, (double)1.0);
        return 1.0 - d5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] var1_1) {
        block57: {
            block55: {
                block56: {
                    block53: {
                        block54: {
                            block51: {
                                block52: {
                                    block49: {
                                        block50: {
                                            block47: {
                                                block48: {
                                                    var3_2 = (Long)var1_1[0];
                                                    var2_3 = (BlockEntity)var1_1[1];
                                                    var3_2 = Storages.bb ^ var3_2;
                                                    var5_4 = ZkmStringPool.a("r", (long)-8866586553360852817L, (long)var3_2);
                                                    
                                                    v0 = var2_3 instanceof TrappedChestBlockEntity;
                                                    if (var5_4 != false) break block47;
                                                
                                                    {
                                                        if (!v0) break block48;
                                                        return this.D.a();
                                                    }
                                                }
                                                v0 = var2_3 instanceof EnderChestBlockEntity;
                                            }
                                            
                                            v3 = var5_4;
                                            if (var3_2 >= 0L) {
                                                if (v3 != false) break block49;
                                            }
                                            ** GOTO lbl38
                                        
                                            {
                                                if (!v0) break block50;
                                                return this.F.a();
                                            }
                                        }
                                        v0 = var2_3 instanceof ChestBlockEntity;
                                    }
                                    
                                    v3 = var5_4;
lbl38:
                                    // 2 sources

                                    if (var3_2 >= 0L) {
                                        if (v3 != false) break block51;
                                    }
                                    ** GOTO lbl54
                                
                                    {
                                        if (!v0) break block52;
                                        return this.C.a();
                                    }
                                }
                                v0 = var2_3 instanceof BarrelBlockEntity;
                            }
                            
                            v3 = var5_4;
lbl54:
                            // 2 sources

                            if (var3_2 > 0L) {
                                if (v3 != false) break block53;
                            }
                            ** GOTO lbl70
                        
                            {
                                if (!v0) break block54;
                                return this.E.a();
                            }
                        }
                        v0 = var2_3 instanceof ShulkerBoxBlockEntity;
                    }
                    
                    v3 = var5_4;
lbl70:
                    // 2 sources

                    if (var3_2 >= 0L) {
                        if (v3 != false) break block55;
                    }
                    ** GOTO lbl86
                
                    {
                        if (!v0) break block56;
                        return this.G.a();
                    }
                }
                v0 = var2_3 instanceof AbstractFurnaceBlockEntity;
            }
            
            v3 = var5_4;
lbl86:
            // 2 sources

            if (v3 != false) return v0;
        
            {
                if (v0) break block57;
                v0 = var2_3 instanceof DispenserBlockEntity;
                if (var5_4 != false) return v0;
            }
            if (var3_2 < 0L) return v0;
            if (!v0) {
                if (var2_3 instanceof HopperBlockEntity == false) return false;
            }
        }
        v0 = this.I.a();
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        block63: {
            block60: {
                block61: {
                    block62: {
                        block58: {
                            block59: {
                                block56: {
                                    block57: {
                                        block54: {
                                            block55: {
                                                block52: {
                                                    block53: {
                                                        block50: {
                                                            block51: {
                                                                var4_2 = (Entity)var1_1[0];
                                                                var2_3 = (Long)var1_1[1];
                                                                var2_3 = Storages.bb ^ var2_3;
                                                                var5_4 = ZkmStringPool.a("r", (long)-6354550829367645109L, (long)var2_3);
                                                                
                                                                v0 = var4_2 instanceof ChestBoat;
                                                                if (var5_4 == false) break block50;
                                                            
                                                                {
                                                                    if (!v0) break block51;
                                                                    return this.J.a();
                                                                }
                                                            }
                                                            v0 = var4_2 instanceof ChestRaft;
                                                        }
                                                        
                                                        v3 = var5_4;
                                                        if (var2_3 >= 0L) {
                                                            if (v3 == false) break block52;
                                                        }
                                                        ** GOTO lbl38
                                                    
                                                        {
                                                            if (!v0) break block53;
                                                            return this.K.a();
                                                        }
                                                    }
                                                    v0 = var4_2 instanceof MinecartChest;
                                                }
                                                
                                                v3 = var5_4;
lbl38:
                                                // 2 sources

                                                if (var2_3 > 0L) {
                                                    if (v3 == false) break block54;
                                                }
                                                ** GOTO lbl54
                                            
                                                {
                                                    if (!v0) break block55;
                                                    return this.L.a();
                                                }
                                            }
                                            v0 = var4_2 instanceof MinecartFurnace;
                                        }
                                        
                                        v3 = var5_4;
lbl54:
                                        // 2 sources

                                        if (var2_3 >= 0L) {
                                            if (v3 == false) break block56;
                                        }
                                        ** GOTO lbl70
                                    
                                        {
                                            if (!v0) break block57;
                                            return this.M.a();
                                        }
                                    }
                                    v0 = var4_2 instanceof AbstractMinecartContainer;
                                }
                                
                                v3 = var5_4;
lbl70:
                                // 2 sources

                                if (var2_3 > 0L) {
                                    if (v3 == false) break block58;
                                }
                                ** GOTO lbl86
                            
                                {
                                    if (!v0) break block59;
                                    return this.N.a();
                                }
                            }
                            v0 = var4_2 instanceof AbstractChestedHorse;
                        }
                        
                        v3 = var5_4;
lbl86:
                        // 2 sources

                        if (var2_3 > 0L) {
                            if (v3 == false) break block60;
                            if (!v0) break block61;
                        }
                        ** GOTO lbl121
                    
                        var6_5 = (AbstractChestedHorse)var4_2;
                        
                        v13 = this.O.a();
                        v14 = var5_4;
                        if (var2_3 >= 0L) {
                            if (v14 == false) break block62;
                        }
                        ** GOTO lbl111
                    
                        {
                            if (v13 == false) return false;
                        }
                        v13 = var6_5.hasChest();
                    }
                    
                    v14 = var5_4;
lbl111:
                    // 2 sources

                    if (v14 == false) return v13;
                    if (v13 == false) return false;
                    return true;
                
                }
                v0 = var4_2 instanceof Llama;
            }
            
            v3 = var5_4;
lbl121:
            // 2 sources

            if (v3 == false) return v0;
            if (v0 == false) return false;
        
            var7_6 = (Llama)var4_2;
            
            v19 = this.O.a();
            v20 = var5_4;
            if (var2_3 > 0L) {
                if (v20 == false) break block63;
            }
            ** GOTO lbl144
        
            {
                if (v19 == false) return false;
            }
            v19 = var7_6.hasChest();
        }
        
        v20 = var5_4;
lbl144:
        // 2 sources

        if (v20 == false) return v19;
        if (v19 == false) return false;
        return true;
    
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private StringState9 a(Object[] var1_1) {
        block40: {
            block39: {
                block37: {
                    block38: {
                        block35: {
                            block36: {
                                block33: {
                                    block34: {
                                        block31: {
                                            block32: {
                                                var2_2 = (BlockEntity)var1_1[0];
                                                var3_3 = (Long)var1_1[1];
                                                v0 = var3_3 = Storages.bb ^ var3_3;
                                                var5_4 = v0 ^ 133481712147573L;
                                                var7_5 = v0 ^ 49662203660836L;
                                                var9_6 = ZkmStringPool.a("r", (long)-5380989797176186610L, (long)var3_3);
                                                
                                                v1 = var2_2 instanceof TrappedChestBlockEntity;
                                                if (var9_6 != false) break block31;
                                            
                                                if (!v1) break block32;
                                                return this.S.a(new Object[0]);
                                            }
                                            v1 = var2_2 instanceof EnderChestBlockEntity;
                                        }
                                        
                                        v4 = var9_6;
                                        if (var3_3 < 0L) ** GOTO lbl40
                                        if (v4 != false) break block33;
                                    
                                        if (!v1) break block34;
                                        return this.U.a(new Object[0]);
                                    }
                                    v1 = var2_2 instanceof ChestBlockEntity;
                                }
                                
                                v4 = var9_6;
lbl40:
                                // 2 sources

                                if (var3_3 < 0L) ** GOTO lbl55
                                if (v4 != false) break block35;
                            
                                if (!v1) break block36;
                                return this.R.a(new Object[0]);
                            }
                            v1 = var2_2 instanceof BarrelBlockEntity;
                        }
                        
                        v4 = var9_6;
lbl55:
                        // 2 sources

                        if (v4 != false) break block37;
                    
                        if (!v1) break block38;
                        return this.T.a(new Object[0]);
                    }
                    
                    v11 = var2_2;
                    if (var9_6 != false) break block39;
                    v1 = v11 instanceof ShulkerBoxBlockEntity;
                
                }
                if (!v1) return this.W.a(new Object[0]);
                v11 = var2_2;
            }
            var10_7 = (ShulkerBoxBlockEntity)v11;
            v13 = this;
            if (var9_6 != false) return v13.V.a(new Object[0]);
            
            if (v13.H.a().booleanValue()) {
            }
        
            if (var10_7.getColor() == null) break block40;
            return new StringState9(new IntState5(var5_4, var10_7.getColor().getTextureDiffuseColor()), this.V.a((Object[])new Object[0]).c, var7_5, this.V.a((Object[])new Object[0]).d);
            {
                catch (MatchException v15) {
                    
                    throw ZkmStringPool.a("r", (Object)v15, (long)-5411896843099481185L, (long)var3_3);
                
                }
            }
        }
        v13 = this;
        return v13.V.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private StringState9 b(Object[] var1_1) {
        block46: {
            block44: {
                block45: {
                    block42: {
                        block43: {
                            block40: {
                                block41: {
                                    block38: {
                                        block39: {
                                            block36: {
                                                block37: {
                                                    var4_2 = (Entity)var1_1[0];
                                                    var2_3 = (Long)var1_1[1];
                                                    var2_3 = Storages.bb ^ var2_3;
                                                    var5_4 = ZkmStringPool.a("r", (long)2153961740877567615L, (long)var2_3);
                                                    
                                                    v0 = var4_2 instanceof ChestBoat;
                                                    if (var5_4 == false) break block36;
                                                
                                                    {
                                                        if (!v0) break block37;
                                                        return this.X.a(new Object[0]);
                                                    }
                                                }
                                                v0 = var4_2 instanceof ChestRaft;
                                            }
                                            
                                            v3 = var5_4;
                                            if (var2_3 >= 0L) {
                                                if (v3 == false) break block38;
                                            }
                                            ** GOTO lbl38
                                        
                                            {
                                                if (!v0) break block39;
                                                return this.Y.a(new Object[0]);
                                            }
                                        }
                                        v0 = var4_2 instanceof MinecartChest;
                                    }
                                    
                                    v3 = var5_4;
lbl38:
                                    // 2 sources

                                    if (var2_3 >= 0L) {
                                        if (v3 == false) break block40;
                                    }
                                    ** GOTO lbl54
                                
                                    {
                                        if (!v0) break block41;
                                        return this.Z.a(new Object[0]);
                                    }
                                }
                                v0 = var4_2 instanceof MinecartFurnace;
                            }
                            
                            v3 = var5_4;
lbl54:
                            // 2 sources

                            if (var2_3 >= 0L) {
                                if (v3 == false) break block42;
                            }
                            ** GOTO lbl70
                        
                            {
                                if (!v0) break block43;
                                return this.aa.a(new Object[0]);
                            }
                        }
                        v0 = var4_2 instanceof AbstractMinecartContainer;
                    }
                    
                    v3 = var5_4;
lbl70:
                    // 2 sources

                    if (var2_3 > 0L) {
                        if (v3 == false) break block44;
                    }
                    ** GOTO lbl87
                
                    {
                        if (!v0) break block45;
                        return this.ab.a(new Object[0]);
                    }
                }
                v0 = var4_2 instanceof AbstractChestedHorse;
            }
            
            if (var2_3 <= 0L) break block46;
            v3 = var5_4;
lbl87:
            // 2 sources

            if (v3 == false) break block46;
        
            {
                if (v0 != false) return this.ac.a(new Object[0]);
            }
            v0 = var4_2 instanceof Llama;
        }
        
        if (v0 == false) return this.W.a(new Object[0]);
        return this.ac.a(new Object[0]);
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        BlockState blockState;
        int n;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        long l;
        double d7;
        StringState9 stringState9;
        RenderHelper renderHelper;
        block42: {
            double d8;
            boolean bl;
            double d9;
            long l2;
            block40: {
                long l3;
                block41: {
                    CallSite callSite;
                    block38: {
                        block39: {
                            block36: {
                                block37: {
                                    block35: {
                                        boolean bl2;
                                        block34: {
                                            BlockEntity blockEntity;
                                            block31: {
                                                block32: {
                                                    BlockState blockState2;
                                                    long l4;
                                                    block33: {
                                                        BlockState blockState3;
                                                        l2 = (Long)objectArray[0];
                                                        renderHelper = (RenderHelper)objectArray[1];
                                                        blockEntity = (BlockEntity)objectArray[2];
                                                        stringState9 = (StringState9)objectArray[3];
                                                        d7 = (Double)objectArray[4];
                                                        long l5 = l2 = bb ^ l2;
                                                        l4 = l5 ^ 0x12ED1EE972E9L;
                                                        l = l5 ^ 0x53F12712B0AEL;
                                                        l3 = l5 ^ 0x79958D732CFCL;
                                                        d6 = blockEntity.getBlockPos().getX();
                                                        d5 = blockEntity.getBlockPos().getY();
                                                        d4 = blockEntity.getBlockPos().getZ();
                                                        d3 = blockEntity.getBlockPos().getX() + 1;
                                                        d2 = blockEntity.getBlockPos().getY() + 1;
                                                        d = blockEntity.getBlockPos().getZ() + 1;
                                                        n = 0;
                                                        callSite = ZkmStringPool.a("r", (long)-6778358904827303307L, (long)l2);
                                                        
                                                        bl2 = blockEntity instanceof ChestBlockEntity;
                                                        if (callSite == false) break block31;
                                                        if (!bl2) break block32;
                                                    
                                                        blockState = Storages.l.level.getBlockState(blockEntity.getBlockPos());
                                                        
                                                        blockState3 = blockState;
                                                    
                                                        {
                                                            if (blockState3.getBlock() == Blocks.CHEST) break block33;
                                                            if (blockState.getBlock() != Blocks.TRAPPED_CHEST) break block32;
                                                        }
                                                    }
                                                    
                                                    
                                                    if (blockState.getValue((Property)ChestBlock.TYPE) == ChestType.SINGLE) break block32;
                                                
                                                    blockState2 = blockState;
                                                
                                                    Object[] objectArray2 = new Object[2];
                                                    objectArray2[1] = l4;
                                                    objectArray2[0] = ChestBlock.getConnectedDirection((BlockState)blockState2);
                                                    n = LongState19.a(objectArray2);
                                                }
                                                bl2 = blockEntity instanceof ChestBlockEntity;
                                            }
                                            
                                            if (callSite == false) break block34;
                                        
                                            {
                                                if (bl2) break block35;
                                            }
                                            bl2 = blockEntity instanceof EnderChestBlockEntity;
                                        }
                                        if (!bl2) break block42;
                                    }
                                    d9 = 0.0625;
                                    
                                    Object[] objectArray3 = new Object[3];
                                    objectArray3[2] = 32;
                                    objectArray3[1] = n;
                                    objectArray3[0] = l3;
                                    bl = LongState19.a(objectArray3);
                                    if (callSite == false) break block36;
                                    if (!bl) break block37;
                                
                                    d6 += d9;
                                }
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = 8;
                                objectArray4[1] = n;
                                objectArray4[0] = l3;
                                bl = LongState19.a(objectArray4);
                            }
                            
                            if (callSite == false) break block38;
                            if (!bl) break block39;
                        
                            d4 += d9;
                        }
                        Object[] objectArray5 = new Object[3];
                        objectArray5[2] = 64;
                        objectArray5[1] = n;
                        objectArray5[0] = l3;
                        bl = LongState19.a(objectArray5);
                    }
                    
                    if (callSite == false) break block40;
                    if (!bl) break block41;
                
                    d3 -= d9;
                }
                d2 -= d9 * 2.0;
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = 16;
                objectArray6[1] = n;
                objectArray6[0] = l3;
                bl = LongState19.a(objectArray6);
            }
            
            if (!bl) break block42;
            d8 = d - d9;
        
            d = d8;
        }
        blockState = new AABB(d6, d5, d4, d3, d2, d);
        Object[] objectArray7 = new Object[9];
        objectArray7[8] = n;
        objectArray7[7] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
        objectArray7[6] = LinesTrianglesMode2.Full;
        objectArray7[5] = l;
        objectArray7[4] = Float.valueOf(stringState9.d * (float)d7);
        objectArray7[3] = Float.valueOf(stringState9.c * (float)d7);
        objectArray7[2] = stringState9.b;
        objectArray7[1] = blockState;
        objectArray7[0] = renderHelper;
        this.z.m(objectArray7);
    }

    private void b(Object[] objectArray) {
        RenderHelper renderHelper = (RenderHelper)objectArray[0];
        long l = (Long)objectArray[1];
        Entity entity = (Entity)objectArray[2];
        StringState9 stringState9 = (StringState9)objectArray[3];
        double d = (Double)objectArray[4];
        long l2 = (l = bb ^ l) ^ 0x1AE4901D0D2BL;
        AABB aABB = entity.getBoundingBox();
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = 0;
        objectArray2[7] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
        objectArray2[6] = LinesTrianglesMode2.Full;
        objectArray2[5] = l2;
        objectArray2[4] = Float.valueOf(stringState9.d * (float)d);
        objectArray2[3] = Float.valueOf(stringState9.c * (float)d);
        objectArray2[2] = stringState9.b;
        objectArray2[1] = aABB;
        objectArray2[0] = renderHelper;
        this.z.m(objectArray2);
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.ad);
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
        block146: {
            block171: {
                CallSite callSite;
                long l;
                block170: {
                    block168: {
                        block169: {
                            boolean bl;
                            block166: {
                                block167: {
                                    boolean bl2;
                                    block164: {
                                        block165: {
                                            boolean bl3;
                                            block162: {
                                                block163: {
                                                    boolean bl4;
                                                    block160: {
                                                        block161: {
                                                            boolean bl5;
                                                            block158: {
                                                                block159: {
                                                                    boolean bl6;
                                                                    block156: {
                                                                        block157: {
                                                                            block154: {
                                                                                block155: {
                                                                                    boolean bl7;
                                                                                    block152: {
                                                                                        block153: {
                                                                                            boolean bl8;
                                                                                            block150: {
                                                                                                block151: {
                                                                                                    boolean bl9;
                                                                                                    block148: {
                                                                                                        block149: {
                                                                                                            boolean bl10;
                                                                                                            block147: {
                                                                                                                block145: {
                                                                                                                    l = (Long)objectArray[0];
                                                                                                                    long l2 = l ^ 0x460BEEF122CEL;
                                                                                                                    callSite = ZkmStringPool.a("r", (long)-5809378482974493892L, (long)l);
                                                                                                                    
                                                                                                                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-5915870765862255493L, (long)l);
                                                                                                                    if (callSite != false) break block145;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (object == false) break block146;
                                                                                                                    }
                                                                                                                    Object[] objectArray2 = new Object[1];
                                                                                                                    objectArray2[0] = l2;
                                                                                                                    object = this.z.a(objectArray2);
                                                                                                                }
                                                                                                                
                                                                                                                if (callSite != false) break block147;
                                                                                                            
                                                                                                                {
                                                                                                                    if (object == false) break block146;
                                                                                                                }
                                                                                                                object = this.C.a();
                                                                                                            }
                                                                                                            
                                                                                                            if (callSite != false) break block148;
                                                                                                        
                                                                                                            {
                                                                                                                if (object == false) break block149;
                                                                                                                bl10 = this.R.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                                                            }
                                                                                                            if (!bl10) break block171;
                                                                                                        }
                                                                                                        object = this.D.a();
                                                                                                    }
                                                                                                    
                                                                                                    if (callSite != false) break block150;
                                                                                                
                                                                                                    {
                                                                                                        if (object == false) break block151;
                                                                                                        bl9 = this.S.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                                                    }
                                                                                                    if (!bl9) break block171;
                                                                                                }
                                                                                                object = this.E.a();
                                                                                            }
                                                                                            
                                                                                            if (callSite != false) break block152;
                                                                                        
                                                                                            {
                                                                                                if (object == false) break block153;
                                                                                                bl8 = this.T.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                                            }
                                                                                            if (!bl8) break block171;
                                                                                        }
                                                                                        object = this.F.a();
                                                                                    }
                                                                                    
                                                                                    if (callSite != false) break block154;
                                                                                
                                                                                    {
                                                                                        if (object == false) break block155;
                                                                                        bl7 = this.U.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                                    }
                                                                                    if (!bl7) break block171;
                                                                                }
                                                                                object = this.G.a();
                                                                            }
                                                                            
                                                                            if (callSite != false) break block156;
                                                                        
                                                                            {
                                                                                if (object == false) break block157;
                                                                                if (this.H.a().booleanValue()) break block157;
                                                                            }
                                                                            boolean bl11 = this.V.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                            if (!bl11) break block171;
                                                                        }
                                                                        object = this.I.a();
                                                                    }
                                                                    
                                                                    if (callSite != false) break block158;
                                                                
                                                                    {
                                                                        if (object == false) break block159;
                                                                        bl6 = this.W.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                                    }
                                                                    if (!bl6) break block171;
                                                                }
                                                                object = this.J.a();
                                                            }
                                                            
                                                            if (callSite != false) break block160;
                                                        
                                                            {
                                                                if (object == false) break block161;
                                                                bl5 = this.X.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                            }
                                                            if (!bl5) break block171;
                                                        }
                                                        object = this.K.a();
                                                    }
                                                    
                                                    if (callSite != false) break block162;
                                                
                                                    {
                                                        if (object == false) break block163;
                                                        bl4 = this.Y.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                                    }
                                                    if (!bl4) break block171;
                                                }
                                                object = this.L.a();
                                            }
                                            
                                            if (callSite != false) break block164;
                                        
                                            {
                                                if (object == false) break block165;
                                                bl3 = this.Z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                            }
                                            if (!bl3) break block171;
                                        }
                                        object = this.M.a();
                                    }
                                    
                                    if (callSite != false) break block166;
                                
                                    {
                                        if (object == false) break block167;
                                        bl2 = this.aa.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                                    }
                                    if (!bl2) break block171;
                                }
                                object = this.N.a();
                            }
                            
                            if (callSite != false) break block168;
                        
                            {
                                if (object == false) break block169;
                                bl = this.ab.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                            }
                            if (!bl) break block171;
                        }
                        object = this.O.a();
                    }
                    
                    if (callSite != false) break block170;
                
                    {
                        if (object == false) break block146;
                    }
                    object = this.ac.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                }
                
                if (callSite != false) return (boolean)object;
                if (object != false) break block146;
            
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
        block146: {
            block150: {
                CallSite callSite;
                long l;
                block171: {
                    block169: {
                        block170: {
                            block167: {
                                block168: {
                                    block165: {
                                        block166: {
                                            block163: {
                                                block164: {
                                                    block161: {
                                                        block162: {
                                                            block159: {
                                                                block160: {
                                                                    block157: {
                                                                        block158: {
                                                                            block155: {
                                                                                block156: {
                                                                                    block153: {
                                                                                        block154: {
                                                                                            block151: {
                                                                                                block152: {
                                                                                                    block148: {
                                                                                                        block149: {
                                                                                                            block147: {
                                                                                                                block145: {
                                                                                                                    l = (Long)objectArray[0];
                                                                                                                    long l2 = l ^ 0x4905FFD882D5L;
                                                                                                                    callSite = ZkmStringPool.a("r", (long)999302865601168965L, (long)l);
                                                                                                                    
                                                                                                                    object = ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                                                                                                                    if (callSite == false) break block145;
                                                                                                                
                                                                                                                    {
                                                                                                                        if (object == false) break block146;
                                                                                                                    }
                                                                                                                    Object[] objectArray2 = new Object[1];
                                                                                                                    objectArray2[0] = l2;
                                                                                                                    object = this.z.a(objectArray2);
                                                                                                                }
                                                                                                                
                                                                                                                if (callSite == false) break block147;
                                                                                                            
                                                                                                                {
                                                                                                                    if (object == false) break block146;
                                                                                                                }
                                                                                                                object = this.C.a();
                                                                                                            }
                                                                                                            
                                                                                                            if (callSite == false) break block148;
                                                                                                        
                                                                                                            {
                                                                                                                if (object == false) break block149;
                                                                                                                if (this.R.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                                                            }
                                                                                                        }
                                                                                                        object = this.D.a();
                                                                                                    }
                                                                                                    
                                                                                                    if (callSite == false) break block151;
                                                                                                
                                                                                                    {
                                                                                                        if (object == false) break block152;
                                                                                                        if (this.S.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                                                    }
                                                                                                }
                                                                                                object = this.E.a();
                                                                                            }
                                                                                            
                                                                                            if (callSite == false) break block153;
                                                                                        
                                                                                            {
                                                                                                if (object == false) break block154;
                                                                                                if (this.T.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                                            }
                                                                                        }
                                                                                        object = this.F.a();
                                                                                    }
                                                                                    
                                                                                    if (callSite == false) break block155;
                                                                                
                                                                                    {
                                                                                        if (object == false) break block156;
                                                                                        if (this.U.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                                    }
                                                                                }
                                                                                object = this.G.a();
                                                                            }
                                                                            
                                                                            if (callSite == false) break block157;
                                                                        
                                                                            {
                                                                                if (object == false) break block158;
                                                                                if (this.H.a().booleanValue()) break block158;
                                                                            }
                                                                            if (this.V.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                        }
                                                                        object = this.I.a();
                                                                    }
                                                                    
                                                                    if (callSite == false) break block159;
                                                                
                                                                    {
                                                                        if (object == false) break block160;
                                                                        if (this.W.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                                    }
                                                                }
                                                                object = this.J.a();
                                                            }
                                                            
                                                            if (callSite == false) break block161;
                                                        
                                                            {
                                                                if (object == false) break block162;
                                                                if (this.X.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                            }
                                                        }
                                                        object = this.K.a();
                                                    }
                                                    
                                                    if (callSite == false) break block163;
                                                
                                                    {
                                                        if (object == false) break block164;
                                                        if (this.Y.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                                    }
                                                }
                                                object = this.L.a();
                                            }
                                            
                                            if (callSite == false) break block165;
                                        
                                            {
                                                if (object == false) break block166;
                                                if (this.Z.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                            }
                                        }
                                        object = this.M.a();
                                    }
                                    
                                    if (callSite == false) break block167;
                                
                                    {
                                        if (object == false) break block168;
                                        if (this.aa.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                                    }
                                }
                                object = this.N.a();
                            }
                            
                            if (callSite == false) break block169;
                        
                            {
                                if (object == false) break block170;
                                if (this.ab.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper) break block150;
                            }
                        }
                        object = this.O.a();
                    }
                    
                    if (callSite == false) break block171;
                
                    {
                        if (object == false) break block146;
                    }
                    object = this.ac.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
                }
                
                if (callSite == false) return (boolean)object;
                if (object == false) break block146;
            
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    static {
        bb = 128389777754492L;
        fb = new HashMap(13);
        x = new Storages();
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

