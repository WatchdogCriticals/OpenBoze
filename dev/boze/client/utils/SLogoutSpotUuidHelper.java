/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.LinesTrianglesMode2;
import dev.boze.client.renderer.Jo8AebRenderHelper;
import dev.boze.client.systems.modules.render.LogoutSpots;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.RenderHelper2;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;

public class SLogoutSpotUuidHelper
extends RemotePlayerSubclass {
    private final UUID c;
    private final long d;
    private final double e;
    public final LogoutSpots f;
    private static final long g = 40288922972632L;

    /*
     * WARNING - void declaration
     */
    public SLogoutSpotUuidHelper(LogoutSpots logoutSpots, long l, Player player) {
        long l2 = (l = g ^ l) ^ 0x498FC9B263BEL;
        int n = (int)(l2 >>> 32);
        int n2 = (int)(l2 << 32 >>> 48);
        int n3 = (int)(l2 << 48 >>> 48);
        LogoutSpots logoutSpots2 = logoutSpots;
        Objects.requireNonNull(logoutSpots2);
        this.f = logoutSpots2;
        super(n, player, n2, player.getName().toString() + "'s Logout Spot", 20.0f, (char)n3, false);
        this.c = player.getUUID();
        this.d = System.currentTimeMillis();
        this.e = player.getY();
        this.a(new Object[]{player});
        this.swinging = player.swinging;
        this.attackAnim = player.attackAnim;
        CallSite callSite = ZkmStringPool.a("r", (long)7268635228698079044L, (long)l);
        
        this.swingTime = player.swingTime;
        this.setShiftKeyDown(player.isShiftKeyDown());
        this.setSprinting(player.isSprinting());
        if (ZkmStringPool.a("r", (long)7377002099933756904L, (long)l) != false) {
            void var8_8;
            ZkmStringPool.a("r", (int)(++var8_8), (long)7305806287336262510L, (long)l);
        }
    
    }

    public void d(Object[] objectArray) {
        LinesTrianglesMode2 linesTrianglesMode2;
        boolean bl;
        StringState9 stringState9;
        SLogoutSpotUuidHelper sLogoutSpotUuidHelper;
        float f;
        Jo8AebRenderHelper jo8AebRenderHelper;
        Jo8AebRenderHelper jo8AebRenderHelper2 = (Jo8AebRenderHelper)objectArray[0];
        StringState9 stringState92 = (StringState9)objectArray[1];
        float f2 = ((Float)objectArray[2]).floatValue();
        long l = (Long)objectArray[3];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0x729C748433D1L;
        long l4 = l2 ^ 0x6FF3D2104BAEL;
        
        this.yOld = this.getY();
        jo8AebRenderHelper = jo8AebRenderHelper2;
        f = f2;
        sLogoutSpotUuidHelper = this;
        stringState9 = stringState92;
        bl = this.f.A.a();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        linesTrianglesMode2 = LogoutSpots.x.D.a(objectArray2) ? LinesTrianglesMode2.Triangles : LinesTrianglesMode2.Full;
    
        Object[] objectArray3 = new Object[7];
        objectArray3[6] = l3;
        objectArray3[5] = linesTrianglesMode2;
        objectArray3[4] = bl;
        objectArray3[3] = stringState9;
        objectArray3[2] = sLogoutSpotUuidHelper;
        objectArray3[1] = Float.valueOf(f);
        objectArray3[0] = jo8AebRenderHelper;
        RenderHelper2.a(objectArray3);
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

