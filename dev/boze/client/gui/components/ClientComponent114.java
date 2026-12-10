/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.InputConstants$Key
 *  com.mojang.blaze3d.platform.Window
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.world.entity.player.Input
 */
package dev.boze.client.gui.components;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.Gui;
import net.minecraft.world.entity.player.Input;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent114
implements MinecraftAccessor {
    private static final long a = 34075886220672L;

    public static boolean a(Object[] objectArray) {
        InputConstants.Key key = ((KeyBindingAccessor)ClientComponent114.l.options.keyShift).getKey();
        return InputConstants.isKeyDown((Window)l.getWindow(), (int)key.getValue());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block10: {
            var1_1 = (Long)var0[0];
            var3_2 = (Boolean)var0[1];
            var1_1 = ClientComponent114.a ^ var1_1;
            var4_3 = ZkmStringPool.a("r", (long)3797423548015460467L, (long)var1_1);
            
            v0 = ClientComponent114.l.options.keyShift;
            v1 = var3_2;
            if (var4_3 == null) break block10;
        
            {
                if (v1) ** GOTO lbl-1000
                v5 = ClientComponent114.a(new Object[0]);
            }
            if (v5) lbl-1000:
            // 2 sources

            {
                v1 = true;
            } else {
                v1 = false;
            }
        }
        v0.setDown(v1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Gui gui;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = a ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)4366241772347082840L, (long)l);
            
            gui = ClientComponent114.l.gui;
            if (callSite == null) break block7;
        
            {
                if (gui == null) return false;
            }
            gui = ClientComponent114.l.gui;
        }
        
        if (gui.screen() == null) return false;
        return true;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        boolean bl;
        block7: {
            boolean bl2;
            block6: {
                long l = (Long)objectArray[0];
                bl = (Boolean)objectArray[1];
                long l2 = (l = a ^ l) ^ 0x7EEF7F014B51L;
                CallSite callSite = ZkmStringPool.a("r", (long)-9058601626776963447L, (long)l);
                
                bl2 = bl;
                if (callSite == null) break block6;
            
                {
                    if (!bl2) break block7;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                bl2 = ClientComponent114.b(objectArray2);
            }
            if (bl2) {
                return;
            }
        }
        Input input = ClientComponent114.l.player.input.keyPresses;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = bl;
        objectArray3[0] = input;
        ClientComponent114.l.player.input.keyPresses = ClientComponent114.a(objectArray3);
    }

    public static Input a(Object[] objectArray) {
        Input input = (Input)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        return new Input(input.forward(), input.backward(), input.left(), input.right(), bl, input.shift(), input.sprint());
    }

    public static Input b(Object[] objectArray) {
        Input input = (Input)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        return new Input(input.forward(), input.backward(), input.left(), input.right(), input.jump(), bl, input.sprint());
    }
}

