/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Camera
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.enums.OnceRightClickMode2;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent110;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ClientHelper4;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClickTP
extends Module {
    public static final ClickTP x;
    private final ToggleOption y;
    private final ClientColorBindingImpl z;
    private final ToggleOption A;
    private final ModeOption B;
    private final KeybindSetting C;
    private HitResult D;
    private static final long E;
    private static final Map H;
    private static final long I;

    private ClickTP() {
        long l;
        long l2 = l = E ^ 0x2599899E12D7L;
        long l3 = l2 ^ 0x4EBC737B88C8L;
        long l4 = l2 ^ 0x4C33E165D0FBL;
        super("ClickTP", "Teleports you to the block you're looking at\nThis won't work on most servers with anti-cheats\nCredits: youtube.com/@LiveOverflow\n", HudGraphMode.Movement, l4);
        this.y = new ToggleOption("Render", true, "Render the block you're looking at");
        this.z = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.i, "Color for blocks", (OptionBase)this.y);
        this.A = new ToggleOption("AlwaysTop", false, "Always teleport to the top of the block");
        this.B = new ModeOption("Mode", OnceRightClickMode2.RightClick, "Mode to use for ClickTP\n - Once: Teleports you to the block you're looking at on enable\n - RightClick: Teleports you to the block you're looking at when you right click\n - Bind: Teleports you to the block you're looking at when you press the bind key\n");
        this.C = new KeybindSetting("Bind", ClientComponent113.b(new Object[]{(int)I}), "Bind for ClickTP", () -> {
            boolean bl;
            long l = E ^ 0x2FCFB48308E5L;
            
            bl = this.B.a() == OnceRightClickMode2.Bind;
        
            return bl;
        });
        this.D = null;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{new OptionBase[]{this.y}}, (long)1525773929228855500L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RenderHelper renderHelper) {
        block16: {
            ClickTP clickTP;
            BlockHitResult blockHitResult;
            long l;
            long l2;
            long l3;
            block18: {
                HitResult hitResult;
                CallSite callSite;
                block17: {
                    HitResult hitResult2;
                    block15: {
                        long l4 = l3 = E ^ 0xF35CFBA64ECL;
                        l2 = l4 ^ 0x6DC24B94F2FAL;
                        l = l4 ^ 0x3F206ED4D942L;
                        callSite = ZkmStringPool.a("r", (long)7017330771113545362L, (long)l3);
                        
                        hitResult2 = this.D;
                        if (callSite == null) break block15;
                    
                        {
                            if (hitResult2 == null) break block16;
                        }
                        hitResult2 = this.D;
                    }
                    HitResult hitResult3 = hitResult2;
                    
                    hitResult = hitResult3;
                    if (callSite == null) break block17;
                
                    {
                        if (!(hitResult instanceof BlockHitResult)) break block16;
                    }
                    hitResult = hitResult3;
                }
                blockHitResult = (BlockHitResult)hitResult;
                
                clickTP = this;
                if (callSite == null) break block18;
            
                {
                    if (!clickTP.y.a().booleanValue()) break block16;
                }
                clickTP = this;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = blockHitResult;
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = renderHelper.d;
            objectArray2[2] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6960485145808833880L, (long)l3);
            objectArray2[1] = l2;
            objectArray2[0] = new AABB(blockHitResult.getBlockPos());
            ZkmStringPool.a("\u00fd", (Object)clickTP, (Object)objectArray2, (long)7146388822073542417L, (long)l3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        ClickTP clickTP;
        long l;
        long l2;
        block12: {
            CallSite callSite;
            long l3;
            long l4;
            block10: {
                block11: {
                    l2 = (Long)objectArray[0];
                    long l5 = l2;
                    long l6 = l5 ^ 0x6DC56EF633CEL;
                    l = l5 ^ 0x3D997572FDFCL;
                    l4 = l5 ^ 0x360E37B66D50L;
                    l3 = l5 ^ 0xFA8BEB002BFL;
                    callSite = ZkmStringPool.a("r", (long)-452416080885410232L, (long)l2);
                    
                    if (callSite == null) break block10;
                
                    {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l6;
                        if (ClientComponent80.a(objectArray2)) break block11;
                        return;
                    }
                }
                this.D = null;
            }
            
            clickTP = this;
            if (callSite == null) break block12;
        
            {
                if (clickTP.B.a() != OnceRightClickMode2.Once) return;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l4;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-493449446325461713L, (long)l2);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l3;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-401377936069280067L, (long)l2);
            clickTP = this;
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = false;
        ZkmStringPool.a("\u00fd", (Object)clickTP, (Object)objectArray5, (long)-407551864203720644L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(SingletonHolder7 singletonHolder7) {
        boolean bl;
        long l;
        long l2;
        block11: {
            long l3 = l2 = E ^ 0x217D1EBE5DCFL;
            long l4 = l3 ^ 0x635D24709237L;
            long l5 = l3 ^ 0x38967D30CCA9L;
            l = l3 ^ 0x130F436A346L;
            CallSite callSite = ZkmStringPool.a("r", (long)6359574572066420657L, (long)l2);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l4;
            bl = ClientComponent80.a(objectArray);
            if (callSite == null) break block11;
            if (!bl) {
                return;
            }
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6404088775129890006L, (long)l2);
            bl = ClickTP.l.player.isUsingItem();
        
        }
        if (bl) {
            return;
        }
        
        if (this.B.a() != OnceRightClickMode2.RightClick) return;
    
        {
            if (!ClickTP.l.options.keyUse.isDown()) return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)6599755308798549828L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(KeyRepeatState keyRepeatState) {
        ClickTP clickTP;
        long l;
        long l2;
        block20: {
            CallSite callSite;
            long l3;
            block19: {
                block18: {
                    long l4 = l2 = E ^ 0x5B07E6D20D97L;
                    long l5 = l4 ^ 0x1927DC1CC26FL;
                    l3 = l4 ^ 0x3554E3F782BL;
                    l = l4 ^ 0x7B4A0C5AF31EL;
                    callSite = ZkmStringPool.a("r", (long)583714342227961833L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (!ClientComponent80.a(objectArray)) {
                        return;
                    }
                
                    
                    if (keyRepeatState.g != PressRepeatMode.Press) return;
                
                    {
                        if (ClickTP.l.gui.screen() == null) break block18;
                        return;
                    }
                }
                
                clickTP = this;
                if (callSite == null) break block19;
            
                {
                    if (clickTP.B.a() != OnceRightClickMode2.Bind) return;
                }
                clickTP = this;
            }
            
            if (callSite == null) break block20;
        
            {
                Object[] objectArray = new Object[3];
                objectArray[2] = keyRepeatState.d;
                objectArray[1] = true;
                objectArray[0] = l3;
                if (!clickTP.C.a(new Object[0]).b(objectArray)) return;
            }
            clickTP = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)clickTP, (Object)objectArray, (long)851022027698720540L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState moduleState) {
        ClickTP clickTP;
        long l;
        long l2;
        block20: {
            CallSite callSite;
            long l3;
            block19: {
                block18: {
                    long l4 = l2 = E ^ 0x538DAB28EDCAL;
                    long l5 = l4 ^ 0x11AD91E62232L;
                    l3 = l4 ^ 0xBDF03C59876L;
                    l = l4 ^ 0x73C041A01343L;
                    callSite = ZkmStringPool.a("r", (long)-1710015938805987404L, (long)l2);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (!ClientComponent80.a(objectArray)) {
                        return;
                    }
                
                    
                    if (moduleState.f != PressRepeatMode.Press) return;
                
                    {
                        if (ClickTP.l.gui.screen() == null) break block18;
                        return;
                    }
                }
                
                clickTP = this;
                if (callSite == null) break block19;
            
                {
                    if (clickTP.B.a() != OnceRightClickMode2.Bind) return;
                }
                clickTP = this;
            }
            
            if (callSite == null) break block20;
        
            {
                Object[] objectArray = new Object[3];
                objectArray[2] = moduleState.d;
                objectArray[1] = false;
                objectArray[0] = l3;
                if (!clickTP.C.a(new Object[0]).b(objectArray)) return;
            }
            clickTP = this;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)clickTP, (Object)objectArray, (long)-1471981584617230527L, (long)l2);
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
            l = E ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-4917736843116489680L, (long)l);
            
            if (!this.A.a().booleanValue()) break block10;
            blockHitResult = blockHitResult2;
            if (callSite == null) return blockHitResult.getDirection();
        
            BlockPos blockPos = blockHitResult.getBlockPos();
            
            boolean bl = ClickTP.l.level.getBlockState(blockPos.above(1)).getCollisionShape((BlockGetter)ClickTP.l.level, blockPos.above(1)).isEmpty();
            if (l >= 0L) {
                if (!bl) break block10;
                bl = ClickTP.l.level.getBlockState(blockPos.above(2)).getCollisionShape((BlockGetter)ClickTP.l.level, blockPos.above(2)).isEmpty();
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
    private void a(Object[] objectArray) {
        block12: {
            HitResult hitResult;
            long l;
            long l2;
            long l3;
            block13: {
                CallSite callSite;
                block11: {
                    l3 = (Long)objectArray[0];
                    long l4 = l3 = E ^ l3;
                    l2 = l4 ^ 0x14C570E64F61L;
                    l = l4 ^ 0xE3571A640C7L;
                    callSite = ZkmStringPool.a("r", (long)-511263847943334121L, (long)l3);
                    
                    hitResult = this.D;
                    if (callSite == null) break block11;
                
                    {
                        if (hitResult == null) break block12;
                    }
                    hitResult = this.D;
                }
                
                if (callSite == null) break block13;
            
                {
                    if (hitResult.getType() != HitResult.Type.BLOCK) break block12;
                }
                hitResult = this.D;
            }
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = blockHitResult;
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-496049851757030179L, (long)l3);
            if (callSite != blockHitResult.getDirection()) {
                blockHitResult = new BlockHitResult(blockHitResult.getLocation(), (Direction)callSite, blockHitResult.getBlockPos(), blockHitResult.isInside());
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = blockHitResult;
            objectArray3[0] = l2;
            ClientComponent110.a(objectArray3);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        Minecraft minecraft;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                l = E ^ l;
                HitResult hitResult = ClickTP.l.player.pick(6.0, 0.05f, false);
                CallSite callSite = ZkmStringPool.a("r", (long)-7563626679985178376L, (long)l);
                
                if (hitResult.getType() != HitResult.Type.ENTITY) break block8;
            
                {
                    minecraft = ClickTP.l;
                    if (callSite == null) break block9;
                    if (minecraft.player.interactOn(((EntityHitResult)hitResult).getEntity(), InteractionHand.MAIN_HAND, ((EntityHitResult)hitResult).getLocation()) == InteractionResult.PASS) break block8;
                    return;
                }
            }
            minecraft = l;
        }
        Camera camera = minecraft.gameRenderer.mainCamera();
        Vec3 vec3 = camera.position();
        Vec3 vec32 = Vec3.directionFromRotation((float)camera.xRot(), (float)camera.yRot()).scale(210.0);
        Vec3 vec33 = vec3.add(vec32);
        ClipContext clipContext = new ClipContext(vec3, vec33, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, (Entity)ClickTP.l.player);
        this.D = ClickTP.l.level.clip(clipContext);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        Jo8AebRenderHelper jo8AebRenderHelper;
        AABB aABB;
        block20: {
            aABB = (AABB)objectArray[0];
            long l2 = (Long)objectArray[1];
            Direction direction = (Direction)objectArray[2];
            jo8AebRenderHelper = (Jo8AebRenderHelper)objectArray[3];
            l = (l2 = E ^ l2) ^ 0x4A384E4EFA1FL;
            CallSite callSite = ZkmStringPool.a("r", (long)-8036424464076832888L, (long)l2);
            
            if (callSite == null) return;
        
            {
                if (direction == null) break block20;
            }
            if (l2 < 0L) return;
            switch (ClientHelper4.a[direction.ordinal()]) {
                case 1: {
                    aABB = new AABB(aABB.minX, aABB.minY, aABB.minZ, aABB.maxX, aABB.minY, aABB.maxZ);
                    if (l2 <= 0L) return;
                    break;
                }
                case 2: {
                    aABB = new AABB(aABB.minX, aABB.maxY, aABB.minZ, aABB.maxX, aABB.maxY, aABB.maxZ);
                    if (l2 < 0L) return;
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
                    if (l2 < 0L) return;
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
        E = 33454477542368L;
        H = new HashMap(13);
        long l = E ^ 0x34D67323FC81L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8341731520011485810L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                I = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ClickTP();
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

