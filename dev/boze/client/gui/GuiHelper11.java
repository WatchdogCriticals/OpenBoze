/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.render.GuiRenderer
 *  net.minecraft.client.renderer.RenderBuffers
 *  net.minecraft.client.renderer.SubmitNodeStorage
 *  net.minecraft.client.renderer.feature.FeatureRenderDispatcher
 *  net.minecraft.client.renderer.state.gui.GuiRenderState
 */
package dev.boze.client.gui;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiHelper11 {
    private static GuiRenderState a;
    private static GuiRenderer b;
    private static GuiGraphicsExtractor c;
    private static SubmitNodeStorage d;
    private static FeatureRenderDispatcher e;
    private static final long f;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        if (b == null) return false;
    
        if (c == null) return false;
        return true;
    }

    public static void a(Object[] objectArray) {
        GuiRenderer guiRenderer;
        block2: {
            RenderBuffers renderBuffers;
            Minecraft minecraft;
            block3: {
                long l = (Long)objectArray[0];
                minecraft = (Minecraft)objectArray[1];
                renderBuffers = (RenderBuffers)objectArray[2];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8922641169967187171L, (long)l);
                
                guiRenderer = b;
                if (callSite != null) break block2;
                if (guiRenderer == null) break block3;
            
                return;
            }
            d = new SubmitNodeStorage();
            e = new FeatureRenderDispatcher(renderBuffers, minecraft.getModelManager(), minecraft.getAtlasManager(), minecraft.font, minecraft.gameRenderer.gameRenderState());
            a = new GuiRenderState();
            guiRenderer = new GuiRenderer(a, e, List.of());
        }
        b = guiRenderer;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        Minecraft minecraft;
        block5: {
            minecraft = (Minecraft)objectArray[0];
            long l = (Long)objectArray[1];
            l = f ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-6806904890961600840L, (long)l);
            
            if (callSite != null) return;
        
            if (b != null) break block5;
            return;
        }
        c = new GuiGraphicsExtractor(minecraft, a, 0, 0);
    }

    public static GuiGraphicsExtractor a(Object[] objectArray) {
        return c;
    }

    public static void c(Object[] objectArray) {
        GuiRenderer guiRenderer;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                GpuBufferSlice gpuBufferSlice = (GpuBufferSlice)objectArray[1];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)151458422486334763L, (long)l);
                
                guiRenderer = b;
                if (callSite != null) break block2;
                if (guiRenderer != null) break block3;
            
                return;
            }
            b.render();
            guiRenderer = b;
        }
        guiRenderer.endFrame();
        GuiHelper11.d.submitsPerOrder.clear();
    }

    static {
        f = 107105006626084L;
    }
}

