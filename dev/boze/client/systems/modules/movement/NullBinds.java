/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.PressRepeatMode;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.KeybindHelper2;
import dev.boze.client.utils.state.KeyRepeatState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class NullBinds
extends Module {
    public static final NullBinds x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private static final long F;
    private static final Map I;

    public NullBinds() {
        long l = F ^ 0x3782A52D5DD7L;
        long l2 = l ^ 0x4B1785E6188CL;
        super("NullBinds", "Only the most recently pressed key in each movement pair is active", HudGraphMode.Movement, l2);
        this.y = new ToggleOption("Forward", true, "Only the most recently pressed of forward/backward is active");
        this.z = new ToggleOption("Sideways", true, "Only the most recently pressed of left/right is active");
        this.A = new ToggleOption("Restore", false, "When the active key is released, resume the opposite key if it's still held");
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            block6: {
                long l = F ^ 0x7FD357008517L;
                long l2 = l ^ 0x1074304AAAF9L;
                CallSite callSite = ZkmStringPool.a("r", (long)571663522861049886L, (long)l);
                
                if (callSite == null) break block5;
            
                {
                    if (NullBinds.l.options == null) break block6;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = this.B;
                objectArray[1] = l2;
                objectArray[0] = NullBinds.l.options.keyUp;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)476780270187013143L, (long)l);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = this.C;
                objectArray2[1] = l2;
                objectArray2[0] = NullBinds.l.options.keyDown;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)476780270187013143L, (long)l);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = this.D;
                objectArray3[1] = l2;
                objectArray3[0] = NullBinds.l.options.keyLeft;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)476780270187013143L, (long)l);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = this.E;
                objectArray4[1] = l2;
                objectArray4[0] = NullBinds.l.options.keyRight;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)476780270187013143L, (long)l);
            }
            this.B = false;
            this.C = false;
            this.D = false;
            this.E = false;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        boolean bl;
        KeyMapping keyMapping;
        block11: {
            CallSite callSite;
            long l;
            long l2;
            block10: {
                keyMapping = (KeyMapping)objectArray[0];
                l2 = (Long)objectArray[1];
                boolean bl2 = (Boolean)objectArray[2];
                l = (l2 = F ^ l2) ^ 0x6089BB01C917L;
                callSite = ZkmStringPool.a("r", (long)2990653862376130160L, (long)l2);
                
                bl = bl2;
                if (callSite == null) break block10;
            
                {
                    if (!bl) return;
                }
                bl = keyMapping.isUnbound();
            }
            
            if (callSite == null) break block11;
            if (bl) {
                return;
            }
        
            
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = KeybindHelper2.a(new Object[]{keyMapping});
            bl = ClientComponent112.a(objectArray2);
        
        }
        if (!bl) return;
        keyMapping.setDown(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        boolean bl;
        long l;
        long l2;
        block11: {
            block12: {
                l2 = F ^ 0x7867D1DB75DCL;
                l = l2 ^ 0x1C7D5B83031AL;
                CallSite callSite = ZkmStringPool.a("r", (long)-637836292411516715L, (long)l2);
                
                if (NullBinds.l.options == null) {
                    return;
                }
            
                
                bl = this.y.a();
                if (callSite == null) break block11;
            
                {
                    if (!bl) break block12;
                }
                Object[] objectArray = new Object[5];
                objectArray[4] = l;
                objectArray[3] = true;
                objectArray[2] = NullBinds.l.options.keyDown;
                objectArray[1] = NullBinds.l.options.keyUp;
                objectArray[0] = keyRepeatState;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-612981881918622633L, (long)l2);
            }
            
            bl = this.z.a();
        
        }
        if (bl) {
            Object[] objectArray = new Object[5];
            objectArray[4] = l;
            objectArray[3] = false;
            objectArray[2] = NullBinds.l.options.keyRight;
            objectArray[1] = NullBinds.l.options.keyLeft;
            objectArray[0] = keyRepeatState;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-612981881918622633L, (long)l2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] var1_1) {
        block71: {
            block74: {
                block73: {
                    block72: {
                        block70: {
                            block68: {
                                block69: {
                                    block66: {
                                        block67: {
                                            block65: {
                                                block64: {
                                                    var3_2 = (KeyRepeatState)var1_1[0];
                                                    var2_3 = (KeyMapping)var1_1[1];
                                                    var7_4 = (KeyMapping)var1_1[2];
                                                    var6_5 = (Boolean)var1_1[3];
                                                    var4_6 = (Long)var1_1[4];
                                                    v0 = var4_6 = NullBinds.F ^ var4_6;
                                                    var8_7 = v0 ^ 117872526594111L;
                                                    var10_8 = v0 ^ 12221238888152L;
                                                    var12_9 = v0 ^ 18457484482738L;
                                                    var14_10 = ZkmStringPool.a("r", (long)8117989473662672728L, (long)var4_6);
                                                    
                                                    v1 = var2_3.isUnbound();
                                                    if (var14_10 == null) break block64;
                                                    if (v1 != false) return;
                                                    ** GOTO lbl21
                                                
                                                }
                                                
                                                if (var14_10 == null) break block65;
                                                if (v1) {
                                                    return;
                                                }
                                            
                                                v1 = var2_3.matches(var3_2.f);
                                            }
                                            var15_11 = v1;
                                            var16_12 = var7_4.matches(var3_2.f);
                                            
                                            v5 = var15_11;
                                            if (var14_10 == null) break block66;
                                            if (v5) break block67;
                                            ** GOTO lbl45
                                        
                                        }
                                        v5 = var15_11;
                                    }
                                    
                                    v7 = var14_10;
lbl64:
                                    // 2 sources

                                    if (v7 == null) break block68;
                                    if (!v5) break block69;
                                    ** GOTO lbl70
                                
                                }
                                v5 = var15_11;
                            }
                            
                            v13 = v5 != false ? var2_3 : var7_4;
                        
                            var17_13 = v13;
                            
                            v15 = var15_11 != false ? var7_4 : var2_3;
                        
                            var18_14 = v15;
                            
                            v17 = var3_2.g;
                            v18 = PressRepeatMode.Press;
                            v19 = var14_10;
                            if (var4_6 <= 0L) ** GOTO lbl136
                            if (v19 == null) break block70;
                            if (v17 != v18) ** GOTO lbl127
                            ** GOTO lbl106
                        
                        }
                        
                        if (var4_6 <= 0L) break block71;
                        v19 = var14_10;
lbl136:
                        // 2 sources

                        if (v19 == null) break block71;
                        if (v17 != v18) ** GOTO lbl211
                        ** GOTO lbl142
                    
                    }
                    
                    v28 = var14_10;
lbl176:
                    // 2 sources

                    if (v28 == null) break block73;
                    if (v27 /* !! */  == false) return;
                    ** GOTO lbl182
                
                }
                if (v27 /* !! */  == false) return;
                v34 = var18_14;
            }
            
            v34.setDown(true);
            v38 = new Object[4];
            v38[3] = false;
            v38[2] = var6_5;
            v38[1] = var12_9;
            v38[0] = var18_14;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)v38, (long)8258441581978951826L, (long)var4_6);
            if (var14_10 != null) return;
lbl211:
            // 2 sources

            v17 = var3_2.g;
            v18 = PressRepeatMode.Repeat;
        
        }
        
        if (v17 != v18) return;
        v40 = new Object[3];
        v40[2] = var10_8;
        v40[1] = var6_5;
        v40[0] = var17_13;
        if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v40, (long)8318792868117874010L, (long)var4_6) == false) return;
        ** GOTO lbl229
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        long l;
        KeyMapping keyMapping;
        block8: {
            boolean bl2;
            block9: {
                keyMapping = (KeyMapping)objectArray[0];
                boolean bl3 = (Boolean)objectArray[1];
                l = (Long)objectArray[2];
                l = F ^ l;
                
                if (!bl3) break block8;
            
                {
                    if (keyMapping != NullBinds.l.options.keyUp) break block9;
                }
                bl2 = this.B;
                return bl2;
            }
            bl2 = this.C;
            return bl2;
        }
        
        if (keyMapping == NullBinds.l.options.keyLeft) {
            bl = this.D;
            return bl;
        }
    
        bl = this.E;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        long l;
        KeyMapping keyMapping;
        block18: {
            block19: {
                block20: {
                    keyMapping = (KeyMapping)objectArray[0];
                    l = (Long)objectArray[1];
                    boolean bl2 = (Boolean)objectArray[2];
                    bl = (Boolean)objectArray[3];
                    l = F ^ l;
                    callSite = ZkmStringPool.a("r", (long)-6012868515546479747L, (long)l);
                    
                    if (!bl2) break block18;
                
                    {
                        if (l <= 0L) break block19;
                        if (keyMapping != NullBinds.l.options.keyUp) break block20;
                        this.B = bl;
                        if (callSite != null) return;
                    }
                }
                this.C = bl;
            }
            if (callSite != null) return;
        }
        if (l <= 0L) return;
        if (keyMapping == NullBinds.l.options.keyLeft) {
            this.D = bl;
            if (callSite != null) return;
        }
        this.E = bl;
    }

    static {
        F = 12448735200407L;
        I = new HashMap(13);
        x = new NullBinds();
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

