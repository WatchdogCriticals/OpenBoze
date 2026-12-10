/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.User
 *  net.minecraft.core.UUIDUtil
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MicrosoftAlteningMode;
import dev.boze.client.gui.components.ClientComponent82;
import java.lang.invoke.CallSite;
import java.util.Optional;
import net.minecraft.client.User;
import net.minecraft.core.UUIDUtil;

public class UuidHelper4
extends ClientComponent82 {
    private static final long e = 105305468664711L;

    public UuidHelper4(String string) {
        super(MicrosoftAlteningMode.Cracked, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c.a = this.b;
        return true;
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x2A414E571465L;
        long l5 = l2 ^ 0x71FCF369DB40L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        super.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        this.c.a(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l5;
        objectArray4[0] = new User(this.b, UUIDUtil.createOfflinePlayerUUID((String)this.b), "", Optional.empty(), Optional.empty());
        UuidHelper4.a(objectArray4);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        boolean bl;
        block5: {
            long l = e ^ 0x3E7AFEF72A4DL;
            CallSite callSite = ZkmStringPool.a("r", (long)6302784482601482147L, (long)l);
            
            bl = object instanceof UuidHelper4;
            if (callSite != false) return bl;
        
            if (bl) break block5;
            return false;
        }
        bl = ((UuidHelper4)object).a().equals(this.a());
        return bl;
    }
}

