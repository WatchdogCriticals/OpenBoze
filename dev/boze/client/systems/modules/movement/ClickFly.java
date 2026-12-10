/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemUseAnimation
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.OnceRightClickMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent147;
import dev.boze.client.gui.components.ClientComponent148;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.render.Freecam;
import dev.boze.client.utils.ClientHelper3;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.VectorHelper9;
import dev.boze.client.utils.data.ClientData46;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState17;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClickFly
extends Module {
    public static final ClickFly x;
    private final ToggleOption y;
    private final ClientColorBindingImpl z;
    private final ToggleOption A;
    private final ClientColorBindingImpl B;
    private final SliderOption C;
    private final SliderOption D;
    private final ToggleOption E;
    private final ModeOption F;
    private final KeybindSetting G;
    private final ClientData46 H;
    private ClientComponent147 I;
    private boolean J;
    private BlockPos K;
    private VectorHelper9 L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    private ClickFly() {
        long l;
        long l2 = l = M ^ 0x523D6768B249L;
        long l3 = l2 ^ 0x6745DC94C384L;
        long l4 = l2 ^ 0x65CA4E8A9BB7L;
        super("ClickFly", "Automatically flies to the block you're looking at\nWon't work on most servers, apart from:\n - Servers with no anti-cheat\n - Servers where Trident GrimDisabler works\n", HudGraphMode.Movement, l4);
        this.y = new ToggleOption("Render", true, "Render the block you're looking at");
        this.z = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.i, "Color for blocks", (OptionBase)this.y);
        this.A = new ToggleOption("RenderDest", true, "Render the block you're flying to");
        this.B = new ClientColorBindingImpl(l3, "DestColor", ISO88591CryptoHelper3.i, "Color for destination", (OptionBase)this.A);
        this.C = new SliderOption("MaxDist", 64.0, 4.5, 256.0, 0.5, "Max distance to teleport to");
        this.D = new SliderOption("Speed", 5.0, 3.0, 10.0, 0.01, "Maximum speed to move at\nAround 5 works consistently on 2b2t\n");
        this.E = new ToggleOption("AlwaysTop", false, "Always fly to the top of the block");
        this.F = new ModeOption("Mode", OnceRightClickMode.RightClick, "Mode to use for ClickFly\n - Once: Teleports you to the block you're looking at on enable\n - RightClick: Teleports you to the block you're looking at when you right click\n - Bind: Teleports you to the block you're looking at when you press the bind key\n");
        this.G = new KeybindSetting("Bind", ClientComponent113.b(new Object[]{(int)Q}), "Bind for ClickFly", () -> {
            boolean bl;
            long l = M ^ 0x15EE0A0FD648L;
            
            bl = this.F.a() == OnceRightClickMode.Bind;
        
            return bl;
        });
        this.H = new ClientData46(true, true, true, false);
        this.I = null;
        this.J = false;
        this.K = null;
        this.L = null;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.y}}, (long)6800587958812648320L, (long)l);
    }

    private void a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = M ^ l) ^ 0x466E36B8A794L;
        long l3 = l2 >>> 8;
        int n = (int)(l2 << 56 >>> 56);
        this.I = new ClientComponent147(blockPos, l3, this.H, (byte)n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block9: {
            block10: {
                block7: {
                    ClickFly clickFly;
                    block8: {
                        long l = (Long)objectArray[0];
                        this.I = null;
                        CallSite callSite = ZkmStringPool.a("r", (long)-452416080885410232L, (long)l);
                        
                        clickFly = this;
                        if (callSite == null) break block7;
                    
                        {
                            if (clickFly.F.a() != OnceRightClickMode.Once) break block8;
                        }
                        this.J = true;
                        if (l <= 0L) break block9;
                        break block10;
                    }
                    clickFly = this;
                }
                clickFly.J = false;
            }
            this.L = null;
            this.K = null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        CallSite callSite;
        ClickFly clickFly;
        long l;
        long l2;
        long l3;
        long l4;
        block25: {
            ClickFly clickFly2;
            long l5 = l4 = M ^ 0x50557C3610FDL;
            l3 = l5 ^ 0x23FDD61D6A00L;
            l2 = l5 ^ 0x7FD843D4D508L;
            l = l5 ^ 0x6E1B56190852L;
            long l6 = l5 ^ 0x38AACD0F94C6L;
            CallSite callSite2 = ZkmStringPool.a("r", (long)-98639293312822959L, (long)l4);
            
            clickFly2 = this;
        
            {
                if (clickFly2.L == null) break block25;
                if (this.A.a() == false) return;
            }
            
            if (this.K == null) return;
            Object[] objectArray = new Object[5];
            objectArray[4] = 0;
            objectArray[3] = LinesTrianglesMode2.Full;
            objectArray[2] = l6;
            objectArray[1] = this.B.a(new Object[0]);
            objectArray[0] = new AABB(this.K);
            renderHelper.d.f(objectArray);
            return;
        
        }
        
        
        if (this.y.a() == false) return;
    
        clickFly = this;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l3;
        CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)clickFly, (Object)objectArray, (long)-118032545358047054L, (long)l4);
        
        if (callSite3 == null) return;
    
        
        
        if (!(callSite3 instanceof BlockHitResult)) return;
    
        callSite = callSite3;
    
        BlockHitResult blockHitResult = (BlockHitResult)callSite;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = blockHitResult;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = l2;
        objectArray3[2] = renderHelper.d;
        objectArray3[1] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-195125566592776526L, (long)l4);
        objectArray3[0] = new AABB(blockHitResult.getBlockPos());
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-236764189636272954L, (long)l4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState17 moduleState17) {
        Object object;
        block67: {
            VectorHelper9 vectorHelper9;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            block66: {
                block61: {
                    block62: {
                        boolean bl;
                        long l4;
                        long l5;
                        block65: {
                            boolean bl2;
                            long l6;
                            long l7;
                            block64: {
                                ClientComponent147 clientComponent147;
                                block63: {
                                    ClickFly clickFly;
                                    long l8 = l3 = M ^ 0xC2128914624L;
                                    l2 = l8 ^ 0x400048C2AC3CL;
                                    long l9 = l8 ^ 0x2BAA4621C047L;
                                    long l10 = l8 ^ 0x7F8982BA3CD9L;
                                    long l11 = l8 ^ 0x326F02BE5E8BL;
                                    l5 = l8 ^ 0x2E698470E362L;
                                    l = l8 ^ 0x85F3B67DBE9L;
                                    l7 = l8 ^ 0x2A5EE0A12A5BL;
                                    l6 = l8 ^ 0x113921D71D25L;
                                    l4 = l8 ^ 0x2653198BCE27L;
                                    callSite = ZkmStringPool.a("r", (long)-6307066558773016696L, (long)l3);
                                    
                                    vectorHelper9 = this.L;
                                    if (callSite == null) break block61;
                                
                                    {
                                        if (vectorHelper9 != null) break block62;
                                        clickFly = this;
                                    }
                                    if (clickFly.J) {
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l10;
                                        object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6303361133254750613L, (long)l3);
                                        
                                        if (object == null) break block63;
                                    
                                        {
                                            Object object2 = object;
                                            if (!(object2 instanceof BlockHitResult)) break block63;
                                        }
                                        BlockHitResult blockHitResult = (BlockHitResult)object;
                                        Object[] objectArray2 = new Object[2];
                                        objectArray2[1] = l11;
                                        objectArray2[0] = blockHitResult;
                                        BlockPos blockPos = blockHitResult.getBlockPos().relative((Direction)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6083349205525245845L, (long)l3));
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l9;
                                        objectArray3[0] = blockPos;
                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6135869723989348678L, (long)l3);
                                        this.K = blockPos;
                                        this.J = false;
                                    }
                                }
                                
                                clientComponent147 = this.I;
                            
                                {
                                    if (clientComponent147 != null) break block64;
                                    if (this.F.a() != OnceRightClickMode.Once) return;
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l2;
                                objectArray[0] = false;
                                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6081996792413120004L, (long)l3);
                                return;
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l7;
                            this.I.a(objectArray);
                            
                            bl2 = this.I.r(new Object[0]);
                        
                            {
                                if (!bl2) break block65;
                                Object[] objectArray4 = new Object[4];
                                objectArray4[3] = new Object[0];
                                objectArray4[2] = "Unable to find path";
                                objectArray4[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-6260749916326757507L, (long)l3);
                                objectArray4[0] = l6;
                                ChatImpl.i(objectArray4);
                                this.I = null;
                                if (this.F.a() != OnceRightClickMode.Once) return;
                            }
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = l2;
                            objectArray5[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6081996792413120004L, (long)l3);
                            return;
                        }
                        
                        bl = this.I.q(new Object[0]);
                    
                        
                        if (bl) {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l5;
                            Object[] objectArray6 = new Object[4];
                            objectArray6[3] = (double)this.D.a(new Object[0]);
                            objectArray6[2] = 3.0;
                            objectArray6[1] = this.I.b(objectArray);
                            objectArray6[0] = l4;
                            this.L = ClientComponent148.a(objectArray6);
                            this.I = null;
                        }
                    
                    }
                    vectorHelper9 = this.L;
                }
                
                if (callSite == null) break block66;
                if (vectorHelper9 == null) {
                    return;
                }
            
                vectorHelper9 = this.L;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            object = vectorHelper9.a(objectArray);
            
            if (callSite == null) return;
        
            {
                if (object != null) break block67;
                this.L = null;
                if (this.F.a() != OnceRightClickMode.Once) return;
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l2;
            objectArray7[0] = false;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-6081996792413120004L, (long)l3);
            return;
        }
        moduleState17.e = object;
        ClickFly.l.player.setDeltaMovement(Vec3.ZERO);
        moduleState17.f = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState10 moduleState10) {
        block13: {
            ClickFly clickFly;
            long l;
            long l2;
            block15: {
                CallSite callSite;
                block14: {
                    l2 = M ^ 0x2B3C2B063903L;
                    l = l2 ^ 0x671D4B55D31BL;
                    callSite = ZkmStringPool.a("r", (long)-2927362312576583505L, (long)l2);
                    
                    if (!(moduleState10.c instanceof ClientboundPlayerPositionPacket)) break block13;
                
                    {
                        clickFly = this;
                        if (callSite == null) break block14;
                        if (clickFly.L == null) break block13;
                    }
                    this.L = null;
                    clickFly = this;
                }
                
                if (callSite == null) break block15;
            
                {
                    if (clickFly.F.a() != OnceRightClickMode.Once) break block13;
                }
                clickFly = this;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = false;
            ZkmStringPool.a("\u00fd", (Object)clickFly, (Object)objectArray, (long)-3116685310403942693L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        block20: {
            ClickFly clickFly;
            CallSite callSite;
            long l;
            long l2;
            block19: {
                block18: {
                    long l3 = l2 = M ^ 0x6DBBBA3CF09CL;
                    long l4 = l3 ^ 0x71C6C1EBD4B6L;
                    l = l3 ^ 0x6BB453C86EF2L;
                    callSite = ZkmStringPool.a("r", (long)2215962310738669872L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    if (!ClientComponent80.a(objectArray)) {
                        return;
                    }
                
                    
                    if (keyRepeatState.g != PressRepeatMode.Press) return;
                
                    {
                        if (ClickFly.l.gui.screen() == null) break block18;
                        return;
                    }
                }
                
                clickFly = this;
                if (callSite == null) break block19;
            
                {
                    if (clickFly.F.a() != OnceRightClickMode.Bind) return;
                }
                clickFly = this;
            }
            
            if (callSite == null) break block20;
        
            {
                Object[] objectArray = new Object[3];
                objectArray[2] = keyRepeatState.d;
                objectArray[1] = true;
                objectArray[0] = l;
                if (!clickFly.G.a(new Object[0]).b(objectArray)) return;
            }
            clickFly = this;
        }
        clickFly.J = true;
    }

    /*
     * Unable to fully structure code
     */
    @EventHandler
    public void a(ModuleState var1_1) {
        block37: {
            block36: {
                block35: {
                    block34: {
                        block33: {
                            v0 = var2_2 = ClickFly.M ^ 21250046183157L;
                            var4_3 = v0 ^ 16693776835295L;
                            var6_4 = v0 ^ 23485963360411L;
                            var8_5 = ZkmStringPool.a("r", (long)-6293266925506803879L, (long)var2_2);
                            try {
                                v1 = new Object[1];
                                v1[0] = var4_3;
                                if (!ClientComponent80.a(v1)) {
                                    return;
                                }
                            }
                            catch (Exception v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-5970943616871298626L, (long)var2_2);
                            }
                            if (var1_1.f != PressRepeatMode.Press) ** GOTO lbl22
                            {
                                catch (Exception v3) {
                                    throw ZkmStringPool.a("r", (Object)v3, (long)-5970943616871298626L, (long)var2_2);
                                }
                            }
                            try {
                                if (ClickFly.l.gui.screen() == null) break block33;
lbl22:
                                // 2 sources

                                return;
                            }
                            catch (Exception v4) {
                                throw ZkmStringPool.a("r", (Object)v4, (long)-5970943616871298626L, (long)var2_2);
                            }
                        }
                        v5 = this.F.a();
                        v6 = OnceRightClickMode.Bind;
                        {
                            catch (Exception v7) {
                                throw ZkmStringPool.a("r", (Object)v7, (long)-5970943616871298626L, (long)var2_2);
                            }
                        }
                        if (v5 == v6) {
                            break block34;
                        }
                        ** GOTO lbl59
                    }
                    v8 = this;
                    break block35;
                    catch (Exception v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-5970943616871298626L, (long)var2_2);
                    }
                }
                v10 = new Object[3];
                v10[2] = var1_1.d;
                v10[1] = true;
                v10[0] = var6_4;
                if (v8.G.a(new Object[0]).b(v10)) {
                    break block36;
                }
                ** GOTO lbl59
                catch (Exception v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)-5970943616871298626L, (long)var2_2);
                }
            }
            try {
                this.J = true;
                break block37;
                catch (Exception v12) {
                    throw ZkmStringPool.a("r", (Object)v12, (long)-5970943616871298626L, (long)var2_2);
                }
lbl59:
                // 2 sources

                v13 = this;
            }
            catch (Exception v14) {
                throw ZkmStringPool.a("r", (Object)v14, (long)-5970943616871298626L, (long)var2_2);
            }
            if (v13.F.a() != OnceRightClickMode.RightClick) break block37;
            {
                catch (Exception v15) {
                    throw ZkmStringPool.a("r", (Object)v15, (long)-5970943616871298626L, (long)var2_2);
                }
            }
            ** try [egrp 9[TRYBLOCK] [21 : 262->286)] { 
            {
lbl69:
                // 1 sources

                if (var1_1.d != 1) break block37;
            }
lbl71:
            // 1 sources

            catch (Exception v16) {
                throw ZkmStringPool.a("r", (Object)v16, (long)-5970943616871298626L, (long)var2_2);
            }
            try {
                block39: {
                    block38: {
                        try {
                            if (!(ClickFly.l.player.getMainHandItem().getItem() instanceof BlockItem)) break block38;
                        }
                        catch (Exception v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)-5970943616871298626L, (long)var2_2);
                        }
                        return;
                    }
                    try {
                        v18 = ClickFly.l.player.getOffhandItem().getItem() instanceof BlockItem;
                    }
                    catch (Exception v19) {
                        throw ZkmStringPool.a("r", (Object)v19, (long)-5970943616871298626L, (long)var2_2);
                    }
                    if (v18) {
                        return;
                    }
                    try {
                        if (ClickFly.l.player.getMainHandItem().getUseAnimation() == ItemUseAnimation.NONE) break block39;
                    }
                    catch (Exception v20) {
                        throw ZkmStringPool.a("r", (Object)v20, (long)-5970943616871298626L, (long)var2_2);
                    }
                    return;
                }
                if (ClickFly.l.player.getOffhandItem().getUseAnimation() != ItemUseAnimation.NONE) {
                    return;
                }
                this.J = true;
            }
            catch (Exception var9_6) {
                // empty catch block
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private HitResult a(Object[] objectArray) {
        CallSite callSite;
        Vec3 vec3;
        block9: {
            block8: {
                Freecam freecam;
                long l;
                block7: {
                    Vec3 vec32;
                    l = (Long)objectArray[0];
                    l = M ^ l;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)8976786593271845731L, (long)l);
                    
                    vec32 = ZkmStringPool.a("\u00fd", (Object)Freecam.x, (Object)new Object[0], (long)8962891744585143807L, (long)l) != false ? new Vec3(Freecam.x.M, Freecam.x.N, Freecam.x.O) : ClickFly.l.player.getEyePosition(1.0f);
                
                    vec3 = vec32;
                    
                    freecam = Freecam.x;
                    if (callSite2 == null) break block7;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)freecam, (Object)new Object[0], (long)8962891744585143807L, (long)l) == false) break block8;
                    }
                    freecam = Freecam.x;
                }
                callSite = ZkmStringPool.a("\u00fd", (Object)freecam, (Object)new Object[0], (long)9089412034442730056L, (long)l);
                break block9;
            }
            callSite = ClickFly.l.player.getViewVector(1.0f);
        }
        CallSite callSite3 = callSite;
        Vec3 vec33 = vec3.add(((Vec3)callSite3).x * this.C.a(new Object[0]), ((Vec3)callSite3).y * this.C.a(new Object[0]), ((Vec3)callSite3).z * this.C.a(new Object[0]));
        return ClickFly.l.level.clip(new ClipContext(vec3, vec33, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (Entity)ClickFly.l.player));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Direction a(Object[] objectArray) {
        BlockHitResult blockHitResult;
        BlockHitResult blockHitResult2;
        block10: {
            blockHitResult2 = (BlockHitResult)objectArray[0];
            long l = (Long)objectArray[1];
            l = M ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)2216261669241319729L, (long)l);
            
            if (!this.E.a().booleanValue()) break block10;
            blockHitResult = blockHitResult2;
            if (callSite == null) return blockHitResult.getDirection();
        
            BlockPos blockPos = blockHitResult.getBlockPos();
            
            boolean bl = ClickFly.l.level.getBlockState(blockPos.above(1)).getCollisionShape((BlockGetter)ClickFly.l.level, blockPos.above(1)).isEmpty();
            if (l >= 0L) {
                if (!bl) break block10;
                bl = ClickFly.l.level.getBlockState(blockPos.above(2)).getCollisionShape((BlockGetter)ClickFly.l.level, blockPos.above(2)).isEmpty();
            }
            if (bl) {
                return Direction.UP;
            }
        
        }
        blockHitResult = blockHitResult2;
        return blockHitResult.getDirection();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        long l;
        Jo8AebRenderHelper jo8AebRenderHelper;
        AABB aABB;
        block20: {
            aABB = (AABB)objectArray[0];
            Direction direction = (Direction)objectArray[1];
            jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[2];
            long l2 = (Long)objectArray[3];
            l = (l2 = M ^ l2) ^ 0x742F582A9FCL;
            CallSite callSite = ZkmStringPool.a("r", (long)-4351691109974627221L, (long)l2);
            
            if (callSite == null) return;
        
            {
                if (direction == null) break block20;
            }
            if (l2 < 0L) return;
            switch (ClientHelper3.a[direction.ordinal()]) {
                case 1: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.minY, aABB.maxZ);
                    if (l2 <= 0L) return;
                    break;
                }
                case 2: {
                    aABB = new AABB(aABB.minX, aABB.maxY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l2 <= 0L) return;
                    break;
                }
                case 3: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.minZ);
                    if (l2 < 0L) return;
                    break;
                }
                case 4: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.maxZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l2 <= 0L) return;
                    break;
                }
                case 5: {
                    aABB = new AABB(aABB.maxX, aABB.minY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l2 <= 0L) return;
                    break;
                }
                case 6: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.minX, aABB.maxY, aABB.maxZ);
                }
            }
        }
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = 0;
        objectArray2[3] = LinesTrianglesMode2.Full;
        objectArray2[2] = l;
        objectArray2[1] = this.z.a(new Object[0]);
        objectArray2[0] = aABB;
        jo8AebRenderHelper.f(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        M = 70576972097586L;
        P = new HashMap(13);
        long l = M ^ 0xBD688D406C8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4068801429473235514L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ClickFly();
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

