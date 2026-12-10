/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class PlaceFullMode
extends Enum {
    public static final PlaceFullMode Place;
    public static final PlaceFullMode Full;
    public static final PlaceFullMode Break;
    public int ticks;
    public int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    private static final PlaceFullMode[] d;
    private static final long e;

    public static PlaceFullMode[] values() {
        return (PlaceFullMode[])d.clone();
    }

    public static PlaceFullMode valueOf(String string) {
        return Enum.valueOf(PlaceFullMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PlaceFullMode() {
        void var2_-1;
        void var1_-1;
    }

    private int a(Object[] objectArray) {
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        long l = (Long)objectArray[1];
        l = e ^ l;
        
        if (livingEntity == MinecraftAccessor.l.player) {
            return this.a;
        }
    
        return this.ticks;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Vec3 a(Object[] var1_1) {
        block23: {
            block22: {
                block21: {
                    block19: {
                        block20: {
                            var4_2 = (Player)var1_1[0];
                            var2_3 = (Long)var1_1[1];
                            v0 = var2_3 = PlaceFullMode.e ^ var2_3;
                            var5_4 = v0 ^ 46819832561463L;
                            var7_5 = v0 ^ 103615029489600L;
                            var9_6 = ZkmStringPool.a("r", (long)6019298319564805598L, (long)var2_3);
                            
                            v1 = new Object[3];
                            v1[2] = var4_2;
                            v1[1] = false;
                            v1[0] = var5_4;
                            v2 = ClientComponent94.b(v1);
                            if (var9_6 == false) break block19;
                        
                            {
                                if (v2 == 0) break block20;
                                cfr_temp_0 = var4_2.getY() - Math.floor(var4_2.getY()) - 0.2;
                                v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                ** if (var2_3 < 0L) goto lbl-1000
                            }
lbl-1000:
                            // 1 sources

                            {
                                if (v2 < 0) {
                                    return var4_2.position();
                                } else {
                                    ** GOTO lbl36
                                }
                            }
lbl-1000:
                            // 1 sources

                            {
                                break block19;
                            }
                        }
                        
                        v7 = this.b;
                        if (var2_3 <= 0L) return (Vec3)v7;
                        v2 = v7.containsKey(var4_2);
                    
                    }
                    
                    if (v2 == 0) break block21;
                    v9 = this.b;
                    v10 = var4_2;
                
                    v7 = v9.get(v10);
                    return (Vec3)v7;
                }
                
                v12 = var4_2;
                if (var4_2 != MinecraftAccessor.l.player) break block22;
                v13 = this.a;
                break block23;
            
            }
            v13 = this.ticks;
        }
        v15 = new Object[3];
        v15[2] = v13;
        v15[1] = var7_5;
        v15[0] = v12;
        var10_7 = ZkmStringPool.a("r", (Object)v15, (long)5980894295189890531L, (long)var2_3);
        this.b.put(var4_2, var10_7);
        return var10_7;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private AABB a(Object[] objectArray) {
        PlaceFullMode placeFullMode;
        long l;
        Player player;
        long l2;
        block5: {
            block6: {
                l2 = (Long)objectArray[0];
                player = (Player)objectArray[1];
                l = (l2 = e ^ l2) ^ 0x65C6BB02F353L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4758193137494075714L, (long)l2);
                
                placeFullMode = this;
                if (callSite != false) break block5;
            
                if (!placeFullMode.c.containsKey(player)) break block6;
                return (AABB)this.c.get(player);
            }
            placeFullMode = this;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = player;
        CallSite callSite = ZkmStringPool.a("\u00fd", (Object)((Object)placeFullMode), (Object)objectArray2, (long)-4668453712671588765L, (long)l2);
        AABB aABB = player.getDimensions(player.getPose()).makeBoundingBox((Vec3)callSite);
        this.c.put(player, aABB);
        return aABB;
    }

    private static PlaceFullMode[] a(Object[] objectArray) {
        return new PlaceFullMode[]{Place, Full, Break};
    }

    static {
        e = 47244374449467L;
        long l = e ^ 0x7C78DEB9BBCBL;
        Place = new PlaceFullMode("Place", 0);
        Full = new PlaceFullMode("Full", 1);
        Break = new PlaceFullMode("Break", 2);
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)-6551140713319416985L, (long)l);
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

