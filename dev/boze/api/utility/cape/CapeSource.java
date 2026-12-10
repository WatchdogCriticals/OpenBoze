/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.resources.Identifier
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.api.utility.cape;

import com.mojang.authlib.GameProfile;
import dev.boze.api.utility.cape.CapeLoadResult;
import dev.boze.client.core.ZkmStringPool;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.util.Objects;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

public abstract class CapeSource {
    public final String name;
    private static final long a = 35600718240370L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public CapeSource(String string) {
        block5: {
            long l = a ^ 0x243059291BA7L;
            CallSite callSite = ZkmStringPool.a("r", (long)320907490830724116L, (long)l);
            CallSite callSite2 = callSite;
            
            this.name = string;
            if (callSite2 == null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)420604269313646174L, (long)l) == false ? 1 : 0) != 0, (long)363090503130548104L, (long)l);
            }
        }
    }

    public abstract URL getUrl(GameProfile var1);

    public abstract void callback(GameProfile var1, CapeLoadResult var2, @Nullable Identifier var3);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                CallSite callSite;
                long l;
                block13: {
                    block14: {
                        l = a ^ 0x712E2B298BEAL;
                        callSite = ZkmStringPool.a("r", (long)-7766102725074699175L, (long)l);
                        
                        object3 = this;
                        if (callSite != null) break block13;
                    
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                
                if (object3 == null) return false;
            
                {
                    object2 = this.getClass();
                    if (callSite != null) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        CapeSource capeSource = (CapeSource)object2;
        return Objects.equals(this.name, capeSource.name);
    }

    static {
        long l = a ^ 0x5AD1B6810516L;
        if (ZkmStringPool.a("r", (long)1929063774616171173L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new String[3], (long)1833738341864580820L, (long)l);
        }
    }
}

