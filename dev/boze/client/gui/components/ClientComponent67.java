/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.movement.ElytraFly;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent67
implements MinecraftAccessor {
    private final ElytraFly a;
    private boolean b = false;
    private boolean c = false;
    private boolean d = true;
    private float e = 40.0f;
    private double f = 0.0;
    private double g = 0.0;
    private int h = 0;
    private static final long i = 121304670744632L;
    private static final Map m = new HashMap(13);
    private static final long n;

    public ClientComponent67(ElytraFly elytraFly) {
        this.a = elytraFly;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = i ^ l;
            callSite = ZkmStringPool.a("r", (long)-1262467616436304956L, (long)l);
            
            bl = this.b;
            if (callSite != false) break block7;
        
            {
                if (!bl) return false;
            }
            bl = this.c;
        }
        
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    
    }

    public boolean b(Object[] objectArray) {
        return this.b;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public float a(Object[] var1_1) {
        block93: {
            block92: {
                block91: {
                    block90: {
                        block89: {
                            block87: {
                                block88: {
                                    block84: {
                                        block85: {
                                            block86: {
                                                block79: {
                                                    block80: {
                                                        block83: {
                                                            block82: {
                                                                block81: {
                                                                    var2_2 = (Long)var1_1[0];
                                                                    v0 = var2_2 = ClientComponent67.i ^ var2_2;
                                                                    var4_3 = v0 ^ 130987740518088L;
                                                                    var6_4 = v0 ^ 63639733392729L;
                                                                    var9_5 = ClientComponent67.l.player.getY();
                                                                    var11_6 = this.a.U.a(new Object[0]);
                                                                    var12_7 = this.a.T.a(new Object[0]);
                                                                    var8_8 = ZkmStringPool.a("r", (long)-1336182826052698094L, (long)var2_2);
                                                                    
                                                                    v1 /* !! */  = this.b;
                                                                    if (var8_8 == false) break block79;
                                                                    if (v1 /* !! */  != 0) break block80;
                                                                    ** GOTO lbl19
                                                                
                                                                }
                                                                
                                                                v5 = var8_8;
lbl48:
                                                                // 2 sources

                                                                if (v5 == false) break block83;
                                                                if (v4 /* !! */  == false) break block82;
                                                            
                                                                v4 /* !! */  = (double)true;
                                                                break block83;
                                                            }
                                                            v4 /* !! */  = (double)false;
                                                        }
                                                        v3.c = v4 /* !! */ ;
                                                        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1328872810454370291L, (long)var2_2);
                                                        ZkmStringPool.a("r", (Object)String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/pz.a>", new Object[]{var9_5, this.c}), (long)-1314218673622497860L, (long)var2_2);
                                                    }
                                                    v1 /* !! */  = this.c;
                                                }
                                                
                                                v11 = var8_8;
                                                if (var2_2 <= 0L) ** GOTO lbl96
                                                if (v11 == false) break block84;
                                                if (v1 /* !! */  == 0) break block85;
                                                ** GOTO lbl80
                                            
                                                this.c = false;
                                                v15 = 9412;
                                                ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-1328872810454370291L, (long)var2_2);
                                            }
                                            ZkmStringPool.a("r", (Object)String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/pz.a>", new Object[]{var9_5, Float.valueOf(this.e)}), (long)-1314218673622497860L, (long)var2_2);
                                        }
                                        v1 /* !! */  = (cfr_temp_2 = var9_5 - ((double)var12_7 - 10.0)) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    }
                                    
                                    v11 = var8_8;
lbl96:
                                    // 2 sources

                                    if (v11 == false) break block87;
                                    if (v1 /* !! */  >= 0) break block88;
                                    ** GOTO lbl102
                                
                                }
                                v1 /* !! */  = (int)this.d;
                            }
                            
                            v18 = var8_8;
lbl131:
                            // 2 sources

                            if (v18 == false) break block89;
                            if (v1 /* !! */  == 0) ** GOTO lbl156
                            ** GOTO lbl137
                        
                        }
                        
                        if (var2_2 > 0L) {
                            if (v1 /* !! */  != 0) break block90;
                            cfr_temp_4 = var9_5 - (double)var11_6;
                            v1 /* !! */  = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        }
                        if (v1 /* !! */  < 0) break block90;
                        ** GOTO lbl177
                    
                    }
                    v26 = this;
                }
                v31 = new Object[1];
                v31[0] = var4_3;
                var13_9 = ZkmStringPool.a("\u00fd", (Object)v26, (Object)v31, (long)-1183296309711999892L, (long)var2_2);
                
                v32 = this.d;
                if (var8_8 == false) break block92;
                if (v32 != 0) ** GOTO lbl215
                ** GOTO lbl196
            
            }
            
            if (v32 == 0) break block93;
            v40 = ClientComponent67.l.player.getXRot();
            if (var8_8 == false) return v40;
            ** GOTO lbl233
        
        }
        v40 = this.e;
        return v40;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float b(Object[] objectArray) {
        double d;
        block25: {
            double d2;
            double d3;
            block26: {
                double d4;
                long l;
                block27: {
                    CallSite callSite;
                    block28: {
                        int n;
                        double d5;
                        double d6;
                        block22: {
                            block24: {
                                ClientComponent67 clientComponent67;
                                block23: {
                                    l = (Long)objectArray[0];
                                    l = i ^ l;
                                    double[] dArray = this.a.V.a();
                                    d6 = Math.min(dArray[0], dArray[1]);
                                    d5 = Math.max(dArray[0], dArray[1]);
                                    callSite = ZkmStringPool.a("r", (long)-8393313608744327454L, (long)l);
                                    
                                    ClientComponent67 clientComponent672 = this;
                                    clientComponent67 = clientComponent672;
                                    n = clientComponent672.h - 1;
                                    if (callSite == false) break block22;
                                
                                    {
                                        clientComponent67.h = n;
                                        if (n <= 0) break block23;
                                        clientComponent67 = this;
                                        if (l < 0L) break block24;
                                    }
                                    if (clientComponent67.g < d6) break block23;
                                    double d7 = this.g - d5;
                                    d4 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                    if (l < 0L) break block27;
                                    if (d4 <= 0) break block28;
                                }
                                clientComponent67 = this;
                            }
                            
                            n = d6 == d5 ? 0 : (d6 > d5 ? 1 : -1);
                        
                        }
                        clientComponent67.g = n == 0 ? d6 : ThreadLocalRandom.current().nextDouble(d6, d5);
                        this.h = ThreadLocalRandom.current().nextInt(5, (int)ClientComponent67.n);
                    }
                    
                    d = this.f;
                    if (l <= 0L) break block25;
                    d3 = 0.0;
                    if (callSite == false) break block26;
                    double d8 = d - d3;
                    d4 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                
                }
                
                if (d4 <= 0) {
                    this.f = this.g;
                }
            
                this.f += (this.g - this.f) * 0.2;
                d2 = 0.0;
                d3 = this.f * 5.0;
            }
            d = Math.max(d2, d3);
        }
        return (float)d;
    }

    private void a(Object[] objectArray) {
        this.d = true;
        this.e = Mth.clamp((float)ClientComponent67.l.player.getXRot(), (float)-40.0f, (float)40.0f);
    }

    public void b(Object[] objectArray) {
        this.b = false;
        this.c = false;
    }

    private boolean c(Object[] objectArray) {
        boolean bl;
        double d;
        Vec3 vec3;
        long l;
        block5: {
            double d2;
            block4: {
                int n = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                l = i ^ l;
                vec3 = ClientComponent67.l.player.getEyePosition();
                CallSite callSite = ZkmStringPool.a("r", (long)723020197556234166L, (long)l);
                d = Math.min((double)n + 1.0, (double)ClientComponent67.l.level.getMaxY() + 1.0);
                
                double d3 = d - vec3.y;
                d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                if (callSite != false) break block4;
                if (d2 > 0) break block5;
            
                d2 = 1.0;
            }
            return (boolean)d2;
        }
        BlockHitResult blockHitResult = ClientComponent67.l.level.clip(new ClipContext(vec3, new Vec3(vec3.x, d, vec3.z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, (Entity)ClientComponent67.l.player));
        
        bl = blockHitResult.getType() == HitResult.Type.MISS;
    
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x1E159B0B1305L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1069738885595576055L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                ClientComponent67.n = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

