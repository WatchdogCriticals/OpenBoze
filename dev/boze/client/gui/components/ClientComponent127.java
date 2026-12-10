/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState12;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent127
implements MinecraftAccessor {
    public static final ClientComponent127 a;
    public Integer b = null;
    public Integer c = null;
    public Integer d = null;
    public String e = null;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState12 var1_1) {
        block13: {
            block12: {
                var2_2 = ClientComponent127.f ^ 11622702496751L;
                var4_3 = ZkmStringPool.a("r", (long)3032601432665563128L, (long)var2_2);
                
                if (!(var1_1.d instanceof DeathScreen)) {
                    return;
                }
            
                
                v1 = ClientComponent127.l;
                if (var4_3 == null) break block12;
            
                {
                    if (v1.player == null) ** GOTO lbl23
                }
                v1 = ClientComponent127.l;
            }
            
            if (v1.level != null) break block13;
lbl23:
            // 2 sources

            return;
        
        }
        this.b = (int)ClientComponent127.l.player.getX();
        this.c = (int)ClientComponent127.l.player.getY();
        this.d = (int)ClientComponent127.l.player.getZ();
        this.e = ClientComponent127.l.level.dimension().identifier().getPath();
    }

    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = f ^ l;
        
        bl = this.b != null;
    
        return bl;
    }

    public void a(Object[] objectArray) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    static {
        f = 48495993132893L;
        a = new ClientComponent127();
    }
}

