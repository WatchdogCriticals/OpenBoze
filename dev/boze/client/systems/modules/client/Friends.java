/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.FriendsSetting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.legit.Teams;
import dev.boze.client.utils.state.StringState2;
import dev.boze.client.utils.state.StringState20;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Friends
extends Module {
    public static final Friends x;
    private FriendsSetting y;
    private static final long z;
    private static final Map C;

    public Friends() {
        long l;
        long l2 = l = z ^ 0x6F4364A136BL;
        long l3 = l2 ^ 0x7B1DA8298D2L;
        long l4 = l2 ^ 0x7C6793335B34L;
        super("Friends", "Friend system", HudGraphMode.Client, l4);
        this.y = new FriendsSetting("Friends", new ArrayList(), "Friended players");
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-6956320255058203374L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = z ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-6816681042725467710L, (long)l);
        
        bl = Friends.x.y.a(new Object[0]).contains(new StringState20(string));
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
        }
        Friends.x.y.a(new Object[0]).add(new StringState20(string));
        Bootstrap.d.post(StringState2.a(new Object[]{string}));
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        boolean bl;
        StringState20 stringState20 = (StringState20)objectArray[0];
        long l = (Long)objectArray[1];
        l = z ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-287349177055783769L, (long)l);
        
        bl = Friends.x.y.a(new Object[0]).contains(stringState20);
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
        }
        Friends.x.y.a(new Object[0]).add(stringState20);
        Bootstrap.d.post(StringState2.a(new Object[]{stringState20.a()}));
        return true;
    }

    public static void a(Object[] objectArray) {
        String string = (String)objectArray[0];
        String string2 = string;
        Friends.x.y.a(new Object[0]).removeIf(stringState20 -> stringState20.a().equalsIgnoreCase(string2));
    }

    public static boolean c(Object[] objectArray) {
        StringState20 stringState20 = (StringState20)objectArray[0];
        return Friends.x.y.a(new Object[0]).remove(stringState20);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] var0) {
        block29: {
            block27: {
                block28: {
                    block26: {
                        var3_1 = (Entity)var0[0];
                        var1_2 = (Long)var0[1];
                        v0 = (var1_2 = Friends.z ^ var1_2) ^ 123749125935932L;
                        var4_3 = (int)(v0 >>> 32);
                        var5_4 = (int)(v0 << 32 >>> 56);
                        var6_5 = (int)(v0 << 40 >>> 40);
                        var7_6 = ZkmStringPool.a("r", (long)-6451576573360501037L, (long)var1_2);
                        v1 /* !! */  = var3_1 instanceof Player;
                        if (var7_6 != false) break block26;
                        {
                            catch (IllegalAccessError v2) {
                                throw ZkmStringPool.a("r", (Object)v2, (long)-6382961118834278581L, (long)var1_2);
                            }
                            ** try [egrp 1[TRYBLOCK] [3 : 80->98)] { 
lbl18:
                            // 1 sources

                            if (!v1 /* !! */ ) {
                                return false;
                            }
                        }
lbl21:
                        // 1 sources

                        catch (IllegalAccessError v3) {
                            throw ZkmStringPool.a("r", (Object)v3, (long)-6382961118834278581L, (long)var1_2);
                        }
                        v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Teams.x, (Object)new Object[0], (long)-6345585521373704590L, (long)var1_2);
                    }
                    if (var7_6 != false) break block27;
                    {
                        catch (IllegalAccessError v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-6382961118834278581L, (long)var1_2);
                        }
                        ** try [egrp 3[TRYBLOCK] [7 : 129->145)] { 
lbl31:
                        // 1 sources

                        if (!v1 /* !! */ ) break block28;
                    }
lbl-1000:
                    // 1 sources

                    {
                        catch (IllegalAccessError v5) {
                            throw ZkmStringPool.a("r", (Object)v5, (long)-6382961118834278581L, (long)var1_2);
                        }
                        ** try [egrp 4[TRYBLOCK] [10 : 145->222)] { 
lbl36:
                        // 1 sources

                        v6 = new Object[4];
                        v6[3] = var6_5;
                        v6[2] = (int)((byte)var5_4);
                        v6[1] = var4_3;
                        v6[0] = (Player)var3_1;
                        v1 /* !! */  = ZkmStringPool.a("r", (Object)v6, (long)-6401090382490747021L, (long)var1_2);
                        v7 = var7_6;
                        if (var1_2 > 0L) {
                            if (v7 != false) break block27;
                        }
                        ** GOTO lbl60
                    }
lbl-1000:
                    // 1 sources

                    {
                        catch (IllegalAccessError v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)-6382961118834278581L, (long)var1_2);
                        }
                        ** try [egrp 5[TRYBLOCK] [13 : 222->240)] { 
lbl50:
                        // 1 sources

                        if (v1 /* !! */ ) {
                            return true;
                        }
                    }
lbl53:
                    // 1 sources

                    catch (IllegalAccessError v9) {
                        throw ZkmStringPool.a("r", (Object)v9, (long)-6382961118834278581L, (long)var1_2);
                    }
                }
                v1 /* !! */  = ZkmStringPool.a("\u00fd", (Object)Friends.x, (Object)new Object[0], (long)-6345585521373704590L, (long)var1_2);
            }
            try {
                v7 = var7_6;
lbl60:
                // 2 sources

                if (v7 != false) return v1 /* !! */ ;
                if (v1 /* !! */ ) break block29;
                return false;
            }
            catch (IllegalAccessError v10) {
                throw ZkmStringPool.a("r", (Object)v10, (long)-6382961118834278581L, (long)var1_2);
            }
        }
        var8_7 = null;
        try {
            var8_7 = ZkmStringPool.a("\u00fd", (Object)var3_1.getName(), (long)-6497907238262365979L, (long)var1_2);
        }
        catch (IllegalAccessError var9_8) {
            return false;
        }
        var9_9 = Friends.x.y.a(new Object[0]).iterator();
        do {
            if (var9_9.hasNext() == false) return false;
            var10_10 = (StringState20)var9_9.next();
            try {
                v11 = var10_10.a().equalsIgnoreCase((String)var8_7);
                v12 = var7_6;
                if (var1_2 >= 0L) {
                    if (v12 != false) return v11;
                }
                ** GOTO lbl89
            }
            catch (IllegalAccessError v13) {
                try {
                    throw ZkmStringPool.a("r", (Object)v13, (long)-6382961118834278581L, (long)var1_2);
                }
                catch (IllegalAccessError v14) {
                    throw ZkmStringPool.a("r", (Object)v14, (long)-6382961118834278581L, (long)var1_2);
                }
            }
            {
                v12 = var7_6;
lbl89:
                // 2 sources

                if (v12 != false) return v15;
            }
            if (!v11) continue;
            return true;
        } while (var7_6 == false);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] var0) {
        block15: {
            block16: {
                var3_1 = (String)var0[0];
                var1_2 = (Long)var0[1];
                var1_2 = Friends.z ^ var1_2;
                var4_3 = ZkmStringPool.a("r", (long)-8224816254489988735L, (long)var1_2);
                
                if (var3_1 == null) return false;
            
                {
                    v3 = Friends.x;
                    if (var4_3 == false) break block15;
                    if (ZkmStringPool.a("\u00fd", (Object)v3, (Object)new Object[0], (long)-8090787467969714646L, (long)var1_2) != false) break block16;
                    return false;
                }
            }
            v3 = Friends.x;
        }
        var5_4 = v3.y.a(new Object[0]).iterator();
        do {
            if (var5_4.hasNext() == false) return false;
            var6_5 = (StringState20)var5_4.next();
            
            v4 = var6_5.a().equalsIgnoreCase(var3_1);
            v5 = var4_3;
            if (var1_2 >= 0L) {
                if (v5 == false) return v4;
            }
            ** GOTO lbl41
        
            {
                v5 = var4_3;
lbl41:
                // 2 sources

                if (v5 == false) return v8;
            }
            if (!v4) continue;
            return true;
        } while (var4_3 != false);
        return false;
    }

    public static ArrayList a(Object[] objectArray) {
        return Friends.x.y.a(new Object[0]);
    }

    static {
        z = 14658585135507L;
        C = new HashMap(13);
        x = new Friends();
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

