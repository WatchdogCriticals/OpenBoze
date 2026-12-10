/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent75;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor18;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class Inventory
extends Scale
implements ClientAccessor18 {
    public static final Inventory K;
    private final ToggleOption L;
    private static final long M;
    private static final Map P;

    public Inventory() {
        long l;
        long l2 = l = M ^ 0x7DD4DC328479L;
        long l3 = l2 ^ 0x734A9A5253F8L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x1382491BB65BL;
        super((short)n, n2, n3, "Inventory", "Shows your inventory", 164.0, 56.0);
        this.L = new ToggleOption("Overlay", true, "Draw item count/durability");
        Object[] objectArray = new Object[2];
        objectArray[1] = l4;
        objectArray[0] = 1.333;
        this.x.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] var1_1) {
        block30: {
            block28: {
                block29: {
                    var2_2 = (Long)var1_1[0];
                    var4_3 = (GuiGraphicsExtractor)var1_1[1];
                    v0 = var2_2;
                    var5_4 = v0 ^ 26411641879116L;
                    var7_5 = v0 ^ 91697474739804L;
                    var9_6 = v0 ^ 53876145232865L;
                    var11_7 = v0 ^ 22747422839635L;
                    var13_8 = v0 ^ 17150374821820L;
                    v1 = new Object[1];
                    v1[0] = 164.0 * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9199048996356070158L, (long)var2_2);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v1, (long)-9086459215521021660L, (long)var2_2);
                    v2 = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)var2_2);
                    v3 = new Object[1];
                    v3[0] = 56.0 * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9199048996356070158L, (long)var2_2);
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)v3, (long)-8998889138698315926L, (long)var2_2);
                    var15_9 = v2;
                    
                    v4 = HUD.x.ac.a();
                    if (var15_9 == null) break block28;
                
                    {
                        if (!v4) break block29;
                        v11 = this.y.a();
                    }
                    if (!v11) break block29;
                    v4 = HUD.x.aa.a();
                    v12 = var15_9;
                    if (var2_2 < 0L) ** GOTO lbl79
                    if (v12 == null) break block28;
                    if (v4) {
                        v13 = new Object[1];
                        v13[0] = var11_7;
                        v14 = new Object[1];
                        v14[0] = var9_6;
                        v15 = new Object[1];
                        v15[0] = var5_4;
                        v16 = new Object[7];
                        v16[6] = var13_8;
                        v16[5] = Float.valueOf(1.0f);
                        v16[4] = ISO88591CryptoHelper3.a.b.a(v15);
                        v16[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
                        v16[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
                        v16[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)-9061550572622596681L, (long)var2_2);
                        v16[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)-9129062782000685416L, (long)var2_2);
                        ClientComponent73.a.r(v16);
                    }
                }
                v4 = this.y.a();
            }
            
            if (var2_2 < 0L) break block30;
            v12 = var15_9;
lbl79:
            // 2 sources

            if (v12 == null) break block30;
        
            {
                if (v4 == false) return;
            }
            v4 = HUD.x.aa.a();
        }
        
        if (v4 == false) return;
        v19 = new Object[1];
        v19[0] = var11_7;
        v20 = new Object[1];
        v20[0] = var9_6;
        v21 = new Object[6];
        v21[5] = HUD.x.ab.a(new Object[0]);
        v21[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)var2_2);
        v21[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)var2_2);
        v21[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v20, (long)-9061550572622596681L, (long)var2_2);
        v21[1] = var7_5;
        v21[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)v19, (long)-9129062782000685416L, (long)var2_2);
        FloatState5.g(v21);
        return;
    
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        long l2 = l;
        long l3 = l2 ^ 0x47AF68606D8AL;
        long l4 = l2 ^ 0x1BF658014ACL;
        long l5 = l2 ^ 0x621F20112538L;
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)8469037135489789837L, (long)l);
        while (n < 3) {
            block8: {
                for (int i = 0; i < 9; ++i) {
                    ItemStack itemStack = Inventory.l.player.getInventory().getItem(9 + n * 9 + i);
                    
                    if (callSite == null) break block8;
                
                    if (itemStack == null) {
                        continue;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    int n2 = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)8585122493168347379L, (long)l) + (double)(3 + i * 18) * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l3;
                    int n3 = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)8382766177692697564L, (long)l) + (double)(3 + n * 18) * ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    Object[] objectArray4 = new Object[7];
                    objectArray4[6] = (boolean)this.L.a();
                    objectArray4[5] = Float.valueOf((float)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)8520000164593111705L, (long)l));
                    objectArray4[4] = l4;
                    objectArray4[3] = n3;
                    objectArray4[2] = n2;
                    objectArray4[1] = itemStack;
                    objectArray4[0] = guiGraphicsExtractor;
                    ClientComponent75.b(objectArray4);
                }
                ++n;
            }
            if (callSite != null) continue;
        }
    }

    private double p(Object[] objectArray) {
        return this.x.a(new Object[0]) * HUD.x.A.a(new Object[0]);
    }

    static {
        M = 74037323618620L;
        P = new HashMap(13);
        K = new Inventory();
    }

    private static String c(byte[] byArray) {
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

