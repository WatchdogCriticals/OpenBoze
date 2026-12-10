/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.OrderedSubmitNodeCollector
 *  net.minecraft.client.renderer.SubmitNodeCollection
 *  net.minecraft.client.renderer.SubmitNodeStorage
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  net.minecraft.client.renderer.rendertype.RenderTypes
 *  net.minecraft.resources.Identifier
 */
package dev.boze.client.utils.state;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper12;
import dev.boze.client.gui.components.ClientComponent79;
import java.lang.invoke.CallSite;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BooleanState8
extends SubmitNodeStorage {
    public static final BooleanState8 a;
    private static final Identifier b;
    private static final Identifier c;
    private boolean d;
    public ClientComponent79 e;
    public float f;
    public int[] g;
    public final Map h = new WeakHashMap();
    private static final long i;

    private BooleanState8() {
    }

    public void a(Object[] objectArray) {
        this.d = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static RenderType a(Object[] objectArray) {
        RenderType renderType;
        RenderType renderType2;
        long l;
        block9: {
            RenderType renderType3;
            block10: {
                l = (Long)objectArray[0];
                renderType3 = (RenderType)objectArray[1];
                l = i ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5250724316764223471L, (long)l);
                
                renderType2 = renderType3;
                renderType = RenderTypes.text((Identifier)b);
                if (callSite != null) break block9;
            
                if (renderType2 != renderType) break block10;
                return RenderTypes.outline((Identifier)b);
            }
            
            renderType2 = renderType3;
            renderType = RenderTypes.text((Identifier)c);
        
        }
        
        if (renderType2 != renderType) return null;
        RenderType renderType4 = RenderTypes.outline((Identifier)c);
        return renderType4;
    
    }

    public void b(Object[] objectArray) {
        ClientComponent79 clientComponent79 = (ClientComponent79)objectArray[0];
        this.e = clientComponent79;
    }

    public void c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        this.f = f;
    }

    public SubmitNodeCollection order(int n2) {
        return (SubmitNodeCollection)this.submitsPerOrder.computeIfAbsent(n2, n -> new GuiHelper12(this));
    }

    public OrderedSubmitNodeCollector order(int n) {
        return this.order(n);
    }

    static {
        i = 112730876442332L;
        a = new BooleanState8();
        b = Identifier.withDefaultNamespace((String)"textures/map/map_background.png");
        c = Identifier.withDefaultNamespace((String)"textures/map/map_background_checkerboard.png");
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

