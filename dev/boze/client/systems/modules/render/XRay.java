/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.Shapes
 */
package dev.boze.client.systems.modules.render;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.OptionBaseSubclass5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.FloatState3;
import dev.boze.client.utils.state.ModuleState28;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;

public class XRay
extends Module {
    public static final XRay x;
    public final OptionBaseSubclass5 y;
    private final ToggleOption z;
    private static final long A;
    private static final Map D;

    public XRay() {
        long l = A ^ 0x52A71361F683L;
        long l2 = l ^ 0x1DB94DA56B6EL;
        super("XRay", "See through blocks\nTo control which blocks to keep opaque:\n - Add block: .xray add <block name>\n - Remove block: .xray del <block name>\n - Add category: .xray category add <ores|valuables>\n - Remove category: .xray category del <ores|valuables>\n - List blocks: .xray list\n - Clear blocks: .xray clear\n", HudGraphMode.Render, l2);
        this.y = new OptionBaseSubclass5("Blocks", "Blocks to keep opaque");
        this.z = new ToggleOption("Inverse", false, "Inverse block selection");
        this.y.f(new Object[]{list -> {
            long l = A ^ 0x4CC4FBDE2699L;
            long l2 = l ^ 0x2850F72FB6A0L;
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (ClientComponent80.a(objectArray)) {
                XRay.l.levelExtractor.allChanged();
            }
        
        }});
    }

    @EventHandler
    private void a(ModuleState28 moduleState28) {
        moduleState28.a(new Object[0]);
    }

    @EventHandler
    private void a(FloatState3 floatState3) {
        floatState3.b = 1.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            Minecraft minecraft;
            block5: {
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)-301812366344149101L, (long)l);
                
                minecraft = XRay.l;
                if (callSite != false) break block5;
            
                {
                    if (minecraft.levelRenderer == null) break block6;
                }
                minecraft = XRay.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block6: {
            Minecraft minecraft;
            block5: {
                long l = A ^ 0x4C58290F5DA1L;
                CallSite callSite = ZkmStringPool.a("r", (long)403628833874663877L, (long)l);
                
                minecraft = XRay.l;
                if (callSite != false) break block5;
            
                {
                    if (minecraft.levelRenderer == null) break block6;
                }
                minecraft = XRay.l;
            }
            minecraft.levelExtractor.allChanged();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block25: {
            block26: {
                var5_2 = (BlockState)var1_1[0];
                var4_3 = (BlockState)var1_1[1];
                var2_4 = (Direction)var1_1[2];
                var6_5 = (Long)var1_1[3];
                var3_6 = (Boolean)var1_1[4];
                var8_7 = (var6_5 = XRay.A ^ var6_5) ^ 86084961313397L;
                var10_8 = ZkmStringPool.a("r", (long)-729165092155097478L, (long)var6_5);
                
                v0 = var3_6;
                if (var10_8 == false) return v0;
            
                {
                    if (v0) break block25;
                    v7 = new Object[2];
                    v7[1] = var5_2.getBlock();
                    v7[0] = var8_7;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v7, (long)-618749411026019551L, (long)var6_5) == false) break block25;
                }
                v8 = var4_3;
                v9 = var10_8;
                if (var6_5 < 0L) ** GOTO lbl47
                if (v9 != false) {
                    if (v8.getFaceOcclusionShape(var2_4.getOpposite()) != Shapes.block()) return true;
                    v8 = var4_3;
                }
                
                if (var6_5 < 0L) break block26;
                v9 = var10_8;
lbl47:
                // 2 sources

                if (v9 == false) break block26;
            
                {
                    if (v8.getBlock() != var5_2.getBlock()) return true;
                }
                v8 = var4_3;
            }
            
            if (v8.canOcclude() != false) return false;
            return true;
        
        }
        v0 = var3_6;
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        Block block;
        block8: {
            long l = (Long)objectArray[0];
            block = (Block)objectArray[1];
            l = A ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-8379779830139355090L, (long)l);
            
            bl = this.z.a();
            if (callSite == false) return bl;
        
            {
                if (!bl) break block8;
                if (this.y.a(new Object[0]).contains(block)) return false;
            }
            return true;
        }
        bl = this.y.a(new Object[0]).contains(block);
        return bl;
    }

    static {
        A = 62504868731937L;
        D = new HashMap(13);
        x = new XRay();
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

