/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.util.UndashedUuid
 *  net.minecraft.client.User
 */
package dev.boze.client.utils;

import com.mojang.util.UndashedUuid;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.MicrosoftAlteningMode;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent82;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.client.Accounts;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.XstsTokenNetworkHelper;
import dev.boze.client.utils.state.StringState12;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.User;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AccountsUuidHelper
extends ClientComponent82 {
    private volatile boolean e;
    private static final long f = 10097669465158L;
    private static final Map n = new HashMap(13);

    public AccountsUuidHelper(String string) {
        super(MicrosoftAlteningMode.Microsoft, string);
    }

    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x55345CD40946L;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = false;
            bl = this.a(objectArray2) != null;
        }
        catch (IllegalStateException illegalStateException) {
            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-1208404334930254642L, (long)l);
        }
        return bl;
    }

    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x5EE129FB5E3DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = true;
        return this.c(objectArray2);
    }

    /*
     * Loose catch block
     */
    private boolean c(Object[] objectArray) {
        String string;
        long l;
        block6: {
            long l22;
            block7: {
                boolean bl = (Boolean)objectArray[0];
                long l3 = (Long)objectArray[1];
                long l4 = l3 = f ^ l3;
                long l5 = l4 ^ 0x57CE25FB3A7BL;
                l22 = l4 ^ 0x7D8F6BAC2E1EL;
                l = l4 ^ 0x2632D692E13BL;
                long l6 = l4 ^ 0x62E232D8F8DFL;
                CallSite callSite = ZkmStringPool.a("r", (long)2061667592421407816L, (long)l3);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                super.b(objectArray2);
                CallSite callSite2 = callSite;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l6;
                objectArray3[0] = bl;
                string = this.a(objectArray3);
                if (callSite2 != false) break block6;
                {
                    catch (IllegalStateException illegalStateException) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)2207842981790897495L, (long)l3);
                    }
                }
                try {
                    if (string != null) break block7;
                    return false;
                }
                catch (IllegalStateException illegalStateException) {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)2207842981790897495L, (long)l3);
                }
            }
            try {
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l22;
                this.c.a(objectArray4);
            }
            catch (IllegalStateException illegalStateException) {
                // empty catch block
            }
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = new User(this.c.a, UndashedUuid.fromStringLenient((String)this.c.b), string, Optional.empty(), Optional.empty());
        AccountsUuidHelper.a(objectArray5);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Object[] objectArray) {
        StringState12 stringState12;
        StringState12 stringState122;
        long l;
        block13: {
            boolean bl = (Boolean)objectArray[0];
            long l2 = (Long)objectArray[1];
            long l3 = l2 = f ^ l2;
            long l4 = l3 ^ 0x5B43457F9515L;
            long l5 = l3 ^ 0x1A10EA3E6C9CL;
            long l6 = l3 ^ 0x51C34CB34913L;
            l = l3 ^ 0x655100D8D166L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = this.b;
            objectArray2[0] = l5;
            stringState122 = XstsTokenNetworkHelper.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)-9221709516386672431L, (long)l2);
            try {
                stringState12 = stringState122;
                if (callSite != false) return stringState12.a;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-9062721621040248370L, (long)l2);
                }
                catch (IllegalStateException illegalStateException2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-9062721621040248370L, (long)l2);
                    }
                    catch (IllegalStateException illegalStateException3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalStateException3, (long)-9062721621040248370L, (long)l2);
                        }
                        catch (IllegalStateException illegalStateException4) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException4, (long)-9062721621040248370L, (long)l2);
                        }
                    }
                }
            }
            {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                if (stringState12.a(objectArray3)) break block13;
                Bootstrap.a.error("Microsoft login failed for {}: {}", (Object)this.a(), (Object)stringState122.e);
                if (!bl) return null;
            }
            try {
                if (!stringState122.f) return null;
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l6;
                this.c(objectArray4);
                return null;
            }
            catch (IllegalStateException illegalStateException) {
                throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-9062721621040248370L, (long)l2);
            }
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = stringState122;
        objectArray5[0] = l;
        this.e(objectArray5);
        stringState12 = stringState122;
        return stringState12.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private synchronized void c(Object[] objectArray) {
        AccountsUuidHelper accountsUuidHelper;
        long l;
        block5: {
            long l2;
            block6: {
                long l3 = (Long)objectArray[0];
                long l4 = l3 = f ^ l3;
                l2 = l4 ^ 0x2AEE8609E155L;
                l = l4 ^ 0x171C851B4049L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6004947394004357091L, (long)l3);
                try {
                    accountsUuidHelper = this;
                    if (callSite == false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-5805168094815460197L, (long)l3);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-5805168094815460197L, (long)l3);
                    }
                }
                if (!accountsUuidHelper.e) break block6;
                return;
            }
            this.e = true;
            Bootstrap.a.warn("Microsoft credentials for {} were rejected; opening interactive login", (Object)this.a());
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = this.a();
            objectArray2[1] = "Microsoft login expired for %s. Opening Microsoft login.";
            objectArray2[0] = l2;
            ChatImpl.g(objectArray2);
            accountsUuidHelper = this;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = string -> {
            block5: {
                block6: {
                    long l = f ^ 0x7D92F1C5D30DL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-5623051900561534686L, (long)l);
                    try {
                        if (callSite != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-5491648638830774211L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException2) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-5491648638830774211L, (long)l);
                        }
                    }
                    {
                        if (string != null) break block6;
                    }
                    this.e = false;
                    Bootstrap.a.error("Microsoft login did not return credentials after failure for {}", (Object)this.a());
                    return;
                }
                String string2 = string;
                AccountsUuidHelper accountsUuidHelper = this;
                BozeTaskHelper.b(new Object[]{() -> {
                    long l = f ^ 0x3C383D2474C0L;
                    long l2 = l ^ 0x3568443EBA84L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2;
                    objectArray[0] = string2;
                    this.d(objectArray);
                }});
            }
        };
        objectArray3[0] = l;
        XstsTokenNetworkHelper.b(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        boolean bl;
        AccountsUuidHelper accountsUuidHelper;
        long l;
        block5: {
            AccountsUuidHelper accountsUuidHelper2;
            long l2;
            long l3;
            long l4;
            block6: {
                String string = (String)objectArray[0];
                l4 = (Long)objectArray[1];
                long l5 = l4 = f ^ l4;
                long l6 = l5 ^ 0x1F14B298B023L;
                l3 = l5 ^ 0x3571C92668A1L;
                long l7 = l5 ^ 0x7C12C70DD983L;
                l = l5 ^ 0x32F122EB2A86L;
                l2 = l5 ^ 0x3B8D605083C8L;
                accountsUuidHelper = new AccountsUuidHelper(string);
                CallSite callSite = ZkmStringPool.a("r", (long)-3964973090753042387L, (long)l4);
                try {
                    accountsUuidHelper2 = accountsUuidHelper;
                    bl = false;
                    if (callSite != false) break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)-3835163330601516750L, (long)l4);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)-3835163330601516750L, (long)l4);
                    }
                }
                {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l6;
                    objectArray2[0] = bl;
                    if (accountsUuidHelper2.c(objectArray2)) break block6;
                }
                this.e = false;
                Bootstrap.a.error("Microsoft login failed after interactive authentication triggered by {}", (Object)this.a());
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = new Object[0];
                objectArray3[1] = l7;
                objectArray3[0] = "Microsoft login failed. Check the log for details.";
                ChatImpl.h(objectArray3);
                return;
            }
            ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3782842590956939641L, (long)l4))).b(new Object[]{accountsUuidHelper});
            Accounts.x.y.d(new Object[]{accountsUuidHelper.a()});
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l2;
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-3782842590956939641L, (long)l4))).a(objectArray4);
            objectArray5[2] = "accounts";
            objectArray5[1] = Bootstrap.c;
            objectArray5[0] = l3;
            GETFileHelper.e(objectArray5);
            accountsUuidHelper2 = this;
            bl = false;
        }
        accountsUuidHelper2.e = bl;
        Bootstrap.a.info("Microsoft login succeeded for {}", (Object)accountsUuidHelper.a());
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = new Object[0];
        objectArray6[2] = accountsUuidHelper.a();
        objectArray6[1] = "Logged into Microsoft account %s.";
        objectArray6[0] = l;
        ChatImpl.d(objectArray6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        block8: {
            StringState12 stringState12;
            block9: {
                long l = (Long)objectArray[0];
                stringState12 = (StringState12)objectArray[1];
                l = f ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)3829612690711926257L, (long)l);
                try {
                    if (callSite != false) break block8;
                }
                catch (IllegalStateException illegalStateException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalStateException, (long)3970717802536140014L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)3970717802536140014L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException3) {
                            throw ZkmStringPool.a("r", (Object)illegalStateException3, (long)3970717802536140014L, (long)l);
                        }
                    }
                }
                {
                    if (stringState12.b == null || stringState12.b.isBlank()) break block9;
                }
                this.b = stringState12.b;
            }
            this.c.a = stringState12.d;
            this.c.b = stringState12.c;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        boolean bl;
        block5: {
            long l = f ^ 0x43BAAF950C38L;
            CallSite callSite = ZkmStringPool.a("r", (long)8014510637269562254L, (long)l);
            try {
                bl = object instanceof AccountsUuidHelper;
                if (callSite == false) return bl;
            }
            catch (IllegalStateException illegalStateException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalStateException, (long)7853293141454694152L, (long)l);
                }
                catch (IllegalStateException illegalStateException2) {
                    throw ZkmStringPool.a("r", (Object)illegalStateException2, (long)7853293141454694152L, (long)l);
                }
            }
            if (bl) break block5;
            return false;
        }
        bl = ((AccountsUuidHelper)object).b.equals(this.b);
        return bl;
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

