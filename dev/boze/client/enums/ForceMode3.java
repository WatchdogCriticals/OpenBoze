/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffects
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.function.BooleanSupplier;
import net.minecraft.world.effect.MobEffects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ForceMode3
extends Enum
implements MinecraftAccessor {
    public static final ForceMode3 Off;
    public static final ForceMode3 Normal;
    public static final ForceMode3 Force;
    public static final ForceMode3 Auto;
    public static final String description;
    private final BooleanSupplier a;
    private static final ForceMode3[] b;
    private static final long c;

    public static ForceMode3[] values() {
        return (ForceMode3[])b.clone();
    }

    public static ForceMode3 valueOf(String string) {
        return Enum.valueOf(ForceMode3.class, string);
    }

    public boolean a(Object[] objectArray) {
        return this.a.getAsBoolean();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ForceMode3() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    private static ForceMode3[] a(Object[] objectArray) {
        return new ForceMode3[]{Off, Normal, Force, Auto};
    }

    static {
        c = 93537980059895L;
        Off = new ForceMode3("Off", 0, () -> false);
        Normal = new ForceMode3("Normal", 1, () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    l = c ^ 0x5D059B5B750FL;
                                    long l2 = l ^ 0x545A19C6A9E0L;
                                    callSite = ZkmStringPool.a("r", (long)7186895445220416331L, (long)l);
                                    
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l2;
                                    bl = ClientComponent80.a(objectArray);
                                    if (callSite == null) break block17;
                                
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = ForceMode3.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            
                            if (callSite == null) break block19;
                        
                            if (!bl) break block20;
                            return false;
                        }
                        bl = ForceMode3.l.player.onGround();
                    }
                    
                    if (callSite == null) break block21;
                
                    if (!bl) break block22;
                    return false;
                }
                double d = ForceMode3.l.player.getY() - ForceMode3.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            
            if (callSite == null) return bl;
            if (bl < false) return false;
            return true;
        
        });
        Force = new ForceMode3("Force", 2, () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    l = c ^ 0x673005524E05L;
                                    long l2 = l ^ 0x6E6F87CF92EAL;
                                    callSite = ZkmStringPool.a("r", (long)6392509347686342721L, (long)l);
                                    
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l2;
                                    bl = ClientComponent80.a(objectArray);
                                    if (callSite == null) break block17;
                                
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = ForceMode3.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            
                            if (callSite == null) break block19;
                        
                            if (!bl) break block20;
                            return false;
                        }
                        bl = ForceMode3.l.player.onGround();
                    }
                    
                    if (callSite == null) break block21;
                
                    if (!bl) break block22;
                    return true;
                }
                double d = ForceMode3.l.player.getY() - ForceMode3.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            
            if (callSite == null) return bl;
            if (bl < false) return false;
            return true;
        
        });
        Auto = new ForceMode3("Auto", 3, () -> {
            boolean bl;
            CallSite callSite;
            long l;
            block21: {
                block22: {
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    l = c ^ 0x47220A512DFL;
                                    long l2 = l ^ 0xD2DA238CE30L;
                                    callSite = ZkmStringPool.a("r", (long)318807948497403035L, (long)l);
                                    
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l2;
                                    bl = ClientComponent80.a(objectArray);
                                    if (callSite == null) break block17;
                                
                                    if (bl) break block18;
                                    return false;
                                }
                                bl = ForceMode3.l.player.hasEffect(MobEffects.LEVITATION);
                            }
                            
                            if (callSite == null) break block19;
                        
                            if (!bl) break block20;
                            return false;
                        }
                        bl = ForceMode3.l.player.onGround();
                    }
                    
                    if (callSite == null) break block21;
                
                    if (!bl) break block22;
                    return true;
                }
                double d = ForceMode3.l.player.getY() - ForceMode3.l.player.yo;
                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            }
            
            if (callSite == null) return bl;
            if (bl < false) return false;
            return true;
        
        });
        b = ForceMode3.a(new Object[0]);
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

