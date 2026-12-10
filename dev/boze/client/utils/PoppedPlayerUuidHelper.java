/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.gui.components.ClientComponent71;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.systems.modules.render.PopChams;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.RenderHelper2;
import java.lang.invoke.CallSite;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class PoppedPlayerUuidHelper
extends RemotePlayerSubclass {
    public final UUID c;
    private final long d;
    private final double e;
    private final float f;
    private final float g;
    private final float h;
    public final PopChams i;
    private static final long j = 56028071393430L;

    public PoppedPlayerUuidHelper(PopChams popChams, long l, Player player) {
        long l2 = (l = j ^ l) ^ 0x5D63FECB1010L;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        CallSite callSite = ZkmStringPool.a("r", (long)1689260901502885098L, (long)l);
        PopChams popChams2 = popChams;
        Objects.requireNonNull(popChams2);
        this.i = popChams2;
        CallSite callSite2 = callSite;
        super(n, player, n2, "Popped Player", 20.0f, (char)n3, false);
        this.c = player.getUUID();
        this.d = System.currentTimeMillis();
        this.e = player.getY();
        this.a(new Object[]{player});
        this.swinging = player.swinging;
        this.attackAnim = player.attackAnim;
        this.swingTime = player.swingTime;
        this.f = player.attackAnim;
        this.g = player.walkAnimation.speed();
        this.h = player.walkAnimation.position();
        this.setShiftKeyDown(player.isShiftKeyDown());
        this.setSprinting(player.isSprinting());
        if (callSite2 == false) {
            boolean bl;
            
            bl = ZkmStringPool.a("r", (long)1509219669526439493L, (long)l) == false;
        
            ZkmStringPool.a("r", (boolean)bl, (long)1518215577774856080L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        LinesTrianglesMode2 linesTrianglesMode2;
        boolean bl2;
        float f;
        float f2;
        ClientComponent79 clientComponent79;
        PoppedPlayerUuidHelper poppedPlayerUuidHelper;
        float f3;
        Jo8AebRenderHelper jo8AebRenderHelper;
        Jo8AebRenderHelper jo8AebRenderHelper2;
        double d;
        long l;
        long l2;
        long l3;
        float f4;
        long l4;
        block32: {
            ClientComponent71 clientComponent71;
            long l5;
            long l6;
            Jo8AebRenderHelper jo8AebRenderHelper3;
            block31: {
                double d2;
                CallSite callSite;
                block29: {
                    block30: {
                        float f5;
                        block27: {
                            block28: {
                                l4 = (Long)objectArray[0];
                                jo8AebRenderHelper3 = (Jo8AebRenderHelper)objectArray[1];
                                f4 = ((Float)objectArray[2]).floatValue();
                                long l7 = l4 = j ^ l4;
                                l3 = l7 ^ 0x44CD3EE63D35L;
                                l6 = l7 ^ 0x31D05DB754B5L;
                                l5 = l7 ^ 0x5AA0B06BA286L;
                                l2 = l7 ^ 0x23C4301AAC34L;
                                l = l7 ^ 0x3FCAB7AD60A0L;
                                callSite = ZkmStringPool.a("r", (long)-5720710851584398137L, (long)l4);
                                
                                float f6 = PoppedPlayerUuidHelper.l.player.distanceTo((Entity)this) - (float)this.i.F.a(new Object[0]).intValue();
                                f5 = f6 == 0.0f ? (byte)0 : (f6 > 0.0f ? (byte)1 : -1);
                                if (callSite != false) break block27;
                            
                                {
                                    if (f5 <= 0) break block28;
                                    return false;
                                }
                            }
                            
                            if (l4 < 0L) break block29;
                            f5 = (float)this.i.z.a().booleanValue();
                        
                        }
                        if (f5 != false) {
                            Player player = PoppedPlayerUuidHelper.l.level.getPlayerByUUID(this.c);
                            
                            if (callSite != false) break block29;
                        
                            {
                                if (player == null) break block30;
                            }
                            this.b(new Object[]{player});
                            this.swinging = player.swinging;
                            this.attackAnim = player.attackAnim;
                            this.swingTime = player.swingTime;
                            this.setShiftKeyDown(player.isShiftKeyDown());
                            this.setSprinting(player.isSprinting());
                        }
                    }
                    this.yOld = this.getY();
                    ((IVec3d)this.position()).setY(this.e + (double)(System.currentTimeMillis() - this.d) * 0.01 * this.i.E.a(new Object[0]));
                }
                d = 1.0 - (double)(System.currentTimeMillis() - this.d) * 0.001 * this.i.D.a(new Object[0]);
                
                double d3 = d - 0.0;
                d2 = d3 == 0.0 ? (byte)0 : (d3 < 0.0 ? (byte)-1 : 1);
                if (callSite != false) return (boolean)d2;
                if (d2 > 0) break block31;
            
                d2 = 1.0;
                return (boolean)d2;
            }
            jo8AebRenderHelper2 = jo8AebRenderHelper3;
            
            clientComponent71 = this.i.C;
        
            {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l3;
                if (!clientComponent71.a(objectArray2)) break block32;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l5;
            objectArray3[0] = this.i.B.a(new Object[0]);
            this.i.C.p(objectArray3);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l6;
            objectArray4[0] = this.i.B.a(new Object[0]);
            jo8AebRenderHelper2 = this.i.C.b(objectArray4);
        }
        
        jo8AebRenderHelper = jo8AebRenderHelper2;
        f3 = f4;
        poppedPlayerUuidHelper = this;
        clientComponent79 = this.i.B.a((Object[])new Object[0]).b;
        f2 = this.i.B.a((Object[])new Object[0]).c * (float)d;
        f = this.i.B.a((Object[])new Object[0]).d * (float)d;
        bl2 = this.i.A.a();
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        linesTrianglesMode2 = this.i.C.a(objectArray5) ? LinesTrianglesMode2.Triangles : LinesTrianglesMode2.Full;
    
        
        Object[] objectArray6 = new Object[9];
        objectArray6[8] = linesTrianglesMode2;
        objectArray6[7] = bl2;
        objectArray6[6] = l2;
        objectArray6[5] = Float.valueOf(f);
        objectArray6[4] = Float.valueOf(f2);
        objectArray6[3] = clientComponent79;
        objectArray6[2] = poppedPlayerUuidHelper;
        objectArray6[1] = Float.valueOf(f3);
        objectArray6[0] = jo8AebRenderHelper;
        RenderHelper2.b(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        bl = this.i.C.a(objectArray7);
    
        {
            if (!bl) return false;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = this.i.B.a(new Object[0]);
        objectArray8[0] = l;
        this.i.C.r(objectArray8);
        return false;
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

