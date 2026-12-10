/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerInput
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent121;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class EntityHelper14 {
    public ContainerInput a = null;
    public boolean b = false;
    private int c = -1;
    private int d = -1;
    public int e = 0;
    private boolean f = false;
    private static final long g = 92255146287919L;
    private static final Map j = new HashMap(13);

    public EntityHelper14 a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        this.c = n;
        return this;
    }

    public EntityHelper14 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x2D3F39433A08L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = n;
        return this.a(new Object[]{ClientComponent121.a(objectArray2)});
    }

    public EntityHelper14 c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x38EA600E262CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 9 + n;
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    public EntityHelper14 d(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x76B1E5698812L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 36 + (3 - n);
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    public void a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x200E15C2F908L;
        this.d = n;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.g(objectArray2);
    }

    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = l = g ^ l;
        long l3 = l2 ^ 0x7DC76FB5952CL;
        long l4 = l2 ^ 0x76EBF79FDC5CL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = n;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = ClientComponent121.a(objectArray2);
        this.a(objectArray3);
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x1DF2DCC0B92EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = n;
        this.a(objectArray2);
    }

    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x6243ED964F56L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 0 + n;
        objectArray2[0] = l2;
        this.b(objectArray2);
    }

    public void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x78A2868778EDL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 36 + (3 - n);
        objectArray2[0] = l2;
        this.b(objectArray2);
    }

    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = (l = g ^ l) ^ 0x554AA7EB8D42L;
        this.c = this.d = n;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        this.g(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        boolean bl;
        int n;
        int n2;
        boolean bl2;
        long l;
        long l2;
        block53: {
            ContainerInput containerInput;
            l2 = (Long)objectArray[0];
            l = (l2 = g ^ l2) ^ 0x554AA7EB8D42L;
            bl2 = MinecraftAccessor.l.player.containerMenu.getCarried().isEmpty();
            CallSite callSite = ZkmStringPool.a("r", (long)7223361869046246878L, (long)l2);
            
            containerInput = this.a;
        
            {
                if (containerInput == null) break block53;
                if (this.c == -1 || this.d == -1) break block53;
            }
            if (ClientComponent120.a.a == ContainerInput.SWAP) {
                MinecraftAccessor.l.gameMode.handleContainerInput(MinecraftAccessor.l.player.containerMenu.containerId, this.c, this.d, ContainerInput.SWAP, (Player)MinecraftAccessor.l.player);
            } else {
                this.h(new Object[]{this.c});
                
                
                if (!this.b) break block53;
            
                this.h(new Object[]{this.d});
            
            }
        }
        ContainerInput containerInput = this.a;
        boolean bl3 = this.b;
        int n3 = this.c;
        int n4 = this.d;
        
        this.a = null;
        this.b = false;
        this.c = -1;
        this.d = -1;
        this.e = 0;
        if (this.f) return;
    
        
        if (!bl2) return;
    
        {
            if (containerInput != ContainerInput.PICKUP) return;
            if (!bl3) return;
        }
        
        n2 = -1;
    
        {
            if (n3 == n2) return;
            n = n4;
        }
        
        if (n == -1) return;
        bl = MinecraftAccessor.l.player.containerMenu.getCarried().isEmpty();
    
        
        if (bl) return;
        this.f = true;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n3;
        objectArray2[0] = l;
        ClientComponent120.c(new Object[0]).f(objectArray2);
        this.f = false;
        return;
    
    }

    private void h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        MinecraftAccessor.l.gameMode.handleContainerInput(MinecraftAccessor.l.player.containerMenu.containerId, n, this.e, this.a, (Player)MinecraftAccessor.l.player);
    }
}

