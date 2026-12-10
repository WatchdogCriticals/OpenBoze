/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import net.minecraft.world.item.ItemStack;

public class ItemHelper5 {
    public final Module a;
    public final int b;
    public final int c;
    public final int d;
    public final ItemStack e;
    public final ItemStack f;
    public boolean g;
    private static final long h = 23320517882784L;

    public ItemHelper5(Module module, int n, int n2, int n3, long l, ItemStack itemStack, ItemStack itemStack2) {
        l = h ^ l;
        this.a = module;
        this.b = n;
        CallSite callSite = ZkmStringPool.a("r", (long)-8066424473745523889L, (long)l);
        
        this.c = n2;
        this.d = n3;
        this.e = itemStack;
        this.f = itemStack2;
        this.g = false;
        if (ZkmStringPool.a("r", (long)-8034750222806326582L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)new String[4], (long)-7819866359557550419L, (long)l);
        }
    
    }
}

