/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ForceMode2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.combat.AutoMine;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BlockComponent2
implements MinecraftAccessor,
ClientAccessor2 {
    public final LinkedList a;
    public final ValueSetting2 b;
    public final ModeOption c;
    public final ToggleOption d;
    public final ValueSetting2 e;
    private final OptionBase[] f;
    private static final long g = 49247083307201L;
    private static final Map j = new HashMap(13);
    private static final long k;

    public BlockComponent2() {
        long l;
        long l2 = l = g ^ 0x10D515D7545CL;
        long l3 = l2 ^ 0x796952BE207EL;
        long l4 = l2 ^ 0x99D5FB76E41L;
        this.a = new LinkedList();
        this.b = new ValueSetting2("Queue", 0, 0, (int)k, 1, "The max queue size\nIf 0, forces instant mining of manually selected blocks");
        this.c = new ModeOption("ManualPriority", ForceMode2.Off, "Prioritize manually selected blocks\n - Off: Don't prioritise\n - On: Prioritise\n - Force: LIFO instead of FIFO queue\nLIFO = Last in, first out\nFIFO = First in, first out\n", l3, (OptionBase)this.b);
        this.d = new ToggleOption("Repetitive", false, l4, "Add blocks repetitively when holding down left click\nLets you mine several blocks without clicking several times\n", (OptionBase)this.b);
        this.e = new ValueSetting2("Repeat", 0, 0, 4, 1, "Repeat mining in same direction this many times\nIf set to 1, will mine 2 blocks in a row when you click a block\nLikewise for higher values\n");
        this.f = new OptionBase[]{this.b, this.c, this.d, this.e};
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            string = (String)objectArray[0];
            long l2 = (Long)objectArray[1];
            l = (l2 = g ^ l2) ^ 0x52752910B703L;
            CallSite callSite = ZkmStringPool.a("r", (long)5830689584688499596L, (long)l2);
            
            if (!AutoMine.y) return;
        
            {
                localPlayer = BlockComponent2.l.player;
                if (callSite == null) break block6;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = BlockComponent2.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Queue @" + localPlayer.tickCount + "] " + string;
        ChatImpl.c(objectArray2);
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.f;
    }

    public void b(Object[] objectArray) {
        this.a.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] var1_1) {
        block54: {
            block60: {
                block56: {
                    block59: {
                        block57: {
                            block55: {
                                block58: {
                                    block52: {
                                        block53: {
                                            block50: {
                                                block51: {
                                                    var3_2 = (Long)var1_1[0];
                                                    var2_3 = (BlockHelper5)var1_1[1];
                                                    v0 = var3_2 = BlockComponent2.g ^ var3_2;
                                                    var5_4 = v0 ^ 71944427558195L;
                                                    var7_5 = v0 ^ 64537925438780L;
                                                    var9_6 = v0 ^ 26756840931736L;
                                                    v1 = ZkmStringPool.a("r", (long)-4821152670278785423L, (long)var3_2);
                                                    v2 = new Object[2];
                                                    v2[1] = var7_5;
                                                    v2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString();
                                                    ZkmStringPool.a("r", (Object)v2, (long)-4722393656194158516L, (long)var3_2);
                                                    var11_7 = v1;
                                                    
                                                    v3 /* !! */  = this.a.contains(var2_3);
                                                    if (var11_7 == null) break block50;
                                                
                                                    {
                                                        if (v3 /* !! */  == 0) break block51;
                                                    }
                                                    v6 = new Object[2];
                                                    v6[1] = var7_5;
                                                    v6[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>";
                                                    ZkmStringPool.a("r", (Object)v6, (long)-4722393656194158516L, (long)var3_2);
                                                    return false;
                                                }
                                                v7 = new Object[2];
                                                v7[1] = var9_6;
                                                v7[0] = var2_3.a;
                                                v3 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)AutoMine.x.D, (Object)v7, (long)-4699370311929160611L, (long)var3_2);
                                            }
                                            
                                            v8 = var11_7;
                                            if (var3_2 > 0L) {
                                                if (v8 == null) break block52;
                                            }
                                            ** GOTO lbl62
                                        
                                            {
                                                if (v3 /* !! */  == 0) break block53;
                                            }
                                            v11 = new Object[2];
                                            v11[1] = var7_5;
                                            v11[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>";
                                            ZkmStringPool.a("r", (Object)v11, (long)-4722393656194158516L, (long)var3_2);
                                            return false;
                                        }
                                        v3 /* !! */  = this.a.size();
                                    }
                                    
                                    v8 = var11_7;
lbl62:
                                    // 2 sources

                                    if (v8 == null) return (boolean)v3 /* !! */ ;
                                
                                    {
                                        if (v3 /* !! */  >= Math.max(1, this.b.a(new Object[0]))) break block54;
                                        v18 /* !! */  = this.b.a(new Object[0]);
                                        if (var11_7 == null) break block55;
                                    }
                                    if (v18 /* !! */  != 0) break block58;
                                    v19 = new Object[1];
                                    v19[0] = var5_4;
                                    v18 /* !! */  = (int)ZkmStringPool.a("\u00fd", (Object)AutoMine.x.D, (Object)v19, (long)-4854025226643822542L, (long)var3_2);
                                    v20 = var11_7;
                                    if (var3_2 < 0L) ** GOTO lbl105
                                    if (v20 != null) {
                                        if (v18 /* !! */  == 0) {
                                            v21 = new Object[2];
                                            v21[1] = var7_5;
                                            v21[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>";
                                            ZkmStringPool.a("r", (Object)v21, (long)-4722393656194158516L, (long)var3_2);
                                            return false;
                                        } else {
                                            ** GOTO lbl100
                                        }
                                    }
                                    break block55;
                                }
                                v18 /* !! */  = (int)this.a.isEmpty();
                            }
                            
                            v20 = var11_7;
lbl105:
                            // 2 sources

                            if (v20 == null) break block56;
                        
                            {
                                if (v18 /* !! */  != 0) break block57;
                                v27 = this;
                            }
                            if (var11_7 == null || var3_2 <= 0L) break block59;
                            if (v27.c.a() != ForceMode2.Force) break block57;
                            this.a.addFirst(var2_3);
                            v28 /* !! */  = var11_7;
                            if (var3_2 < 0L) break block60;
                            if (v28 /* !! */  != null) break block56;
                        }
                        v27 = this;
                    }
                    v18 /* !! */  = (int)v27.a.add(var2_3);
                }
                v29 = new Object[2];
                v29[1] = var7_5;
                v28 /* !! */  = v29;
                v29[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>";
            }
            ZkmStringPool.a("r", (Object)v28 /* !! */ , (long)-4722393656194158516L, (long)var3_2);
            return true;
        }
        v30 = new Object[2];
        v30[1] = var7_5;
        v30[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>" + var2_3.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oJ.a>";
        ZkmStringPool.a("r", (Object)v30, (long)-4722393656194158516L, (long)var3_2);
        return (boolean)0;
    }

    public BlockHelper5 a(Object[] objectArray) {
        return (BlockHelper5)this.a.poll();
    }

    public boolean b(Object[] objectArray) {
        return this.a.isEmpty();
    }

    public int a(Object[] objectArray) {
        return this.a.size();
    }

    public void c(Object[] objectArray) {
        this.a.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] var1_1) {
        var2_2 = (BlockPos)var1_1[0];
        var3_3 = (Long)var1_1[1];
        var3_3 = BlockComponent2.g ^ var3_3;
        var6_4 = this.a.iterator();
        var5_5 = ZkmStringPool.a("r", (long)9109899563840677130L, (long)var3_3);
        do {
            if (var6_4.hasNext() == false) return false;
            var7_6 = (BlockHelper5)var6_4.next();
            
            v0 = var7_6.a.equals((Object)var2_2);
            v1 = var5_5;
            if (var3_3 >= 0L) {
                if (v1 == null) return v0;
            }
            ** GOTO lbl23
        
            {
                v1 = var5_5;
lbl23:
                // 2 sources

                if (v1 == null) return v4;
            }
            if (!v0) continue;
            return true;
        } while (var5_5 != null);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = g ^ 0x5C4AFA1C4E03L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 371502090806044745L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

