/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package dev.boze.client.gui.components;

import com.google.gson.JsonObject;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.UncheckedCheckingMode;
import dev.boze.client.utils.access.ClientAccessor7;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.CallSite;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent133
implements ClientAccessor7,
MinecraftAccessor {
    public String a = "";
    public int b = 0;
    public boolean c = false;
    public String d = "";
    public String e = "";
    public UncheckedCheckingMode f = UncheckedCheckingMode.UNCHECKED;
    public long g = 0L;
    private static final long i = 24541447351185L;
    private static final Map m;

    public String a(Object[] objectArray) {
        return this.a + ":" + this.b;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block15: {
            CallSite callSite;
            long l;
            int n;
            long l2;
            block12: {
                l2 = (Long)objectArray[0];
                n = (Integer)objectArray[1];
                l = (l2 = i ^ l2) ^ 0xEB46CC84D24L;
                callSite = ZkmStringPool.a("r", (long)2245550243869529775L, (long)l2);
                ClientComponent133 clientComponent133 = this;
                if (callSite == false) break block12;
                {
                    catch (SocketTimeoutException socketTimeoutException) {
                        throw ZkmStringPool.a("r", (Object)socketTimeoutException, (long)2221133652975644204L, (long)l2);
                    }
                }
                try {
                    if (clientComponent133.f == UncheckedCheckingMode.CHECKING) {
                        return;
                    }
                }
                catch (SocketTimeoutException socketTimeoutException) {
                    throw ZkmStringPool.a("r", (Object)socketTimeoutException, (long)2221133652975644204L, (long)l2);
                }
                clientComponent133 = this;
            }
            clientComponent133.f = UncheckedCheckingMode.CHECKING;
            try {
                block14: {
                    Instant instant = Instant.now();
                    ClientComponent133 clientComponent133 = this;
                    if (callSite == false) break block14;
                    {
                        catch (SocketTimeoutException socketTimeoutException) {
                            throw ZkmStringPool.a("r", (Object)socketTimeoutException, (long)2221133652975644204L, (long)l2);
                        }
                    }
                    try {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l;
                        objectArray2[0] = n;
                        if (!clientComponent133.a(objectArray2)) break block15;
                        this.g = Duration.between(instant, Instant.now()).toMillis();
                        clientComponent133 = this;
                    }
                    catch (SocketTimeoutException socketTimeoutException) {
                        throw ZkmStringPool.a("r", (Object)socketTimeoutException, (long)2221133652975644204L, (long)l2);
                    }
                }
                clientComponent133.f = UncheckedCheckingMode.ALIVE;
                return;
            }
            catch (SocketTimeoutException socketTimeoutException) {
                this.f = UncheckedCheckingMode.DEAD;
                return;
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        this.f = UncheckedCheckingMode.DEAD;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        byte by;
        int n;
        int n2;
        byte[] byArray;
        CallSite callSite;
        long l;
        block20: {
            block21: {
                int n3 = (Integer)objectArray[0];
                l = (Long)objectArray[1];
                long l2 = (l = i ^ l) ^ 0x96F2BB64A7L;
                ByteBuffer byteBuffer = ByteBuffer.allocate(3).put((byte)5).put((byte)1).put((byte)2);
                callSite = ZkmStringPool.a("r", (long)4075809345194300941L, (long)l);
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l2;
                objectArray2[2] = n3;
                objectArray2[1] = 2;
                objectArray2[0] = byteBuffer.array();
                byArray = this.a(objectArray2);
                
                n2 = byArray.length;
                n = 2;
                if (callSite != false) break block20;
            
                {
                    if (n2 >= n) break block21;
                    return false;
                }
            }
            
            n2 = byArray[0];
            n = 5;
        
        }
        
        if (n2 != n) return 0 != 0;
        by = byArray[1];
    
        
        if (callSite != false) return by != 0;
    
        {
            if (by == 0) return 1 != 0;
            if (byArray[1] != 2) return 0 != 0;
        }
        return 1 != 0;
    }

    private byte[] a(Object[] objectArray) {
        byte[] byArray = (byte[])objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        l = i ^ l;
        Socket socket = new Socket();
        try {
            ZkmStringPool.a("\u00fd", (Object)socket, (int)n2, (long)3838662412727718298L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)socket, (Object)new InetSocketAddress(this.a, this.b), (int)n2, (long)3841958095028786227L, (long)l);
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)socket, (long)3802055599832198222L, (long)l);
            ((OutputStream)((Object)callSite)).write(byArray);
            byte[] byArray2 = ((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)socket, (long)3821312179840989354L, (long)l))).readNBytes(n);
            return byArray2;
        }
        finally {
            ZkmStringPool.a("\u00fd", (Object)socket, (long)3949901821663264665L, (long)l);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public JsonObject a(Object[] objectArray) {
        JsonObject jsonObject;
        long l = (Long)objectArray[0];
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("address", this.a);
        jsonObject2.addProperty("port", (Number)this.b);
        jsonObject2.addProperty("enabled", Boolean.valueOf(this.c));
        CallSite callSite = ZkmStringPool.a("r", (long)5210136883888940755L, (long)l);
        jsonObject2.addProperty("username", this.d);
        jsonObject2.addProperty("password", this.e);
        CallSite callSite2 = callSite;
        
        jsonObject = jsonObject2;
        if (ZkmStringPool.a("r", (long)5300595848088556039L, (long)l) != false) {
            void var4_5;
            ZkmStringPool.a("r", (int)(++var4_5), (long)5462679096890279019L, (long)l);
        }
    
        return jsonObject;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ClientComponent133 a(Object[] objectArray) {
        ClientComponent133 clientComponent133;
        block42: {
            String string;
            CallSite callSite;
            long l;
            block45: {
                block41: {
                    String string2;
                    JsonObject jsonObject;
                    block40: {
                        String string3;
                        JsonObject jsonObject2;
                        block44: {
                            block39: {
                                String string4;
                                JsonObject jsonObject3;
                                block38: {
                                    boolean bl;
                                    block37: {
                                        block36: {
                                            block35: {
                                                int n;
                                                block34: {
                                                    String string5;
                                                    block43: {
                                                        block33: {
                                                            String string6;
                                                            JsonObject jsonObject4;
                                                            block32: {
                                                                l = (Long)objectArray[0];
                                                                jsonObject2 = (JsonObject)objectArray[1];
                                                                l = i ^ l;
                                                                callSite = ZkmStringPool.a("r", (long)-4208221623757182204L, (long)l);
                                                                
                                                                ClientComponent133 clientComponent1332 = this;
                                                                jsonObject4 = jsonObject2;
                                                                string6 = "address";
                                                                if (callSite != false) break block32;
                                                            
                                                                {
                                                                    if (!jsonObject4.has(string6)) break block33;
                                                                }
                                                                jsonObject4 = jsonObject2;
                                                                string6 = "address";
                                                            }
                                                            string5 = jsonObject4.get(string6).getAsString();
                                                            break block43;
                                                        }
                                                        string5 = "";
                                                    }
                                                    
                                                    clientComponent1332.a = string5;
                                                    ClientComponent133 clientComponent1333 = this;
                                                    n = jsonObject2.has("port");
                                                    if (callSite != false) break block34;
                                                
                                                    {
                                                        n = n != 0 ? jsonObject2.get("port").getAsInt() : 0;
                                                    }
                                                }
                                                
                                                clientComponent1333.b = n;
                                                ClientComponent133 clientComponent1334 = this;
                                                bl = jsonObject2.has("enabled");
                                                if (callSite != false) break block35;
                                            
                                                {
                                                    if (!bl) break block36;
                                                }
                                                bl = jsonObject2.get("enabled").getAsBoolean();
                                            }
                                            
                                            if (callSite != false) break block37;
                                            if (!bl) break block36;
                                        
                                            bl = true;
                                            break block37;
                                        }
                                        bl = false;
                                    }
                                    
                                    clientComponent1334.c = bl;
                                    ClientComponent133 clientComponent1335 = this;
                                    jsonObject3 = jsonObject2;
                                    string4 = "username";
                                    if (callSite != false) break block38;
                                
                                    {
                                        if (!jsonObject3.has(string4)) break block39;
                                    }
                                    jsonObject3 = jsonObject2;
                                    string4 = "username";
                                }
                                string3 = jsonObject3.get(string4).getAsString();
                                break block44;
                            }
                            string3 = "";
                        }
                        
                        clientComponent1335.d = string3;
                        ClientComponent133 clientComponent1336 = this;
                        jsonObject = jsonObject2;
                        string2 = "password";
                        if (callSite != false) break block40;
                    
                        {
                            if (!jsonObject.has(string2)) break block41;
                        }
                        jsonObject = jsonObject2;
                        string2 = "password";
                    }
                    string = jsonObject.get(string2).getAsString();
                    break block45;
                }
                string = "";
            }
            
            clientComponent1336.e = string;
            clientComponent133 = this;
            if (callSite == false) break block42;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-4298680855457226800L, (long)l) == false ? (byte)1 : 0) != 0, (long)-4285252901444860410L, (long)l);
            }
        }
        return clientComponent133;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        boolean bl;
        CallSite callSite;
        long l;
        block24: {
            Object object2;
            block22: {
                block23: {
                    Object object3;
                    block20: {
                        block21: {
                            l = i ^ 0x44402A43E238L;
                            callSite = ZkmStringPool.a("r", (long)-8257485429189049119L, (long)l);
                            
                            object3 = this;
                            if (callSite == false) break block20;
                        
                            {
                                if (object3 != object) break block21;
                                return true;
                            }
                        }
                        object3 = object;
                    }
                    
                    if (object3 == null) return false;
                
                    {
                        object2 = this.getClass();
                        if (callSite == false) break block22;
                        if (object2 == object.getClass()) break block23;
                        return false;
                    }
                }
                object2 = object;
            }
            ClientComponent133 clientComponent133 = (ClientComponent133)object2;
            
            bl = this.b;
            if (callSite == false) break block24;
        
            {
                if (bl != clientComponent133.b) return false;
            }
            bl = Objects.equals(this.a, clientComponent133.a);
        }
        
        if (callSite == false) return bl;
        if (!bl) return false;
        return true;
    
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    static {
        long l = i ^ 0x7165333C8134L;
        m = new HashMap(13);
        ZkmStringPool.a("r", (int)0, (long)-1376412257651629246L, (long)l);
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

