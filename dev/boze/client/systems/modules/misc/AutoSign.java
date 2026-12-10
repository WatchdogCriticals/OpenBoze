/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSignUpdatePacket
 *  net.minecraft.world.level.block.entity.SignBlockEntity
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.mixin.AbstractSignEditScreenAccessor;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.world.level.block.entity.SignBlockEntity;

public class AutoSign
extends Module {
    public static final AutoSign x;
    private String[] y;
    private static final long z;
    private static final Map C;

    public AutoSign() {
        long l = z ^ 0x2D6F1E9BD653L;
        long l2 = l ^ 0x646530E13E04L;
        super("AutoSign", "Captures the first sign you write after enabling, then auto-pastes\nthat text on every subsequent sign and closes the GUI immediately\n", HudGraphMode.Misc, l2);
        this.y = null;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.y = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 moduleState11) {
        int n;
        Object object;
        String[] stringArray;
        String string;
        int n2;
        Object object2;
        String[] stringArray2;
        String string2;
        int n3;
        Object object3;
        String[] stringArray3;
        String string3;
        int n4;
        Object object4;
        String[] stringArray4;
        Object object5;
        long l;
        block50: {
            int n5;
            Packet packet;
            l = z ^ 0xDAFC68ED472L;
            object5 = moduleState11.c;
            CallSite callSite = ZkmStringPool.a("r", (long)-371318292750681865L, (long)l);
            
            packet = object5;
        
            {
                if (!(packet instanceof ServerboundSignUpdatePacket)) return;
            }
            ServerboundSignUpdatePacket serverboundSignUpdatePacket = (ServerboundSignUpdatePacket)object5;
            
        
            
            if (this.y != null) {
                return;
            }
        
            object5 = ZkmStringPool.a("\u00fd", (Object)serverboundSignUpdatePacket, (long)-400131912154468667L, (long)l);
            
            if (object5 == null) return;
        
            
            n5 = ((Packet)object5).length;
        
            {
                if (n5 >= 4) break block50;
                return;
            }
        }
        boolean bl = false;
        for (Packet packet : object5) {
            
            
            if (packet == null) continue;
        
        
            {
                if (packet.isEmpty()) continue;
            }
            bl = true;
            
            break;
        
        }
        
        if (!bl) {
            return;
        }
    
        
        AutoSign autoSign = this;
        String[] stringArray5 = new String[4];
        String[] stringArray6 = stringArray5;
        stringArray4 = stringArray5;
        int n6 = 0;
        object4 = object5;
        n4 = 0;
    
        {
            string3 = object4[n4] == null ? "" : object5[0];
        }
        
        stringArray6[n6] = string3;
        String[] stringArray7 = stringArray4;
        stringArray3 = stringArray4;
        int n7 = 1;
        object3 = object5;
        n3 = 1;
    
        {
            string2 = object3[n3] == null ? "" : object5[1];
        }
        
        stringArray7[n7] = string2;
        String[] stringArray8 = stringArray3;
        stringArray2 = stringArray3;
        int n8 = 2;
        object2 = object5;
        n2 = 2;
    
        {
            string = object2[n2] == null ? "" : object5[2];
        }
        
        stringArray8[n8] = string;
        String[] stringArray9 = stringArray2;
        stringArray = stringArray2;
        int n9 = 3;
        object = object5;
        n = 3;
    
        {
            stringArray9[n9] = object[n] == null ? "" : object5[3];
        }
        autoSign.y = stringArray;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState12 moduleState12) {
        AbstractSignEditScreen abstractSignEditScreen;
        Object object;
        long l;
        block18: {
            Screen screen;
            l = z ^ 0x1645661791F7L;
            long l2 = l ^ 0x74C51A587474L;
            CallSite callSite = ZkmStringPool.a("r", (long)-4657333273282413198L, (long)l);
            
            if (this.y == null) {
                return;
            }
        
            object = moduleState12.d;
            
            screen = object;
        
            {
                if (!(screen instanceof AbstractSignEditScreen)) return;
            }
            abstractSignEditScreen = (AbstractSignEditScreen)object;
            
        
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            if (!ClientComponent80.a(objectArray)) return;
        
            {
                if (AutoSign.l.getConnection() != null) break block18;
                return;
            }
        }
        object = (AbstractSignEditScreenAccessor)abstractSignEditScreen;
        SignBlockEntity signBlockEntity = object.getBlockEntity();
        
        if (signBlockEntity == null) {
            return;
        }
    
        BlockPos blockPos = signBlockEntity.getBlockPos();
        boolean bl = object.isFront();
        AutoSign.l.getConnection().send((Packet)new ServerboundSignUpdatePacket(blockPos, bl, this.y[0], this.y[1], this.y[2], this.y[3]));
        moduleState12.a(new Object[0]);
    }

    static {
        z = 69052282251675L;
        C = new HashMap(13);
        x = new AutoSign();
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

