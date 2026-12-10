/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.PrimitiveTopology
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexSorting
 *  net.minecraft.client.renderer.StagedVertexBuffer
 *  net.minecraft.client.renderer.StagedVertexBuffer$Draw
 *  net.minecraft.client.renderer.StagedVertexBuffer$ExecuteInfo
 *  net.minecraft.client.renderer.rendertype.PreparedRenderType
 *  net.minecraft.client.renderer.rendertype.RenderType
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent74
implements AutoCloseable {
    private final StagedVertexBuffer a;
    private final List b = new ArrayList();
    private final List c = new ArrayList();
    private final List d = new ArrayList();
    private static final long e = 60189558545309L;

    public ClientComponent74(String string, int n) {
        this.a = new StagedVertexBuffer((Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$new$0(java.lang.String ), ()Ljava/lang/String;)((String)string), n);
    }

    public VertexConsumer a(Object[] objectArray) {
        int n;
        block5: {
            VertexSorting vertexSorting;
            PrimitiveTopology primitiveTopology;
            VertexFormat vertexFormat;
            StagedVertexBuffer stagedVertexBuffer;
            List list;
            RenderType renderType;
            long l;
            block4: {
                int n2;
                l = (Long)objectArray[0];
                renderType = (RenderType)objectArray[1];
                l = e ^ l;
                n = this.d.indexOf(renderType);
                CallSite callSite = ZkmStringPool.a("r", (long)7028818132708531898L, (long)l);
                
                n2 = n;
                if (callSite != null) break block4;
                if (n2 != -1) break block5;
            
                n = this.d.size();
                this.d.add(renderType);
                n2 = this.c.add(renderType.prepare()) ? 1 : 0;
            }
            
            list = this.b;
            stagedVertexBuffer = this.a;
            vertexFormat = renderType.format();
            primitiveTopology = renderType.primitiveTopology();
            vertexSorting = renderType.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null;
        
            list.add(stagedVertexBuffer.appendDraw(vertexFormat, primitiveTopology, vertexSorting));
        }
        return this.a.getVertexBuilder((StagedVertexBuffer.Draw)this.b.get(n));
    }

    public void a(Object[] objectArray) {
        List list;
        block7: {
            block8: {
                long l = (Long)objectArray[0];
                l = e ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-4369313598265279380L, (long)l);
                
                list = this.b;
                if (callSite != null) break block7;
                if (list.isEmpty()) break block8;
            
                this.a.upload();
                for (int i = 0; i < this.b.size(); ++i) {
                    StagedVertexBuffer.ExecuteInfo executeInfo = this.a.getExecuteInfo((StagedVertexBuffer.Draw)this.b.get(i));
                    
                    
                    if (executeInfo == null) continue;
                
                    ((PreparedRenderType)this.c.get(i)).drawFromBuffer(executeInfo);
                    continue;
                
                }
            }
            this.b.clear();
            this.c.clear();
            list = this.d;
        }
        list.clear();
        this.a.endDraw();
    }

    public void b(Object[] objectArray) {
        this.a.endFrame();
    }

    @Override
    public void close() {
        this.a.close();
    }
}

