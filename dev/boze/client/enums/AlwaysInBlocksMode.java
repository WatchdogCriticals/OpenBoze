/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.systems.modules.movement.Velocity;
import dev.boze.client.utils.access.MinecraftAccessor;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class AlwaysInBlocksMode
extends Enum {
    public static final AlwaysInBlocksMode Off;
    public static final AlwaysInBlocksMode Always;
    public static final AlwaysInBlocksMode InBlocks;
    public static final AlwaysInBlocksMode InBlocksS;
    public static final AlwaysInBlocksMode OnlyStill;
    private static final AlwaysInBlocksMode[] a;
    private static final long b;

    public static AlwaysInBlocksMode[] values() {
        return (AlwaysInBlocksMode[])a.clone();
    }

    public static AlwaysInBlocksMode valueOf(String string) {
        return Enum.valueOf(AlwaysInBlocksMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AlwaysInBlocksMode() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block65: {
            block61: {
                block62: {
                    block64: {
                        block63: {
                            block59: {
                                block60: {
                                    block58: {
                                        block57: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = AlwaysInBlocksMode.b ^ var2_2;
                                            var4_3 = v0 ^ 109687829978706L;
                                            var6_4 = v0 ^ 85549560041895L;
                                            var8_5 = v0 ^ 53361740856880L;
                                            var10_6 = ZkmStringPool.a("r", (long)-3113802013927949511L, (long)var2_2);
                                            
                                            v1 = new Object[1];
                                            v1[0] = var8_5;
                                            v2 = ZkmStringPool.a("\u00fd", (Object)Velocity.x, (Object)v1, (long)-2988161489804431674L, (long)var2_2);
                                            if (var10_6 == null) break block57;
                                        
                                            {
                                                if (v2 == false) return false;
                                            }
                                            v5 = new Object[1];
                                            v5[0] = var6_4;
                                            v2 = ZkmStringPool.a("\u00fd", (Object)Velocity.x, (Object)v5, (long)-3012077111191934044L, (long)var2_2);
                                        }
                                        
                                        if (v2 == false) return false;
                                    
                                        {
                                            v9 = this;
                                            v10 = AlwaysInBlocksMode.Always;
                                            v11 = var10_6;
                                            if (var2_2 <= 0L) ** GOTO lbl49
                                            if (v11 == null) break block58;
                                            if (v9 == v10) return true;
                                        }
                                        v9 = this;
                                        v10 = AlwaysInBlocksMode.InBlocks;
                                    }
                                    
                                    v11 = var10_6;
lbl49:
                                    // 2 sources

                                    if (var2_2 > 0L) {
                                        if (v11 == null) break block59;
                                    }
                                    ** GOTO lbl75
                                
                                    {
                                        if (v9 != v10) break block60;
                                        v16 = MinecraftAccessor.l.level.noCollision(MinecraftAccessor.l.player.getBoundingBox());
                                        if (var10_6 == null) return v16;
                                    }
                                    if (v16 == false) return true;
                                }
                                v9 = this;
                                v10 = AlwaysInBlocksMode.InBlocksS;
                            }
                            
                            if (var2_2 < 0L) break block61;
                            v11 = var10_6;
lbl75:
                            // 2 sources

                            if (v11 == null) break block61;
                        
                            {
                                if (v9 != v10) break block62;
                                v16 = MinecraftAccessor.l.level.noCollision(MinecraftAccessor.l.player.getBoundingBox());
                                v21 = var10_6;
                                if (var2_2 < 0L) ** GOTO lbl101
                                if (v21 == null) break block63;
                            }
                            if (v16) break block62;
                            v22 = new Object[1];
                            v22[0] = var4_3;
                            v16 = ClientComponent94.j(v22);
                        }
                        
                        v21 = var10_6;
lbl101:
                        // 2 sources

                        if (var2_2 >= 0L) {
                            if (v21 == null) break block64;
                        }
                        ** GOTO lbl115
                    
                        {
                            if (!v16) break block62;
                        }
                        v16 = ClientComponent94.i(new Object[0]);
                    }
                    
                    v21 = var10_6;
lbl115:
                    // 2 sources

                    if (v21 == null) return v16;
                
                    {
                        if (v16 != false) return true;
                    }
                }
                v9 = this;
                v10 = AlwaysInBlocksMode.OnlyStill;
            }
            
            if (v9 != v10) return false;
        
            {
                v30 = new Object[1];
                v30[0] = var4_3;
                v16 = ClientComponent94.j(v30);
                v31 = var10_6;
                if (var2_2 <= 0L) ** GOTO lbl150
                if (v31 == null) break block65;
                if (v16 == false) return false;
            }
            v16 = ClientComponent94.i(new Object[0]);
        }
        
        v31 = var10_6;
lbl150:
        // 2 sources

        if (v31 == null) return v16;
        if (v16 == false) return false;
        return true;
    
    }

    private static AlwaysInBlocksMode[] a(Object[] objectArray) {
        return new AlwaysInBlocksMode[]{Off, Always, InBlocks, InBlocksS, OnlyStill};
    }

    static {
        b = 11715582884951L;
        long l = b ^ 0x1A285F65AA24L;
        Off = new AlwaysInBlocksMode("Off", 0);
        Always = new AlwaysInBlocksMode("Always", 1);
        InBlocks = new AlwaysInBlocksMode("InBlocks", 2);
        InBlocksS = new AlwaysInBlocksMode("InBlocksS", 3);
        OnlyStill = new AlwaysInBlocksMode("OnlyStill", 4);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)5980013051451830419L, (long)l);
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

