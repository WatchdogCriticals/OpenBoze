/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ServerboundSwingPacket
 *  net.minecraft.world.InteractionHand
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AnarchyGhostMode14;
import dev.boze.client.enums.FullSemiMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.OffhandMainhandMode;
import dev.boze.client.enums.StrictMode3;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.HandSwingC2SPacketAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;

public class Swing
extends Module {
    public static final Swing x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ModeOption A;
    private final ModeOption B;
    private final ModeOption C;
    public static long D;
    private boolean E;
    private static final long F;
    private static final Map I;
    private static final long J;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l2 = (l = F ^ l) ^ 0x1419CDCC6855L;
            CallSite callSite = ZkmStringPool.a("r", (long)-8546228654536668342L, (long)l);
            
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray2, (long)-8614453494414074510L, (long)l);
            if (callSite == null) return (boolean)object;
        
            {
                if (object == false && this.y.a() != AnarchyGhostMode14.Ghost) break block8;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    private boolean b() {
        Object object;
        block2: {
            block3: {
                long l = F ^ 0x74141CA61895L;
                long l2 = l ^ 0x3ADDCE0796C1L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4126238134995417965L, (long)l);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                object = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-4102802025254671496L, (long)l);
                if (callSite == null) break block2;
                if (object != false) break block3;
            
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    public Swing() {
        long l;
        long l2 = l = F ^ 0x4DE56E97DDFL;
        long l3 = l2 ^ 0x61634091F024L;
        long l4 = l2 ^ 0x53D26FAB650BL;
        super("Swing", "Modifies swinging", HudGraphMode.Misc, l4);
        this.y = new ModeOption("Mode", AnarchyGhostMode14.Anarchy, "Mode for Swing", () -> {
            Object object;
            block2: {
                block3: {
                    long l = F ^ 0x172750ACEDB2L;
                    long l2 = l ^ 0x6D3C2438D2ABL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3718789618094010804L, (long)l);
                    
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l2;
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)objectArray, (long)3642612847049385868L, (long)l);
                    if (callSite == null) break block2;
                    if (object != false) break block3;
                
                    object = true;
                    break block2;
                }
                object = false;
            }
            return (boolean)object;
        });
        this.z = new ToggleOption("Render", true, "Render swinging");
        this.A = new ModeOption("OnlyCrystal", FullSemiMode.Off, "Only apply swing changes for AutoCrystal\n - Full: Only render crystal swings\n - Semi: Render all swings, only apply Type to crystal\n", l3, (OptionBase)this.z);
        this.B = new ModeOption("Type", OffhandMainhandMode.Shuffle, "Swing type");
        this.C = new ModeOption("Cancel", StrictMode3.Off, "Cancel swing packets", this::b);
        this.E = false;
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block89: {
            block88: {
                block86: {
                    block91: {
                        block87: {
                            block85: {
                                block90: {
                                    block84: {
                                        block83: {
                                            var2_2 = Swing.F ^ 124489000854077L;
                                            var4_3 = var2_2 ^ 15112678913853L;
                                            var6_4 = ZkmStringPool.a("r", (long)8940961839318515259L, (long)var2_2);
                                            
                                            v0 = new Object[1];
                                            v0[0] = var4_3;
                                            if (!ClientComponent80.a(v0)) {
                                                return;
                                            }
                                        
                                            
                                            v2 = var1_1.c instanceof ServerboundSwingPacket;
                                        
                                            
                                            if (v2 == false) return;
                                            v4 = var1_1.c;
                                        
                                            var7_5 = (ServerboundSwingPacket)v4;
                                            
                                            v6 = this;
                                        
                                            {
                                                if (v6.C.a() == StrictMode3.Off) break block83;
                                            }
                                            
                                            v9 = ZkmStringPool.a("\u00fd", (Object)this, (long)9204631136686037861L, (long)var2_2);
                                        
                                            if (v9 != false && (this.C.a() == StrictMode3.Normal || Swing.l.gameMode.isDestroying())) {
                                                var1_1.a(new Object[0]);
                                            }
                                        }
                                        
                                        if (System.currentTimeMillis() - Swing.D >= Swing.J) break block84;
                                    
                                        v16 = true;
                                        break block90;
                                    }
                                    v16 = false;
                                }
                                var8_6 = v16;
                                var9_7 = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)9194052881853019919L, (long)var2_2);
                                
                                v17 = this.A.a();
                            
                                {
                                    if (v17 != FullSemiMode.Semi) break block85;
                                    v22 = var8_6;
                                }
                                if (!v22) break block86;
                            }
                            
                            if (this.B.a() == OffhandMainhandMode.Offhand) {
                            }
                            ** GOTO lbl94
                        
                            var9_7 = InteractionHand.OFF_HAND;
                            
                            break block86;
lbl94:
                            // 1 sources

                            v24 = this.B.a();
                            v25 = OffhandMainhandMode.Mainhand;
                        
                            
                            if (v24 == v25) {
                            }
                            ** GOTO lbl108
                        
                            var9_7 = InteractionHand.MAIN_HAND;
                            
                            break block86;
lbl108:
                            // 1 sources

                            v28 = this.B.a();
                            v29 = OffhandMainhandMode.Opposite;
                        
                            
                            
                            if (v28 != v29) ** GOTO lbl-1000
                        
                        
                            {
                                var9_7 = ZkmStringPool.a("\u00fd", (Object)var7_5, (long)9194052881853019919L, (long)var2_2) == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                            }
                            
                            break block86;
                        
lbl-1000:
                            // 1 sources

                            {
                                v37 = this.B.a();
                            }
                            
                            if (v37 != OffhandMainhandMode.Shuffle) break block86;
                        
                            {
                                var9_7 = this.E != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                            }
                            
                            v40 = this;
                            if (this.E) break block87;
                        
                            v42 = true;
                            break block91;
                        }
                        v42 = false;
                    }
                    v40.E = v42;
                }
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (long)9204631136686037861L, (long)var2_2) == false) break block88;
            
                ((HandSwingC2SPacketAccessor)var7_5).setHand((InteractionHand)var9_7);
            
            }
            
            v45 = this.z.a();
        
            if (v45 == false) return;
            
            if (this.A.a() != FullSemiMode.Full) break block89;
        
            {
                if (var8_6 == false) return;
            }
        }
        Swing.l.player.swing((InteractionHand)var9_7, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        F = 36058061986072L;
        I = new HashMap(13);
        long l = F ^ 0x6A1046A334C1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -3201636677103706221L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                J = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Swing();
                D = 0L;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

