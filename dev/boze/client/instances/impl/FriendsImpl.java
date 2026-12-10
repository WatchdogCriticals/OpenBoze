/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IFriends;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.utils.state.StringState20;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FriendsImpl
implements IFriends {
    private static final long a = 128989692795718L;

    @Override
    public boolean isFriend(String string) {
        long l = a ^ 0x7EEAF22B219DL;
        long l2 = l ^ 0x5C61A12FBA60L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = string;
        return (boolean)ZkmStringPool.a("r", (Object)objectArray, (long)-5101694130691882565L, (long)l);
    }

    @Override
    public boolean addFriend(String string) {
        long l = a ^ 0x6A6756E19C0BL;
        long l2 = l ^ 0x292C779E28BFL;
        Object[] objectArray = new Object[2];
        objectArray[1] = string;
        objectArray[0] = l2;
        return (boolean)ZkmStringPool.a("r", (Object)objectArray, (long)103206364154846562L, (long)l);
    }

    @Override
    public void delFriend(String string) {
        long l = a ^ 0x4D01CE4D876BL;
        ZkmStringPool.a("r", (Object)new Object[]{string}, (long)1788275737270134302L, (long)l);
    }

    @Override
    public List getFriends() {
        ArrayList<String> arrayList;
        block4: {
            long l = a ^ 0x4646098DF70BL;
            ArrayList<String> arrayList2 = new ArrayList<String>();
            Iterator iterator = ((ArrayList)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)7513536317602036137L, (long)l))).iterator();
            CallSite callSite = ZkmStringPool.a("r", (long)7557716138128838004L, (long)l);
            while (iterator.hasNext()) {
                StringState20 stringState20 = (StringState20)iterator.next();
                
                arrayList = arrayList2;
                if (callSite != null) {
                    arrayList.add(stringState20.a());
                    continue;
                }
                break block4;
            
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }
}

