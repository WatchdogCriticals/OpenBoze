/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.utils.BlockHelper9;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent130
implements ClientAccessor2,
MinecraftAccessor {
    private static final List a;
    public final ToggleOption b;
    public final ClientColorBindingImpl c;
    public final ValueSetting9 d;
    public final ClientComponent71 e;
    public final ValueSetting2 f;
    public final ValueSetting9 g;
    public final ValueSetting9 h;
    public final ValueSetting9 i;
    private final HashMap j;
    public final OptionBase[] k;
    private static final long m;
    private static final Map p;

    public ClientComponent130() {
        long l;
        long l2 = l = m ^ 0x2324CF506D8CL;
        long l3 = l2 ^ 0x3A41E9B03B1L;
        long l4 = l2 ^ 0x61A487BE5CD9L;
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = l2 ^ 0x2A19547B5A8FL;
        int n4 = (int)(l5 >>> 32);
        int n5 = (int)(l5 << 32 >>> 48);
        int n6 = (int)(l5 << 48 >>> 48);
        this.b = new ToggleOption("Render", true, "Enable placement rendering");
        this.c = new ClientColorBindingImpl(l3, "Color", ISO88591CryptoHelper3.i, "Color for placement rendering", (OptionBase)this.b);
        this.d = new ValueSetting9("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n2, this.b, n3);
        this.e = new ClientComponent71();
        this.f = new ValueSetting2(n4, (short)n5, "RenderTicks", 10, (char)n6, 1, 20, 1, "Amount of ticks to render placements for", this.b);
        this.g = new ValueSetting9("AnimOpacity", 0.1f, 0.0f, 1.0f, n, 0.01f, "Opacity animation duration (0 = no fade, 1 = fade over entire time)", (short)n2, this.b, n3);
        this.h = new ValueSetting9("AnimGrow", 0.1f, 0.0f, 0.5f, n, 0.01f, "Grow animation duration (starts at beginning)", (short)n2, this.b, n3);
        this.i = new ValueSetting9("AnimShrink", 0.1f, 0.0f, 0.5f, n, 0.01f, "Shrink animation duration (starts near end)", (short)n2, this.b, n3);
        this.j = new HashMap();
        this.k = new OptionBase[]{this.b, this.c, this.d, this.e.a, this.f, this.g, this.h, this.i};
        this.e.b(new Object[]{this.b});
        a.add(this);
    }

    @EventHandler
    public void a(RenderHelper renderHelper) {
        CallSite callSite;
        long l;
        block3: {
            boolean bl;
            block4: {
                long l2 = m ^ 0x137605BE455BL;
                l = l2 ^ 0x5CB352602CA6L;
                callSite = ZkmStringPool.a("r", (long)-5191650280348562680L, (long)l2);
                
                bl = this.b.a();
                if (callSite != false) break block3;
                if (bl) break block4;
            
                return;
            }
            bl = this.j.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l2 = m ^ 0x449BCFBADCEFL;
                        long l3 = l2 ^ 0x1D2200EB87A5L;
                        CallSite callSite = ZkmStringPool.a("r", (long)3334874285197021884L, (long)l2);
                        
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        long l4 = System.currentTimeMillis() - ((BlockHelper9)entry.getValue()).a(new Object[0]) - (long)this.a(objectArray);
                        l = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                        if (callSite != false) break block2;
                        if (l <= 0) break block3;
                    
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
        for (BlockHelper9 blockHelper9 : this.j.values()) {
            long l3 = blockHelper9.a(new Object[0]);
            AABB aABB = new AABB((double)blockHelper9.a[0], (double)blockHelper9.a[1], (double)blockHelper9.a[2], (double)(blockHelper9.a[0] + 1), (double)(blockHelper9.a[1] + 1), (double)(blockHelper9.a[2] + 1));
            Object[] objectArray = new Object[4];
            objectArray[3] = l3;
            objectArray[2] = aABB;
            objectArray[1] = l;
            objectArray[0] = renderHelper;
            this.c(objectArray);
            if (callSite == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block8: {
            BlockPos blockPos;
            block10: {
                BlockHitResult blockHitResult;
                block9: {
                    boolean bl;
                    boolean bl2;
                    CallSite callSite;
                    block7: {
                        long l = (Long)objectArray[0];
                        blockHitResult = (BlockHitResult)objectArray[1];
                        l = m ^ l;
                        callSite = ZkmStringPool.a("r", (long)3939104738265778769L, (long)l);
                        
                        bl2 = this.b.a();
                        if (callSite != false) break block7;
                    
                        {
                            if (!bl2) break block8;
                        }
                        bl2 = ClientComponent130.l.level.getBlockState(blockHitResult.getBlockPos()).isAir();
                    }
                    if (!(bl = bl2)) break block9;
                    blockPos = blockHitResult.getBlockPos();
                    if (callSite == false) break block10;
                }
                blockPos = blockHitResult.getBlockPos().relative(blockHitResult.getDirection());
            }
            this.j.put(blockPos, this.a(new Object[]{blockPos}));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = m ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)8226940114757258960L, (long)l);
        
        object = this.b.a();
        if (callSite != false) return;
    
        {
            if (!((Boolean)object).booleanValue()) return;
        }
        object = this.j.put(blockPos, this.a(new Object[]{blockPos}));
    }

    private BlockHelper9 a(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        BlockHelper9 blockHelper9 = new BlockHelper9();
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = System.currentTimeMillis();
        objectArray2[0] = blockPos;
        blockHelper9.a(objectArray2);
        return blockHelper9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        Iterator iterator = a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3919749856914814582L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            boolean bl2;
            ClientComponent130 clientComponent130 = (ClientComponent130)iterator.next();
            
            
            bl2 = clientComponent130.b.a();
        
        
            {
                if (!bl2) continue;
            }
            
            
            if (clientComponent130.j.isEmpty()) continue;
        
            bl = clientComponent130.c.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        
            if (!bl) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-3917928541474913660L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        Iterator iterator = a.iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-3633916732070416022L, (long)l);
        while (iterator.hasNext()) {
            boolean bl;
            boolean bl2;
            ClientComponent130 clientComponent130 = (ClientComponent130)iterator.next();
            
            
            bl2 = clientComponent130.b.a();
        
        
            {
                if (!bl2) continue;
            }
            
            
            if (clientComponent130.j.isEmpty()) continue;
        
            bl = clientComponent130.c.a((Object[])new Object[0]).b instanceof LYr4ZbCryptoHelper;
        
            if (bl) return true;
        }
        return false;
        catch (MatchException matchException) {
            throw ZkmStringPool.a("r", (Object)matchException, (long)-3722619891377043598L, (long)l);
        }
    }

    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.f.a(new Object[0]) * 50;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        float f;
        long l;
        AABB aABB;
        RenderHelper renderHelper;
        block23: {
            double d;
            float f2;
            double d2;
            CallSite callSite;
            long l2;
            block21: {
                block22: {
                    block19: {
                        float f3;
                        block20: {
                            long l3;
                            long l4;
                            long l5;
                            block17: {
                                long l6;
                                long l7;
                                block18: {
                                    renderHelper = (RenderHelper)objectArray[0];
                                    l2 = (Long)objectArray[1];
                                    aABB = (AABB)objectArray[2];
                                    l7 = (Long)objectArray[3];
                                    long l8 = l2 = m ^ l2;
                                    l5 = l8 ^ 0x43B489E1C575L;
                                    l = l8 ^ 0xAD63D799743L;
                                    callSite = ZkmStringPool.a("r", (long)7884218552139115898L, (long)l2);
                                    
                                    if (!this.b.a().booleanValue()) {
                                        return;
                                    }
                                
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l5;
                                    long l9 = l7 + (long)this.a(objectArray2);
                                    l6 = System.currentTimeMillis();
                                    
                                    l4 = l6;
                                    l3 = l9;
                                    if (callSite == false) break block17;
                                
                                    if (l4 <= l3) break block18;
                                    return;
                                }
                                l4 = l6;
                                l3 = l7;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l5;
                            d2 = Mth.clamp((double)((double)(l4 - l3) / (double)this.a(objectArray3)), (double)0.0, (double)1.0);
                            f = 1.0f;
                            
                            float f4 = this.g.a(new Object[0]).floatValue() - 0.0f;
                            f2 = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                            if (callSite == false) break block19;
                            if (f2 <= 0) break block20;
                        
                            d = Mth.clamp((double)((d2 - (1.0 - (double)this.g.a(new Object[0]).floatValue())) / (double)this.g.a(new Object[0]).floatValue()), (double)0.0, (double)1.0);
                            f = (float)(1.0 - d);
                        }
                        f2 = (f3 = this.h.a(new Object[0]).floatValue() - 0.0f) == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                    }
                    
                    if (callSite == false) break block21;
                    if (f2 <= 0) break block22;
                
                    d = Mth.clamp((double)(d2 / (double)this.h.a(new Object[0]).floatValue()), (double)0.0, (double)1.0);
                    aABB = aABB.inflate((1.0 - d) * -0.5);
                }
                
                float f5 = this.i.a(new Object[0]).floatValue() - 0.0f;
                f2 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
            
            }
            if (f2 > 0) {
                d = Mth.clamp((double)((d2 - (1.0 - (double)this.i.a(new Object[0]).floatValue())) / (double)this.i.a(new Object[0]).floatValue()), (double)0.0, (double)1.0);
                
                if (callSite == false) return;
                if (!(d > 0.0)) break block23;
            
                aABB = aABB.inflate(d * -0.5);
            }
        }
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = Float.valueOf(f);
        objectArray4[8] = 0;
        objectArray4[7] = Float.valueOf(this.d.a(new Object[0]).floatValue());
        objectArray4[6] = LinesTrianglesMode2.Full;
        objectArray4[5] = Float.valueOf(this.c.a((Object[])new Object[0]).d);
        objectArray4[4] = l;
        objectArray4[3] = Float.valueOf(this.c.a((Object[])new Object[0]).c);
        objectArray4[2] = this.c.a((Object[])new Object[0]).b;
        objectArray4[1] = aABB;
        objectArray4[0] = renderHelper;
        this.e.n(objectArray4);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.k;
    }

    static {
        m = 94317774305218L;
        p = new HashMap(13);
        a = new ArrayList();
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

