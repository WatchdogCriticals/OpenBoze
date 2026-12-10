/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.ChestBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.ChestBlockEntity
 *  net.minecraft.world.level.block.state.properties.ChestType
 *  net.minecraft.world.level.block.state.properties.Property
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent153;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.hud.Custom;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.Property;

public class ChestCount
extends Custom {
    public static final ChestCount Q;
    private final ToggleOption R;
    private int S;
    private static final long T;
    private static final Map ab;

    public ChestCount() {
        long l = T ^ 0x127D509C2818L;
        long l2 = l ^ 0x787FEF933CC0L;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        super(l3, "ChestCount", "Shows chest count in visual range", (char)n);
        this.R = new ToggleOption("DubsOnly", false, "Only count double chests");
    }

    @Override
    public String d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.S);
    }

    @Override
    public String e(Object[] objectArray) {
        String string;
        block4: {
            block2: {
                int n;
                block3: {
                    long l = (Long)objectArray[0];
                    
                    n = this.S;
                    if (l <= 0L) break block2;
                    if (n != 1) break block3;
                    string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kv.e>";
                    break block4;
                
                }
                n = 21225;
            }
            string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/kv.e>";
        }
        return string;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 var1_1) {
        var2_2 = ChestCount.T ^ 9895576696887L;
        var4_3 = ZkmStringPool.a("r", (long)4729381858848332711L, (long)var2_2);
        
        
        if (var1_1.a(new Object[0]) == NCPGrimMode4.Grim) {
            return;
        }
    
    
        this.S = 0;
        var5_4 = ClientComponent153.a(new Object[0]).iterator();
        while (var5_4.hasNext() != false) {
            block32: {
                block31: {
                    var6_5 = (BlockEntity)var5_4.next();
                    
                    v2 = var6_5 instanceof ChestBlockEntity;
                
                    {
                        if (!v2) continue;
                        v6 = this.R.a();
                    }
                    if (!v6) ** GOTO lbl58
                    var7_6 = ChestCount.l.level.getBlockState(var6_5.getBlockPos());
                    
                    v7 = var7_6;
                
                    {
                        if (v7.getBlock() == Blocks.CHEST) break block31;
                        if (var7_6.getBlock() != Blocks.TRAPPED_CHEST) break block32;
                    }
                }
                
                if (var7_6.getValue((Property)ChestBlock.TYPE) == ChestType.LEFT) {
                    ++this.S;
                }
            
            }
            
            continue;
lbl58:
            // 1 sources

            v13 = this;
        
            ++v13.S;
        }
    }

    static {
        T = 118009603046417L;
        ab = new HashMap(13);
        Q = new ChestCount();
    }

    private static String d(byte[] byArray) {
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

