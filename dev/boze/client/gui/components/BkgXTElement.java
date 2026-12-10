/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.IBeamMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent12;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.BooleanState6;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.LongState18;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class BkgXTElement
extends ClientComponent12 {
    private boolean g = false;

    public BkgXTElement(String string, double d, double d2, double d3, double d4) {
        super(string, d, d2, d3, d4);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(Object[] var1_1) {
        block46: {
            block41: {
                block45: {
                    block40: {
                        block44: {
                            block39: {
                                block43: {
                                    block38: {
                                        block42: {
                                            block37: {
                                                block36: {
                                                    block35: {
                                                        block32: {
                                                            block34: {
                                                                block33: {
                                                                    var2_2 = (Long)var1_1[0];
                                                                    var4_3 = (GuiGraphicsExtractor)var1_1[1];
                                                                    var6_4 = (Integer)var1_1[2];
                                                                    var7_5 = (Integer)var1_1[3];
                                                                    var5_6 = ((Float)var1_1[4]).floatValue();
                                                                    v0 = var2_2;
                                                                    var8_7 = v0 ^ 80906923215754L;
                                                                    var10_8 = v0 ^ 134520091089091L;
                                                                    var12_9 = v0 ^ 66467102440767L;
                                                                    var14_10 = v0 ^ 14223243735358L;
                                                                    var16_11 = v0 ^ 94579366518602L;
                                                                    var18_12 = v0 ^ 34317963077042L;
                                                                    var20_13 = v0 ^ 28478020027405L;
                                                                    var22_14 = v0 ^ 95555771855260L;
                                                                    v1 = ZkmStringPool.a("r", (long)-4302880648032951184L, (long)var2_2);
                                                                    v2 = new Object[1];
                                                                    v2[0] = var20_13;
                                                                    v3 = new Object[1];
                                                                    v3[0] = var20_13;
                                                                    v4 = new Object[1];
                                                                    v4[0] = var8_7;
                                                                    v5 = new Object[5];
                                                                    v5[4] = var22_14;
                                                                    v5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)var2_2);
                                                                    v5[2] = this.d + this.f / 2.0 - ClientAccessor23.a(v3).h(v4) / 2.0;
                                                                    v5[1] = this.c + 6.0 * BkgXTElement.a;
                                                                    v5[0] = this.b;
                                                                    ClientAccessor23.a(v2).j(v5);
                                                                    var24_15 = v1;
                                                                    
                                                                    if (this.g) {
                                                                    }
                                                                    ** GOTO lbl48
                                                                
                                                                    var25_16 = "...";
                                                                    
                                                                    break block32;
lbl48:
                                                                    // 1 sources

                                                                    v7 = new Object[1];
                                                                    v7[0] = var14_10;
                                                                    v8 = this.a(v7).a(new Object[0]);
                                                                
                                                                    
                                                                    if (v8 == -1) {
                                                                    }
                                                                    ** GOTO lbl64
                                                                
                                                                    var25_16 = " ";
                                                                    
                                                                    break block32;
lbl64:
                                                                    // 1 sources

                                                                    v11 = new Object[1];
                                                                    v11[0] = var14_10;
                                                                    v12 = this.a(v11).c(new Object[0]);
                                                                
                                                                    
                                                                    
                                                                    if (!v12) break block33;
                                                                
                                                                    v15 = new Object[1];
                                                                    v15[0] = var14_10;
                                                                    v16 = new Object[2];
                                                                    v16[1] = this.a(v15).a(new Object[0]);
                                                                    v16[0] = var10_8;
                                                                    v17 = LongState18.a(v16);
                                                                    break block34;
                                                                
                                                                }
                                                                v19 = new Object[1];
                                                                v19[0] = var14_10;
                                                                v17 = LongState18.b(new Object[]{this.a(v19).a(new Object[0])});
                                                            }
                                                            var25_16 = v17;
                                                        }
                                                        
                                                        v20 = new Object[1];
                                                        v20[0] = var14_10;
                                                        if (this.a(v20).a(new Object[0]) != -1) break block35;
                                                        v21 = new Object[1];
                                                        v21[0] = var20_13;
                                                        v22 = new Object[1];
                                                        v22[0] = var8_7;
                                                        v23 = ClientAccessor23.a(v21).h(v22) - BkgXTElement.a * 2.0;
                                                        break block36;
                                                    
                                                    }
                                                    v25 = new Object[1];
                                                    v25[0] = var20_13;
                                                    v26 = new Object[2];
                                                    v26[1] = var25_16;
                                                    v26[0] = var18_12;
                                                    v23 = ClientAccessor23.a(v25).f(v26);
                                                }
                                                var26_17 = v23;
                                                v27 = new Object[1];
                                                v27[0] = var20_13;
                                                v28 = new Object[1];
                                                v28[0] = var8_7;
                                                var28_18 = ClientAccessor23.a(v27).h(v28);
                                                var30_19 = Math.max(var26_17, var28_18);
                                                
                                                v29 = this.c + this.e;
                                                v30 = var30_19;
                                                v31 = BkgXTElement.a;
                                                if (!(var30_19 > var26_17)) break block37;
                                            
                                                v33 = 2;
                                                break block42;
                                            }
                                            v33 = 4;
                                        }
                                        
                                        v34 = v29 - (v30 + v31 * (double)v33) - BkgXTElement.a * 6.0;
                                        v35 = this.d + this.f * 0.5 - (var28_18 * 0.5 + BkgXTElement.a);
                                        v36 = var30_19;
                                        v37 = BkgXTElement.a;
                                        if (!(var30_19 > var26_17)) break block38;
                                    
                                        v39 = 2;
                                        break block43;
                                    }
                                    v39 = 4;
                                }
                                
                                v40 = new Object[8];
                                v40[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4515589264424305922L, (long)var2_2);
                                v40[6] = var16_11;
                                v40[5] = BkgXTElement.a * 4.0;
                                v40[4] = 15;
                                v40[3] = var28_18 + BkgXTElement.a * 2.0;
                                v40[2] = v36 + v37 * (double)v39;
                                v40[1] = v35;
                                v40[0] = v34;
                                FloatState5.n(v40);
                                v41 = new Object[1];
                                v41[0] = var20_13;
                                v42 = ClientAccessor23.a(v41);
                                v43 = var25_16;
                                v44 = this.c + this.e;
                                v45 = var30_19;
                                v46 = BkgXTElement.a;
                                if (!(var30_19 > var26_17)) break block39;
                            
                                v48 = 2;
                                break block44;
                            }
                            v48 = 4;
                        }
                        
                        v49 = new Object[5];
                        v49[4] = var22_14;
                        v49[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)-4158063606405549438L, (long)var2_2);
                        v49[2] = this.d + this.f * 0.5 - var28_18 * 0.5;
                        v49[1] = v44 - (v45 + v46 * (double)v48) * 0.5 - BkgXTElement.a * 6.0 - var26_17 / 2.0;
                        v49[0] = v43;
                        v42.j(v49);
                        v50 = var6_4;
                        v51 = var7_5;
                        v52 = this.c + this.e;
                        v53 = var30_19;
                        v54 = BkgXTElement.a;
                        if (!(var30_19 > var26_17)) break block40;
                    
                        v56 = 2;
                        break block45;
                    }
                    v56 = 4;
                }
                
                v57 = v52 - (v53 + v54 * (double)v56) - BkgXTElement.a * 6.0;
                v58 = this.d + this.f * 0.5 - (var28_18 * 0.5 + BkgXTElement.a);
                v59 = var30_19;
                v60 = BkgXTElement.a;
                if (!(var30_19 > var26_17)) break block41;
            
                v62 = 2;
                break block46;
            }
            v62 = 4;
        }
        
        v63 = new Object[7];
        v63[6] = var28_18 + BkgXTElement.a * 2.0;
        v63[5] = v59 + v60 * (double)v62;
        v63[4] = var12_9;
        v63[3] = v58;
        v63[2] = v57;
        v63[1] = v51;
        v63[0] = v50;
        if (BkgXTElement.d(v63)) {
            ClickGuiScreen.j.o = IBeamMode.IBeam;
        }
    
        
        if (ZkmStringPool.a("r", (long)-4064593359709850333L, (long)var2_2) == false) {
            ZkmStringPool.a("r", (Object)"bkgXT", (long)-4156157309920583815L, (long)var2_2);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block19: {
            long l;
            int n;
            double d;
            double d2;
            block20: {
                boolean bl2;
                long l2 = (Long)objectArray[0];
                d2 = (Double)objectArray[1];
                d = (Double)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x2FC5E9506FB5L;
                long l5 = l3 ^ 0x1F59E63423B4L;
                l = l3 ^ 0L;
                long l6 = l3 ^ 0x5C162680A4B7L;
                CallSite callSite = ZkmStringPool.a("r", (long)1640167262176425722L, (long)l2);
                
                Object[] objectArray2 = new Object[7];
                objectArray2[6] = this.f;
                objectArray2[5] = this.e;
                objectArray2[4] = l4;
                objectArray2[3] = this.d;
                objectArray2[2] = this.c;
                objectArray2[1] = d;
                objectArray2[0] = d2;
                bl = BkgXTElement.d(objectArray2);
                if (callSite == null) break block19;
            
                {
                    if (!bl) break block20;
                    bl2 = this.g;
                }
                if (bl2) {
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l5;
                    ClientComponent113 clientComponent113 = this.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = n;
                    objectArray4[0] = false;
                    clientComponent113.b(objectArray4);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l6;
                    objectArray5[0] = clientComponent113;
                    this.c(objectArray5);
                    this.g = false;
                    BooleanState6.a = false;
                    return true;
                }
                
                
                if (n != 0) break block20;
            
            
                {
                    if (BooleanState6.a) break block20;
                }
                this.g = true;
                BooleanState6.a = true;
                BkgXTElement.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = d;
            objectArray6[1] = d2;
            objectArray6[0] = l;
            bl = super.a(objectArray6);
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean c(Object[] objectArray) {
        boolean bl;
        block8: {
            long l;
            int n;
            int n2;
            int n3;
            block9: {
                block11: {
                    long l2;
                    long l3;
                    block10: {
                        n3 = (Integer)objectArray[0];
                        n2 = (Integer)objectArray[1];
                        long l4 = (Long)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l5 = l4;
                        l = l5 ^ 0L;
                        l3 = l5 ^ 0x5DC469D12138L;
                        l2 = l5 ^ 0x1E8BA965A63BL;
                        CallSite callSite = ZkmStringPool.a("r", (long)1463469711233987702L, (long)l4);
                        
                        bl = this.g;
                        if (callSite == null) break block8;
                    
                        {
                            if (!bl) break block9;
                            if (n3 != 256) break block10;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l2;
                        objectArray2[0] = ClientComponent113.a(new Object[0]);
                        this.c(objectArray2);
                        break block11;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    ClientComponent113 clientComponent113 = this.a(objectArray3);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = n3;
                    objectArray4[0] = true;
                    clientComponent113.b(objectArray4);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l2;
                    objectArray5[0] = clientComponent113;
                    this.c(objectArray5);
                }
                this.g = false;
                BooleanState6.a = false;
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = l;
            objectArray6[1] = n2;
            objectArray6[0] = n3;
            bl = super.c(objectArray6);
        }
        return bl;
    }

    public boolean e(Object[] objectArray) {
        return this.g;
    }

    public void b(Object[] objectArray) {
        this.g = false;
        BooleanState6.a = false;
    }

    public abstract void c(Object[] var1);

    public abstract ClientComponent113 a(Object[] var1);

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

