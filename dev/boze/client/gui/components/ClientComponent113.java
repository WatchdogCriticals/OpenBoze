/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonObject;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent112;
import dev.boze.client.utils.access.ClientAccessor4;
import dev.boze.client.utils.access.ClientAccessor6;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.LongState18;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent113
implements ClientAccessor6,
ClientAccessor7,
ClientAccessor4,
MinecraftAccessor {
    private boolean a;
    private int b;
    private static String c;
    private static final long d;
    private static final Map g;

    public ClientComponent113(boolean bl, int n) {
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = bl;
        this.b(objectArray);
    }

    public static ClientComponent113 a(Object[] objectArray) {
        return new ClientComponent113(true, -1);
    }

    public static ClientComponent113 b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return new ClientComponent113(true, n);
    }

    public int a(Object[] objectArray) {
        return this.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7611754342788242786L, (long)l);
        
        n = this.b;
        if (callSite == null) return n != 0;
    
        if (n == -1) return 0 != 0;
        return 1 != 0;
    }

    public void a(Object[] objectArray) {
        boolean bl;
        Bind bind;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                bind = (Bind)objectArray[1];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)8600606396401845147L, (long)l);
                
                ClientComponent113 clientComponent113 = this;
                bl = bind.isButton();
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        clientComponent113.a = bl;
        this.b = bind.getBind();
    }

    public void b(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        int n = (Integer)objectArray[1];
        this.a = bl;
        this.b = n;
    }

    public ClientComponent113 c(Object[] objectArray) {
        ClientComponent113 clientComponent113 = (ClientComponent113)objectArray[0];
        this.a = clientComponent113.a;
        this.b = clientComponent113.b;
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        int n;
        int n2;
        block7: {
            int n3;
            long l;
            block8: {
                l = (Long)objectArray[0];
                int n4 = ((Boolean)objectArray[1]).booleanValue();
                n3 = (Integer)objectArray[2];
                l = d ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)5731705867725192011L, (long)l);
                
                n2 = this.a;
                n = n4;
                if (callSite == null) break block7;
            
                if (n2 == n) break block8;
                return false;
            }
            
            n2 = this.b;
            n = n3;
        
        }
        if (n2 != n) return false;
        return true;
    }

    public boolean c(Object[] objectArray) {
        return this.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        boolean bl;
        int n;
        long l;
        block8: {
            block9: {
                long l2 = (Long)objectArray[0];
                long l3 = l2 = d ^ l2;
                long l4 = l3 ^ 0x4A75E04AA04L;
                l = l3 ^ 0x6CDF3A5B0B7AL;
                CallSite callSite = ZkmStringPool.a("r", (long)5291298436120067502L, (long)l2);
                
                if (ClientComponent113.l.gui.screen() != null) {
                    return false;
                }
            
                
                n = this.a;
                if (callSite == null) break block8;
            
                {
                    if (n == 0) break block9;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = this.b;
                bl = ClientComponent112.a(objectArray2);
                return bl;
            }
            n = this.b;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = n;
        bl = ClientComponent112.b(objectArray3);
        return bl;
    }

    public Bind a(Object[] objectArray) {
        boolean bl;
        Bind bind;
        Bind bind2;
        long l = (Long)objectArray[0];
        l = d ^ l;
        
        Bind bind3;
        bind2 = bind3;
        bind = bind3;
        bl = !this.a;
    
        bind2(bl, this.b);
        return bind;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String toString() {
        String string;
        int n;
        block12: {
            block13: {
                CallSite callSite;
                long l;
                long l2;
                block10: {
                    block11: {
                        l2 = d ^ 0x3BA126D4FB4CL;
                        l = l2 ^ 0x24945BA39D60L;
                        callSite = ZkmStringPool.a("r", (long)-4423835002841483685L, (long)l2);
                        
                        n = this.b;
                        if (callSite == null) break block10;
                    
                        {
                            if (n != -1) break block11;
                            return "None";
                        }
                    }
                    n = this.a ? 1 : 0;
                }
                
                if (callSite == null) break block12;
            
                {
                    if (n == 0) break block13;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = this.b;
                objectArray[0] = l;
                string = LongState18.a(objectArray);
                return string;
            }
            n = this.b;
        }
        string = LongState18.b(new Object[]{n});
        return string;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        boolean bl;
        String string;
        CompoundTag compoundTag;
        CompoundTag compoundTag2;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)4483997798055430906L, (long)l);
                compoundTag2 = new CompoundTag();
                compoundTag2.putInt("key", this.b);
                CallSite callSite2 = callSite;
                
                compoundTag = compoundTag2;
                string = "mouse";
                bl = this.a;
                if (callSite2 == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        compoundTag.putBoolean(string, bl);
        return compoundTag2;
    }

    @Override
    public ClientComponent113 a(CompoundTag compoundTag) {
        ClientComponent113 clientComponent113;
        boolean bl;
        long l;
        block9: {
            block10: {
                boolean bl2;
                String string;
                CompoundTag compoundTag2;
                CallSite callSite;
                block7: {
                    block8: {
                        l = d ^ 0x6BD0803695B2L;
                        this.b = compoundTag.getIntOr("key", this.b);
                        callSite = ZkmStringPool.a("r", (long)-6024354013362530139L, (long)l);
                        
                        ClientComponent113 clientComponent1132 = this;
                        compoundTag2 = compoundTag;
                        string = "mouse";
                        bl2 = this.a;
                        if (callSite == null) break block7;
                        if (bl2) break block8;
                    
                        bl2 = true;
                        break block7;
                    }
                    bl2 = false;
                }
                
                bl = compoundTag2.getBooleanOr(string, bl2);
                if (callSite == null) break block9;
                if (bl) break block10;
            
                bl = true;
                break block9;
            }
            bl = false;
        }
        
        clientComponent1132.a = bl;
        clientComponent113 = this;
        if (ZkmStringPool.a("r", (long)-5995795913377161602L, (long)l) == false) {
            ZkmStringPool.a("r", (Object)"PZfuic", (long)-6188037378535748039L, (long)l);
        }
    
        return clientComponent113;
    }

    @Override
    public JsonObject a(Object[] objectArray) {
        boolean bl;
        String string;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                CallSite callSite = ZkmStringPool.a("r", (long)5196959013878709471L, (long)l);
                jsonObject2 = new JsonObject();
                jsonObject2.addProperty("key", (Number)this.b);
                CallSite callSite2 = callSite;
                
                jsonObject = jsonObject2;
                string = "mouse";
                bl = this.a;
                if (callSite2 == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        jsonObject.addProperty(string, Boolean.valueOf(bl));
        return jsonObject2;
    }

    public ClientComponent113 d(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                JsonObject jsonObject = (JsonObject)objectArray[1];
                l = d ^ l;
                this.b = jsonObject.get("key").getAsInt();
                CallSite callSite = ZkmStringPool.a("r", (long)1330662100251797175L, (long)l);
                
                ClientComponent113 clientComponent113 = this;
                bl = jsonObject.get("mouse").getAsBoolean();
                if (callSite == null) break block2;
                if (bl) break block3;
            
                bl = true;
                break block2;
            }
            bl = false;
        }
        clientComponent113.a = bl;
        return this;
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        return this.a(compoundTag);
    }

    public static void b(String string) {
        c = string;
    }

    public static String b() {
        return c;
    }

    static {
        d = 42111612107844L;
        long l = d ^ 0x48F81E214A5L;
        g = new HashMap(13);
        ZkmStringPool.a("r", (Object)"wHkbac", (long)3100943389007089454L, (long)l);
    }

    private static String a(byte[] byArray) {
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

