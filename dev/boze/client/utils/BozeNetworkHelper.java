/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GETPostMode;
import dev.boze.client.utils.ClientHelper17;
import dev.boze.client.utils.NetworkHelper;
import dev.boze.client.utils.data.CollectionHolder;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.invoke.CallSite;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BozeNetworkHelper {
    private HttpRequest.Builder a;
    private GETPostMode b;
    private static final long c = 99880491850489L;
    private static final Map f = new HashMap(13);

    public BozeNetworkHelper(GETPostMode gETPostMode, String string, long l) {
        long l2 = (l = c ^ l) ^ 0x6054DA71E6BL;
        try {
            this.a = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (long)592997474317904590L, (long)l), (Object)new URI(string), (long)797002703171039967L, (long)l), (Object)"User-Agent", (Object)"Boze", (long)824700876273666516L, (long)l);
            this.b = gETPostMode;
        }
        catch (URISyntaxException uRISyntaxException) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = uRISyntaxException;
            CollectionHolder.a(objectArray);
        }
    }

    public BozeNetworkHelper a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = c ^ l;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Authorization", (Object)("Bearer " + string), (long)-7340913002665387846L, (long)l);
        return this;
    }

    public BozeNetworkHelper b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        l = c ^ l;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)string, (Object)string2, (long)-2607709501347849878L, (long)l);
        return this;
    }

    public BozeNetworkHelper c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"text/plain", (long)-143642363818328924L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)ZkmStringPool.a("r", (Object)string, (long)-15262524591341948L, (long)l), (long)-269779454975142963L, (long)l);
        this.b = null;
        return this;
    }

    /*
     * WARNING - void declaration
     */
    public BozeNetworkHelper d(Object[] objectArray) {
        BozeNetworkHelper bozeNetworkHelper;
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = c ^ l;
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"application/x-www-form-urlencoded", (long)4121529043153255319L, (long)l);
        CallSite callSite = ZkmStringPool.a("r", (long)4041076837325034544L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)ZkmStringPool.a("r", (Object)string, (long)4105862310972144055L, (long)l), (long)4283697129344587006L, (long)l);
        this.b = null;
        CallSite callSite2 = callSite;
        try {
            bozeNetworkHelper = this;
            if (ZkmStringPool.a("r", (long)4051108098906514352L, (long)l) != false) {
                void var5_5;
                ZkmStringPool.a("r", (int)(++var5_5), (long)4144702112337975368L, (long)l);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)4077919199284117119L, (long)l);
        }
        return bozeNetworkHelper;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BozeNetworkHelper e(Object[] objectArray) {
        BozeNetworkHelper bozeNetworkHelper;
        block5: {
            String string = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = c ^ l;
            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Content-Type", (Object)"application/json", (long)3534395323208037289L, (long)l);
            CallSite callSite = ZkmStringPool.a("r", (long)3470838220501441550L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)this.a, (Object)this.b.name(), (Object)ZkmStringPool.a("r", (Object)string, (long)3514172226585735561L, (long)l), (long)3696490842605149376L, (long)l);
            this.b = null;
            CallSite callSite2 = callSite;
            try {
                bozeNetworkHelper = this;
                if (callSite2 != false) break block5;
            }
            catch (RuntimeException runtimeException) {
                try {
                    throw ZkmStringPool.a("r", (Object)runtimeException, (long)3506475510267131457L, (long)l);
                }
                catch (RuntimeException runtimeException2) {
                    throw ZkmStringPool.a("r", (Object)runtimeException2, (long)3506475510267131457L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)3460524126974831502L, (long)l) == false ? 1 : 0) != 0, (long)3520123734865818200L, (long)l);
            }
        }
        return bozeNetworkHelper;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Object a(Object[] objectArray) {
        CallSite callSite;
        long l;
        HttpResponse.BodyHandler bodyHandler;
        long l2;
        block11: {
            BozeNetworkHelper bozeNetworkHelper;
            block10: {
                l2 = (Long)objectArray[0];
                String string = (String)objectArray[1];
                bodyHandler = (HttpResponse.BodyHandler)objectArray[2];
                l = (l2 = c ^ l2) ^ 0x6A2BC1BE96CDL;
                CallSite callSite2 = ZkmStringPool.a("r", (long)-9011188181081723179L, (long)l2);
                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Accept", (Object)string, (long)-8946540034343353998L, (long)l2);
                callSite = callSite2;
                bozeNetworkHelper = this;
                if (callSite == false) break block10;
                {
                    catch (IOException iOException) {
                        throw ZkmStringPool.a("r", (Object)iOException, (long)-9046975147379096422L, (long)l2);
                    }
                }
                try {
                    if (bozeNetworkHelper.b == null) break block11;
                    bozeNetworkHelper = this;
                }
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-9046975147379096422L, (long)l2);
                }
            }
            ZkmStringPool.a("\u00fd", (Object)bozeNetworkHelper.a, (Object)this.b.name(), (Object)ZkmStringPool.a("r", (long)-9165353901360092761L, (long)l2), (long)-9108633353635205605L, (long)l2);
        }
        try {
            CallSite callSite32 = ZkmStringPool.a("\u00fd", (Object)NetworkHelper.a, (Object)ZkmStringPool.a("\u00fd", (Object)this.a, (long)-9056745143949334050L, (long)l2), (Object)bodyHandler, (long)-9154089037076756723L, (long)l2);
            CallSite callSite4 = callSite32;
            if (callSite == false) return callSite4;
            {
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-9046975147379096422L, (long)l2);
                }
            }
            try {
                if (ZkmStringPool.a("\u00fd", (Object)callSite4, (long)-8972082608851839573L, (long)l2) != 200) return null;
                callSite4 = ZkmStringPool.a("\u00fd", (Object)callSite32, (long)-9110012432584416300L, (long)l2);
                return callSite4;
            }
            catch (IOException iOException) {
                throw ZkmStringPool.a("r", (Object)iOException, (long)-9046975147379096422L, (long)l2);
            }
        }
        catch (IOException | InterruptedException exception) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = exception;
            CollectionHolder.a(objectArray2);
            return null;
        }
    }

    public InputStream a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = c ^ l) ^ 0x30708E320F34L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ZkmStringPool.a("r", (long)1567847589004390225L, (long)l);
        objectArray2[1] = "*/*";
        objectArray2[0] = l2;
        return (InputStream)this.a(objectArray2);
    }

    public Object b(Object[] objectArray) {
        Object object;
        long l = (Long)objectArray[0];
        Type type = (Type)objectArray[1];
        long l2 = (l = c ^ l) ^ 0x44E6FB2B3949L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = ZkmStringPool.a("r", (long)2575893532796918060L, (long)l);
        objectArray2[1] = "application/json";
        objectArray2[0] = l2;
        InputStream inputStream = (InputStream)this.a(objectArray2);
        try {
            object = inputStream == null ? null : NetworkHelper.b.fromJson((Reader)new InputStreamReader(inputStream), type);
        }
        catch (RuntimeException runtimeException) {
            throw ZkmStringPool.a("r", (Object)runtimeException, (long)2432698306803607338L, (long)l);
        }
        return object;
    }

    /*
     * Loose catch block
     */
    public ClientHelper17 a(Object[] objectArray) {
        long l;
        long l2;
        Type type;
        block8: {
            BozeNetworkHelper bozeNetworkHelper;
            block7: {
                type = (Type)objectArray[0];
                l2 = (Long)objectArray[1];
                l = (l2 = c ^ l2) ^ 0xF0DAF9A840L;
                CallSite callSite = ZkmStringPool.a("r", (long)-4701014392272240724L, (long)l2);
                ZkmStringPool.a("\u00fd", (Object)this.a, (Object)"Accept", (Object)"application/json", (long)-4802266678230482945L, (long)l2);
                CallSite callSite2 = callSite;
                bozeNetworkHelper = this;
                if (callSite2 != false) break block7;
                {
                    catch (IOException iOException) {
                        throw ZkmStringPool.a("r", (Object)iOException, (long)-4827899678766286313L, (long)l2);
                    }
                }
                try {
                    if (bozeNetworkHelper.b == null) break block8;
                    bozeNetworkHelper = this;
                }
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-4827899678766286313L, (long)l2);
                }
            }
            ZkmStringPool.a("\u00fd", (Object)bozeNetworkHelper.a, (Object)this.b.name(), (Object)ZkmStringPool.a("r", (long)-4736812688742033622L, (long)l2), (long)-4676204388269993834L, (long)l2);
        }
        try {
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)NetworkHelper.a, (Object)ZkmStringPool.a("\u00fd", (Object)this.a, (long)-4845151242380322989L, (long)l2), (Object)ZkmStringPool.a("r", (long)-4689498472113790496L, (long)l2), (long)-4721093616754673280L, (long)l2);
            if (ZkmStringPool.a("\u00fd", (Object)callSite, (long)-4759837804259038426L, (long)l2) != 200) {
                return new ClientHelper17((int)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-4759837804259038426L, (long)l2), null, (String)((Object)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-4674787889548173991L, (long)l2)));
            }
            return new ClientHelper17((int)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-4759837804259038426L, (long)l2), NetworkHelper.b.fromJson((String)((Object)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-4674787889548173991L, (long)l2)), type), null);
        }
        catch (IOException | InterruptedException | RuntimeException exception) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = exception;
            CollectionHolder.a(objectArray2);
            return new ClientHelper17(0, null, exception.getMessage());
        }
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

