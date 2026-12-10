/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class ClientComponent75
implements MinecraftAccessor {
    public static boolean a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block17: {
            block18: {
                var6_1 = (Long)var0[0];
                var2_2 = (GuiGraphicsExtractor)var0[1];
                var8_3 = (ItemStack)var0[2];
                var1_4 = (Integer)var0[3];
                var9_5 = (Integer)var0[4];
                var5_6 = ((Float)var0[5]).floatValue();
                var3_7 = (Boolean)var0[6];
                var4_8 = (Boolean)var0[7];
                var6_1 = ClientComponent75.b ^ var6_1;
                var11_9 = var2_2.pose();
                var11_9.pushMatrix();
                var11_9.scale(var5_6, var5_6);
                v0 = ZkmStringPool.a("r", (long)-3256873081310859780L, (long)var6_1);
                var12_10 = (int)((float)var1_4 / var5_6);
                var13_11 = (int)((float)var9_5 / var5_6);
                var2_2.item(var8_3, var12_10, var13_11);
                var10_12 = v0;
                
                if (var10_12 != null) break block17;
            
                {
                    if (!var3_7) break block18;
                    ** if (var4_8) goto lbl38
                }
lbl-1000:
                // 1 sources

                {
                    ClientComponent75.a = true;
                }
lbl38:
                // 2 sources

                
                var2_2.itemDecorations(ClientComponent75.l.font, var8_3, var12_10, var13_11, null);
                v5 = var4_8;
            
                
                if (!v5) {
                    ClientComponent75.a = false;
                }
            
            }
            var11_9.popMatrix();
        }
    }

    public static void b(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        long l = (Long)objectArray[4];
        float f = ((Float)objectArray[5]).floatValue();
        boolean bl = (Boolean)objectArray[6];
        long l2 = (l = b ^ l) ^ 0x56CF42ACB3B1L;
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = true;
        objectArray2[6] = bl;
        objectArray2[5] = Float.valueOf(f);
        objectArray2[4] = n2;
        objectArray2[3] = n;
        objectArray2[2] = itemStack;
        objectArray2[1] = guiGraphicsExtractor;
        objectArray2[0] = l2;
        ClientComponent75.a(objectArray2);
    }

    static {
        b = 7998017785272L;
        a = false;
    }
}

